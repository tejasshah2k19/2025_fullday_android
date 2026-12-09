package com.royal.diamond;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;

public class DiamondGamePlay extends AppCompatActivity {

    //declare
    ImageButton imgBtn1,imgBtn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_diamond_game_play);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //bind
        imgBtn1 = findViewById(R.id.imgBtnGamePlay1);
        imgBtn2 = findViewById(R.id.imgBtnGamePlay2);


        int b1 = (int)(Math.random()*9)+1;//0.2587521485*10
        int b2 = (int)(Math.random()*9)+1;//0.2587521485*10
        int b3 = (int)(Math.random()*9)+1;//0.2587521485*10



        //logic
        imgBtn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(b1 == 1 || b2 == 1 || b3 == 1){
                    imgBtn1.setBackgroundResource(R.drawable.blast64);
                }else {
                    imgBtn1.setBackgroundResource(R.drawable.diamond24);
                }
            }
        });


        imgBtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(b1 == 2 || b2 == 2 || b3 == 2){
                    imgBtn2.setBackgroundResource(R.drawable.blast64);
                }else {
                    imgBtn2.setBackgroundResource(R.drawable.diamond24);
                }
            }
        });


    }
}