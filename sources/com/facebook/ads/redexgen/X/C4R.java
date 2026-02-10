package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.4R, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C4R extends C0478Go implements InterfaceC0468Gd {
    public static byte[] A01;
    public boolean A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS};
    }

    public final synchronized void A06() {
        this.A00 = true;
    }

    public final synchronized boolean A07(AtomicReference<JSONObject> fingerprint, AtomicReference<JSONObject> atomicReference) {
        if (A8r()) {
            if (!this.A00) {
                atomicReference.set(A6n());
                return false;
            }
            fingerprint.set(A6P());
            atomicReference.set(A6n());
            this.A00 = false;
            return true;
        }
        throw new IllegalStateException(A00(0, 16, 62));
    }
}
