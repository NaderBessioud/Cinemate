package com.example.cinema_reservation.Beans;

import java.util.Date;

public class Showtime {
    private int idp;
    private Date date;
    private String time;
    public Showtime(Date date, String time) {

        this.date = date;
        this.time = time;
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

    public int getIdp() {
        return idp;
    }

    public void setIdp(int idp) {
        this.idp = idp;
    }
}
