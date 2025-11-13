package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.Chaise;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.ReservationDetails;


import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface Reservation {
    @POST("/cinemate/user/Reserver")
    Call<ResponseBody> ChangerEtat(@Body List<Chaise> seats,
                                   @Query("idp") int idp,

                                   @Query("idu") int idu);
    @GET("/cinemate/user/CheckRes")
    Call<List<Chaise>> GetReservedChaises(
            @Query("idp") int idp
            );

    @GET("/cinemate/user/ReservationByUser")
    Call<List<ReservationDetails>> GetReservationByUser(
            @Query("idu") int idu
    );

    @DELETE("/cinemate/user/CancelRes")
    Call<Boolean> CancelRes(
            @Query("idr") long idr
    );


}
