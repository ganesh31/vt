package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Vibrator;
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
import com.google.appinventor.components.runtime.util.FroyoUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;
import java.io.IOException;

@UsesPermissions(permissionNames = "android.permission.VIBRATE, android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.MEDIA, description = "Multimedia component that plays audio and controls phone vibration.  The name of a multimedia field is specified in the <code>Source</code> property, which can be set in the Designer or in the Blocks Editor.  The length of time for a vibration is specified in the Blocks Editor in milliseconds (thousandths of a second).\n<p>For supported audio formats, see <a href=\"http://developer.android.com/guide/appendix/media-formats.html\" target=\"_blank\">Android Supported Media Formats</a>.</p>\n<p>This component is best for long sound files, such as songs, while the <code>Sound</code> component is more efficient for short files, such as sound effects.</p>", iconName = "images/player.png", nonVisible = true, version = 6)
@SimpleObject
/* loaded from: classes.dex */
public final class Player extends AndroidNonvisibleComponent implements MediaPlayer.OnCompletionListener, Component, Deleteable, OnDestroyListener, OnPauseListener, OnResumeListener, OnStopListener {
    private static final boolean d;
    private final Activity a;

    /* renamed from: a, reason: collision with other field name */
    private AudioManager f1422a;

    /* renamed from: a, reason: collision with other field name */
    private MediaPlayer f1423a;

    /* renamed from: a, reason: collision with other field name */
    private final Vibrator f1424a;

    /* renamed from: a, reason: collision with other field name */
    private Object f1425a;

    /* renamed from: a, reason: collision with other field name */
    private String f1426a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1427a;
    private boolean b;
    private boolean c;
    public State playerState;

    public enum State {
        INITIAL,
        PREPARED,
        PLAYING,
        PAUSED_BY_USER,
        PAUSED_BY_EVENT
    }

    @SimpleEvent(description = "The PlayerError event is no longer used. Please use the Screen.ErrorOccurred event instead.", userVisible = false)
    public void PlayerError(String str) {
    }

    static {
        if (SdkLevel.getLevel() >= 8) {
            d = true;
        } else {
            d = false;
        }
    }

