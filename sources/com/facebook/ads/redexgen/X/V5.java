package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class V5 implements FT {
    public static byte[] A00;
    public static String[] A01 = {"WhhTtmL3IE0OcmfXWkhGt3DJMBKWOPru", "IevVaXk7JqzzQUabSVzCZHFLz34", "JQeKeaIRvnKict07eDImxsw0zmpeeDwJ", "rs4XVQZ55s40EhV5j5mU6ZQA9Y9rRaIz", "SJPDpX1Ek2cYyhaXJ8Sq3wDJ6OH3a64q", "ZrPZtqAmah23MQGa5C4AxOobVPmeO1Q6", "YNQWbrIx5dPz4M9Oia0FZFMQh4yL9BRJ", ""};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[3].charAt(9) == strArr[6].charAt(9)) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[7] = "";
            strArr2[1] = "4dyVwnIREhtUy8kbUvz4COx2efs";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 91;
            String[] strArr3 = A01;
            if (strArr3[3].charAt(9) == strArr3[6].charAt(9)) {
                break;
            }
            String[] strArr4 = A01;
            strArr4[2] = "YKvNYNoIe7sickVZlze0IU3YAzLP0yRC";
            strArr4[0] = "QfLwrAzJ9MWwcUOLXpFOoivgYgfoEA7m";
            bArrCopyOfRange[i4] = (byte) i5;
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] bArr = {Ev3Constants.Opcode.CP_GT32, 127, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, 43, 127, Ev3Constants.Opcode.JR_LT8, 43, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, 43, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 43, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, 43, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, 3, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, 1, 26, 28, 20, 15, 30, 30, 2, 7, 13, 15, 26, 7, 1, 0, Ev3Constants.Opcode.JR_FALSE, 13, 11, 15, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 23, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, 20, 5, 5, 25, 28, 22, 20, 1, 28, 26, 27, Ev3Constants.Opcode.CP_GTEQ32, 5, 18, 6, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 24, Ev3Constants.Opcode.CP_EQF, 26, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, 3, 26, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ32, 26, 1, 7, 15, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ32, 39, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_32, 39, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ32, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.NOTE_TO_FREQ, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE8_16, 32, 32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, 127, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.STRINGS, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_16, 32, 26, 11, 22, 26, Ev3Constants.Opcode.JR_FALSE, 24, 26, 26, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQF};
        String[] strArr = A01;
        if (strArr[7].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "";
        strArr2[1] = "2GwQ5PhYbi899tQyrHJTlEvTlhB";
        A00 = bArr;
    }

    static {
        A01();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // com.facebook.ads.redexgen.X.FT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.ads.redexgen.X.V6 A4J(com.facebook.ads.internal.exoplayer2.thirdparty.Format r6) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.V5.A4J(com.facebook.ads.internal.exoplayer2.thirdparty.Format):com.facebook.ads.redexgen.X.V6");
    }

    @Override // com.facebook.ads.redexgen.X.FT
    public final boolean AFZ(Format format) {
        String str = format.A0O;
        String mimeType = A00(236, 8, 53);
        if (!mimeType.equals(str)) {
            String mimeType2 = A00(244, 10, 65);
            if (!mimeType2.equals(str)) {
                String mimeType3 = A00(122, 20, 2);
                if (!mimeType3.equals(str)) {
                    String[] strArr = A01;
                    if (strArr[4].charAt(2) != strArr[5].charAt(2)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A01;
                    strArr2[2] = "loep2I6zPFVtcRcjqtJxRjX9IyStAKeo";
                    strArr2[0] = "undYhYHmNoLvcT1DYiuXgnR63VlRVc3K";
                    String mimeType4 = A00(167, 21, 81);
                    if (!mimeType4.equals(str)) {
                        String mimeType5 = A00(216, 20, 11);
                        if (!mimeType5.equals(str)) {
                            String mimeType6 = A00(188, 28, 77);
                            if (!mimeType6.equals(str)) {
                                String mimeType7 = A00(50, 19, 119);
                                if (!mimeType7.equals(str)) {
                                    String mimeType8 = A00(142, 25, 108);
                                    if (!mimeType8.equals(str)) {
                                        String mimeType9 = A00(69, 19, 53);
                                        if (!mimeType9.equals(str)) {
                                            String mimeType10 = A00(88, 19, 99);
                                            if (!mimeType10.equals(str)) {
                                                String mimeType11 = A00(107, 15, 46);
                                                if (!mimeType11.equals(str)) {
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
