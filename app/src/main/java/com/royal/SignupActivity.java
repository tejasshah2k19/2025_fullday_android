package com.royal;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignupActivity extends AppCompatActivity {


    //1 : declare
    TextView tvLoginLink;
    Button btnSignup;
    EditText edtFullName,edtUsername,edtPassword;

    RadioButton rbMale,rbFemale;
    RadioGroup rgGender;

    Spinner citySpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //2 : Bind
        tvLoginLink = findViewById(R.id.tvSignupLoginLink);
        btnSignup = findViewById(R.id.btnSignupSubmit);
        edtFullName  = findViewById(R.id.edtSignupName);
        edtUsername = findViewById(R.id.edtSignupUserName);
        edtPassword = findViewById(R.id.edtSignupPassword);
        rbMale = findViewById(R.id.rbtSignupGenderMale);
        rbFemale = findViewById(R.id.rbtSignupGenderFeMale);
        rgGender = findViewById(R.id.rgSignupGenderRG);
        citySpinner = findViewById(R.id.spSignupCity);

       //3 : Logic
        tvLoginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Intent
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(intent);
            }
        });


        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


               String fullName = edtFullName.getText().toString();
               String userName = edtUsername.getText().toString();
               String password = edtPassword.getText().toString();

                boolean isError = false;

                if(fullName.isBlank()){
                    edtFullName.setError("Please Enter Full name");
                    isError = true;
                }

                if(userName.isBlank()){
                    edtUsername.setError("Please Enter Username");
                    isError=  true;
                }

                if(password.isBlank()){
                    edtPassword.setError("Please Enter Password");
                    isError = true;
                }

                if( !rbMale.isChecked() && !rbFemale.isChecked()){
                    isError = true;
                    rbMale.setError("");
                    rbFemale.setError("");
                }


                if(!isError){
                    Log.i("SignupActivity","fullName => "+fullName);
                    Log.i("SignupActivity","userName => "+userName);
                    Log.i("SignupActivity","password => "+password);
                    //city ?
                    //db insert
                    //signup success msg
                    Toast.makeText(getApplicationContext(),"Signup done",Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    startActivity(intent);

                }


            }
        });

        String cityArray[] = {"Surat","Ahmedabad","Himmatnagar","Gandhinagar"};

        ArrayAdapter adapter = new ArrayAdapter(getApplicationContext(),android.R.layout.simple_list_item_1,cityArray);
        citySpinner.setAdapter(adapter);

    }
}