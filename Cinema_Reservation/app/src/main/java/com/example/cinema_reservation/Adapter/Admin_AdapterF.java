package com.example.cinema_reservation.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.UI.AdminFilm;
import com.example.cinema_reservation.Utils.ApiClient;


import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;


public class Admin_AdapterF extends RecyclerView.Adapter<Admin_AdapterF.AFilmViewHolder>{
    List<Film> listeF;
    Context cont;
    Film f,fupdate;

    Dialog D,k;
    Button BtnModif;
    EditText EID,ET,ES,EP,EA,ED,Ecover,Etrailer,Edate,Eheure;
    int pos;

    private static final String BASE_URL = "http://192.168.43.247/Application/";
    public Admin_AdapterF(List<Film> f,Context c){
        this.listeF=f;
        cont=c;
    }
    @NonNull
    @Override
    public AFilmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_rv_item,parent,false);
       Admin_AdapterF.AFilmViewHolder adp=new Admin_AdapterF.AFilmViewHolder(view);
       return adp;
    }

    @Override
    public void onBindViewHolder(@NonNull final AFilmViewHolder holder, final int position) {
         f=listeF.get(position);
         holder.Titre.setText(f.getTitre());
       /* holder.Salle.setText(f.getSalle());
        holder.nbPlace.setText(Integer.toString(f.getNb_place()));
        holder.Desc.setText(f.getDescription());
        holder.Date.setText(f.getDate());
        holder.heure.setText(f.getHeure());*/
        String base64Image = f.getAffiche();
        Bitmap bitmap = decodeBase64ToBitmap(base64Image);
        holder.I1.setImageBitmap(bitmap);




        holder.I2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Supprimer(listeF.get(position).getId());
                listeF.remove(listeF.get(position));
                notifyDataSetChanged();


            }
        });

        holder.I3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Modiffier(listeF.get(position),position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return this.listeF.size();
    }

    public static class AFilmViewHolder extends RecyclerView.ViewHolder{

        TextView Salle;
        TextView nbPlace;
        TextView Titre;
        TextView Desc;
        TextView Date;
        TextView heure;
        ImageView I1,I2,I3;
        public AFilmViewHolder(View itemView){
            super(itemView);


            this.Salle=itemView.findViewById(R.id.TSalle);
            this.nbPlace=itemView.findViewById(R.id.Tnbp);
            this.Titre=itemView.findViewById(R.id.Ttitre);
            this.Desc=itemView.findViewById(R.id.Tdesc);
            this.Date=itemView.findViewById(R.id.Tdate);
            this.heure=itemView.findViewById(R.id.Theure);
            this.I1=(ImageView)itemView.findViewById(R.id.afficher);
            this.I2=(ImageView)itemView.findViewById(R.id.IDelete);
            this.I3=(ImageView)itemView.findViewById(R.id.IUpdate);
        }

    }
    public Bitmap decodeBase64ToBitmap(String base64Str) {
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
                   public void Supprimer(int id){
                    Retrofit retrofit = new Retrofit.Builder()
                            .baseUrl(BASE_URL)
                            .addConverterFactory(GsonConverterFactory.create())
                            .build();
                    Crud_Film service = retrofit.create(Crud_Film.class);
                    Call<Boolean> call=service.DeleteFilm(id);
                    call.enqueue(new Callback<Boolean>() {
                        @Override
                        public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                            Toast.makeText(cont,"Supprimation avec succés",Toast.LENGTH_SHORT).show();

                        }

                        @Override
                        public void onFailure(Call<Boolean> call, Throwable t) {
                            Toast.makeText(cont,"fail",Toast.LENGTH_SHORT).show();

                        }


                    });

                }
                public void Modiffier(Film f, final int pos){
        D=new Dialog(cont);
        D.setContentView(R.layout.dialog_modif);
        EID=(EditText)D.findViewById(R.id.EID);
        ET=(EditText)D.findViewById(R.id.ET1);
        ES=(EditText)D.findViewById(R.id.ES1);
        EP=(EditText)D.findViewById(R.id.EP1);
        EA=(EditText)D.findViewById(R.id.EA1);
        ED=(EditText)D.findViewById(R.id.ED1);
        Ecover=(EditText)D.findViewById(R.id.Ecover1);
        Etrailer=(EditText)D.findViewById(R.id.Etrailer1);
        Edate=(EditText)D.findViewById(R.id.Edate1);
        Eheure=(EditText)D.findViewById(R.id.Eheure1);
        BtnModif=(Button) D.findViewById(R.id.BtModiffierF);
        EID.setText(String.valueOf(f.getId()).toString());
        ET.setText(f.getTitre().toString());
        /*ES.setText(f.getSalle().toString());
        EP.setText(String.valueOf(f.getNb_place()).toString());
        EA.setText(String.valueOf(f.getAffiche()));
        ED.setText(f.getDescription().toString());
        Ecover.setText(String.valueOf(f.getCover()));
        Etrailer.setText(f.getTrailer());
        Edate.setText(f.getDate());
        Eheure.setText(f.getHeure());*/
        BtnModif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Crud_Film service = ApiClient.getClient(cont).create(Crud_Film.class);
                SharedPreferences prefs = cont.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                String affiche=prefs.getString("affiche", "");
                String cover=prefs.getString("cover", "");
                //Film film=new Film(Integer.parseInt(EID.getText().toString()),ET.getText().toString(),ES.getText().toString(),Integer.parseInt(EP.getText().toString()),affiche,ED.getText().toString(),cover,Etrailer.getText().toString(),Edate.getText().toString(),Eheure.getText().toString());
                Film film=new Film();
                Call<ResponseBody> call=service.UpdateFilm(film);
                //fupdate=new Film(Integer.parseInt(EID.getText().toString()),ET.getText().toString(),ES.getText().toString(),Integer.parseInt(EP.getText().toString()),affiche,ED.getText().toString(),cover,Etrailer.getText().toString(),Edate.getText().toString(),Eheure.getText().toString());

                call.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        listeF.add(pos,fupdate);
                        listeF.remove(pos+1);
                        notifyDataSetChanged();
                        try{
                            Toast.makeText(cont,response.body().string(),Toast.LENGTH_SHORT).show();
                        }catch (Exception ex){

                        }
                        //Toast.makeText(cont,"Modification avec succés",Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        Toast.makeText(cont,"fail",Toast.LENGTH_SHORT).show();
                    }


                });
            }
        });







D.show();

    }
}
