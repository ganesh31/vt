package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class ZU implements Jc {
    public static byte[] A0E;
    public static String[] A0F = {"Um", "5O6Pi5UhekEiJBNtL2", "ByBiFstlzS", "VNZICTTmM6bBZ", "I3ykA2cHAONkN", "xnUs6VMzToWHuFoC", "Qkjm3fg24P6DD7pmZ7L4neN1zLjqdukp", "LFB8Dcv49A6aPeUL"};

    @Nullable
    public InterfaceC01281s A00;
    public C8A A01;

    @Nullable
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;

    @Nullable
    public final AdSize A06;
    public final C01020s A07;
    public final C0896Xc A08;
    public final InterfaceC0514Ia A09;
    public final JF A0A;
    public final C0542Jd A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0F[2].length() != 10) {
                throw new RuntimeException();
            }
            A0F[1] = "uoxYJqIRleds8fPMMv";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 87);
            i4++;
        }
    }

    public static void A05() {
        byte[] bArr = {Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, -14, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, -14, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR, -14, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_F};
        if (A0F[0].length() != 2) {
            throw new RuntimeException();
        }
        A0F[1] = "dKV76OJFyRmVPWeRzZ";
        A0E = bArr;
    }

    static {
        A05();
        LN.A02();
    }

    public ZU(C0896Xc c0896Xc, String str, JF jf, @Nullable AdSize adSize, int i) {
        this.A08 = c0896Xc;
        this.A0D = str;
        this.A0A = jf;
        this.A06 = adSize;
        this.A04 = i;
        this.A0B = new C0542Jd(this.A08);
        this.A0B.A0P(this);
        this.A07 = new C01020s();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new C0424Ei(this);
        this.A09 = c0896Xc.A09();
        DynamicLoaderFactory.makeLoader(this.A08).getInitApi().onAdLoadInvoked(this.A08);
    }

    private List<C0976a7> A04() {
        C8A c8a = this.A01;
        ArrayList arrayList = new ArrayList(c8a.A02());
        for (AnonymousClass88 anonymousClass88A04 = c8a.A04(); anonymousClass88A04 != null; anonymousClass88A04 = c8a.A04()) {
            InterfaceC00970n interfaceC00970nA00 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
            if (interfaceC00970nA00 != null && interfaceC00970nA00.A7L() == AdPlacementType.NATIVE) {
                C0976a7 nativeAdapter = (C0976a7) interfaceC00970nA00;
                nativeAdapter.A0L(this.A08, new C0425Ej(this, arrayList, nativeAdapter), this.A09, new C01261q(anonymousClass88A04.A04(), c8a.A05(), this.A0D, c8a.A05().A0C()), C0808Tp.A0K());
            }
        }
        return arrayList;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        try {
            JK jk = new JK(this.A08, null, null, null);
            C0896Xc c0896Xc = this.A08;
            String str = this.A0D;
            AdSize adSize = this.A06;
            this.A0B.A0O(new C0540Ja(c0896Xc, str, adSize != null ? new C0584Kx(adSize.getWidth(), this.A06.getHeight()) : null, this.A0A, null, this.A04, AdSettings.isTestMode(this.A08), AdSettings.isMixedAudience(), jk, L3.A01(IK.A0I(this.A08)), this.A02, null));
        } catch (JB e) {
            AAv(JA.A02(e));
        }
    }

    public final void A08(InterfaceC01281s interfaceC01281s) {
        this.A00 = interfaceC01281s;
    }

    public final void A09(String str) {
        this.A02 = str;
    }

    public final boolean A0A() {
        C8A c8a = this.A01;
        return c8a == null || c8a.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final void AAv(JA ja) {
        if (this.A03) {
            this.A05.postDelayed(this.A0C, 1800000L);
        }
        InterfaceC01281s interfaceC01281s = this.A00;
        if (A0F[2].length() != 10) {
            throw new RuntimeException();
        }
        A0F[2] = "yGn7NPCZVX";
        if (interfaceC01281s != null) {
            interfaceC01281s.AAv(ja);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final void ACh(C0796Tc c0796Tc) {
        C8A c8aA00 = c0796Tc.A00();
        if (c8aA00 != null) {
            if (this.A03) {
                long jA0A = c8aA00.A05().A0A();
                if (jA0A == 0) {
                    jA0A = 1800000;
                }
                this.A05.postDelayed(this.A0C, jA0A);
            }
            this.A01 = c8aA00;
            List<C0976a7> listA04 = A04();
            if (this.A00 != null) {
                if (listA04.isEmpty()) {
                    this.A00.AAv(JA.A01(AdErrorType.NO_FILL, A03(0, 0, 68)));
                    return;
                } else {
                    this.A00.ABq(listA04);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException(A03(0, 24, 123));
    }
}
