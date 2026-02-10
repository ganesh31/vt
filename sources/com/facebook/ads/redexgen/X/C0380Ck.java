package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Ck, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0380Ck {
    public static byte[] A02;
    public final List<Format> A00;
    public final InterfaceC0360Bh[] A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-107, -70, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -72, -75, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -72, -69, -65, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -68, Ev3Constants.Opcode.FILE, -75, -69, -70, Ev3Constants.Opcode.JR_EQ8, -71, -75, -71, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MEMORY_USAGE, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_EQ8, -68, -66, -69, Ev3Constants.Opcode.ARRAY_WRITE, -75, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_EQ8, -17, -2, -2, -6, -9, -15, -17, 2, -9, -3, -4, -67, -15, -13, -17, -69, Ev3Constants.Opcode.ARRAY_APPEND, -66, Ev3Constants.Opcode.FILENAME, -4, 11, 11, 7, 4, -2, -4, 15, 4, 10, 9, Ev3Constants.Opcode.READ32, -2, 0, -4, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_GET};
    }

    public C0380Ck(List<Format> closedCaptionFormats) {
        this.A00 = closedCaptionFormats;
        this.A01 = new InterfaceC0360Bh[closedCaptionFormats.size()];
    }

    public final void A02(long j, C0492Hc c0492Hc) {
        C0441Fb.A03(j, c0492Hc, this.A01);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0004 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A03(com.facebook.ads.redexgen.X.BX r16, com.facebook.ads.redexgen.X.C0384Cp r17) {
        /*
            r15 = this;
            r2 = 0
        L1:
            com.facebook.ads.redexgen.X.Bh[] r0 = r15.A01
            int r0 = r0.length
            if (r2 >= r0) goto L7e
            r17.A05()
            int r1 = r17.A03()
            r0 = 3
            r3 = r16
            com.facebook.ads.redexgen.X.Bh r1 = r3.AFc(r1, r0)
            java.util.List<com.facebook.ads.internal.exoplayer2.thirdparty.Format> r0 = r15.A00
            java.lang.Object r5 = r0.get(r2)
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r5 = (com.facebook.ads.internal.exoplayer2.thirdparty.Format) r5
            java.lang.String r8 = r5.A0O
            r4 = 43
            r3 = 19
            r0 = 86
            java.lang.String r0 = A00(r4, r3, r0)
            boolean r0 = r0.equals(r8)
            if (r0 != 0) goto L3e
            r4 = 62
            r3 = 19
            r0 = 99
            java.lang.String r0 = A00(r4, r3, r0)
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L7c
        L3e:
            r7 = 1
        L3f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r4 = 0
            r3 = 43
            r0 = 20
            java.lang.String r0 = A00(r4, r3, r0)
            r6.append(r0)
            r6.append(r8)
            java.lang.String r0 = r6.toString()
            com.facebook.ads.redexgen.X.HD.A05(r7, r0)
            java.lang.String r0 = r5.A0M
            if (r0 == 0) goto L77
            java.lang.String r7 = r5.A0M
        L60:
            r9 = 0
            r10 = -1
            int r11 = r5.A0D
            java.lang.String r12 = r5.A0N
            int r13 = r5.A03
            r14 = 0
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = com.facebook.ads.internal.exoplayer2.thirdparty.Format.A08(r7, r8, r9, r10, r11, r12, r13, r14)
            r1.A5X(r0)
            com.facebook.ads.redexgen.X.Bh[] r0 = r15.A01
            r0[r2] = r1
            int r2 = r2 + 1
            goto L1
        L77:
            java.lang.String r7 = r17.A04()
            goto L60
        L7c:
            r7 = 0
            goto L3f
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0380Ck.A03(com.facebook.ads.redexgen.X.BX, com.facebook.ads.redexgen.X.Cp):void");
    }
}
