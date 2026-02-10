package com.google.appinventor.components.runtime.util;

import android.R;
import android.app.Dialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.VideoView;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.VideoPlayer;
import com.google.appinventor.components.runtime.errors.PermissionException;
import java.io.IOException;

/* loaded from: classes.dex */
public class FullScreenVideoUtil implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener {
    public static final String ACTION_DATA = "ActionData";
    public static final String ACTION_SUCESS = "ActionSuccess";
    public static final int FULLSCREEN_VIDEO_ACTION_DURATION = 196;
    public static final int FULLSCREEN_VIDEO_ACTION_FULLSCREEN = 195;
    public static final int FULLSCREEN_VIDEO_ACTION_PAUSE = 192;
    public static final int FULLSCREEN_VIDEO_ACTION_PLAY = 191;
    public static final int FULLSCREEN_VIDEO_ACTION_SEEK = 190;
    public static final int FULLSCREEN_VIDEO_ACTION_SOURCE = 194;
    public static final int FULLSCREEN_VIDEO_ACTION_STOP = 193;
    public static final int FULLSCREEN_VIDEO_DIALOG_FLAG = 189;
    public static final String VIDEOPLAYER_FULLSCREEN = "FullScreenKey";
    public static final String VIDEOPLAYER_PLAYING = "PlayingKey";
    public static final String VIDEOPLAYER_POSITION = "PositionKey";
    public static final String VIDEOPLAYER_SOURCE = "SourceKey";
    private Dialog a;

    /* renamed from: a, reason: collision with other field name */
    private Bundle f1880a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1881a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f1883a;

    /* renamed from: a, reason: collision with other field name */
    private VideoView f1884a;

    /* renamed from: a, reason: collision with other field name */
    private Form f1885a;

    /* renamed from: a, reason: collision with other field name */
    private CustomMediaController f1887a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout.LayoutParams f1882a = new FrameLayout.LayoutParams(-1, -2, 80);

    /* renamed from: a, reason: collision with other field name */
    private VideoPlayer f1886a = null;

