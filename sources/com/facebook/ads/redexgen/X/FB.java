package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class FB extends AbstractC0991aM {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, 28, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQF, 28, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, 28, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, 28, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ8, 6, 28, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8};
    }

    static {
        A01();
        A03 = FB.class.getSimpleName();
    }

    public FB(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, Uri uri, Map<String, String> mExtraData, @Nullable C00960m c00960m, boolean z) {
        super(c0896Xc, interfaceC0514Ia, str, c00960m, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    @Nullable
    public final EnumC00890e A0A() {
        try {
            KS.A09(new KS(), ((AbstractC00900f) this).A00, KT.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC00900f) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 115) + this.A00.toString();
            return EnumC00890e.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0991aM
    public final void A0D() {
        EnumC00890e enumC00890eA0A = null;
        if (((AbstractC0991aM) this).A02) {
            enumC00890eA0A = A0A();
        }
        A0E(this.A01, enumC00890eA0A);
    }
}
