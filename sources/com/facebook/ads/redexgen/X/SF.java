package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public abstract class SF extends AbstractC0647Ni {
    public static byte[] A00;
    public static String[] A01 = {"tJRtfPKHoy7gQ0Hrrag4OkVDHQvHpM6e", "ntrk62ddU7J9c8B2GtO4dhepCrAVPpDV", "iQ54QNqjdD5kyZO2OLG", "4R7BJQoUCBFINf313UyvxR7fWPUp11Dk", "Ad2P", "mQFjJcGEaXO3GAoxmnr0yBCCZwtlhd6p", "65xONPI2i6gPpcf6kW2ve41HMoO1k057", "z69fhWo2iasYfVs3h6jnYZwontL4UpVs"};

    public static String A0C(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 94);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A00 = new byte[]{43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16};
    }

    public abstract void A0g();

    public abstract void A0h();

    public abstract void A0i();

    public abstract boolean A0j();

    public abstract boolean A0k();

    static {
        A0D();
    }

    public SF(C0651Nm c0651Nm, boolean z) {
        super(c0651Nm, z);
        if (IK.A0y(c0651Nm.A05())) {
            if (c0651Nm.A08() != null) {
                c0651Nm.A08().setCTAClickListener(getCtaButton());
            }
            getTitleDescContainer().setCTAClickListener(getCtaButton());
        }
    }

    public final void A0f() {
        if (IK.A0y(this.A06.A05()) && this.A06.A08() != null) {
            this.A06.A08().setCTAClickListener(getCtaButton());
        }
    }

    public void setAdDetailsClickListener(@Nullable ND nd) {
        if (IK.A0y(this.A06.A05()) && nd != null) {
            ViewOnClickListenerC0768Sa ctaButton = getCtaButton();
            if (A01[1].charAt(21) != 'h') {
                throw new RuntimeException();
            }
            A01[3] = "am5A0dIgunRuJRLaM18rzwVTPisxqXDR";
            nd.setOnClickListener(C0645Ng.A03(ctaButton, A0C(0, 9, 108)));
        }
    }

    public void setupNativeCtaExtension(C0677On c0677On) {
    }
}
