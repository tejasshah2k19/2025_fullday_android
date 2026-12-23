package com.royal.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClientConfig {
     private static final String BASE_URL =
                "https://diamondgamenode.onrender.com/api/";

        private static Retrofit retrofit;

        public static Retrofit getInstance() {

            if (retrofit == null) {

                retrofit = new Retrofit.Builder()
                        .baseUrl(BASE_URL)
                        .addConverterFactory(
                                GsonConverterFactory.create()
                        )
                        .build();
            }

            return retrofit;
        }
}

