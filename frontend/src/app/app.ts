import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { NzButtonComponent } from 'ng-zorro-antd/button';
import { NzGridModule } from 'ng-zorro-antd/grid';
import { NzLayoutModule } from 'ng-zorro-antd/layout';

@Component({
  selector: 'app-root',
  standalone: true,               // ✅ REQUIRED
  imports: [RouterOutlet,
    RouterLink,
    RouterLinkActive,
    NzLayoutModule,
    NzGridModule,
    NzButtonComponent
  ],        // ✅ REQUIRED
  templateUrl: './app.html',
  styleUrls: ['./app.scss']       // ✅ plural (Angular expects array)
})
export class App {
  protected readonly title = signal('frontend');
}
