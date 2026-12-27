import { HttpHeaders, HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { SignInRequestDTO } from 'app/shared/models/dto/sign-in-request';
import { SignUpRequestDTO } from 'app/shared/models/dto/sign-up-request';
import { User } from 'app/shared/models/user/user';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthenticationService {

  private readonly httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };

  private readonly baseurl: String =
    'http://localhost:8080/api/v1/authentication';

  constructor(private http: HttpClient) {}

  public signUpFromRemote(signUpRequest: SignUpRequestDTO): Observable<User> {
    return this.http.post<User>(
      this.baseurl + '/sign-up',
      {
        username: signUpRequest.username,
        displayName: signUpRequest.displayName,
        password: signUpRequest.password,
        email: signUpRequest.email,
      },
      this.httpOptions
    );
  }

  public signInFromRemote(signInRequest: SignInRequestDTO): Observable<User> {
    return this.http.post<User>(
      this.baseurl + '/sign-in',
      {
        username: signInRequest.username,
        password: signInRequest.password,
      },
      this.httpOptions
    );
  }

  public logUserOutFromRemote(): Observable<Object> {
    return this.http.post(this.baseurl + '/sign-out', {});
  }

  public confirmUserFromRemote(token: string): Observable<string> {
    let params = new HttpParams().append('token', token);

    return this.http.get<string>(this.baseurl + '/confirm-token', { params: params });
  }

  public deleteTokenFromRemote(token: string): Observable<string> {
    return this.http.delete<string>(this.baseurl + '/delete-token', { body: token });
  }
}
