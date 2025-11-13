package com.example.cinema_reservation.Beans;

import java.util.List;

public class Reservation {

    private long id;
    private User userres;
    private List<Chaise>  chaiseres;
    private Presentation presres;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUserres() {
        return userres;
    }

    public void setUserres(User userres) {
        this.userres = userres;
    }

    public List<Chaise> getChaiseres() {
        return chaiseres;
    }

    public void setChaiseres(List<Chaise> chaiseres) {
        this.chaiseres = chaiseres;
    }

    public Presentation getPresres() {
        return presres;
    }

    public void setPresres(Presentation presres) {
        this.presres = presres;
    }
}
