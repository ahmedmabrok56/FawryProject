import { Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  currentUser = signal<'admin' | 'user' | null>(this.getUserFromStorage());

  constructor(private router: Router) {}

  private getUserFromStorage(): 'admin' | 'user' | null {
    const stored = localStorage.getItem('userRole');
    return stored === 'admin' || stored === 'user' ? stored : null;
  }

  login(username: string, pass: string): boolean {
    if (username === 'admin' && pass === 'admin') {
      this.currentUser.set('admin');
      localStorage.setItem('userRole', 'admin');
      this.router.navigate(['/admin']);
      return true;
    }
    if (username === 'user' && pass === 'user') {
      this.currentUser.set('user');
      localStorage.setItem('userRole', 'user');
      this.router.navigate(['/user']);
      return true;
    }
    return false;
  }

  logout() {
    this.currentUser.set(null);
    localStorage.removeItem('userRole');
    this.router.navigate(['/login']);
  }
}
