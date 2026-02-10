package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02355y {
    public static byte[] A00;
    public static String[] A01 = {"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
    public static final AtomicReference<C02335w> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-98, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -100, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -97, Ev3Constants.Opcode.OUTPUT_READ, -97, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STOP, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 68));
    }

    public static C02335w A00() {
        C02335w c02335w = A02.get();
        if (A01[6].charAt(15) == 'M') {
            String[] strArr = A01;
            strArr[3] = "GQnQs3ZS";
            strArr[1] = "yTwJu7KeR";
            C02335w c02335w2 = c02335w;
            if (c02335w2 == null) {
                C02335w c02335wA00 = C02335w.A00();
                String[] strArr2 = A01;
                if (strArr2[3].length() != strArr2[1].length()) {
                    A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
                    return c02335wA00;
                }
            } else {
                return c02335w2;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    @androidx.annotation.Nullable
    @android.annotation.SuppressLint({"CatchGeneralException"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.C02335w A01(com.facebook.ads.redexgen.X.C7N r5, com.facebook.ads.redexgen.X.C02335w r6) {
        /*
            if (r6 == 0) goto Lc
            java.lang.String r0 = r6.A03()     // Catch: java.lang.Throwable -> L11
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L28
        Lc:
            com.facebook.ads.redexgen.X.5w r0 = com.facebook.ads.redexgen.X.AnonymousClass64.A00(r5)     // Catch: java.lang.Throwable -> L11
            return r0
        L11:
            r0 = move-exception
            com.facebook.ads.redexgen.X.7r r5 = r5.A07()
            int r4 = com.facebook.ads.redexgen.X.C02717s.A1Q
            com.facebook.ads.redexgen.X.7t r3 = new com.facebook.ads.redexgen.X.7t
            r3.<init>(r0)
            r2 = 12
            r1 = 7
            r0 = 6
            java.lang.String r0 = A04(r2, r1, r0)
            r5.A9C(r0, r4, r3)
        L28:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C02355y.A01(com.facebook.ads.redexgen.X.7N, com.facebook.ads.redexgen.X.5w):com.facebook.ads.redexgen.X.5w");
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static C02335w A02(C7N c7n, C02335w c02335w, C02345x c02345x) {
        C02365z c02365zA00 = null;
        try {
            if (IJ.A06(c7n) && (c02335w == null || TextUtils.isEmpty(c02335w.A03()))) {
                c02365zA00 = AnonymousClass60.A00(c7n.getContentResolver());
            }
        } catch (Throwable th) {
            c7n.A07().A9C(A04(12, 7, 6), C02717s.A1S, new C02727t(th));
        }
        if (c02365zA00 != null && c02365zA00.A01 != null) {
            A03.set(c02365zA00.A01);
            c02345x.A05(c02365zA00.A01);
        }
        if (c02335w == null && c02365zA00 != null && !TextUtils.isEmpty(c02365zA00.A00)) {
            return new C02335w(c02365zA00.A00, c02365zA00.A02, EnumC02325v.A05);
        }
        return c02335w;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 68);
        }
        return attributionId;
    }

    public static void A06(C02345x c02345x) {
        A02.set(c02345x.A02());
        A03.set(c02345x.A03());
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A07(C7N c7n) {
        long jA01;
        C02335w advertisingIdInfo;
        try {
            C02345x c02345x = new C02345x(c7n);
            A06(c02345x);
            if (A08()) {
                return;
            }
            C02335w advertisingIdInfo2 = A02.get();
            if (advertisingIdInfo2 != null && !TextUtils.isEmpty(advertisingIdInfo2.A03())) {
                jA01 = advertisingIdInfo2.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < IJ.A00(c7n)) {
                return;
            }
            if (IJ.A07(c7n)) {
                advertisingIdInfo = A01(c7n, A02(c7n, null, c02345x));
            } else {
                advertisingIdInfo = A02(c7n, A01(c7n, null), c02345x);
            }
            if (advertisingIdInfo != null && !TextUtils.isEmpty(advertisingIdInfo.A03())) {
                A02.set(advertisingIdInfo);
                c02345x.A04(advertisingIdInfo);
            }
        } catch (Throwable t) {
            c7n.A07().A9C(A04(12, 7, 6), C02717s.A1R, new C02727t(t));
        }
    }

    public static boolean A08() {
        boolean z = false;
        boolean updated = KV.A04();
        if (updated) {
            if (A01[0].length() != 23) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "OqjdKmMb";
            strArr[1] = "Sbvi0a9C0";
            String strA04 = A04(0, 12, 9);
            boolean updated2 = KV.A05(strA04);
            if (updated2) {
                A03.set(KV.A01(strA04));
                z = true;
            }
        }
        boolean zA04 = KV.A04();
        String[] strArr2 = A01;
        if (strArr2[5].charAt(29) != strArr2[4].charAt(29)) {
            A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
            if (!zA04) {
                return z;
            }
        } else {
            A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
            if (!zA04) {
                return z;
            }
        }
        String strA042 = A04(19, 13, 79);
        boolean updated3 = KV.A05(strA042);
        if (updated3) {
            String strA01 = KV.A01(strA042);
            AtomicReference<C02335w> atomicReference = A02;
            if (strA01 == null) {
                strA01 = A04(0, 0, 68);
            }
            atomicReference.set(new C02335w(strA01, false, EnumC02325v.A04));
            return true;
        }
        return z;
    }
}
