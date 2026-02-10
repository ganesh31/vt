package com.google.appinventor.components.runtime;

import android.media.SoundPool;
import android.os.Handler;
import android.os.Vibrator;
import android.util.Log;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.firebase.messaging.ServiceStarter;
import java.io.IOException;
import java.util.HashMap;

@UsesPermissions(permissionNames = "android.permission.VIBRATE, android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.MEDIA, description = "<p>A multimedia component that plays sound files and optionally vibrates for the number of milliseconds (thousandths of a second) specified in the Blocks Editor.  The name of the sound file to play can be specified either in the Designer or in the Blocks Editor.</p> <p>For supported sound file formats, see <a href=\"http://developer.android.com/guide/appendix/media-formats.html\" target=\"_blank\">Android Supported Media Formats</a>.</p><p>This <code>Sound</code> component is best for short sound files, such as sound effects, while the <code>Player</code> component is more efficient for longer sounds, such as songs.</p><p>You might get an error if you attempt to play a sound immeditely after setting the source.</p>", iconName = "images/soundEffect.png", nonVisible = true, version = 4)
@SimpleObject
/* loaded from: classes.dex */
public class Sound extends AndroidNonvisibleComponent implements Component, Deleteable, OnDestroyListener, OnResumeListener, OnStopListener {
    private static final float a = 1.0f;

    /* renamed from: a, reason: collision with other field name */
    private static final int f1551a = 10;
    private static final float b = 1.0f;

    /* renamed from: b, reason: collision with other field name */
    private static final int f1552b = 10;
    private static final int c = 50;
    private static final int d = 0;

    /* renamed from: a, reason: collision with other field name */
    private long f1553a;

    /* renamed from: a, reason: collision with other field name */
    private SoundPool f1554a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1555a;

    /* renamed from: a, reason: collision with other field name */
    private final Vibrator f1556a;

    /* renamed from: a, reason: collision with other field name */
    private final Component f1557a;

    /* renamed from: a, reason: collision with other field name */
    private String f1558a;

    /* renamed from: a, reason: collision with other field name */
    private final java.util.Map<String, Integer> f1559a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1560a;

    /* renamed from: b, reason: collision with other field name */
    private final boolean f1561b;
    private int e;
    private int f;
    private int g;
    private int h;

    @SimpleEvent(description = "The SoundError event is no longer used. Please use the Screen.ErrorOccurred event instead.", userVisible = false)
    public void SoundError(String str) {
    }

    static /* synthetic */ int b(Sound sound) {
        int i = sound.h;
        sound.h = i - 1;
        return i;
    }

    private class a {
        private a() {
        }

