package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SearchView;

import com.example.cinema_reservation.Adapter.AdapterFilm;
import com.example.cinema_reservation.Adapter.SliderAdapter;
import com.example.cinema_reservation.Beans.Film;
import com.example.cinema_reservation.Beans.slide;
import com.example.cinema_reservation.Interface.Crud_Film;
import com.example.cinema_reservation.Interface.FilmClick;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.tabs.TabLayout;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import retrofit2.Call;
import retrofit2.Callback;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class UserFilm extends Fragment implements FilmClick {
private List<slide> lesSlide;
private  List<Film> LesFilmPop;
private ViewPager sld;
private TabLayout ind;
private RecyclerView RVM;
private AdapterFilm adp;
String User;
    private final Handler sliderHandler = new Handler();
    private final Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (sld != null && lesSlide != null && !lesSlide.isEmpty()) {
                int next = sld.getCurrentItem() < lesSlide.size() - 1 ? sld.getCurrentItem() + 1 : 0;
                sld.setCurrentItem(next, true);
                sliderHandler.postDelayed(this, 6000); // schedule next
            }
        }
    };

    @Override
    public void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 4000); // start after 4s
    }

    @Override
    public void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable); // stop updates
    }

    private static final String BASE_URL = "http://192.168.1.2:8080/";
    public static UserFilm newInstance(String user) {
        UserFilm fragment = new UserFilm();
        Bundle args = new Bundle();
        args.putString("user", user);
        fragment.setArguments(args);
        return fragment;
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View view = inflater.inflate(R.layout.activity_user_film, container, false);
        if (getArguments() != null) {
            User = getArguments().getString("user");
        }

    ind=(TabLayout)view.findViewById(R.id.indicateur);
    RVM=(RecyclerView)view.findViewById(R.id.RV_film);

    lesSlide=new ArrayList<>();
    lesSlide.add(new slide(R.drawable.xmen,"XMen","https://www.youtube.com/watch?v=VNxwlx6etXI"));
    lesSlide.add(new slide(R.drawable.spider,"Spider-Man","https://www.youtube.com/watch?v=n9DwoQ7HWvI"));
    lesSlide.add(new slide(R.drawable.expandeble,"Expendables 3","https://www.youtube.com/watch?v=4xD0junWlFc"));
    lesSlide.add(new slide(R.drawable.batman,"Batman","https://www.youtube.com/watch?v=EXeTwQWrcwY"));
sld=(ViewPager)view.findViewById(R.id.slider_pager);
SliderAdapter ad=new SliderAdapter(getContext(),lesSlide);
sld.setAdapter(ad);

ind.setupWithViewPager(sld,true);
LesFilmPop=new ArrayList<>();


AdapterFilm adp1=new AdapterFilm(LesFilmPop,getContext(),UserFilm.this,false);


        Crud_Film service = ApiClient.getClient(getContext()).create(Crud_Film.class);

        Call<List<Film>> call=service.getFilm();
        call.enqueue(new Callback<List<Film>>() {
            @Override
            public void onResponse(Call<List<Film>> call, Response<List<Film>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    System.out.println("Response received: " + response.body());
                    adp = new AdapterFilm(response.body(), getContext(), UserFilm.this, true);
                    RVM.setAdapter(adp);
                } else {
                    System.out.println("Request failed");
                    System.out.println("Code: " + response.code());
                    System.out.println("Error body: " + response.errorBody());

                    try {
                        if (response.errorBody() != null) {
                            System.out.println("Error: " + response.errorBody().string());
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override
            public void onFailure(Call<List<Film>> call, Throwable t) {

            }


        });
RVM.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));
    return view;
    }

    @Override
    public void OnFilmClick(Film f, ImageView FImg,boolean t) {
       /* Intent intent=new Intent(getContext(), CinemaFilm.class);
        intent.putExtra("titre",f.getTitre());
        //intent.putExtra("image",f.getAffiche());
        intent.putExtra("cover",f.getAffiche());
        //intent.putExtra("cover",f.getCover());


        intent.putExtra("trailer",f.getTrailer());
        intent.putExtra("idu",User);
        intent.putExtra("type",t);
        intent.putExtra("idf",f.getId());*/

        Fragment fragment = CinemaFilm.newInstance(f.getId());

        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();


        /*ActivityOptions options= null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            options = ActivityOptions.makeSceneTransitionAnimation(getActivity(),FImg,"sharedName");
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
            startActivity(intent,options.toBundle());
        }*/
    }


    public class SliderTimer extends TimerTask{

        @Override
        public void run() {
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if(sld.getCurrentItem()<lesSlide.size()-1){
                        sld.setCurrentItem(sld.getCurrentItem()+1);



                    }
                    else
                        sld.setCurrentItem(0);
                }
            });
        }
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {

        inflater.inflate(R.menu.menu1,menu);
        MenuItem searchitem =menu.findItem(R.id.search);
        android.widget.SearchView  searchView=(android.widget.SearchView)searchitem.getActionView();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adp.getFilter().filter(newText);
                return false;
            }
        });

        super.onCreateOptionsMenu(menu, inflater);
    }
}
