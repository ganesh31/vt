package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* renamed from: com.facebook.ads.redexgen.X.0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01020s {
    public static InterfaceC00970n A00;

    @Nullable
    public final InterfaceC00970n A00(C0896Xc c0896Xc, AdPlacementType adPlacementType) {
        InterfaceC00970n interfaceC00970n = A00;
        if (interfaceC00970n != null) {
            return interfaceC00970n;
        }
        int i = C01010r.A00[adPlacementType.ordinal()];
        if (i == 1) {
            return new C0979aA();
        }
        if (i == 2) {
            return new C0978a9();
        }
        if (i == 3) {
            return new C0976a7(c0896Xc);
        }
        if (i == 4) {
            return new F9(c0896Xc);
        }
        if (i != 5) {
            return null;
        }
        return new F6();
    }
}
