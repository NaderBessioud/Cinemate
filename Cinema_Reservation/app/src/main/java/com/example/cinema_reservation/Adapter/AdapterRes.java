package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.ChaiseList;
import com.example.cinema_reservation.R;

import java.util.List;

public class AdapterRes extends RecyclerView.Adapter<AdapterRes.ResViewHolder> {

List<ChaiseList> ListChaises;
Context c;

    public AdapterRes(List<ChaiseList> listChaises, Context c) {
        ListChaises = listChaises;
        this.c = c;
    }

    @NonNull
    @Override
    public ResViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.rvreservation_items,parent,false);
        return new ResViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ResViewHolder holder, int position) {
        AdapterReserver adr=new AdapterReserver(ListChaises.get(position).getListeChaises(),c);
        holder.Rv.setAdapter(adr);
        holder.Rv.setLayoutManager(new LinearLayoutManager(c,LinearLayoutManager.HORIZONTAL,false));

    }

    @Override
    public int getItemCount() {
        return ListChaises.size();
    }

    public class ResViewHolder extends RecyclerView.ViewHolder {
        RecyclerView Rv;
        public ResViewHolder(@NonNull View itemView) {

            super(itemView);
            Rv=(RecyclerView)itemView.findViewById(R.id.RV_chaise);
        }
    }
}
