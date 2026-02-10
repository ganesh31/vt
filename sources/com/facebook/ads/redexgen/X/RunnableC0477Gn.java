package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Gn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class RunnableC0477Gn implements Runnable {
    public static String[] A01 = {"BmKinCb0ORgH5YT6QEPNEdPG5BIrV919", "RrpZp1EIRgeOUq", "Ca1SPfl0dz9KAt", "zhmlwbNwPznx", "7jJUrwGry4mih92LDU6O3PWbUCa6TtH4", "sKESQRPWVDqFwHnN3GkmIQDR7e7o03aB", "zO7umpSxplFyuffK9okpPTJ", "H4akUxKhPo45mOW6T86EyDo0HkYEEM5g"};
    public final InterfaceC0476Gm A00;

    public RunnableC0477Gn(InterfaceC0476Gm interfaceC0476Gm) {
        this.A00 = interfaceC0476Gm;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.ABZ();
        } catch (Throwable th) {
            String[] strArr = A01;
            if (strArr[7].charAt(15) != strArr[0].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[5] = "GDxGCrC4dpg2r7Xv0BfDxqnxSKrgagP1";
            strArr2[4] = "VpgUhJfq71uWqUUos9O7NvvplilxX9fX";
            C0557Jt.A00(th, this);
        }
    }
}
