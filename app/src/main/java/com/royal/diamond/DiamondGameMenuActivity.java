package com.royal.diamond;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;

public class DiamondGameMenuActivity extends AppCompatActivity {

    TextView tvCredit,tvUserName;

    Button btnPlay;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_diamond_game_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnPlay = findViewById(R.id.btnGameMenuPlay);
        tvCredit  = findViewById(R.id.tvDiamondGameMenuCREDITS);
        tvUserName = findViewById(R.id.tvDiamondGameMenuUsername);


        SharedPreferences sp = getSharedPreferences("DiamondGame",MODE_PRIVATE);

        String firstName = sp.getString("firstName","User");
        int credit  = sp.getInt("credit",0);

        tvCredit.setText(credit+"");
        tvUserName.setText(firstName);

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), DiamondGamePlay.class);
                startActivity(intent);
            }
        });
    }
}