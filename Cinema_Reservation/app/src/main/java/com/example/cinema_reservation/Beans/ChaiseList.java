package com.example.cinema_reservation.Beans;

import com.example.cinema_reservation.Beans.Chaise;

import java.util.ArrayList;
import java.util.List;

public class ChaiseList {
    private List<Chaise> ListeChaises;

    public ChaiseList(List<Chaise> listeChaises) {
        ListeChaises = listeChaises;
    }

    public ChaiseList() {
        ListeChaises=new ArrayList<>();
    }

    public void Clear(){
        this.ListeChaises.clear();
    }

    public List<Chaise> getListeChaises() {
        return ListeChaises;
    }

    public void setListeChaises(List<Chaise> listeChaises) {
        ListeChaises = listeChaises;
    }
}
