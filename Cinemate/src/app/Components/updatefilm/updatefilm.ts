import { Component } from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';
import {Admin} from '../../Services/admin';
import {Film} from '../../Entities/Film';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {NgIf} from '@angular/common';
import {Userservice} from '../../Services/userservice';

import { RmNgStarRatingComponent } from 'rm-ng-star-rating';

@Component({
  selector: 'app-updatefilm',
  imports: [
    FormsModule,
    NgIf,
    ReactiveFormsModule,
    RmNgStarRatingComponent
  ],
  templateUrl: './updatefilm.html',
  styleUrl: './updatefilm.scss'
})
export class Updatefilm {
  f:Film=new Film()
  formData: FormData = new FormData();
  movieaffiche=""
  moviecover=""
  value :any;
  currentRating: number = 0;

  imagePreview: string | ArrayBuffer | null = null;
  caverPreview: string | ArrayBuffer | null = null;
  constructor(private route: ActivatedRoute,private service:Admin,
              private uService:Userservice,private router: Router) {}

  ngOnInit() {
    this.value=3
    this.route.paramMap.subscribe(params => {
      const id = params.get('id');
      this.service.GetFilmById(id).subscribe(film => {
        this.f = film;

        this.currentRating=film.rating
        this.uService.DownloadImage(film.cover).subscribe(img=>{
          this.caverPreview=img

        })

        this.uService.DownloadImage(film.affiche).subscribe(img=>{
          this.imagePreview=img

        })
      })
    });

  }

  UpdateFilm() {
    if(this.movieaffiche != ""){
      this.f.affiche = this.movieaffiche
    }
    if(this.moviecover != ""){
      this.f.cover=this.moviecover;
    }
    this.f.rating=this.currentRating;

    if (this.f.datesortie == "" || this.f.affiche == "" || this.f.trailer == "") {
      alert("Check your informations")
    } else {

      this.service.UpdateFilm(this.f).subscribe()
      this.router.navigate(['/cinemate/home']);
    }
  }

  onImageSelected(event: Event,type:any): void {
    const fileInput = event.target as HTMLInputElement;
    if (!fileInput.files || fileInput.files.length === 0) return;

    const file = fileInput.files[0];

    if (!file.type.startsWith('image/')) {
      alert('Please select a valid image file.');
      return;
    }
    this.formData.set('imageFile', file);
    this.uService.UploadImage(this.formData).subscribe(res=>{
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
  onRatingUpdated(newRating: number): void {
    this.currentRating = newRating;

  }


}
