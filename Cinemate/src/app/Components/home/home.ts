import {Component, ViewChild} from '@angular/core';

import { heart, star, personCircle } from 'ionicons/icons';
import {addIcons} from 'ionicons';
import {IonHeader, IonIcon, IonTitle} from '@ionic/angular/standalone';
import {IonContent} from '@ionic/angular/standalone';
import {Router, RouterLink} from '@angular/router';
import {Admin} from '../../Services/admin';
import {NgClass, NgFor, NgIf, ViewportScroller} from '@angular/common';
import {Film} from '../../Entities/Film';
import {Cinema} from '../../Entities/cinema';
import {FormsModule} from '@angular/forms';
import {Salle} from '../../Entities/salle';
import {Presentation} from '../../Entities/presentation';
import {MatTableDataSource, MatTableModule} from '@angular/material/table';
import {MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import {MatSort, MatSortModule} from '@angular/material/sort';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';



@Component({
  selector: 'app-home',
  imports: [IonHeader, IonContent, IonTitle, IonIcon, NgIf, NgFor, FormsModule, NgClass,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatIconModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule, RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.scss'
})
export class Home {
  displayedColumns: string[] = ['Movie', 'Place','Salle', 'Date', 'Time', 'actions'];

  dataSource!: MatTableDataSource<Presentation>;
  showToastf=false;
  showToast=false;
  toasttext=""
  movies:Film[]=[]
  moviesgenre:Film[]=[]
  visibleMovies: Film[] = [];
  itemsToShow = 20;
  cinemas:Cinema[]=[];
  date="";
  time="";
  avaibleCinemas:Cinema[]=[];
  avaibleSalles:Salle[]=[];
  salleid:any;
  filmid:any
  cinemaid:any;
  pres:Presentation=new Presentation();
  modalOpened: boolean = false;
  modalSalleOpened=false;
  moviename="";
  cinemaname="";
  sallename="";
  salle:Salle=new Salle();
  presentations:Presentation[]=[];
  salleidforupdate="";
  cinemaidforupdate="";
  ajout=true
  idpres:number=0;
  presentToUpdate:Presentation=new Presentation();
  today: string="";

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private router: Router,private service:Admin,
  private scroller: ViewportScroller) {
    addIcons({ heart, star, personCircle });

  }



  applyFilter(event: Event) {
    const filterValue = (event.target as HTMLInputElement).value.trim().toLowerCase();
    this.dataSource.filter = filterValue;
  }

  ngOnInit(): void {
    this.getAllMovie()
    const now = new Date();
    this.today = now.toISOString().split('T')[0];


    this.getAllCinemas()
    this.getAllPresentation();
  }

  addNewFilm(){
    this.router.navigate(['/cinemate/newfilm']);
  }

  UpdateFilm(id:any){
    this.router.navigate(['/cinemate/updatefilm',id]);
  }

  deleteFilm(id:any){
    this.service.DeleteFilm(id).subscribe((response:any)=>{
      if(response){
        this.movies = this.movies.filter(movie => movie.id !== id);
        this.moviesgenre=this.movies
        this.toasttext="Movie deleted successfully.";
        this.showToast=true;
        setTimeout(() => {
          this.showToast = false;
        }, 3000);
      }
      else{
        this.toasttext="This movie cannot be deleted.";
        this.showToastf=true;
        setTimeout(() => {
          this.showToastf = false;
        }, 3000);
      }

    })
  }

  getAllMovie(){

    this.service.GetAllFilm().subscribe(films=>{
      console.log("from on getAllmovie")
      this.movies=films;
      this.moviesgenre=this.movies
      this.visibleMovies = this.movies.slice(0, this.itemsToShow);
    })
  }

  loadMore(): void {
    this.itemsToShow += 20;
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }
  NewestFilm(){
    this.movies.sort((a, b) => b.datesortie - a.datesortie);
    this.movies.sort((a, b) => b.datesortie - a.datesortie);
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }

  OldestFilm(){

    this.movies.sort((a, b) => a.datesortie - b.datesortie);
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }

  filterByYear(year: number) {
    this.movies = this.movies.filter(movie => movie.datesortie === year);
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }

  onNewestChecked(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.checked) {
      // Call your function here, for example:
      this.NewestFilm();
    }

  }
  onOldestChecked(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.checked) {
      // Call your function here, for example:
      this.OldestFilm();
    }

  }

  onAllChecked(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.checked) {
      // Call your function here, for example:
      this.getAllMovie();
    }
  }

  onYearChange(event: Event) {
    const select = event.target as HTMLSelectElement;
    const selectedValue = select.value;

    if (selectedValue === 'all years') {
      this.getAllMovie();
    } else  {

      const [start, end] = selectedValue.split('-').map(Number);
      this.filterMoviesByYearRange(start, end);
    }
  }

  filterMoviesByYearRange(startYear: number, endYear: number) {
    this.movies = this.movies.filter(movie =>
      movie.datesortie >= startYear && movie.datesortie <= endYear
    );
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }

  onGenreChange(event: Event) {
    const select = event.target as HTMLSelectElement;
    const selectedValue = select.value;

    if (selectedValue === 'all genres') {
      this.getAllMovie();
    } else if (selectedValue=="Sci-fi") {
      this.FilterMoviesWithCat("Science_Fiction");
    }
    else {
      this.FilterMoviesWithCat(selectedValue);
    }
  }

  FilterMoviesWithCat(cat:any){
    cat=cat.toLowerCase();
    this.movies=this.moviesgenre
    this.movies = this.movies.filter(movie => movie.cat.toLowerCase() === cat)
    this.visibleMovies = this.movies.slice(0, this.itemsToShow);
  }
  AddCinema() {
    this.router.navigate(['/cinemate/newCinema']);

  }

  UpdateCinema(id:any) {
    this.router.navigate(['/cinemate/updateCinema',id]);

  }
  DeleteCinema(id:any) {
    this.service.DeleteFilm(id).subscribe((response:any)=>{

        if(response){
          this.cinemas = this.cinemas.filter(cinema => cinema.id !== id);
          this.toasttext="Cinema deleted successfully.";
          this.showToast=true;
          setTimeout(() => {
            this.showToast = false;
          }, 3000);
        }
        else{
          this.toasttext="This cinema cannot be deleted.";
          this.showToastf=true;
          setTimeout(() => {
            this.showToastf = false;
          }, 3000);
        }

    })
  }

  getAllCinemas(){
    this.service.GetAllCinemas().subscribe((response:any)=>{
      this.cinemas = response;
    })
  }

  AddSalle(){
    if(this.salle.nbplaces>338){
      this.toasttext='the maximum number of places is 338.';
      this.showToastf=true;
      setTimeout(() => {
        this.showToastf=false;
      },3000)
    }
    else{
      var c=new Cinema();
      c.id=this.cinemaid;
      this.salle.cinemas=c;
      this.service.AddSalle(this.salle).subscribe();
      this.salle=new Salle();
      this.closeSalleModal();
      this.toasttext='Salle added successfully.';
      this.showToast=true;
      setTimeout(() => {
        this.showToast=false;
      },3000)
    }


  }

  getAvaibleCinema(){

    this.service.GetAvaibleCinemas(this.date,this.time).subscribe(cinemas=>{
      console.log(cinemas)
      this.avaibleCinemas=cinemas;
    })
  }

  getAvaibleSalle(id:any){
    this.service.GetAvaibleSalleByCinemas(id,this.date,this.time).subscribe(salles=>{
      this.avaibleSalles=salles;
    })
  }

  getAvaibleCinemaWithUpdate(id:any){

    this.service.GetAvaibleCinemasWithUpdate(id,this.date,this.time).subscribe(cinemas=>{

      this.avaibleCinemas=cinemas;
    })
  }

  getAvaibleSalleWithUpdate(id:any){


    this.service.GetAvaibleSalleByCinemasWithUpdate(this.idpres,id,this.date,this.time).subscribe(salles=>{
      this.avaibleSalles=salles;
    })
  }

  onCinemaChange(event: Event) {
    const select = event.target as HTMLSelectElement;
    const selectedValue = select.value;
    this.cinemaid=selectedValue;
    this.getCinemaName();
    this.getFilmName()

    if(this.ajout){
      this.getAvaibleSalle(selectedValue);
    }
    else{

      this.getAvaibleSalleWithUpdate(selectedValue);
    }

  }

  onSalleChange(event: Event) {
    const select = event.target as HTMLSelectElement;
    this.salleid= select.value;

    this.getSalleName()

  }

  AddPresentation(){
    if(this.cinemaid =="" || this.time == "" || this.date == "" ){
      alert("Check your informations")
    }
    else {
      var f = new Film();
      var s = new Salle();
      f.id = this.filmid;
      s.id = this.salleid;
      this.pres.filmpres = f;
      this.pres.sallepres = s;
      this.pres.date = this.date;
      this.pres.heure = this.time;

      this.service.AddPresentation(this.pres).subscribe();
      setTimeout(() => {
        this.getAllPresentation();
        this.date = "";
        this.time = "";
        this.cinemaidforupdate = "";
        this.salleidforupdate = ""
      }, 300)


      this.closeModal();
      this.toasttext = this.moviename + " will be presentated in " + this.cinemaname + " " + this.sallename + " on " + this.date + " " + this.time;
      this.showToast = true;
      setTimeout(() => {
        this.showToast = false;
      }, 3000)
    }


  }
  OpenModalAdd(id:any){
    this.date="";
    this.time="";
    this.cinemaidforupdate="";
    this.salleidforupdate=""
    this.ajout=true;
    this.OpenModal(id);
  }

  OpenModal(id:any) {
    this.filmid=id;
    this.modalOpened = true;


  }

  closeModal() {
    this.modalOpened = false;
  }

  OpenSalleModal(id:any) {
    this.cinemaid=id;
    this.modalSalleOpened = true;

  }

  closeSalleModal() {
    this.modalSalleOpened = false;
  }

  onTimeChange(){
    console.log(this.date);
  }

  getFilmName(){
    this.service.GetFilmById(this.filmid).subscribe(movie=>{
      this.moviename=movie.titre
    })
  }

  getCinemaName(){
    this.service.GetCinemaById(this.cinemaid).subscribe(cinema=>{
      this.cinemaname=cinema.libelle
    })
  }

  getSalleName(){
    this.service.GetSalleById(this.salleid).subscribe(salle=>{
      this.sallename=salle.libelle

    })
  }

  OntimeAndDateChange(){
    if(this.date != "" && this.time != ""){
      if(this.ajout){
        this.getAvaibleCinema();
      }
      else{
        this.getAvaibleCinemaWithUpdate(this.idpres)
      }

    }
  }

  getAllPresentation() {
    this.service.GetAllPresentation().subscribe(press => {

      this.presentations = press
      this.dataSource = new MatTableDataSource(this.presentations);
      this.dataSource.filterPredicate = (data, filter: string): boolean => {
        const dataStr = `
    ${data.filmpres?.titre || ''}
    ${data.sallepres?.libelle || ''}
    ${data.sallepres?.cinemas?.libelle || ''}
    ${data.date || ''}
    ${data.heure || ''}
  `.toLowerCase();

        return dataStr.includes(filter);
      };


      this.dataSource.sortingDataAccessor = (item, property) => {
        switch (property) {
          case 'Movie':
            return item.filmpres?.titre || '';
          case 'Place':
            return item.sallepres?.cinemas?.libelle || '';
          case 'Salle':
            return item.sallepres?.libelle || '';
          case 'Date':
            return item.date || '';
          case 'Time':
            return item.heure || '';
          default:
            return (item as any)[property];

        }
      };
      setTimeout(() => {
        this.dataSource.sort = this.sort;
        this.dataSource.paginator = this.paginator;
      });

    })
  }

  isFuture(dateStr: string, timeStr: string): boolean {


    const dateTimeString = `${dateStr}T${timeStr}:00`;
    const combined = new Date(dateTimeString);


    return combined > new Date();
  }

  UpdatePresentation(){
    if(this.cinemaid =="" || this.time == "" || this.date == "" ){
      alert("Check your informations")
    }
    else{
      var s =new Salle();
      s.id=this.salleid;
      this.presentToUpdate.sallepres=s;
      this.presentToUpdate.date=this.date;
      this.presentToUpdate.heure=this.time;

      this.service.UpdatePresentation(this.presentToUpdate).subscribe();
      this.closeModal();
      setTimeout(() => {
        this.getAllPresentation();
        this.date="";
        this.time="";
        this.cinemaidforupdate="";
        this.salleidforupdate=""
      },300)
      this.ajout=true;

      this.toasttext=this.moviename+" will be presentated in "+this.cinemaname+" "+this.sallename+" on "+this.date+" "+this.time;
      this.showToast=true;
      setTimeout(() => {
        this.showToast=false;
      },3000)
    }

  }

  EditPresentation(id:any){
    this.idpres=id;
    this.service.GetPresentationById(id).subscribe(presentation=>{
      this.presentToUpdate=presentation
      this.time=presentation.heure;
      this.date=presentation.date;
      this.getAvaibleCinemaWithUpdate(id);
      this.getAvaibleSalleWithUpdate(presentation.sallepres.cinemas.id);
      setTimeout(() => {

        this.salleidforupdate=presentation.sallepres.id;
        this.cinemaidforupdate = presentation.sallepres.cinemas.id;
        this.cinemaid=presentation.sallepres.cinemas.id;
        this.salleid=presentation.sallepres.id;
        this.getSalleName();
        this.getCinemaName();
        this.getFilmName()

      }, 300);

      this.ajout=false;
      this.OpenModal(presentation.filmpres.id);
    })
  }

  DeletePres(id:any){
    this.service.DeletePres(id).subscribe()
    this.presentations = this.presentations.filter(pres => pres.id !== id);
    this.dataSource=new MatTableDataSource(this.presentations);
    this.toasttext="Presentation deleted Successfully.";
    this.showToast=true;
    setTimeout(() => {
      this.showToast=false;
    },3000)
  }

  scrollToSection(fragment: string) {
    this.router.navigate([], { fragment }).then(() => {
      this.scroller.scrollToAnchor(fragment);
    });
  }
}
