import { useAuth } from '@/contexts/AuthContext';
import { ApiError } from '@/lib/APIHandler';
import { useRouter } from 'next/router';
import { FormEvent, useEffect, useState } from 'react';

export default function LoginPage() {
  const router = useRouter();
  const { isReady, isAuthenticated, signIn } = useAuth();
  const [email, setEmail] = useState('demo@example.com');
  const [password, setPassword] = useState('password123');
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [formError, setFormError] = useState('');

  useEffect(() => {
    if (!isReady) return;
    if (isAuthenticated) {
      router.replace('/top');
    }
  }, [isReady, isAuthenticated, router]);

  const handleSubmit = async (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    setFormError('');

    if (!email || !password) {
      setFormError('メールアドレスとパスワードを入力してください。');
      return;
    }

    setIsSubmitting(true);
    try {
      await signIn(email, password);
      router.push('/top');
    } catch (error) {
      if (error instanceof ApiError && error.reasons?.length) {
        setFormError(error.reasons[0].message);
      } else {
        setFormError('ログインに失敗しました。');
      }
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <main className="page-shell">
      <section className="card auth-card">
        <p className="eyebrow">Frontend</p>
        <h1>Knowledge Login</h1>
        <p className="subtle">Cookie セッションと AuthContext を使った最小サンプルです。</p>
        <form onSubmit={handleSubmit} className="form">
          <label className="field">
            <span>Email</span>
            <input value={email} onChange={(event) => setEmail(event.target.value)} type="email" placeholder="demo@example.com" />
          </label>
          <label className="field">
            <span>Password</span>
            <input value={password} onChange={(event) => setPassword(event.target.value)} type="password" placeholder="password123" />
          </label>
          {formError ? <p className="error-text">{formError}</p> : null}
          <button className="primary-button" type="submit" disabled={isSubmitting}>
            {isSubmitting ? 'Signing in...' : 'Login'}
          </button>
        </form>
      </section>
    </main>
  );
}
