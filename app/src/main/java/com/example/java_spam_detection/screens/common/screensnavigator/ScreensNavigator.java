package com.example.java_spam_detection.screens.common.screensnavigator;

import com.example.java_spam_detection.screens.common.fragmentframehelper.FragmentFrameHelper;
import com.example.java_spam_detection.screens.spam.SpamFragment;

public class ScreensNavigator {
    private final FragmentFrameHelper fragmentFrameHelper;

    public ScreensNavigator(FragmentFrameHelper fragmentFrameHelper) {

        this.fragmentFrameHelper = fragmentFrameHelper;
    }

    public void onBackPressed() {
        fragmentFrameHelper.navigateUp();
    }

    public void toSpam() {
        fragmentFrameHelper.replaceFragmentAndClearBackstack(SpamFragment.newInstance());
    }
}
