package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Uy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0843Uy implements FR {
    public final C0454Fo A00;
    public final Map<String, C0460Fu> A01;
    public final Map<String, C0455Fp> A02;
    public final long[] A03;

    public C0843Uy(C0454Fo c0454Fo, Map<String, C0460Fu> map, Map<String, C0455Fp> map2) {
        Map<String, C0460Fu> mapEmptyMap;
        this.A00 = c0454Fo;
        this.A02 = map2;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A01 = mapEmptyMap;
        this.A03 = c0454Fo.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j) {
        return this.A00.A0D(j, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i) {
        return this.A03[i];
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j) {
        int iA0A = C0508Hs.A0A(this.A03, j, false, false);
        int index = this.A03.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
