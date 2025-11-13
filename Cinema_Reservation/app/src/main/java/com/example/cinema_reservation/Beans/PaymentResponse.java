package com.example.cinema_reservation.Beans;

public class PaymentResponse {

    private String clientSecret;

    public PaymentResponse() {} // Default constructor required for Retrofit/Gson

    public PaymentResponse(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }
}
