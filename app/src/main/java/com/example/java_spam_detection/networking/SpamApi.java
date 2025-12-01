package com.example.java_spam_detection.networking;

import com.example.java_spam_detection.spam.Spam;
import com.example.java_spam_detection.spam.TextRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface SpamApi {

    @POST("/predict")
    Call<Spam> fetchSpam(@Body TextRequest request);
}
