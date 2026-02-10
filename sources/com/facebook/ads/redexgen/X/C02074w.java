package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02074w {
    public C02044t A00 = new C02044t();
    public final InterfaceC02054u A01;

    public C02074w(InterfaceC02054u interfaceC02054u) {
        this.A01 = interfaceC02054u;
    }

    public final View A00(int i, int i2, int i3, int i4) {
        int iA7I = this.A01.A7I();
        int next = this.A01.A7H();
        int childEnd = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewA65 = this.A01.A65(i);
            int iA68 = this.A01.A68(viewA65);
            int i5 = this.A01.A67(viewA65);
            this.A00.A03(iA7I, next, iA68, i5);
            if (i3 != 0) {
                this.A00.A01();
                this.A00.A02(i3);
                if (this.A00.A04()) {
                    return viewA65;
                }
            }
            if (i4 != 0) {
                this.A00.A01();
                this.A00.A02(i4);
                if (this.A00.A04()) {
                    view = viewA65;
                }
            }
            i += childEnd;
        }
        return view;
    }
}