    public FullScreenVideoUtil(Form form, Handler handler) {
        this.f1885a = form;
        this.f1881a = handler;
        this.a = new Dialog(this.f1885a, R.style.Theme.NoTitleBar.Fullscreen) { // from class: com.google.appinventor.components.runtime.util.FullScreenVideoUtil.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                Bundle bundle = new Bundle();
                bundle.putInt(FullScreenVideoUtil.VIDEOPLAYER_POSITION, FullScreenVideoUtil.this.f1884a.getCurrentPosition());
                bundle.putBoolean(FullScreenVideoUtil.VIDEOPLAYER_PLAYING, FullScreenVideoUtil.this.f1884a.isPlaying());
                bundle.putString(FullScreenVideoUtil.VIDEOPLAYER_SOURCE, FullScreenVideoUtil.this.f1880a.getString(FullScreenVideoUtil.VIDEOPLAYER_SOURCE));
                FullScreenVideoUtil.this.f1886a.fullScreenKilled(bundle);
                super.onBackPressed();
            }

            @Override // android.app.Dialog
            public void onStart() {
                super.onStart();
                FullScreenVideoUtil.this.startDialog();
            }
        };
    }

    public synchronized Bundle performAction(int i, VideoPlayer videoPlayer, Object obj) {
        Log.i("Form.fullScreenVideoAction", "Actions:" + i + " Source:" + videoPlayer + ": Current Source:" + this.f1886a + " Data:" + obj);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ACTION_SUCESS, true);
        if (videoPlayer == this.f1886a) {
            switch (i) {
                case FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                    if (showing()) {
                        this.f1884a.seekTo(((Integer) obj).intValue());
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
                case FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                    if (showing()) {
                        this.f1884a.start();
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
                case FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                    if (showing()) {
                        this.f1884a.pause();
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
                case FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                    if (showing()) {
                        this.f1884a.stopPlayback();
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
                case FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                    if (showing()) {
                        bundle.putBoolean(ACTION_SUCESS, setSource((String) obj, true));
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
                case FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                    return a(videoPlayer, (Bundle) obj);
                case FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                    if (showing()) {
                        bundle.putInt(ACTION_DATA, this.f1884a.getDuration());
                        return bundle;
                    }
                    bundle.putBoolean(ACTION_SUCESS, false);
                    return bundle;
            }
        }
        if (i == 195) {
            if (showing() && this.f1886a != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt(VIDEOPLAYER_POSITION, this.f1884a.getCurrentPosition());
                bundle2.putBoolean(VIDEOPLAYER_PLAYING, this.f1884a.isPlaying());
                bundle2.putString(VIDEOPLAYER_SOURCE, this.f1880a.getString(VIDEOPLAYER_SOURCE));
                this.f1886a.fullScreenKilled(bundle2);
            }
            return a(videoPlayer, (Bundle) obj);
        }
        bundle.putBoolean(ACTION_SUCESS, false);
        return bundle;
    }

    private Bundle a(VideoPlayer videoPlayer, Bundle bundle) {
        Log.i("Form.doFullScreenVideoAction", "Source:" + videoPlayer + " Data:" + bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(ACTION_SUCESS, true);
        if (bundle.getBoolean(VIDEOPLAYER_FULLSCREEN)) {
            this.f1886a = videoPlayer;
            this.f1880a = bundle;
            if (!this.a.isShowing()) {
                this.f1885a.showDialog(FULLSCREEN_VIDEO_DIALOG_FLAG);
                return bundle2;
            }
            this.f1884a.pause();
            bundle2.putBoolean(ACTION_SUCESS, setSource(this.f1880a.getString(VIDEOPLAYER_SOURCE), false));
            return bundle2;
        }
        if (showing()) {
            bundle2.putBoolean(VIDEOPLAYER_PLAYING, this.f1884a.isPlaying());
            bundle2.putInt(VIDEOPLAYER_POSITION, this.f1884a.getCurrentPosition());
            bundle2.putString(VIDEOPLAYER_SOURCE, this.f1880a.getString(VIDEOPLAYER_SOURCE));
            this.f1886a = null;
            this.f1880a = null;
            this.f1885a.dismissDialog(FULLSCREEN_VIDEO_DIALOG_FLAG);
            return bundle2;
        }
        bundle2.putBoolean(ACTION_SUCESS, false);
        return bundle2;
    }

    public Dialog createFullScreenVideoDialog() {
        if (this.f1880a == null) {
            Log.i("Form.createFullScreenVideoDialog", "mFullScreenVideoBundle is null");
        }
        this.f1884a = new VideoView(this.f1885a);
        this.f1883a = new FrameLayout(this.f1885a);
        this.f1887a = new CustomMediaController(this.f1885a);
        VideoView videoView = this.f1884a;
        videoView.setId(videoView.hashCode());
        FrameLayout frameLayout = this.f1883a;
        frameLayout.setId(frameLayout.hashCode());
        this.f1884a.setMediaController(this.f1887a);
        this.f1884a.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.appinventor.components.runtime.util.FullScreenVideoUtil.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Log.i("FullScreenVideoUtil..onTouch", "Video Touched!!");
                return false;
            }
        });
        this.f1887a.setAnchorView(this.f1884a);
        String strScreenOrientation = this.f1885a.ScreenOrientation();
        if (strScreenOrientation.equals("landscape") || strScreenOrientation.equals("sensorLandscape") || strScreenOrientation.equals("reverseLandscape")) {
            this.f1884a.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 17));
        } else {
            this.f1884a.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        }
        this.f1883a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f1883a.addView(this.f1884a);
        this.f1887a.addTo(this.f1883a, this.f1882a);
        this.a.setContentView(this.f1883a);
        return this.a;
    }

    public void prepareFullScreenVideoDialog(Dialog dialog) {
        this.f1884a.setOnPreparedListener(this);
        this.f1884a.setOnCompletionListener(this);
    }

    public boolean dialogInitialized() {
        return this.a != null;
    }

    public boolean showing() {
        return dialogInitialized() && this.a.isShowing();
    }

    public boolean setSource(String str, boolean z) {
        if (z) {
            try {
                this.f1880a.putInt(VIDEOPLAYER_POSITION, 0);
            } catch (PermissionException e) {
                this.f1885a.dispatchPermissionDeniedEvent(this.f1886a, "Source", e);
                return false;
            } catch (IOException unused) {
                this.f1885a.dispatchErrorOccurredEvent(this.f1886a, "Source", 701, str);
                return false;
            }
        }
        MediaUtil.loadVideoView(this.f1884a, this.f1885a, str);
        this.f1880a.putString(VIDEOPLAYER_SOURCE, str);
        return true;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        VideoPlayer videoPlayer = this.f1886a;
        if (videoPlayer != null) {
            videoPlayer.Completed();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        Log.i("FullScreenVideoUtil..onPrepared", "Seeking to:" + this.f1880a.getInt(VIDEOPLAYER_POSITION));
        this.f1884a.seekTo(this.f1880a.getInt(VIDEOPLAYER_POSITION));
        if (this.f1880a.getBoolean(VIDEOPLAYER_PLAYING)) {
            this.f1884a.start();
        } else {
            this.f1884a.start();
            this.f1881a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.util.FullScreenVideoUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    FullScreenVideoUtil.this.f1884a.pause();
                }
            }, 100L);
        }
    }

    public void startDialog() {
        try {
            MediaUtil.loadVideoView(this.f1884a, this.f1885a, this.f1880a.getString(VIDEOPLAYER_SOURCE));
        } catch (PermissionException e) {
            this.f1885a.dispatchPermissionDeniedEvent(this.f1886a, "Source", e);
        } catch (IOException unused) {
            this.f1885a.dispatchErrorOccurredEvent(this.f1886a, "Source", 701, this.f1880a.getString(VIDEOPLAYER_SOURCE));
        }
    }
}
