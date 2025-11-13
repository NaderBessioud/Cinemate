import { Routes } from '@angular/router';

import {Newfilm} from './Components/newfilm/newfilm';
import {Home} from './Components/home/home';
import {Updatefilm} from './Components/updatefilm/updatefilm';
import {CinemaPlace} from './Components/cinema-place/cinema-place';
import {UpdateCinemaPlace} from './Components/update-cinema-place/update-cinema-place';
import {Authentification} from './Components/authentification/authentification';
import {authGuard} from './Guards/auth-guard';
import {Unauthorize} from './Components/unauthorize/unauthorize';
import {Dashbord} from './Components/dashbord/dashbord';
import {TicketsGenerator} from './Components/tickets-generator/tickets-generator';


export const routes: Routes = [
  {path:'cinemate/home', component:Home, canActivate: [authGuard]},
  {path:'cinemate/newfilm', component:Newfilm, canActivate: [authGuard]},
  {path:'cinemate/updatefilm/:id', component:Updatefilm, canActivate: [authGuard]},
  {path:'cinemate/newCinema', component:CinemaPlace, canActivate: [authGuard]},
  {path:'cinemate/updateCinema/:id', component:UpdateCinemaPlace, canActivate: [authGuard]},
  {path:'cinemate/dashbord', component:Dashbord, canActivate: [authGuard]},
  { path: 'cinemate/ticket/:url', component: TicketsGenerator },
  {path:'unauthorized', component:Unauthorize},
  {path:'cinemate/login', component:Authentification},
  {path:'', component:Authentification},


];
