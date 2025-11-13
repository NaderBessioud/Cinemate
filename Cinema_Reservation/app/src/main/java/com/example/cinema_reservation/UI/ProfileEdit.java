package com.example.cinema_reservation.UI;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.activity.result.ActivityResultCallback;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.cinema_reservation.Beans.Imgresponse;
import com.example.cinema_reservation.Beans.User;
import com.example.cinema_reservation.Interface.Crud_User;
import com.example.cinema_reservation.Interface.Gestion_auth;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.hbb20.CountryCodePicker;

import java.io.IOException;
import java.io.InputStream;

import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileEdit extends Fragment  {

    EditText nameet,emailet,cinet,phoneet;
    TextView tname;
    ShapeableImageView userimg;
    FloatingActionButton photoicon;
    MaterialButton updatebtn,passbtn;
    Uri imageuri;
    CountryCodePicker countryCodePicker;
    String img;
    ImageButton logutbtn;
    private ActivityResultLauncher<String> pickImageLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Register the Activity Result launcher
        pickImageLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                new ActivityResultCallback<Uri>() {
                    @Override
                    public void onActivityResult(Uri uri) {
                        if (uri != null) {
                            userimg.setImageURI(uri);
                            imageuri=uri;
                        }
                    }
                }
        );
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View view = inflater.inflate(R.layout.activity_profile_edit, container, false);
        Crud_User service = ApiClient.getClient(getContext()).create(Crud_User.class);
        SharedPreferences prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        int idu = prefs.getInt("idu", -1);

        tname= view.findViewById(R.id.profileFullName);
        nameet = view.findViewById(R.id.nameET);
        emailet = view.findViewById(R.id.emailET);
        cinet = view.findViewById(R.id.CINET);
        phoneet = view.findViewById(R.id.phoneET);
        logutbtn = view.findViewById(R.id.logoutBtn);
        userimg = view.findViewById(R.id.profileImg);
        photoicon = view.findViewById(R.id.profileImagePick);
        passbtn = view.findViewById(R.id.profileUpdatePassbtn);
        updatebtn = view.findViewById(R.id.profileUpdatebtn);
        countryCodePicker = view.findViewById(R.id.countryCodePicker);
        photoicon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickImageLauncher.launch("image/*");
            }
        });

        logutbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPref = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.remove("jwt_token");
                editor.remove("idu");
                editor.apply();
                Intent intent = new Intent(requireContext(), Login.class);
                startActivity(intent);
            }
        });

        passbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fragment updatepassfragment=new PasswordUpdate();
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.container, updatepassfragment)
                        .addToBackStack(null)
                        .commit();
            }
        });
        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uploadImageToServer(imageuri);
                String image=uploadImageToServer(imageuri);
                System.out.println("hay il image "+image);
                User userupdate=new User(idu,image,nameet.getText().toString(),emailet.getText().toString(),cinet.getText().toString(),phoneet.getText().toString(),countryCodePicker.getSelectedCountryCodeWithPlus());
                Call<ResponseBody> updatecall = service.UpdateUser(userupdate);
                updatecall.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    initEditText();
                    StyleableToast.makeText(getContext(),"Profil updated",R.style.SuccessToast).show();

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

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

    private MultipartBody.Part prepareFilePart(String partName, Uri fileUri) throws IOException {
        String fileName = getFileName(fileUri);
        InputStream inputStream = requireContext().getContentResolver().openInputStream(fileUri);
        byte[] bytes = new byte[inputStream.available()];
        inputStream.read(bytes);
        inputStream.close();

        RequestBody requestFile = RequestBody.create(bytes, MediaType.parse("image/*"));
        return MultipartBody.Part.createFormData(partName, fileName, requestFile);
    }

    // Helper function to get file name from Uri
    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            Cursor cursor = requireContext().getContentResolver().query(uri, null, null, null, null);
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    int index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (index >= 0) result = cursor.getString(index);
                }
            } finally {
                if (cursor != null) cursor.close();
            }
        }
        if (result == null) {
            result = uri.getLastPathSegment();
        }
        return result;
    }

    private String uploadImageToServer(Uri uri) {

        Gestion_auth serviceauth = ApiClient.getClient(getContext()).create(Gestion_auth.class);


        try {
            MultipartBody.Part body = prepareFilePart("imageFile", uri);
            Call<Imgresponse> call1 = serviceauth.uploadImage(body);
            call1.enqueue(new Callback<Imgresponse>() {
                @Override
                public void onResponse(Call<Imgresponse> call, Response<Imgresponse> response) {
                    if (response.isSuccessful()) {
                        SharedPreferences prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = prefs.edit();
                        editor.putString("userimg", response.body().getFilename());
                        editor.apply();
                    } else {
                    }
                }

                @Override
                public void onFailure(Call<Imgresponse> call, Throwable t) {
                    System.out.println("hay error "+t.getMessage());
                    Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        SharedPreferences prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);

        return prefs.getString("userimg","");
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
                    nameet.setText(u.getNom());
                    emailet.setText(u.getEmail());
                    cinet.setText(u.getCin());
                    phoneet.setText(u.getPhone());
                    int countryCode = Integer.parseInt(u.getPhonecode().replace("+", ""));
                    countryCodePicker.setCountryForPhoneCode(countryCode);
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