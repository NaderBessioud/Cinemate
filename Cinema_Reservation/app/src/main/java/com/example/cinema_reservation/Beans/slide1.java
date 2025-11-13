package com.example.cinema_reservation.Beans;

import android.widget.ImageView;
import android.widget.TextView;

public class slide1 {
    private int SlImg;
    private String SlTxt;

    public slide1(int slImg, String slTxt) {
        SlImg = slImg;
        SlTxt = slTxt;
    }

    public int getSlImg() {
        return SlImg;
    }

    public void setSlImg(int slImg) {
        SlImg = slImg;
    }

    public String getSlTxt() {
        return SlTxt;
    }

    public void setSlTxt(String slTxt) {
        SlTxt = slTxt;
    }
}
