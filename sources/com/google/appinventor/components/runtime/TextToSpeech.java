package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.collect.Maps;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.ExternalTextToSpeech;
import com.google.appinventor.components.runtime.util.ITextToSpeech;
import com.google.appinventor.components.runtime.util.InternalTextToSpeech;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.YailList;
import com.pnikosis.materialishprogress.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

@DesignerComponent(category = ComponentCategory.MEDIA, description = "The TextToSpeech component speaks a given text aloud.  You can set the pitch and the rate of speech. <p>You can also set a language by supplying a language code.  This changes the pronunciation of words, not the actual language spoken.  For example, setting the language to French and speaking English text will sound like someone speaking English (en) with a French accent.</p> <p>You can also specify a country by supplying a country code. This can affect the pronunciation.  For example, British English (GBR) will sound different from US English (USA).  Not every country code will affect every language.</p> <p>The languages and countries available depend on the particular device, and can be listed with the AvailableLanguages and AvailableCountries properties.</p>", iconName = "images/textToSpeech.png", nonVisible = true, version = 5)
@SimpleObject
/* loaded from: classes.dex */
public class TextToSpeech extends AndroidNonvisibleComponent implements Component, OnDestroyListener, OnResumeListener, OnStopListener {
    private static final String a = "TextToSpeech";

    /* renamed from: a, reason: collision with other field name */
    private static final java.util.Map<String, Locale> f1629a = Maps.newHashMap();
    private static final java.util.Map<String, Locale> b = Maps.newHashMap();

    /* renamed from: a, reason: collision with other field name */
    private float f1630a;

    /* renamed from: a, reason: collision with other field name */
    private final ITextToSpeech f1631a;

    /* renamed from: a, reason: collision with other field name */
    private YailList f1632a;

    /* renamed from: a, reason: collision with other field name */
    private ArrayList<String> f1633a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1634a;

    /* renamed from: b, reason: collision with other field name */
    private float f1635b;

    /* renamed from: b, reason: collision with other field name */
    private YailList f1636b;

    /* renamed from: b, reason: collision with other field name */
    private String f1637b;

    /* renamed from: b, reason: collision with other field name */
    private ArrayList<String> f1638b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1639b;
    private String c;
    private String d;
    private String e;

    static {
        a();
    }

    private static void a() throws MissingResourceException {
        for (Locale locale : Locale.getAvailableLocales()) {
            try {
                String iSO3Country = locale.getISO3Country();
                if (iSO3Country.length() > 0) {
                    b.put(iSO3Country, locale);
                }
            } catch (MissingResourceException unused) {
            }
            try {
                String iSO3Language = locale.getISO3Language();
                if (iSO3Language.length() > 0) {
                    f1629a.put(iSO3Language, locale);
                }
            } catch (MissingResourceException unused2) {
            }
        }
    }