        public void setOnloadCompleteListener(SoundPool soundPool) {
            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.google.appinventor.components.runtime.Sound.a.1
                @Override // android.media.SoundPool.OnLoadCompleteListener
                public void onLoadComplete(SoundPool soundPool2, int i, int i2) {
                    Sound.this.f1560a = true;
                }
            });
        }
    }

    public Sound(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1561b = SdkLevel.getLevel() >= 8;
        this.f1555a = new Handler();
        this.f1557a = this;
        this.f1554a = new SoundPool(10, 3, 0);
        this.f1559a = new HashMap();
        this.f1556a = (Vibrator) this.form.getSystemService("vibrator");
        this.f1558a = "";
        this.f1560a = true;
        this.form.registerForOnResume(this);
        this.form.registerForOnStop(this);
        this.form.registerForOnDestroy(this);
        this.form.setVolumeControlStream(3);
        MinimumInterval(ServiceStarter.ERROR_UNKNOWN);
        if (this.f1561b) {
            new a().setOnloadCompleteListener(this.f1554a);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The name of the sound file.  Only certain formats are supported.  See http://developer.android.com/guide/appendix/media-formats.html.")
    public String Source() {
        return this.f1558a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Source(@Asset String str) {
        if (str == null) {
            str = "";
        }
        this.f1558a = str;
        int i = this.f;
        if (i != 0) {
            this.f1554a.stop(i);
            this.f = 0;
        }
        this.e = 0;
        if (this.f1558a.length() != 0) {
            Integer num = this.f1559a.get(this.f1558a);
            if (num != null) {
                this.e = num.intValue();
                return;
            }
            Log.i("Sound", "No existing sound with path " + this.f1558a + ".");
            try {
                int iLoadSoundPool = MediaUtil.loadSoundPool(this.f1554a, this.form, this.f1558a);
                if (iLoadSoundPool != 0) {
                    this.f1559a.put(this.f1558a, Integer.valueOf(iLoadSoundPool));
                    Log.i("Sound", "Successfully began loading sound: setting soundId to " + iLoadSoundPool + ".");
                    this.e = iLoadSoundPool;
                    this.f1560a = false;
                } else {
                    this.form.dispatchErrorOccurredEvent(this, "Source", 701, this.f1558a);
                }
            } catch (PermissionException e) {
                this.form.dispatchPermissionDeniedEvent(this, "Source", e);
            } catch (IOException unused) {
                this.form.dispatchErrorOccurredEvent(this, "Source", 701, this.f1558a);
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The minimum interval, in milliseconds, between sounds.  If you play a sound, all further Play() calls will be ignored until the interval has elapsed.")
    public int MinimumInterval() {
        return this.g;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "500", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void MinimumInterval(int i) {
        this.g = i;
    }

    @SimpleFunction(description = "Plays the sound specified by the Source property.")
    public void Play() {
        if (this.e != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f1553a;
            if (j == 0 || jCurrentTimeMillis >= j + this.g) {
                this.f1553a = jCurrentTimeMillis;
                this.h = 10;
                a();
                return;
            }
            Log.i("Sound", "Unable to play because MinimumInterval has not elapsed since last play.");
            return;
        }
        Log.i("Sound", "Sound Id was 0. Did you remember to set the Source property?");
        this.form.dispatchErrorOccurredEvent(this, "Play", ErrorMessages.ERROR_UNABLE_TO_PLAY_MEDIA, this.f1558a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f1560a || !this.f1561b) {
            b();
            return;
        }
        Log.i("Sound", "Sound not ready:  retrying.  Remaining retries = " + this.h);
        this.f1555a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.Sound.1
            @Override // java.lang.Runnable
            public void run() {
                if (Sound.this.f1560a) {
                    Sound.this.b();
                } else if (Sound.this.h > 0) {
                    Sound.b(Sound.this);
                    Sound.this.a();
                } else {
                    Sound.this.form.dispatchErrorOccurredEvent(Sound.this.f1557a, "Play", ErrorMessages.ERROR_SOUND_NOT_READY, Sound.this.f1558a);
                }
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f = this.f1554a.play(this.e, 1.0f, 1.0f, 0, 0, 1.0f);
        Log.i("Sound", "SoundPool.play returned stream id " + this.f);
        if (this.f == 0) {
            this.form.dispatchErrorOccurredEvent(this, "Play", ErrorMessages.ERROR_UNABLE_TO_PLAY_MEDIA, this.f1558a);
        }
    }

    @SimpleFunction(description = "Pauses playing the sound if it is being played.")
    public void Pause() {
        int i = this.f;
        if (i != 0) {
            this.f1554a.pause(i);
        } else {
            Log.i("Sound", "Unable to pause. Did you remember to call the Play function?");
        }
    }

    @SimpleFunction(description = "Resumes playing the sound after a pause.")
    public void Resume() {
        int i = this.f;
        if (i != 0) {
            this.f1554a.resume(i);
        } else {
            Log.i("Sound", "Unable to resume. Did you remember to call the Play function?");
        }
    }

    @SimpleFunction(description = "Stops playing the sound if it is being played.")
    public void Stop() {
        int i = this.f;
        if (i != 0) {
            this.f1554a.stop(i);
            this.f = 0;
        } else {
            Log.i("Sound", "Unable to stop. Did you remember to call the Play function?");
        }
    }

    @SimpleFunction(description = "Vibrates for the specified number of milliseconds.")
    public void Vibrate(int i) {
        this.f1556a.vibrate(i);
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        Log.i("Sound", "Got onStop");
        int i = this.f;
        if (i != 0) {
            this.f1554a.pause(i);
        }
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        Log.i("Sound", "Got onResume");
        int i = this.f;
        if (i != 0) {
            this.f1554a.resume(i);
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        c();
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        c();
    }

    private void c() {
        int i = this.f;
        if (i != 0) {
            this.f1554a.stop(i);
            this.f1554a.unload(this.f);
        }
        this.f1554a.release();
        this.f1556a.cancel();
        this.f1554a = null;
    }
}
