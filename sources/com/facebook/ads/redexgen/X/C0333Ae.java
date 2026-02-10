package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kawa.Telnet;

/* renamed from: com.facebook.ads.redexgen.X.Ae, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0333Ae {
    public static byte[] A00;
    public static String[] A01 = {"LgmYw98W3bgowMYQY6Q3BawqAxXNUuUl", "GpzgTRDYOaIyAt6xSJRYAk3b6rAdzkZ0", "RtCZFOI40BGARGfB2sOg6MLybkAs9Fzf", "Gx3YqKVlWhsXJsTGKtjglmBlxW0pOlYg", "tq174XAFZe", "aVWuh4A2S2MgQagwT", "vwD2gnTxyUihDEDfn", "xhuYGO7iBGvSpDZMcS9LxFC"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A03(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        C0491Hb c0491HbA04 = A04(bArr);
        c0491HbA04.A08(60);
        int i = A02[c0491HbA04.A04(6)];
        int i2 = A03[c0491HbA04.A04(4)];
        int iA04 = c0491HbA04.A04(5);
        int[] iArr = A04;
        int i3 = iA04 >= iArr.length ? -1 : (iArr[iA04] * 1000) / 2;
        c0491HbA04.A08(10);
        return Format.A07(str, A05(0, 13, 102), null, i3, -1, i + (c0491HbA04.A04(2) > 0 ? 1 : 0), i2, null, drmInitData, 0, str2);
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, 15, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT8, 14, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF};
    }

    static {
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        A04 = new int[]{64, 112, 128, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer byteBuffer) {
        int nblks;
        int iPosition = byteBuffer.position();
        byte b = byteBuffer.get(iPosition);
        if (b == -2) {
            int position = iPosition + 5;
            int i = (byteBuffer.get(position) & 1) << 6;
            int position2 = iPosition + 4;
            nblks = i | ((byteBuffer.get(position2) & Telnet.WONT) >> 2);
        } else if (b == -1) {
            int position3 = iPosition + 4;
            int i2 = (byteBuffer.get(position3) & 7) << 4;
            int position4 = iPosition + 7;
            nblks = i2 | ((byteBuffer.get(position4) & 60) >> 2);
        } else if (b != 31) {
            int position5 = iPosition + 4;
            int i3 = (byteBuffer.get(position5) & 1) << 6;
            int position6 = iPosition + 5;
            nblks = i3 | ((byteBuffer.get(position6) & Telnet.WONT) >> 2);
        } else {
            int position7 = iPosition + 5;
            int i4 = (byteBuffer.get(position7) & 7) << 4;
            int position8 = iPosition + 6;
            nblks = i4 | ((byteBuffer.get(position8) & 60) >> 2);
        }
        int position9 = nblks + 1;
        return position9 * 32;
    }

    public static int A01(byte[] bArr) {
        int i;
        boolean z = false;
        byte b = bArr[0];
        if (b == -2) {
            i = (((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[6] & 240) >> 4)) + 1;
        } else if (b == -1) {
            i = (((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[9] & Ev3Constants.Opcode.MOVEF_8) >> 2)) + 1;
            z = true;
        } else if (b != 31) {
            i = (((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[7] & 240) >> 4)) + 1;
        } else {
            i = (((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[8] & Ev3Constants.Opcode.MOVEF_8) >> 2)) + 1;
            z = true;
        }
        if (!z) {
            return i;
        }
        int i2 = i * 16;
        int fsize = A01[2].charAt(14);
        if (fsize != 102) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "zmeKDaeVMRSRS1vVc";
        strArr[6] = "wwYXxolxpiaSq7NW4";
        return i2 / 14;
    }

    public static int A02(byte[] bArr) {
        int i;
        byte b = bArr[0];
        if (b != -2) {
            String[] strArr = A01;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[5] = "0rS52mmndmktv37b0";
            strArr2[6] = "cQepkBNQqnKQzzIfS";
            if (b == -1) {
                i = ((bArr[4] & 7) << 4) | ((bArr[7] & Ev3Constants.Opcode.MOVEF_8) >> 2);
            } else if (b != 31) {
                i = ((bArr[4] & 1) << 6) | ((bArr[5] & 252) >> 2);
            } else {
                i = ((bArr[5] & 7) << 4) | ((bArr[6] & Ev3Constants.Opcode.MOVEF_8) >> 2);
            }
        } else {
            int nblks = bArr[5];
            int i2 = (nblks & 1) << 6;
            int i3 = bArr[4] & 252;
            if (A01[1].charAt(17) != 'C') {
                A01[0] = "064LRLLV5eCmS2dxU3YWMvBMPqR4OumZ";
                i = i2 | (i3 >> 2);
            } else {
                String[] strArr3 = A01;
                strArr3[7] = "ufFeDyoqPfXnlewDGUYN9Li";
                strArr3[4] = "t0yClXIcFw";
                int nblks2 = i3 >> 2;
                i = i2 | nblks2;
            }
        }
        int nblks3 = i + 1;
        return nblks3 * 32;
    }

    public static C0491Hb A04(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C0491Hb(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (A08(bArrCopyOf)) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b = bArrCopyOf[i];
                bArrCopyOf[i] = bArrCopyOf[i + 1];
                bArrCopyOf[i + 1] = b;
            }
        }
        C0491Hb c0491Hb = new C0491Hb(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C0491Hb c0491Hb2 = new C0491Hb(bArrCopyOf);
            while (c0491Hb2.A01() >= 16) {
                c0491Hb2.A08(2);
                c0491Hb.A0A(c0491Hb2.A04(14), 14);
            }
        }
        c0491Hb.A0B(bArrCopyOf);
        return c0491Hb;
    }

    public static boolean A07(int i) {
        return i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368;
    }

    public static boolean A08(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }
}
