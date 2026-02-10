package com.google.appinventor.components.runtime;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import com.google.appinventor.components.runtime.util.ErrorMessages;

/* loaded from: classes.dex */
public class ServiceBasedSpeechRecognizer extends SpeechRecognizerController implements RecognitionListener {
    private Intent a;

    /* renamed from: a, reason: collision with other field name */
    private android.speech.SpeechRecognizer f1494a = null;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1495a;

    /* renamed from: a, reason: collision with other field name */
    private String f1496a;

    private int a(int i) {
        switch (i) {
            case 1:
                return ErrorMessages.ERROR_NETWORK_TIMEOUT;
            case 2:
                return ErrorMessages.ERROR_NETWORK;
            case 3:
                return ErrorMessages.ERROR_AUDIO;
            case 4:
                return ErrorMessages.ERROR_SERVER;
            case 5:
                return ErrorMessages.ERROR_CLIENT;
            case 6:
                return ErrorMessages.ERROR_SPEECH_TIMEOUT;
            case 7:
                return ErrorMessages.ERROR_NO_MATCH;
            case 8:
                return ErrorMessages.ERROR_RECOGNIZER_BUSY;
            case 9:
                return ErrorMessages.ERROR_INSUFFICIENT_PERMISSIONS;
            default:
                return 0;
        }
    }

    @Override // android.speech.RecognitionListener
    public void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public void onEvent(int i, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onReadyForSpeech(Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public void onRmsChanged(float f) {
    }

    public ServiceBasedSpeechRecognizer(ComponentContainer componentContainer, Intent intent) {
        this.f1495a = componentContainer;
        this.a = intent;
    }

    @Override // com.google.appinventor.components.runtime.SpeechRecognizerController
    public void start() {
        android.speech.SpeechRecognizer speechRecognizerCreateSpeechRecognizer = android.speech.SpeechRecognizer.createSpeechRecognizer(this.f1495a.$context());
        this.f1494a = speechRecognizerCreateSpeechRecognizer;
        speechRecognizerCreateSpeechRecognizer.setRecognitionListener(this);
        this.f1494a.startListening(this.a);
    }

    @Override // com.google.appinventor.components.runtime.SpeechRecognizerController
    public void stop() {
        android.speech.SpeechRecognizer speechRecognizer = this.f1494a;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    @Override // android.speech.RecognitionListener
    public void onError(int i) {
        this.a.onError(a(i));
    }

    @Override // android.speech.RecognitionListener
    public void onResults(Bundle bundle) {
        if (bundle.isEmpty()) {
            this.f1496a = "";
        } else {
            this.f1496a = bundle.getStringArrayList("results_recognition").get(0);
        }
        this.a.onResult(this.f1496a);
    }

    @Override // android.speech.RecognitionListener
    public void onPartialResults(Bundle bundle) {
        if (bundle.isEmpty()) {
            this.f1496a = "";
        } else {
            this.f1496a = bundle.getStringArrayList("results_recognition").get(0);
        }
        this.a.onPartialResult(this.f1496a);
    }
}
