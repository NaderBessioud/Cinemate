package com.example.cinema_reservation.Adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Interface.FilmClick;
import com.example.cinema_reservation.R;

import java.util.ArrayList;
import java.util.List;


public class AdapterFilm extends RecyclerView.Adapter<AdapterFilm.FilmViewHolder> implements Filterable {
    List<Film> ListeFilm;
    List<Film> ListeFilm1;
    Context cont;
    boolean type;
     public FilmClick listener;


    public AdapterFilm(List<Film> listeFilm,Context conte,FilmClick Listener,boolean t) {
        ListeFilm = listeFilm;
        cont=conte;
        listener=Listener;
        ListeFilm1=new ArrayList<>(ListeFilm);
        type=t;
    }

    @NonNull
    @Override
    public FilmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_items,parent,false);
        FilmViewHolder aph =new FilmViewHolder(view);
        return aph;
    }
    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }

    @Override
    public void onBindViewHolder(@NonNull final FilmViewHolder holder, final int position) {
        Film f=ListeFilm.get(position);

        holder.Titre.setText(f.getTitre());
        String base64Image = f.getAffiche();

        Bitmap bitmap = decodeBase64ToBitmap(base64Image);

        holder.Image.setImageBitmap(bitmap);




    }

    @Override
    public int getItemCount() {
        return this.ListeFilm.size();
    }

    @Override
    public Filter getFilter() {
        return FilmFilter;
    }
    private Filter FilmFilter=new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Film> LFilms=new ArrayList<>();
            if(constraint ==null || constraint.length()==0){
                LFilms.addAll(ListeFilm1);
            }else {
                    String Fil=constraint.toString().toLowerCase().trim();
                    for(Film F :ListeFilm1){
                        if(F.getTitre().toLowerCase().trim().contains(Fil)) {
                            LFilms.add(F);
                        }
                    }
            }
            FilterResults res=new FilterResults();
            res.values=LFilms;
            return res;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            ListeFilm.clear();
            ListeFilm.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };


    public  class FilmViewHolder extends RecyclerView.ViewHolder{
        TextView Titre;
        ImageView Image;
        public FilmViewHolder(View itemView){
            super(itemView);


          this.Titre=(TextView)itemView.findViewById(R.id.movie_title);
            this.Image=(ImageView)itemView.findViewById(R.id.movie_img);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                 listener.OnFilmClick(ListeFilm.get(getAdapterPosition()),Image,type);
                }
            });

        }

    }
}
