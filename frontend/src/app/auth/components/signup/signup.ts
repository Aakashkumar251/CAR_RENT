import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

import { NzFormModule } from 'ng-zorro-antd/form';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCardModule } from 'ng-zorro-antd/card';
import { Auth } from '../../service/auth/auth';

@Component({
  selector: 'app-signup',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    RouterLink,

    NzFormModule,
    NzInputModule,
    NzButtonModule,
    NzCardModule
  ],
  templateUrl: './signup.html',
  styleUrls: ['./signup.scss']
})
export class Signup {
  signupForm: FormGroup;
             
  


  
  constructor(private fb: FormBuilder,
    private authService: Auth
  ) {
    this.signupForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

submit() {
  if (this.signupForm.invalid) {
    this.signupForm.markAllAsTouched();
    return;
  }

  this.authService.register(this.signupForm.value).subscribe({
    next: (res) => {
      console.log('Signup success', res);
      // later → redirect to login
    },
    error: (err) => {
      console.error('Signup failed', err);
    }
  });
}

}
