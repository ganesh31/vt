package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.Fv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0461Fv {
    public static byte[] A02;
    public static String[] A03 = {"o6dtQbEX6DUU2ZPrt5fMpvPTiwhNIFVw", "", "MFXGqw4wC6wJal5", "uC7LPUo8IknDiYQWYNCx", "R0uPVJBemfZgswV0fGveV9P1kI7oDQdd", "Ua883bT78DPlxnLPMdUDySsZEoLcqfDA", "dE9C57ZljM4PWQ1xUFFc", "KkKO0GZU5SD8UwtXdKEVEJnvfx0O6Fgr"};
    public static final Pattern A04;
    public final C0492Hc A00 = new C0492Hc();
    public final StringBuilder A01 = new StringBuilder();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.RANDOM, -73, Ev3Constants.Opcode.READ16, -71, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -127, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, -10, -17, -23, -29, -27, -67, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_TEST, -34, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -128, 127, -127, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.CP_GTF, -127, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.KEEP_ALIVE, -72, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, -70, -97, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, -127, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -71, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, -74, -65, -66, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.STRINGS, -57, -75, -71, -73, -72, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MAILBOX_READY, -25, Ev3Constants.Opcode.COM_SET, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_REMOVE, -33, Ev3Constants.Opcode.COM_READY, -29, -33, -104, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TEST, -97, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TEST, -96, -103, Ev3Constants.Opcode.UI_DRAW};
    }

    static {
        A07();
        A04 = Pattern.compile(A01(11, 19, 122));
    }

    public static char A00(C0492Hc c0492Hc, int i) {
        return (char) c0492Hc.A00[i];
    }

    public static String A02(C0492Hc c0492Hc) {
        int limit = c0492Hc.A06();
        int iA07 = c0492Hc.A07();
        char c = 0;
        while (limit < iA07 && c == 0) {
            int i = limit + 1;
            int position = c0492Hc.A00[limit];
            int limit2 = (char) position;
            c = limit2 == 41 ? (char) 1 : (char) 0;
            limit = i;
        }
        int position2 = c0492Hc.A06();
        return c0492Hc.A0S((limit - 1) - position2).trim();
    }

    public static String A03(C0492Hc c0492Hc, StringBuilder sb) {
        sb.setLength(0);
        int iA06 = c0492Hc.A06();
        int iA07 = c0492Hc.A07();
        boolean z = false;
        while (iA06 < iA07 && !z) {
            int position = c0492Hc.A00[iA06];
            char c = (char) position;
            if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                iA06++;
                sb.append(c);
            } else {
                z = true;
            }
        }
        int position2 = c0492Hc.A06();
        c0492Hc.A0Z(iA06 - position2);
        return sb.toString();
    }

    public static String A04(C0492Hc c0492Hc, StringBuilder sb) {
        A0A(c0492Hc);
        if (c0492Hc.A04() == 0) {
            return null;
        }
        String strA03 = A03(c0492Hc, sb);
        String strA01 = A01(0, 0, 115);
        if (!strA01.equals(strA03)) {
            return strA03;
        }
        String identifier = strA01 + ((char) c0492Hc.A0E());
        return identifier;
    }

    public static String A05(C0492Hc c0492Hc, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iA06 = c0492Hc.A06();
            String token = A04(c0492Hc, sb);
            if (token == null) {
                return null;
            }
            if (A01(118, 1, 1).equals(token) || A01(8, 1, 20).equals(token)) {
                c0492Hc.A0Y(iA06);
                z = true;
            } else {
                sb2.append(token);
            }
        }
        return sb2.toString();
    }

    public static String A06(C0492Hc c0492Hc, StringBuilder sb) {
        A0A(c0492Hc);
        if (c0492Hc.A04() < 5) {
            return null;
        }
        String strA0S = c0492Hc.A0S(5);
        String cueSelector = A01(3, 5, 78);
        if (!cueSelector.equals(strA0S)) {
            return null;
        }
        int iA06 = c0492Hc.A06();
        String token = A04(c0492Hc, sb);
        if (token == null) {
            return null;
        }
        String cueSelector2 = A01(117, 1, 24);
        if (cueSelector2.equals(token)) {
            c0492Hc.A0Y(iA06);
            String cueSelector3 = A01(0, 0, 115);
            return cueSelector3;
        }
        String target = null;
        String cueSelector4 = A01(0, 1, 73);
        if (cueSelector4.equals(token)) {
            target = A02(c0492Hc);
        }
        String token2 = A04(c0492Hc, sb);
        String cueSelector5 = A01(1, 1, 95);
        if (!cueSelector5.equals(token2) || token2 == null) {
            return null;
        }
        return target;
    }

    private void A08(C0465Fz c0465Fz, String str) {
        if (A01(0, 0, 115).equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        String[] strArr = A03;
        String str2 = strArr[6];
        String str3 = strArr[3];
        int length = str2.length();
        int voiceStartIndex = str3.length();
        if (length != voiceStartIndex) {
            throw new RuntimeException();
        }
        A03[2] = "CW487BEDmC1UFYo";
        if (iIndexOf != -1) {
            Matcher matcher = A04.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c0465Fz.A0K(matcher.group(1));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrA0l = C0508Hs.A0l(str, A01(9, 2, 77));
        String str4 = strArrA0l[0];
        int iIndexOf2 = str4.indexOf(35);
        if (iIndexOf2 != -1) {
            c0465Fz.A0J(str4.substring(0, iIndexOf2));
            int voiceStartIndex2 = iIndexOf2 + 1;
            c0465Fz.A0I(str4.substring(voiceStartIndex2));
        } else {
            c0465Fz.A0J(str4);
        }
        int voiceStartIndex3 = strArrA0l.length;
        if (voiceStartIndex3 > 1) {
            int voiceStartIndex4 = strArrA0l.length;
            c0465Fz.A0L((String[]) Arrays.copyOfRange(strArrA0l, 1, voiceStartIndex4));
        }
    }

    public static void A09(C0492Hc c0492Hc) {
        String line;
        do {
            line = c0492Hc.A0P();
        } while (!TextUtils.isEmpty(line));
    }

    public static void A0A(C0492Hc c0492Hc) {
        boolean skipping = true;
        while (c0492Hc.A04() > 0 && skipping) {
            boolean skipping2 = A0D(c0492Hc);
            if (!skipping2) {
                boolean skipping3 = A0C(c0492Hc);
                if (!skipping3) {
                    skipping = false;
                }
            }
            skipping = true;
        }
    }

    public static void A0B(C0492Hc c0492Hc, C0465Fz c0465Fz, StringBuilder sb) {
        A0A(c0492Hc);
        String strA03 = A03(c0492Hc, sb);
        String strA01 = A01(0, 0, 115);
        if (strA01.equals(strA03)) {
            return;
        }
        String strA04 = A04(c0492Hc, sb);
        String property = A01(2, 1, 99);
        if (!property.equals(strA04)) {
            return;
        }
        A0A(c0492Hc);
        String strA05 = A05(c0492Hc, sb);
        if (strA05 == null || strA01.equals(strA05)) {
            return;
        }
        int iA06 = c0492Hc.A06();
        String strA042 = A04(c0492Hc, sb);
        String[] strArr = A03;
        String str = strArr[4];
        String value = strArr[7];
        int position = str.charAt(25);
        if (position != value.charAt(25)) {
            A03[2] = "4K4C1V7x7MHXc7r";
            String property2 = A01(8, 1, 20);
            if (!property2.equals(strA042)) {
                String property3 = A03[2];
                int position2 = property3.length();
                if (position2 != 15) {
                    String property4 = A01(118, 1, 1);
                    if (!property4.equals(strA042)) {
                        return;
                    }
                } else {
                    A03[2] = "7FFtYIqbw4CKtyv";
                    String property5 = A01(118, 1, 1);
                    if (!property5.equals(strA042)) {
                        return;
                    }
                }
                c0492Hc.A0Y(iA06);
            }
            String property6 = A01(50, 5, 54);
            if (property6.equals(strA03)) {
                c0465Fz.A0C(HI.A02(strA05));
                return;
            }
            String property7 = A01(30, 16, 24);
            if (property7.equals(strA03)) {
                c0465Fz.A0B(HI.A02(strA05));
                return;
            }
            String property8 = A01(93, 15, 101);
            if (!property8.equals(strA03)) {
                String property9 = A01(55, 11, 15);
                if (property9.equals(strA03)) {
                    c0465Fz.A0D(strA05);
                    return;
                }
                String property10 = A01(76, 11, 74);
                if (property10.equals(strA03)) {
                    String property11 = A01(46, 4, 80);
                    if (!property11.equals(strA05)) {
                        return;
                    }
                    c0465Fz.A0E(true);
                    return;
                }
                String property12 = A01(66, 10, 58);
                if (!property12.equals(strA03)) {
                    return;
                }
                String property13 = A01(87, 6, 109);
                if (!property13.equals(strA05)) {
                    return;
                }
                c0465Fz.A0F(true);
                return;
            }
            String[] strArr2 = A03;
            String str2 = strArr2[6];
            String property14 = strArr2[3];
            int position3 = str2.length();
            if (position3 == property14.length()) {
                String[] strArr3 = A03;
                strArr3[6] = "4EBATBo3G3iJZ8CvpiMB";
                strArr3[3] = "oi6BgvCdqkOJFnhZ1QlM";
                String property15 = A01(108, 9, 53);
                if (!property15.equals(strA05)) {
                    return;
                }
                c0465Fz.A0G(true);
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A0C(C0492Hc c0492Hc) {
        int position = c0492Hc.A06();
        int limit = c0492Hc.A07();
        byte[] bArr = c0492Hc.A00;
        if (position + 2 > limit) {
            return false;
        }
        int i = position + 1;
        if (bArr[position] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (bArr[i] == 42) {
            while (i2 + 1 < limit) {
                int i3 = i2 + 1;
                char skippedChar = (char) bArr[i2];
                if (skippedChar == '*') {
                    char skippedChar2 = bArr[i3];
                    if (skippedChar2 == '/') {
                        limit = i3 + 1;
                        i2 = limit;
                    }
                }
                i2 = i3;
            }
            c0492Hc.A0Z(limit - c0492Hc.A06());
            return true;
        }
        return false;
    }

    public static boolean A0D(C0492Hc c0492Hc) {
        char cA00 = A00(c0492Hc, c0492Hc.A06());
        if (cA00 == '\t' || cA00 == '\n' || cA00 == '\f' || cA00 == '\r' || cA00 == ' ') {
            c0492Hc.A0Z(1);
            return true;
        }
        if (A03[1].length() != 0) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[0] = "c8QkZbI4noOL8wyv5UVu1yVoiaVzXznj";
        strArr[5] = "zwQitblJxfAgZEcrekBT6B8PznpmFSm8";
        return false;
    }

    public final C0465Fz A0E(C0492Hc c0492Hc) {
        this.A01.setLength(0);
        int iA06 = c0492Hc.A06();
        A09(c0492Hc);
        C0492Hc c0492Hc2 = this.A00;
        byte[] bArr = c0492Hc.A00;
        int initialInputPosition = c0492Hc.A06();
        c0492Hc2.A0b(bArr, initialInputPosition);
        this.A00.A0Y(iA06);
        String strA06 = A06(this.A00, this.A01);
        if (strA06 != null) {
            if (A01(117, 1, 24).equals(A04(this.A00, this.A01))) {
                C0465Fz c0465Fz = new C0465Fz();
                A08(c0465Fz, strA06);
                String strA04 = null;
                boolean z = false;
                while (A03[2].length() == 15) {
                    String[] strArr = A03;
                    strArr[0] = "u1M5SbGaD18kT3mlqswMZWeIcd6Kf1Bl";
                    strArr[5] = "tCvfJbvExhfaq7uM8GkpPqKnHxthSgb1";
                    String strA01 = A01(118, 1, 1);
                    if (!z) {
                        int iA062 = this.A00.A06();
                        strA04 = A04(this.A00, this.A01);
                        z = strA04 == null || strA01.equals(strA04);
                        if (!z) {
                            this.A00.A0Y(iA062);
                            A0B(this.A00, c0465Fz, this.A01);
                        }
                    } else {
                        if (strA01.equals(strA04)) {
                            return c0465Fz;
                        }
                        return null;
                    }
                }
                throw new RuntimeException();
            }
        }
        return null;
    }
}
