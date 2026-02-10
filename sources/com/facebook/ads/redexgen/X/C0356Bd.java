package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Bd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0356Bd {
    public static byte[] A02;
    public static String[] A03 = {"Gbswf2Oe9t45f6fRXzJLdAUlgQT", "ILNBZUp42FM6TmLhILZx0TrWlxeoP8dK", "KU", "J93uRO2wcICtg9xFmL1Wq8rEF85pJV62", "WBJuDd9qSYCq15FLuSiwKDay7Pd8LUVo", "UmX4zZlFAFbztGwQ3UKbr8sh4otzaxWO", "w0DdKfGqK3izgJmDnX6HRUGA0zrElZm3", "IS4KApUzDZfogKvNlWTv5mOgPbEmupwQ"};
    public final C0358Bf A00;
    public final C0358Bf A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A03;
            if (strArr[3].charAt(12) != strArr[6].charAt(12)) {
                break;
            }
            A03[1] = "eICKKIbMZhBsAVWt1kLewwmF6yp8rXBH";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 117);
            if (A03[5].charAt(24) != '4') {
                break;
            }
            String[] strArr2 = A03;
            strArr2[3] = "G7JsKoOQIIowgLRlO4ILFQyuaNQJNquj";
            strArr2[6] = "vJABouZitnLUgZWdQ8VJmHv3StFvgqBT";
            bArrCopyOfRange[i4] = b;
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{-65, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -22, -10};
    }

    static {
        A01();
    }

    public C0356Bd(C0358Bf c0358Bf) {
        this(c0358Bf, c0358Bf);
    }

    public C0356Bd(C0358Bf c0358Bf, C0358Bf c0358Bf2) {
        this.A00 = (C0358Bf) HD.A01(c0358Bf);
        this.A01 = (C0358Bf) HD.A01(c0358Bf2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0356Bd c0356Bd = (C0356Bd) obj;
        return this.A00.equals(c0356Bd.A00) && this.A01.equals(c0356Bd.A01);
    }

    public final int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public final String toString() {
        String strA00;
        StringBuilder sb = new StringBuilder();
        sb.append(A00(2, 1, 26));
        sb.append(this.A00);
        if (this.A00.equals(this.A01)) {
            strA00 = A00(0, 0, 116);
        } else {
            strA00 = A00(0, 2, 30) + this.A01;
        }
        sb.append(strA00);
        sb.append(A00(3, 1, 36));
        return sb.toString();
    }
}
