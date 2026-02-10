package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Gb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0467Gb {
    public static byte[] A07;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Uri A04;

    @Nullable
    public final String A05;

    @Nullable
    public final byte[] A06;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQ8, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP0, -128, Ev3Constants.Opcode.WRITE32};
    }

    public C0467Gb(Uri uri, long j, long j2, long j3, @Nullable String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    public C0467Gb(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    public C0467Gb(Uri uri, long j, long j2, @Nullable String str, int i) {
        this(uri, j, j, j2, str, i);
    }

    public C0467Gb(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i) {
        boolean z = true;
        HD.A03(j >= 0);
        HD.A03(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        HD.A03(z);
        this.A04 = uri;
        this.A06 = bArr;
        this.A01 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A05 = str;
        this.A00 = i;
    }

    public final boolean A02(int i) {
        return (this.A00 & i) == i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(A00(2, 9, 16));
        sb.append(this.A04);
        String strA00 = A00(0, 2, 66);
        sb.append(strA00);
        sb.append(Arrays.toString(this.A06));
        sb.append(strA00);
        sb.append(this.A01);
        sb.append(strA00);
        sb.append(this.A03);
        sb.append(strA00);
        sb.append(this.A02);
        sb.append(strA00);
        sb.append(this.A05);
        sb.append(strA00);
        sb.append(this.A00);
        sb.append(A00(11, 1, 92));
        return sb.toString();
    }
}
