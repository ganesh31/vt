package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

@TargetApi(16)
/* renamed from: com.facebook.ads.redexgen.X.Ct, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0388Ct {
    public static byte[] A07;
    public static String[] A08 = {"l47F2JAJicAi7iJT7Ur8ZlCw", "pcnHbOoGzPExKCHxm2AK1l1xVYlhX3pn", "L7qDH0sZJIKjQPetVGF", "mKMCCcAhi76NHeIY7m5kov", "q39HFngYrns05eD5pjaqNYndLlzCP1N1", "S0mWvWCgmnvtEg9hs9CnV7qg", "HTiL2pHQ4MkdfTxzAGhBA6OvrbDKlrFs", "nbOKc9xHpWJnEmTOZOJWDKzO97xo4CwF"};

    @Nullable
    public final MediaCodecInfo.CodecCapabilities A00;

    @Nullable
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A07 = new byte[]{Ev3Constants.Opcode.READ32, 30, 25, Ev3Constants.Opcode.READ32, 29, 17, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE16, 8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.RL16, 19, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, 23, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT16, 43, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQF, 4, Ev3Constants.Opcode.AND16, 9, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.COM_REMOVE, 17, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE32_32, -3, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, -16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, 28, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR16, -23, 30, 28, 43, Ev3Constants.Opcode.RL32, -31, -20, -23, -25, -18, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -10, Ev3Constants.Opcode.ARRAY_READ, -31, -16, -13, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT8, 8, 12, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, 6, 26, 9, 14, 20, Ev3Constants.Opcode.COM_SET, 6, 8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, 9, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, 7, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MOVEF_8, 20, Ev3Constants.Opcode.XOR8, 23, 28, Ev3Constants.Opcode.OR32, -30, 24, 20, 22, -26, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, 18, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, 24, Ev3Constants.Opcode.RL8, 27, 32, Ev3Constants.Opcode.AND32, -26, 30, -18, -24, -24, -28, 24, 35, 24, Ev3Constants.Opcode.RL32, -25, -5, -22, -17, -11, -75, -19, -67, -73, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -13, -14, -25, -3, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_8, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, -14, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, -3, 17, 0, 5, 11, Ev3Constants.Opcode.READF, 9, 12, Ev3Constants.Opcode.COM_READY, -3, Ev3Constants.Opcode.READ16, 8, -3, 16, 9, 7, 27, 10, 15, 21, Ev3Constants.Opcode.COM_TEST, 19, 22, 11, 13, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LT8, 4, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, 13, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LTEQ16, 39, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, -11, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, 14, 19, 12, 25, 25, 16, 23, -18, 26, 32, 25, 31, Ev3Constants.Opcode.MAILBOX_WRITE, 12, -18, 12, 27, 30, 5, 10, 3, 16, 16, 7, 14, -27, 17, 23, 16, 22, Ev3Constants.Opcode.COM_READY, 5, 3, 18, 21, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, 12, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, -9, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, -11, -23, -17, -5, -16, -15, -17, -70, -7, -11, -7, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SYSTEM, 32, 20, 16, -2, 10, 13, 9, 2, -17, -2, 17, 2, Ev3Constants.Opcode.READF, -2, -32, -2, 13, 16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT16, 18, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.RL32, 28, Ev3Constants.Opcode.XOR8, 43, 39, 32, 13, 28, Ev3Constants.Opcode.INIT_BYTES, 32, -23, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_8, 43, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, -25, Ev3Constants.Opcode.MAILBOX_TEST, 20, 6, 4, 22, 19, 6, Ev3Constants.Opcode.WRITE32, 17, 13, 2, 26, 3, 2, 4, 12, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, 31, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, 12, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ16, 9, -1, 16, -5, Ev3Constants.Opcode.COM_WRITEFILE, 4, -6, -24, -9, 10, -5, Ev3Constants.Opcode.ARRAY_APPEND, 8, 5, 10, -9, 10, -5, -6, Ev3Constants.Opcode.ARRAY_WRITE, -74, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, 30, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, 11, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ16, 9, -3, Ev3Constants.Opcode.XOR8, 30, Ev3Constants.Opcode.INIT_BYTES, 26, -10, 35, 25, 7, 22, Ev3Constants.Opcode.XOR16, 26, -29, 43, -8, 22, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 30, 31, 24, 24, 15, 22, 15, 14, Ev3Constants.Opcode.COM_WRITEFILE, 26, 22, 11, 35, 12, 11, 13, 21, Ev3Constants.Opcode.MOVE32_32};
    }

    static {
        A04();
    }

    public C0388Ct(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.A02 = (String) HD.A01(str);
        this.A01 = str2;
        this.A00 = codecCapabilities;
        this.A04 = z;
        boolean z4 = true;
        this.A03 = (z2 || codecCapabilities == null || !A07(codecCapabilities)) ? false : true;
        this.A06 = codecCapabilities != null && A0B(codecCapabilities);
        if (!z3 && (codecCapabilities == null || !A09(codecCapabilities))) {
            z4 = false;
        }
        this.A05 = z4;
    }

    public static int A00(String str, String str2, int i) {
        int i2;
        if (i > 1 || ((C0508Hs.A02 >= 26 && i > 0) || A03(226, 10, 45).equals(str2) || A03(121, 10, 96).equals(str2) || A03(140, 12, 97).equals(str2) || A03(211, 15, 35).equals(str2) || A03(255, 12, 77).equals(str2) || A03(236, 10, 92).equals(str2) || A03(246, 9, 101).equals(str2) || A03(162, 10, 106).equals(str2) || A03(172, 15, 62).equals(str2) || A03(187, 15, 13).equals(str2) || A03(ErrorMessages.ERROR_NO_CAMERA_PERMISSION, 9, 74).equals(str2))) {
            return i;
        }
        if (A03(131, 9, 44).equals(str2)) {
            i2 = 6;
        } else {
            String strA03 = A03(152, 10, 58);
            if (A08[4].charAt(25) == 'Z') {
                throw new RuntimeException();
            }
            A08[4] = "P3Nhh7RBH5ErFPjvJQxGDiPekJNUcZJn";
            if (strA03.equals(str2)) {
                i2 = 16;
            } else {
                i2 = 30;
            }
        }
        Log.w(A03(54, 14, 111), A03(9, 29, 122) + str + A03(6, 3, 52) + i + A03(0, 4, 49) + i2 + A03(79, 1, 119));
        return i2;
    }

    public static C0388Ct A01(String str) {
        return new C0388Ct(str, null, null, true, false, false);
    }

    public static C0388Ct A02(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new C0388Ct(str, str2, codecCapabilities, false, z, z2);
    }

    private void A05(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(A03(38, 16, 126));
        sb.append(str);
        String strA03 = A03(80, 3, 100);
        sb.append(strA03);
        sb.append(this.A02);
        sb.append(A03(4, 2, 120));
        sb.append(this.A01);
        sb.append(strA03);
        sb.append(C0508Hs.A04);
        sb.append(A03(79, 1, 119));
        sb.toString();
    }

    private void A06(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(A03(68, 11, 61));
        sb.append(str);
        String strA03 = A03(80, 3, 100);
        sb.append(strA03);
        sb.append(this.A02);
        sb.append(A03(4, 2, 120));
        sb.append(this.A01);
        sb.append(strA03);
        sb.append(C0508Hs.A04);
        sb.append(A03(79, 1, 119));
        sb.toString();
    }

    public static boolean A07(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0508Hs.A02 >= 19 && A08(codecCapabilities);
    }

    @TargetApi(19)
    public static boolean A08(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(83, 17, 74));
    }

    public static boolean A09(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0508Hs.A02 >= 21 && A0A(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean A0A(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(ErrorMessages.ERROR_NXT_INVALID_FILE_NAME, 15, 40));
    }

    public static boolean A0B(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return C0508Hs.A02 >= 21 && A0C(codecCapabilities);
    }

    @TargetApi(21)
    public static boolean A0C(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A03(496, 17, 49));
    }

    @TargetApi(21)
    public static boolean A0D(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (d == -1.0d || d <= 0.0d) {
            return videoCapabilities.isSizeSupported(i, i2);
        }
        return videoCapabilities.areSizeAndRateSupported(i, i2, d);
    }

    @TargetApi(21)
    public final Point A0E(int i, int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(100, 10, 66));
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            A06(A03(110, 11, 7));
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int heightAlignment2 = C0508Hs.A04(i, widthAlignment);
        return new Point(heightAlignment2 * widthAlignment, C0508Hs.A04(i2, heightAlignment) * heightAlignment);
    }

    @TargetApi(21)
    public final boolean A0F(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(285, 17, 41));
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A06(A03(267, 18, 50));
            return false;
        }
        if (A00(this.A02, this.A01, audioCapabilities.getMaxInputChannelCount()) < i) {
            A06(A03(302, 22, 80) + i);
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public final boolean A0G(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            String strA03 = A03(371, 15, 107);
            String[] strArr = A08;
            if (strArr[7].charAt(27) == strArr[1].charAt(27)) {
                throw new RuntimeException();
            }
            A08[4] = "1TDMmIQfG5hcmUgl4hLs4ptEQsykv9BZ";
            A06(strA03);
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A06(A03(355, 16, 36));
            return false;
        }
        if (!audioCapabilities.isSampleRateSupported(i)) {
            A06(A03(386, 20, 66) + i);
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public final boolean A0H(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            A06(A03(421, 16, 101));
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            A06(A03(479, 17, 60));
            return false;
        }
        if (!A0D(videoCapabilities, i, i2, d)) {
            String strA03 = A03(513, 1, 73);
            if (i >= i2 || !A0D(videoCapabilities, i2, i, d)) {
                A06(A03(458, 21, 100) + i + strA03 + i2 + strA03 + d);
                return false;
            }
            A05(A03(437, 21, 29) + i + strA03 + i2 + strA03 + d);
            return true;
        }
        return true;
    }

    public final boolean A0I(String str) {
        if (str == null || this.A01 == null) {
            return true;
        }
        String strA05 = HV.A05(str);
        if (A08[4].charAt(25) != 'Z') {
            String[] strArr = A08;
            strArr[7] = "DCoMJKO3SQRZ9AZ8Punft1OMrNVoZ9FQ";
            strArr[1] = "kGwQMpRYxL2xz4mLYOs80Kob4iU3fTuT";
            if (strA05 == null) {
                return true;
            }
            boolean zEquals = this.A01.equals(strA05);
            String strA03 = A03(4, 2, 120);
            String codecMimeType = A08[6];
            if (codecMimeType.charAt(14) != 'p') {
                A08[6] = "vbTHdtkviQLZpSNmsPVzchXkRABJSF9Q";
                if (!zEquals) {
                    A06(A03(324, 11, 19) + str + strA03 + strA05);
                    return false;
                }
                Pair<Integer, Integer> pairA02 = D4.A02(str);
                if (pairA02 == null) {
                    return true;
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : A0J()) {
                    if (codecProfileLevel.profile == ((Integer) pairA02.first).intValue() && codecProfileLevel.level >= ((Integer) pairA02.second).intValue()) {
                        return true;
                    }
                }
                A06(A03(335, 20, 123) + str + strA03 + strA05);
                return false;
            }
        }
        throw new RuntimeException();
    }

    public final MediaCodecInfo.CodecProfileLevel[] A0J() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null || codecCapabilities.profileLevels == null) {
            return new MediaCodecInfo.CodecProfileLevel[0];
        }
        return this.A00.profileLevels;
    }
}
