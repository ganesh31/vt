package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ja, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0540Ja {
    public static byte[] A0E;
    public static String[] A0F = {"D9utVieqpHmzq", "1reJ20tywIkt8c03XFg68iFkPgUpcQh9", "1hiVgm3FzyAWthqubctijKn7iSl8t7OZ", "2MGbhVYWK6vnLzanQZMPK5FLJbU6N2Mg", "tHlP6Jv5sj70nCQXOaNATx3kiWqPf1Tp", "kSrICwDX6P2QTtBsWrInLj9wi3Ca9feR", "Z5GcmA6HHHf7tKUPWv2sbOMAsuTj15Gl", "CZogAanemwBaq"};
    public int A00;
    public C7N A01;
    public JF A02;

    @Nullable
    public C0584Kx A03;

    @Nullable
    public String A04;

    @Nullable
    public String A05;
    public String A06;

    @Nullable
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final AdPlacementType A0B;
    public final JK A0C;

    @Nullable
    public final String A0D;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0E = new byte[]{-69, -68, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.ARRAY_READ, -72, -67, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, 18, 21, Ev3Constants.Opcode.MOVE8_8, 35, 22, Ev3Constants.Opcode.OR16, 32, 35, Ev3Constants.Opcode.AND16, 26, 31, 24, Ev3Constants.Opcode.MOVE8_8, 20, 32, 31, 23, 26, 24, Ev3Constants.Opcode.MOVE8_8, 29, 18, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, 21, 18, Ev3Constants.Opcode.AND16, 22, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, 26, 30, 22, 10, 17, 12, 39, 17, 12, -32, -25, -30, -3, -14, -25, -21, -29, -3, -14, -19, -23, -29, -20, -29, -20, -23, -27, -18, -12, -1, -14, -27, -15, -11, -27, -13, -12, -1, -23, -28, -73, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, -75, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, -23, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE32, -23, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE32, 11, 30, 26, 24, 7, Ev3Constants.Opcode.AND16, 14, 15, 20, 26, 25, -16, -19, -15, -17, -16, -4, -5, -10, -8, -13, -65, -70, -68, -73, Ev3Constants.Opcode.COM_TEST, -68, Ev3Constants.Opcode.ARRAY_WRITE, -73, -67, -4, 6, 18, 0, 8, -1, 7, -4, 18, -12, -9, 18, -8, 11, 3, -8, 5, -4, -8, 1, -10, -8, -14, -18, 6, -7, -20, -6, -5, -7, -16, -22, -5, -20, -21, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ32, -33, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, -24, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, 22, 29, 21, 39, 9, 12, 27, 39, 26, 13, 25, 29, 13, 27, 28, 13, 12, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, -101, -99, -97, Ev3Constants.Opcode.OUTPUT_POLARITY, -97, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -71, Ev3Constants.Opcode.OUTPUT_STOP, -98, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY, -74, -72, -70, Ev3Constants.Opcode.ARRAY_WRITE, -70, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MEMORY_USAGE, -70, 39, 26, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, 26, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, 30, Ev3Constants.Opcode.OR32, 26, 28, 29, 10, 12, 20, Ev3Constants.Opcode.XOR8, 29, 27, 10, 12, 14, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, -57, -68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.ARRAY_APPEND, -65, 14, -1, 13, 14, 25, 7, 9, -2, -1, -30, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITEF, -33, Ev3Constants.Opcode.COM_GET};
    }

    static {
        A02();
    }

    public C0540Ja(C7N c7n, String str, @Nullable C0584Kx c0584Kx, JF jf, @Nullable String str2, int i, boolean z, boolean z2, JK jk, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.A01 = c7n;
        this.A06 = str;
        this.A03 = c0584Kx;
        this.A02 = jf;
        this.A0D = str2;
        this.A00 = i;
        this.A0A = z;
        this.A08 = z2;
        this.A0C = jk;
        this.A0B = jf.A04();
        this.A07 = str3;
        this.A05 = str4;
        this.A04 = str5;
    }

    private long A00() {
        SharedPreferences sharedPreferencesA00 = C0550Jm.A00(this.A01);
        String strA01 = A01(173, 17, 50);
        String string = sharedPreferencesA00.getString(strA01, A01(0, 0, 83));
        if (string == null) {
            return 0L;
        }
        String string2 = Locale.getDefault().toString();
        if (A0F[5].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[7] = "UbRIo10SAcnK0";
        strArr[0] = "rMKDtS17rDD7f";
        if (string.equals(string2)) {
            return C2E.A00(this.A01.A01()).A09();
        }
        sharedPreferencesA00.edit().putString(strA01, Locale.getDefault().toString()).apply();
        return 0L;
    }

    private void A03(Map<String, String> params, String str, String str2) {
        params.put(str, str2);
    }

    public final int A04() {
        return this.A00;
    }

    public final JF A05() {
        return this.A02;
    }

    @Nullable
    public final C0584Kx A06() {
        return this.A03;
    }

    public final String A07() {
        return this.A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> A08(java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0540Ja.A08(java.util.Map):java.util.Map");
    }
}
