package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.example.cinema_reservation.UI.FilmReserve;
import com.example.cinema_reservation.UI.InfoSalle;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.UI.UserFilm;
import com.example.cinema_reservation.Beans.slide1;

import java.util.List;

public class AdapterSlideW extends PagerAdapter {
    private Context c;
    private List<slide1>lesSlides1;
    private Intent intent;
    private String user;

    public AdapterSlideW(Context c, List<slide1> lesSlides1,String u) {
        this.c = c;
        this.lesSlides1 = lesSlides1;
        this.user=u;
    }

    @Override
    public int getCount() {
        return lesSlides1.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater inflater=(LayoutInflater)c.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View slider =inflater.inflate(R.layout.sl_items,null);
        ImageView Image=slider.findViewById(R.id.sliderW_img);
        TextView Txt=slider.findViewById(R.id.sliderW_desc);
        Image.setImageResource(lesSlides1.get(position).getSlImg());
        Txt.setText(lesSlides1.get(position).getSlTxt());
        container.addView(slider);
        Image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(position ==0){
                    intent=new Intent(c, UserFilm.class);
                    intent.putExtra("user",user);
                    c.startActivity(intent);
                }
                else if(position == 1){
                    intent=new Intent(c, FilmReserve.class);
                    c.startActivity(intent);
                }
                else if(position ==2){
                    intent=new Intent(c, InfoSalle.class);
                    c.startActivity(intent);
                }
            }
        });
        return slider;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView( (View)object);
    }
}
