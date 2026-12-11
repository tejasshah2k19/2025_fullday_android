package com.royal.diamond;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;

import java.util.ArrayList;
import java.util.HashSet;

public class DiamondGamePlay extends AppCompatActivity {

    //declare
    ImageButton imgBtn[] = new ImageButton[9];
    TextView tvScore;
    int score = 200;
    Button btnCheckout;

    int winningCount = 0;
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
        imgBtn[0] = findViewById(R.id.imgBtnGamePlay1);
        imgBtn[1] = findViewById(R.id.imgBtnGamePlay2);
        imgBtn[2] = findViewById(R.id.imgBtnGamePlay3);
        imgBtn[3] = findViewById(R.id.imgBtnGamePlay4);
        imgBtn[4] = findViewById(R.id.imgBtnGamePlay5);
        imgBtn[5] = findViewById(R.id.imgBtnGamePlay6);
        imgBtn[6] = findViewById(R.id.imgBtnGamePlay7);
        imgBtn[7] = findViewById(R.id.imgBtnGamePlay8);
        imgBtn[8] = findViewById(R.id.imgBtnGamePlay9);
        tvScore = findViewById(R.id.tvGamePlayScore);
        btnCheckout = findViewById(R.id.btnGamePlayCheckout);

        HashSet<ImageButton> bombs = new HashSet<>();

        while(bombs.size() < 3){
                int index = (int)(Math.random()*9);
                Log.i("bomb",index+"");
                bombs.add(imgBtn[index]);
        }

        //logic
        for(ImageButton iBtn : imgBtn){

            iBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(bombs.contains(iBtn)){
                        iBtn.setBackgroundResource(R.drawable.blast64);
                        gameOver();
                    }else {
                        iBtn.setBackgroundResource(R.drawable.diamond24);
                        reCalculateScore();
                    }
                }
            });
        }

        //checkout
        btnCheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),DiamondGameMenuActivity.class);
                startActivity(intent);
            }
        });


    }//method


    private void gameOver(){
        Toast.makeText(getApplicationContext(),"Sorry Bad luck",Toast.LENGTH_LONG).show();;
        Intent intent = new Intent(getApplicationContext(), DiamondGameMenuActivity.class);
        startActivity(intent);
    }

    private void reCalculateScore(){
        winningCount++;
        score = score * 2;
        tvScore.setText(score+"");

        if(winningCount >= 3){
            btnCheckout.setVisibility(View.VISIBLE);
        }
    }

}//class