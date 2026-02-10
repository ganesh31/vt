package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.Ww, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0890Ww implements InterfaceC03199p {
    public static byte[] A04;
    public final int A00;
    public final long A01;
    public final Context A02;

    @Nullable
    public final BF<C0868Wa> A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, 127, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, 26, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, 26, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 26, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVEF_8, 11, 11, 22, 11, Ev3Constants.Opcode.CP_GTEQ16, 16, 23, 10, 13, 24, 23, 13, 16, 24, 13, 16, 23, 30, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_GTEQ16, 28, 1, 13, 28, 23, 10, 16, 22, 23, Ev3Constants.Opcode.MOVE32_F, 12, 12, 17, 12, Ev3Constants.Opcode.SELECT32, 23, 16, 13, 10, 31, 16, 10, 23, 31, 10, 23, 16, 25, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVE8_16, 14, 11, 13, Ev3Constants.Opcode.SELECT32, 27, 6, 10, 27, 16, 13, 23, 17, 16, 24, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.STRINGS, 11, 13, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL16, 14, 0, 5, 4, 5, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.RL16, 8, 3, 14, 17, 20, 18, 32, 20, 5, 8, 14, Ev3Constants.Opcode.MOVE8_F, 4, 15, 5, 4, 19, 4, 19, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MOVE16_32, 21, 27, 30, 31, 30, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVE16_32, 19, 24, 12, 10, 2, Ev3Constants.Opcode.RL8, 19, 30, 31, 21, Ev3Constants.Opcode.XOR8, 31, 20, 30, 31, 8, 31, 8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, 6, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NAN, 6, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, 6, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, 6, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, 26, 6, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, 6, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQF, 6, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, 25, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT8, 25, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, 25, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, 25, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, 5, 25, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, 25, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, 25, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, 26, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, 26, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, 26, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, 6, 26, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, 26, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, 26, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, 43, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE32_32, 39, 43, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, 19, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, 39, 9, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, 13, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16};
    }

    public C0890Ww(Context context) {
        this(context, 0);
    }

    public C0890Ww(Context context, int i) {
        this(context, null, i, 5000L);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Deprecated
    public C0890Ww(Context context, @Nullable BF<C0868Wa> bf, int i, long j) {
        this.A02 = context;
        this.A00 = i;
        this.A01 = j;
        this.A03 = bf;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A02(Context context, @Nullable BF<C0868Wa> bf, long j, Handler handler, IG ig, int extensionRendererIndex, ArrayList<InterfaceC0888Wu> arrayList) throws Exception {
        arrayList.add(new C1A(context, Cz.A00, j, bf, false, handler, ig, 50));
        if (extensionRendererIndex == 0) {
            return;
        }
        int size = arrayList.size();
        if (extensionRendererIndex == 2) {
            size--;
        }
        try {
            try {
                Class<?> cls = Class.forName(A00(469, 64, 11));
                Class<?> clazz = Boolean.TYPE;
                Class<?> clazz2 = Long.TYPE;
                Class<?> clazz3 = Integer.TYPE;
                try {
                    arrayList.add(size, (InterfaceC0888Wu) cls.getConstructor(clazz, clazz2, Handler.class, IG.class, clazz3).newInstance(true, Long.valueOf(j), handler, ig, 50));
                    Log.i(A00(0, 23, 97), A00(243, 27, 46));
                } catch (Exception e) {
                    e = e;
                    throw new RuntimeException(A00(WorkQueueKt.MASK, 33, 9), e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A03(Context context, @Nullable BF<C0868Wa> bf, AE[] aeArr, Handler handler, AM am, int i, ArrayList<InterfaceC0888Wu> arrayList) throws Exception {
        int extensionRendererIndex;
        int i2;
        String strA00 = A00(0, 23, 97);
        arrayList.add(new C01141e(context, Cz.A00, bf, false, handler, am, A7.A00(context), aeArr));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            extensionRendererIndex = size + 1;
        } catch (ClassNotFoundException unused) {
            extensionRendererIndex = size;
        } catch (Exception e) {
            e = e;
        }
        try {
            arrayList.add(size, (InterfaceC0888Wu) Class.forName(A00(403, 66, 96)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
            Log.i(strA00, A00(215, 28, 53));
        } catch (ClassNotFoundException unused2) {
        } catch (Exception e2) {
            e = e2;
            throw new RuntimeException(A00(93, 34, 42), e);
        }
        try {
            i2 = extensionRendererIndex + 1;
            try {
                arrayList.add(extensionRendererIndex, (InterfaceC0888Wu) Class.forName(A00(337, 66, 99)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
                Log.i(strA00, A00(187, 28, 73));
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e3) {
                e = e3;
                throw new RuntimeException(A00(59, 34, 45), e);
            }
        } catch (ClassNotFoundException unused4) {
            i2 = extensionRendererIndex;
        } catch (Exception e4) {
            e = e4;
        }
        try {
            try {
                try {
                    arrayList.add(i2, (InterfaceC0888Wu) Class.forName(A00(270, 67, 124)).getConstructor(Handler.class, AM.class, AE[].class).newInstance(handler, am, aeArr));
                    Log.i(strA00, A00(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 27, 69));
                } catch (Exception e5) {
                    e = e5;
                    throw new RuntimeException(A00(23, 36, 110), e);
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (ClassNotFoundException unused5) {
        }
    }

    private final void A04(Context context, DC dc, Looper looper, int i, ArrayList<InterfaceC0888Wu> arrayList) {
        arrayList.add(new C3B(dc, looper));
    }

    private final void A05(Context context, FU fu, Looper looper, int i, ArrayList<InterfaceC0888Wu> arrayList) {
        arrayList.add(new AnonymousClass39(fu, looper));
    }

    private final AE[] A06() {
        return new AE[0];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC03199p
    public final InterfaceC0888Wu[] A4U(Handler handler, IG ig, AM am, FU fu, DC dc, @Nullable BF<C0868Wa> bf) throws Exception {
        BF<C0868Wa> bf2 = bf;
        if (bf2 == null) {
            bf2 = this.A03;
        }
        ArrayList<InterfaceC0888Wu> arrayList = new ArrayList<>();
        A02(this.A02, bf2, this.A01, handler, ig, this.A00, arrayList);
        A03(this.A02, bf2, A06(), handler, am, this.A00, arrayList);
        A05(this.A02, fu, handler.getLooper(), this.A00, arrayList);
        A04(this.A02, dc, handler.getLooper(), this.A00, arrayList);
        return (InterfaceC0888Wu[]) arrayList.toArray(new InterfaceC0888Wu[arrayList.size()]);
    }
}
