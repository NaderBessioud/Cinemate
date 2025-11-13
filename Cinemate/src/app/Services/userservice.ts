import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {ImageResponse} from '../Entities/image-response';
import {User} from '../Entities/user';
import {JwtAuthenticationResponse} from '../Entities/jwt-authentication-response';

@Injectable({
  providedIn: 'root'
})
export class Userservice {
  URL = "http://localhost:8080/cinemate/auth/"

  constructor(private http: HttpClient) {
  }

  Signup(user: User): Observable<User> {
    return this.http.post<User>(this.URL + "signup", user);
  }

  SignIn(email: any, password: any): Observable<JwtAuthenticationResponse> {
    return this.http.get<JwtAuthenticationResponse>(this.URL + "signin", {params: {email: email, password: password}},);
  }

  CheckEmail(email: any): Observable<boolean> {
    return this.http.get<boolean>(this.URL + "CheckEmail", {params: {email: email}});
  }

  CheckCin(cin: any): Observable<boolean> {
    return this.http.get<boolean>(this.URL + "CheckCin", {params: {cin: cin}});
  }

  UploadImage(image: FormData): Observable<string> {
    return this.http.post(this.URL + "uploadImage", image, {
      responseType: 'text'
    });
  }

  DownloadImage(name: string): Observable<string> {
    return this.http.get<string>(this.URL + "downloadImage", {params: {name: name},responseType: 'text' as 'json'})
  }
}
