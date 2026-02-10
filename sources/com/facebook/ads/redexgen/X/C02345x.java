package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02345x {
    public static byte[] A01;
    public SharedPreferences A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, -20, Ev3Constants.Opcode.MAILBOX_TEST, -24, -22, -33, -23, -33, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, -65, Ev3Constants.Opcode.MAILBOX_READ, -32, -13, -13, -15, -24, -31, -12, -13, -24, -18, -19, Ev3Constants.Opcode.READ8, -29, 1, -1, 1, 6, 3, -14, -15, -16, -4, -6, -69, -13, -18, -16, -14, -17, -4, -4, -8, -69, -18, -15, 0, -69, -10, -15, -13, -18, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_REMOVE, -31, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY, -33, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET};
    }

    public C02345x(C7N c7n) {
        this.A00 = c7n.getSharedPreferences(ProcessUtils.getProcessSpecificName(A00(33, 21, 63), c7n), 0);
    }

    public final C02335w A02() {
        SharedPreferences sharedPreferences = this.A00;
        String strA00 = A00(0, 13, 40);
        if (sharedPreferences.contains(strA00)) {
            String string = this.A00.getString(strA00, A00(0, 0, 80));
            SharedPreferences sharedPreferences2 = this.A00;
            String advertiserId = A00(54, 15, 31);
            boolean z = sharedPreferences2.getBoolean(advertiserId, false);
            SharedPreferences sharedPreferences3 = this.A00;
            String advertiserId2 = A00(26, 7, 80);
            long cacheTS = sharedPreferences3.getLong(advertiserId2, -1L);
            return new C02335w(string, z, EnumC02325v.A09, cacheTS);
        }
        return C02335w.A00();
    }

    public final String A03() {
        return this.A00.getString(A00(13, 13, 49), A00(0, 0, 80));
    }

    public final void A04(C02335w c02335w) {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        editorEdit.putString(A00(0, 13, 40), c02335w.A03());
        editorEdit.putBoolean(A00(54, 15, 31), c02335w.A04());
        editorEdit.putLong(A00(26, 7, 80), c02335w.A01());
        editorEdit.apply();
    }

    public final void A05(String str) {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        editorEdit.putString(A00(13, 13, 49), str);
        editorEdit.apply();
    }
}
