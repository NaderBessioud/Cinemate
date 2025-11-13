package com.example.cinema_reservation.Interface;

import com.example.cinema_reservation.Beans.User;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface Crud_User {

    @GET("/cinemate/user/getUserById")
    Call<User> getUserById(@Query("idu") long idu);

    @GET("/cinemate/user/CheckOldPass")
    Call<Boolean> CheckOldPass(@Query("idu") long idu,@Query("pass") String pass);



    @PUT("/cinemate/user/UpdateUserPass")
    Call<ResponseBody> UpdateUserPass(@Query("idu") long idu,@Query("pass") String pass);

    @PUT("/cinemate/user/UpdateUser")
    Call<ResponseBody> UpdateUser(@Body User user);
}
