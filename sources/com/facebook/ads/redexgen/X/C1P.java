package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.1P, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1P {
    public static int A06;
    public static byte[] A07;
    public static String[] A08 = {"Du56ltgKKs1OVAX5", "GkTmjkH3MPiTFcKSZdtZeP", "KEGdoxZZnAdDUnYCV96i9ePmYlw0nVcs", "eeVVi2jaa6aVR", "fQADRcl3z4I9sbyUvoxt9O6e4jXdGtkI", "3SSpimwT8orOGywmbz8JxKLw4xXAqR", "PizR3LI8tsUKIk44MqfkEczppTSirtIQ", "PpMlGdJ0WRh5qmood9xHloOk"};
    public int A00;
    public int A01;
    public long A03;
    public String A04;
    public int A02 = 0;
    public LinkedList<Integer> A05 = new LinkedList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{Ev3Constants.Opcode.CP_LT32, 27, 12, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVEF_8, 8, 31, 11, 15, 31, 20, 25, 3, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVE32_16, 27, 10, 10, 19, 20, 29, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVEF_32, 27, 14, 27, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ32, 20, 21, 20, 31, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVE8_F, 20, 14, 31, 29, 31, 8, Ev3Constants.Opcode.CP_GTEQ32, 21, 25, 25, 15, 8, 8, 31, 20, 25, 31, 1, 11, 9, 24, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, 15, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, 32, 7, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, 7, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR16, 7, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 6, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, 29, 5};
    }

    static {
        A03();
        A06 = 50;
    }

    public C1P(String str) {
        this.A04 = str;
    }

    public static int A00() {
        return A06;
    }

    private void A02() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        while (!this.A05.isEmpty() && this.A05.peekFirst() != null) {
            long currentTime = this.A05.peekFirst().intValue();
            if (jCurrentTimeMillis - currentTime >= this.A00) {
                this.A05.removeFirst();
            } else {
                return;
            }
        }
    }

    public final void A04(int i) {
        this.A02 = i;
    }

    public final void A05(int i, int i2, long j, int i3) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = j;
        A06 = i3;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0005 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A06(org.json.JSONArray r4) throws org.json.JSONException {
        /*
            r3 = this;
            r2 = 0
        L1:
            int r0 = r4.length()
            if (r2 >= r0) goto L2c
            java.lang.Object r0 = r4.get(r2)
            boolean r0 = r0 instanceof java.lang.Integer
            if (r0 == 0) goto L1d
            java.util.LinkedList<java.lang.Integer> r1 = r3.A05
            java.lang.Object r0 = r4.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1.addLast(r0)
            int r2 = r2 + 1
            goto L1
        L1d:
            r2 = 4
            r1 = 47
            r0 = 16
            java.lang.String r1 = A01(r2, r1, r0)
            org.json.JSONException r0 = new org.json.JSONException
            r0.<init>(r1)
            throw r0
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1P.A06(org.json.JSONArray):void");
    }

    public final void A07(boolean z) {
        if (z) {
            this.A05.addLast(Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
        }
        A02();
    }

    public final boolean A08() {
        return ((long) this.A05.size()) >= this.A03;
    }

    public final boolean A09() {
        return (System.currentTimeMillis() / 1000) - ((long) this.A02) <= ((long) this.A01);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(A01(138, 1, 12));
        sb.append(A01(55, 12, 58));
        String strA01 = A01(1, 1, 75);
        sb.append(strA01);
        sb.append(this.A04);
        String strA012 = A01(0, 1, 0);
        sb.append(strA012);
        sb.append(A01(101, 6, 43));
        sb.append(strA01);
        sb.append(this.A00);
        sb.append(strA012);
        sb.append(A01(WorkQueueKt.MASK, 11, 51));
        sb.append(strA01);
        sb.append(this.A01);
        sb.append(strA012);
        sb.append(A01(52, 3, 2));
        sb.append(strA01);
        sb.append(this.A03);
        sb.append(strA012);
        sb.append(A01(107, 20, 116));
        sb.append(strA01);
        sb.append(this.A02);
        sb.append(strA012);
        sb.append(A01(67, 23, 50));
        sb.append(strA01);
        sb.append(A06);
        sb.append(strA012);
        sb.append(A01(90, 11, 109));
        sb.append(A01(2, 2, 92));
        Iterator<Integer> it = this.A05.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A08[1].length() != 22) {
                throw new RuntimeException();
            }
            A08[7] = "ktnl640oaPGPfDqOI7";
            if (zHasNext) {
                sb.append(it.next());
                if (it.hasNext()) {
                    sb.append(strA012);
                }
            } else {
                sb.append(A01(51, 1, 54));
                sb.append(A01(139, 1, 18));
                return sb.toString();
            }
        }
    }
}
