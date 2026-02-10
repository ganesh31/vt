package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.6D, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6D {
    public static byte[] A03;
    public static String[] A04 = {"fwnF9NqGlDDvd3tmLjHzlBLQ0vKEWHbi", "JyVh64c57ZQhNNoyVwIaBwBMCWCp47TX", "NiVjB9zhlvCIBmozr5iuMf4XPmRpTykj", "aMEAUKQnrJbxe7", "r8tEg4U8ig5A4Tipsx9WF382DZkzVk0N", "", "NXFd2c7X4J9ga52f6GNSRbndM6EeYerJ", "Iv2mUp4tdjLGTNz"};
    public static final AtomicBoolean A05;

    @Nullable
    public C0895Xb A00;

    @Nullable
    public String A01;

    @VisibleForTesting
    public final C0583Kw A02 = new C0583Kw(300000000000L, new C0903Xj(this));

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT16};
    }

    static {
        A04();
        A05 = new AtomicBoolean(false);
    }

    public static C8K A00(C0895Xb c0895Xb) {
        if (IK.A0z(c0895Xb)) {
            return C8L.A01(A01(0, 6, 104), A01(18, 12, 67), A01(6, 12, 63));
        }
        C8K c8kA00 = C8L.A00();
        String[] strArr = A04;
        if (strArr[2].charAt(0) != strArr[6].charAt(0)) {
            throw new RuntimeException();
        }
        A04[0] = "UkANKLN4N59lG96lj5R5seL3Uvk1PYyc";
        return c8kA00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C0895Xb c0895Xb;
        synchronized (this) {
            c0895Xb = this.A00;
        }
        if (c0895Xb == null) {
            return;
        }
        String strA7l = C8N.A00().A01(c0895Xb, true).A7l(A00(c0895Xb));
        synchronized (this) {
            this.A01 = strA7l;
        }
    }

    public static void A03() {
        A05.set(true);
    }

    public final synchronized String A06(C0895Xb c0895Xb) {
        this.A00 = c0895Xb;
        this.A00.A07().A9i();
        if (this.A00.A06().AFD() || ((A05.get() && IK.A1S(this.A00)) || this.A01 == null)) {
            A02();
            this.A02.A04().A03();
            A05.set(false);
        }
        this.A02.A06();
        return this.A01;
    }

    public final void A07() {
        this.A02.A05();
    }
}
