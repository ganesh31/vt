package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.Xi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0902Xi extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C0901Xh A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, 22, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ32, 24, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.STRINGS, 32};
    }

    public C0902Xi(C0901Xh c0901Xh, AtomicBoolean atomicBoolean) {
        this.A00 = c0901Xh;
        this.A01 = atomicBoolean;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                this.A00.A02.A0I(EnumC0521Ih.A0H);
                C6P.A02(this.A00.A02.A04, this.A00.A01, C6P.A00, A00(11, 14, 17), this.A00.A02.A00);
                this.A00.A02.A0T();
                this.A00.A00.AAb();
                return;
            }
            this.A00.A02.A0I(EnumC0521Ih.A0G);
            C6P.A02(this.A00.A02.A04, this.A00.A01, C6P.A04, A00(0, 11, 41), this.A00.A02.A00);
            this.A00.A02.A0U();
            this.A00.A00.AAT();
        }
    }
}
