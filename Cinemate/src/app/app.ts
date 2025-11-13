import { Component, signal } from '@angular/core';
import {Router, RouterOutlet} from '@angular/router';
import {Newfilm} from './Components/newfilm/newfilm';
import {Authentification} from './Components/authentification/authentification';
import {Home} from './Components/home/home';
import {CinemaPlace} from './Components/cinema-place/cinema-place';
import {Unauthorize} from './Components/unauthorize/unauthorize';
import {Dashbord} from './Components/dashbord/dashbord';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Newfilm, Authentification, Home, CinemaPlace, Unauthorize, Dashbord],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('Cinemate');
  constructor(private router: Router) {
    this.router.events.subscribe(() => {
      window.scrollTo(0, 0); // Scrolls to top on each route change
    });
  }
}
