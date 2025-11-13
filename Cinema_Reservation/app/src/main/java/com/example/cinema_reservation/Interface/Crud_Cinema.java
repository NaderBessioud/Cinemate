package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.Cinema;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface Crud_Cinema {

    @GET("/cinemate/user/getAllCinemas")
    Call<List<Cinema>> getAllCinemas();
}
