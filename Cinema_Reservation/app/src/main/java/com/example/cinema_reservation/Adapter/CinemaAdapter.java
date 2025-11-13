package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Cinema;
import com.example.cinema_reservation.Beans.Cinemashowtimes;
import com.example.cinema_reservation.Beans.Showtime;
import com.example.cinema_reservation.Interface.PresentationClick;
import com.example.cinema_reservation.R;

import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CinemaAdapter extends RecyclerView.Adapter<CinemaAdapter.CinemaViewHolder>{

    private List<Cinemashowtimes> cinemaList;
    Context con;
    private PresentationClick listner;

    public CinemaAdapter(List<Cinemashowtimes> cinemaList,Context context,PresentationClick listner) {
        this.cinemaList = cinemaList;
        this.con=context;
        this.listner=listner;
    }
    @NonNull
    @Override
    public CinemaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cinema, parent, false);
        return new CinemaViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull CinemaViewHolder holder, int position) {
        Cinemashowtimes cinemashowtimes = cinemaList.get(position);

        holder.name.setText(cinemashowtimes.getCinema().getLibelle());
        holder.location.setText(cinemashowtimes.getCinema().getAddresse());
        Bitmap bitmap = decodeBase64ToBitmap(cinemashowtimes.getCinema().getImage());

        holder.image.setImageBitmap(bitmap);

        // Clear any existing buttons (important to prevent duplication)
        holder.showtimeContainer.removeAllViews();
        Map<String, List<Showtime>> groupedByDate = new HashMap<>();

        for (Showtime s : cinemashowtimes.getShowtimes()) {
            List<Showtime> list = groupedByDate.get(s.getDate());
            if (list == null) {
                list = new ArrayList<>();
                groupedByDate.put(s.getDate().toString(), list);
            }
            list.add(s);
        }
        SimpleDateFormat displayFormat = new SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault());

        for (String dateKey : groupedByDate.keySet()) {
            // dateKey is your date string
            TextView dateText = new TextView(con);

            dateText.setText(displayFormat.format(groupedByDate.get(dateKey).get(0).getDate()));
            dateText.setTextColor(ContextCompat.getColor(con, android.R.color.darker_gray));
            dateText.setTextSize(14f);
            dateText.setPadding(0, 8, 0, 4);
            holder.showtimeContainer.addView(dateText);

            LinearLayout timesLayout = new LinearLayout(con);
            timesLayout.setOrientation(LinearLayout.HORIZONTAL);
            List<Showtime> showsForDate = groupedByDate.get(dateKey);
            if (showsForDate != null) {
                for (Showtime show : showsForDate) {
                    MaterialButton button = new MaterialButton(con, null, com.google.android.material.R.attr.materialButtonOutlinedStyle);
                    button.setText(show.getTime());
                    button.setTextColor(ContextCompat.getColor(con, android.R.color.white));
                    button.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(con, R.color.colorAccent)));
                    button.setOnClickListener(v ->
                            listner.OnPresentationClick(show.getIdp())
                    );
                    timesLayout.addView(button);
                }
                holder.showtimeContainer.addView(timesLayout);
            }


        }
    }




        @Override
    public int getItemCount() {
        return cinemaList.size();
    }

    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }


    public  class CinemaViewHolder extends RecyclerView.ViewHolder {

        TextView name;
        TextView location;
        ImageView image;
        ViewGroup showtimeContainer;

        public CinemaViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.cinemaName);
            location = itemView.findViewById(R.id.cinemaLocation);
            image = itemView.findViewById(R.id.cinemaImage);
            showtimeContainer = itemView.findViewById(R.id.showtimeContainer);
            showtimeContainer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  // listner.OnPresentationClick(cinemaList.get(getAdapterPosition()));
                }
            });
        }
    }

}
