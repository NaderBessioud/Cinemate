package com.example.cinema_reservation.Interface;



import com.example.cinema_reservation.Beans.Imgresponse;
import com.example.cinema_reservation.Beans.JwtAuthenticationResponse;
import com.example.cinema_reservation.Beans.User;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;


public interface Gestion_auth {
    @GET("/cinemate/auth/signin")
    Call<JwtAuthenticationResponse> login(@Query("email") String username,
                                          @Query("password") String password);

    @GET("/cinemate/auth/signinWithFb")
    Call<JwtAuthenticationResponse> loginWithFb(@Query("accesstoken") String accesstoken);

    @POST("/cinemate/auth/registerWithFb")
    Call<JwtAuthenticationResponse> registerWithFb(@Query("accesstoken") String accesstoken);

    @GET("/cinemate/auth/signinWithGoogle")
    Call<JwtAuthenticationResponse> loginWithGoogle(@Query("accesstoken") String accesstoken);

    @POST("/cinemate/auth/registerWithGoogle")
    Call<JwtAuthenticationResponse> registerWithGoogle(@Query("accesstoken") String accesstoken);


    @GET("/cinemate/auth/getUserById")
    Call<User> getUserById(@Query("idu") long idu);

    @GET("/cinemate/auth/CheckUsername")
    Call<ResponseBody> CheckName(@Query("username") String username);
    @GET("/cinemate/auth/CheckEmail")
    Call<ResponseBody> CheckEmail(@Query("email") String email);
    @POST("/cinemate/auth/signupUser")
    Call<ResponseBody> AddUser(@Body User user);
    @GET("/cinemate/auth/CheckCin")
    Call<Boolean> CheckCIN(@Query("cin") String cin);

    @Multipart
    @POST("/cinemate/auth/uploadImageForMobile")
    Call<Imgresponse> uploadImage(@Part MultipartBody.Part imageFile);
}
