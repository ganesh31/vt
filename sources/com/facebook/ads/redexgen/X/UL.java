package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;

/* loaded from: assets/audience_network.dex */
public class UL implements InterfaceC0723Qh {
    public static byte[] A02;
    public final /* synthetic */ C0895Xb A00;
    public final /* synthetic */ InterfaceC0721Qf A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_BUTTON, -106, -105, -108, Ev3Constants.Opcode.TIMER_READ, -127, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP1};
    }

    public UL(InterfaceC0721Qf interfaceC0721Qf, C0895Xb c0895Xb) {
        this.A01 = interfaceC0721Qf;
        this.A00 = c0895Xb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0723Qh
    public final void A3v() {
        try {
            IK.A0P(this.A00).A2M(this.A01.A6P().optJSONObject(A00(0, 14, 2)));
        } catch (JSONException e) {
            this.A00.A07().A3S(e);
        }
    }
}
