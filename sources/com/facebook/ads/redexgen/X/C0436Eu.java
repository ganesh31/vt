package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Eu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0436Eu extends AbstractC0961Zs implements Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = {"lNfLNH12lo092G91EOzeY1GmrD7sd3LT", "IfriMLumcJB6cDz8CdV53z8mw", "VqAXCxmiQObdbt99qEtF0Khtp", "Er74lg0w9IOdrBN2LYFe3VajafM65LKV", "PApxnlfYZYjRi2lMOUBi6X3WbwZz37rL", "HRTNeezFOCXWn2GXnxOdBfrunSk2O2aN", "VET24gqvkOE8n1LMNVzexbAvR8qySpIp", "2OknKa0ZFArae7oBhfBaswv35Z02O68Z"};
    public static final long serialVersionUID = 2751287062553772011L;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LTEQ32, 127, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT32};
    }

    static {
        A04();
    }

    public C0436Eu(List<C1C> list) {
        super(list);
    }

    public static C0436Eu A02(JSONObject jSONObject, C0896Xc c0896Xc) {
        C0436Eu c0436Eu = new C0436Eu(AbstractC0961Zs.A07(jSONObject, c0896Xc, new C0956Zn()));
        c0436Eu.A0q(jSONObject);
        c0436Eu.A0S(A03(0, 14, 8));
        return c0436Eu;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0C() {
        if (!A0Y()) {
            if (A0h().A0D().A06() != null) {
                return 1;
            }
            return 0;
        }
        String[] strArr = A01;
        if (strArr[2].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A01[3] = "Avc54I4RohpfVXuEjhFSHVQISVBIYsCd";
        return 3;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0D() {
        return A0h().A0D().A04();
    }
}
