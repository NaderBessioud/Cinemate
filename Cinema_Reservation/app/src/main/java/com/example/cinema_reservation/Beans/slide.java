package com.example.cinema_reservation.Beans;

public class slide {
    private int Image;
    private String title;
    private String link;

    public slide(int image, String title,String Link) {
        Image = image;
        this.title = title;
        this.link=Link;
    }

    public int getImage() {
        return Image;
    }

    public void setImage(int image) {
        Image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
