package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.cinema_reservation.Adapter.Admin_AdapterF;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Interface.Crud_Film;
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
import retrofit2.converter.gson.GsonConverterFactory;

public class AdminFilm extends AppCompatActivity {
    Button BtnAjout,BtnSupp,BtnModif;
    EditText ET,ES,EP,EA,ED,Ecover,Etrailer,Edate,Eheure;
    RecyclerView RV;
    Admin_AdapterF ADF;
    RecyclerView.LayoutManager LM;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_film);
        BtnAjout=(Button)findViewById(R.id.BtnAjoutF);
        RV=(RecyclerView)findViewById(R.id.RecyleAdmin);

        BtnAjout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder MB=new AlertDialog.Builder(AdminFilm.this);
                View MV=getLayoutInflater().inflate(R.layout.dialog_ajout,null);
                  ET=(EditText)MV.findViewById(R.id.ET);
                 ES=(EditText)MV.findViewById(R.id.ES);
                  EP=(EditText)MV.findViewById(R.id.EP);
                 EA=(EditText)MV.findViewById(R.id.EA);
                 ED=(EditText)MV.findViewById(R.id.ED);
                 Ecover=(EditText)MV.findViewById(R.id.Ecover);
                 Etrailer=(EditText)MV.findViewById(R.id.Etrailer);
                 Edate=(EditText)MV.findViewById(R.id.Edate);
                 Eheure=(EditText)MV.findViewById(R.id.Eheure);


                Button Btn=(Button)MV.findViewById(R.id.BtAjoutF);
                Btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                        String affiche=prefs.getString("affiche", "");
                        String cover=prefs.getString("cover", "");

                        Crud_Film service = ApiClient.getClient(AdminFilm.this).create(Crud_Film.class);

                        // Film film=new Film(ET.getText().toString(),ES.getText().toString(),Integer.parseInt(EP.getText().toString()),affiche,ED.getText().toString(),cover,Etrailer.getText().toString(),Edate.getText().toString(),Eheure.getText().toString());
                        Film film=new Film();
                        Call<ResponseBody> call=service.AddFilm(film);
                        call.enqueue(new Callback<ResponseBody>() {
                            @Override
                            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                StyleableToast.makeText(AdminFilm.this,"Ajout avec succes",R.style.SuccessToast).show();
                                Call<List<Film>> call1=service.getFilm();
                                call1.enqueue(new Callback<List<Film>>() {
                                    @Override
                                    public void onResponse(Call<List<Film>> call, Response<List<Film>> response) {
                                        Admin_AdapterF ad=new Admin_AdapterF((ArrayList<Film>) response.body(),AdminFilm.this);

                                        RV.setAdapter(ad);
                                    }

                                    @Override
                                    public void onFailure(Call<List<Film>> call, Throwable t) {

                                    }


                                });




                                LM=new LinearLayoutManager(getApplicationContext());

                                RV.setLayoutManager(LM);

                                DividerItemDecoration dividerItemDecoration=new DividerItemDecoration(RV.getContext(),DividerItemDecoration.VERTICAL);
                                RV.addItemDecoration(dividerItemDecoration);


                            }

                            @Override
                            public void onFailure(Call<ResponseBody> call, Throwable t) {
                              //  Toast.makeText(AdminFilm.this,"Fail",Toast.LENGTH_SHORT).show();


                            }


                        });


                    }
                });
                MB.setView(MV);
                AlertDialog D=MB.create();
                D.show();
            }
        });
        Crud_Film service = ApiClient.getClient(AdminFilm.this).create(Crud_Film.class);

        Call<List<Film>> call=service.getFilm();
        call.enqueue(new Callback<List<Film>>() {
            @Override
            public void onResponse(Call<List<Film>> call, Response<List<Film>> response) {
                Admin_AdapterF ad=new Admin_AdapterF((ArrayList<Film>) response.body(),AdminFilm.this);

                RV.setAdapter(ad);
            }

            @Override
            public void onFailure(Call<List<Film>> call, Throwable t) {

            }


        });




        LM=new LinearLayoutManager(this);

        RV.setLayoutManager(LM);

        DividerItemDecoration dividerItemDecoration=new DividerItemDecoration(RV.getContext(),DividerItemDecoration.VERTICAL);
        RV.addItemDecoration(dividerItemDecoration);


    }
}
