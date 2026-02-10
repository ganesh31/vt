package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Er, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0433Er extends AbstractC0943Za {
    public static byte[] A00;
    public static String[] A01 = {"d7tLiGkqyLa7cKOkED7RtvmpIXZH8d0b", "LmA4T64r6T9e", "1EBtOKlPck0twYp3ElEJQmg3d", "uhXcdOUibAChEZNBNQuPqKRIQ2", "Z", "LV0o53GlcsqgEYK9Pr4EwymnJShooL9b", "NLZosIPt4DzrQXhRsvqwWEHVFOTX5bDJ", "MQasnwh7q"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, 12, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, 12, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ8, 12, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, 12, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, 12, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, 12, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND16};
    }

    static {
        A03();
    }

    public C0433Er(C0896Xc c0896Xc, C01251p c01251p) {
        super(c0896Xc, c01251p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01(long j) {
        HashMap map = new HashMap();
        map.put(A00(36, 5, 104), String.valueOf(System.currentTimeMillis() - j));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(List<String> trackingUrls, Map<String, String> extraData) {
        if (trackingUrls == null || trackingUrls.isEmpty()) {
            return;
        }
        Iterator<String> it = trackingUrls.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A01[0] = "jDIZMq7wlAdnEmkEGDRuOyHBIh8qxobs";
            if (zHasNext) {
                new AsyncTaskC0716Qa(this.A0B, extraData).execute(it.next());
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0L() {
        C0976a7 c0976a7 = (C0976a7) this.A01;
        if (c0976a7.A0T()) {
            if (this.A06 != null) {
                this.A06.A0B(c0976a7);
                return;
            }
            return;
        }
        throw new IllegalStateException(A00(0, 36, 24));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0N(InterfaceC00970n interfaceC00970n, C8A c8a, AnonymousClass88 anonymousClass88, C01261q c01261q) {
        C0976a7 c0976a7 = (C0976a7) interfaceC00970n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZX zx = new ZX(this, c01261q, c0976a7, jCurrentTimeMillis, anonymousClass88);
        A0E().postDelayed(zx, c8a.A05().A05());
        c0976a7.A0L(this.A0B, new ZW(this, zx, jCurrentTimeMillis, anonymousClass88), this.A08, c01261q, C0808Tp.A0K());
    }
}
