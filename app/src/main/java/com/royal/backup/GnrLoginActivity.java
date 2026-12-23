package com.royal.backup;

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

import com.royal.HomeActivity;
import com.royal.R;

public class GnrLoginActivity extends AppCompatActivity {

    Button btnSubmit;

    EditText edtUsername;
    EditText edtPassword;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gnr_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSubmit = findViewById(R.id.btnBackupLoginSubmit);
        edtUsername = findViewById(R.id.edtBackupLoginUsername);
        edtPassword = findViewById(R.id.edtBackupLoginPassword);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userName = edtUsername.getText().toString();
                String password =edtPassword.getText().toString();
                boolean isError = false;

                if(userName.isBlank()){
                    edtUsername.setError("Please Enter Username");
                    isError = true;
                }

                if(password.isEmpty()){
                    edtPassword.setError("Please Enter Password");
                    isError = true;
                }

                if(isError){
                    Toast.makeText(getApplicationContext(),"Please fix Errors",Toast.LENGTH_LONG).show();
                }else{

                    Log.i("LoginActivity","userName => "+userName);
                    Log.i("LoginActivity","password => "+password);
                    //activity -> activity
                    Intent intent = new Intent(getApplicationContext(), HomeActivity.class);
                    startActivity(intent);
                }
            }
        });
    }
}










