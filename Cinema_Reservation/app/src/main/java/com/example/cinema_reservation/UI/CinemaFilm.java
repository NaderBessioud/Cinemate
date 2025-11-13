package com.example.cinema_reservation.UI;

import android.app.ActivityOptions;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Adapter.AdapterFilm;
import com.example.cinema_reservation.Adapter.CinemaAdapter;
import com.example.cinema_reservation.Beans.Cinema;
import com.example.cinema_reservation.Beans.Cinemashowtimes;

import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Crud_Presentation;
import com.example.cinema_reservation.Interface.PresentationClick;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.chip.Chip;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CinemaFilm extends Fragment implements PresentationClick {
    RecyclerView recyclerView;
    private Chip chipToday, chipTomorrow, chipPickDate;
    ImageView filmcover;
    TextView titletext, genretext;
    List<Cinema> cinemaList = new ArrayList<>();
    CinemaAdapter ca;
    String image, title, genre,trailer,cover;
    int idf;
    float rate;
    long yearrelease;

    public static CinemaFilm newInstance(int idf) {
        CinemaFilm fragment = new CinemaFilm();
        Bundle args = new Bundle();
        args.putInt("idf", idf);

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)  {
        super.onCreate(savedInstanceState);
        View view = inflater.inflate(R.layout.activity_film_cinema, container, false);
        filmcover = view.findViewById(R.id.movieBanner);
        titletext = view.findViewById(R.id.movieTitle);
        genretext = view.findViewById(R.id.movieGenre);
        chipToday = view.findViewById(R.id.chipToday);
        chipTomorrow = view.findViewById(R.id.chipTomorrow);
        chipPickDate = view.findViewById(R.id.chipPickDate);
        recyclerView = view.findViewById(R.id.cinemaRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        if (getArguments() != null) {
            Crud_Film service = ApiClient.getClient(getContext()).create(Crud_Film.class);
            idf = getArguments().getInt("idf");
            Call<Film> call=service.getFilmById(idf);
            call.enqueue(new Callback<Film>() {
                @Override
                public void onResponse(Call<Film> call, Response<Film> response) {
                    image = response.body().getCover();
                    cover = response.body().getAffiche();
                    title= response.body().getTitre();
                    genre = response.body().getCat();
                    trailer=response.body().getTrailer();
                    rate=response.body().getRating();
                    yearrelease=response.body().getDatesortie();







        Bitmap bitmap = decodeBase64ToBitmap(cover);

        filmcover.setImageBitmap(bitmap);
        titletext.setText(title);
        genretext.setText(genre+" | "+yearrelease);
        Crud_Presentation servicep = ApiClient.getClient(getContext()).create(Crud_Presentation.class);

        Call<List<Cinemashowtimes>> call1=servicep.getPresByFilm(idf);
        call1.enqueue(new Callback<List<Cinemashowtimes>>() {
            @Override
            public void onResponse(Call<List<Cinemashowtimes>> call, Response<List<Cinemashowtimes>> response) {
                ca = new CinemaAdapter(response.body(), getContext(), CinemaFilm.this);
                recyclerView.setAdapter(ca);
            }

            @Override
            public void onFailure(Call<List<Cinemashowtimes>> call, Throwable t) {

            }
        });

        filterByDate(getFormattedDate(0));
        chipToday.setOnClickListener(v -> {
            uncheckAllExcept(chipToday);
            filterByDate(getFormattedDate(0));
        });

        chipTomorrow.setOnClickListener(v -> {
            uncheckAllExcept(chipTomorrow);
            filterByDate(getFormattedDate(1));
        });

        chipPickDate.setOnClickListener(v -> {
            uncheckAllExcept(chipPickDate);
            showDatePicker();
        });
            }

            @Override
            public void onFailure(Call<Film> call, Throwable t) {

            }
        });
        }

return view;
    }
    private void uncheckAllExcept(Chip selected) {
        chipToday.setChecked(false);
        chipTomorrow.setChecked(false);
        chipPickDate.setChecked(false);
        selected.setChecked(true);
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePicker = new DatePickerDialog(
                getContext(),
                (view, year, month, dayOfMonth) -> {
                    Calendar selectedDate = Calendar.getInstance();
                    selectedDate.set(year, month, dayOfMonth);
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    String formattedDate = sdf.format(selectedDate.getTime());
                    chipPickDate.setText(formattedDate);

                    // Call your filtering logic here 👇
                    filterByDate(formattedDate);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePicker.show();
    }

    private String getFormattedDate(int offsetDays) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, offsetDays);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }

    private void filterByDate(String selectedDate) {
        Crud_Presentation presservice = ApiClient.getClient(getContext()).create(Crud_Presentation.class);

        Call<List<Cinemashowtimes>> call=presservice.getPresByFilmAndDate(idf,selectedDate);
        call.enqueue(new Callback<List<Cinemashowtimes>>() {
            @Override
            public void onResponse(Call<List<Cinemashowtimes>> call, Response<List<Cinemashowtimes>> response) {
                ca = new CinemaAdapter(response.body(), getContext(), CinemaFilm.this);
                recyclerView.setAdapter(ca);
            }

            @Override
            public void onFailure(Call<List<Cinemashowtimes>> call, Throwable t) {

            }
        });


        // Example:
        // List<Cinema> filtered = getCinemasForDate(selectedDate);
        // adapter.updateData(filtered);
    }

    @Override
    public void OnPresentationClick(int idp) {
        /*Intent intent=new Intent(getContext(), Film_detail.class);
        intent.putExtra("idpres",idp);
        startActivity(intent);*/

        Fragment fragment = Film_detail.newInstance(idp,idf);
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment) // same container as BottomNavigationView
                .addToBackStack(null) // optional, allows back button
                .commit();


    }

    private Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}
