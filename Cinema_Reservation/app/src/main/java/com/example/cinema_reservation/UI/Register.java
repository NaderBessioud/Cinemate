package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.cinema_reservation.Beans.FcmTokenRequest;
import com.example.cinema_reservation.Beans.JwtAuthenticationResponse;
import com.example.cinema_reservation.Beans.User;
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
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

import com.hbb20.CountryCodePicker;


import java.io.IOException;
import java.util.Arrays;

import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;

import retrofit2.Response;

public class Register extends AppCompatActivity {
EditText EName,EEmail,EPass,ERPass,ECIN,EPhone;
CountryCodePicker countryCodePicker;
Button BtnReg;
    boolean Name=false;
    boolean Email=false;
    boolean CI=false;
    LinearLayout fbButton,ggButton;
    private CallbackManager callbackManager;
    private static final int RC_SIGN_IN = 9001;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        callbackManager = CallbackManager.Factory.create();
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken("866201557957-ck2l14b8et8ss15288in93gcpsfgdnee.apps.googleusercontent.com") // Replace with your Client ID
                .requestEmail()
                .build();

        GoogleSignInClient googleSignInClient = GoogleSignIn.getClient(this, gso);

        EName=(EditText)findViewById(R.id.EName);
        EEmail=(EditText)findViewById(R.id.EEmail);
        EPass=(EditText)findViewById(R.id.EPassword);
        ERPass=(EditText)findViewById(R.id.ERPassword);
        BtnReg=(Button)findViewById(R.id.BtnReg);
        ECIN=(EditText)findViewById(R.id.ECin);
        EPhone=(EditText)findViewById(R.id.newphoneET);
        fbButton = findViewById(R.id.fbregcustombutton);
        ggButton = findViewById(R.id.Googlerecustombutton);
        countryCodePicker = findViewById(R.id.regcountryCodePicker);
        countryCodePicker.setCountryForPhoneCode(216);

        Name=false;
        Email=false;



            BtnReg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if((Valider(EName.getText().toString()))&&(Valider(EEmail.getText().toString()))
                            &&(Valider(EPass.getText().toString()))&&(Valider(ERPass.getText().toString())) && (Valider(ECIN.getText().toString())))
                    {
                        if (!CheckCin(ECIN.getText().toString())){
                            if(!ChekEmail(EEmail.getText().toString())){
                                if(CheckPass(EPass.getText().toString(),ERPass.getText().toString())){
                                    AddUser(ECIN.getText().toString(),EName.getText().toString(),EEmail.getText().toString(),EPass.getText().toString(),EPhone.getText().toString(),countryCodePicker.getSelectedCountryCodeWithPlus());
                                    Name=false;
                                    Email=false;
                                    Intent intent=new Intent(Register.this,Login.class);
                                    intent.putExtra("username",EEmail.getText().toString());
                                    intent.putExtra("pass",EPass.getText().toString());
                                    startActivity(intent);
                                }
                                else{
                                    StyleableToast.makeText(Register.this,"The 2 passwords are different",R.style.FailureToast).show();

                                }
                            }  else{
                                StyleableToast.makeText(Register.this,"Email already exist",R.style.FailureToast).show();

                            }


                        }
                        else {
                            StyleableToast.makeText(Register.this,"CIN already exist",R.style.FailureToast).show();

                        }


                    }
                }
            });

        LoginManager.getInstance().registerCallback(callbackManager,
                new FacebookCallback<LoginResult>() {
                    @Override
                    public void onSuccess(LoginResult loginResult) {
                        String accessToken = loginResult.getAccessToken().getToken();
                        Gestion_auth service = ApiClient.getClient(Register.this).create(Gestion_auth.class);

                        Call<JwtAuthenticationResponse> call=service.registerWithFb(accessToken);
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
                                            intent=new Intent(Register.this,MainActivity.class);
                                            intent.putExtra("username",user.getEmail());                                            intent.putExtra("pass",EPass.getText().toString());
                                            startActivity(intent);
                                        }


                                    }

                                    else{
                                        StyleableToast.makeText(Register.this,"Email already exist",R.style.FailureToast).show();

                                    }

                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }

                            @Override
                            public void onFailure(Call<JwtAuthenticationResponse> call, Throwable t) {
                                StyleableToast.makeText(Register.this,"Email already exist",R.style.FailureToast).show();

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


                LoginManager.getInstance().logInWithReadPermissions(Register.this, Arrays.asList("public_profile", "email"));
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

    public boolean Valider(String S){
        if(S.equals("")){
            return false;
        }
        else{
            return true;
        }
    }
    public boolean CheckPass(String p,String p1){
        return(p.equals(p1));
    }





    public boolean ChekEmail(String e){
        Email=false;
        try {


            Gestion_auth service = ApiClient.getClient(Register.this).create(Gestion_auth.class);
            Call<ResponseBody> call=service.CheckEmail(e);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    String res=response.body().string();
                    if(res.equals("true")){
                        Email=true;
                    }


                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }


        });
        } catch (Exception ex) {
            ex.printStackTrace();
        }

return Email;
    }
    public void AddUser(String cin,String name,String email,String pass,String phone,String codephone){
        try {
            Gestion_auth service = ApiClient.getClient(Register.this).create(Gestion_auth.class);
            User user=new User(name,pass,email,cin,phone,codephone);


        Call<ResponseBody> call=service.AddUser(user);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {

                    StyleableToast.makeText(Register.this,"You’ve signed up successfully",R.style.SuccessToast).show();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(Register.this,"Error",Toast.LENGTH_SHORT).show();

            }





        });


    } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

public boolean CheckCin(String cin){
        CI=false;
    Gestion_auth service = ApiClient.getClient(Register.this).create(Gestion_auth.class);
    Call<Boolean> call=service.CheckCIN(cin);
    call.enqueue(new Callback<Boolean>() {
        @Override
        public void onResponse(Call<Boolean> call, Response<Boolean> response) {


                if(response.body()==true){
                    CI=true;
                }

                System.out.println("hay response "+response.body());

        }

        @Override
        public void onFailure(Call<Boolean> call, Throwable t) {

        }


    });
    return CI;
}

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == RC_SIGN_IN) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);
                String idToken = account.getIdToken();
                Gestion_auth service = ApiClient.getClient(Register.this).create(Gestion_auth.class);

                Call<JwtAuthenticationResponse> call=service.registerWithGoogle(idToken);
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
                                    intent=new Intent(Register.this,MainActivity.class);
                                    intent.putExtra("username",user.getEmail());                                            intent.putExtra("pass",EPass.getText().toString());
                                    startActivity(intent);
                                }


                            }

                            else{
                                StyleableToast.makeText(Register.this,"Email already exist",R.style.FailureToast).show();

                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(Call<JwtAuthenticationResponse> call, Throwable t) {
                        StyleableToast.makeText(Register.this,"Email already exist",R.style.FailureToast).show();

                    }
                });



            } catch (ApiException e) {
                e.printStackTrace();
                Toast.makeText(this, "Google sign-in failed", Toast.LENGTH_SHORT).show();
            }
        }
        else{
            callbackManager.onActivityResult(requestCode, resultCode, data);
            super.onActivityResult(requestCode, resultCode, data);
        }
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