    public Player(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = componentContainer.$context();
        this.f1426a = "";
        this.f1424a = (Vibrator) this.form.getSystemService("vibrator");
        this.form.registerForOnDestroy(this);
        this.form.registerForOnResume(this);
        this.form.registerForOnPause(this);
        this.form.registerForOnStop(this);
        this.form.setVolumeControlStream(3);
        this.f1427a = false;
        this.b = false;
        this.c = false;
        this.f1422a = d ? FroyoUtil.setAudioManager(this.a) : null;
        this.f1425a = d ? FroyoUtil.setAudioFocusChangeListener(this) : null;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String Source() {
        return this.f1426a;
    }

    @SimpleProperty
    @UsesPermissions({"android.permission.READ_EXTERNAL_STORAGE"})
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Source(final String str) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException {
        if (str == null) {
            str = "";
        }
        if (MediaUtil.isExternalFile(this.form, str) && this.form.isDeniedPermission("android.permission.READ_EXTERNAL_STORAGE")) {
            this.form.askPermission("android.permission.READ_EXTERNAL_STORAGE", new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.Player.1
                @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                public void HandlePermissionResponse(String str2, boolean z) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException {
                    if (z) {
                        Player.this.Source(str);
                    } else {
                        Player.this.form.dispatchPermissionDeniedEvent(Player.this, "Source", str2);
                    }
                }
            });
            return;
        }
        this.f1426a = str;
        if (this.playerState == State.PREPARED || this.playerState == State.PLAYING || this.playerState == State.PAUSED_BY_USER) {
            this.f1423a.stop();
            this.playerState = State.INITIAL;
        }
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f1423a = null;
        }
        if (this.f1426a.length() > 0) {
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            this.f1423a = mediaPlayer2;
            mediaPlayer2.setOnCompletionListener(this);
            try {
                MediaUtil.loadMediaPlayer(this.f1423a, this.form, this.f1426a);
                this.f1423a.setAudioStreamType(3);
                if (d) {
                    a();
                }
                c();
            } catch (PermissionException e) {
                this.f1423a.release();
                this.f1423a = null;
                this.form.dispatchPermissionDeniedEvent(this, "Source", e);
            } catch (IOException unused) {
                this.f1423a.release();
                this.f1423a = null;
                this.form.dispatchErrorOccurredEvent(this, "Source", 701, this.f1426a);
            }
        }
    }

    private void a() {
        boolean zFocusRequestGranted = FroyoUtil.focusRequestGranted(this.f1422a, this.f1425a);
        this.c = zFocusRequestGranted;
        if (zFocusRequestGranted) {
            return;
        }
        this.form.dispatchErrorOccurredEvent(this, "Source", ErrorMessages.ERROR_UNABLE_TO_FOCUS_MEDIA, this.f1426a);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Reports whether the media is playing")
    public boolean IsPlaying() {
        if (this.playerState == State.PREPARED || this.playerState == State.PLAYING) {
            return this.f1423a.isPlaying();
        }
        return false;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "If true, the player will loop when it plays. Setting Loop while the player is playing will affect the current playing.")
    public boolean Loop() {
        return this.f1427a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Loop(boolean z) {
        if (this.playerState == State.PREPARED || this.playerState == State.PLAYING || this.playerState == State.PAUSED_BY_USER) {
            this.f1423a.setLooping(z);
        }
        this.f1427a = z;
    }

    @SimpleProperty(description = "Sets the volume to a number between 0 and 100")
    @DesignerProperty(defaultValue = "50", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void Volume(int i) {
        if (this.playerState == State.PREPARED || this.playerState == State.PLAYING || this.playerState == State.PAUSED_BY_USER) {
            if (i > 100 || i < 0) {
                this.form.dispatchErrorOccurredEvent(this, "Volume", ErrorMessages.ERROR_PLAYER_INVALID_VOLUME, Integer.valueOf(i));
            } else {
                float f = i / 100.0f;
                this.f1423a.setVolume(f, f);
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "If true, the player will pause playing when leaving the current screen; if false (default option), the player continues playing whenever the current screen is displaying or not.")
    public boolean PlayOnlyInForeground() {
        return this.b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void PlayOnlyInForeground(boolean z) {
        this.b = z;
    }

    @SimpleFunction
    public void Start() {
        if (d && !this.c) {
            a();
        }
        if (this.playerState == State.PREPARED || this.playerState == State.PLAYING || this.playerState == State.PAUSED_BY_USER || this.playerState == State.PAUSED_BY_EVENT) {
            this.f1423a.setLooping(this.f1427a);
            this.f1423a.start();
            this.playerState = State.PLAYING;
        }
    }

    @SimpleFunction
    public void Pause() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer == null) {
            return;
        }
        boolean zIsPlaying = mediaPlayer.isPlaying();
        if (this.playerState == State.PLAYING) {
            this.f1423a.pause();
            if (zIsPlaying) {
                this.playerState = State.PAUSED_BY_USER;
            }
        }
    }

    @SimpleFunction
    public void SeekTo(int i) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.seekTo(i);
    }

    @SimpleFunction
    public int GetDuration() {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getDuration();
    }

    @SimpleFunction
    public int GetCurrentPosition() {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    public void pause() {
        if (this.f1423a != null && this.playerState == State.PLAYING) {
            this.f1423a.pause();
            this.playerState = State.PAUSED_BY_EVENT;
        }
    }

    @SimpleFunction
    public void Stop() throws IllegalStateException, IOException {
        if (d && this.c) {
            b();
        }
        if (this.playerState == State.PLAYING || this.playerState == State.PAUSED_BY_USER || this.playerState == State.PAUSED_BY_EVENT) {
            this.f1423a.stop();
            c();
            MediaPlayer mediaPlayer = this.f1423a;
            if (mediaPlayer != null) {
                mediaPlayer.seekTo(0);
            }
        }
    }

    private void b() {
        FroyoUtil.abandonFocus(this.f1422a, this.f1425a);
        this.c = false;
    }

    @SimpleFunction
    public void Vibrate(long j) {
        this.f1424a.vibrate(j);
    }

    private void c() throws IllegalStateException, IOException {
        try {
            this.f1423a.prepare();
            this.playerState = State.PREPARED;
        } catch (IOException unused) {
            this.f1423a.release();
            this.f1423a = null;
            this.playerState = State.INITIAL;
            this.form.dispatchErrorOccurredEvent(this, "Source", 702, this.f1426a);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Completed();
    }

    @SimpleEvent
    public void Completed() {
        if (d && this.c) {
            b();
        }
        EventDispatcher.dispatchEvent(this, "Completed", new Object[0]);
    }

    @SimpleEvent(description = "This event is signaled when another player has started (and the current player is playing or paused, but not stopped).")
    public void OtherPlayerStarted() {
        EventDispatcher.dispatchEvent(this, "OtherPlayerStarted", new Object[0]);
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.b && this.playerState == State.PAUSED_BY_EVENT) {
            Start();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer != null && this.b && mediaPlayer.isPlaying()) {
            pause();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer != null && this.b && mediaPlayer.isPlaying()) {
            pause();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() throws IllegalStateException {
        d();
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() throws IllegalStateException {
        d();
    }

    private void d() throws IllegalStateException {
        if (d && this.c) {
            b();
        }
        if (this.f1423a != null && this.playerState != State.INITIAL) {
            this.f1423a.stop();
        }
        this.playerState = State.INITIAL;
        MediaPlayer mediaPlayer = this.f1423a;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f1423a = null;
        }
        this.f1424a.cancel();
    }
}
