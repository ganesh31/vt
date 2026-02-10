package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.facebook.ads.internal.view.dynamiclayout.DynamicWebViewController$AdFormatType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.facebook.ads.redexgen.X.8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02998v extends FrameLayout implements S0 {
    public static byte[] A0A;
    public static String[] A0B = {"gR8VXB3ia", "OJTiurBFiCqcREvzh7o4PkhSqDGudpIq", "iaBHwIBC1utH6CwOSIC2yyAu4ZYXfJ61", "YdU4", "YcTfP9iPeB3iMp", "vsmHP1kkKyGC9kag", "2EZKw0n31g6TC4", "KAWIkc2sX"};
    public QA A00;

    @DynamicWebViewController$AdFormatType
    public final int A01;
    public final AbstractC0961Zs A02;
    public final C0896Xc A03;
    public final InterfaceC0514Ia A04;
    public final LD A05;
    public final OB A06;
    public final OM A07;
    public final String A08;
    public final boolean A09;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, 18, Ev3Constants.Opcode.JR_FALSE, 21, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, 21, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, 27, 21, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ8, 21, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, 21, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_FALSE, 21, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, 18, Ev3Constants.Opcode.CP_LT32, 21, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, 21, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, 21, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, 27, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 21, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, 27, 30, 26, 25, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_16, 8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, 24, Ev3Constants.Opcode.MOVEF_16, 29, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, 27, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, 22, 9, 5, 23, Ev3Constants.Opcode.MOVE16_8, 25, 16, 5};
    }

    static {
        A02();
    }

    public C02998v(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, OB ob, AbstractC0961Zs abstractC0961Zs, String str, @DynamicWebViewController$AdFormatType int i, LD ld) throws JSONException {
        super(c0896Xc);
        this.A03 = c0896Xc;
        this.A04 = interfaceC0514Ia;
        this.A02 = abstractC0961Zs;
        this.A08 = str;
        this.A06 = ob;
        this.A01 = i;
        if (this.A01 == 3) {
            this.A07 = new OM(this.A03, abstractC0961Zs, interfaceC0514Ia, i);
            this.A09 = false;
        } else {
            OM preloadedDynamicWebViewController = ON.A02(abstractC0961Zs.A0L());
            if (preloadedDynamicWebViewController != null) {
                this.A07 = preloadedDynamicWebViewController;
                this.A09 = true;
            } else {
                this.A07 = new OM(this.A03, abstractC0961Zs, interfaceC0514Ia, i);
                ON.A03(abstractC0961Zs, this.A07);
                this.A09 = false;
            }
        }
        if (ld != null) {
            this.A05 = ld;
            this.A07.A0Z(ld);
        } else {
            this.A05 = this.A07.A0L();
        }
        this.A07.A0c(new S7(this));
        this.A07.A0a(ob);
        EnumC0576Kp.A04(this, EnumC0576Kp.A0A);
        if (IK.A1Q(c0896Xc)) {
            c0896Xc.A0A().AFr(this.A07.A0O(), abstractC0961Zs.A0m(), false, false, true);
        }
        A04();
    }

    public C02998v(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, AbstractC0961Zs abstractC0961Zs, String str, @DynamicWebViewController$AdFormatType int i) {
        this(c0896Xc, interfaceC0514Ia, null, abstractC0961Zs, str, i, null);
    }

    private final void A03() throws JSONException {
        this.A07.A0d(this);
        if (!this.A09) {
            this.A03.A0E().A4z();
            this.A07.A0X();
        } else {
            this.A03.A0E().A50();
            String[] strArr = A0B;
            if (strArr[6].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "EW3rEVX7vA8fzU";
            strArr2[4] = "ztAtYR2DvpL08d";
            if (this.A07.A0k()) {
                if (this.A01 == 4) {
                    OB ob = this.A06;
                    if (ob != null) {
                        ob.AAs(this);
                    }
                    if (IK.A1Q(this.A03)) {
                        this.A03.A0A().AAg();
                    }
                } else {
                    AFS();
                }
            }
        }
        A08();
    }

    private final void A04() throws JSONException {
        OM.A0B().incrementAndGet();
        A03();
        this.A07.A0W();
    }

    private void A05(Intent intent, AbstractC0961Zs abstractC0961Zs) {
        intent.putExtra(A01(157, 8, 17), EnumC0548Jj.A05);
        intent.putExtra(A01(130, 18, 40), abstractC0961Zs);
        intent.addFlags(Declaration.IS_DYNAMIC);
    }

    @SuppressLint({"CatchGeneralException"})
    private final void A06(AbstractC0961Zs abstractC0961Zs) {
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A03);
        A05(adActivityIntentA04, abstractC0961Zs);
        try {
            KG.A09(this.A03, adActivityIntentA04);
        } catch (Exception e) {
            this.A03.A07().A9C(A01(107, 11, 38), C02717s.A0D, new C02727t(e));
            Log.e(A01(90, 17, 41), A01(0, 90, 68), e);
        }
    }

    private void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NI ni = new NI(this.A03, this.A08, this.A00, this.A05, this.A04);
        HashMap map = new HashMap();
        map.put(A01(118, 12, 95), A01(148, 9, 37));
        ni.A08(this.A02.A0m(), str, map);
    }

    public final void A08() {
        LL.A0J(this.A07.A0O());
        addView(this.A07.A0O(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A89() {
        A07(this.A02.A0h().A0F().A05());
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8A(String str) {
        A07(str);
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8E() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void A8w() {
        new Handler(Looper.getMainLooper()).post(new S6(this));
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AB4() {
        A06(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AB8() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ABm(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ACZ() {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AD5(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AD7(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void ADL(String str) {
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void AFS() {
        OB ob = this.A06;
        if (ob != null) {
            ob.AAs(this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.S0
    public final void close() {
    }

    public InterfaceC0514Ia getAdEventManager() {
        return this.A04;
    }

    public OM getDynamicWebViewController() {
        return this.A07;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    public void setAdViewabilityChecker(QA qa) {
        this.A00 = qa;
        this.A07.A0e(qa);
    }
}
