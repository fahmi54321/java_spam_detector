package com.example.java_spam_detection.common.dependencyinjection.app;

import com.example.java_spam_detection.common.Constants;
import com.example.java_spam_detection.networking.LoggingInterceptor;
import com.example.java_spam_detection.networking.SpamApi;
import com.example.java_spam_detection.screens.common.dialogs.DialogsEventBus;

import java.util.concurrent.TimeUnit;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public OkHttpClient client(LoggingInterceptor loggingInterceptor){
        return new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.MINUTES)
                .readTimeout(10, TimeUnit.MINUTES)
                .writeTimeout(10, TimeUnit.MINUTES)
                .addInterceptor(loggingInterceptor)
                .build();
    }

    @Provides
    @Singleton
    public  LoggingInterceptor loggingInterceptor(){
        return new LoggingInterceptor();
    }

    @Provides
    public SpamApi getSpamApi(Retrofit retrofit){
        return retrofit.create(SpamApi.class);
    }

    @Singleton
    @Provides
    public Retrofit getRetrofit(OkHttpClient client){
        return new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Singleton
    @Provides
    public DialogsEventBus getDialogsEventBus() {
        return new DialogsEventBus();
    }
}
