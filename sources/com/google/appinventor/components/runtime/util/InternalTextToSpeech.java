package com.google.appinventor.components.runtime.util;

import android.app.Activity;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import com.google.appinventor.components.runtime.util.ITextToSpeech;
import com.google.firebase.messaging.ServiceStarter;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public class InternalTextToSpeech implements ITextToSpeech {
    private static final String a = "InternalTTS";

    /* renamed from: a, reason: collision with other field name */
    private final Activity f1898a;

    /* renamed from: a, reason: collision with other field name */
    private TextToSpeech f1900a;

    /* renamed from: a, reason: collision with other field name */
    private final ITextToSpeech.TextToSpeechCallback f1901a;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f1902a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1899a = new Handler();

    /* renamed from: a, reason: collision with other field name */
    private int f1897a = 1;
    private int b = ServiceStarter.ERROR_UNKNOWN;
    private int c = 20;

    public InternalTextToSpeech(Activity activity, ITextToSpeech.TextToSpeechCallback textToSpeechCallback) {
        this.f1898a = activity;
        this.f1901a = textToSpeechCallback;
        a();
    }

    private void a() {
        if (this.f1900a == null) {
            Log.d(a, "INTERNAL TTS is reinitializing");
            this.f1900a = new TextToSpeech(this.f1898a, new TextToSpeech.OnInitListener() { // from class: com.google.appinventor.components.runtime.util.InternalTextToSpeech.1
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public void onInit(int i) {
                    if (i == 0) {
                        InternalTextToSpeech.this.f1902a = true;
                    }
                }
            });
        }
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void speak(String str, Locale locale) {
        Log.d(a, "Internal TTS got speak");
        a(str, locale, 0);
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public boolean isInitialized() {
        return this.f1902a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final Locale locale, final int i) {
        Log.d(a, "InternalTTS speak called, message = " + str);
        if (i > this.c) {
            Log.d(a, "max number of speak retries exceeded: speak will fail");
            this.f1901a.onFailure();
        }
        if (this.f1902a) {
            Log.d(a, "TTS initialized after " + i + " retries.");
            this.f1900a.setLanguage(locale);
            this.f1900a.setOnUtteranceCompletedListener(new TextToSpeech.OnUtteranceCompletedListener() { // from class: com.google.appinventor.components.runtime.util.InternalTextToSpeech.2
                @Override // android.speech.tts.TextToSpeech.OnUtteranceCompletedListener
                public void onUtteranceCompleted(String str2) {
                    InternalTextToSpeech.this.f1898a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.util.InternalTextToSpeech.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            InternalTextToSpeech.this.f1901a.onSuccess();
                        }
                    });
                }
            });
            HashMap<String, String> map = new HashMap<>();
            int i2 = this.f1897a;
            this.f1897a = i2 + 1;
            map.put("utteranceId", Integer.toString(i2));
            if (this.f1900a.speak(str, 0, map) == -1) {
                Log.d(a, "speak called and tts.speak result was an error");
                this.f1901a.onFailure();
                return;
            }
            return;
        }
        Log.d(a, "speak called when TTS not initialized");
        this.f1899a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.util.InternalTextToSpeech.3
            @Override // java.lang.Runnable
            public void run() {
                Log.d(InternalTextToSpeech.a, "delaying call to speak.  Retries is: " + i + " Message is: " + str);
                InternalTextToSpeech.this.a(str, locale, i + 1);
            }
        }, this.b);
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onStop() {
        Log.d(a, "Internal TTS got onStop");
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onDestroy() {
        Log.d(a, "Internal TTS got onDestroy");
        TextToSpeech textToSpeech = this.f1900a;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
            this.f1902a = false;
            this.f1900a = null;
        }
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void onResume() {
        Log.d(a, "Internal TTS got onResume");
        a();
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void setPitch(float f) {
        this.f1900a.setPitch(f);
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public void setSpeechRate(float f) {
        this.f1900a.setSpeechRate(f);
    }

    @Override // com.google.appinventor.components.runtime.util.ITextToSpeech
    public int isLanguageAvailable(Locale locale) {
        return this.f1900a.isLanguageAvailable(locale);
    }
}
