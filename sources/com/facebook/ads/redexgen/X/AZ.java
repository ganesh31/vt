package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* loaded from: assets/audience_network.dex */
public class AZ extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C0881Wn A01;

    public AZ(C0881Wn c0881Wn, AudioTrack audioTrack) {
        this.A01 = c0881Wn;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.release();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
