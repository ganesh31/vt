package com.facebook.ads.redexgen.X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public interface InterfaceC03289z {
    void onAudioSessionId(C03279y c03279y, int i);

    void onAudioUnderrun(C03279y c03279y, int i, long j, long j2);

    void onDecoderDisabled(C03279y c03279y, int i, C0344Ap c0344Ap);

    void onDecoderEnabled(C03279y c03279y, int i, C0344Ap c0344Ap);

    void onDecoderInitialized(C03279y c03279y, int i, String str, long j);

    void onDecoderInputFormatChanged(C03279y c03279y, int i, Format format);

    void onDownstreamFormatChanged(C03279y c03279y, C0422Eg c0422Eg);

    void onDrmKeysLoaded(C03279y c03279y);

    void onDrmKeysRemoved(C03279y c03279y);

    void onDrmKeysRestored(C03279y c03279y);

    void onDrmSessionManagerError(C03279y c03279y, Exception exc);

    void onDroppedVideoFrames(C03279y c03279y, int i, long j);

    void onLoadError(C03279y c03279y, C0421Ef c0421Ef, C0422Eg c0422Eg, IOException iOException, boolean z);

    void onLoadingChanged(C03279y c03279y, boolean z);

    void onMediaPeriodCreated(C03279y c03279y);

    void onMediaPeriodReleased(C03279y c03279y);

    void onMetadata(C03279y c03279y, Metadata metadata);

    void onPlaybackParametersChanged(C03279y c03279y, C03049a c03049a);

    void onPlayerError(C03279y c03279y, C9F c9f);

    void onPlayerStateChanged(C03279y c03279y, boolean z, int i);

    void onPositionDiscontinuity(C03279y c03279y, int i);

    void onReadingStarted(C03279y c03279y);

    void onRenderedFirstFrame(C03279y c03279y, Surface surface);

    void onSeekProcessed(C03279y c03279y);

    void onSeekStarted(C03279y c03279y);

    void onTimelineChanged(C03279y c03279y, int i);

    void onTracksChanged(C03279y c03279y, TrackGroupArray trackGroupArray, GK gk);

    void onVideoSizeChanged(C03279y c03279y, int i, int i2, int i3, float f);
}
