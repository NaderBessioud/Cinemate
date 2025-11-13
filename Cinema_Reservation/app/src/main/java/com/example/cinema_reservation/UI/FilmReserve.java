package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.cinema_reservation.Adapter.AdapterFilm;
import com.example.cinema_reservation.Adapter.AdapterFilmRes;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.ReservationDetails;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Reservation;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class FilmReserve extends Fragment {
    AdapterFilmRes ADR;
    RecyclerView RVFR;
    private static final String BASE_URL = "http://192.168.1.2:8080/";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View view = inflater.inflate(R.layout.activity_film_reserve, container, false);
        RVFR=(RecyclerView)view.findViewById(R.id.RV_film_res);
        SharedPreferences prefs = requireActivity().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        int idu = prefs.getInt("idu", -1);
        Reservation service = ApiClient.getClient(getContext()).create(Reservation.class);
        Call<List<ReservationDetails>> call=service.GetReservationByUser(idu);
        call.enqueue(new Callback<List<ReservationDetails>>() {
            @Override
            public void onResponse(Call<List<ReservationDetails>> call, Response<List<ReservationDetails>> response) {
                ADR=new AdapterFilmRes(getContext(),response.body());
                RVFR.setAdapter(ADR);
                RecyclerView.LayoutManager Ll=new LinearLayoutManager(getContext());

                RVFR.setLayoutManager(Ll);
                DividerItemDecoration dividerItemDecoration=new DividerItemDecoration(RVFR.getContext(),DividerItemDecoration.VERTICAL);
                RVFR.addItemDecoration(dividerItemDecoration);
            }

            @Override
            public void onFailure(Call<List<ReservationDetails>> call, Throwable t) {

            }


        });






        return view;
    }
}
