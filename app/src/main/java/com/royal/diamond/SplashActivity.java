package com.royal.diamond;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //2second animated video

        //navigate login screen

        //

        Thread t = new Thread() {
            @Override
            public void run() {

                try {

                    Thread.sleep(2000);
                    Intent intent = new Intent(getApplicationContext(),DiamondLoginActivity.class);
                    startActivity(intent);

                }catch (Exception e){

                }
            }
        };

        t.start();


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