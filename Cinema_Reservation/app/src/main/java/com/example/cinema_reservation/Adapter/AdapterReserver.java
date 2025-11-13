package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Chaise;
import com.example.cinema_reservation.R;

import java.util.ArrayList;
import java.util.List;

import static com.example.cinema_reservation.UI.Reserver.mylist;

public class AdapterReserver extends RecyclerView.Adapter<AdapterReserver.ReserverViewHolder> {

    private List<Chaise> LesChaises;
    private Context cont;
    private static final String BASE_URL = "http://192.168.43.247/Application/";

    public AdapterReserver(List<Chaise> lesChaises, Context cont) {
        LesChaises = lesChaises;
        this.cont = cont;
        mylist=new ArrayList<>();
    }

    @NonNull
    @Override
    public ReserverViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.rvreserver_items,parent,false);
        ReserverViewHolder aph =new ReserverViewHolder(view);
        return aph;
    }

    @Override
    public void onBindViewHolder(@NonNull ReserverViewHolder holder, int position) {
        Chaise chaise=LesChaises.get(position);
        holder.Num.setText(Integer.toString(chaise.getNum()));
        holder.CHImg.setImageResource(chaise.getIcon());
        holder.CHImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.CHImg.setImageResource(R.drawable.chairw);
                mylist.add(LesChaises.get(position));
               if((position ==2 ) || (position ==6)){
                    holder.CHImg.setImageResource(0);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return LesChaises.size();
    }

    public class ReserverViewHolder extends RecyclerView.ViewHolder {
        TextView Num;
        ImageView CHImg;

        public ReserverViewHolder(@NonNull View itemView) {
            super(itemView);
            Num=(TextView)itemView.findViewById(R.id.Chaise_Num);
            CHImg=(ImageView) itemView.findViewById(R.id.Chaise_img);
        }
    }
}
