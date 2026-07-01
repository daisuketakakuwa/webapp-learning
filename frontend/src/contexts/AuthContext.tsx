import { ApiError, fetchCurrentUser, login, logout } from '@/lib/APIHandler';
import { authStorage } from '@/lib/storage';
import { showAPISnackbar } from '@/components/APIContext/APIEventEmitter';
import type { AuthUser, LoginResponse } from '@/types/auth';
import { createContext, useContext, useEffect, useState } from 'react';

type AuthContextValue = {
  isReady: boolean;
  isAuthenticated: boolean;
  user: AuthUser | null;
  signIn: (email: string, password: string) => Promise<void>;
  signOut: () => Promise<void>;
};

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

export const AuthProvider = ({ children }: { children: React.ReactNode }) => {
  const [isReady, setIsReady] = useState(false);
  const [user, setUser] = useState<AuthUser | null>(null);

  useEffect(() => {
    const storedUser = authStorage.getUser();
    setUser(storedUser);

    fetchCurrentUser()
      .then((currentUser) => {
        authStorage.setUser(currentUser);
        setUser(currentUser);
      })
      .catch(() => {
        authStorage.clear();
        setUser(null);
      })
      .finally(() => {
        setIsReady(true);
      });
  }, []);

  const signIn = async (email: string, password: string) => {
    try {
      const response: LoginResponse = await login(email, password);

      authStorage.setUser(response.user);
      setUser(response.user);
      showAPISnackbar('success', 'ログインしました。');
    } catch (error) {
      if (error instanceof ApiError) {
        showAPISnackbar('error', error.message);
      } else {
        showAPISnackbar('error', 'ログインに失敗しました。');
      }
      throw error;
    }
  };

  const signOut = async () => {
    await logout().catch(() => undefined);
    authStorage.clear();
    setUser(null);
    showAPISnackbar('success', 'ログアウトしました。');
  };

  return <AuthContext.Provider value={{ isReady, isAuthenticated: user !== null, user, signIn, signOut }}>{children}</AuthContext.Provider>;
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider');
  }
  return context;
};
