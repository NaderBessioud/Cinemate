package com.example.cinema_reservation.UI;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Adapter.AdapterRes;
import com.example.cinema_reservation.Beans.Chaise;
import com.example.cinema_reservation.Beans.ChaiseList;
import com.example.cinema_reservation.Beans.FcmTokenRequest;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Gestion_Api;
import com.example.cinema_reservation.Interface.Reservation;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;


import java.util.ArrayList;
import java.util.List;

import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Reserver extends AppCompatActivity {
    List<Film> ListF = new ArrayList<>();

    int result;
    int result1;
    int result3;
    List<Chaise> Ch;
    List<Chaise> RCh;
    Button Btnc;
    List<ChaiseList> CL;
    RecyclerView RV;
    int i, j;
    private static final String BASE_URL = "http://192.168.1.2:8080/";
    public static ArrayList<Chaise> mylist = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserver);
        RV = (RecyclerView) findViewById(R.id.RV_Reserver_salle);
        Btnc = (Button) findViewById(R.id.Btn_conf);
        Ch = new ArrayList<>();
        CL = new ArrayList<>();
        if (getIntent() != null) {


            Reservation service = ApiClient.getClient(Reserver.this).create(Reservation.class);
            Call<List<Chaise>> call1 = service.GetReservedChaises(getIntent().getIntExtra("idp",-1));

            call1.enqueue(new Callback<List<Chaise>>() {
                @Override
                public void onResponse(Call<List<Chaise>> call, Response<List<Chaise>> response) {
                    if (response.isSuccessful()) {
                        RCh = (ArrayList) response.body();

                        init();

                    } else {
                        RCh = new ArrayList<>();

                    }
                }

                @Override
                public void onFailure(Call<List<Chaise>> call, Throwable t) {

                }


            });





            Btnc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                                for (int k = 0; k < mylist.size(); k++) {
                                    Reserver(mylist.get(k));
                                }


                            }




                    });


                }


        }



    public void Reserver(Chaise c) {
        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        int idu = prefs.getInt("idu", -1);
        Reservation service = ApiClient.getClient(Reserver.this).create(Reservation.class);

        Call<ResponseBody> call = service.ChangerEtat(mylist,getIntent().getIntExtra("idp",-1),idu);

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.i("test",""+R.drawable.trans1);
                StyleableToast.makeText(Reserver.this,"Reservation successful!",R.style.SuccessToast).show();

            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }


        });

    }
    public void init (){
        for (j = 0; j < 20; j++) {
            Ch = new ArrayList<>();

            for (i = 0; i <= 8; i++) {
                if ((i == 2) || (i == 6)) {
                    Ch.add(new Chaise(i+1, String.valueOf((j+1)), 0));
                } else {
                    if (RCh.contains(new Chaise(i+1,String.valueOf((j+1))))){
                        Ch.add(new Chaise(i+1, String.valueOf((j+1)), R.drawable.chairw));
                    }
                    else{
                        Ch.add(new Chaise(i+1,String.valueOf((j+1)),R.drawable.chairr));
                    }
                }
            }

            CL.add(new ChaiseList(Ch));
        }
        AdapterRes ar = new AdapterRes(CL, Reserver.this);
        RV.setAdapter(ar);
        RV.setLayoutManager(new LinearLayoutManager(Reserver.this));
    }




}

