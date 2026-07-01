import type { AppProps } from 'next/app';
import { AuthProvider } from '@/contexts/AuthContext';
import { APIContext } from '@/components/APIContext';
import '@/styles/globals.css';

export default function App({ Component, pageProps }: AppProps) {
  return (
    <APIContext>
      <AuthProvider>
        <Component {...pageProps} />
      </AuthProvider>
    </APIContext>
  );
}
