import { Component } from '@angular/core';
import {FormsModule} from "@angular/forms";
import {NgFor, NgIf} from "@angular/common";
import {Cinema} from '../../Entities/cinema';
import {Userservice} from '../../Services/userservice';
import * as L from 'leaflet';
import {HttpClient} from '@angular/common/http';
import { debounceTime, Subject } from 'rxjs';
import {BrowserModule} from '@angular/platform-browser';
import {Admin} from '../../Services/admin';
import {Router} from '@angular/router';

@Component({
  selector: 'app-cinema-place',
    imports: [
        FormsModule,
        NgIf,
      NgFor
    ],
  templateUrl: './cinema-place.html',
  styleUrl: './cinema-place.scss'
})
export class CinemaPlace {
  cinema:Cinema=new Cinema();
  formData: FormData = new FormData();
  cinemaImage=""
  map!: L.Map;
  marker!: L.Marker;
  selectedLat: number | null = null;
  selectedLng: number | null = null;
  query: string = '';
  suggestions: any[] = [];

  private searchSubject = new Subject<string>();

  imagePreview: string | ArrayBuffer | null = null;
  constructor(private service:Userservice,private http: HttpClient,private adminservice:Admin
    ,private router: Router) {
    this.searchSubject.pipe(debounceTime(400)).subscribe((q) => {
      this.fetchSuggestions(q);
    });
  }

  onImageSelected(event: Event): void {
    const fileInput = event.target as HTMLInputElement;
    if (!fileInput.files || fileInput.files.length === 0) return;

    const file = fileInput.files[0];

    if (!file.type.startsWith('image/')) {
      alert('Please select a valid image file.');
      return;
    }
    this.formData.set('imageFile', file);
    this.service.UploadImage(this.formData).subscribe(res=>{
      console.log(res)
      this.cinemaImage=res

    })
    const reader = new FileReader();
    reader.onload = () => {
      this.imagePreview = reader.result;
    };
    reader.readAsDataURL(file);
  }


  ngAfterViewInit(): void {

    this.map = L.map('map', {
      zoomControl: false // disable default position
    }).setView([36.8065, 10.1815], 13);

// Re-add zoom control in bottom right
    L.control.zoom({ position: 'bottomright' }).addTo(this.map);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: '© OpenStreetMap contributors'
    }).addTo(this.map);

    this.map.on('click', (e: L.LeafletMouseEvent) => {
      this.setMarker(e.latlng.lat, e.latlng.lng);
    });
  }

  setMarker(lat: number, lng: number) {
    this.selectedLat = lat;
    this.selectedLng = lng;

    if (this.marker) {
      this.marker.setLatLng([lat, lng]);
    } else {
      this.marker = L.marker([lat, lng]).addTo(this.map);
    }

    this.map.setView([lat, lng], 15);
    this.http
      .get(`https://nominatim.openstreetmap.org/reverse?format=json&lat=${lat}&lon=${lng}`)
      .subscribe((res: any) => {
        this.cinema.addresse=res.display_name

      });
  }

  onSearchChange() {
    if (this.query.length > 2) {
      this.searchSubject.next(this.query);
    } else {
      this.suggestions = [];
    }
  }

  fetchSuggestions(query: string) {
    this.http
      .get<any[]>(
        `https://nominatim.openstreetmap.org/search?format=json&q=${query}&addressdetails=1&limit=5`
      )
      .subscribe((results) => {
        this.suggestions = results;
      });
  }

  selectSuggestion(s: any) {
    this.query = s.display_name;
    this.suggestions = [];
    this.setMarker(parseFloat(s.lat), parseFloat(s.lon));
  }

  addCinema(){
    this.cinema.lang=this.selectedLng;
    this.cinema.lat=this.selectedLat;
    this.cinema.image=this.cinemaImage;
    if (this.cinema.description == "" || this.cinema.addresse == "" || this.cinema.image == ""
      || this.cinema.libelle == "" || this.cinema.lat == "" || this.cinema.lang == "") {
      alert("Check your informations")
    } else {
      this.adminservice.AddCinema(this.cinema).subscribe();
      this.router.navigate(['/cinemate/home']);
    }
  }

  getCoordinates() {
    var address=this.cinema.addresse;
    const url = `https://nominatim.openstreetmap.org/search?q=${encodeURIComponent(address)}&format=json&limit=1`;
    return this.http.get(url).subscribe((data: any) => {
      if (data.length > 0) {
        this.cinema.lang = data[0].lon;
        this.cinema.lat = data[0].lat;
        this.setMarker(this.cinema.lat,this.cinema.lang);
      } else {

        alert('Address not found.');
      }
    });

  }


}
