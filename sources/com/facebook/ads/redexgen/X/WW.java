package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class WW implements InterfaceC0360Bh {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void A5X(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final int AEW(BW bw, int i, boolean z) throws InterruptedException, IOException {
        int iAFG = bw.AFG(i);
        if (iAFG == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return iAFG;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void AEX(C0492Hc c0492Hc, int i) {
        c0492Hc.A0Z(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void AEY(long j, int i, int i2, int i3, C0359Bg c0359Bg) {
    }
}
