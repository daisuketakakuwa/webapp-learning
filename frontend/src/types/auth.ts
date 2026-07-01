export type AuthUser = {
  userId: string;
  email: string;
  displayName: string;
  organizationName: string;
  role: 'USER';
};

export type LoginResponse = {
  user: AuthUser;
};

export type TopResponse = {
  message: string;
  user: AuthUser;
  announcements: string[];
};

export type ApiErrorResponse = {
  message: string;
  reasons?: { field: string; message: string }[];
};
