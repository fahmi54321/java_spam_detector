package com.example.java_spam_detection.common.dependencyinjection.activity;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import com.example.java_spam_detection.screens.common.dialogs.DialogsManager;
import com.example.java_spam_detection.screens.common.fragmentframehelper.FragmentFrameHelper;
import com.example.java_spam_detection.screens.common.fragmentframehelper.FragmentFrameWrapper;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerHelper;
import com.example.java_spam_detection.screens.common.screensnavigator.ScreensNavigator;
import com.example.java_spam_detection.screens.common.toasthelper.ToastHelper;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.qualifiers.ActivityContext;
import dagger.hilt.android.scopes.ActivityScoped;

@Module
@InstallIn(ActivityComponent.class)
public class ActivityModule {

    @Provides
    public static AppCompatActivity appCompatActivity(Activity activity){
        return (AppCompatActivity) activity;
    }

    @Provides
    public LayoutInflater getLayoutInflater(@ActivityContext Context context) {
        return LayoutInflater.from(context);
    }

    @Provides
    public FragmentManager getSupportFragmentManager(AppCompatActivity activity){
        return activity.getSupportFragmentManager();
    }

    @Provides
    public FragmentFrameWrapper getFragmentFrameWrapper(AppCompatActivity activity){
        return (FragmentFrameWrapper) activity;
    }

    @Provides
    public NavDrawerHelper getNavDrawerHelper(AppCompatActivity activity){
        return (NavDrawerHelper) activity;
    }

    @ActivityScoped
    @Provides
    public ToastHelper getToastHelper(@ActivityContext Context context){
        return new ToastHelper(context);
    }

    @ActivityScoped
    @Provides
    public FragmentFrameHelper getFragmentFrameHelper(
            AppCompatActivity activity,
            FragmentFrameWrapper fragmentFrameWrapper,
            FragmentManager fragmentManager
    ){
        return new FragmentFrameHelper(
                activity,
                fragmentFrameWrapper,
                fragmentManager
        );
    }

    @ActivityScoped
    @Provides
    public ScreensNavigator getScreensNavigator(
            FragmentFrameHelper fragmentFrameHelper
    ){
        return new ScreensNavigator(
                fragmentFrameHelper
        );
    }

    @ActivityScoped
    @Provides
    public DialogsManager getDialogsManager(
            FragmentManager fragmentManager
    ){
        return new DialogsManager(fragmentManager);
    }
}
