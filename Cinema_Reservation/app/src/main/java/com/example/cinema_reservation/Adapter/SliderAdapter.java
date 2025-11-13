package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Beans.slide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class SliderAdapter extends PagerAdapter {
    private Context cont;
    private List<slide>  slist;
    private FloatingActionButton playM;
    private Intent intent;

    public SliderAdapter(Context cont, List<slide> slist) {
        this.cont = cont;
        this.slist = slist;
    }

    @Override
    public int getCount() {
        return slist.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, final int position) {
        LayoutInflater inflater=(LayoutInflater)cont.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View slider =inflater.inflate(R.layout.slider_items,null);
        ImageView slideimg=slider.findViewById(R.id.sliderW_img);
        TextView slidetxt=slider.findViewById(R.id.slider_title);
        slideimg.setImageResource(slist.get(position).getImage());
        slidetxt.setText(slist.get(position).getTitle());
        container.addView(slider);
        playM=slider.findViewById(R.id.button_play);
        playM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent=new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(slist.get(position).getLink()));
                cont.startActivity(intent);
            }
        });
        return slider;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView( (View)object);
    }
}
