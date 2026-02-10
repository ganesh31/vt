package com.google.appinventor.components.runtime;

import android.content.Intent;

/* loaded from: classes.dex */
public class IntentBasedSpeechRecognizer extends SpeechRecognizerController implements ActivityResultListener {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Intent f633a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f634a;

    /* renamed from: a, reason: collision with other field name */
    private String f635a;

    @Override // com.google.appinventor.components.runtime.SpeechRecognizerController
    public void stop() {
    }

    public IntentBasedSpeechRecognizer(ComponentContainer componentContainer, Intent intent) {
        this.f634a = componentContainer;
        this.f633a = intent;
    }

    @Override // com.google.appinventor.components.runtime.SpeechRecognizerController
    public void start() {
        if (this.a == 0) {
            this.a = this.f634a.$form().registerForActivityResult(this);
        }
        this.f634a.$context().startActivityForResult(this.f633a, this.a);
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i == this.a && i2 == -1) {
            if (intent.hasExtra("android.speech.extra.RESULTS")) {
                this.f635a = intent.getExtras().getStringArrayList("android.speech.extra.RESULTS").get(0);
            } else {
                this.f635a = "";
            }
            this.a.onResult(this.f635a);
        }
    }
}
