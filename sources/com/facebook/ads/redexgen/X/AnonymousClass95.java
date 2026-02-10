package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class AnonymousClass95 extends AbstractC0673Oj {
    public final /* synthetic */ C0642Nd A00;

    public AnonymousClass95(C0642Nd c0642Nd) {
        this.A00 = c0642Nd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(P8 p8) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0641Nc(this));
    }
}
