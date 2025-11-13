import { Component } from '@angular/core';
import {FormsModule, ReactiveFormsModule} from "@angular/forms";
import {IonIcon} from "@ionic/angular/standalone";

import { NgApexchartsModule } from 'ng-apexcharts';
import {
  ApexAxisChartSeries,
  ApexChart,
  ApexXAxis,
  ApexTitleSubtitle,
  ApexStroke,
  ApexPlotOptions,
  ApexResponsive,
  ApexNonAxisChartSeries
} from 'ng-apexcharts';
import {Admin} from '../../Services/admin';
import {MonthRevenue} from '../../Entities/month-revenue';
import {FilmRevenue} from '../../Entities/film-revenue';
import {RevenueByDayAndTime} from '../../Entities/revenue-by-day-and-time';
import {Presentation} from '../../Entities/presentation';
import {DatePipe, NgForOf, NgIf} from '@angular/common';

@Component({
  selector: 'app-dashbord',
  imports: [
    FormsModule,
    IonIcon,
    ReactiveFormsModule,
    NgApexchartsModule,
    NgForOf,
    DatePipe,
    NgIf
  ],
  templateUrl: './dashbord.html',
  styleUrl: './dashbord.scss'
})
export class Dashbord {

  presentations:Presentation[]=[]
  revenue=0;
  nbuser=0;
  nbshows=0;
  today="";
  selectedTab = 0;

  private darkTheme = {
    background: 'transparent',
    foreColor: '#E0E0E0',
    toolbar: { show: true,  tools: {
        download: true,   // ✅ show download (PNG, SVG, CSV)
        selection: false, // ❌ hide selection
        zoom: false,       // ✅ show zoom
        zoomin: true,     // ✅ show zoom in
        zoomout: true,    // ✅ show zoom out
        pan: false,       // ❌ hide pan
        reset: false      // ❌ hide reset
      } },
    tooltip: {
      enabled: true,
      theme: 'dark', // tooltip background becomes dark
      style: { color: '#fff' }
    }

  };
  private linkElement?: HTMLLinkElement;

  constructor(private service:Admin) {
  }

  ngOnInit(): void {
    this.initStat();
    this.initPres();
    this.initHeatMap();
    this.initDonutChart();
    this.initLineChart();
    this.initBarCharts();
    this.today = new Date().toString();
    this.linkElement = document.createElement('link');
    this.linkElement.rel = 'stylesheet';
    this.linkElement.href = 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css';
    document.head.appendChild(this.linkElement);

  }
  ngOnDestroy() {
    if (this.linkElement) {
      document.head.removeChild(this.linkElement);
    }
  }
  // === LINE CHART ===
  lineChartSeries: ApexAxisChartSeries = [
    { name: 'Revenue', data: [31, 40, 28, 51, 42, 109, 100] }
  ];
  lineChartDetails: ApexChart = { ...this.darkTheme, type: 'line', height: 300 };
  lineChartXAxis: ApexXAxis = { categories: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec']
  };
  lineChartStroke: ApexStroke = { curve: 'smooth' };

  // === BAR CHART ===

  barChartDetails: ApexChart = {  ...this.darkTheme,type: 'bar', height: 300 };

  barChartSeries: ApexAxisChartSeries = [
    { name: 'Revenue', data: [44, 55, 41, 67, 22, 43] }
  ];
  barChartXAxis: ApexXAxis = { categories: ['Laptop', 'Phone', 'Tablet', 'TV', 'Watch', 'Other'] };

  CinemaBarChartSeries: ApexAxisChartSeries = [
    { name: 'Revenue', data: [44, 55, 41, 67, 22, 43] }
  ];
  CinemaBarChartXAxis: ApexXAxis = { categories: ['Laptop', 'Phone', 'Tablet', 'TV', 'Watch', 'Other'] };


  barChartPlotOptions: ApexPlotOptions = {
    bar: { borderRadius: 6, columnWidth: '50%' }
  };


  donutChartDetails: ApexChart = { type: 'donut', height: 300 };
  donutSeries: ApexNonAxisChartSeries = [44, 55, 13, 33];
  donutLabels = ['Admins', 'Managers', 'Employees', 'Clients'];
  donutResponsive: ApexResponsive[] = [
    {
      breakpoint: 480,
      options: { chart: { width: 250 }, legend: { position: 'bottom' } }
    }
  ];
  heatmapYAxis: ApexYAxis = {
    labels: {
      style: {
        colors: '#ffffff', // ✅ white text
        fontSize: '13px',
        fontFamily: 'Arial, sans-serif'
      }
    },
    axisBorder: {
      show: true,
      color: '#555' // optional subtle border
    },
    axisTicks: {
      show: true,
      color: '#555'
    }
  };



