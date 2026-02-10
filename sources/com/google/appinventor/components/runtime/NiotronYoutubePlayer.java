package com.google.appinventor.components.runtime;

import android.content.Context;
import android.view.View;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

@DesignerComponent(category = ComponentCategory.MEDIA, description = "A new component ", iconName = "images/niotronYoutubePlayer.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = "youtube-player-core.aar, youtube-player-core.jar, kotlin-stdlib.jar, kotlin-stdlib-common.jar, jetbrains-annotations.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronYoutubePlayer extends AndroidViewComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1304a;

    /* renamed from: a, reason: collision with other field name */
    YouTubePlayer f1305a;

    /* renamed from: a, reason: collision with other field name */
    private final YouTubePlayerView f1306a;

    /* renamed from: a, reason: collision with other field name */
    private String f1307a;

    public NiotronYoutubePlayer(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1306a = new YouTubePlayerView(componentContainer.$context());
        this.f1304a = componentContainer.$context();
        componentContainer.$add(this);
        a();
    }

    @SimpleFunction
    public void Play() {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.play();
        }
    }

    @SimpleFunction
    public void Pause() {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.pause();
        }
    }

    @SimpleFunction
    public void Mute() {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.mute();
        }
    }

    @SimpleFunction
    public void UnMute() {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.unMute();
        }
    }

    @SimpleFunction
    public void Load() {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.loadVideo(this.f1307a, 0.0f);
        }
    }

    @SimpleFunction
    public void ToggleFullScreen() {
        this.f1306a.toggleFullScreen();
    }

    @SimpleFunction
    public void EnterFullScreen() {
        this.f1306a.enterFullScreen();
    }

    @SimpleFunction
    public void ExitFullScreen() {
        this.f1306a.exitFullScreen();
    }

    @SimpleProperty
    public void SeekTo(float f) {
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.seekTo(f);
        }
    }

    @SimpleProperty
    public void Volume(int i) {
        this.a = i;
        YouTubePlayer youTubePlayer = this.f1305a;
        if (youTubePlayer != null) {
            youTubePlayer.setVolume(i);
        }
    }

    @SimpleProperty
    @DesignerProperty
    public void VideoId(String str) {
        this.f1307a = str;
    }

    @SimpleProperty
    public String VideoId() {
        return this.f1307a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BackgroudPlay(boolean z) {
        this.f1306a.enableBackgroundPlayback(z);
    }

    @SimpleEvent
    public void OnFullScreen() {
        EventDispatcher.dispatchEvent(this, "OnFullScreen", new Object[0]);
    }

    @SimpleEvent
    public void OnMinimizeScreen() {
        EventDispatcher.dispatchEvent(this, "OnMinimizeScreen", new Object[0]);
    }

    @SimpleEvent
    public void VideoLoded(float f) {
        EventDispatcher.dispatchEvent(this, "VideoLoded", Float.valueOf(f));
    }

    @SimpleEvent
    public void OnReady() {
        EventDispatcher.dispatchEvent(this, "OnReady", new Object[0]);
    }

    @SimpleEvent
    public void CurrentProgress(float f) {
        EventDispatcher.dispatchEvent(this, "CurrentProgress", Float.valueOf(f));
    }

    @SimpleEvent
    public void Error(String str) {
        EventDispatcher.dispatchEvent(this, "Error", str);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1306a;
    }

    private void a() {
        this.f1306a.setEnableAutomaticInitialization(false);
        this.f1306a.initialize(new YouTubePlayerListener() { // from class: com.google.appinventor.components.runtime.NiotronYoutubePlayer.1
            public void onApiChange(YouTubePlayer youTubePlayer) {
            }

            public void onPlaybackQualityChange(YouTubePlayer youTubePlayer, PlayerConstants.PlaybackQuality playbackQuality) {
            }

            public void onPlaybackRateChange(YouTubePlayer youTubePlayer, PlayerConstants.PlaybackRate playbackRate) {
            }

            public void onStateChange(YouTubePlayer youTubePlayer, PlayerConstants.PlayerState playerState) {
            }

            public void onVideoDuration(YouTubePlayer youTubePlayer, float f) {
            }

            public void onVideoId(YouTubePlayer youTubePlayer, String str) {
            }

            public void onVideoLoadedFraction(YouTubePlayer youTubePlayer, float f) {
                NiotronYoutubePlayer.this.VideoLoded(f);
            }

            public void onReady(YouTubePlayer youTubePlayer) {
                NiotronYoutubePlayer.this.f1305a = youTubePlayer;
                NiotronYoutubePlayer.this.OnReady();
            }

            public void onError(YouTubePlayer youTubePlayer, PlayerConstants.PlayerError playerError) {
                NiotronYoutubePlayer.this.Error(playerError.toString());
            }

            public void onCurrentSecond(YouTubePlayer youTubePlayer, float f) {
                NiotronYoutubePlayer.this.CurrentProgress(f);
            }
        }, true);
        this.f1306a.addFullScreenListener(new YouTubePlayerFullScreenListener() { // from class: com.google.appinventor.components.runtime.NiotronYoutubePlayer.2
            public void onYouTubePlayerEnterFullScreen() {
                NiotronYoutubePlayer.this.OnFullScreen();
            }

            public void onYouTubePlayerExitFullScreen() {
                NiotronYoutubePlayer.this.OnMinimizeScreen();
            }
        });
    }
}
