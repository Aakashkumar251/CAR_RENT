import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

const BASE_URL = "http://localhost:8083";
@Injectable({
  providedIn: 'root',
})
export class Auth {
  constructor(private http: HttpClient) {

  }
  register(signupRequest : any){
    return this.http.post(BASE_URL+"/api/auth/signup",signupRequest);
  }
}
