package com.example.java_spam_detection.screens.spam;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.java_spam_detection.R;
import com.example.java_spam_detection.screens.common.views.BaseObservableViewMvc;

public class SpamViewMvcImpl extends BaseObservableViewMvc<SpamViewMvcImpl.Listener> implements SpamViewMvc {

    private EditText edtInput;
    private TextView tvPredict;
    private TextView tvResult;
    private ProgressBar progressBar;
    private LinearLayout cardResult;

    public SpamViewMvcImpl(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        setRootView(layoutInflater.inflate(R.layout.fragment_spam, viewGroup, false));
        initView();
        initClick();
    }

    @Override
    public String getEdtInput() {
        if(edtInput != null){
            return edtInput.getText().toString();
        }else{
            return "";
        }
    }

    @Override
    public void setPredict(String prediction) {
        if(prediction != null){
            tvResult.setText(prediction);
        }
    }

    @Override
    public void showProgressIndicator() {
        progressBar.setVisibility(View.VISIBLE);
        cardResult.setVisibility(View.GONE);
    }

    @Override
    public void hideProgressIndicator() {
        progressBar.setVisibility(View.GONE);
        cardResult.setVisibility(View.VISIBLE);
    }

    private void initView() {
        edtInput = findViewById(R.id.edt_input);
        tvPredict = findViewById(R.id.tv_predict);
        tvResult = findViewById(R.id.tv_result_predict);
        progressBar = findViewById(R.id.progress);
        cardResult = findViewById(R.id.card_result);

    }

    private void initClick(){
        tvPredict.setOnClickListener(v -> {
            for(Listener listener: getListeners()){
                listener.predict();
            }
        });
    }
}
