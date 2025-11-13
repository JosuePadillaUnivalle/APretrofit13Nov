package com.example.randomdogapp.network;

import com.example.randomdogapp.model.DogPostRequest;
import com.example.randomdogapp.model.DogPostResponse;
import com.example.randomdogapp.model.DogResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/**
 * Defines the endpoints available for the random.dog API.
 */
public interface ApiService {

    @GET("woof.json")
    Call<DogResponse> getRandomDog();

    /**
     * Demonstrative POST endpoint. The random.dog API does not process this request;
     * it is included for educational purposes only.
     */
    @POST("woof")
    Call<DogPostResponse> sendDogInfo(@Body DogPostRequest request);
}

