package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.aI, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0987aI extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C01040u A00;
    public final /* synthetic */ JSONObject A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{7, 19, 4, 16, 20, 4, 15, 2, 24, Ev3Constants.Opcode.MOVEF_32, 2, 0, 17, 17, 8, 15, 6};
    }

    public C0987aI(C01040u c01040u, JSONObject jSONObject) {
        this.A00 = c01040u;
        this.A01 = jSONObject;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() throws InterruptedException {
        try {
            this.A00.A05.await();
            synchronized (this.A00.A02) {
                this.A00.A02.A0B(this.A01);
                this.A00.A06.countDown();
            }
        } catch (InterruptedException e) {
            this.A00.A03.A07().A9C(A00(0, 17, 116), C02717s.A1B, new C02727t(e));
        } catch (JSONException e2) {
            this.A00.A0M();
            this.A00.A03.A07().A9C(A00(0, 17, 116), C02717s.A1A, new C02727t(e2));
        }
    }
}
