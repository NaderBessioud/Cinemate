package com.example.cinema_reservation.Beans;

import java.util.List;

public class Cinemashowtimes {
    private Cinema cinema;
    private List<Showtime> showtimes;



    public Cinemashowtimes(Cinema cinema, List<Showtime> showtimes) {

        this.cinema = cinema;
        this.showtimes = showtimes;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public void setCinema(Cinema cinema) {
        this.cinema = cinema;
    }

    public List<Showtime> getShowtimes() {
        return showtimes;
    }

    public void setShowtimes(List<Showtime> showtimes) {
        this.showtimes = showtimes;
    }


}
