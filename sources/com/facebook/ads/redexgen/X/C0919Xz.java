package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0919Xz implements InterfaceC01281s {
    public static byte[] A03;
    public C5W A00;
    public C0896Xc A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, 35, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_LT8, 127, Ev3Constants.Opcode.JR_GTEQ32, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT32, 127};
    }

    public C0919Xz(C5W c5w, C0896Xc c0896Xc, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c5w;
        this.A01 = c0896Xc;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01281s
    public final void AAv(JA ja) {
        C0556Js.A00(new Y2(this, ja));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01281s
    public final void ABq(List<C0976a7> list) {
        C6M manager = new C6M(this.A01);
        String firstRequestId = A02(6, 7, 70);
        for (C0976a7 c0976a7 : list) {
            if (A02(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c0976a7.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c0976a7.A0E().A0G() != null) {
                    manager.A0b(new C6K(c0976a7.A0E().A0G().getUrl(), c0976a7.A0E().A0G().getHeight(), c0976a7.A0E().A0G().getWidth(), c0976a7.A0G(), A02(0, 6, 2)));
                }
                if (c0976a7.A0E().A0F() != null) {
                    manager.A0b(new C6K(c0976a7.A0E().A0F().getUrl(), c0976a7.A0E().A0F().getHeight(), c0976a7.A0E().A0F().getWidth(), c0976a7.A0G(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c0976a7.A0E().A0d())) {
                    manager.A0a(new C6I(c0976a7.A0E().A0d(), c0976a7.A0G(), A02(0, 6, 2), c0976a7.A0E().A0A()));
                }
            }
        }
        manager.A0W(new Y0(this, list), new C6F(firstRequestId, A02(0, 6, 2)));
    }
}
