package com.example.java_spam_detection.screens.spam;

import com.example.java_spam_detection.screens.common.dialogs.DialogsEventBus;
import com.example.java_spam_detection.screens.common.dialogs.DialogsManager;
import com.example.java_spam_detection.screens.common.dialogs.promptdialog.PromptDialogEvent;
import com.example.java_spam_detection.spam.Spam;
import com.example.java_spam_detection.spam.SpamUseCase;

import java.io.Serializable;

import javax.inject.Inject;

public class SpamController implements SpamViewMvc.Listener, SpamUseCase.Listener, DialogsEventBus.Listener {

    private final SpamUseCase spamUseCase;
    private final DialogsManager dialogsManager;
    private final DialogsEventBus dialogsEventBus;

    private SpamViewMvc viewMvc;

    private enum ScreenState{
        IDLE, PREDICTED, NETWORK_ERROR
    }

    private ScreenState screenState = ScreenState.IDLE;

    private static final String DIALOG_ID_NETWORK_ERROR = "DIALOG_SPAM_ID_NETWORK_ERROR";
    public static final String SAVED_STATE_SCREEN_STATE = "SPAM_SAVED_STATE_SCREEN_STATE";


    @Inject
    public SpamController(SpamUseCase spamUseCase, DialogsManager dialogsManager, DialogsEventBus dialogsEventBus) {
        this.spamUseCase = spamUseCase;
        this.dialogsManager = dialogsManager;
        this.dialogsEventBus = dialogsEventBus;
    }

    public SavedState getSavedState(){
        return new SavedState(screenState);
    }

    public void restoreSavedState(SavedState savedState){
        screenState = savedState.mScreenState;
    }

    public void bindView(SpamViewMvc viewMvc) {
        this.viewMvc = viewMvc;
    }

    public void onStart(){
        viewMvc.registerListener(this);
        spamUseCase.registerListener(this);
        dialogsEventBus.registerListener(this);
    }

    public void onStop(){
        viewMvc.unregisterListener(this);
        spamUseCase.unregisterListener(this);
        dialogsEventBus.unregisterListener(this);
    }

    @Override
    public void predict() {
        if(screenState != ScreenState.NETWORK_ERROR){
            viewMvc.showProgressIndicator();
            spamUseCase.fetchSpamAndNotify(viewMvc.getEdtInput());
        }
    }

    @Override
    public void onSpamFetched(Spam spam) {
        screenState = ScreenState.PREDICTED;
        viewMvc.hideProgressIndicator();
        viewMvc.setPredict(spam.getPrediction());
    }

    @Override
    public void onSpamFetchFailed() {
        screenState = ScreenState.NETWORK_ERROR;
        viewMvc.hideProgressIndicator();
        dialogsManager.showUseCaseErrorDialog(DIALOG_ID_NETWORK_ERROR);

    }

    @Override
    public void onDialogEvent(Object event) {
        if(event instanceof PromptDialogEvent){
            switch (((PromptDialogEvent) event).getClickedButton()){
                case POSITIVE:
                    screenState = ScreenState.IDLE;
                    spamUseCase.fetchSpamAndNotify(viewMvc.getEdtInput());
                    break;
                case NEGATIVE:
                    screenState = ScreenState.IDLE;
                    break;
                default:{
                    //
                }
            }
        }
    }

    public static class SavedState implements Serializable {
        private final ScreenState mScreenState;

        public SavedState(ScreenState screenState) {
            mScreenState = screenState;
        }
    }
}
