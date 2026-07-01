import { useAuth } from '@/contexts/AuthContext';
import { swrFetcher } from '@/lib/APIHandler';
import type { TopResponse } from '@/types/auth';
import { useRouter } from 'next/router';
import { useEffect } from 'react';
import useSWR from 'swr';

export default function TopPage() {
  const router = useRouter();
  const { isReady, isAuthenticated, user, signOut } = useAuth();

  useEffect(() => {
    if (!isReady) return;
    if (!isAuthenticated) {
      router.replace('/login');
    }
  }, [isReady, isAuthenticated, router]);

  const { data, isLoading } = useSWR<TopResponse>(isAuthenticated ? '/api/top' : null, swrFetcher);

  if (!isReady || !isAuthenticated) {
    return <main className="page-shell">Loading...</main>;
  }

  return (
    <main className="page-shell">
      <section className="card top-card">
        <div className="top-header">
          <div>
            <p className="eyebrow">AuthContext</p>
            <h1>{user?.displayName ?? 'User'}</h1>
            <p className="subtle">{user?.email}</p>
            <p className="subtle">{user?.organizationName}</p>
          </div>
          <button
            className="secondary-button"
            type="button"
            onClick={async () => {
              await signOut();
              router.push('/login');
            }}
          >
            Logout
          </button>
        </div>

        <section className="panel">
          <h2>TOP API (SWR)</h2>
          {isLoading ? <p>Loading top contents...</p> : null}
          {!isLoading && data ? (
            <>
              <p>{data.message}</p>
              <ul className="announcement-list">
                {data.announcements.map((announcement) => (
                  <li key={announcement}>{announcement}</li>
                ))}
              </ul>
            </>
          ) : null}
        </section>

        <section className="panel">
          <h2>AuthContext User</h2>
          <pre>{JSON.stringify(user, null, 2)}</pre>
        </section>
      </section>
    </main>
  );
}
