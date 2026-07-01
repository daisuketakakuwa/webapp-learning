import type { AuthUser } from '@/types/auth';

const USER_KEY = 'webapp-knowledge.user';

export const authStorage = {
  getUser(): AuthUser | null {
    if (typeof window === 'undefined') return null;
    const raw = window.localStorage.getItem(USER_KEY);
    return raw ? (JSON.parse(raw) as AuthUser) : null;
  },
  setUser(user: AuthUser) {
    if (typeof window === 'undefined') return;
    window.localStorage.setItem(USER_KEY, JSON.stringify(user));
  },
  removeUser() {
    if (typeof window === 'undefined') return;
    window.localStorage.removeItem(USER_KEY);
  },
  clear() {
    this.removeUser();
  },
};
