import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { tap } from 'rxjs/operators';
import { LoginResponse } from '../models/login-response';


@Service()
export class AuthService {

    private readonly http = inject(HttpClient);
    private readonly url = 'http://localhost:8080/api/auth/login';

    // Method to send login request to the backend
    login(username: string, password: string) {
        const body = { username, password };
        return this.http.post<LoginResponse>(this.url, body).pipe(
            // Use the tap operator to perform a side effect without altering the response
            tap((response: LoginResponse) => {
                // Store the JWT token in local storage
                localStorage.setItem('token', response.token);
                localStorage.setItem('username', response.username.toString());
            }
        ));
    }

    // Page refresh gets and existing token to prevent breakage
    get token(): string | null {
        return localStorage.getItem('token');
    }
    
}
