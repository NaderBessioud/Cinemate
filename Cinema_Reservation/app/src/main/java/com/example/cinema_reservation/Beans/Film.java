package com.example.cinema_reservation.Beans;



public class Film {
    private int id;
    private String titre;
    private String affiche;
    private String cover;
    private String trailer;
    private float rating;
    private String cat;
    private long datesortie;



    public Film() {
    }



    public Film(int id, String titre, String affiche, String cover, String trailer) {
        this.id = id;
        this.titre = titre;
        this.affiche = affiche;
        this.cover = cover;
        this.trailer = trailer;

    }

    public Film(String titre, String affiche, String cover) {
        this.titre = titre;
        this.affiche = affiche;
        this.cover = cover;
    }

    public Film(String titre, String affiche) {
        this.titre = titre;
        this.affiche = affiche;
    }



    public Film(int id, String titre, String affiche) {
        this.id = id;
        this.titre = titre;
        this.affiche = affiche;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }



    public String getAffiche() {
        return affiche;
    }

    public void setAffiche(String affiche) {
        this.affiche = affiche;
    }






    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }


    public String getTrailer() {
        return trailer;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getCat() {
        return cat;
    }

    public void setCat(String cat) {
        this.cat = cat;
    }

    public long getDatesortie() {
        return datesortie;
    }

    public void setDatesortie(long datesortie) {
        this.datesortie = datesortie;
    }
}