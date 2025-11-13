package com.example.cinema_reservation.UI;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;


import com.example.cinema_reservation.Beans.Chaise;
import com.example.cinema_reservation.Beans.PaymentResponse;
import com.example.cinema_reservation.Interface.PaymentApi;
import com.example.cinema_reservation.Interface.Reservation;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.view.MotionEvent;

import android.widget.Toast;


import com.stripe.android.PaymentConfiguration;
import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.PaymentSheetResult;

import java.util.ArrayList;

import java.util.List;


import io.github.muddz.styleabletoast.StyleableToast;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CinemaRoomActivity extends AppCompatActivity {

    private GridLayout seatGrid;
    private int rows ;
    private int cols = 15;
    int totalSeats = 29;
    FloatingActionButton fab;
    //private Set<String> reservedSeats = new HashSet<>();
    public ArrayList<Chaise> mylist = new ArrayList<>();
    public ArrayList<Chaise> reservedSeats = new ArrayList<>();

    private final int margin = 8;
    private PaymentSheet paymentSheet;
    private String paymentIntentClientSecret;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cinema_room);
        fab = findViewById(R.id.draggable_fab);
        seatGrid = findViewById(R.id.seat_grid);
        if(getIntent() != null){
            totalSeats=getIntent().getIntExtra("nbplaces",29);
        }
        seatGrid.setColumnCount(cols);
        rows=(int) Math.ceil((double) totalSeats / (cols-2));

        seatGrid.setRowCount(rows);

        PaymentConfiguration.init(this, "pk_test_51SLobbDPBaiQDVugKy8bbyMzIdChY09Sc7nZlUMPxwVUehKOk9ZwwBBxyEz7U2QAsmeLSADQzasbevtqktmmDMvH00GSLcReKA");
        paymentSheet = new PaymentSheet(this, paymentSheetResult -> {
            if (paymentSheetResult instanceof PaymentSheetResult.Completed) {
                StyleableToast.makeText(this, "Payment successful!", R.style.SuccessToast).show();
                Reserver(mylist);
                startActivity(new Intent(CinemaRoomActivity.this, MainActivity.class));
            } else if (paymentSheetResult instanceof PaymentSheetResult.Canceled) {
                StyleableToast.makeText(this, "Payment canceled", R.style.InfoToast).show();
            } else if (paymentSheetResult instanceof PaymentSheetResult.Failed) {
                PaymentSheetResult.Failed failed = (PaymentSheetResult.Failed) paymentSheetResult;
                StyleableToast.makeText(this, "Payment failed: " + failed.getError().getLocalizedMessage(), R.style.FailureToast).show();
            }
        });



        // Get screen width to calculate seat size
        DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int screenWidth = metrics.widthPixels - 32;

        int totalCols = cols + 1;

        int seatSize = screenWidth / totalCols;

        if (getIntent() != null) {


            Reservation service = ApiClient.getClient(CinemaRoomActivity.this).create(Reservation.class);
            Call<List<Chaise>> call1 = service.GetReservedChaises(getIntent().getIntExtra("idp", -1));
            call1.enqueue(new Callback<List<Chaise>>() {
                @Override
                public void onResponse(Call<List<Chaise>> call, Response<List<Chaise>> response) {
                    reservedSeats = (ArrayList<Chaise>) response.body();
                    System.out.println("hay reserved seat"+response.body().size());

                    System.out.println("hay reserved seat baaed"+reservedSeats);
                    addSeats(seatSize);
                }

                @Override
                public void onFailure(Call<List<Chaise>> call, Throwable t) {

                }
            });
        }

        fab.setOnTouchListener(new View.OnTouchListener() {
            float dX, dY, startX, startY;
            int lastAction;
            final int CLICK_THRESHOLD = 10; // pixels

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        dX = v.getX() - event.getRawX();
                        dY = v.getY() - event.getRawY();
                        startX = event.getRawX();
                        startY = event.getRawY();
                        lastAction = MotionEvent.ACTION_DOWN;
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        float newX = event.getRawX() + dX;
                        float newY = event.getRawY() + dY;

                        View parent = (View) v.getParent();
                        int parentWidth = parent.getWidth();
                        int parentHeight = parent.getHeight();
                        int fabWidth = v.getWidth();
                        int fabHeight = v.getHeight();

                        newX = Math.max(0, Math.min(newX, parentWidth - fabWidth));
                        newY = Math.max(0, Math.min(newY, parentHeight - fabHeight));

                        v.setX(newX);
                        v.setY(newY);
                        lastAction = MotionEvent.ACTION_MOVE;
                        return true;

                    case MotionEvent.ACTION_UP:
                        float endX = event.getRawX();
                        float endY = event.getRawY();
                        float deltaX = Math.abs(endX - startX);
                        float deltaY = Math.abs(endY - startY);

                        if (deltaX < CLICK_THRESHOLD && deltaY < CLICK_THRESHOLD) {
                            // treat as click
                            long amount = 20 * 100 * mylist.size();
                            System.out.println("Amount to charge: " + amount);

                            PaymentApi service = ApiClient.getClient(CinemaRoomActivity.this).create(PaymentApi.class);
                            Call<PaymentResponse> call = service.createPaymentIntent(amount);
                            call.enqueue(new Callback<PaymentResponse>() {
                                @Override
                                public void onResponse(Call<PaymentResponse> call, Response<PaymentResponse> response) {
                                    if (response.isSuccessful() && response.body() != null) {
                                        paymentIntentClientSecret = response.body().getClientSecret();

                                        PaymentSheet.Configuration configuration = new PaymentSheet.Configuration.Builder("Cinemate")
                                                .build();

                                        paymentSheet.presentWithPaymentIntent(paymentIntentClientSecret, configuration);
                                    } else {
                                        Toast.makeText(getApplicationContext(), "Failed to create PaymentIntent", Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<PaymentResponse> call, Throwable t) {
                                    Toast.makeText(getApplicationContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                        return true;
                }
                return false;
            }
        });






    }

    private void addSeats(int seatSize) {
        int seatIndex = 0;
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= cols; col++) {
                if (seatIndex >= totalSeats) break;
                if (col == 3 || col ==13) {
                    View empty = new View(this);
                    GridLayout.LayoutParams paramsEmpty = new GridLayout.LayoutParams();
                    paramsEmpty.width = seatSize;
                    paramsEmpty.height = seatSize;

                    empty.setLayoutParams(paramsEmpty);
                    seatGrid.addView(empty);
                    continue;
                }

                ImageView seat = new ImageView(this);
                String letter = String.valueOf((char)('A' + row - 1));
                Chaise c = new Chaise(col,letter);
                seat.setTag(R.id.seat_row_tag,letter);
                seat.setTag(R.id.seat_col_tag,col);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = seatSize;
                params.height = seatSize;
                params.setMargins(margin, margin, margin, margin);
                seat.setLayoutParams(params);

                if (reservedSeats.contains(c)) {
                    seat.setImageResource(R.drawable.chairw);
                    seat.setTag(R.id.seat_state_tag,"reserved");
                } else {
                    seat.setImageResource(R.drawable.chairr);
                    seat.setTag(R.id.seat_state_tag,"available");


                    seat.setOnClickListener(v -> {
                        ImageView clickedSeat = (ImageView) v;
                        String state = (String) clickedSeat.getTag(R.id.seat_state_tag);
                        Chaise ch=new Chaise((int)clickedSeat.getTag(R.id.seat_col_tag),(String.valueOf(clickedSeat.getTag(R.id.seat_row_tag))));
                        if (state.equals("available")) {
                            clickedSeat.setImageResource(R.drawable.chairw);
                            clickedSeat.setTag("reserved");
                            mylist.add(ch);
                        } else {
                            clickedSeat.setImageResource(R.drawable.chairr);
                            clickedSeat.setTag("available");
                            mylist.remove(ch);
                        }
                    });
                }

                seatGrid.addView(seat);
                seatIndex++;
            }

        }
    }

    public void Reserver(List<Chaise> seats) {
        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        int idu = prefs.getInt("idu", -1);
        Reservation service = ApiClient.getClient(CinemaRoomActivity.this).create(Reservation.class);

        Call<ResponseBody> call = service.ChangerEtat(seats,getIntent().getIntExtra("idp",-1),idu);

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Log.i("test",""+R.drawable.trans1);

                StyleableToast.makeText(CinemaRoomActivity.this,"Successfull reservation",R.style.SuccessToast).show();

            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }


        });

    }





}
