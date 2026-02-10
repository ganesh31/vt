package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.aD, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0982aD implements OB {
    public final /* synthetic */ C0979aA A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.OB
    public final void A8x() {
        String strA00 = this.A00.A02.A0k().A00();
        if (TextUtils.isEmpty(strA00)) {
            return;
        }
        KS.A0E(new KS(), this.A00.A03, KT.A00(strA00), this.A00.A6B());
    }

    public C0982aD(C0979aA c0979aA) {
        this.A00 = c0979aA;
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AAs(C02998v c02998v) {
        new Handler(Looper.getMainLooper()).postDelayed(new C0983aE(this, c02998v), 1L);
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void AB6() {
    }

    @Override // com.facebook.ads.redexgen.X.OB
    public final void ACm(View view, MotionEvent motionEvent) {
    }
}
