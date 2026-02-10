package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class NI {
    public static byte[] A09;

    @Nullable
    public NH A00;
    public boolean A01;
    public boolean A02;
    public final C0896Xc A03;
    public final InterfaceC0514Ia A04;
    public final LD A05;
    public final InterfaceC0596Lj A06;

    @Nullable
    public final QA A07;
    public final String A08;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A09 = new byte[]{31, 8, 29, 30, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, 31, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, 16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, 23, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, 23, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.RL8};
    }

    public NI(C0896Xc c0896Xc, String str, @Nullable QA qa, LD ld, InterfaceC0514Ia interfaceC0514Ia) {
        this.A01 = true;
        this.A03 = c0896Xc;
        this.A08 = str;
        this.A07 = qa;
        this.A05 = ld;
        this.A04 = interfaceC0514Ia;
        this.A06 = new C0769Sb(this);
    }

    public NI(C0896Xc c0896Xc, String str, @Nullable QA qa, LD ld, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0596Lj interfaceC0596Lj) {
        this.A01 = true;
        this.A03 = c0896Xc;
        this.A08 = str;
        this.A07 = qa;
        this.A05 = ld;
        this.A04 = interfaceC0514Ia;
        this.A06 = interfaceC0596Lj;
    }

    public static void A03(C0896Xc c0896Xc, @Nullable QA qa, LD ld, InterfaceC0514Ia interfaceC0514Ia, C1M c1m, String str) {
        AbstractC00900f abstractC00900fA01 = C00910g.A01(c0896Xc, interfaceC0514Ia, str, KT.A00(c1m.A05()), new NA().A03(qa).A02(ld).A05(), false, false);
        if (abstractC00900fA01 != null) {
            abstractC00900fA01.A0A();
        }
    }

    private void A05(String str, String str2, Map<String, String> extraData) {
        this.A04.A9a(str, extraData);
        Kj.A00(new NF(this, extraData, str, str2), new NG(this, str, extraData), ActivityUtils.A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(String str, String str2, Map<String, String> map) {
        String strA01 = A01(0, 22, 52);
        try {
            AbstractC00900f abstractC00900fA01 = C00910g.A01(this.A03, this.A04, str, KT.A00(str2), new NA(map).A03(this.A07).A02(this.A05).A05(), this.A01, this.A02);
            if (abstractC00900fA01 != null) {
                abstractC00900fA01.A0C();
            }
            if (this.A00 != null) {
                this.A00.AAe();
            }
            this.A06.A3t(this.A08);
        } catch (ActivityNotFoundException e) {
            Log.e(strA01, A01(44, 20, 100) + str2, e);
        } catch (Exception e2) {
            Log.e(strA01, A01(22, 22, 95), e2);
        }
    }

    public final void A07(NH nh) {
        this.A00 = nh;
    }

    public final void A08(String str, String str2, Map<String, String> extraData) {
        new C0522Ii(str, this.A04).A04(EnumC0521Ih.A0J, null);
        if (this.A05.A09(this.A03)) {
            this.A04.A98(str, extraData);
        } else if (IK.A1B(this.A03)) {
            A05(str, str2, extraData);
        } else {
            A06(str, str2, extraData);
        }
    }

    public final void A09(boolean z) {
        this.A02 = z;
    }

    public final void A0A(boolean z) {
        this.A01 = z;
    }
}
