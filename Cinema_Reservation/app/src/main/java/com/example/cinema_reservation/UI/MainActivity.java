package com.example.cinema_reservation.UI;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;

import com.example.cinema_reservation.Adapter.AdapterSlideW;
import com.example.cinema_reservation.Beans.slide1;


import com.example.cinema_reservation.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

import androidx.annotation.NonNull;


import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;


import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    private List<slide1> sllist;
    ViewPager VPW;
    TabLayout TBL;
    String user;
    AdapterSlideW ADW;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if(getIntent()!=null){
            user=getIntent().getStringExtra("username");
            bottomNavigationView = findViewById(R.id.bottom_navigation);
            bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull android.view.MenuItem item) {
                    int id = item.getItemId();
                    Fragment selectedFragment = null;

                    if (id == R.id.reservation) {
                        selectedFragment=new UserFilm();
                        loadFragment(selectedFragment);
                        return true;
                    } else if (id == R.id.details) {
                        selectedFragment = new InfoSalle();
                        loadFragment(selectedFragment);
                        return true;
                    } else if (id == R.id.myreservation) {
                        selectedFragment = new FilmReserve();
                        loadFragment(selectedFragment);
                        return true;
                    }
                    else if (id == R.id.myprofile) {
                    selectedFragment = new ProfileEdit();
                    loadFragment(selectedFragment);
                    return true;
                    }

                    return false;

                }
            });
            bottomNavigationView.setSelectedItemId(R.id.reservation);

        }



    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d("StateDump", "Bundle size: " + outState.size());
        for (String key : outState.keySet()) {
            Log.d("StateDump", key + " -> " + outState.get(key));
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }


}
