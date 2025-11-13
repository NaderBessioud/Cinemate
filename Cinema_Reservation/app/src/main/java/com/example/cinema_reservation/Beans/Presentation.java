package com.example.cinema_reservation.Beans;

import java.util.Date;

public class Presentation {
    private int id;
    private Date date;
    private String heure;
    private Salle sallepres;
    private Film filmpres;
    private int nbpdispo;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public Salle getSallepres() {
        return sallepres;
    }

    public void setSallepres(Salle sallepres) {
        this.sallepres = sallepres;
    }

    public Film getFilmpres() {
        return filmpres;
    }

    public void setFilmpres(Film filmpres) {
        this.filmpres = filmpres;
    }

    public int getNbpdispo() {
        return nbpdispo;
    }

    public void setNbpdispo(int nbpdispo) {
        this.nbpdispo = nbpdispo;
    }
}
