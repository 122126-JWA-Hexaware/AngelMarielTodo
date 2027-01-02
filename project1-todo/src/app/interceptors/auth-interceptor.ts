import { HttpInterceptorFn } from '@angular/common/http';
import { AuthService } from '../services/auth-service';
import { inject } from '@angular/core';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = inject(AuthService).token;

  // If the token is not present, allow the request to proceed without modification
  if(!token) {
    return next(req);
  }

  // requests are read only, so we need to clone the request and add the Authorization header with the token
  return next(req.clone({
    setHeaders: {
      Authorization: `Bearer ${token}`
    }
  }));
};