  // === HEATMAP CHART ===
  heatmapSeries: ApexAxisChartSeries = [
    { name: 'Mon', data: [30, 40, 25, 50, 49, 60, 70] },
    { name: 'Tue', data: [20, 30, 45, 35, 60, 40, 80] },
    { name: 'Wed', data: [25, 40, 35, 60, 30, 50, 70] },
    { name: 'Thu', data: [35, 30, 40, 55, 45, 70, 60] },
    { name: 'Fri', data: [40, 50, 60, 70, 80, 65, 75] }
  ];

  /*heatmapXAxis: ApexXAxis = {
    categories: ['8AM', '9AM', '10AM', '11AM', '12PM', '1PM', '2PM'],
    labels: {
      style: {
        colors: '#fff'
      }
    }
  };*/

  heatmapChart: ApexChart = {
    type: 'heatmap',
    height: 350,
    toolbar: {
      show: true,
      tools: {
        download: true,
        zoom: false,
        zoomin: true,
        zoomout: true,
        selection: false,
        pan: false,
        reset: false
      }
    }
  };

  heatmapTitle: ApexTitleSubtitle = {
    text: 'Weekly Activity Heatmap',
    align: 'center',
    style: { color: '#fff' }
  };

  heatmapXAxis: ApexXAxis = {
    categories: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul'], // X-axis labels
    labels: {
      style: {
        colors: '#E0E0E0', // text color (good for dark background)
        fontSize: '13px'
      }
    },
    axisBorder: {
      color: '#555' // subtle border color for dark mode
    },
    axisTicks: {
      color: '#555'
    }
  };
  heatmapPlotOptions: ApexPlotOptions = {
    heatmap: {
      shadeIntensity: 0.5,
      radius: 4,
      useFillColorAsStroke: true,
      colorScale: {
        ranges: [
          { from: 0, to: 20, color: '#1e3a5f' },
          { from: 21, to: 40, color: '#1f5e75' },
          { from: 41, to: 60, color: '#2c7a99' },
          { from: 61, to: 80, color: '#3fa0b9' },
          { from: 81, to: 100, color: '#5ac0d4' }
        ]
      }
    }
  };

  heatmapLegend: ApexLegend = {
    show: true,
    position: 'bottom', // 'top', 'bottom', 'left', 'right'
    horizontalAlign: 'center',
    labels: {
      colors: '#ffffff' // ✅ white text for dark background
    },

    itemMargin: {
      horizontal: 10,
      vertical: 5
    },
    fontSize: '13px',
    fontWeight: 400
  };

  initLineChart(){
    this.service.getRevenueByMonth().subscribe(res=>{

      this.lineChartSeries=[
        { name: 'Revenue', data: res }
      ];

    })
  }

  initBarCharts(){
  this.service.getTop5FilmRevenue().subscribe(res=>{
    this.barChartSeries= [
      { name: 'Revenue', data: res.map(item => item.revenue) }
    ];

    this.barChartXAxis= { categories: res.map(item => item.film) };


  })

    this.service.getTop5CinemaRevenue().subscribe(resC=>{
      this.CinemaBarChartSeries= [
        { name: 'Revenue', data: resC.map(item => item.revenue) }
      ];

      this.CinemaBarChartXAxis= { categories: resC.map(item => item.film) };
    })
  }

  initDonutChart(){
    this.service.getRevenueByFilmCat().subscribe(res=>{
      this.donutSeries = res.map(item => item.revenue);
      this.donutLabels = res.map(item => item.film);
    })
  }

  initHeatMap(){
    this.service.getRevenueByDayAndTime().subscribe(result=>{
console.log("hhaaaww"+result[2].reservations)
      console.log("hhaaaww"+result[1].reservations)
      this.heatmapSeries  = [
        { name: 'Mon',data: result[0].reservations},
        { name: 'Tue', data: result[1].reservations },
        { name: 'Wed', data: result[2].reservations },
        { name: 'Thu', data: result[3].reservations },
        { name: 'Fri', data: result[4].reservations },
        { name: 'Sat', data: result[5].reservations},
        { name: 'Sun', data: result[6].reservations}
      ];

      this.heatmapXAxis = {
        categories: ['00:00-05:00', '05:00-10:00', '10:00-15:00', '15:00-20:00', '20:00-00:00'],
        labels: {
          style: {
            colors: '#fff'
          }
        }
      };
    })
  }

  initPres(){
    this.service.getTodayPresentation().subscribe(press=>{
      this.presentations=press;
    })
  }

  initStat(){
    this.service.getLastMonthRevenue().subscribe(revenue=>{


      this.revenue=revenue
    });
    this.service.getLastMonthNbShows().subscribe(nbs=>{
      this.nbshows=nbs;
    })

    this.service.getLastMonthNbUser().subscribe(nbu=>{
      this.nbuser=nbu;
    })
  }



}
