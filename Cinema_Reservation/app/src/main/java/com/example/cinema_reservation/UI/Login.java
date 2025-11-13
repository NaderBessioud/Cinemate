package com.example.cinema_reservation.UI;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.cinema_reservation.Beans.FcmTokenRequest;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.JwtAuthenticationResponse;
import com.example.cinema_reservation.Beans.User;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Gestion_Api;
import com.example.cinema_reservation.Interface.Gestion_auth;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.FirebaseMessaging;


import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

import io.github.muddz.styleabletoast.StyleableToast;
import retrofit2.Call;
import retrofit2.Callback;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Login extends AppCompatActivity {
    EditText EUser,EPass;
    Button BtnLog;
    ImageButton BtnRegistre;
    LinearLayout fbButton,ggButton;
    private static final String BASE_URL = "http://192.168.1.2:8080/";
    private CallbackManager callbackManager;

    private static final int RC_SIGN_IN = 9001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);




        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if(ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)  != PackageManager.PERMISSION_GRANTED){
                ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.POST_NOTIFICATIONS},101);
            }
        }












        callbackManager = CallbackManager.Factory.create();




        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken("866201557957-ck2l14b8et8ss15288in93gcpsfgdnee.apps.googleusercontent.com") // Replace with your Client ID
                .requestEmail()
                .build();

        GoogleSignInClient googleSignInClient = GoogleSignIn.getClient(this, gso);
        EUser=(EditText) findViewById(R.id.EUser);
        EPass=(EditText) findViewById(R.id.EPass);
        BtnLog=(Button)findViewById(R.id.BtnLog);
        BtnRegistre=(ImageButton) findViewById(R.id.btRegister);
        fbButton = findViewById(R.id.fbcustombutton);
        ggButton = findViewById(R.id.Googlecustombutton);
        if(getIntent() != null){
            if((getIntent().hasExtra("username")) && (getIntent().hasExtra("pass"))){
                EUser.setText(getIntent().getStringExtra("username").toString());
                EPass.setText(getIntent().getStringExtra("pass").toString());
            }
        }
        BtnLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                System.out.println("we are here");
               Chek(EUser.getText().toString(),EPass.getText().toString());

            }
        });
        BtnRegistre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Login.this,Register.class);
                startActivity(intent);

            }
        });
        LoginManager.getInstance().registerCallback(callbackManager,
                new FacebookCallback<LoginResult>() {
                    @Override
                    public void onSuccess(LoginResult loginResult) {
                        String accessToken = loginResult.getAccessToken().getToken();
                        Gestion_auth service = ApiClient.getClient(Login.this).create(Gestion_auth.class);

                        Call<JwtAuthenticationResponse> call=service.loginWithFb(accessToken);
                        call.enqueue(new Callback<JwtAuthenticationResponse>() {
                            @Override
                            public void onResponse(Call<JwtAuthenticationResponse> call, Response<JwtAuthenticationResponse> response) {
                                try {

                                    Intent intent;
                                    if(response.body() != null){
                                        JwtAuthenticationResponse authResponse = response.body();
                                        User user = authResponse.getUser();
                                        String token = authResponse.getToken();
                                        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                                        prefs.edit().putString("jwt_token", token).apply();
                                        prefs.edit().putInt("idu", user.getId()).apply();
                                        sendFCMTokenToServer(user.getId());
                                        if(user.getType().equals("User")){
                                            intent=new Intent(Login.this,MainActivity.class);
                                            intent.putExtra("username",user.getEmail());
                                            startActivity(intent);
                                        }
                                        else{
                                            intent=new Intent(Login.this,AdminFilm.class);
                                            startActivity(intent);
                                        }

                                    }

                                    else{
                                        StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();

                                    }

                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }

                            @Override
                            public void onFailure(Call<JwtAuthenticationResponse> call, Throwable t) {
                                StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();

                            }
                        });
                    }

                    @Override
                    public void onCancel() {
                        // App code
                    }

                    @Override
                    public void onError(FacebookException exception) {
                        // App code
                    }
                });

        fbButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                LoginManager.getInstance().logInWithReadPermissions(Login.this, Arrays.asList("public_profile", "email"));
            }
        });

        ggButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signInIntent = googleSignInClient.getSignInIntent();
                startActivityForResult(signInIntent, RC_SIGN_IN);
            }
        });

    }
    public void Chek(String U,String P){
        try{

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            Gestion_auth service = retrofit.create(Gestion_auth.class);
            Call<JwtAuthenticationResponse> call=service.login(U,P);
               call.enqueue(new Callback<JwtAuthenticationResponse>() {
                   @Override
                   public void onResponse(Call<JwtAuthenticationResponse> call, Response<JwtAuthenticationResponse> response) {
                       try {

                           Intent intent;
                           if(response.body() != null){
                               System.out.println("en train de login1");
                               JwtAuthenticationResponse authResponse = response.body();
                               User user = authResponse.getUser();
                               String token = authResponse.getToken();
                               SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                               prefs.edit().putString("jwt_token", token).apply();
                               prefs.edit().putInt("idu", user.getId()).apply();
                               sendFCMTokenToServer(user.getId());

                               if(user.getType().equals("User")){
                                   intent=new Intent(Login.this,MainActivity.class);
                                   intent.putExtra("username",user.getEmail());
                                   startActivity(intent);
                               }
                               else{
                                   intent=new Intent(Login.this,AdminFilm.class);
                                   startActivity(intent);
                               }





                           }

                           else{
                               StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();

                           }

                       } catch (Exception e) {
                           e.printStackTrace();
                       }
                   }

                   @Override
                   public void onFailure(Call<JwtAuthenticationResponse> call, Throwable t) {

                       StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();


                   }


               });

        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == RC_SIGN_IN) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                String idToken = account.getIdToken();
                Gestion_auth service = ApiClient.getClient(Login.this).create(Gestion_auth.class);

                Call<JwtAuthenticationResponse> call=service.loginWithGoogle(idToken);
                call.enqueue(new Callback<JwtAuthenticationResponse>() {
                    @Override
                    public void onResponse(Call<JwtAuthenticationResponse> call, Response<JwtAuthenticationResponse> response) {
                        try {

                            Intent intent;
                            if(response.body() != null){
                                JwtAuthenticationResponse authResponse = response.body();
                                User user = authResponse.getUser();
                                String token = authResponse.getToken();
                                SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                                prefs.edit().putString("jwt_token", token).apply();
                                prefs.edit().putInt("idu", user.getId()).apply();
                                sendFCMTokenToServer(user.getId());



                                if(user.getType().equals("User")){
                                    intent=new Intent(Login.this,MainActivity.class);
                                    intent.putExtra("username",user.getEmail());
                                    startActivity(intent);
                                }
                                else{
                                    intent=new Intent(Login.this,AdminFilm.class);
                                    startActivity(intent);
                                }

                            }

                            else{
                                StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(Call<JwtAuthenticationResponse> call, Throwable t) {
                        StyleableToast.makeText(Login.this,"Email or password incorrect",R.style.FailureToast).show();

                    }
                });



            } catch (ApiException e) {
                e.printStackTrace();
                Toast.makeText(this, "Google sign-in failed", Toast.LENGTH_SHORT).show();
            }
        }
        else{
            System.out.println("9a3ed");
            callbackManager.onActivityResult(requestCode, resultCode, data);
            super.onActivityResult(requestCode, resultCode, data);
        }

    }




    private void checkFCMPorts() {
        String host = "mtalk.google.com";
        int[] ports = {5228, 5229, 5230};

        new Thread(() -> {
            for (int port : ports) {
                try (Socket socket = new Socket()) {
                    socket.connect(new InetSocketAddress(host, port), 2000);
                    Log.d("FCM_PORT", host + ":" + port + " is reachable");
                } catch (IOException e) {
                    Log.e("FCM_PORT", host + ":" + port + " NOT reachable", e);
                }
            }
        }).start();
    }

    public void sendFCMTokenToServer(int idu){
        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);

        String fcmtoken=prefs.getString("fcm_token","");
        if(fcmtoken != ""){
            Gestion_Api apiService = ApiClient.getClient(this).create(Gestion_Api.class);
            Call<Void> call1 = apiService.registerFcmToken(new FcmTokenRequest(fcmtoken,idu));
            call1.enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if(response.isSuccessful()){
                        Log.d("FCM", "Token sent to server successfully");
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    Log.e("FCM", "Failed to send token to server", t);
                }
            });
        }

    }


}
