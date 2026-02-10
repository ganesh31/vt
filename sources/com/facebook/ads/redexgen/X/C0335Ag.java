package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0335Ag extends C0923Yd {
    public final /* synthetic */ C0332Ad A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.C0923Yd
    public final int A0O(View view, int i) {
        C4Z c4zA08 = A08();
        if (!c4zA08.A24()) {
            return 0;
        }
        C01864a c01864a = (C01864a) view.getLayoutParams();
        return A0N(c4zA08.A0k(view) - c01864a.leftMargin, c4zA08.A0n(view) + c01864a.rightMargin, c4zA08.A0e(), c4zA08.A0h() - c4zA08.A0f(), i) + this.A00.A02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0335Ag(C0332Ad c0332Ad, C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A00 = c0332Ad;
    }

    @Override // com.facebook.ads.redexgen.X.C0923Yd
    public final float A0J(DisplayMetrics displayMetrics) {
        return this.A00.A00 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.C0923Yd
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.C0923Yd
    public final PointF A0P(int i) {
        return this.A00.A48(i);
    }
}
