package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Gh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0471Gh extends IOException {
    public final int A00;
    public final C0467Gb A01;

    public C0471Gh(IOException iOException, C0467Gb c0467Gb, int i) {
        super(iOException);
        this.A01 = c0467Gb;
        this.A00 = i;
    }

    public C0471Gh(String str, C0467Gb c0467Gb, int i) {
        super(str);
        this.A01 = c0467Gb;
        this.A00 = i;
    }

    public C0471Gh(String str, IOException iOException, C0467Gb c0467Gb, int i) {
        super(str, iOException);
        this.A01 = c0467Gb;
        this.A00 = i;
    }
}
