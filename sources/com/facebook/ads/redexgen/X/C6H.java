package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.facebook.ads.redexgen.X.6H, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C6H implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C6M A01;

    public C6H(C6M c6m, C6I c6i) {
        this.A01 = c6m;
        new Handler(Looper.getMainLooper()).post(new C0899Xf(this, c6m, c6i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C6I c6i) throws SecurityException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0714Py c0714PyA05 = C0714Py.A05(this.A01.A04.A01());
        Uri uriA00 = KT.A00(c6i.A08);
        long jA0N = c6i.A00;
        if (jA0N == -1) {
            jA0N = IK.A0N(this.A01.A04);
        }
        c0714PyA05.A0G(uriA00, new C0898Xe(this, c6i, jA0N, jCurrentTimeMillis), jA0N);
    }
}
