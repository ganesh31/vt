package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class DE implements WG {
    public static byte[] A03;
    public static String[] A04 = {"xRROEGdAUCAudeqcJX0caVC", "RDpao2hkrR6ziaViz3g3BPe5hbb4l2e8", "Ed7dYiwxF6JAh1fdxaorqpYaLnkoS8WW", "Xbh7mQj6Yl76z6fGuBw3MVdSfIRc8xO0", "JfNfbo", "kPoVrOTPOM", "yNEpniBOJkiFBdNkOj3ydJ5", "nAMwe50fIcxJ3aJSfb4K9HE8NaHgqVAu"};
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, 29, 9, 25, 2, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, 0, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_F, 5, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8};
    }

    static {
        A02();
    }

    public DE(long[] jArr, long[] jArr2, long j) {
        this.A02 = jArr;
        this.A01 = jArr2;
        this.A00 = j;
    }

    public static DE A00(long durationUs, long j, Bb bb, C0492Hc c0492Hc) {
        int iA0E;
        long position = j;
        c0492Hc.A0Z(10);
        int numFrames = c0492Hc.A08();
        if (numFrames <= 0) {
            return null;
        }
        int sampleRate = bb.A03;
        long jA0F = C0508Hs.A0F(numFrames, 1000000 * (sampleRate >= 32000 ? 1152 : 576), sampleRate);
        int iA0I = c0492Hc.A0I();
        int sampleRate2 = c0492Hc.A0I();
        int index = c0492Hc.A0I();
        c0492Hc.A0Z(2);
        long j2 = position + bb.A02;
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        for (int scale = 0; scale < iA0I; scale++) {
            jArr[scale] = (scale * jA0F) / iA0I;
            jArr2[scale] = Math.max(position, j2);
            if (index == 1) {
                iA0E = c0492Hc.A0E();
            } else if (index == 2) {
                iA0E = c0492Hc.A0I();
            } else if (index == 3) {
                iA0E = c0492Hc.A0G();
            } else {
                if (index != 4) {
                    String[] strArr = A04;
                    if (strArr[6].length() != strArr[0].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A04;
                    strArr2[3] = "shzBCu6iNjpu9oAeJ3X3cqRaPh16FJGu";
                    strArr2[1] = "4tLpe6sFHaeg4HGZmZj3jIz6GaNzZHiC";
                    return null;
                }
                iA0E = c0492Hc.A0H();
            }
            position += iA0E * sampleRate2;
        }
        if (durationUs != -1 && durationUs != position) {
            Log.w(A01(27, 10, 87), A01(2, 25, 74) + durationUs + A01(0, 2, 106) + position);
        }
        return new DE(jArr, jArr2, jA0F);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final long A6Y() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final C0356Bd A7a(long j) {
        int iA0B = C0508Hs.A0B(this.A02, j, true, true);
        C0358Bf c0358Bf = new C0358Bf(this.A02[iA0B], this.A01[iA0B]);
        if (c0358Bf.A01 < j) {
            long[] jArr = this.A02;
            int tableIndex = jArr.length;
            if (iA0B != tableIndex - 1) {
                int tableIndex2 = iA0B + 1;
                long j2 = jArr[tableIndex2];
                int tableIndex3 = iA0B + 1;
                C0358Bf nextSeekPoint = new C0358Bf(j2, this.A01[tableIndex3]);
                return new C0356Bd(c0358Bf, nextSeekPoint);
            }
        }
        return new C0356Bd(c0358Bf);
    }

    @Override // com.facebook.ads.redexgen.X.WG
    public final long A7q(long j) {
        return this.A02[C0508Hs.A0B(this.A01, j, true, true)];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final boolean A8v() {
        return true;
    }
}
