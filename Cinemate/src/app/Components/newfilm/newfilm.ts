import { Component } from '@angular/core';
import {Film} from '../../Entities/Film';
import {FormsModule} from '@angular/forms';
import {CommonModule} from '@angular/common';
import {Admin} from '../../Services/admin';
import {Userservice} from '../../Services/userservice';
import {Router} from '@angular/router';
import {RmNgStarRatingComponent} from 'rm-ng-star-rating';

@Component({
  selector: 'app-newfilm',
  imports: [
    FormsModule, CommonModule, RmNgStarRatingComponent
  ],
  templateUrl: './newfilm.html',
  styleUrl: './newfilm.scss'
})
export class Newfilm {
  f:Film =new Film();
  formData: FormData = new FormData();
  movieaffiche=""
  moviecover=""
  currentRating: number = 0;

  imagePreview: string | ArrayBuffer | null = null;
  caverPreview: string | ArrayBuffer | null = null;
  constructor(private service:Userservice,private admins:Admin,private router: Router
  ) { }

  onImageSelected(event: Event,type:any): void {
    const fileInput = event.target as HTMLInputElement;
    if (!fileInput.files || fileInput.files.length === 0) return;

    const file = fileInput.files[0];

    if (!file.type.startsWith('image/')) {
      alert('Please select a valid image file.');
      return;
    }
    this.formData.set('imageFile', file);
    this.service.UploadImage(this.formData).subscribe(res=>{
      if(type == "affiche")
     this.movieaffiche=res
      else
        this.moviecover=res


    })
    const reader = new FileReader();
    reader.onload = () => {
      if(type == "affiche")
      this.imagePreview = reader.result;
      else
        this.caverPreview=reader.result;
    };
    reader.readAsDataURL(file);
  }

  AddFilm() {
    this.f.affiche = this.movieaffiche
    this.f.cover=this.moviecover;
    this.f.rating= this.currentRating;
    if (this.f.datesortie == "" || this.f.affiche == "" || this.f.trailer == "") {
      alert("Check your informations")
    } else {

      this.admins.AddFilm(this.f).subscribe(res => {
        this.router.navigate(['/cinemate/home']);
      });

    }
  }

  onRatingUpdated(newRating: number): void {
    this.currentRating = newRating;

  }


}
