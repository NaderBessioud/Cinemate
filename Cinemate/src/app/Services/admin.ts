import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {ImageResponse} from '../Entities/image-response';
import {Film} from '../Entities/Film';
import {Cinema} from '../Entities/cinema';
import {Salle} from '../Entities/salle';
import {Presentation} from '../Entities/presentation';
import {MonthRevenue} from '../Entities/month-revenue';
import {FilmRevenue} from '../Entities/film-revenue';
import {RevenueByDayAndTime} from '../Entities/revenue-by-day-and-time';
import {Reservation} from '../Entities/reservation';

@Injectable({
  providedIn: 'root'
})
export class Admin {
  URL = "http://localhost:8080/cinemate/admin/"
  constructor(private http:HttpClient) { }


  AddFilm(film:Film){
    return this.http.post(this.URL+ "addFilm",film);
  }

  UpdateFilm(film:Film){
    return this.http.put(this.URL+ "updateFilm",film);
  }

  DeleteFilm(id:any):Observable<boolean>{
    return this.http.delete<boolean>(this.URL+ "deleteFilm", {params:{id:id}});
  }

  GetAllFilm():Observable<Film[]>{
    return this.http.get<Film[]>(this.URL+ "getFilms", { headers: { 'Cache-Control': 'no-cache' }});
  }

  GetFilmById(id:any):Observable<Film>{
    return this.http.get<Film>(this.URL+ "getFilmById",{params:{id:id}});
  }

  AddCinema(cinema:Cinema){
    return this.http.post(this.URL+ "addCinema",cinema);
  }

  UpdateCinema(cinema:Cinema){
    return this.http.put(this.URL+ "updateCinema",cinema);
  }

  GetCinemaById(id:any):Observable<Cinema>{
    return this.http.get<Cinema>(this.URL+ "getCinemaById",{params:{id:id}});
  }

  DeleteCinema(id:any):Observable<boolean>{
    return this.http.delete<boolean>(this.URL+ "deleteCinema", {params:{id:id}});
  }

  GetAllCinemas():Observable<Cinema[]>{
    return this.http.get<Cinema[]>(this.URL+ "getAllCinema");
  }


  GetAvaibleCinemas(date:any,time:any):Observable<Cinema[]>{
    return this.http.get<Cinema[]>(this.URL+ "avaibleCinema",{params:{date:date,time:time}});
  }

  GetAvaibleSalleByCinemas(id:any,date:any,time:any):Observable<Salle[]>{
    return this.http.get<Salle[]>(this.URL+ "getAvaibleSallesByCiname",{params:{id:id,date:date,time:time}});
  }

  GetAvaibleCinemasWithUpdate(id:any,date:any,time:any):Observable<Cinema[]>{
    return this.http.get<Cinema[]>(this.URL+ "avaibleCinemaWithUpdate",{params:{id:id,date:date,time:time}});
  }

  GetAvaibleSalleByCinemasWithUpdate(idp:any,id:any,date:any,time:any):Observable<Salle[]>{
    return this.http.get<Salle[]>(this.URL+ "getAvaibleSallesByCinameWithUpdate",{params:{idp:idp,id:id,date:date,time:time}});
  }

  AddPresentation(pres:Presentation){
    return this.http.post(this.URL+ "addPres",pres);
  }

  GetSalleById(id:any):Observable<Salle>{
    return this.http.get<Salle>(this.URL+ "getSalleById",{params:{id:id}});
  }

  AddSalle(salle:Salle){
    return this.http.post(this.URL + "addSalle",salle)
  }

  GetAllPresentation():Observable<Presentation[]>{
    return this.http.get<Presentation[]>(this.URL + "getAllPres")
  }

  UpdatePresentation(presentation:Presentation){
    return this.http.put(this.URL + "updatePres",presentation)
  }

  GetPresentationById(id:any):Observable<Presentation>{
    return this.http.get<Presentation>(this.URL + "getPresById",{params:{id:id}});
  }

  DeletePres(id:any){
    return this.http.delete(this.URL + "deletePres",{params:{id:id}});
  }


  getRevenueByMonth():Observable<number[]>{
    return this.http.get<number[]>(this.URL + "getRevenueByMonth");
  }

  getTop5FilmRevenue():Observable<FilmRevenue[]>{
    return this.http.get<FilmRevenue[]>(this.URL + "getTop5FilmRevenue");
  }

  getTop5CinemaRevenue():Observable<FilmRevenue[]>{
    return this.http.get<FilmRevenue[]>(this.URL + "getTop5CinemaRevenue");
  }

  getRevenueByFilmCat():Observable<FilmRevenue[]>{
    return this.http.get<FilmRevenue[]>(this.URL + "getRevenueByFilmCat");
  }

  getRevenueByDayAndTime():Observable<RevenueByDayAndTime[]>{
    return this.http.get<RevenueByDayAndTime[]>(this.URL + "getRevenueByDayAndTime");
  }

  getTodayPresentation():Observable<Presentation[]>{
    return this.http.get<Presentation[]>(this.URL + "getTodayPres")
  }

  getLastMonthRevenue():Observable<number>{
    return this.http.get<number>(this.URL + "getLastMonthRevenue")
  }

  getLastMonthNbShows():Observable<number>{
    return this.http.get<number>(this.URL + "getLastMonthNbShows")
  }

  getLastMonthNbUser():Observable<number>{
    return this.http.get<number>(this.URL + "getLastMonthNbUser")
  }









}
