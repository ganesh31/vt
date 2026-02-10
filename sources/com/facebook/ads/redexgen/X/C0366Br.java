package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.Br, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0366Br {
    public static byte[] A0h;
    public static String[] A0i = {"IyltKROI0dONAvxCzSFxMMbap986o", "mujPYAYhkPmTBtOccd1mpeNR", "0Po3ACznS97z3RfgrsPeIGcIu3WtX", "Uu0n9DuNw1LDS1xbXky22YF4xgkhplY6", "LMa7o3DPVrMB0USQzYMxMUIDtj36p7Zv", "YQocGDdhEprGCVrh1x2f0Ac7ybbPw1BN", "b3mlxzrKdW1g7zcxBPM3qbO1DSwndDSh", "Ser"};
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public long A0S;
    public long A0T;
    public DrmInitData A0U;
    public C0359Bg A0V;
    public InterfaceC0360Bh A0W;

    @Nullable
    public C0367Bs A0X;
    public String A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public byte[] A0d;
    public byte[] A0e;
    public byte[] A0f;
    public String A0g;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Pair<String, List<byte[]>> A00(C0492Hc c0492Hc) throws C9Y {
        try {
            c0492Hc.A0Z(16);
            long jA0K = c0492Hc.A0K();
            if (jA0K == 1482049860) {
                return new Pair<>(A01(881, 10, 51), null);
            }
            if (jA0K != 826496599) {
                Log.w(A01(283, 17, 0), A01(ErrorMessages.ERROR_NXT_INVALID_GENERATE_COLOR, 51, 45));
                return new Pair<>(A01(944, 15, 101), null);
            }
            byte[] bArr = c0492Hc.A00;
            for (int iA06 = c0492Hc.A06() + 20; iA06 < bArr.length - 4; iA06++) {
                if (bArr[iA06] == 0 && bArr[iA06 + 1] == 0 && bArr[iA06 + 2] == 1 && bArr[iA06 + 3] == 15) {
                    return new Pair<>(A01(934, 10, WorkQueueKt.MASK), Collections.singletonList(Arrays.copyOfRange(bArr, iA06, bArr.length)));
                }
            }
            throw new C9Y(A01(238, 45, 91));
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new C9Y(A01(137, 33, 14));
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0h, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0i;
            if (strArr[2].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A0i[5] = "YLAPK4AntFjLAXIjsqe57SorlZ7T8mVd";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
            i4++;
        }
    }

    public static void A04() {
        A0h = new byte[]{Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_NEQ32, 127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.AND32, 17, 15, 17, 17, 19, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, 18, 12, 22, 18, 16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT8, 23, 9, 27, 6, 19, 17, Ev3Constants.Opcode.JR_GTEQ16, 26, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, 17, 15, 6, 31, 2, 18, 25, 3, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, 16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQF, 16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, 16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, 16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, 21, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_NEQF, 21, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, 16, 16, Ev3Constants.Opcode.JR_NEQF, 5, 16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, 0, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.NOTE_TO_FREQ, 30, 13, 3, Ev3Constants.Opcode.JR_EQ32, 3, 29, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 15, 13, 3, Ev3Constants.Opcode.JR_EQ32, 39, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_F, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ32, 29, 43, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, 39, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_EQ32, 35, 39, 35, 43, 26, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_GTEQF, 18, 30, 23, 14, 3, 18, 20, 3, Ev3Constants.Opcode.MOVE16_16, 14, 5, 24, 16, 5, 3, 20, 5, 4, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR, 20, 25, 16, 5, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTF, 5, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, 11, 5, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, 5, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR, 5, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, 5, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, 10, Ev3Constants.Opcode.SELECT16, 8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTF, 19, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 13, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SYSTEM, 13, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, 13, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT16, 23, 13, Ev3Constants.Opcode.OR32, 43, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT16, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_LT16, 43, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, 22, 13, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, 13, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQF, 4, 31, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, 127, 31, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, 21, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ16, 21, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MEMORY_WRITE, 2, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, 2, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT16, 14, 7, 14, 8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, 2, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 23, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ32, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, Ev3Constants.Opcode.CP_NEQ16, 8, 17, 28, 13, 11, 28, 16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, Ev3Constants.Opcode.SELECT32, 9, Ev3Constants.Opcode.SELECT8, 2, 4, 19, 3, 24, 1, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OR16, 23, 3, 18, 31, 25, Ev3Constants.Opcode.CP_GTEQ16, 19, 23, 21, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, 29, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, 35, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ32, 18, 6, 23, 26, 28, Ev3Constants.Opcode.SELECT8, 30, 3, 22, 20, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, 8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, 10, Ev3Constants.Opcode.JR_GTF, 21, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, 10, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_EQ32, 43, 39, 3, 23, 6, 11, 13, Ev3Constants.Opcode.CP_EQ16, 20, 12, 6, Ev3Constants.Opcode.CP_EQ8, 6, 22, 17, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, 43, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, 5, 14, 7, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, 20, 8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, 22, 9, 4, 5, 15, Ev3Constants.Opcode.CP_EQF, 1, 22, 3, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SYSTEM, 32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, 35, 1, 30, 19, 18, 24, Ev3Constants.Opcode.CP_GTEQ8, 0, 1, 20, Ev3Constants.Opcode.CP_LT32, 27, 4, 9, 8, 2, Ev3Constants.Opcode.JR_TRUE, 21, Ev3Constants.Opcode.JR, 24, 3, 6, 3, 2, 26, 3, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, 28, Ev3Constants.Opcode.CP_GTF, 30, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQF, 29, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, 1, 29, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, 11, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ16, 127, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OR32};
    }

    static {
        A04();
    }

    public C0366Br() {
        this.A0R = -1;
        this.A0J = -1;
        this.A0I = -1;
        this.A0G = -1;
        this.A0H = 0;
        this.A0e = null;
        this.A0P = -1;
        this.A0b = false;
        this.A0D = -1;
        this.A0E = -1;
        this.A0C = -1;
        this.A0K = 1000;
        this.A0L = 200;
        this.A06 = -1.0f;
        this.A07 = -1.0f;
        this.A04 = -1.0f;
        this.A05 = -1.0f;
        this.A02 = -1.0f;
        this.A03 = -1.0f;
        this.A08 = -1.0f;
        this.A09 = -1.0f;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A0B = 1;
        this.A0A = -1;
        this.A0O = 8000;
        this.A0S = 0L;
        this.A0T = 0L;
        this.A0Z = true;
        this.A0g = A01(868, 3, 104);
    }

    public /* synthetic */ C0366Br(WK wk) {
        this();
    }

    public static List<byte[]> A03(byte[] bArr) throws C9Y {
        String strA01 = A01(204, 34, 56);
        try {
            if (bArr[0] == 2) {
                int i = 1;
                int i2 = 0;
                while (bArr[i] == -1) {
                    i2 += 255;
                    i++;
                }
                int i3 = i + 1;
                int i4 = i2 + bArr[i];
                if (A0i[5].charAt(0) != 'Y') {
                    throw new RuntimeException();
                }
                A0i[6] = "t9W1bu55HCX38CTD9AnwpVMfQcluPXu3";
                int i5 = 0;
                while (bArr[i3] == -1) {
                    i5 += 255;
                    i3++;
                }
                int vorbisInfoLength = i3 + 1;
                int i6 = i5 + bArr[i3];
                if (bArr[vorbisInfoLength] == 1) {
                    byte[] bArr2 = new byte[i4];
                    System.arraycopy(bArr, vorbisInfoLength, bArr2, 0, i4);
                    int vorbisInfoLength2 = vorbisInfoLength + i4;
                    if (bArr[vorbisInfoLength2] == 3) {
                        int vorbisInfoLength3 = vorbisInfoLength2 + i6;
                        if (bArr[vorbisInfoLength3] == 5) {
                            byte[] bArr3 = new byte[bArr.length - vorbisInfoLength3];
                            System.arraycopy(bArr, vorbisInfoLength3, bArr3, 0, bArr.length - vorbisInfoLength3);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw new C9Y(strA01);
                    }
                    throw new C9Y(strA01);
                }
                throw new C9Y(strA01);
            }
            throw new C9Y(strA01);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new C9Y(strA01);
        }
    }

    public static boolean A05(C0492Hc c0492Hc) throws C9Y {
        try {
            int iA0C = c0492Hc.A0C();
            if (iA0C == 1) {
                return true;
            }
            if (iA0C != 65534) {
                return false;
            }
            c0492Hc.A0Y(24);
            long jA0L = c0492Hc.A0L();
            long mostSignificantBits = WI.A0s.getMostSignificantBits();
            if (A0i[0].length() != 29) {
                throw new RuntimeException();
            }
            A0i[6] = "mXDtn5ZrlLpOkU84k9DC3Hi3Pcorcpog";
            if (jA0L == mostSignificantBits) {
                if (c0492Hc.A0L() == WI.A0s.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new C9Y(A01(170, 34, 16));
        }
    }

    private byte[] A06() {
        if (this.A06 == -1.0f) {
            return null;
        }
        float f = this.A07;
        if (A0i[6].charAt(11) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0i;
        strArr[2] = "PBvrZHKgmU2uAVRQDCT9n0bIRHOqM";
        strArr[1] = "guZt3O6voa6ads6nTVRQaZ05";
        if (f == -1.0f || this.A04 == -1.0f) {
            return null;
        }
        float f2 = this.A05;
        if (A0i[7].length() != 6) {
            String[] strArr2 = A0i;
            strArr2[2] = "PayVPjYQSmFvrGG0qfp7CT6HXa6Ad";
            strArr2[1] = "9Xa9tASZMquPJJBB3AwdoWSz";
            if (f2 == -1.0f) {
                return null;
            }
        } else if (f2 == -1.0f) {
            return null;
        }
        if (this.A02 == -1.0f || this.A03 == -1.0f || this.A08 == -1.0f || this.A09 == -1.0f || this.A00 == -1.0f || this.A01 == -1.0f) {
            return null;
        }
        byte[] bArr = new byte[25];
        ByteBuffer hdrStaticInfo = ByteBuffer.wrap(bArr);
        hdrStaticInfo.put((byte) 0);
        hdrStaticInfo.putShort((short) ((this.A06 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A07 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A04 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A05 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A02 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A03 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A08 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) ((this.A09 * 50000.0f) + 0.5f));
        hdrStaticInfo.putShort((short) (this.A00 + 0.5f));
        hdrStaticInfo.putShort((short) (this.A01 + 0.5f));
        hdrStaticInfo.putShort((short) this.A0K);
        hdrStaticInfo.putShort((short) this.A0L);
        return bArr;
    }

    public final void A07() {
        C0367Bs c0367Bs = this.A0X;
        if (c0367Bs != null) {
            c0367Bs.A02(this);
        }
    }

    public final void A08() {
        C0367Bs c0367Bs = this.A0X;
        if (c0367Bs != null) {
            c0367Bs.A00();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A09(com.facebook.ads.redexgen.X.BX r30, int r31) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 2160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0366Br.A09(com.facebook.ads.redexgen.X.BX, int):void");
    }
}
