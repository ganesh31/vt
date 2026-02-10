package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02235m {
    public static byte[] A07;
    public static String[] A08 = {"QC6ROF3GbFPL6U2BchtfuOIlWA", "mAXyphBg0ZoA2", "nmk1i7vNQUMlLTVPnMJLcVhB6M", "xf2dPS9SncVtV17kxTxgHOfrSuJpis3", "Y24xgR3", "pU5dMF2zEzzc2yzou8JPWDE5BQxzeO1x", "dnQEZ1usH0f6s5VsA3sVBX2XHmBfQenJ", "5qnsTvKOcggfe9NlhRnI8aAzom1PIzJ"};
    public final Handler A00;
    public final InterfaceC02225l A01;
    public final C6M A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, 0, 31, 18, 19, 25};
    }

    static {
        A07();
    }

    public C02235m(C6M c6m, JSONObject jSONObject, String str, String str2, boolean z, InterfaceC02225l interfaceC02225l) {
        this.A02 = c6m;
        this.A05 = jSONObject;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = z && A0A(this.A05);
        this.A01 = interfaceC02225l;
        this.A00 = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z, C02215k c02215k) {
        String strA03 = A03(6, 4, 28);
        String strA032 = A03(15, 5, 66);
        String strA033 = A03(10, 5, 52);
        if (z) {
            boolean zEquals = strA033.equals(c02215k.A02);
            if (A08[6].charAt(22) == 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[3] = "Ngd5gA2SMQ4Pqx2mjoy1oHjbJUKCicI";
            strArr[7] = "LorLYeRbgteEMpgZiQ82pTGbH7n24yI";
            if (zEquals) {
                this.A02.A0c(new C6K(c02215k.A03, -1, -1, this.A04, this.A03));
                return;
            } else if (strA032.equals(c02215k.A02)) {
                this.A02.A0Z(new C6I(c02215k.A03, this.A04, this.A03));
                return;
            } else {
                if (!strA03.equals(c02215k.A02)) {
                    return;
                }
                this.A02.A0Y(new C6I(c02215k.A03, this.A04, this.A03));
                return;
            }
        }
        if (strA033.equals(c02215k.A02)) {
            this.A02.A0b(new C6K(c02215k.A03, -1, -1, this.A04, this.A03));
        } else if (strA032.equals(c02215k.A02)) {
            this.A02.A0a(new C6I(c02215k.A03, this.A04, this.A03));
        } else {
            if (!strA03.equals(c02215k.A02)) {
                return;
            }
            this.A02.A0X(new C6I(c02215k.A03, this.A04, this.A03));
        }
    }

    public static boolean A0A(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has(A03(0, 6, 29));
    }

    public final void A0B() {
        if (!this.A06) {
            this.A01.AAE();
        }
        LQ.A06.execute(new C0914Xu(this));
    }
}
