package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class VS implements DB {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.ARRAY_READ, -10, -10, -25, -17, -14, -10, -25, -26, Ev3Constants.Opcode.OUTPUT_RESET, -10, -15, Ev3Constants.Opcode.OUTPUT_RESET, -27, -12, -25, -29, -10, -25, Ev3Constants.Opcode.OUTPUT_RESET, -26, -25, -27, -15, -26, -25, -12, Ev3Constants.Opcode.OUTPUT_RESET, -24, -15, -12, Ev3Constants.Opcode.OUTPUT_RESET, -9, -16, -11, -9, -14, -14, -15, -12, -10, -25, -26, Ev3Constants.Opcode.OUTPUT_RESET, -24, -15, -12, -17, -29, -10, 8, 23, 23, 19, 16, 10, 8, 27, 16, 22, 21, Ev3Constants.Opcode.COM_REMOVE, 16, 11, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, -24, -24, -28, -31, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, -20, -31, -25, -26, Ev3Constants.Opcode.OUTPUT_POLARITY, -16, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.MAILBOX_CLOSE, -27, -21, -33, -72, -57, -57, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILE, -70, -72, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.READ32, -70, Ev3Constants.Opcode.READF, -68, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP_SET};
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.facebook.ads.redexgen.X.DB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.ads.redexgen.X.D9 A4I(com.facebook.ads.internal.exoplayer2.thirdparty.Format r7) {
        /*
            r6 = this;
            java.lang.String r5 = r7.A0O
            int r1 = r5.hashCode()
            r0 = -1248341703(0xffffffffb597d139, float:-1.1311269E-6)
            r4 = 2
            r3 = 1
            if (r1 == r0) goto L47
            r0 = 1154383568(0x44ce7ed0, float:1651.9629)
            if (r1 == r0) goto L35
            r0 = 1652648887(0x62816bb7, float:1.1936958E21)
            if (r1 == r0) goto L24
        L17:
            r0 = -1
        L18:
            if (r0 == 0) goto L6e
            if (r0 == r3) goto L68
            if (r0 != r4) goto L59
            com.facebook.ads.redexgen.X.VL r0 = new com.facebook.ads.redexgen.X.VL
            r0.<init>()
            return r0
        L24:
            r2 = 83
            r1 = 20
            r0 = 0
            java.lang.String r0 = A00(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 2
            goto L18
        L35:
            r2 = 65
            r1 = 18
            r0 = 33
            java.lang.String r0 = A00(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L47:
            r2 = 50
            r1 = 15
            r0 = 80
            java.lang.String r0 = A00(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 0
            goto L18
        L59:
            r2 = 0
            r1 = 50
            r0 = 43
            java.lang.String r1 = A00(r2, r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
        L68:
            com.facebook.ads.redexgen.X.VQ r0 = new com.facebook.ads.redexgen.X.VQ
            r0.<init>()
            return r0
        L6e:
            com.facebook.ads.redexgen.X.VO r0 = new com.facebook.ads.redexgen.X.VO
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VS.A4I(com.facebook.ads.internal.exoplayer2.thirdparty.Format):com.facebook.ads.redexgen.X.D9");
    }

    @Override // com.facebook.ads.redexgen.X.DB
    public final boolean AFZ(Format format) {
        String str = format.A0O;
        String mimeType = A00(50, 15, 80);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(65, 18, 33);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(83, 20, 0);
                if (!mimeType3.equals(str)) {
                    return false;
                }
            }
        }
        return true;
    }
}
