package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public class SA implements OD {
    public static byte[] A01;
    public final /* synthetic */ C03008w A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MAILBOX_OPEN};
    }

    public SA(C03008w c03008w) {
        this.A00 = c03008w;
    }

    @Override // com.facebook.ads.redexgen.X.OD
    public final void AD0(String str, JSONObject jSONObject) {
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AFS();
            if (IK.A1Q(this.A00.A07)) {
                this.A00.A07.A0A().AAg();
            }
        }
        this.A00.A0F.A0h(str, jSONObject);
    }
}
