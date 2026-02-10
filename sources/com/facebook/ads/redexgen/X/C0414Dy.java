package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Dy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0414Dy {
    public final GU A00;
    public final GW A01;
    public final GW A02;
    public final InterfaceC0487Gx A03;
    public final C0496Hg A04;

    public C0414Dy(InterfaceC0487Gx interfaceC0487Gx, GW gw) {
        this(interfaceC0487Gx, gw, null, null, null);
    }

    public C0414Dy(InterfaceC0487Gx interfaceC0487Gx, GW gw, @Nullable GW gw2, @Nullable GU gu, @Nullable C0496Hg c0496Hg) {
        HD.A01(gw);
        this.A03 = interfaceC0487Gx;
        this.A02 = gw;
        this.A01 = gw2;
        this.A00 = gu;
        this.A04 = c0496Hg;
    }

    public final InterfaceC0487Gx A00() {
        return this.A03;
    }

    public final UU A01(boolean z) {
        GX c0826Uh;
        GV uv;
        GW gw = this.A01;
        if (gw != null) {
            c0826Uh = gw.A4H();
        } else {
            c0826Uh = new C0826Uh();
        }
        if (z) {
            return new UU(this.A03, C0827Ui.A02, c0826Uh, null, 1, null);
        }
        GU gu = this.A00;
        if (gu != null) {
            uv = gu.createDataSink();
        } else {
            uv = new UV(this.A03, 2097152L);
        }
        GX gxA4H = this.A02.A4H();
        C0496Hg c0496Hg = this.A04;
        if (c0496Hg != null) {
            gxA4H = new UZ(gxA4H, c0496Hg, -1000);
        }
        GX upstream = c0826Uh;
        return new UU(this.A03, gxA4H, upstream, uv, 1, null);
    }

    public final C0496Hg A02() {
        C0496Hg c0496Hg = this.A04;
        return c0496Hg != null ? c0496Hg : new C0496Hg();
    }
}
