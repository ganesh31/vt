package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: com.facebook.ads.redexgen.X.Ua, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0819Ua implements InterfaceC0480Gq {
    public HandlerC0474Gk<? extends InterfaceC0475Gl> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final <T extends InterfaceC0475Gl> long A04(T t, InterfaceC0473Gj<T> interfaceC0473Gj, int i) {
        Looper looperMyLooper = Looper.myLooper();
        HD.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0474Gk(this, looperMyLooper, t, interfaceC0473Gj, i, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public C0819Ua(String str) {
        this.A02 = C0508Hs.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0474Gk<? extends InterfaceC0475Gl> handlerC0474Gk = this.A00;
            if (handlerC0474Gk != null) {
                if (i == Integer.MIN_VALUE) {
                    i = handlerC0474Gk.A03;
                }
                handlerC0474Gk.A05(i);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void A07(@Nullable InterfaceC0476Gm interfaceC0476Gm) {
        HandlerC0474Gk<? extends InterfaceC0475Gl> handlerC0474Gk = this.A00;
        if (handlerC0474Gk != null) {
            handlerC0474Gk.A07(true);
        }
        if (interfaceC0476Gm != null) {
            this.A02.execute(new RunnableC0477Gn(interfaceC0476Gm));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
