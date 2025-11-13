package com.example.cinema_reservation.Beans;

public class JwtAuthenticationResponse {

    private User user;
    private String token;

    public User getUser() {
        return user;
    }

    public String getToken() {
        return token;
    }
}
