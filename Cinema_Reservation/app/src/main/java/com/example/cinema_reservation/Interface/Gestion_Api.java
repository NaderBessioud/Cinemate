package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.FcmTokenRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface Gestion_Api {

    @POST("/cinemate/user/sendtokenfirebase")
    Call<Void> registerFcmToken(@Body FcmTokenRequest tokenRequest);
}
