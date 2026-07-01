import axios from 'axios';
import { showAPISnackbar } from '@/components/APIContext/APIEventEmitter';
import type { ApiErrorResponse, AuthUser, LoginResponse, TopResponse } from '@/types/auth';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL ?? 'http://localhost:8080';

export class ApiError extends Error {
    status: number;
    reasons?: { field: string; message: string }[];

    constructor(status: number, payload: ApiErrorResponse) {
        super(payload.message);
        this.name = 'ApiError';
        this.status = status;
        this.reasons = payload.reasons;
    }
}

const apiClient = axios.create({
    baseURL: API_BASE_URL,
    withCredentials: true,
    headers: {
        'Content-Type': 'application/json',
    },
});

const toApiError = (err: unknown, fallbackMessage: string) => {
    if (axios.isAxiosError(err)) {
        const status = err.response?.status ?? 500;
        const payload = (err.response?.data ?? { message: fallbackMessage }) as ApiErrorResponse;
        return new ApiError(status, payload);
    }
    return new ApiError(500, { message: fallbackMessage });
};

const showDefaultErrorSnackbar = (error: ApiError, fallbackMessage: string) => {
    showAPISnackbar('error', error.message || fallbackMessage);
};

/**
 * ******************************************************************
 * ******************************************************************
 * User関連
 * ******************************************************************
 * ******************************************************************
 */

// UserログインAPI
export const userLogin = async (email: string, password: string): Promise<LoginResponse> => {
    return login(email, password);
};

export const login = async (email: string, password: string): Promise<LoginResponse> => {
    try {
        const { data } = await apiClient.post('/api/auth/login', {
            email,
            password,
        });
        return data as LoginResponse;
    } catch (err: unknown) {
        throw toApiError(err, 'ログインに失敗しました。');
    }
};

export const fetchCurrentUser = async (): Promise<AuthUser> => {
    try {
        const { data } = await apiClient.get('/api/auth/me');
        return data as AuthUser;
    } catch (err: unknown) {
        throw toApiError(err, 'ユーザー情報の取得に失敗しました。');
    }
};

export const logout = async (): Promise<void> => {
    try {
        await apiClient.post('/api/auth/logout');
    } catch (err: unknown) {
        throw toApiError(err, 'ログアウトに失敗しました。');
    }
};

export const fetchTop = async (): Promise<TopResponse> => {
    try {
        const { data } = await apiClient.get('/api/top');
        return data as TopResponse;
    } catch (err: unknown) {
        const error = toApiError(err, 'TOP情報の取得に失敗しました。');
        showDefaultErrorSnackbar(error, 'TOP情報の取得に失敗しました。');
        throw error;
    }
};

export const swrFetcher = async <T,>(path: string): Promise<T> => {
    try {
        const { data } = await apiClient.get(path);
        return data as T;
    } catch (err: unknown) {
        const error = toApiError(err, 'API呼び出しに失敗しました。');
        if (error.status !== 401) {
            showDefaultErrorSnackbar(error, 'API呼び出しに失敗しました。');
        }
        throw error;
    }
};
