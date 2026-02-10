package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@TargetApi(16)
/* renamed from: com.facebook.ads.redexgen.X.3M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C3M extends AbstractC0397Dh {
    public static byte[] A0d;
    public static String[] A0e = {"el1NIdjJdnQk8rQ7yI3DLJMJGUNGpsaL", "cMnDkAErKs2M6cVzDcwdPqTaRDuVL2G6", "3Ljz1yFix4teFI07gFBJ1ZVJZ4Elk", "rfweshkfyu7YGNu9gmTN5aJbUxr0jD44", "UwDJ5OwzyxxJZbvw2og9SG", "E", "kELoxR7DFwuexd5ZjpenISH", "LMGopoJZLCWwOw1IQPtLBjMdbqq8sxxW"};
    public static final byte[] A0f;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaCodec A06;
    public Format A07;
    public BE<C0868Wa> A08;
    public BE<C0868Wa> A09;
    public C0388Ct A0A;
    public ByteBuffer A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public ByteBuffer[] A0S;
    public ByteBuffer[] A0T;
    public C0344Ap A0U;
    public final MediaCodec.BufferInfo A0V;
    public final C9S A0W;
    public final C0874Wg A0X;
    public final C0874Wg A0Y;

    @Nullable
    public final BF<C0868Wa> A0Z;
    public final Cz A0a;
    public final List<Long> A0b;
    public final boolean A0c;

    public static String A0Z(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0d, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 57;
            if (A0e[5].length() == 20) {
                throw new RuntimeException();
            }
            A0e[0] = "GT4OiQXgMfCUtJ1QRZ1mZZkQ0KPtv7dD";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0j() {
        A0d = new byte[]{Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, 27, 12, 13, Ev3Constants.Opcode.CP_GTEQ16, 23, 22, Ev3Constants.Opcode.CP_GTEQ16, 10, 28, 26, 12, 11, 28, Ev3Constants.Opcode.CP_GTEQ16, 29, 28, 26, 22, 29, 28, 11, Ev3Constants.Opcode.CP_GTEQ16, 24, 15, 24, 16, 21, 24, 27, 21, 28, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.RL16, 11, 0, 16, 23, 30, Ev3Constants.Opcode.CP_GTEQ16, 13, 22, Ev3Constants.Opcode.CP_GTEQ16, 9, 11, 22, 26, 28, 28, 29, Ev3Constants.Opcode.CP_GTEQ16, 14, 16, 13, 17, Ev3Constants.Opcode.CP_GTEQ16, 19, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, 25, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, 24, 30, 27, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, 25, 31, Ev3Constants.Opcode.JR_GT32, 28, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT32, 30, 25, 31, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, 27, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, 28, 24, 28, Ev3Constants.Opcode.JR_GTF, 25, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, 25, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, 30, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, 3, 4, 22, 15, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, 23, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 0, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_LT8, 32, Ev3Constants.Opcode.OR16, 39, 43, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OR32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OR32, 10, 11, 6, 14, Ev3Constants.Opcode.RL8, 0, 11, 10, 12, Ev3Constants.Opcode.MOVEF_16, 10, 1, 11, 10, 29, 10, 29, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_GTF, 32, 29, 28, 11, 10, 22, Ev3Constants.Opcode.CP_GTF, 4, 19, 6, Ev3Constants.Opcode.CP_GTF, 1, 0, 6, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_F, 32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, 14, 12, 25, Ev3Constants.Opcode.JR_EQF, 15, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, 4, 6, 19, Ev3Constants.Opcode.JR_LT16, 5, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, 35, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, 4, 6, 19, Ev3Constants.Opcode.JR_LT16, 24, 14, 8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, 15, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, 15, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ32, 15, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, 15, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, 19, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, 19, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT32, 19, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, 19, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ8, 19, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, 26, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 26, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, 26, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTEQF, 127, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LT32, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LTF, 27, 2, Ev3Constants.Opcode.CP_LTF, 31, 0, 13, 12, 6, Ev3Constants.Opcode.MOVE16_32, 13, 12, 10, 6, 13, 12, 27, Ev3Constants.Opcode.CP_LTF, 8, 31, 10, Ev3Constants.Opcode.MOVE32_16, 39, Ev3Constants.Opcode.CP_LTF, 43, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, 11, 21, Ev3Constants.Opcode.JR_LTEQ16, 25, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQF, 23, Ev3Constants.Opcode.STRINGS, 2, 10, 10, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.XOR32, 11, 0, 9, 6, 6, 13, 4, Ev3Constants.Opcode.CP_LT16, 11, 7, 29, 6, 28, 4, 8, 9, 1, 14, 0, 18, 21, 2, Ev3Constants.Opcode.AND8, 8, 3, 2, 4, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.AND8, 28, 10, 25, 17, 22, Ev3Constants.Opcode.MOVE32_16, 22, 28, Ev3Constants.Opcode.MOVEF_32, 29, 29, 28, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, 1, 20, 9, 19, 22, 3, 20, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, 26, 24, 24, 24, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8};
    }

    public abstract int A1B(Cz cz, BF<C0868Wa> bf, Format format) throws D2;

    public abstract void A1N(C0388Ct c0388Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws D2;

    public abstract boolean A1P(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws C9F;

    static {
        A0j();
        A0f = C0508Hs.A0h(A0Z(59, 76, 99));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C3M(int i, Cz cz, @Nullable BF<C0868Wa> bf, boolean z) {
        super(i);
        HD.A04(C0508Hs.A02 >= 16);
        this.A0a = (Cz) HD.A01(cz);
        this.A0Z = bf;
        this.A0c = z;
        this.A0X = new C0874Wg(0);
        this.A0Y = C0874Wg.A02();
        this.A0W = new C9S();
        this.A0b = new ArrayList();
        this.A0V = new MediaCodec.BufferInfo();
        this.A01 = 0;
        this.A02 = 0;
    }

    private int A0W(String str) {
        if (C0508Hs.A02 <= 25 && A0Z(263, 25, 38).equals(str) && (C0508Hs.A06.startsWith(A0Z(625, 7, 38)) || C0508Hs.A06.startsWith(A0Z(597, 7, 83)) || C0508Hs.A06.startsWith(A0Z(TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR, 7, 97)) || C0508Hs.A06.startsWith(A0Z(618, 7, 48)))) {
            return 2;
        }
        if (C0508Hs.A02 < 24) {
            if (A0Z(338, 22, 120).equals(str) || A0Z(360, 29, 114).equals(str)) {
                if (!A0Z(683, 8, 102).equals(C0508Hs.A03)) {
                    if (!A0Z(691, 12, 53).equals(C0508Hs.A03)) {
                        if (!A0Z(ErrorMessages.ERROR_UNABLE_TO_PLAY_MEDIA, 7, 95).equals(C0508Hs.A03)) {
                            if (A0Z(732, 7, 15).equals(C0508Hs.A03)) {
                                return 1;
                            }
                            return 0;
                        }
                        return 1;
                    }
                    return 1;
                }
                return 1;
            }
            return 0;
        }
        return 0;
    }

    private final long A0X() {
        return 0L;
    }

    public static MediaCodec.CryptoInfo A0Y(C0874Wg c0874Wg, int i) {
        MediaCodec.CryptoInfo cryptoInfoA02 = c0874Wg.A02.A02();
        if (i == 0) {
            return cryptoInfoA02;
        }
        if (cryptoInfoA02.numBytesOfClearData == null) {
            cryptoInfoA02.numBytesOfClearData = new int[1];
        }
        int[] iArr = cryptoInfoA02.numBytesOfClearData;
        int i2 = iArr[0];
        if (A0e[2].length() == 1) {
            throw new RuntimeException();
        }
        String[] strArr = A0e;
        strArr[7] = "NOzrMPRB76F8DdbUb3OPVPb4rTNpEGvY";
        strArr[3] = "IDmZDsJhwqXuUzopfYWLVElAjmr2DtdU";
        iArr[0] = i2 + i;
        return cryptoInfoA02;
    }

    private ByteBuffer A0a(int i) {
        if (C0508Hs.A02 >= 21) {
            return this.A06.getInputBuffer(i);
        }
        ByteBuffer byteBuffer = this.A0S[i];
        String[] strArr = A0e;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[7] = "akmimywpCQzy2zgGqC6e1Zi0HtFx9MqZ";
        strArr2[3] = "4g16x1WFaX1F1Ai56lyJAgpz1Kjl0dDQ";
        return byteBuffer;
    }

    private ByteBuffer A0b(int i) {
        if (C0508Hs.A02 >= 21) {
            return this.A06.getOutputBuffer(i);
        }
        return this.A0T[i];
    }

    private void A0c() {
        if (C0508Hs.A02 < 21) {
            this.A0S = this.A06.getInputBuffers();
            MediaCodec mediaCodec = this.A06;
            if (A0e[5].length() == 20) {
                throw new RuntimeException();
            }
            A0e[2] = "BQUwUvW99pDNY9ExELsrhPAvhUrne6";
            this.A0T = mediaCodec.getOutputBuffers();
        }
    }

    private void A0d() throws C9F {
        if (this.A02 == 2) {
            A1G();
            A1I();
        } else {
            this.A0N = true;
            A1H();
        }
    }

    private void A0e() {
        if (C0508Hs.A02 < 21) {
            this.A0T = this.A06.getOutputBuffers();
        }
    }

    private void A0f() throws C9F {
        MediaFormat outputFormat = this.A06.getOutputFormat();
        if (this.A00 != 0 && outputFormat.getInteger(A0Z(739, 5, 125)) == 32 && outputFormat.getInteger(A0Z(716, 6, 111)) == 32) {
            this.A0O = true;
            return;
        }
        if (this.A0I) {
            outputFormat.setInteger(A0Z(632, 13, 81), 1);
        }
        A1K(this.A06, outputFormat);
    }

    private void A0g() {
        if (C0508Hs.A02 < 21) {
            this.A0S = null;
            this.A0T = null;
        }
    }

    private void A0h() {
        this.A03 = -1;
        this.A0X.A01 = null;
    }

    private void A0i() {
        this.A04 = -1;
        this.A0B = null;
    }

    private void A0k(C0389Cv c0389Cv) throws C9F {
        throw C9F.A01(c0389Cv, A0y());
    }

    private boolean A0l() {
        if (A0Z(147, 6, 111).equals(C0508Hs.A05)) {
            if (!A0Z(139, 4, 123).equals(C0508Hs.A06)) {
                if (A0Z(135, 4, 19).equals(C0508Hs.A06)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        A0d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0142, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014a, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r14.A0G == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        r14.A0K = true;
        r14.A06.queueInputBuffer(r14.A03, 0, 0, 0, 4);
        A0h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0163, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0164, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
    
        throw com.facebook.ads.redexgen.X.C9F.A01(r1, A0y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
        if (r8.A05() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        r14.A0X.A07();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0197, code lost:
    
        if (r14.A01 != 2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0199, code lost:
    
        r14.A01 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x019b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ac, code lost:
    
        if (r8.A05() == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0m() throws android.media.MediaCodec.CryptoException, com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C3M.A0m():boolean");
    }

    private boolean A0n() {
        return this.A04 >= 0;
    }

    private boolean A0o(long j) {
        int size = this.A0b.size();
        for (int i = 0; i < size; i++) {
            if (this.A0b.get(i).longValue() == j) {
                this.A0b.remove(i);
                int i2 = A0e[1].charAt(18);
                if (i2 != 119) {
                    throw new RuntimeException();
                }
                A0e[5] = "GAQPkPxILqrNxqRn";
                return true;
            }
        }
        return false;
    }

    private boolean A0p(long j, long j2) throws C9F {
        boolean processedOutputBuffer;
        int iDequeueOutputBuffer;
        if (!A0n()) {
            if (this.A0F && this.A0K) {
                try {
                    iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
                } catch (IllegalStateException unused) {
                    A0d();
                    if (this.A0N) {
                        A1G();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
            }
            if (iDequeueOutputBuffer >= 0) {
                if (this.A0O) {
                    this.A0O = false;
                    this.A06.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    return true;
                }
                int outputIndex = this.A0V.size;
                if (outputIndex == 0) {
                    int outputIndex2 = this.A0V.flags;
                    if ((outputIndex2 & 4) != 0) {
                        A0d();
                        return false;
                    }
                }
                this.A04 = iDequeueOutputBuffer;
                this.A0B = A0b(iDequeueOutputBuffer);
                ByteBuffer byteBuffer = this.A0B;
                if (byteBuffer != null) {
                    int outputIndex3 = this.A0V.offset;
                    byteBuffer.position(outputIndex3);
                    ByteBuffer byteBuffer2 = this.A0B;
                    int i = this.A0V.offset;
                    int outputIndex4 = this.A0V.size;
                    int i2 = i + outputIndex4;
                    if (A0e[2].length() != 1) {
                        String[] strArr = A0e;
                        strArr[4] = "FaJE2XiArfhYqeNyfkTyaQ";
                        strArr[6] = "HvmGKe0EFE5f200jghUPQNW";
                        byteBuffer2.limit(i2);
                    }
                }
                this.A0P = A0o(this.A0V.presentationTimeUs);
            } else if (A0e[5].length() != 20) {
                A0e[1] = "HT1pBWWLOYy8PEf8scwcSavywhmMK5P3";
                if (iDequeueOutputBuffer == -2) {
                    A0f();
                    String[] strArr2 = A0e;
                    String str = strArr2[4];
                    String str2 = strArr2[6];
                    int length = str.length();
                    int outputIndex5 = str2.length();
                    if (length == outputIndex5) {
                        return true;
                    }
                    A0e[5] = "todLl0dSZi0vPTtgICo1ottwNzErViL";
                    return true;
                }
                if (A0e[0].charAt(8) == 's') {
                    throw new RuntimeException();
                }
                A0e[5] = "4PVEqwR";
                if (iDequeueOutputBuffer == -3) {
                    A0e();
                    return true;
                }
                boolean z = this.A0G;
                if (A0e[0].charAt(8) == 's') {
                    throw new RuntimeException();
                }
                A0e[1] = "oPTnjsm2EBoNSW7B2QwBvulptlCCgQiW";
                if (z && (this.A0M || this.A02 == 2)) {
                    A0d();
                }
                return false;
            }
            throw new RuntimeException();
        }
        if (this.A0F && this.A0K) {
            try {
                processedOutputBuffer = A1P(j, j2, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
            } catch (IllegalStateException unused2) {
                A0d();
                if (this.A0N) {
                    A1G();
                }
                return false;
            }
        } else {
            processedOutputBuffer = A1P(j, j2, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
        }
        if (processedOutputBuffer) {
            A1J(this.A0V.presentationTimeUs);
            boolean processedOutputBuffer2 = (this.A0V.flags & 4) != 0;
            A0i();
            if (!processedOutputBuffer2) {
                return true;
            }
            A0d();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0q(com.facebook.ads.redexgen.X.C0388Ct r7) {
        /*
            java.lang.String r3 = r7.A02
            int r1 = com.facebook.ads.redexgen.X.C0508Hs.A02
            r0 = 17
            if (r1 > r0) goto L28
            r2 = 573(0x23d, float:8.03E-43)
            r1 = 24
            r0 = 80
            java.lang.String r0 = A0Z(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L67
            r2 = 426(0x1aa, float:5.97E-43)
            r1 = 31
            r0 = 24
            java.lang.String r0 = A0Z(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L67
        L28:
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0508Hs.A05
            r2 = 147(0x93, float:2.06E-43)
            r1 = 6
            r0 = 111(0x6f, float:1.56E-43)
            java.lang.String r0 = A0Z(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L69
            java.lang.String r6 = com.facebook.ads.redexgen.X.C0508Hs.A06
            r5 = 143(0x8f, float:2.0E-43)
            r4 = 4
            r3 = 32
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C3M.A0e
            r0 = 5
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 20
            if (r1 == r0) goto L6b
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C3M.A0e
            java.lang.String r1 = "ta8dfTbq5GbSxrQo9R7BCH"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "TLzt7USKw6C8aMs6TrECz9n"
            r0 = 6
            r2[r0] = r1
            java.lang.String r0 = A0Z(r5, r4, r3)
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L69
            boolean r0 = r7.A05
            if (r0 == 0) goto L69
        L67:
            r0 = 1
        L68:
            return r0
        L69:
            r0 = 0
            goto L68
        L6b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C3M.A0q(com.facebook.ads.redexgen.X.Ct):boolean");
    }

    public static boolean A0r(String str) {
        if (C0508Hs.A02 > 23 || !A0Z(548, 25, 41).equals(str)) {
            if (C0508Hs.A02 <= 19) {
                if (!A0Z(ErrorMessages.ERROR_SOUND_NOT_READY, 6, 17).equals(C0508Hs.A03) || (!A0Z(457, 31, 33).equals(str) && !A0Z(488, 38, 4).equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A0s(String str) {
        return C0508Hs.A02 == 21 && A0Z(526, 22, 13).equals(str);
    }

    public static boolean A0t(String str) {
        return C0508Hs.A02 < 18 || (C0508Hs.A02 == 18 && (A0Z(389, 15, 114).equals(str) || A0Z(404, 22, 61).equals(str))) || (C0508Hs.A02 == 19 && C0508Hs.A06.startsWith(A0Z(TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, 7, 3)) && (A0Z(245, 18, 92).equals(str) || A0Z(263, 25, 38).equals(str)));
    }

    public static boolean A0u(String str, Format format) {
        return C0508Hs.A02 < 21 && format.A0P.isEmpty() && A0Z(313, 25, 73).equals(str);
    }

    public static boolean A0v(String str, Format format) {
        return C0508Hs.A02 <= 18 && format.A05 == 1 && A0Z(288, 25, 82).equals(str);
    }

    private boolean A0w(boolean z) throws C9F {
        if (this.A08 == null || (!z && this.A0c)) {
            return false;
        }
        int iA7i = this.A08.A7i();
        if (iA7i != 1) {
            return iA7i != 4;
        }
        BC bcA6f = this.A08.A6f();
        int drmSessionState = A0y();
        throw C9F.A01(bcA6f, drmSessionState);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public void A12() {
        this.A07 = null;
        try {
            A1G();
            try {
                if (this.A08 != null) {
                    this.A0Z.AEA(this.A08);
                }
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    this.A08 = null;
                    this.A09 = null;
                    String[] strArr = A0e;
                    if (strArr[7].charAt(15) == strArr[3].charAt(15)) {
                        throw new RuntimeException();
                    }
                    A0e[0] = "7dwj0KBDIsFyzp5b78UdOB5dCWX1QTuU";
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.A08 != null) {
                    this.A0Z.AEA(this.A08);
                }
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (this.A09 != null && this.A09 != this.A08) {
                        this.A0Z.AEA(this.A09);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public void A13() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public void A14() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public void A15(long j, boolean z) throws C9F {
        this.A0M = false;
        this.A0N = false;
        if (this.A06 != null) {
            A1F();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh
    public void A16(boolean z) throws C9F {
        this.A0U = new C0344Ap();
    }

    public int A1A(MediaCodec mediaCodec, C0388Ct c0388Ct, Format format, Format format2) {
        return 0;
    }

    public final MediaCodec A1C() {
        return this.A06;
    }

    public final C0388Ct A1D() {
        return this.A0A;
    }

    public C0388Ct A1E(Cz cz, Format format, boolean z) throws D2 {
        return cz.A6T(format.A0O, z);
    }

    public void A1F() throws C9F {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        this.A0C = false;
        this.A0O = false;
        if (this.A0H || ((this.A0E && this.A0K) || this.A02 != 0)) {
            A1G();
            A1I();
        } else {
            this.A06.flush();
            this.A0J = false;
        }
        if (this.A0L && this.A07 != null) {
            this.A01 = 1;
        }
    }

    public void A1G() {
        this.A05 = -9223372036854775807L;
        A0h();
        A0i();
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        A0g();
        this.A0A = null;
        this.A0L = false;
        this.A0J = false;
        this.A0D = false;
        this.A0H = false;
        this.A00 = 0;
        this.A0G = false;
        this.A0E = false;
        this.A0I = false;
        this.A0C = false;
        this.A0O = false;
        this.A0K = false;
        this.A01 = 0;
        this.A02 = 0;
        if (this.A06 != null) {
            this.A0U.A01++;
            try {
                this.A06.stop();
                try {
                    this.A06.release();
                    this.A06 = null;
                    BE<C0868Wa> be = this.A08;
                    if (be != null && this.A09 != be) {
                        try {
                            this.A0Z.AEA(be);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.A06 = null;
                    BE<C0868Wa> be2 = this.A08;
                    if (A0e[1].charAt(18) != 'w') {
                        throw new RuntimeException();
                    }
                    A0e[1] = "xSjaYNEZ4qh1ZPx8xTwjTufaVWwElX5P";
                    if (be2 != null && this.A09 != be2) {
                        try {
                            this.A0Z.AEA(be2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.A06.release();
                    this.A06 = null;
                    BE<C0868Wa> be3 = this.A08;
                    if (be3 != null && this.A09 != be3) {
                        try {
                            this.A0Z.AEA(be3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.A06 = null;
                    BE<C0868Wa> be4 = this.A08;
                    if (be4 != null) {
                        BE<C0868Wa> be5 = this.A09;
                        if (A0e[1].charAt(18) != 'w') {
                            throw new RuntimeException();
                        }
                        A0e[0] = "vD6SaWSNQpnT2etBhelIXAl4LKAzAMEb";
                        if (be5 != be4) {
                            try {
                                this.A0Z.AEA(be4);
                            } finally {
                            }
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    public void A1H() throws C9F {
    }

    public final void A1I() throws C9F {
        Format format;
        long j;
        if (this.A06 != null || (format = this.A07) == null) {
            return;
        }
        this.A08 = this.A09;
        String str = format.A0O;
        MediaCrypto mediaCryptoA00 = null;
        String[] strArr = A0e;
        if (strArr[7].charAt(15) == strArr[3].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[7] = "pTVSxclXptnWdkcsOldSnbHbt080oNsP";
        strArr2[3] = "3A2dqVKC7anzB9bdQIqtLGHUlM9PHMrl";
        boolean zA01 = false;
        BE<C0868Wa> be = this.A08;
        if (be != null) {
            C0868Wa c0868Wa = (C0868Wa) be.A75();
            if (c0868Wa == null) {
                if (this.A08.A6f() == null) {
                    return;
                }
            } else {
                mediaCryptoA00 = c0868Wa.A00();
                zA01 = c0868Wa.A01(str);
            }
            if (A0l()) {
                int iA7i = this.A08.A7i();
                if (iA7i != 1) {
                    if (iA7i != 4) {
                        return;
                    }
                } else {
                    throw C9F.A01(this.A08.A6f(), A0y());
                }
            }
        }
        C0388Ct c0388Ct = this.A0A;
        String[] strArr3 = A0e;
        String str2 = strArr3[4];
        String mimeType = strArr3[6];
        if (str2.length() == mimeType.length()) {
            throw new RuntimeException();
        }
        A0e[5] = "oPP6wTkKkwktIyM";
        if (c0388Ct == null) {
            try {
                this.A0A = A1E(this.A0a, this.A07, zA01);
                if (this.A0A == null && zA01) {
                    this.A0A = A1E(this.A0a, this.A07, false);
                    if (this.A0A != null) {
                        String strA0Z = A0Z(227, 18, 86);
                        StringBuilder sb = new StringBuilder();
                        String mimeType2 = A0Z(153, 40, 125);
                        sb.append(mimeType2);
                        sb.append(str);
                        String mimeType3 = A0Z(0, 58, 64);
                        sb.append(mimeType3);
                        String mimeType4 = this.A0A.A02;
                        sb.append(mimeType4);
                        String mimeType5 = A0Z(58, 1, 4);
                        sb.append(mimeType5);
                        String mimeType6 = sb.toString();
                        Log.w(strA0Z, mimeType6);
                    }
                }
            } catch (D2 e) {
                A0k(new C0389Cv(this.A07, e, zA01, -49998));
            }
            if (this.A0A == null) {
                A0k(new C0389Cv(this.A07, (Throwable) null, zA01, -49999));
            }
        }
        if (!A1Q(this.A0A)) {
            return;
        }
        String str3 = this.A0A.A02;
        this.A00 = A0W(str3);
        this.A0D = A0u(str3, this.A07);
        this.A0H = A0t(str3);
        this.A0G = A0q(this.A0A);
        this.A0E = A0r(str3);
        this.A0F = A0s(str3);
        this.A0I = A0v(str3, this.A07);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            StringBuilder sb2 = new StringBuilder();
            String mimeType7 = A0Z(659, 12, 39);
            sb2.append(mimeType7);
            sb2.append(str3);
            String mimeType8 = sb2.toString();
            C0505Hp.A02(mimeType8);
            this.A06 = MediaCodec.createByCodecName(str3);
            C0505Hp.A00();
            String mimeType9 = A0Z(645, 14, 94);
            C0505Hp.A02(mimeType9);
            A1N(this.A0A, this.A06, this.A07, mediaCryptoA00);
            C0505Hp.A00();
            String mimeType10 = A0Z(722, 10, 55);
            C0505Hp.A02(mimeType10);
            this.A06.start();
            C0505Hp.A00();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            A1O(str3, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            A0c();
        } catch (Exception e2) {
            A0k(new C0389Cv(this.A07, e2, zA01, str3));
        }
        if (A7i() == 2) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            String mimeType11 = A0e[5];
            if (mimeType11.length() == 20) {
                throw new RuntimeException();
            }
            A0e[0] = "PmY0JvPcAmgMlvk30PUrAfvygqaUDHom";
            j = jElapsedRealtime3 + 1000;
        } else {
            j = -9223372036854775807L;
        }
        this.A05 = j;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0U.A00++;
    }

    public void A1J(long j) {
    }

    public void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C9F {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A1L(com.facebook.ads.internal.exoplayer2.thirdparty.Format r7) throws com.facebook.ads.redexgen.X.C9F {
        /*
            r6 = this;
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r4 = r6.A07
            r6.A07 = r7
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r2 = r0.A0H
            r1 = 0
            if (r4 != 0) goto L6c
            r0 = r1
        Lc:
            boolean r0 = com.facebook.ads.redexgen.X.C0508Hs.A0g(r2, r0)
            r3 = 1
            r0 = r0 ^ r3
            if (r0 == 0) goto L37
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r0 = r0.A0H
            if (r0 == 0) goto L69
            com.facebook.ads.redexgen.X.BF<com.facebook.ads.redexgen.X.Wa> r2 = r6.A0Z
            if (r2 == 0) goto Lac
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r0 = r0.A0H
            com.facebook.ads.redexgen.X.BE r0 = r2.A2Q(r1, r0)
            r6.A09 = r0
            com.facebook.ads.redexgen.X.BE<com.facebook.ads.redexgen.X.Wa> r1 = r6.A09
            com.facebook.ads.redexgen.X.BE<com.facebook.ads.redexgen.X.Wa> r0 = r6.A08
            if (r1 != r0) goto L37
            com.facebook.ads.redexgen.X.BF<com.facebook.ads.redexgen.X.Wa> r0 = r6.A0Z
            r0.AEA(r1)
        L37:
            r5 = 0
            com.facebook.ads.redexgen.X.BE<com.facebook.ads.redexgen.X.Wa> r1 = r6.A09
            com.facebook.ads.redexgen.X.BE<com.facebook.ads.redexgen.X.Wa> r0 = r6.A08
            if (r1 != r0) goto L9c
            android.media.MediaCodec r2 = r6.A06
            if (r2 == 0) goto L9c
            com.facebook.ads.redexgen.X.Ct r1 = r6.A0A
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            int r1 = r6.A1A(r2, r1, r4, r0)
            if (r1 == 0) goto L9c
            if (r1 == r3) goto L9b
            r0 = 3
            if (r1 != r0) goto L95
            r5 = 1
            r6.A0L = r3
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C3M.A0e
            r0 = 1
            r1 = r1[r0]
            r0 = 18
            char r1 = r1.charAt(r0)
            r0 = 119(0x77, float:1.67E-43)
            if (r1 == r0) goto L6f
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L69:
            r6.A09 = r1
            goto L37
        L6c:
            com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r0 = r4.A0H
            goto Lc
        L6f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C3M.A0e
            java.lang.String r1 = "470Pj9QxuaVscsy8pk25MlpSOfE9YJj"
            r0 = 5
            r2[r0] = r1
            r6.A01 = r3
            int r1 = r6.A00
            r0 = 2
            if (r1 == r0) goto L8f
            if (r1 != r3) goto L93
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            int r1 = r0.A0F
            int r0 = r4.A0F
            if (r1 != r0) goto L93
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r6.A07
            int r1 = r0.A08
            int r0 = r4.A08
            if (r1 != r0) goto L93
        L8f:
            r0 = 1
        L90:
            r6.A0C = r0
            goto L9c
        L93:
            r0 = 0
            goto L90
        L95:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L9b:
            r5 = 1
        L9c:
            if (r5 != 0) goto La4
            boolean r0 = r6.A0J
            if (r0 == 0) goto La5
            r6.A02 = r3
        La4:
            return
        La5:
            r6.A1G()
            r6.A1I()
            goto La4
        Lac:
            r2 = 193(0xc1, float:2.7E-43)
            r1 = 34
            r0 = 51
            java.lang.String r0 = A0Z(r2, r1, r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            int r0 = r6.A0y()
            com.facebook.ads.redexgen.X.9F r0 = com.facebook.ads.redexgen.X.C9F.A01(r1, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C3M.A1L(com.facebook.ads.internal.exoplayer2.thirdparty.Format):void");
    }

    public void A1M(C0874Wg c0874Wg) {
    }

    public void A1O(String str, long j, long j2) {
    }

    public boolean A1Q(C0388Ct c0388Ct) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0888Wu
    public boolean A8h() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0888Wu
    public boolean A8r() {
        return (this.A07 == null || this.A0R || (!A18() && !A0n() && (this.A05 == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.A05))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0888Wu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AEH(long r7, long r9) throws com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C3M.AEH(long, long):void");
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03179n
    public final int AFY(Format format) throws C9F {
        try {
            return A1B(this.A0a, this.A0Z, format);
        } catch (D2 e) {
            throw C9F.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh, com.facebook.ads.redexgen.X.InterfaceC03179n
    public final int AFa() {
        return 8;
    }
}
