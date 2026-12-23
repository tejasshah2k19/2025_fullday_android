package com.royal.diamond;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;

import java.io.IOException;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        ImageView image = new ImageView(this);
        image.setScaleType(ImageView.ScaleType.FIT_CENTER);   // shows the whole GIF
        image.setBackgroundColor(Color.rgb(40, 28, 80));      // same color as GIF background
        setContentView(image);



        new Thread(() -> {
            try {
                Drawable gif = ImageDecoder.decodeDrawable(
                        ImageDecoder.createSource(getResources(), R.drawable.dancing_diamonds));

                runOnUiThread(() -> {   // update the screen on the main thread
                    image.setImageDrawable(gif);
                    if (gif instanceof AnimatedImageDrawable) {
                        ((AnimatedImageDrawable) gif).start();
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();


        //2second animated video

        //navigate login screen

        //

        Thread t = new Thread() {
            @Override
            public void run() {

                try {

                    Thread.sleep(4000);
                    Intent intent = new Intent(getApplicationContext(),DiamondLoginActivity.class);
                    startActivity(intent);

                }catch (Exception e){

                }
            }
        };

        t.start();


    }
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController c = getWindow().getInsetsController();
            if (c != null) {
                c.hide(WindowInsets.Type.systemBars());
                c.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        }
    }
}

//
//class A extends AppCompatActivity implements  Runnable {
//    @Override
//    public void run() {
//
//        try {
//
//            Thread.sleep(2000);
//            Intent intent = new Intent(getApplicationContext(),DiamondLoginActivity.class);
//            startActivity(intent);
//
//        }catch (Exception e){
//
//        }
//    }
//}