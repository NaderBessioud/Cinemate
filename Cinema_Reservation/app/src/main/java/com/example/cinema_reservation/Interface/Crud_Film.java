package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.Film;


import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface Crud_Film {
    @POST("cinemate/admin/addFilm")
    Call<ResponseBody> AddFilm(@Body Film film);
    @GET("cinemate/admin/deleteFilm")
    Call<Boolean> DeleteFilm(@Query("id") int id);

    @GET("cinemate/user/getFilmByIdWithimages")
    Call<Film> getFilmById(@Query("idf") int id);

    @GET("cinemate/admin/updateFilm")
    Call<ResponseBody> UpdateFilm(@Body Film film);

    @GET("/cinemate/user/getFilms")
    Call<List<Film>> getFilm();



}
