package com.example.java_spam_detection.screens.spam;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.java_spam_detection.R;
import com.example.java_spam_detection.screens.common.ViewMvcFactory;
import com.example.java_spam_detection.screens.common.controller.BaseFragment;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SpamFragment extends BaseFragment {

    @Inject
    public SpamController controller;

    @Inject
    public ViewMvcFactory viewMvcFactory;

    public static Fragment newInstance() {
        return new SpamFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        SpamViewMvc viewMvc = viewMvcFactory.getSpamViewMvc(container);
        controller.bindView(viewMvc);
        return viewMvc.getRootView();
    }

    @Override
    public void onStart() {
        super.onStart();
        controller.onStart();
    }

    @Override
    public void onStop() {
        super.onStop();
        controller.onStop();
    }
}