package com.facebook.ads.redexgen.X;

import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.Thread;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02627i implements Thread.UncaughtExceptionHandler {
    public static byte[] A04;
    public final C0895Xb A00;
    public final InterfaceC02687p A01;
    public final Thread.UncaughtExceptionHandler A02;
    public final Map<String, String> A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.XOR32, 28, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTF, 11, 7, 5, Ev3Constants.Opcode.CP_LT32, 14, 9, 11, 13, 10, 7, 7, 3, Ev3Constants.Opcode.CP_LT32, 9, 12, 27, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, 20, 18, 5, 19, 30, 23, 2, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32};
    }

    public C02627i(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C0895Xb c0895Xb, InterfaceC02617h interfaceC02617h) {
        this(uncaughtExceptionHandler, c0895Xb, interfaceC02617h, C02697q.A00());
    }

    public C02627i(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C0895Xb c0895Xb, InterfaceC02617h interfaceC02617h, InterfaceC02687p interfaceC02687p) {
        this.A02 = uncaughtExceptionHandler;
        if (c0895Xb != null) {
            this.A00 = c0895Xb;
            this.A03 = interfaceC02617h.A7g(c0895Xb);
            this.A01 = interfaceC02687p;
            return;
        }
        throw new IllegalArgumentException(A00(2, 15, 82));
    }

    public static void A02() {
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable unused) {
        }
        try {
            System.exit(10);
        } catch (Throwable unused2) {
        }
    }

    private void A03(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A02;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            A02();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            String strA03 = L3.A03(this.A00, th);
            if (!TextUtils.isEmpty(strA03)) {
                String stackTraceString = A00(17, 16, 41);
                if (strA03.contains(stackTraceString)) {
                    Map<String, String> mapA02 = new C02607g(strA03, this.A03).A02();
                    String strA00 = A00(38, 7, 38);
                    String stackTraceString2 = A00(33, 5, 101);
                    mapA02.put(strA00, stackTraceString2);
                    Throwable thA00 = AbstractRunnableC0552Jo.A00();
                    String strA002 = A00(45, 12, 98);
                    if (thA00 != th) {
                        String stackTraceString3 = A00(0, 1, 91);
                        mapA02.put(strA002, stackTraceString3);
                    } else {
                        String stackTraceString4 = A00(1, 1, 108);
                        mapA02.put(strA002, stackTraceString4);
                    }
                    this.A01.AG9(new C02757w(this.A00.A08().A01(), this.A00.A08().A02(), mapA02), this.A00);
                    if (IK.A1Z(this.A00)) {
                        IK.A0c(this.A00);
                    }
                }
            }
        } catch (Exception unused) {
        }
        A03(thread, th);
    }
}
