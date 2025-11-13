package com.example.cinema_reservation.Beans;

public class Salle {

    private long id;
    private String libelle;
    private int nbplaces;
    private Cinema cinemas;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getNbplaces() {
        return nbplaces;
    }

    public void setNbplaces(int nbplaces) {
        this.nbplaces = nbplaces;
    }

    public Cinema getCinemas() {
        return cinemas;
    }

    public void setCinemas(Cinema cinemas) {
        this.cinemas = cinemas;
    }
}
