package com.example.java_spam_detection.spam;

import com.google.gson.annotations.SerializedName;

public class Spam {

    @SerializedName("prediction")
    private final String prediction;

    @SerializedName("spam_probability")
    private final String spamProbability;

    @SerializedName("spam_probability_format")
    private final String spamProbabilityFormat;

    @SerializedName("text")
    private final String text;

    public Spam(String prediction, String spamProbability, String spamProbabilityFormat, String text) {
        this.prediction = prediction;
        this.spamProbability = spamProbability;
        this.spamProbabilityFormat = spamProbabilityFormat;
        this.text = text;
    }

    public String getPrediction() {
        return prediction;
    }

    public String getSpamProbability() {
        return spamProbability;
    }

    public String getSpamProbabilityFormat() {
        return spamProbabilityFormat;
    }

    public String getText() {
        return text;
    }
}
