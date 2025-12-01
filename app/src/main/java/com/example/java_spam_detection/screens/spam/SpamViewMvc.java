package com.example.java_spam_detection.screens.spam;

import com.example.java_spam_detection.screens.common.views.ObservableViewMvc;

public interface SpamViewMvc extends ObservableViewMvc<SpamViewMvc.Listener> {


    public interface Listener {

        void predict();
    }

    String getEdtInput();

    void setPredict(String prediction);

    void showProgressIndicator();

    void hideProgressIndicator();

}
