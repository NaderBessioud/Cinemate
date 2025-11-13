package com.example.cinema_reservation.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Chaise;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.Reservation;
import com.example.cinema_reservation.Beans.ReservationDetails;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.UI.AdminFilm;
import com.example.cinema_reservation.UI.Reserver;
import com.example.cinema_reservation.Utils.ApiClient;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdapterFilmRes extends RecyclerView.Adapter<AdapterFilmRes.FilmResViewHolder> {
    Context con;
    private List<ReservationDetails> reservations;

    Dialog D;

    public AdapterFilmRes(Context con, List<ReservationDetails> Reservation) {
        this.con = con;
        reservations = Reservation;

    }

    @NonNull
    @Override
    public FilmResViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.rvres_items,parent,false);
       FilmResViewHolder aph =new FilmResViewHolder(view);
        return aph;
    }

    @Override
    public void onBindViewHolder(@NonNull FilmResViewHolder holder, int position) {
        SimpleDateFormat displayFormat = new SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault());
        SimpleDateFormat displayFormat1 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        ReservationDetails res=reservations.get(position);
        holder.T1.setText(res.getMovietitle());
        holder.T2.setText(res.getCinema()+" "+ res.getSalle());

        holder.T4.setText(displayFormat.format(res.getDate()));
        holder.T5.setText(res.getTime());
        Bitmap bitmap = decodeBase64ToBitmap(res.getMovieimg());

        holder.movieimg.setImageBitmap(bitmap);
        String places="";
        for (Chaise seat : res.getSeats()) {
           places=places+" "+seat.getRang()+seat.getNum()+",";
           holder.TSeats.setText(places.trim().substring(0, places.trim().length() - 1));
        }
        String input = displayFormat1.format(res.getDate())+" "+res.getTime();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        Date inputDate = new Date();
        try {
             inputDate = sdf.parse(input);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        Date now = new Date();

        if (inputDate.after(now)) {
            holder.I1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    com.example.cinema_reservation.Interface.Reservation service = ApiClient.getClient(con).create(com.example.cinema_reservation.Interface.Reservation.class);
                    Call<Boolean> call1=service.CancelRes(reservations.get(position).getIdp());
                    call1.enqueue(new Callback<Boolean>() {
                        @Override
                        public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                            boolean res=response.body();
                            if(res==true){
                                reservations.remove(position);
                                notifyDataSetChanged();
                                StyleableToast.makeText(con,"Reservation cancelled",R.style.SuccessToast).show();

                            }
                            else{
                                StyleableToast.makeText(con,"Cannot cancel this reservation",R.style.FailureToast).show();


                            }


                        }

                        @Override
                        public void onFailure(Call<Boolean> call, Throwable t) {

                        }


                    });


                }
            });
        }
        else{
            holder.I1.setVisibility(View.GONE);
        }





    }

    @Override
    public int getItemCount() {
        return reservations.size();
    }

    public class FilmResViewHolder extends RecyclerView.ViewHolder {
        TextView T1,T2,T4,T5,TSeats;
        ImageView I1,movieimg;

        public FilmResViewHolder(@NonNull View itemView) {
            super(itemView);
            T1=(TextView)itemView.findViewById(R.id.TRTitre);
            T2=(TextView)itemView.findViewById(R.id.TRSalle);

            T4=(TextView)itemView.findViewById(R.id.TRDate);
            T5=(TextView)itemView.findViewById(R.id.TRHeure);
            TSeats=(TextView)itemView.findViewById(R.id.TRSeats);
            I1=(ImageView)itemView.findViewById(R.id.imageDelete);
            movieimg=(ImageView)itemView.findViewById(R.id.IVCover);



        }
    }

    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}
