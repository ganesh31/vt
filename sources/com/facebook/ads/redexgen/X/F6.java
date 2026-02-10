package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: assets/audience_network.dex */
public final class F6 extends AbstractC0965Zw {
    public static C6M A0D;
    public static byte[] A0E;
    public static String[] A0F = {"YJVWhBFSVFKs7NrWmWULGh", "0GvTyPfIpVaCupDTXIuhVv", "vKmpQ0k2zgunQxdAFsx7Wlk6dmYtSCUc", "dqRYVPDeGy45RCRFCWIUPRHRtp9NBigI", "NSweCua6lZ8ChPFZ3cKnaOBscLcsrWLc", "HenZyTRrHhMHTWT00jKprDJGPW9d4C4V", "lvvcgtkpn6JHhS0LrJ19j3FN0lJsZZOv", "GmBDkEWrzwPugE8SLtTHysECIxUFQGpg"};
    public long A00;
    public AnonymousClass14 A01;
    public AnonymousClass15 A02;
    public C1B A03;
    public C0896Xc A04;
    public EnumC0548Jj A05;

    @Nullable
    @DoNotStrip
    public OM A06;
    public String A07;

    @Nullable
    public String A08;

    @Nullable
    public String A09;
    public String A0A;
    public final String A0B = UUID.randomUUID().toString();
    public final AtomicBoolean A0C = new AtomicBoolean();

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0E = new byte[]{Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, 39, 10, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, 9, 2, 11, 3, 4, 15, 14, 43, 14, Ev3Constants.Opcode.RL32, 11, 30, 11, Ev3Constants.Opcode.XOR8, 31, 4, 14, 6, 15, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, 12, 16, 29, 31, 25, 17, 25, 18, 8, Ev3Constants.Opcode.MOVE16_16, 24, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECT32, 4, 19, 7, 3, 19, 5, 2, Ev3Constants.Opcode.OR32, 31, 27, 19, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT16, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ32, 25, 14, 28, 10, 25, 15, 14, 15, Ev3Constants.Opcode.MOVEF_16, 2, 15, 14, 4, Ev3Constants.Opcode.XOR32, 15, Ev3Constants.Opcode.INIT_BYTES, 10, 31, 10, Ev3Constants.Opcode.XOR16, 30, 5, 15, 7, 14, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR};
    }

    static {
        A08();
    }

    private void A06() {
        C2Z c2zA00 = C2Z.A00(this.A04);
        AnonymousClass15 anonymousClass15 = this.A02;
        c2zA00.A06(anonymousClass15, anonymousClass15.A00());
    }

    private void A07() {
        if (this.A02 != null) {
            try {
                C2Z.A00(this.A04).A05(this.A02);
            } catch (Exception unused) {
            }
        }
    }

    private void A09(Intent intent) {
        int i = super.A00;
        String strA04 = A04(77, 24, 89);
        if (i != -1) {
            ContentResolver contentResolver = this.A04.getContentResolver();
            if (A0F[3].charAt(29) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "ryaiaZaF8EzuUPZd67FeoIG9jUALGHZG";
            strArr[6] = "XITZtpYy2wf6QHmOozCOnY6Xlkm3ca51";
            if (Settings.System.getInt(contentResolver, A04(1, 22, 43), 0) != 1) {
                int i2 = super.A00;
                if (A0F[2].charAt(2) != 'm') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[1] = "mo2n49jFbf8CHvb7nubztA";
                strArr2[0] = "3h0LYrxRFByrgEG7Z48zJG";
                intent.putExtra(strA04, i2);
                return;
            }
        }
        if (!IK.A0f(this.A04)) {
            intent.putExtra(strA04, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B(C0896Xc c0896Xc, C0959Zq c0959Zq, int i) {
        if (i >= c0959Zq.A0c()) {
            return;
        }
        C0436Eu c0436EuA0e = c0959Zq.A0e(i);
        A0D = new C6M(c0896Xc);
        A0D.A0d(new C0522Ii(c0436EuA0e.A0m(), c0896Xc.A09()));
        C01241o.A02(c0896Xc, A0D, c0436EuA0e);
        A0D.A0W(new F7(this, i == 0, c0896Xc, c0436EuA0e, c0959Zq, i), new C6F(c0436EuA0e.A0L(), A04(152, 14, 91)));
    }

    private void A0C(boolean z) {
        if (this.A05 == EnumC0548Jj.A0C) {
            A0E(z);
            return;
        }
        EnumC0548Jj enumC0548Jj = this.A05;
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[4] = "1yOiFacRiwJanRzqDJ6A5hJ77lYfziAe";
        strArr2[5] = "McEelBumOV7dKb1zb6BdvUT5HG6VvrgI";
        if (enumC0548Jj == EnumC0548Jj.A0E) {
            A0F(z);
        } else if (this.A05 == EnumC0548Jj.A0D) {
            A0D(z);
        } else {
            A0F(z);
        }
    }

    private void A0D(boolean z) {
        C6M c6m = new C6M(this.A04);
        boolean z2 = IK.A1c(this.A04) && C02235m.A0A(this.A03.A0N());
        if (z2) {
            C02235m unifiedAssetsLoader = new C02235m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z2, new C0971a2(this));
            c6m.A0d(new C0522Ii(((AbstractC0961Zs) this.A03).A0m(), this.A04.A09()));
            unifiedAssetsLoader.A0B();
            return;
        }
        C01231n.A02(this.A04, (AbstractC0961Zs) this.A03, z, new C0970a1(this));
    }

    private void A0E(boolean z) {
        C6M c6m = new C6M(this.A04);
        c6m.A0d(new C0522Ii(((AbstractC0961Zs) this.A03).A0m(), this.A04.A09()));
        C01241o.A03(this.A04, c6m, (C0436Eu) this.A03);
        c6m.A0W(new C0975a6(this), new C6F(this.A03.A0L(), A04(152, 14, 91)));
    }

    private void A0F(boolean z) {
        boolean z2 = false;
        if (this.A03.A0Z()) {
            C0959Zq c0959Zq = (C0959Zq) this.A03;
            for (int i = 0; i < c0959Zq.A0c(); i++) {
                if (TextUtils.isEmpty(c0959Zq.A0e(i).A0h().A0D().A08())) {
                    this.A01.ACT(this, AdError.INTERNAL_ERROR);
                    return;
                }
            }
            A0B(this.A04, c0959Zq, 0);
            return;
        }
        C6M c6m = new C6M(this.A04);
        c6m.A0d(new C0522Ii(((AbstractC0961Zs) this.A03).A0m(), this.A04.A09()));
        if (IK.A1c(this.A04) && C02235m.A0A(this.A03.A0N())) {
            z2 = true;
        }
        boolean zA0a = this.A03.A0a();
        if (z2) {
            C02235m unifiedAssetsLoader = new C02235m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z2, new C0973a4(this, zA0a));
            unifiedAssetsLoader.A0B();
            return;
        }
        C0436Eu c0436Eu = (C0436Eu) this.A03;
        if (TextUtils.isEmpty(c0436Eu.A0h().A0D().A08())) {
            this.A01.ACT(this, AdError.INTERNAL_ERROR);
        } else {
            C01241o.A02(this.A04, c6m, c0436Eu);
            c6m.A0W(new F8(this, z, zA0a, c0436Eu, this), new C6F(c0436Eu.A0L(), A04(152, 14, 91)));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0965Zw
    public final int A0G() {
        C1B c1b = this.A03;
        if (c1b != null) {
            return c1b.A0D();
        }
        String[] strArr = A0F;
        if (strArr[4].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0F[3] = "zy8kAWNFspHhc9OUOOhBHMIK4AaCMilm";
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0965Zw
    public final C1B A0H() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0965Zw
    public final boolean A0I() throws SecurityException {
        if (!this.A0C.get()) {
            return false;
        }
        this.A03.A0P(super.A01);
        String strA03 = P5.A03(super.A02, this.A0B, this.A07);
        this.A03.A0Q(super.A02);
        this.A03.A0T(strA03);
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A04);
        adActivityIntentA04.putExtra(A04(174, 8, 91), this.A05);
        adActivityIntentA04.putExtra(A04(WorkQueueKt.MASK, 25, 21), this.A03);
        adActivityIntentA04.putExtra(A04(34, 19, 20), this.A03);
        adActivityIntentA04.putExtra(A04(166, 8, 119), this.A0B);
        if (strA03 != null) {
            adActivityIntentA04.putExtra(A04(112, 15, 100), strA03);
        }
        adActivityIntentA04.putExtra(A04(66, 11, 2), this.A0A);
        adActivityIntentA04.putExtra(A04(101, 11, 8), this.A00);
        String str = this.A09;
        if (str != null) {
            adActivityIntentA04.putExtra(A04(53, 13, 87), str);
        }
        A09(adActivityIntentA04);
        adActivityIntentA04.setFlags(adActivityIntentA04.getFlags() | Declaration.IS_DYNAMIC);
        ActivityUtils.A03(this.A04);
        try {
            KG.A09(this.A04, adActivityIntentA04);
        } catch (KE e) {
            Throwable cause = e.getCause();
            Throwable cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            this.A04.A07().A9C(A04(23, 11, 115), C02717s.A01, new C02727t(cause2));
        }
        String[] strArr = A0F;
        if (strArr[1].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[1] = "L0ou65zbaEHIK9W1EiRqjH";
        strArr2[0] = "MlzKsAmmQguOmiSj0COpPP";
        return true;
    }

    public final void A0J(C0896Xc c0896Xc, AnonymousClass14 anonymousClass14, C01261q c01261q, boolean z, @Nullable String str, @Nullable String str2) {
        this.A0C.set(false);
        this.A04 = c0896Xc;
        this.A01 = anonymousClass14;
        this.A0A = c01261q.A02();
        this.A00 = c01261q.A00();
        this.A09 = str2;
        String str3 = this.A0A;
        this.A07 = str3 != null ? str3.split(A04(0, 1, 25))[0] : A04(0, 0, 20);
        this.A03 = C1B.A00(c01261q.A03(), this.A04);
        this.A03.A0R(str);
        this.A03.A0O(c01261q.A01().A06());
        if (this.A03.A0Z()) {
            this.A08 = ((C0959Zq) this.A03).A0e(0).A0m();
        } else {
            this.A08 = ((AbstractC0961Zs) this.A03).A0m();
        }
        boolean zA0a = this.A03.A0a();
        String[] strArr = A0F;
        if (strArr[7].charAt(31) == strArr[6].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[7] = "T6UzDEu82kzY1KsvV3iHB7OkWnIxnMBs";
        strArr2[6] = "PWXGgNcAlDXPEXP1mMx0dPQCA8p68UI5";
        if (zA0a) {
            this.A05 = EnumC0548Jj.A06;
            if (this.A03.A0W()) {
                this.A04.A0E().AFA(EnumC00870c.A04);
            } else {
                this.A04.A0E().AFA(EnumC00870c.A06);
            }
        } else {
            int experienceType = this.A03.A0C();
            if (experienceType == 0) {
                this.A05 = EnumC0548Jj.A0E;
                this.A04.A0E().AFA(EnumC00870c.A09);
            } else if (experienceType == 1) {
                this.A05 = EnumC0548Jj.A0D;
                this.A04.A0E().AFA(EnumC00870c.A08);
            } else if (experienceType == 2) {
                this.A05 = EnumC0548Jj.A03;
                C0896Xc c0896Xc2 = this.A04;
                String[] strArr3 = A0F;
                if (strArr3[7].charAt(31) != strArr3[6].charAt(31)) {
                    String[] strArr4 = A0F;
                    strArr4[7] = "FFkeuuVk1meHqgTyMiNT7tgr8739x7mc";
                    strArr4[6] = "JwuXN3bqyC9CcnquHiHDyzq7R0rb3kLZ";
                    c0896Xc2.A0E().AFA(EnumC00870c.A09);
                } else {
                    String[] strArr5 = A0F;
                    strArr5[7] = "QuYSy7nqZhyT9avsyztjWhd8F7hW1wjU";
                    strArr5[6] = "5b6UXiMlNaCol2aZqv4zpvCfEMtgCuxD";
                    c0896Xc2.A0E().AFA(EnumC00870c.A09);
                }
            } else if (experienceType == 3) {
                this.A05 = EnumC0548Jj.A0C;
                C0R c0rA0E = this.A04.A0E();
                if (A0F[3].charAt(29) != 105) {
                    A0F[3] = "i1vVIMuEE2CogviWDEosGc55NgD83ibP";
                    c0rA0E.AFA(EnumC00870c.A03);
                } else {
                    A0F[2] = "e7mQJdX4ST7JevLzoIctPRomcGPYY6Su";
                    c0rA0E.AFA(EnumC00870c.A03);
                }
            }
        }
        if (IK.A0q(c0896Xc)) {
            if (this.A03.A0Z()) {
                C0959Zq c0959Zq = (C0959Zq) this.A03;
                for (int i = c0959Zq.A0c() - 1; i >= 0; i--) {
                    C0436Eu c0436EuA0e = c0959Zq.A0e(i);
                    if (C00940j.A06(this.A04, C00940j.A01(c0896Xc, c0436EuA0e.A0N(), c0436EuA0e.A0m()), c0896Xc.A09())) {
                        this.A04.A0E().A44();
                        c0959Zq.A0g(i);
                        return;
                    }
                }
                if (c0959Zq.A0c() == 0) {
                    this.A01.ACT(this, AdError.NO_FILL);
                    return;
                }
            } else if (C00940j.A06(this.A04, C00940j.A01(c0896Xc, c01261q.A03(), ((AbstractC0961Zs) this.A03).A0m()), c0896Xc.A09())) {
                this.A04.A0E().A44();
                this.A01.ACT(this, AdError.NO_FILL);
                return;
            }
        }
        this.A02 = new AnonymousClass15(this.A0B, this, anonymousClass14);
        A06();
        A0C(z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    @Nullable
    public final String A6B() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    public final boolean AFX() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00970n
    public final void onDestroy() {
        A07();
    }
}
