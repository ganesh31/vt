package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* loaded from: assets/audience_network.dex */
public class PU implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C02476q A00;

    public PU(C02476q c02476q) {
        this.A00 = c02476q;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        new Handler(Looper.getMainLooper()).post(new C0559Jw(this, i));
    }
}
