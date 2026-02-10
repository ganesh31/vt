package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.onesignal.OneSignalRemoteParams;
import java.util.Arrays;

@TargetApi(16)
/* renamed from: com.facebook.ads.redexgen.X.1A, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1A extends C3M {
    public static boolean A0b;
    public static boolean A0c;
    public static byte[] A0d;
    public static String[] A0e = {"1acRM6Cf6EhxOJODmj0H0eP8VC35ZmTt", "cV9GjlkLQwwiHa", "i1c6IC1hwgIn8DthxqNi0XpoGO8BN4qE", "gFn4mUSFpSKHUauCdH5nTsZh8y8bn5UZ", "9nkQNk0PAkkX03QPU4alH8fTsKo9h28D", "s2uNxYIY6duU338ylAtcR72UhbPyFCsP", "VOm8bC2ft6X0ZlQ", "HWs0n0OHt4vGmZ"};
    public static final int[] A0f;
    public I3 A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public Surface A0N;
    public Surface A0O;
    public I2 A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final int A0T;
    public final long A0U;
    public final Context A0V;
    public final I6 A0W;
    public final IF A0X;
    public final boolean A0Y;
    public final long[] A0Z;
    public final long[] A0a;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Point A02(C0388Ct c0388Ct, Format format) throws D2 {
        boolean z = format.A08 > format.A0F;
        int i = z ? format.A08 : format.A0F;
        int i2 = z ? format.A0F : format.A08;
        float f = i2 / i;
        for (int i3 : A0f) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                return null;
            }
            if (C0508Hs.A02 >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point pointA0E = c0388Ct.A0E(i5, i3);
                if (c0388Ct.A0H(pointA0E.x, pointA0E.y, format.A01)) {
                    return pointA0E;
                }
            } else {
                int iA04 = C0508Hs.A04(i3, 16) * 16;
                int iA042 = C0508Hs.A04(i4, 16) * 16;
                if (iA04 * iA042 <= D4.A00()) {
                    int i6 = z ? iA042 : iA04;
                    if (!z) {
                        iA04 = iA042;
                    }
                    return new Point(i6, iA04);
                }
            }
        }
        return null;
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0d, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0d = new byte[]{10, 13, 11, 10, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, 6, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, 1, Ev3Constants.Opcode.JR_EQ8, 28, 27, 29, 28, Ev3Constants.Opcode.MEMORY_WRITE, 13, 15, 14, 9, Ev3Constants.Opcode.SELECT32, 11, 15, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, 0, 28, 5, 3, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 24, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, 9, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, 43, 20, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ32, 35, 9, 7, 10, 8, 0, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ32, 19, 35, Ev3Constants.Opcode.MOVE8_F, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, 32, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, 43, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ8, 21, 18, 20, 29, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE8_32, 127, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTEQ8, 26, 15, 127, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MEMORY_WRITE, 12, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT8, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, 28, 7, 3, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, 8, 16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, 30, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, 43, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT32, 11, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, 127, 10, 11, 8, 8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, 30, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, 25, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, 28, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, 127, 4, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, 25, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_32, 12, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 35, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, 35, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, 22, 24, 30, 31, 20, 20, 14, 2, 6, 6, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, 35, 43, 127, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ8, 15, 11, 14, 13, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, 12, Ev3Constants.Opcode.OR32, 4, 5, 14, 14, 20, 8, 9, 7, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, 4, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 9, 22, 23, 15, 18, Ev3Constants.Opcode.JR_EQ8, 9, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT32, 19, Ev3Constants.Opcode.JR_LT32, 11, 9, 12, 0, 13, 16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_F, 22, 27, 14, 18, 10, 20, 4, 27, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, 127, 8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, 29, 28, 17, 25, Ev3Constants.Opcode.MOVE32_F, 23, 28, 29, 27, Ev3Constants.Opcode.RL32, 17, 28, 29, 23, Ev3Constants.Opcode.XOR32, 29, 22, 28, 29, 10, 29, 10, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.STRINGS, 30, 8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 26, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT16, 8, 10, 14, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GT16, 0, 8, 8, 0, 11, 2, Ev3Constants.Opcode.RL8, 13, 6, Ev3Constants.Opcode.MOVE8_F, 15, 22, 16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SYSTEM, 8, 5, Ev3Constants.Opcode.MOVE8_32, 32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE16_F, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, 27, 127, 16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.RL16, 20, 5, 20, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE32_32, 3, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, 8, 14, 10, 12, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, 29, 26, 24, 25, Ev3Constants.Opcode.JR_LTEQF, 19, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ16, 25, 16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, 4, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT32, 10, 4, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, 4, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT8, 4, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, 30, 4, 27, 30, 24, Ev3Constants.Opcode.JR_LT16, 12, 28, 30, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.STRINGS, 12, 18, 8, 12, 15, Ev3Constants.Opcode.JR_GTEQ16, 1, 23, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, 13, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ32, 35, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.SELECT16, 15, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, 43, 43, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_LTF, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, 12, 17, Ev3Constants.Opcode.JR_LT32, 12, 27, 23, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, 14, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, 25, Ev3Constants.Opcode.SELECT16, 32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ8, 14, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, 14, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, 9, 29, 28, 7, Ev3Constants.Opcode.CP_LT16, 14, 26, 11, 29, 12, 17, 14, Ev3Constants.Opcode.CP_NEQF, 28, 17, 10, 10, 17, 19, 11, 26, 7, 24, Ev3Constants.Opcode.CP_LT16, 4, 13, 14, 28, 32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, 17, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GT32, 30, 31, 24, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, 10, 3, 31, 24, 9, 30, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, 127, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, 1, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, 1, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND8, 18, 31, 22, Ev3Constants.Opcode.MEMORY_WRITE, 27, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, 
        Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, 11, 13, 13, 16, 1, 8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR, 24, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_8, 32, 19, 31, 6, Ev3Constants.Opcode.CP_NEQF, 23, 16, 14, 11, 10, Ev3Constants.Opcode.CP_NEQF, 13, 23, 4, 27, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LT32, 18, 21, 31, 23, 16, 29, 9, 15, 35, 26, Ev3Constants.Opcode.CP_EQF, 13, 14, 13, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, 29, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, 27, 6, 29, 8, 29, 0, 6, 7, Ev3Constants.Opcode.CP_LT8, 13, 12, 14, 27, 12, 12, 26, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTF, 12, 13, 22, 22, 29, 20, 29, 28, Ev3Constants.Opcode.CP_LTEQ16, 8, 20, 25, 1, 26, 25, 27, 19, 29, 14, 25, 5, 14, 14, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 39, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_EQ32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, 0, 31, 18, 19, 25, Ev3Constants.Opcode.CP_GTEQ16, 30, 19, 0, 21, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, 127, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, 29, Ev3Constants.Opcode.CP_GT32, 31, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ32, 28, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, 0, 28, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, 10, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.OR16, 43, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.JR_GT32, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVEF_16, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR32, 15, 23, 23, 28, 11, 39, 30, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NAN};
    }

    static {
        A0D();
        A0f = new int[]{1920, 1600, OneSignalRemoteParams.DEFAULT_INDIRECT_ATTRIBUTION_WINDOW, 1280, 960, 854, 640, 540, 480};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C1A(Context context, Cz cz, long j, @Nullable BF<C0868Wa> bf, boolean z, @Nullable Handler handler, @Nullable IG ig, int i) {
        super(2, cz, bf, z);
        this.A0U = j;
        this.A0T = i;
        this.A0V = context.getApplicationContext();
        this.A0W = new I6(this.A0V);
        this.A0X = new IF(handler, ig);
        this.A0Y = A0M();
        this.A0Z = new long[10];
        this.A0a = new long[10];
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0J = -9223372036854775807L;
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0F = 1;
        A07();
    }

    public static int A00(C0388Ct c0388Ct, Format format) {
        if (format.A09 != -1) {
            int i = 0;
            int i2 = format.A0P.size();
            for (int initializationDataCount = 0; initializationDataCount < i2; initializationDataCount++) {
                int totalInitializationDataSize = format.A0P.get(initializationDataCount).length;
                i += totalInitializationDataSize;
            }
            int i3 = format.A09;
            int initializationDataCount2 = A0e[4].charAt(25);
            if (initializationDataCount2 == 101) {
                throw new RuntimeException();
            }
            A0e[5] = "PFjSJxahL7zuosjl0ltO07DmFDIUFrxC";
            return i3 + i;
        }
        return A01(c0388Ct, format.A0O, format.A0F, format.A08);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        if (r9.A05 != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A01(com.facebook.ads.redexgen.X.C0388Ct r9, java.lang.String r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A01(com.facebook.ads.redexgen.X.Ct, java.lang.String, int, int):int");
    }

    @SuppressLint({"InlinedApi"})
    private final MediaFormat A03(Format format, I2 i2, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A05(1094, 4, 120), format.A0O);
        mediaFormat.setInteger(A05(1359, 5, 19), format.A0F);
        mediaFormat.setInteger(A05(971, 6, 26), format.A08);
        D5.A06(mediaFormat, format.A0P);
        D5.A03(mediaFormat, A05(954, 10, 18), format.A01);
        D5.A04(mediaFormat, A05(1180, 16, 48), format.A0B);
        D5.A02(mediaFormat, format.A0J);
        mediaFormat.setInteger(A05(1079, 9, 25), i2.A02);
        mediaFormat.setInteger(A05(1055, 10, 13), i2.A00);
        D5.A04(mediaFormat, A05(1065, 14, 39), i2.A01);
        if (C0508Hs.A02 >= 23) {
            mediaFormat.setInteger(A05(1153, 8, 122), 0);
        }
        if (z) {
            String strA05 = A05(875, 8, 49);
            if (A0e[5].charAt(18) != 't') {
                throw new RuntimeException();
            }
            A0e[5] = "LIFMuRLmQz6XdmDBeptCblAg9hMw0FnF";
            mediaFormat.setInteger(strA05, 0);
        }
        if (i != 0) {
            A0K(mediaFormat, i);
        }
        return mediaFormat;
    }

    private final I2 A04(C0388Ct c0388Ct, Format format, Format[] formatArr) throws D2 {
        int iMax = format.A0F;
        int iMax2 = format.A08;
        int iA00 = A00(c0388Ct, format);
        int maxHeight = formatArr.length;
        if (maxHeight == 1) {
            return new I2(iMax, iMax2, iA00);
        }
        boolean z = false;
        for (Format format2 : formatArr) {
            if (A0V(c0388Ct.A03, format, format2)) {
                z |= format2.A0F == -1 || format2.A08 == -1;
                iMax = Math.max(iMax, format2.A0F);
                iMax2 = Math.max(iMax2, format2.A08);
                iA00 = Math.max(iA00, A00(c0388Ct, format2));
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(A05(683, 43, 125));
            sb.append(iMax);
            String strA05 = A05(1379, 1, 98);
            sb.append(strA05);
            sb.append(iMax2);
            String string = sb.toString();
            String strA052 = A05(522, 23, 33);
            Log.w(strA052, string);
            Point pointA02 = A02(c0388Ct, format);
            if (pointA02 != null) {
                iMax = Math.max(iMax, pointA02.x);
                iMax2 = Math.max(iMax2, pointA02.y);
                iA00 = Math.max(iA00, A01(c0388Ct, format.A0O, iMax, iMax2));
                Log.w(strA052, A05(164, 34, 75) + iMax + strA05 + iMax2);
            }
        }
        return new I2(iMax, iMax2, iA00);
    }

    private void A06() {
        MediaCodec mediaCodecA1C;
        this.A0R = false;
        if (C0508Hs.A02 >= 23 && this.A0S && (mediaCodecA1C = A1C()) != null) {
            this.A00 = new I3(this, mediaCodecA1C);
        }
    }

    private void A07() {
        this.A0E = -1;
        this.A0C = -1;
        this.A03 = -1.0f;
        this.A0D = -1;
    }

    private void A08() {
        if (this.A09 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long now = this.A0H;
            long elapsedMs = jElapsedRealtime - now;
            this.A0X.A02(this.A09, elapsedMs);
            this.A09 = 0;
            this.A0H = jElapsedRealtime;
        }
    }

    private void A09() {
        if (this.A08 == -1 && this.A06 == -1) {
            return;
        }
        if (this.A0E != this.A08 || this.A0C != this.A06 || this.A0D != this.A07 || this.A03 != this.A01) {
            this.A0X.A01(this.A08, this.A06, this.A07, this.A01);
            this.A0E = this.A08;
            this.A0C = this.A06;
            this.A0D = this.A07;
            this.A03 = this.A01;
        }
    }

    private void A0A() {
        if (this.A0R) {
            this.A0X.A03(this.A0O);
        }
    }

    private void A0B() {
        if (this.A0E == -1) {
            int i = this.A0C;
            String[] strArr = A0e;
            if (strArr[0].charAt(20) != strArr[2].charAt(20)) {
                throw new RuntimeException();
            }
            A0e[6] = "GSr0Qxmd2Qhu1M0N5tyB3p9H4Vler7W";
            if (i == -1) {
                return;
            }
        }
        this.A0X.A01(this.A0E, this.A0C, this.A0D, this.A03);
    }

    private void A0C() {
        long jElapsedRealtime;
        if (this.A0U > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() + this.A0U;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.A0J = jElapsedRealtime;
    }

    private final void A0E(int i) {
        super.A0U.A02 += i;
        this.A09 += i;
        this.A05 += i;
        super.A0U.A05 = Math.max(this.A05, super.A0U.A05);
        if (this.A09 >= this.A0T) {
            A08();
        }
    }

    private final void A0F(MediaCodec mediaCodec, int i, long j) {
        C0505Hp.A02(A05(930, 15, 93));
        mediaCodec.releaseOutputBuffer(i, false);
        C0505Hp.A00();
        A0E(1);
    }

    private final void A0G(MediaCodec mediaCodec, int i, long j) {
        A09();
        C0505Hp.A02(A05(1161, 19, 109));
        mediaCodec.releaseOutputBuffer(i, true);
        C0505Hp.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        super.A0U.A06++;
        this.A05 = 0;
        A1R();
    }

    private final void A0H(MediaCodec mediaCodec, int i, long j) {
        C0505Hp.A02(A05(1211, 15, 68));
        mediaCodec.releaseOutputBuffer(i, false);
        C0505Hp.A00();
        super.A0U.A08++;
    }

    @TargetApi(21)
    private final void A0I(MediaCodec mediaCodec, int i, long j, long j2) {
        A09();
        C0505Hp.A02(A05(1161, 19, 109));
        mediaCodec.releaseOutputBuffer(i, j2);
        C0505Hp.A00();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
        super.A0U.A06++;
        this.A05 = 0;
        A1R();
    }

    @TargetApi(23)
    public static void A0J(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    public static void A0K(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled(A05(1241, 17, 33), true);
        mediaFormat.setInteger(A05(859, 16, 122), i);
    }

    private void A0L(Surface surface) throws C9F {
        if (surface == null) {
            if (this.A0N != null) {
                surface = this.A0N;
            } else {
                C0388Ct c0388CtA1D = A1D();
                if (c0388CtA1D != null && A0T(c0388CtA1D)) {
                    this.A0N = DummySurface.A01(this.A0V, c0388CtA1D.A05);
                    surface = this.A0N;
                }
            }
        }
        if (this.A0O != surface) {
            this.A0O = surface;
            if (A0e[3].charAt(22) != 'Z') {
                throw new RuntimeException();
            }
            A0e[5] = "451d0u4cD9rJ2w2guGtx9AsvugCig8Nc";
            int iA7i = A7i();
            if (iA7i == 1 || iA7i == 2) {
                MediaCodec mediaCodecA1C = A1C();
                if (C0508Hs.A02 >= 23 && mediaCodecA1C != null && surface != null && !this.A0Q) {
                    A0J(mediaCodecA1C, surface);
                } else {
                    A1G();
                    A1I();
                }
            }
            if (surface != null && surface != this.A0N) {
                A0B();
                A06();
                if (iA7i == 2) {
                    A0C();
                    return;
                }
                return;
            }
            A07();
            if (A0e[5].charAt(18) != 't') {
                A06();
                return;
            } else {
                A0e[3] = "pSIGciD2qJewSpKsBqH446Zc9mkVUpAR";
                A06();
                return;
            }
        }
        if (surface != null) {
            Surface surface2 = this.A0N;
            String[] strArr = A0e;
            if (strArr[1].length() == strArr[7].length()) {
                String[] strArr2 = A0e;
                strArr2[1] = "4gXhdQ7K18codO";
                strArr2[7] = "dCZzuzcRJjaMd3";
                if (surface == surface2) {
                    return;
                }
            } else if (surface == surface2) {
                return;
            }
            A0B();
            A0A();
        }
    }

    public static boolean A0M() {
        if (C0508Hs.A02 <= 22) {
            if (A05(948, 6, 53).equals(C0508Hs.A03)) {
                if (A05(545, 6, 101).equals(C0508Hs.A05)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean A0N(long j) {
        return j < -30000;
    }

    public static boolean A0O(long j) {
        return j < -500000;
    }

    private final boolean A0P(long j, long j2) {
        return A0O(j);
    }

    private final boolean A0Q(long j, long j2) {
        return A0N(j);
    }

    private final boolean A0R(long j, long j2) {
        return A0N(j) && j2 > 100000;
    }

    private final boolean A0S(MediaCodec mediaCodec, int i, long j, long j2) throws C9F {
        int iA0z = A0z(j2);
        if (iA0z == 0) {
            return false;
        }
        C0344Ap c0344Ap = super.A0U;
        int droppedSourceBufferCount = c0344Ap.A03;
        c0344Ap.A03 = droppedSourceBufferCount + 1;
        int droppedSourceBufferCount2 = this.A04;
        A0E(droppedSourceBufferCount2 + iA0z);
        A1F();
        return true;
    }

    private boolean A0T(C0388Ct c0388Ct) {
        return C0508Hs.A02 >= 23 && !this.A0S && !A0U(c0388Ct.A02) && (!c0388Ct.A05 || DummySurface.A05(this.A0V));
    }

    /* JADX WARN: Removed duplicated region for block: B:368:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0947 A[Catch: all -> 0x094f, TryCatch #0 {, blocks: (B:9:0x001b, B:11:0x001f, B:12:0x0026, B:370:0x0909, B:373:0x090f, B:389:0x0949, B:388:0x0947, B:385:0x0936, B:376:0x091b, B:372:0x090d, B:14:0x002b, B:17:0x003e, B:20:0x0052, B:23:0x0066, B:26:0x0079, B:29:0x008c, B:32:0x00a0, B:35:0x00b4, B:38:0x00c7, B:41:0x00db, B:44:0x00ee, B:47:0x0101, B:50:0x0114, B:53:0x0126, B:56:0x0139, B:59:0x014d, B:62:0x0160, B:65:0x0174, B:68:0x0188, B:71:0x019b, B:74:0x01ad, B:77:0x01c1, B:80:0x01d5, B:83:0x01e9, B:86:0x01fd, B:89:0x0211, B:92:0x0225, B:95:0x0239, B:98:0x024d, B:101:0x0261, B:104:0x0275, B:107:0x0289, B:110:0x029c, B:113:0x02b0, B:116:0x02c4, B:119:0x02d7, B:122:0x02ea, B:125:0x02fd, B:128:0x0310, B:131:0x0323, B:134:0x0336, B:137:0x0349, B:140:0x035b, B:143:0x036e, B:146:0x0381, B:149:0x0394, B:152:0x03a7, B:155:0x03ba, B:158:0x03cc, B:161:0x03df, B:164:0x03f1, B:167:0x0405, B:170:0x0419, B:173:0x042c, B:176:0x043f, B:179:0x0452, B:182:0x0465, B:185:0x0478, B:188:0x048b, B:191:0x049d, B:194:0x04ae, B:197:0x04bf, B:200:0x04d2, B:203:0x04e5, B:206:0x04f7, B:209:0x050a, B:212:0x051d, B:215:0x0530, B:218:0x0543, B:221:0x0556, B:224:0x0569, B:227:0x057c, B:230:0x058f, B:233:0x05a1, B:236:0x05b4, B:239:0x05c7, B:242:0x05da, B:245:0x05ed, B:248:0x0601, B:251:0x0615, B:254:0x0628, B:257:0x063c, B:260:0x0650, B:263:0x0664, B:266:0x0678, B:269:0x068c, B:272:0x06a0, B:275:0x06b3, B:278:0x06c6, B:281:0x06da, B:284:0x06ec, B:287:0x0700, B:290:0x0713, B:293:0x0727, B:296:0x073b, B:299:0x074d, B:302:0x0760, B:305:0x0774, B:308:0x0787, B:311:0x079b, B:314:0x07af, B:317:0x07c3, B:320:0x07d7, B:323:0x07eb, B:326:0x07ff, B:329:0x0813, B:332:0x0826, B:335:0x0839, B:338:0x084c, B:341:0x085f, B:344:0x0872, B:347:0x0885, B:350:0x0897, B:353:0x08a9, B:356:0x08bc, B:359:0x08ce, B:362:0x08e1, B:365:0x08f4, B:390:0x094b), top: B:396:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean A0U(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 3100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A0U(java.lang.String):boolean");
    }

    public static boolean A0V(boolean z, Format format, Format format2) {
        return format.A0O.equals(format2.A0O) && format.A0B == format2.A0B && (z || (format.A0F == format2.A0F && format.A08 == format2.A08)) && C0508Hs.A0g(format.A0J, format2.A0J);
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A12() {
        this.A08 = -1;
        this.A06 = -1;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A0M = -9223372036854775807L;
        this.A0K = -9223372036854775807L;
        this.A0A = 0;
        A07();
        A06();
        this.A0W.A08();
        this.A00 = null;
        this.A0S = false;
        try {
            super.A12();
        } finally {
            super.A0U.A00();
            this.A0X.A05(super.A0U);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A13() {
        super.A13();
        this.A09 = 0;
        this.A0H = SystemClock.elapsedRealtime();
        this.A0L = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A14() {
        this.A0J = -9223372036854775807L;
        A08();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A15(long j, boolean z) throws C9F {
        super.A15(j, z);
        A06();
        this.A0I = -9223372036854775807L;
        this.A05 = 0;
        this.A0K = -9223372036854775807L;
        int i = this.A0A;
        if (i != 0) {
            this.A0M = this.A0Z[i - 1];
            this.A0A = 0;
        }
        if (z) {
            A0C();
        } else {
            this.A0J = -9223372036854775807L;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A16(boolean z) throws C9F {
        super.A16(z);
        this.A0G = A11().A00;
        this.A0S = this.A0G != 0;
        this.A0X.A06(super.A0U);
        this.A0W.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A17(Format[] formatArr, long j) throws C9F {
        if (this.A0M == -9223372036854775807L) {
            this.A0M = j;
        } else {
            int i = this.A0A;
            if (i == this.A0Z.length) {
                Log.w(A05(522, 23, 33), A05(776, 45, 2) + this.A0Z[this.A0A - 1]);
            } else {
                int i2 = i + 1;
                String[] strArr = A0e;
                if (strArr[1].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0e[4] = "ShVF99lXvOUYr05H2Tvsc9mrs3vvqIZt";
                this.A0A = i2;
            }
            long[] jArr = this.A0Z;
            int i3 = this.A0A;
            jArr[i3 - 1] = j;
            this.A0a[i3 - 1] = this.A0K;
        }
        super.A17(formatArr, j);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1A(MediaCodec mediaCodec, C0388Ct c0388Ct, Format format, Format format2) {
        if (A0V(c0388Ct.A03, format, format2) && format2.A0F <= this.A0P.A02 && format2.A08 <= this.A0P.A00 && A00(c0388Ct, format2) <= this.A0P.A01) {
            if (format.A0K(format2)) {
                return 1;
            }
            return 3;
        }
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A1B(com.facebook.ads.redexgen.X.Cz r10, com.facebook.ads.redexgen.X.BF<com.facebook.ads.redexgen.X.C0868Wa> r11, com.facebook.ads.internal.exoplayer2.thirdparty.Format r12) throws com.facebook.ads.redexgen.X.D2 {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A1B(com.facebook.ads.redexgen.X.Cz, com.facebook.ads.redexgen.X.BF, com.facebook.ads.internal.exoplayer2.thirdparty.Format):int");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1F() throws C9F {
        super.A1F();
        this.A04 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1G() {
        try {
            super.A1G();
            this.A04 = 0;
            Surface surface = this.A0N;
            if (surface != null) {
                Surface surface2 = this.A0O;
                String[] strArr = A0e;
                if (strArr[1].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0e[5] = "XHzJ2HWKwUKgXdkRP5t1s0JJnuLP0pfM";
                if (surface2 == surface) {
                    this.A0O = null;
                }
                this.A0N.release();
                this.A0N = null;
            }
        } catch (Throwable th) {
            this.A04 = 0;
            Surface surface3 = this.A0N;
            if (surface3 != null) {
                if (this.A0O == surface3) {
                    this.A0O = null;
                }
                this.A0N.release();
                this.A0N = null;
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1J(long j) {
        this.A04--;
        while (true) {
            int i = this.A0A;
            if (i == 0) {
                return;
            }
            long j2 = this.A0a[0];
            if (A0e[4].charAt(25) == 'e') {
                throw new RuntimeException();
            }
            A0e[6] = "welnO5ckQSDvaPJP3GxM6gJ3";
            if (j >= j2) {
                long[] jArr = this.A0Z;
                this.A0M = jArr[0];
                this.A0A = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.A0A);
                long[] jArr2 = this.A0a;
                System.arraycopy(jArr2, 1, jArr2, 0, this.A0A);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1K(android.media.MediaCodec r9, android.media.MediaFormat r10) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A1K(android.media.MediaCodec, android.media.MediaFormat):void");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1L(Format format) throws C9F {
        super.A1L(format);
        this.A0X.A04(format);
        this.A02 = format.A02;
        this.A0B = format.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    @CallSuper
    public final void A1M(C0874Wg c0874Wg) {
        this.A04++;
        this.A0K = Math.max(c0874Wg.A00, this.A0K);
        if (C0508Hs.A02 < 23 && this.A0S) {
            A1R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1N(C0388Ct c0388Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws D2 {
        this.A0P = A04(c0388Ct, format, A19());
        MediaFormat mediaFormatA03 = A03(format, this.A0P, this.A0Y, this.A0G);
        if (this.A0O == null) {
            HD.A04(A0T(c0388Ct));
            if (this.A0N == null) {
                this.A0N = DummySurface.A01(this.A0V, c0388Ct.A05);
            }
            this.A0O = this.A0N;
        }
        mediaCodec.configure(mediaFormatA03, this.A0O, mediaCrypto, 0);
        if (C0508Hs.A02 >= 23 && this.A0S) {
            this.A00 = new I3(this, mediaCodec);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1O(String str, long j, long j2) {
        this.A0X.A07(str, j, j2);
        this.A0Q = A0U(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (A0R(r8, r19 - r4) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r9 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        if (r9 != false) goto L45;
     */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A1P(long r32, long r34, android.media.MediaCodec r36, java.nio.ByteBuffer r37, int r38, int r39, long r40, boolean r42) throws java.lang.InterruptedException, com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A1P(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean):boolean");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final boolean A1Q(C0388Ct c0388Ct) {
        return this.A0O != null || A0T(c0388Ct);
    }

    public final void A1R() {
        if (!this.A0R) {
            this.A0R = true;
            this.A0X.A03(this.A0O);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh, com.facebook.ads.redexgen.X.InterfaceC03149k
    public final void A8C(int i, Object obj) throws C9F {
        if (i == 1) {
            A0L((Surface) obj);
            return;
        }
        if (i == 4) {
            this.A0F = ((Integer) obj).intValue();
            MediaCodec mediaCodecA1C = A1C();
            if (mediaCodecA1C == null) {
                return;
            }
            int i2 = this.A0F;
            if (A0e[6].length() == 11) {
                throw new RuntimeException();
            }
            A0e[4] = "ynW9njiEKJeSgaNYH6SlaayD7qz19oDR";
            mediaCodecA1C.setVideoScalingMode(i2);
            return;
        }
        super.A8C(i, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r9.A0S == false) goto L20;
     */
    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC0888Wu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A8r() {
        /*
            r9 = this;
            boolean r0 = super.A8r()
            r8 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L3f
            boolean r0 = r9.A0R
            if (r0 != 0) goto L36
            android.view.Surface r1 = r9.A0N
            if (r1 == 0) goto L18
            android.view.Surface r0 = r9.A0O
            if (r0 == r1) goto L36
        L18:
            android.media.MediaCodec r3 = r9.A1C()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C1A.A0e
            r0 = 6
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 11
            if (r1 == r0) goto L39
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1A.A0e
            java.lang.String r1 = "3hQTJaHLIy4JZfUSwiFMMfqMh"
            r0 = 6
            r2[r0] = r1
            if (r3 == 0) goto L36
            boolean r0 = r9.A0S
            if (r0 == 0) goto L3f
        L36:
            r9.A0J = r5
            return r8
        L39:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L3f:
            long r1 = r9.A0J
            r7 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L47
            return r7
        L47:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r1 = r9.A0J
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L52
            return r8
        L52:
            r9.A0J = r5
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1A.A8r():boolean");
    }
}
