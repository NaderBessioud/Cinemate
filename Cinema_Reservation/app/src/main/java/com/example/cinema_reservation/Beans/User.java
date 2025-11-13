package com.example.cinema_reservation.Beans;

public class User {
    private int id;
    private String image;
    private String nom;
    private String password;
    private String email;
    private String cin;
    private String phone;
    private String phonecode;
    private String type;

    public User( String nom, String password, String email,String cin,String phone,String code) {
       this.cin=cin;
        this.nom = nom;
        this.password = password;
        this.email = email;
        this.phone=phone;
        this.phonecode=code;

    }

    public User(int id,String image, String nom, String email, String cin, String phone,String code) {
        this.id=id;
        this.image = image;
        this.nom = nom;

        this.email = email;
        this.cin = cin;
        this.phone = phone;
        this.phonecode=code;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }



    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhonecode() {
        return phonecode;
    }

    public void setPhonecode(String phonecode) {
        this.phonecode = phonecode;
    }
}
