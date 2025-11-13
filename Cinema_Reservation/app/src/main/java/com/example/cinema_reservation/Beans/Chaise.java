package com.example.cinema_reservation.Beans;

import java.util.Objects;

public class Chaise {
    private int id;
    private int num;
    private String rang;
    private int Icon;

    public Chaise(int num, String rang) {
        this.num = num;
        this.rang = rang;
    }

    public Chaise(int num, String rang, int icon) {
        this.num = num;
        this.rang = rang;
        Icon = icon;
    }





    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRang() {
        return rang;
    }

    public void setRang(String rang) {
        this.rang = rang;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getIcon() {
        return Icon;
    }

    public void setIcon(int icon) {
        Icon = icon;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Chaise)) return false;
        Chaise chaise = (Chaise) o;
        return getNum() == chaise.getNum() &&
                getRang().equals(chaise.getRang());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNum(), getRang());
    }
}
