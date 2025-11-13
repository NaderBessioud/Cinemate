package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.example.cinema_reservation.Beans.Cinema;
import com.example.cinema_reservation.Interface.Crud_Cinema;
import com.example.cinema_reservation.Interface.Reservation;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;

import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoSalle extends Fragment implements AdapterView.OnItemSelectedListener {
    String libelle;
TextView T1,T2;
ImageView Simg,Fimg,Iimg,Cimg;
Spinner spinner;
Intent intent;
Button BTnLoc;
List<Cinema> cinemas=new ArrayList<>();
double Lan=0,Lon=0;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View view = inflater.inflate(R.layout.activity_info_salle, container, false);
        T1=(TextView)view.findViewById(R.id.TSalle_Titre);
       T2=(TextView)view.findViewById(R.id.TSalle_desc);

       Simg=(ImageView)view.findViewById(R.id.TSalle_img);


       BTnLoc=(Button)view.findViewById(R.id.bTnLoc);
        spinner = (Spinner) view.findViewById(R.id.spinner);
        Crud_Cinema service = ApiClient.getClient(getContext()).create(Crud_Cinema.class);

        Call<List<Cinema>> call = service.getAllCinemas();
        call.enqueue(new Callback<List<Cinema>>() {
            @Override
            public void onResponse(Call<List<Cinema>> call, Response<List<Cinema>> response) {
                if(response.isSuccessful()){
                    cinemas=response.body();
                    ArrayAdapter<Cinema> adapter = new ArrayAdapter<>(
                            getContext(),
                            R.layout.spinner_item,
                            cinemas
                    );
// Specify the layout to use when the list of choices appears
                  //  adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    adapter.setDropDownViewResource(R.layout.spinner_item);
// Apply the adapter to the spinner
                    spinner.setAdapter(adapter);






                }
            }

            @Override
            public void onFailure(Call<List<Cinema>> call, Throwable t) {

            }
        });

        // Create an ArrayAdapter using the string array and a default spinner layout
        spinner.setOnItemSelectedListener(this);


        BTnLoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent=new Intent(getContext(),LocalSalle.class);
                intent.putExtra("Lang",Lan);
                intent.putExtra("Long",Lon);
                intent.putExtra("Long",Lon);
                intent.putExtra("libelle",libelle);
                startActivity(intent);
            }
        });

        return view;

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Cinema selectedCinema = (Cinema) parent.getItemAtPosition(position);
        T1.setVisibility(View.VISIBLE);
        T2.setVisibility(View.VISIBLE);

        Simg.setVisibility(View.VISIBLE);
        BTnLoc.setVisibility(View.VISIBLE);


        T2.setText(selectedCinema.getDescription());
        T1.setText(selectedCinema.getLibelle());
        Bitmap bitmap = decodeBase64ToBitmap(selectedCinema.getImage());
        Simg.setImageBitmap(bitmap);
        Lan=Double.parseDouble(selectedCinema.getLang());
        Lon= Double.parseDouble(selectedCinema.getLat());
        libelle=selectedCinema.getLibelle();



    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        T1.setVisibility(View.GONE);
        T2.setVisibility(View.GONE);

        Simg.setVisibility(View.GONE);

    }

    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }

}
