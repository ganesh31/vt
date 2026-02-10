package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class FC extends AbstractC0991aM {
    public static byte[] A02;
    public static String[] A03 = {"EO73VH", "Qgz5bq7vpM6wgaeZrwJ0N", "K0RixItTLV229tIQ9volfY9Fr2yfBG4Z", "0XJd0xzB9RaoqzSBbOWrwbmO5Qd7B1Hm", "", "cDFQfUnzrKwrnb1BC8KnyL9IHyRAK9fC", "Q7Q0M0vYffDRrtcuJmKxnq", "hygqtGcON2Cep"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {14, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, -24, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, -24, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, -24, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, -24, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_8, 2, -24, -14, -17, -12, -15};
        if (A03[0].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "z2LBMWL3UZ6mgEOfq1wT6wdWGhdUBaxY";
        strArr[2] = "LNV6u0tAGiEAXpu6l5ZCQkq7c5KJBKxy";
        A02 = bArr;
    }

    static {
        A01();
        A04 = FC.class.getSimpleName();
    }

    public FC(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, Uri uri, Map<String, String> mExtraData, @Nullable C00960m c00960m, boolean z) {
        super(c0896Xc, interfaceC0514Ia, str, c00960m, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    @Nullable
    public final EnumC00890e A0A() {
        if (A0F(this.A00)) {
            return null;
        }
        try {
            KS.A0A(new KS(), ((AbstractC00900f) this).A00, KT.A00(this.A00.getQueryParameter(A00(25, 4, 35))), ((AbstractC00900f) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 101) + this.A00.toString();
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
