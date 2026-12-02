package com.royal;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    //1
    //declare
    EditText edtUsername;
    EditText edtPassword;
    Button btnLogin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //2
        //binding
        edtUsername = findViewById(R.id.edtLoginUsername);
        edtPassword = findViewById(R.id.edtLoginPassword);
        btnLogin = findViewById(R.id.btnLoginSubmit);

        //3
        //logic
        //click event
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                   String userName = edtUsername.getText().toString();
                   String password = edtPassword.getText().toString();

                Log.i("LoginActivity","Username =>"+userName);
                Log.i("LoginActivity","password =>"+password);

                    //validate
                    boolean isError = false;
                    if(userName.isEmpty()){
                        edtUsername.setError("Please Enter Username");
                        isError = true;
                    }

                    if(password.isEmpty()){
                        edtPassword.setError("Please Enter Password");
                        isError = true;
                    }


                    if(!isError){

                        // login
                        Toast.makeText(getApplicationContext(),"Login done",Toast.LENGTH_LONG).show();
                        //home
                        Intent intent = new Intent(getApplicationContext(),HomeActivity.class);
                        startActivity(intent);

                    }

            }
        });



    }
}






