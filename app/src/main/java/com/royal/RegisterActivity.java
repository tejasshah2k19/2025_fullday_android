package com.royal;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    Spinner spinnerCity;

    RadioGroup rgGender;
    RadioButton rbMale,rbFemale;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinnerCity = findViewById(R.id.spinnerRegisterCity);
        rgGender = findViewById(R.id.rgRegisterGender);
        rbMale = findViewById(R.id.rbtRegisterMale);
        rbFemale  = findViewById(R.id.rbtRegisterFemale);


        String cityArray [] = { "----Select City---","Ahmedabad","Surat","Mumbai","Himatnagar"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getApplicationContext(),android.R.layout.simple_list_item_1,cityArray);
        spinnerCity.setAdapter(adapter);


        //set
        //click
            if(rgGender.isSelected()){
                if(rbMale.isChecked()){
                    //male
                }else if(rbFemale.isChecked()){
                    //female
                }
            }
        int index = spinnerCity.getSelectedItemPosition();
        String city = spinnerCity.getSelectedItem().toString();     

    }
}