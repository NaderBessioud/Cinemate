package com.example.cinema_reservation.Beans;

import java.util.Date;
import java.util.List;

public class ReservationDetails {
    private long idp;
    private String movietitle;
    private String movieimg;
    private Date date;
    private String time;
    private String cinema;
    private String salle;
    private List<Chaise> seats;

    public long getIdp() {
        return idp;
    }

    public void setIdp(long idp) {
        this.idp = idp;
    }

    public String getMovietitle() {
        return movietitle;
    }

    public void setMovietitle(String movietitle) {
        this.movietitle = movietitle;
    }

    public String getMovieimg() {
        return movieimg;
    }

    public void setMovieimg(String movieimg) {
        this.movieimg = movieimg;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getCinema() {
        return cinema;
    }

    public void setCinema(String cinema) {
        this.cinema = cinema;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public List<Chaise> getSeats() {
        return seats;
    }

    public void setSeats(List<Chaise> seats) {
        this.seats = seats;
    }
}
