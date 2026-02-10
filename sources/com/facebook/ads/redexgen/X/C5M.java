package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;

/* renamed from: com.facebook.ads.redexgen.X.5M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C5M {
    public static C0R A00(Context context, C7P c7p) {
        C0895Xb sdkContext = A07(context);
        C0U c0uA6p = c7p.A6p(sdkContext);
        if (c0uA6p != null) {
            return c0uA6p.A9f();
        }
        return new C0993aO();
    }

    public static C0896Xc A01(Activity activity) {
        return new C0896Xc(activity, A08(), A00(activity, A08()));
    }

    public static C0896Xc A02(Context context) {
        return new C0896Xc(context, A08(), new C0993aO());
    }

    public static C0896Xc A03(Context context) {
        return new C0896Xc(context, A08(), A00(context, A08()));
    }

    public static C0896Xc A04(Context context) {
        if (IK.A0r(context)) {
            return new C0896Xc(context, A08(), A00(context, A08()));
        }
        return A02(context);
    }

    public static C0896Xc A05(Context context) {
        return new C0896Xc(context, A08(), A00(context, A08()));
    }

    public static C0411Dv A06(Context context) {
        return new C0411Dv(context, A08(), A08().A6p(A07(context)));
    }

    public static C0895Xb A07(Context context) {
        return new C0895Xb(context, A08());
    }

    public static synchronized C7P A08() {
        return XA.A02();
    }
}
