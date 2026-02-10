package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01643d {
    public static byte[] A02;
    public static String[] A03 = {"IVmNZ4K5ijrEy03SUyZllrwYfGsSidsw", "uaVeZCSsPKZMiFLhWQ93bkOuh7Bkr", "fj8UDgC4HzdO2kuBNBPUB7GtanmKKm25", "SYZpn4btE2JdKC0jqJVDdFV7Ab7Ex928", "9XKyAy0QwW2RAbyuAC0HJ7gQU9o6NjRH", "LWQKQsADjd8kwxodkBq3bJfZv3R2tuNQ", "ttD9SROXIamLqNqjpH0jHeP07ZacbL3Q", "0sQtHWJTsFmoyuVwvJXQHcjInEg1c"};
    public static final C3Z A04;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int A00 = -1;
    public final AccessibilityNodeInfo A01;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.MOVE32_F, 32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, 0, 12, 13, 23, 6, 13, 23, 39, 6, 16, 0, 17, 10, 19, 23, 10, 12, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, 29, 20, 24, 14, 8, 26, 25, 23, 30, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVEF_16, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, 7, 28, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, 6, 28, 22, 13, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, 23, 13, 29, 6, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, 28, 6, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, 31, 14, 19, 31, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_F, 13, 32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR16, 35, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, 127, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, 127, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_32, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_F, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, 25, 27, 12, 17, 23, 22, 7, 27, 20, 17, 27, 19, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT16, 127, Ev3Constants.Opcode.MEMORY_WRITE, 8, 10, 29, 0, 6, 7, 22, 15, 6, 10, 28, 26, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, 21, 23, 0, 29, 27, 26, 11, 4, 6, 17, 2, 29, 27, 1, 7, 11, 21, 0, 11, 25, 27, 2, 17, 25, 17, 26, 0, 11, 19, 6, 21, 26, 1, 24, 21, 6, 29, 0, 13, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_8, 14, 12, 27, 6, 0, 1, 16, 28, 12, 29, 0, 3, 3, 16, 13, 14, 12, 4, 24, 14, 29, 11, 4, 6, 17, 12, 10, 11, 26, 22, 6, 23, 10, 9, 9, 26, 3, 10, 23, 18, 4, 23, 1, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, 24, 26, 13, 16, 22, 23, 6, 12, 23, 18, 23, 22, 14, 23, Ev3Constants.Opcode.CP_LTEQF};
    }

    static {
        A09();
        if (Build.VERSION.SDK_INT >= 24) {
            A04 = new C0P() { // from class: com.facebook.ads.redexgen.X.05
            };
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            A04 = new C0P();
            return;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            A04 = new C0Z();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            A04 = new C00860b();
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            A04 = new C01151f();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            A04 = new C3Y();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            A04 = new EF();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A04 = new C0931Yl();
        } else {
            A04 = new C3Z();
        }
    }

    public C01643d(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.A01 = accessibilityNodeInfo;
    }

    private final int A00() {
        return this.A01.getActions();
    }

    public static C01643d A01(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C01643d(accessibilityNodeInfo);
    }

    private final CharSequence A02() {
        return this.A01.getClassName();
    }

    private final CharSequence A03() {
        return this.A01.getContentDescription();
    }

    private final CharSequence A04() {
        return this.A01.getPackageName();
    }

    private final CharSequence A05() {
        return this.A01.getText();
    }

    private final String A06() {
        return A04.A02(this.A01);
    }

    public static String A07(int i) {
        if (i == 1) {
            return A08(367, 12, 50);
        }
        if (i != 2) {
            switch (i) {
                case 4:
                    return A08(577, 13, 24);
                case 8:
                    return A08(312, 22, 9);
                case 16:
                    return A08(334, 12, 35);
                case 32:
                    return A08(379, 17, 5);
                case 64:
                    return A08(236, 26, 27);
                case 128:
                    String[] strArr = A03;
                    if (strArr[2].charAt(30) == strArr[6].charAt(30)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A03;
                    strArr2[0] = "Wsn1vJkw9zMZ1dCIcpdhA48NRIlsHibC";
                    strArr2[3] = "yyZsxnBpb3hGEtLyBJQzoNk7OwP5So5E";
                    return A08(262, 32, 87);
                case 256:
                    return A08(396, 35, 96);
                case 512:
                    return A08(467, 39, 47);
                case 1024:
                    return A08(431, 24, 116);
                case 2048:
                    return A08(506, 28, 23);
                case 4096:
                    return A08(556, 21, 62);
                case 8192:
                    return A08(534, 22, 52);
                case 16384:
                    return A08(346, 11, WorkQueueKt.MASK);
                case 32768:
                    return A08(455, 12, 24);
                case 65536:
                    return A08(357, 10, 81);
                case 131072:
                    return A08(590, 20, 14);
                default:
                    return A08(TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 14, 34);
            }
        }
        return A08(294, 18, 26);
    }

    private final void A0A(Rect rect) {
        this.A01.getBoundsInParent(rect);
    }

    private final void A0B(Rect rect) {
        this.A01.getBoundsInScreen(rect);
    }

    private final boolean A0C() {
        return this.A01.isCheckable();
    }

    private final boolean A0D() {
        return this.A01.isChecked();
    }

    private final boolean A0E() {
        return this.A01.isClickable();
    }

    private final boolean A0F() {
        return this.A01.isEnabled();
    }

    private final boolean A0G() {
        return this.A01.isFocusable();
    }

    private final boolean A0H() {
        return this.A01.isFocused();
    }

    private final boolean A0I() {
        return this.A01.isLongClickable();
    }

    private final boolean A0J() {
        return this.A01.isPassword();
    }

    private final boolean A0K() {
        return this.A01.isScrollable();
    }

    private final boolean A0L() {
        return this.A01.isSelected();
    }

    public final AccessibilityNodeInfo A0M() {
        return this.A01;
    }

    public final void A0N(int i) {
        this.A01.addAction(i);
    }

    public final void A0O(CharSequence charSequence) {
        this.A01.setClassName(charSequence);
    }

    public final void A0P(Object obj) {
        A04.A03(this.A01, ((C01613a) obj).A00);
    }

    public final void A0Q(Object obj) {
        A04.A04(this.A01, ((C01623b) obj).A00);
    }

    public final void A0R(boolean z) {
        this.A01.setScrollable(z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C01643d c01643d = (C01643d) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A01;
        if (accessibilityNodeInfo == null) {
            if (c01643d.A01 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c01643d.A01)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.A01;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        A0A(rect);
        sb.append(A08(5, 18, 117) + rect);
        A0B(rect);
        sb.append(A08(23, 18, 107) + rect);
        sb.append(A08(165, 15, 100));
        sb.append(A04());
        sb.append(A08(65, 13, 123));
        sb.append(A02());
        sb.append(A08(218, 8, 16));
        sb.append(A05());
        sb.append(A08(91, 22, 24));
        sb.append(A03());
        sb.append(A08(226, 10, 63));
        sb.append(A06());
        sb.append(A08(41, 13, 116));
        sb.append(A0C());
        sb.append(A08(54, 11, 120));
        sb.append(A0D());
        sb.append(A08(124, 13, 0));
        sb.append(A0G());
        sb.append(A08(137, 11, 116));
        sb.append(A0H());
        sb.append(A08(206, 12, 93));
        sb.append(A0L());
        sb.append(A08(78, 13, 114));
        sb.append(A0E());
        sb.append(A08(148, 17, 124));
        sb.append(A0I());
        sb.append(A08(113, 11, 113));
        sb.append(A0F());
        sb.append(A08(180, 12, 71));
        sb.append(A0J());
        sb.append(A08(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 14, 86) + A0K());
        sb.append(A08(2, 3, 26));
        int action = A00();
        while (action != 0) {
            int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(action);
            action &= iNumberOfTrailingZeros ^ (-1);
            sb.append(A07(iNumberOfTrailingZeros));
            if (action != 0) {
                sb.append(A08(0, 2, 60));
            }
        }
        sb.append(A08(624, 1, 113));
        return sb.toString();
    }
}
