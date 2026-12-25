package com.royal.diamond;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.royal.R;
import com.royal.api.UserApi;
import com.royal.config.RetrofitClientConfig;
import com.royal.model.ResponseModel;
import com.royal.model.UserModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DiamondLoginActivity extends AppCompatActivity {

    EditText edtUsername,edtPassword;
    Button btnLogin;

    TextView tvDiamondLoginSignupLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_diamond_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtUsername = findViewById(R.id.edtDiamondLoginUsername);
        edtPassword = findViewById(R.id.edtDiamondLoginPassword);
        btnLogin = findViewById(R.id.btnDiamondLoginSubmit);
        tvDiamondLoginSignupLink = findViewById(R.id.tvDiamondLoginSignupLink);

        //login btn
        //click
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userName = edtUsername.getText().toString();
                String password = edtPassword.getText().toString();
                //validation

//                if(userName.equals("shakira") && password.equals("11111111")){
//                    Toast.makeText(getApplicationContext(),"Login Success",Toast.LENGTH_LONG).show();
//                    Intent intent = new Intent(getApplicationContext(), DiamondGameMenuActivity.class);
//
//                    SharedPreferences sp = getSharedPreferences("diamond_game",MODE_PRIVATE);
//                    SharedPreferences.Editor editor = sp.edit();
//                    editor.putString("firstName","Shakira");
//                    editor.putString("lastName","Patel");
//                    editor.putInt("credits",5000);
////                    editor.commit();
//                    editor.apply();
//
//
//                    startActivity(intent);
//
//                }else{
//                    Toast.makeText(getApplicationContext(),"Invalid Credentials",Toast.LENGTH_LONG).show();
//                }

                UserModel user = new UserModel();
                user.setEmail(userName);
                user.setPassword(password);

                loginProcess(user);
            }
        });


        tvDiamondLoginSignupLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), DiamondSignupActivity.class);
                startActivity(intent);
            }
        });
        //username / email
        //password

        //firstName : shakira
        //lastName  : patel
        //usernamer : shakira
        //password : 11111111
        //credit : 5000

    }

    private void loginProcess(UserModel user){

        Retrofit retrofit = RetrofitClientConfig.getInstance();
        UserApi userApi = retrofit.create(UserApi.class);

        userApi.loginApi(user).enqueue(new Callback<ResponseModel>() {
            @Override
            public void onResponse(Call<ResponseModel> call, Response<ResponseModel> response) {

                Log.i("LoginActivity",response.code()+"");

                if(response.code() == 200){

                    ResponseModel responseModel  =   response.body();
                    UserModel user = responseModel.getUser();

                    SharedPreferences sp = getSharedPreferences("DiamondGame",MODE_PRIVATE);
                   SharedPreferences.Editor edit =  sp.edit();

                   edit.putInt("credit",user.getCredit());
                   edit.putString("userName",user.getEmail());
                   edit.putString("firstName",user.getFirstName());
                   edit.putString("lastName",user.getLastName());

                   edit.apply();

                    //navigate to home
                    Intent intent= new Intent(getApplicationContext(), DiamondGameMenuActivity.class);
                    startActivity(intent);

                }else{
                    //toast invalid credentials

                }
            }

            @Override
            public void onFailure(Call<ResponseModel> call, Throwable t) {

            }
        });




//        userApi.loginApi(user).enqueue(new Callback<ResponseModel>() {
//
//            @Override
//            public void onResponse(Call<ResponseModel> call, Response<ResponseModel> response) {
//                Log.i("LoginActivity",response+"");
//                Log.i("LoginActivity",response.body()+"");
//
//                Log.i("LoginActivity",response.code()+"");
//                if(response.code() == 200){
//                    //navigate to home
//                    Intent intent= new Intent(getApplicationContext(), DiamondGameMenuActivity.class);
//                    startActivity(intent);
//
//                }else{
//                    //toast invalid credentials
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ResponseModel> call, Throwable t) {
//                Log.i("LoginActivity",t.toString());
//            }
//        });


    }
}