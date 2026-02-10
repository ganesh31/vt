package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: assets/audience_network.dex */
public final class G4 {
    public static byte[] A01;
    public static String[] A02 = {"JYYG6mQudNNGYNEgDR02nAMcKzDjIK4P", "2FeNcZ4AMvklOu4dQ", "gTW6toOfk8MVsyPSs", "RutE2HgswW2Ba8ERBuDpKSxIcN55U9", "rp2dSjsGIei", "VbvhM5GUqSDZ5Gwz8nmiFAQ41xb0JLlL", "3r4p5hSJjLrlxa79edZPjpayqJig4NbN", "nYAJe"};
    public static final Pattern A03;
    public static final Pattern A04;
    public final StringBuilder A00 = new StringBuilder();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{39, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LT16, 17, 30, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT16, 17, 30, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_8, 31, 7, 16, 29, 24, 21, Ev3Constants.Opcode.CP_NEQ16, 16, 29, 24, 22, 31, 28, 20, 31, 5, Ev3Constants.Opcode.CP_NEQ16, 7, 16, 29, 4, 20, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, 25, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, 26, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, 26, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, 26, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, 0, 26, 15, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ32, 21, 39, 32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, 1, Ev3Constants.Opcode.MOVE16_F, 39, 18, 35, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.RL16, 43, 43, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, 24, 19, 25, 20, 7, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.XOR32, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, 9, 0, 3, 17, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ8, 24, 28, 17, 17, 25, 16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, 29, 26, 15, 28, 26, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_GT32};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final boolean A0G(C0492Hc c0492Hc, G1 g1, List<C0465Fz> list) {
        String strA0P = c0492Hc.A0P();
        if (strA0P == null) {
            return false;
        }
        Matcher matcher = A03.matcher(strA0P);
        if (matcher.matches()) {
            return A0F(null, matcher, c0492Hc, g1, this.A00, list);
        }
        String strA0P2 = c0492Hc.A0P();
        if (strA0P2 == null) {
            return false;
        }
        Matcher matcher2 = A03.matcher(strA0P2);
        if (matcher2.matches()) {
            return A0F(strA0P.trim(), matcher2, c0492Hc, g1, this.A00, list);
        }
        return false;
    }

