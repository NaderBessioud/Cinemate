package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.Cinemashowtimes;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.Presentation;
import com.example.cinema_reservation.Beans.Salle;
import com.example.cinema_reservation.Beans.SalleAndNbPlaces;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface Crud_Presentation {

    @GET("/cinemate/user/getPresByFilm")
    Call<List<Cinemashowtimes>> getPresByFilm(@Query("idf") int idf);

    @GET("/cinemate/user/getPresByFilmAndDate")
    Call<List<Cinemashowtimes>> getPresByFilmAndDate(@Query("idf") int idf,@Query("datep") String date);

    @GET("/cinemate/user/getPresByid")
    Call<Presentation> getPres(@Query("idp") int idp);

    @GET("/cinemate/user/getSalleByPres")
    Call<SalleAndNbPlaces> getSalleByPres(@Query("idp") int idp);
}
