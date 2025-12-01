package com.example.java_spam_detection.networking;

import android.util.Log;

import androidx.annotation.NonNull;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class LoggingInterceptor implements Interceptor {

    @NonNull
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();

        long t1 = System.nanoTime();
        System.out.println(String.format("➡️ Sending request %s on %s%n%s",
                request.url(), chain.connection(), request.headers()));

        Response response = chain.proceed(request);

        long t2 = System.nanoTime();
        System.out.println(String.format("⬅️ Received response for %s in %.1fms%nStatus Code: %d",
                response.request().url(), (t2 - t1) / 1e6d, response.code()));

        // ambil sebagian body (misalnya 200 karakter max)
        ResponseBody responseBody = response.peekBody(200);
        System.out.println("Response Preview: " + responseBody.string());

        return response;
    }
}
