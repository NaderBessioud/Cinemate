import { Component } from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {Admin} from '../../Services/admin';
import {Reservation} from '../../Entities/reservation';
import {TicketService} from '../../Services/ticket-service';

@Component({
  selector: 'app-tickets-generator',
  imports: [],
  templateUrl: './tickets-generator.html',
  styleUrl: './tickets-generator.scss'
})
export class TicketsGenerator {
  constructor(private route: ActivatedRoute,private service:TicketService) {}
  url: string = '';
  ngOnInit(): void {
    this.url = this.route.snapshot.paramMap.get('url') || '';
    this.service.getReservationbyUrl(this.url).subscribe(res=>{
      for( let s  of res.chaiseres){
        let seat=s.rang+s.num
        this.service.loadTicketPdf(this.url, seat).subscribe((pdfBlob: Blob) =>{
          const blob = new Blob([pdfBlob], { type: 'application/pdf' });
          const pdfUrl = URL.createObjectURL(blob);
          window.open(pdfUrl);
        });
      }
    })
  }

}
