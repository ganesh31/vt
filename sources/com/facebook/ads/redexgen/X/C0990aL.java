package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.aL, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0990aL extends AbstractC00900f {
    public static byte[] A02;
    public static String[] A03 = {"jy5CHS8ciK95qvgyZPKNzTZ", "EsJYGwS5VmRo2OpDKfhEPxAAyWa", "TXamSNcIJ7UnME9", "aAqXHcETEDrJIQ0", "iKc7fPJ", "AeuUMR7bsIhvkygvb", "MOi5LCZvXht1yXQHfTxaoFALkw", "2sehTzR2RD89PLQKMZ0CUhyomJdrMDfZ"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32};
        String[] strArr = A03;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A03[5] = "wR51MZdRiuTx9tajcMEJR1ABXy";
        A02 = bArr;
    }

    static {
        A01();
        A04 = C0990aL.class.getSimpleName();
    }

    public C0990aL(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, Uri uri, Map<String, String> mExtraData) {
        super(c0896Xc, interfaceC0514Ia, str);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    public final void A0C() {
        EnumC0516Ic enumC0516Ic = EnumC0516Ic.A05;
        String queryParameter = this.A00.getQueryParameter(A00(0, 8, 58));
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                enumC0516Ic = EnumC0516Ic.values()[Integer.valueOf(queryParameter).intValue()];
            } catch (Exception unused) {
            }
        }
        super.A01.A9O(this.A02, this.A01, this.A00.getQueryParameter(A00(8, 4, 95)), enumC0516Ic);
    }
}
