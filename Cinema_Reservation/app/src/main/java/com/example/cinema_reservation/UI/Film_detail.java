package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cinema_reservation.Beans.Cinemashowtimes;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.Presentation;
import com.example.cinema_reservation.Beans.Salle;
import com.example.cinema_reservation.Beans.SalleAndNbPlaces;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Crud_Presentation;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import io.github.muddz.styleabletoast.StyleableToast;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Film_detail extends Fragment {
    ImageView Mimg,Cimg;
    TextView TTitre,TSalle,Tnb,TDis,Tcat;
    Button Btn,Btn1;
    RatingBar RB;
    String image, title, genre,trailer,cover;
    int idf;
    float rate;
    long yearrelease;


    private FloatingActionButton play;

    public static Film_detail newInstance(int idpres,int idf) {
        Film_detail fragment = new Film_detail();
        Bundle args = new Bundle();
        args.putInt("idf", idf);
        args.putInt("idpres", idpres);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)  {
        super.onCreate(savedInstanceState);
        View view = inflater.inflate(R.layout.activity_film_detail, container, false);
        Crud_Film service = ApiClient.getClient(getContext()).create(Crud_Film.class);
        Mimg=(ImageView)view.findViewById(R.id.film_datail_img);
        play= (FloatingActionButton) view.findViewById(R.id.FB1);
        Tcat=(TextView)view.findViewById(R.id.textcat);
        Cimg=(ImageView)view.findViewById(R.id.cover_img);
        TTitre=(TextView)view.findViewById(R.id.film_detail_titre);
        TSalle=(TextView)view.findViewById(R.id.TxtSalle);
        Tnb=(TextView)view.findViewById(R.id.TxtNB);
        TDis=(TextView)view.findViewById(R.id.TxtDispo);
        Btn=(Button)view.findViewById(R.id.BtnRes);
        RB=(RatingBar)view.findViewById(R.id.ratingBar);
        Btn1=(Button)view.findViewById(R.id.BtnRate);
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





        Btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rating = "Rating is :" + RB.getRating();
                StyleableToast.makeText(getContext(),rating,R.style.InfoToast).show();

            }
        });

        if(getArguments() != null){
                Tcat.setText("\uD83C\uDFAC"+" "+genre+ " | "+"\uD83D\uDCC5"+" "+String.valueOf(yearrelease));
            ObjectAnimator animator = ObjectAnimator.ofFloat(RB, "rating", 0f, rate);
            animator.setDuration(2000);  // 1 second
            animator.start();

                TTitre.setText(title);
                Bitmap bitmap = decodeBase64ToBitmap(image);
                Bitmap bitmapaff = decodeBase64ToBitmap(cover);

                Mimg.setImageBitmap(bitmap);
                Cimg.setImageBitmap(bitmapaff);
                //Mimg.setImageResource(getIntent().getExtras().getInt("image"));
                //Tdesc.setText(getIntent().getStringExtra("desc"));
            if (requireActivity() instanceof AppCompatActivity) {
                AppCompatActivity activity = (AppCompatActivity) requireActivity();
                if (activity.getSupportActionBar() != null) {
                    activity.getSupportActionBar().setTitle(title);
                }
            }
                //Cimg.setImageResource(getIntent().getExtras().getInt("cover"));
            Crud_Presentation servicep = ApiClient.getClient(getContext()).create(Crud_Presentation.class);

            Call<SalleAndNbPlaces> call1=servicep.getSalleByPres(getArguments().getInt("idpres"));
            call1.enqueue(new Callback<SalleAndNbPlaces>() {
                @Override
                public void onResponse(Call<SalleAndNbPlaces> call, Response<SalleAndNbPlaces> response) {
                    System.out.println("hzw response "+response.body());
                    TSalle.setText("Room : " + response.body().getSalle().getLibelle());
                    Tnb.setText("Available seats : " + String.valueOf(response.body().getNb()));
                    play.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent=new Intent(Intent.ACTION_VIEW);
                            intent.setData(Uri.parse(trailer));
                            startActivity(intent);
                        }
                    });
                    if(response.body().getNb()==0){
                        TDis.setText("Complet");
                        TDis.setTextColor(((Integer) R.color.red));
                        Btn.setClickable(false);


                    }
                    else{
                        TDis.setVisibility(View.GONE);
                        Btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Intent intent=new Intent(getContext(), CinemaRoomActivity.class);
                               // intent.putExtra("ids",response.body().getSalle().getLibelle());
                               // intent.putExtra("idf", title);
                                intent.putExtra("nbplaces",response.body().getNb());
                                intent.putExtra("idp", getArguments().getInt("idpres"));

                                startActivity(intent);

                            }
                        });
                    }
                }

                @Override
                public void onFailure(Call<SalleAndNbPlaces> call, Throwable t) {

                }
            });




        }
        Cimg.setAnimation(AnimationUtils.loadAnimation(getContext(),R.anim.scale_anim));
        play.setAnimation(AnimationUtils.loadAnimation(getContext(),R.anim.scale_anim));

            }

            @Override
            public void onFailure(Call<Film> call, Throwable t) {

            }
        });
        return view;
    }

    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}
