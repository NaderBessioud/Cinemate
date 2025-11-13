package com.example.cinema_reservation.UI;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.User;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.Crud_User;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PasswordUpdate extends Fragment {
    EditText oldpass,pass,rpass;
    MaterialButton updatebtn;
    ImageButton backbtn;
    TextView tname;
    ShapeableImageView userimg;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View view = inflater.inflate(R.layout.activity_password_update, container, false);
        oldpass=view.findViewById(R.id.opassET);
        pass=view.findViewById(R.id.passET);
        rpass=view.findViewById(R.id.rpassET);
        backbtn=view.findViewById(R.id.backarrouwup);
        updatebtn=view.findViewById(R.id.passprofileUpdatebtn);
        userimg = view.findViewById(R.id.passprofileImg);
        tname= view.findViewById(R.id.passprofileFullName);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fragment editprofile=new ProfileEdit();
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.container, editprofile)
                        .addToBackStack(null)
                        .commit();
            }
        });

        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                int idu = prefs.getInt("idu", -1);
                Crud_User service = ApiClient.getClient(getContext()).create(Crud_User.class);

                Call<Boolean> call=service.CheckOldPass(idu,oldpass.getText().toString());
                call.enqueue(new Callback<Boolean>() {
                    @Override
                    public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                        if(response.isSuccessful()){

                                if(rpass.getText().toString().equals(pass.getText().toString())) {
                                    if(response.body()){
                                    Call<ResponseBody> call1=service.UpdateUserPass(idu,pass.getText().toString());
                                    call1.enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                            Fragment editprofile=new ProfileEdit();
                                            requireActivity().getSupportFragmentManager()
                                                    .beginTransaction()
                                                    .replace(R.id.container, editprofile)
                                                    .addToBackStack(null)
                                                    .commit();

                                        }

                                        @Override
                                        public void onFailure(Call<ResponseBody> call, Throwable t) {

                                        }
                                    });
                                }
                                else {
                                        StyleableToast.makeText(getContext(),"Verify your old password",R.style.FailureToast).show();

                                }
                            }
                            else{
                                    StyleableToast.makeText(getContext(),"The 2 passwords are different",R.style.FailureToast).show();


                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<Boolean> call, Throwable t) {

                    }
                });
            }
        });


        initEditText();
        return view;
    }

    public Bitmap decodeBase64ToBitmap(String base64Str) {
        if (base64Str.startsWith("data:image")) {
            base64Str = base64Str.substring(base64Str.indexOf(",") + 1);
        }
        byte[] decodedBytes = Base64.decode(base64Str, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }


    private void initEditText(){
        Crud_User service = ApiClient.getClient(getContext()).create(Crud_User.class);
        SharedPreferences prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        int idu = prefs.getInt("idu", -1);
        Call<User> call=service.getUserById(idu);
        call.enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if(response.isSuccessful()){
                    User u=response.body();
                    tname.setText(u.getNom());

                    if(u.getImage()!= "" && u.getImage()!= null){
                        Bitmap bitmapaff = decodeBase64ToBitmap(u.getImage());

                        userimg.setImageBitmap(bitmapaff);
                    }
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {

            }
        });
    }
}