    static {
        A05();
        A03 = Pattern.compile(A03(161, 26, 75));
        A04 = Pattern.compile(A03(3, 12, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A00(java.lang.String r8) {
        /*
            int r0 = r8.hashCode()
            r7 = 0
            r6 = 3
            r5 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L3d;
                case -1074341483: goto L4e;
                case 100571: goto L5f;
                case 109757538: goto L8e;
                default: goto Lb;
            }
        Lb:
            r0 = -1
        Lc:
            if (r0 == 0) goto Lb6
            if (r0 == r4) goto Lb5
            if (r0 == r5) goto Lb5
            if (r0 == r6) goto Lb4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 43
            r1 = 22
            r0 = 29
            java.lang.String r0 = A03(r2, r1, r0)
            r3.append(r0)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r2 = 141(0x8d, float:1.98E-43)
            r1 = 15
            r0 = 15
            java.lang.String r0 = A03(r2, r1, r0)
            android.util.Log.w(r0, r3)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            return r0
        L3d:
            r2 = 197(0xc5, float:2.76E-43)
            r1 = 6
            r0 = 98
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        L4e:
            r2 = 254(0xfe, float:3.56E-43)
            r1 = 6
            r0 = 56
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lb
            r0 = 2
            goto Lc
        L5f:
            r2 = 203(0xcb, float:2.84E-43)
            r1 = 3
            r0 = 48
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r3 = r8.equals(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.G4.A02
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 19
            if (r1 == r0) goto L84
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.G4.A02
            java.lang.String r1 = "W9z1tlml8oHZW88fZWUMzT4FbwhCC9z"
            r0 = 4
            r2[r0] = r1
            if (r3 == 0) goto Lb
        L82:
            r0 = 3
            goto Lc
        L84:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.G4.A02
            java.lang.String r1 = "fdGkOFUxyno"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto Lb
            goto L82
        L8e:
            r2 = 281(0x119, float:3.94E-43)
            r1 = 5
            r0 = 35
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r3 = r8.equals(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.G4.A02
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 19
            if (r1 == r0) goto Lb7
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.G4.A02
            java.lang.String r1 = "1rUDZc1zpmKX3lK5wqzuXN7L1n8yuk9K"
            r0 = 6
            r2[r0] = r1
            if (r3 == 0) goto Lb
            r0 = 0
            goto Lc
        Lb4:
            return r5
        Lb5:
            return r4
        Lb6:
            return r7
        Lb7:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A00(java.lang.String):int");
    }

    public static int A01(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        if (iIndexOf == -1) {
            int index = str.length();
            return index;
        }
        int index2 = iIndexOf + 1;
        return index2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.Layout.Alignment A02(java.lang.String r8) {
        /*
            int r0 = r8.hashCode()
            r7 = 5
            r6 = 4
            r5 = 3
            r4 = 2
            r3 = 1
            switch(r0) {
                case -1364013995: goto L41;
                case -1074341483: goto L52;
                case 100571: goto L63;
                case 3317767: goto L74;
                case 108511772: goto L85;
                case 109757538: goto L97;
                default: goto Lc;
            }
        Lc:
            r0 = -1
        Ld:
            if (r0 == 0) goto Laf
            if (r0 == r3) goto Laf
            if (r0 == r4) goto Lac
            if (r0 == r5) goto Lac
            if (r0 == r6) goto La9
            if (r0 == r7) goto La9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 18
            r1 = 25
            r0 = 60
            java.lang.String r0 = A03(r2, r1, r0)
            r3.append(r0)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r2 = 141(0x8d, float:1.98E-43)
            r1 = 15
            r0 = 15
            java.lang.String r0 = A03(r2, r1, r0)
            android.util.Log.w(r0, r3)
            r0 = 0
            return r0
        L41:
            r2 = 197(0xc5, float:2.76E-43)
            r1 = 6
            r0 = 98
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 2
            goto Ld
        L52:
            r2 = 254(0xfe, float:3.56E-43)
            r1 = 6
            r0 = 56
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 3
            goto Ld
        L63:
            r2 = 203(0xcb, float:2.84E-43)
            r1 = 3
            r0 = 48
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 4
            goto Ld
        L74:
            r2 = 244(0xf4, float:3.42E-43)
            r1 = 4
            r0 = 40
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        L85:
            r2 = 272(0x110, float:3.81E-43)
            r1 = 5
            r0 = 29
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 5
            goto Ld
        L97:
            r2 = 281(0x119, float:3.94E-43)
            r1 = 5
            r0 = 35
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 0
            goto Ld
        La9:
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r0
        Lac:
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_CENTER
            return r0
        Laf:
            android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A02(java.lang.String):android.text.Layout$Alignment");
    }

    public static String A04(String str) {
        String strTrim = str.trim();
        if (!strTrim.isEmpty()) {
            return C0508Hs.A0m(strTrim, A03(156, 5, 44))[0];
        }
        if (A02[4].length() == 19) {
            throw new RuntimeException();
        }
        A02[3] = "n2qP40ip31gyFkT4bwxWbWgEBn8x5R";
        return null;
    }

    public static void A06(SpannableStringBuilder spannableStringBuilder, C0465Fz c0465Fz, int i, int i2) {
        if (c0465Fz == null) {
            return;
        }
        if (c0465Fz.A08() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(c0465Fz.A08()), i, i2, 33);
        }
        if (c0465Fz.A0O()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c0465Fz.A0P()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c0465Fz.A0N()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(c0465Fz.A06()), i, i2, 33);
        }
        if (c0465Fz.A0M()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(c0465Fz.A05()), i, i2, 33);
        }
        String strA0H = c0465Fz.A0H();
        if (A02[6].charAt(12) == 'U') {
            throw new RuntimeException();
        }
        A02[6] = "tzfwj6Yb5L7snAfsv0bj9UNvpNFUfxvv";
        if (strA0H != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(c0465Fz.A0H()), i, i2, 33);
        }
        if (c0465Fz.A0A() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(c0465Fz.A0A()), i, i2, 33);
        }
        int iA07 = c0465Fz.A07();
        if (iA07 == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c0465Fz.A04(), true), i, i2, 33);
        } else if (iA07 == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0465Fz.A04()), i, i2, 33);
        } else {
            if (iA07 != 3) {
                return;
            }
            spannableStringBuilder.setSpan(new RelativeSizeSpan(c0465Fz.A04() / 100.0f), i, i2, 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A07(java.lang.String r8, android.text.SpannableStringBuilder r9) {
        /*
            int r6 = r8.hashCode()
            r0 = 3309(0xced, float:4.637E-42)
            r5 = 3
            r4 = 2
            r3 = 1
            if (r6 == r0) goto Lb9
            r7 = 3464(0xd88, float:4.854E-42)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.G4.A02
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 7
            if (r1 == r0) goto Lcb
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.G4.A02
            java.lang.String r1 = "3281j55CBGH9OVj7j"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "0j4d4NXVTtLZ6NkCp"
            r0 = 1
            r2[r0] = r1
            if (r6 == r7) goto La7
            r0 = 96708(0x179c4, float:1.35517E-40)
            if (r6 == r0) goto L96
            r0 = 3374865(0x337f11, float:4.729193E-39)
            if (r6 == r0) goto L85
        L31:
            r0 = -1
        L32:
            if (r0 == 0) goto L7f
            if (r0 == r3) goto L79
            if (r0 == r4) goto L73
            if (r0 == r5) goto L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 209(0xd1, float:2.93E-43)
            r1 = 31
            r0 = 71
            java.lang.String r0 = A03(r2, r1, r0)
            r3.append(r0)
            r3.append(r8)
            r2 = 16
            r1 = 2
            r0 = 40
            java.lang.String r0 = A03(r2, r1, r0)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2 = 141(0x8d, float:1.98E-43)
            r1 = 15
            r0 = 15
            java.lang.String r0 = A03(r2, r1, r0)
            android.util.Log.w(r0, r3)
        L6c:
            return
        L6d:
            r0 = 38
            r9.append(r0)
            goto L6c
        L73:
            r0 = 32
            r9.append(r0)
            goto L6c
        L79:
            r0 = 62
            r9.append(r0)
            goto L6c
        L7f:
            r0 = 60
            r9.append(r0)
            goto L6c
        L85:
            r2 = 260(0x104, float:3.64E-43)
            r1 = 4
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L31
            r0 = 2
            goto L32
        L96:
            r2 = 192(0xc0, float:2.69E-43)
            r1 = 3
            r0 = 28
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L31
            r0 = 3
            goto L32
        La7:
            r2 = 252(0xfc, float:3.53E-43)
            r1 = 2
            r0 = 117(0x75, float:1.64E-43)
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L31
            r0 = 0
            goto L32
        Lb9:
            r2 = 206(0xce, float:2.89E-43)
            r1 = 2
            r0 = 62
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L31
            r0 = 1
            goto L32
        Lcb:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A07(java.lang.String, android.text.SpannableStringBuilder):void");
    }

    public static void A08(String str, G1 g1) {
        String strA03 = A03(141, 15, 15);
        Matcher matcher = A04.matcher(str);
        while (true) {
            boolean zFind = matcher.find();
            if (A02[7].length() != 5) {
                throw new RuntimeException();
            }
            A02[7] = "ISZNO";
            if (zFind) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                try {
                    if (A03(248, 4, 83).equals(strGroup)) {
                        A09(strGroup2, g1);
                    } else if (A03(187, 5, 70).equals(strGroup)) {
                        g1.A0B(A02(strGroup2));
                    } else if (A03(264, 8, 114).equals(strGroup)) {
                        A0A(strGroup2, g1);
                    } else if (A03(277, 4, 4).equals(strGroup)) {
                        g1.A05(G5.A00(strGroup2));
                    } else {
                        Log.w(strA03, A03(121, 20, 23) + strGroup + A03(15, 1, 19) + strGroup2);
                    }
                } catch (NumberFormatException unused) {
                    Log.w(strA03, A03(65, 26, 79) + matcher.group());
                }
            } else {
                return;
            }
        }
    }

    public static void A09(String str, G1 g1) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            g1.A06(A00(str.substring(iIndexOf + 1)));
            str = str.substring(0, iIndexOf);
        } else {
            g1.A06(Integer.MIN_VALUE);
        }
        if (str.endsWith(A03(2, 1, 47))) {
            g1.A03(G5.A00(str)).A07(0);
            return;
        }
        int commaIndex = Integer.parseInt(str);
        if (commaIndex < 0) {
            commaIndex--;
        }
        g1.A03(commaIndex).A07(1);
    }

    public static void A0A(String str, G1 g1) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            int commaIndex = iIndexOf + 1;
            g1.A08(A00(str.substring(commaIndex)));
            str = str.substring(0, iIndexOf);
        } else {
            g1.A08(Integer.MIN_VALUE);
        }
        g1.A04(G5.A00(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0B(java.lang.String r10, com.facebook.ads.redexgen.X.G2 r11, android.text.SpannableStringBuilder r12, java.util.List<com.facebook.ads.redexgen.X.C0465Fz> r13, java.util.List<com.facebook.ads.redexgen.X.G3> r14) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A0B(java.lang.String, com.facebook.ads.redexgen.X.G2, android.text.SpannableStringBuilder, java.util.List, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[PHI: r8 r9 r12
      0x0069: PHI (r8v7 int) = (r8v1 int), (r8v8 int) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r9v4 char) = (r9v1 char), (r9v5 char) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r12v5 boolean) = (r12v0 boolean), (r12v6 boolean) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[PHI: r8 r9 r12
      0x00c3: PHI (r8v2 int) = (r8v1 int), (r8v8 int) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r9v2 char) = (r9v1 char), (r9v5 char) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r12v1 boolean) = (r12v0 boolean), (r12v6 boolean) binds: [B:37:0x00c0, B:18:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0C(java.lang.String r14, java.lang.String r15, com.facebook.ads.redexgen.X.G1 r16, java.util.List<com.facebook.ads.redexgen.X.C0465Fz> r17) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A0C(java.lang.String, java.lang.String, com.facebook.ads.redexgen.X.G1, java.util.List):void");
    }

    public static void A0D(List<C0465Fz> list, String str, G2 g2, List<G3> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0465Fz c0465Fz = list.get(i);
            String str2 = g2.A01;
            String[] strArr = g2.A03;
            String str3 = g2.A02;
            if (A02[3].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[0] = "AMyBO4NnCnMpgJ1A04yWFmVBrU3uxkkG";
            strArr2[5] = "4pWDMPx0mcGHcptb8cUlFxOOK6mkNbT4";
            int i2 = c0465Fz.A09(str, str2, strArr, str3);
            if (i2 > 0) {
                list2.add(new G3(i2, c0465Fz));
            }
        }
        Collections.sort(list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0E(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.G4.A0E(java.lang.String):boolean");
    }

    public static boolean A0F(String str, Matcher matcher, C0492Hc c0492Hc, G1 g1, StringBuilder sb, List<C0465Fz> list) {
        try {
            g1.A0A(G5.A01(matcher.group(1))).A09(G5.A01(matcher.group(2)));
            A08(matcher.group(3), g1);
            sb.setLength(0);
            while (true) {
                String strA0P = c0492Hc.A0P();
                if (!TextUtils.isEmpty(strA0P)) {
                    if (sb.length() > 0) {
                        sb.append(A03(0, 1, 96));
                    }
                    sb.append(strA0P.trim());
                } else {
                    A0C(str, sb.toString(), g1, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(A03(141, 15, 15), A03(91, 30, 119) + matcher.group());
            return false;
        }
    }
}
