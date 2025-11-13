import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {Reservation} from '../Entities/reservation';

@Injectable({
  providedIn: 'root'
})
export class TicketService {

  URL = "http://localhost:8080/cinemate/ticketgeneration/"
  constructor(private http:HttpClient) { }


  loadTicketPdf(url:any,seat:any): Observable<Blob> {
    return this.http.get(this.URL + "/generateticket", {params:{url:url,seat:seat}, responseType: 'blob' });

  }

  getReservationbyUrl(url:any):Observable<Reservation>{
    return this.http.get<Reservation>(this.URL + "/getReservationByUrl",{params:{url:url}});
  }



}
