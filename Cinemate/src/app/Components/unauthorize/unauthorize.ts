import { Component } from '@angular/core';
import { Location } from '@angular/common';

@Component({
  selector: 'app-unauthorize',
  imports: [],
  templateUrl: './unauthorize.html',
  styleUrl: './unauthorize.scss'
})
export class Unauthorize {
  constructor(private location: Location) {}

  goBack(event: Event) {
    event.preventDefault();
    this.location.back();
  }

}
