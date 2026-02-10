package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.ExoPlayerSize;
import java.util.List;

@DesignerComponent(category = ComponentCategory.MEDIA, description = "Exo player for videos", iconName = "images/niotronVideoExoPlayer.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = " exoplayer-core.jar, exoplayer-core.aar, exoplayer-ui.jar, exoplayer-ui.aar,exoplayer-common.jar, exoplayer-common.aar, exoplayer-extractor.jar, exoplayer-extractor.aar,exoplayer-hls.jar, exoplayer-hls.aar,exoplayer-dash.jar, exoplayer-dash.aar,exoplayer-rtsp.jar, exoplayer-rtsp.aar, media.jar, media.aar, guava-27.1.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronVideoExoPlayer extends AndroidViewComponent implements OnDestroyListener, OnPauseListener {
    private float a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f1281a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1282a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f1283a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1284a;

    /* renamed from: a, reason: collision with other field name */
    private SimpleExoPlayer f1285a;

    /* renamed from: a, reason: collision with other field name */
    private PlayerView f1286a;

    public NiotronVideoExoPlayer(ComponentContainer componentContainer) {
        super(componentContainer);
        this.a = 1.0f;
        Activity activity$context = componentContainer.$context();
        this.f1282a = activity$context;
        this.f1281a = activity$context;
        this.f1285a = new SimpleExoPlayer.Builder(this.f1282a).build();
        PlayerView playerView = new PlayerView(this.f1281a);
        this.f1286a = playerView;
        playerView.setPlayer(this.f1285a);
        this.f1285a.addListener(new Player.Listener() { // from class: com.google.appinventor.components.runtime.NiotronVideoExoPlayer.1
            public void onCues(List<Cue> list) {
            }

            public void onMetadata(Metadata metadata) {
            }

            public void onIsPlayingChanged(boolean z) {
                NiotronVideoExoPlayer.this.IsPlayingChanged(z);
            }

            public void onPlayerError(ExoPlaybackException exoPlaybackException) {
                int i = exoPlaybackException.type;
                if (i == 0) {
                    NiotronVideoExoPlayer.this.PlayerError(exoPlaybackException.getSourceException().getMessage());
                } else if (i == 1) {
                    NiotronVideoExoPlayer.this.PlayerError(exoPlaybackException.getRendererException().getMessage());
                } else {
                    if (i != 2) {
                        return;
                    }
                    NiotronVideoExoPlayer.this.PlayerError(exoPlaybackException.getUnexpectedException().getMessage());
                }
            }

            public void onIsLoadingChanged(boolean z) {
                NiotronVideoExoPlayer.this.LoadingChanged(z);
            }

            public void onPlaybackStateChanged(int i) {
                if (i == 1) {
                    NiotronVideoExoPlayer.this.IdleState();
                    return;
                }
                if (i == 2) {
                    NiotronVideoExoPlayer.this.VideoBuffering();
                } else if (i == 3) {
                    NiotronVideoExoPlayer.this.VideoReadyToPlay();
                } else {
                    if (i != 4) {
                        return;
                    }
                    NiotronVideoExoPlayer.this.VideoEnded();
                }
            }
        });
        this.f1284a = new android.widget.LinearLayout(this.f1282a);
        FrameLayout frameLayout = new FrameLayout(this.f1282a);
        this.f1283a = frameLayout;
        frameLayout.addView(this.f1286a);
        this.f1286a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        componentContainer.$add(this);
        this.f1284a.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f1284a.addView(this.f1283a, new LinearLayout.LayoutParams(-1, -2));
        Height(-1);
        componentContainer.$form().registerForOnDestroy(this);
        componentContainer.$form().registerForOnPause(this);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Height(int i) {
        if (i == -1) {
            i = 600;
        }
        super.Height(i);
    }

    @SimpleProperty
    @DesignerProperty
    public void Url(String str) {
        this.f1285a.setMediaItem(MediaItem.fromUri(str));
        this.f1285a.setPlayWhenReady(true);
        this.f1285a.prepare();
    }

    @SimpleProperty
    public void FullScreen(boolean z) {
        if (z) {
            this.f1281a.setRequestedOrientation(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1286a.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f1286a.setLayoutParams(layoutParams);
            return;
        }
        this.f1281a.setRequestedOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1286a.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = 600;
        this.f1286a.setLayoutParams(layoutParams2);
    }

    @SimpleFunction
    public long GetBufferedPercentage() {
        return this.f1285a.getBufferedPercentage();
    }

    @SimpleFunction
    public long GetBufferedPosition() {
        return this.f1285a.getBufferedPosition();
    }

    @SimpleFunction
    public void SeekTo(int i) {
        this.f1285a.seekTo(i);
    }

    @SimpleFunction
    public long GetDuration() {
        return this.f1285a.getDuration();
    }

    @SimpleFunction
    public long GetCurrentPosition() {
        return this.f1285a.getCurrentPosition();
    }

    @SimpleFunction
    public boolean IsLoading() {
        return this.f1285a.isLoading();
    }

    @SimpleFunction
    public void Play() {
        this.f1285a.setPlayWhenReady(true);
    }

    @SimpleFunction
    public void Pause() {
        this.f1285a.setPlayWhenReady(false);
    }

    @SimpleFunction
    public void Stop() {
        this.f1285a.stop();
    }

    @SimpleFunction
    public boolean IsPlaying() {
        return this.f1285a.isPlaying();
    }

    @SimpleFunction
    public void Mute() {
        this.f1285a.setVolume(0.0f);
    }

    @SimpleFunction
    public void Unmute() {
        this.f1285a.setVolume(this.a);
    }

    @SimpleFunction
    public void SetVolume(int i) {
        float f = i;
        this.f1285a.setVolume(f);
        this.a = f;
    }

    @SimpleFunction
    public void SetPlaybackSpeed(String str) {
        this.f1285a.setPlaybackParameters(new PlaybackParameters(Float.parseFloat(str)));
    }

    @SimpleFunction
    public void SetResizeMode(@Options(ExoPlayerSize.class) int i) {
        this.f1286a.setResizeMode(i);
    }

    @SimpleFunction
    public int GetPlaybackState() {
        return this.f1285a.getPlaybackState();
    }

    @SimpleFunction
    public void HideController() {
        this.f1286a.hideController();
    }

    @SimpleFunction
    public void ShowController() {
        this.f1286a.showController();
    }

    @SimpleFunction
    public void AddCustomView(AndroidViewComponent androidViewComponent) {
        if (androidViewComponent.getView().getParent() != null) {
            ((ViewGroup) androidViewComponent.getView().getParent()).removeView(androidViewComponent.getView());
        }
        this.f1283a.addView(androidViewComponent.getView());
    }

    @SimpleEvent
    @Deprecated
    public void ErrorOccurredWhileCreating(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccurredWhileCreating", str);
    }

    @SimpleEvent
    public void IsPlayingChanged(boolean z) {
        EventDispatcher.dispatchEvent(this, "IsPlayingChanged", Boolean.valueOf(z));
    }

    @SimpleEvent
    public void PlayerError(String str) {
        EventDispatcher.dispatchEvent(this, "PlayerError", str);
    }

    @SimpleEvent
    public void LoadingChanged(boolean z) {
        EventDispatcher.dispatchEvent(this, "LoadingChanged", Boolean.valueOf(z));
    }

    @SimpleEvent
    public void VideoBuffering() {
        EventDispatcher.dispatchEvent(this, "VideoBuffering", new Object[0]);
    }

    @SimpleEvent
    public void IdleState() {
        EventDispatcher.dispatchEvent(this, "IdleState", new Object[0]);
    }

    @SimpleEvent
    public void VideoReadyToPlay() {
        EventDispatcher.dispatchEvent(this, "VideoReadyToPlay", new Object[0]);
    }

    @SimpleEvent
    public void VideoEnded() {
        EventDispatcher.dispatchEvent(this, "VideoEnded", new Object[0]);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1284a;
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        this.f1285a.stop();
        this.f1285a.release();
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        this.f1285a.pause();
    }
}
