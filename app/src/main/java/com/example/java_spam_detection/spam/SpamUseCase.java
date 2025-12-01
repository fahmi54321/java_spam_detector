package com.example.java_spam_detection.spam;

import com.example.java_spam_detection.common.BaseObservable;
import com.example.java_spam_detection.networking.SpamApi;

import javax.inject.Inject;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SpamUseCase extends BaseObservable<SpamUseCase.Listener> {
    private final SpamApi spamApi;

    @Inject
    public SpamUseCase(SpamApi spamApi) {
        this.spamApi = spamApi;
    }

    public interface Listener{

        void onSpamFetched(Spam spam);

        void onSpamFetchFailed();
    }

    public void fetchSpamAndNotify(String text){
        TextRequest body = new TextRequest(
                text
        );
        spamApi.fetchSpam(body)
                .enqueue(new Callback<Spam>() {
                    @Override
                    public void onResponse(Call<Spam> call, Response<Spam> response) {
                        if (response.isSuccessful()) {
                            notifySuccess(response.body());
                        } else {
                            notifyFailure();
                        }
                    }

                    @Override
                    public void onFailure(Call<Spam> call, Throwable t) {
                        notifyFailure();
                    }
                });
    }

    private void notifyFailure() {
        for(Listener listener: getListeners()){
            listener.onSpamFetchFailed();
        }
    }

    private void notifySuccess(Spam spam) {
        for(Listener listener: getListeners()){
            listener.onSpamFetched(
                    spam
            );
        }
    }
}
