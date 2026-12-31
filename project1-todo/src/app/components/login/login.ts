import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  username = signal ('');
  password = signal ('');

  error = signal('');

  login() {
    this.error.set('');
  }

}