    public TextToSpeech(ComponentContainer componentContainer) {
        ITextToSpeech internalTextToSpeech;
        super(componentContainer.$form());
        this.f1630a = 1.0f;
        this.f1635b = 1.0f;
        this.f1634a = false;
        Language("");
        Country("");
        boolean z = SdkLevel.getLevel() < 4;
        StringBuilder sb = new StringBuilder();
        sb.append("Using ");
        sb.append(z ? "external" : "internal");
        sb.append(" TTS library.");
        Log.v(a, sb.toString());
        ITextToSpeech.TextToSpeechCallback textToSpeechCallback = new ITextToSpeech.TextToSpeechCallback() { // from class: com.google.appinventor.components.runtime.TextToSpeech.1
            @Override // com.google.appinventor.components.runtime.util.ITextToSpeech.TextToSpeechCallback
            public void onSuccess() {
                TextToSpeech.this.f1634a = true;
                TextToSpeech.this.AfterSpeaking(true);
            }

            @Override // com.google.appinventor.components.runtime.util.ITextToSpeech.TextToSpeechCallback
            public void onFailure() {
                TextToSpeech.this.f1634a = false;
                TextToSpeech.this.AfterSpeaking(false);
            }
        };
        if (z) {
            internalTextToSpeech = new ExternalTextToSpeech(componentContainer, textToSpeechCallback);
        } else {
            internalTextToSpeech = new InternalTextToSpeech(componentContainer.$context(), textToSpeechCallback);
        }
        this.f1631a = internalTextToSpeech;
        this.form.registerForOnStop(this);
        this.form.registerForOnResume(this);
        this.form.registerForOnDestroy(this);
        this.form.setVolumeControlStream(3);
        this.f1639b = false;
        this.f1633a = new ArrayList<>();
        this.f1638b = new ArrayList<>();
        this.f1632a = YailList.makeList((List) this.f1633a);
        this.f1636b = YailList.makeList((List) this.f1638b);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Result() {
        return this.f1634a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Sets the language for TextToSpeech. This changes the way that words are pronounced, not the actual language that is spoken.  For example setting the language to and speaking English text with sound like someone speaking English with a French accent.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXT_TO_SPEECH_LANGUAGES)
    public void Language(String str) {
        Locale localeA;
        int length = str.length();
        if (length == 2) {
            Locale locale = new Locale(str);
            this.f1637b = locale.getLanguage();
            localeA = locale;
        } else if (length == 3) {
            localeA = a(str);
            this.f1637b = localeA.getISO3Language();
        } else {
            localeA = Locale.getDefault();
            this.f1637b = localeA.getLanguage();
        }
        this.d = localeA.getLanguage();
    }

    private static Locale a(String str) {
        Locale locale = f1629a.get(str);
        if (locale == null) {
            locale = f1629a.get(str.toLowerCase(Locale.ENGLISH));
        }
        return locale == null ? Locale.getDefault() : locale;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Sets the Pitch for TextToSpeech The values should be between 0 and 2 where lower values lower the tone of synthesized voice and greater values raise it.")
    @DesignerProperty(defaultValue = BuildConfig.VERSION_NAME, editorType = "float")
    public void Pitch(float f) {
        if (f < 0.0f || f > 2.0f) {
            Log.i(a, "Pitch value should be between 0 and 2, but user specified: " + f);
            return;
        }
        this.f1630a = f;
        ITextToSpeech iTextToSpeech = this.f1631a;
        if (f == 0.0f) {
            f = 0.1f;
        }
        iTextToSpeech.setPitch(f);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns current value of Pitch")
    public float Pitch() {
        return this.f1630a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Sets the SpeechRate for TextToSpeech. The values should be between 0 and 2 where lower values slow down the pitch and greater values accelerate it.")
    @DesignerProperty(defaultValue = BuildConfig.VERSION_NAME, editorType = "float")
    public void SpeechRate(float f) {
        if (f < 0.0f || f > 2.0f) {
            Log.i(a, "speechRate value should be between 0 and 2, but user specified: " + f);
            return;
        }
        this.f1635b = f;
        ITextToSpeech iTextToSpeech = this.f1631a;
        if (f == 0.0f) {
            f = 0.1f;
        }
        iTextToSpeech.setSpeechRate(f);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns current value of SpeechRate")
    public float SpeechRate() {
        return this.f1635b;
    }

    @SimpleProperty
    public String Language() {
        return this.f1637b;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Country code to use for speech generation.  This can affect the pronounciation.  For example, British English (GBR) will sound different from US English (USA).  Not every country code will affect every language.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXT_TO_SPEECH_COUNTRIES)
    public void Country(String str) {
        Locale localeB;
        int length = str.length();
        if (length == 2) {
            Locale locale = new Locale(str);
            this.c = locale.getCountry();
            localeB = locale;
        } else if (length == 3) {
            localeB = b(str);
            this.c = localeB.getISO3Country();
        } else {
            localeB = Locale.getDefault();
            this.c = localeB.getCountry();
        }
        this.e = localeB.getCountry();
    }

    private static Locale b(String str) {
        Locale locale = b.get(str);
        if (locale == null) {
            locale = b.get(str.toUpperCase(Locale.ENGLISH));
        }
        return locale == null ? Locale.getDefault() : locale;
    }

    @SimpleProperty
    public String Country() {
        return this.c;
    }

    @SimpleProperty(description = "List of the languages available on this device for use with TextToSpeech.  Check the Android developer documentation under supported languages to find the meanings of these abbreviations.")
    public YailList AvailableLanguages() throws MissingResourceException {
        prepareLanguageAndCountryProperties();
        return this.f1632a;
    }

    @SimpleProperty(description = "List of the country codes available on this device for use with TextToSpeech.  Check the Android developer documentation under supported languages to find the meanings of these abbreviations.")
    public YailList AvailableCountries() throws MissingResourceException {
        prepareLanguageAndCountryProperties();
        return this.f1636b;
    }

    public void prepareLanguageAndCountryProperties() throws MissingResourceException {
        if (this.f1639b) {
            return;
        }
        if (!this.f1631a.isInitialized()) {
            this.form.dispatchErrorOccurredEvent(this, a, ErrorMessages.ERROR_TTS_NOT_READY, new Object[0]);
            Speak("");
        } else {
            b();
            this.f1639b = true;
        }
    }

    private void b() throws MissingResourceException {
        if (SdkLevel.getLevel() >= 4) {
            for (Locale locale : Locale.getAvailableLocales()) {
                if (this.f1631a.isLanguageAvailable(locale) != -2) {
                    String language = locale.getLanguage();
                    String iSO3Country = locale.getISO3Country();
                    if (!language.equals("") && !this.f1633a.contains(language)) {
                        this.f1633a.add(language);
                    }
                    if (!iSO3Country.equals("") && !this.f1638b.contains(iSO3Country)) {
                        this.f1638b.add(iSO3Country);
                    }
                }
            }
            Collections.sort(this.f1633a);
            Collections.sort(this.f1638b);
            this.f1632a = YailList.makeList((List) this.f1633a);
            this.f1636b = YailList.makeList((List) this.f1638b);
        }
    }

    @SimpleFunction
    public void Speak(String str) {
        BeforeSpeaking();
        this.f1631a.speak(str, new Locale(this.d, this.e));
    }

    @SimpleEvent
    public void BeforeSpeaking() {
        EventDispatcher.dispatchEvent(this, "BeforeSpeaking", new Object[0]);
    }

    @SimpleEvent(description = "Event to raise after the message is spoken. The result will be true if the message is spoken successfully, otherwise it will be false.")
    public void AfterSpeaking(boolean z) {
        EventDispatcher.dispatchEvent(this, "AfterSpeaking", Boolean.valueOf(z));
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        this.f1631a.onStop();
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        this.f1631a.onResume();
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        this.f1631a.onDestroy();
    }
}
