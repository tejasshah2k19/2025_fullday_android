package com.royal.api;

import com.royal.model.ResponseModel;
import com.royal.model.UserModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface UserApi {


    @POST("auth/signup")
    Call<Object> signupApi(@Body UserModel user);

    @POST("auth/login")
    Call<ResponseModel> loginApi(@Body UserModel user);

    @GET("users/leaderboard")
    Call<Object> leaderBoardApi();
}
