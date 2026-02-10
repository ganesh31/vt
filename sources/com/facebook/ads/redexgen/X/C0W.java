package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.0W, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C0W {
    public static byte[] A02;
    public final C0X A00;
    public final String A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, -57, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY};
    }

    public C0W(C0X c0x, String str) {
        this.A00 = c0x;
        this.A01 = str;
    }

    public final void A02(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(A00(0, 7, 21) + this.A00.getName(), this.A01);
        } catch (JSONException unused) {
        }
    }
}
