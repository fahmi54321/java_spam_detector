package com.example.java_spam_detection.screens.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.Nullable;

import com.example.java_spam_detection.screens.common.dialogs.infodialog.InfoViewMvc;
import com.example.java_spam_detection.screens.common.dialogs.infodialog.InfoViewMvcImpl;
import com.example.java_spam_detection.screens.common.dialogs.promptdialog.PromptViewMvc;
import com.example.java_spam_detection.screens.common.dialogs.promptdialog.PromptViewMvcImpl;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerHelper;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerViewMvc;
import com.example.java_spam_detection.screens.common.navdrawer.NavDrawerViewMvcImpl;
import com.example.java_spam_detection.screens.common.toolbar.ToolbarViewMvc;
import com.example.java_spam_detection.screens.spam.SpamViewMvc;
import com.example.java_spam_detection.screens.spam.SpamViewMvcImpl;

import javax.inject.Inject;

public class ViewMvcFactory {
    private final LayoutInflater layoutInflater;
    private final NavDrawerHelper navDrawerHelper;

    @Inject
    public ViewMvcFactory(LayoutInflater layoutInflater, NavDrawerHelper navDrawerHelper) {
        this.layoutInflater = layoutInflater;
        this.navDrawerHelper = navDrawerHelper;
    }

    public ToolbarViewMvc getToolbarViewMvc(@Nullable ViewGroup parent) {
        return new ToolbarViewMvc(
                layoutInflater,
                parent
        );
    }

    public NavDrawerViewMvc getNavDrawerViewMvc(@Nullable ViewGroup parent) {
        return new NavDrawerViewMvcImpl(layoutInflater, parent);
    }

    public PromptViewMvc getPromptViewMvc(@Nullable ViewGroup parent) {
        return new PromptViewMvcImpl(
                layoutInflater,
                parent
        );
    }

    public InfoViewMvc getInfoViewMvc(@Nullable ViewGroup parent) {
        return new InfoViewMvcImpl(
                layoutInflater,
                parent
        );
    }

    public SpamViewMvc getSpamViewMvc(@Nullable ViewGroup parent) {
        return new SpamViewMvcImpl(
                layoutInflater,
                parent
        );
    }
}
