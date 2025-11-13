package com.example.cinema_reservation.Service;

import android.Manifest;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.example.cinema_reservation.Beans.FcmTokenRequest;
import com.example.cinema_reservation.Interface.Gestion_Api;
import com.example.cinema_reservation.R;
import com.example.cinema_reservation.UI.Login;
import com.example.cinema_reservation.Utils.ApiClient;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyFirebaseService extends FirebaseMessagingService {

    private static final String TAG = "FCM_DEBUG";
    private static final String CHANNEL_ID = "default_channel";

    /**
     * Called when a new token is generated or the existing token is refreshed.
     * This is the primary way the token is delivered by Firebase.
     */
    @Override
    public void onNewToken(@NonNull String token) {
        SharedPreferences prefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
        prefs.edit().putString("fcm_token", token).apply();

        Log.d("FCM_Token", "Refreshed/New token received: " + token);

    }


    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);

        // Show notification
        if (remoteMessage.getNotification() != null) {
            showNotification(remoteMessage.getNotification().getTitle(),
                    remoteMessage.getNotification().getBody());
        }
    }



    private void showNotification(String title, String message) {

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if(ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)  == PackageManager.PERMISSION_GRANTED){
                NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Default Notifications", NotificationManager.IMPORTANCE_HIGH);
                    manager.createNotificationChannel(channel);
                }

                NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "FCM_CHANNEL")
                        .setContentTitle(title)
                        .setContentText(message)
                        .setSmallIcon(R.drawable.ic_notification) // Using a standard launcher icon placeholder
                        .setAutoCancel(true);

                manager.notify(0, builder.build());
            }
        }

    }
}
