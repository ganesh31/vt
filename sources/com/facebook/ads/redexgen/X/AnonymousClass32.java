package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.32, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass32 extends BN {
    public static byte[] A05;
    public static String[] A06 = {"qvo0GMLMlCI9r2KvubgW", "xANfLU", "vfLxBByg2WxKhxozFOdEyd4oNWbI2yKZ", "M6AXkYe8VdVGq", "jqpt9kLQVEpjtzmdo0kCC28NolZOOofM", "wQfQ1ikODVE5", "8nxGlLt3aQnzE5X", "LzSrLgRmD2ZM4QoK2ANM"};
    public static final Pattern A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final boolean A04;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{7, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.AND16, 29, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.AND16, 29, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.AND16, 29, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NAN, 5, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.AND16, 29, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ16, 18, 8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, 32, 24, 26, 3, 3, 26, 29, 20, Ev3Constants.Opcode.CP_NEQF, 23, 26, 18, 31, 28, 20, 6, 22, Ev3Constants.Opcode.CP_NEQF, 31, 26, 29, 22, Ev3Constants.Opcode.CP_NEQF, 4, 26, 7, 27, Ev3Constants.Opcode.CP_NEQF, 21, 22, 4, 22, 1, Ev3Constants.Opcode.CP_NEQF, 16, 28, 31, 6, 30, 29, 0, Ev3Constants.Opcode.CP_NEQF, 7, 27, 18, 29, Ev3Constants.Opcode.CP_NEQF, 21, 28, 1, 30, 18, 7, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, 43, 43, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, 26, 4, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, 28, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, 39, 35, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 18, 3, 30, 18};
    }

    static {
        A03();
        A07 = Pattern.compile(A02(1, 35, 77));
    }

    public AnonymousClass32() {
        this(null);
    }

    public AnonymousClass32(@Nullable List<byte[]> list) {
        super(A02(182, 10, 38));
        if (list != null && !list.isEmpty()) {
            this.A04 = true;
            String strA0Q = C0508Hs.A0Q(list.get(0));
            String formatLine = A02(47, 8, 49);
            HD.A03(strA0Q.startsWith(formatLine));
            A06(strA0Q);
            A04(new C0492Hc(list.get(1)));
            return;
        }
        this.A04 = false;
    }

    public static long A00(String str) {
        Matcher matcher = A07.matcher(str);
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * WorkRequest.MIN_BACKOFF_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.BN
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final V0 A0b(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        HS hs = new HS();
        C0492Hc c0492Hc = new C0492Hc(bArr, i);
        if (!this.A04) {
            A04(c0492Hc);
        }
        A05(c0492Hc, arrayList, hs);
        FQ[] fqArr = new FQ[arrayList.size()];
        arrayList.toArray(fqArr);
        return new V0(fqArr, hs.A05());
    }

    private void A04(C0492Hc c0492Hc) {
        String strA0P;
        do {
            strA0P = c0492Hc.A0P();
            if (strA0P == null) {
                return;
            }
        } while (!strA0P.startsWith(A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 8, 117)));
    }

    private void A05(C0492Hc c0492Hc, List<FQ> list, HS hs) {
        while (true) {
            String strA0P = c0492Hc.A0P();
            if (strA0P != null) {
                if (!this.A04 && strA0P.startsWith(A02(47, 8, 49))) {
                    A06(strA0P);
                } else if (strA0P.startsWith(A02(37, 10, 28))) {
                    A07(strA0P, list, hs);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A06(java.lang.String r11) {
        /*
            r10 = this;
            r2 = 47
            r1 = 8
            r0 = 49
            java.lang.String r0 = A02(r2, r1, r0)
            int r0 = r0.length()
            java.lang.String r3 = r11.substring(r0)
            r2 = 36
            r1 = 1
            r0 = 41
            java.lang.String r0 = A02(r2, r1, r0)
            java.lang.String[] r7 = android.text.TextUtils.split(r3, r0)
            int r0 = r7.length
            r10.A01 = r0
            r4 = -1
            r10.A02 = r4
            r10.A00 = r4
            r10.A03 = r4
            r6 = 0
        L2a:
            int r0 = r10.A01
            r9 = 0
            if (r6 >= r0) goto L93
            r0 = r7[r6]
            java.lang.String r0 = r0.trim()
            java.lang.String r8 = com.facebook.ads.redexgen.X.C0508Hs.A0M(r0)
            int r1 = r8.hashCode()
            r0 = 100571(0x188db, float:1.4093E-40)
            r5 = 2
            r3 = 1
            if (r1 == r0) goto L82
            r0 = 3556653(0x36452d, float:4.983932E-39)
            if (r1 == r0) goto L71
            r0 = 109757538(0x68ac462, float:5.219839E-35)
            if (r1 == r0) goto L61
        L4e:
            r9 = -1
        L4f:
            if (r9 == 0) goto L5e
            if (r9 == r3) goto L5b
            if (r9 == r5) goto L58
        L55:
            int r6 = r6 + 1
            goto L2a
        L58:
            r10.A03 = r6
            goto L55
        L5b:
            r10.A00 = r6
            goto L55
        L5e:
            r10.A02 = r6
            goto L55
        L61:
            r2 = 216(0xd8, float:3.03E-43)
            r1 = 5
            r0 = 33
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L4e
            goto L4f
        L71:
            r2 = 221(0xdd, float:3.1E-43)
            r1 = 4
            r0 = 82
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L4e
            r9 = 2
            goto L4f
        L82:
            r2 = 213(0xd5, float:2.98E-43)
            r1 = 3
            r0 = 63
            java.lang.String r0 = A02(r2, r1, r0)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L4e
            r9 = 1
            goto L4f
        L93:
            int r0 = r10.A02
            if (r0 == r4) goto L9f
            int r0 = r10.A00
            if (r0 == r4) goto L9f
            int r0 = r10.A03
            if (r0 != r4) goto La1
        L9f:
            r10.A01 = r9
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AnonymousClass32.A06(java.lang.String):void");
    }

    private void A07(String str, List<FQ> list, HS hs) {
        int i = this.A01;
        String strA02 = A02(182, 10, 38);
        if (i == 0) {
            Log.w(strA02, A02(55, 47, 43) + str);
            return;
        }
        String[] strArrSplit = str.substring(A02(37, 10, 28).length()).split(A02(36, 1, 41), this.A01);
        if (strArrSplit.length != this.A01) {
            Log.w(strA02, A02(102, 55, 71) + str);
            return;
        }
        long startTimeUs = A00(strArrSplit[this.A02]);
        String strA022 = A02(157, 25, 111);
        if (startTimeUs == -9223372036854775807L) {
            Log.w(strA02, strA022 + str);
            return;
        }
        long jA00 = -9223372036854775807L;
        String str2 = strArrSplit[this.A00];
        if (!str2.trim().isEmpty()) {
            jA00 = A00(str2);
            if (jA00 == -9223372036854775807L) {
                Log.w(strA02, strA022 + str);
                return;
            }
        }
        String strReplaceAll = strArrSplit[this.A03].replaceAll(A02(206, 7, 61), A02(0, 0, 97));
        String strA023 = A02(0, 1, 57);
        list.add(new FQ(strReplaceAll.replaceAll(A02(200, 3, 46), strA023).replaceAll(A02(203, 3, 50), strA023)));
        hs.A04(startTimeUs);
        if (jA00 != -9223372036854775807L) {
            list.add(null);
            String[] strArr = A06;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[3] = "QluocDWeuHRDa";
            strArr2[6] = "JZgOBObbaiMn4tK";
            hs.A04(jA00);
        }
    }
}
