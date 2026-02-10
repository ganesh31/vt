package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class F1 extends AbstractC0961Zs implements Serializable {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772011L;

    static {
        A04();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16};
    }

    public F1(List<C1C> list) {
        super(list);
    }

    public static F1 A02(JSONObject jSONObject, C0896Xc c0896Xc) {
        F1 f1 = new F1(AbstractC0961Zs.A07(jSONObject, c0896Xc, new C0958Zp()));
        f1.A0q(jSONObject);
        f1.A0S(A03(0, 12, 67));
        return f1;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0C() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0D() {
        return 0;
    }
}
