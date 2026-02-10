package com.google.appinventor.components.runtime.util;

import android.content.Intent;
import com.google.appinventor.components.runtime.ActivityResultListener;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.util.ITextToSpeech;
import com.onesignal.OneSignalDbContract;
import java.util.Locale;

/* loaded from: classes.dex */
public class ExternalTextToSpeech implements ActivityResultListener, ITextToSpeech {
    private static final String a = "com.google.tts.makeBagel";

    /* renamed from: a, reason: collision with other field name */
    private int f1863a;

    /* renamed from: a, reason: collision with other field name */
    private final ComponentContainer f1864a;

    /* renamed from: a, reason: collision with other field name */
    private final ITextToSpeech.TextToSpeechCallback f1865a;

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public int isLanguageAvailable(Locale locale) {
        return -1;
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onDestroy() {
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onResume() {
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onStop() {
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void setPitch(float f) {
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void setSpeechRate(float f) {
    }

    public ExternalTextToSpeech(ComponentContainer componentContainer, ITextToSpeech.TextToSpeechCallback textToSpeechCallback) {
        this.f1864a = componentContainer;
        this.f1865a = textToSpeechCallback;
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void speak(String str, Locale locale) {
        Intent intent = new Intent(a);
        intent.setFlags(131072);
        intent.setFlags(8388608);
        intent.setFlags(1073741824);
        intent.putExtra(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE, str);
        intent.putExtra("language", locale.getISO3Language());
        intent.putExtra("country", locale.getISO3Country());
        if (this.f1863a == 0) {
            this.f1863a = this.f1864a.$form().registerForActivityResult(this);
        }
        this.f1864a.$context().startActivityForResult(intent, this.f1863a);
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i == this.f1863a && i2 == -1) {
            this.f1865a.onSuccess();
        } else {
            this.f1865a.onFailure();
        }
    }
}
