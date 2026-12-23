package com.royal.diamond;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;
import com.royal.api.UserApi;
import com.royal.config.RetrofitClientConfig;
import com.royal.model.UserModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DiamondSignupActivity extends AppCompatActivity {

    TextView edtFirstname,edtLastname,edtUsername,edtPassword;

    Button btnSubmit;

    TextView tvExistingUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_diamond_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSubmit = findViewById(R.id.btnDiamondSignupSubmit);
        edtFirstname = findViewById(R.id.edtDiamondSignupFirstname);
        edtLastname = findViewById(R.id.edtDiamondSignupLastname);
        edtUsername = findViewById(R.id.edtDiamondSignupUsername);
        edtPassword = findViewById(R.id.edtDiamondSignupPassword);
        tvExistingUser = findViewById(R.id.tvDiamondSignupLoginLink);


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String firstName  = edtFirstname.getText().toString();
                String lastName = edtLastname.getText().toString();
                String userName = edtUsername.getText().toString();
                String password = edtPassword.getText().toString();

                UserModel user = new UserModel();
                user.setFirstName(firstName);
                user.setLastName(lastName);
                user.setEmail(userName);
                user.setPassword(password);
                user.setCredit(56000);

                signupProcess(user);

            }
        });

        tvExistingUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),DiamondLoginActivity.class);
                startActivity(intent);
            }
        });
    }


    private void signupProcess(UserModel user){
        Log.i("SignupActivity","FirstName"+user.getFirstName());

        //api
        //https://diamondgamenode.onrender.com/api/auth/signup
        //POST
        //firstName lastName email password credit
        Retrofit retrofit =  RetrofitClientConfig.getInstance();
        UserApi userApi =   retrofit.create(UserApi.class);


        userApi.signupApi(user).enqueue(new Callback<Object>() {
            @Override
            public void onResponse(Call<Object> call, Response<Object> response) {
                    //success
                Log.i("SignupActivity",response.message());
                Log.i("SignupActivity",response.code()+"");

                if(response.code() == 201){
                    //toast signup done
                    //navigate to login
                }else{
                    //error
                }


            }

            @Override
            public void onFailure(Call<Object> call, Throwable t) {
                //server side error
                Log.i("SignupActivity",t.toString());

            }
        });

    }
}