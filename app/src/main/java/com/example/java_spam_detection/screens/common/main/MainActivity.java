package com.example.java_spam_detection.screens.common.main;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.annotation.Nullable;

import com.example.java_spam_detection.screens.common.ViewMvcFactory;
import com.example.java_spam_detection.screens.common.controller.BaseActivity;
import com.example.java_spam_detection.screens.common.fragmentframehelper.FragmentFrameWrapper;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerHelper;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerViewMvc;
import com.example.java_spam_detection.screens.common.screensnavigator.ScreensNavigator;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends BaseActivity implements
        FragmentFrameWrapper,
        NavDrawerViewMvc.Listener,
        NavDrawerHelper {
    @Inject
    public ScreensNavigator mScreensNavigator;
    @Inject
    public ViewMvcFactory viewMvcFactory;
    private NavDrawerViewMvc mViewMvc;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewMvc = viewMvcFactory.getNavDrawerViewMvc(null);
        setContentView(mViewMvc.getRootView());
        if (savedInstanceState == null) {
            mScreensNavigator.toSpam();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        mViewMvc.registerListener(this);
    }

    @Override
    protected void onStop() {
        super.onStop();
        mViewMvc.unregisterListener(this);
    }

    @Override
    public void onQuestionListClicked() {
        mScreensNavigator.toSpam();
    }

    @Override
    public void onBackPressed() {
        if(isDrawerOpen()){
            closeDrawer();
        }else{
            super.onBackPressed();
        }
    }

    @Override
    public FrameLayout getFragmentFrame() {
        return mViewMvc.getFragmentFrame();
    }

    @Override
    public void openDrawer() {
        mViewMvc.openDrawer();
    }

    @Override
    public void closeDrawer() {
        mViewMvc.closeDrawer();
    }

    @Override
    public boolean isDrawerOpen() {
        return mViewMvc.isDrawerOpen();
    }
}
