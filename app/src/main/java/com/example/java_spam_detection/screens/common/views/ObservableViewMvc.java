package com.example.java_spam_detection.screens.common.views;

public interface ObservableViewMvc<ListenerType> extends ViewMvc{
    void registerListener(ListenerType listener);

    void unregisterListener(ListenerType listener);
}
