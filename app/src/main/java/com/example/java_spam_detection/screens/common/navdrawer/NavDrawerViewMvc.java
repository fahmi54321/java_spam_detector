package com.example.java_spam_detection.screens.common.navdrawer;

import android.widget.FrameLayout;

import com.example.java_spam_detection.screens.common.views.ObservableViewMvc;

public interface NavDrawerViewMvc extends ObservableViewMvc<NavDrawerViewMvc.Listener> {

    interface Listener{
        void onQuestionListClicked();
    }

    FrameLayout getFragmentFrame();
    boolean isDrawerOpen();
    void openDrawer();
    void closeDrawer();
}
