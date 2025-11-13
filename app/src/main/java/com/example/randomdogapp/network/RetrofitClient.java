package com.example.randomdogapp.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Provides a singleton Retrofit instance configured for the random.dog API.
 */
public final class RetrofitClient {

    private static final String BASE_URL = "https://random.dog/";
    private static Retrofit retrofit;

    private RetrofitClient() {
        // No instances.
    }

    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}

