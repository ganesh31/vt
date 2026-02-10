package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* renamed from: com.facebook.ads.redexgen.X.a9, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0978a9 implements InterfaceC00970n, InterfaceC01121c {
    public static byte[] A0B;
    public static String[] A0C = {"PgLDGrk3t3a26fQCrT3IpIrRB5PMNBKm", "uls9HIPpriPjzjIXJVTR7HWmS4IMGzWu", "f2YRmtND2fanruA3kJYGXgN9aGwgjawI", "EZdssni07U2TMPMup9RmA63S0tAhTBNo", "xilKUxawUAlWzUTJOedtCKHAHwNBDRxA", "SxIuirRfQS0L7ik0LzQXw", "dF8CYh", "NQmOIXzIEfwTEqDrM9Z7TuMEUTKSiMNX"};
    public long A00;
    public RewardData A01;
    public InterfaceC01070x A02;
    public C01080y A03;
    public C01131d A04;
    public C0896Xc A05;
    public String A06;

    @Nullable
    public String A07;
    public String A08;
    public boolean A09;
    public final String A0A = UUID.randomUUID().toString();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT16, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, 35, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, 35, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, 27, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, 12, 16, 29, 31, 25, 17, 25, 18, 8, Ev3Constants.Opcode.MOVE16_16, 24, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, 32, 11, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.XOR32, 15, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_16, 6, 17, 5, 1, 17, 7, 0, 32, 29, 25, 17, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, 30, 1, 13, 31, Ev3Constants.Opcode.MOVEF_8, 17, 24, 13, 39, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, 39};
        if (A0C[1].charAt(29) == 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "6qgGoSyjmuhDFT94hunOHzgd3UUS7LMQ";
        strArr[0] = "q1PjRK7gg6WFD8n4pAFO870HLaNMi7ir";
        A0B = bArr;
    }

    static {
        A05();
    }

    private int A00() {
        WindowManager windowManager = (WindowManager) this.A05.getSystemService(A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE, 6, 88));
        int rotation = windowManager.getDefaultDisplay().getRotation();
        NB adOrientation = A02();
        if (adOrientation == NB.A06) {
            return -1;
        }
        if (adOrientation == NB.A04) {
            if (rotation != 2 && rotation != 3) {
                return 0;
            }
            int rotation2 = A0C[1].charAt(29);
            if (rotation2 == 103) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "WCZdwi0h9oyTFk4ywD5LtkOxTOpQ29Yc";
            strArr[7] = "4yy96Y2PoNFTEE84mLwUlYETryPZgGhE";
            return 8;
        }
        if (rotation != 2) {
            return 1;
        }
        return 9;
    }

    private final EnumC0548Jj A01() {
        return this.A04.A0C();
    }

    private NB A02() {
        return this.A04.A0D();
    }

    private void A04() {
        this.A09 = true;
    }

    private void A06(Intent intent) {
        C01131d c01131d = this.A04;
        RewardData rewardData = this.A01;
        c01131d.A0G(intent, rewardData, P5.A03(rewardData, this.A0A, this.A06));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A07(com.facebook.ads.redexgen.X.C0896Xc r8, com.facebook.ads.redexgen.X.InterfaceC01070x r9, com.facebook.ads.redexgen.X.C01261q r10, java.util.EnumSet<com.facebook.ads.CacheFlag> r11, @androidx.annotation.Nullable java.lang.String r12) {
        /*
            r7 = this;
            com.facebook.ads.redexgen.X.1d r3 = new com.facebook.ads.redexgen.X.1d
            r3.<init>(r8, r10, r7, r12)
            boolean r0 = com.facebook.ads.redexgen.X.IK.A0q(r8)
            if (r0 == 0) goto L55
            com.facebook.ads.redexgen.X.Xc r5 = r7.A05
            org.json.JSONObject r1 = r10.A03()
            java.lang.String r0 = r3.A0E()
            com.facebook.ads.redexgen.X.0i r6 = com.facebook.ads.redexgen.X.C00940j.A01(r8, r1, r0)
            com.facebook.ads.redexgen.X.Ia r4 = r8.A09()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0978a9.A0C
            r0 = 3
            r1 = r2[r0]
            r0 = 7
            r2 = r2[r0]
            r0 = 11
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L37
        L31:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L37:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0978a9.A0C
            java.lang.String r1 = "TkuXboGIr4gI6uBXxoSPLVsF8oObr4N9"
            r0 = 2
            r2[r0] = r1
            boolean r0 = com.facebook.ads.redexgen.X.C00940j.A06(r5, r6, r4)
            if (r0 == 0) goto L55
            com.facebook.ads.redexgen.X.Xc r0 = r7.A05
            com.facebook.ads.redexgen.X.0R r0 = r0.A0E()
            r0.A44()
            com.facebook.ads.redexgen.X.0x r1 = r7.A02
            com.facebook.ads.AdError r0 = com.facebook.ads.AdError.NO_FILL
            r1.ABI(r7, r0)
            return
        L55:
            r7.A04 = r3
            r3.A0H(r8, r11)
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0978a9.A0C
            r0 = 3
            r1 = r2[r0]
            r0 = 7
            r2 = r2[r0]
            r0 = 11
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L6f
            goto L31
        L6f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0978a9.A0C
            java.lang.String r1 = "78EqxHXjdVB4uq4fqkQnSqdXUgUnX7wU"
            r0 = 1
            r2[r0] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0978a9.A07(com.facebook.ads.redexgen.X.Xc, com.facebook.ads.redexgen.X.0x, com.facebook.ads.redexgen.X.1q, java.util.EnumSet, java.lang.String):void");
    }

    private void A08(EnumC0548Jj enumC0548Jj) {
        if (enumC0548Jj.equals(EnumC0548Jj.A08)) {
            this.A05.A0E().AFA(EnumC00870c.A03);
            return;
        }
        if (enumC0548Jj.equals(EnumC0548Jj.A09)) {
            this.A05.A0E().AFA(EnumC00870c.A07);
            return;
        }
        if (enumC0548Jj.equals(EnumC0548Jj.A0B)) {
            this.A05.A0E().AFA(EnumC00870c.A09);
            return;
        }
        if (enumC0548Jj.equals(EnumC0548Jj.A0A)) {
            this.A05.A0E().AFA(EnumC00870c.A08);
            return;
        }
        if (!enumC0548Jj.equals(EnumC0548Jj.A04)) {
            return;
        }
        if (this.A04.A0J()) {
            C0R c0rA0E = this.A05.A0E();
            String[] strArr = A0C;
            if (strArr[5].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A0C[2] = "SZ1DhKHJxqFOmux8c4F7iNiG5ZFRRvjL";
            c0rA0E.AFA(EnumC00870c.A04);
            return;
        }
        if (this.A04.A0I()) {
            this.A05.A0E().AFA(EnumC00870c.A06);
        } else {
            this.A05.A0E().AFA(EnumC00870c.A05);
        }
    }

    public final AbstractC0961Zs A09() {
        return this.A04.A0B();
    }

    public final void A0A(C0896Xc c0896Xc, InterfaceC01070x interfaceC01070x, C01261q c01261q, EnumSet<CacheFlag> enumSet, @Nullable String str, @Nullable String str2, @Nullable RewardData rewardData) {
        this.A05 = c0896Xc;
        this.A02 = interfaceC01070x;
        this.A08 = c01261q.A02();
        String str3 = this.A08;
        this.A06 = str3 != null ? str3.split(A03(107, 1, 19))[0] : A03(0, 0, 5);
        this.A00 = c01261q.A00();
        this.A07 = str2;
        this.A01 = rewardData;
        A07(c0896Xc, interfaceC01070x, c01261q, enumSet, str);
    }

    public final boolean A0B() {
        if (!this.A09) {
            InterfaceC01070x interfaceC01070x = this.A02;
            if (interfaceC01070x != null) {
                interfaceC01070x.ABI(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            }
            return false;
        }
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A05);
        adActivityIntentA04.putExtra(A03(143, 24, 76), A00());
        adActivityIntentA04.putExtra(A03(178, 8, 15), this.A0A);
        adActivityIntentA04.putExtra(A03(132, 11, 116), this.A08);
        adActivityIntentA04.putExtra(A03(167, 11, 124), this.A00);
        EnumC0548Jj enumC0548JjA01 = A01();
        A08(enumC0548JjA01);
        adActivityIntentA04.putExtra(A03(186, 8, 96), enumC0548JjA01);
        String str = this.A07;
        if (str != null) {
            adActivityIntentA04.putExtra(A03(119, 13, 54), str);
        }
        A06(adActivityIntentA04);
        adActivityIntentA04.addFlags(Declaration.IS_DYNAMIC);
        try {
            ActivityUtils.A03(this.A05);
            KG.A09(this.A05, adActivityIntentA04);
            return true;
        } catch (KE e) {
            Throwable cause = e.getCause();
            Throwable cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            this.A05.A07().A9C(A03(108, 11, 76), C02717s.A0D, new C02727t(cause2));
            Log.e(A03(90, 17, 7), A03(0, 90, 5), cause2);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    @Nullable
    public final String A6B() {
        return this.A04.A0E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    public final AdPlacementType A7L() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01121c
    public final void AA6(AdError adError) {
        InterfaceC01070x interfaceC01070x = this.A02;
        if (interfaceC01070x != null) {
            interfaceC01070x.ABI(this, adError);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01121c
    public final void AA7() {
        A04();
        this.A02.ABH(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01121c
    public final void AE1() {
        this.A03 = new C01080y(this.A05, this.A0A, this, this.A02);
        this.A03.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    public final boolean AFX() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01121c
    public final void AFg() {
        C01080y c01080y = this.A03;
        if (c01080y != null) {
            c01080y.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    public final void onDestroy() {
        C01131d c01131d = this.A04;
        if (c01131d != null) {
            c01131d.A0F();
        }
    }
}
