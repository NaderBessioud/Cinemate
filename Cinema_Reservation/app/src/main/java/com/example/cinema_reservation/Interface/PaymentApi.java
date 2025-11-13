package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.PaymentResponse;

import retrofit2.Call;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface PaymentApi {
    @POST("/cinemate/user/create-payment-intent")
    Call<PaymentResponse> createPaymentIntent(@Query("amount") long amount);
}
