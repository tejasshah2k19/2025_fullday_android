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

public class BackupDiamondGamePlayActivity extends AppCompatActivity {

    ImageButton imgBtn[] = new ImageButton[9];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_backup_diamond_game_play);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //bind
        imgBtn[0] = findViewById(R.id.imgBtnBackup1);
        imgBtn[1] = findViewById(R.id.imgBtnBackup2);
        imgBtn[2] = findViewById(R.id.imgBtnBackup3);
        imgBtn[3] = findViewById(R.id.imgBtnBackup4);
        imgBtn[4] = findViewById(R.id.imgBtnBackup5);
        imgBtn[5] = findViewById(R.id.imgBtnBackup6);
        imgBtn[6] = findViewById(R.id.imgBtnBackup7);
        imgBtn[7] = findViewById(R.id.imgBtnBackup8);
        imgBtn[8] = findViewById(R.id.imgBtnBackup9);


        //click
        for(ImageButton btn : imgBtn){

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    
                }
            });

        }


    }
}