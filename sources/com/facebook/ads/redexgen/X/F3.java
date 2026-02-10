package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class F3 extends AbstractC0961Zs {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A04();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP0, -107};
    }

    public F3(List<C1C> list) {
        super(list);
    }

    public static F3 A02(JSONObject jSONObject, C0896Xc c0896Xc) {
        F3 f3 = new F3(AbstractC0961Zs.A07(jSONObject, c0896Xc, new C0960Zr()));
        f3.A0q(jSONObject);
        f3.A0S(A03(0, 6, 27));
        return f3;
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
