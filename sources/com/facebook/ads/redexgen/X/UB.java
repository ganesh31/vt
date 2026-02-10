package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class UB implements InterfaceC0514Ia {

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    public static InterfaceC0514Ia A03;
    public static byte[] A04;
    public static final String A05;
    public static volatile boolean A06;
    public final C0895Xb A00;
    public final C8Z A01;
    public final IZ A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{Ev3Constants.Opcode.OUTPUT_START, -21, -4, -21, -12, -6, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_TEST, -13, -30, -28, -26, -24, -26, -17, -26, -13, -22, -28, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR32, 31};
    }

    static {
        A03();
        A05 = UB.class.getSimpleName();
        A06 = false;
    }

    public UB(C0895Xb c0895Xb) {
        IY dispatchCallback;
        this.A00 = c0895Xb;
        if (IM.A0T(c0895Xb)) {
            this.A01 = C8X.A00(c0895Xb);
            dispatchCallback = C0519If.A01(c0895Xb, this.A01);
        } else {
            C0405Dp c0405DpA01 = C8X.A01(c0895Xb);
            dispatchCallback = C0519If.A00(c0895Xb, c0405DpA01);
            this.A01 = c0405DpA01;
        }
        this.A02 = new UE(c0895Xb, dispatchCallback);
        LQ.A08.execute(new UD(this));
        A04(c0895Xb);
    }

    public static synchronized InterfaceC0514Ia A01(C0895Xb c0895Xb) {
        if (A03 == null) {
            A03 = new UB(c0895Xb);
        }
        return A03;
    }

    public static synchronized void A04(C0895Xb c0895Xb) {
        if (A06) {
            return;
        }
        c0895Xb.A03().AA5();
        A06 = true;
    }

    private void A05(IX ix) {
        if (!ix.A0A()) {
            Log.e(A05, A02(7, 29, 24) + ix.A06() + A02(0, 7, 55));
            return;
        }
        A06(ix);
        this.A01.AG8(ix, new UC(this, ix));
    }

    @SuppressLint({"ThrowException"})
    private void A06(IX ix) {
        switch (ix.A06()) {
            case A0Q:
            case A0K:
            case A07:
            case A0J:
            case A0R:
            case A0T:
            case A0U:
                C02727t c02727t = new C02727t(new Exception(A02(36, 5, 50)));
                c02727t.A03(1);
                try {
                    c02727t.A05(new JSONObject().put(A02(48, 4, 107), ix.A06().toString()));
                } catch (JSONException unused) {
                }
                this.A00.A07().A9D(A02(41, 7, 50), C02717s.A1H, c02727t);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A95(String str, Map<String, String> data) {
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A97(String str, Map<String, String> data) {
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A98(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A07).A06(C0524Ik.A0A(str, EnumC0521Ih.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A99(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A08).A06(C0524Ik.A0A(str, EnumC0521Ih.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9B(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9F(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9H(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0D).A06(C0524Ik.A0A(str, EnumC0521Ih.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9I(String str, @Nullable Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9J(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0F).A06(C0524Ik.A0A(str, EnumC0521Ih.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9K(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0K).A06(C0524Ik.A0A(str, EnumC0521Ih.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9L(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0H).A06(C0524Ik.A0A(str, EnumC0521Ih.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9N(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0J).A06(C0524Ik.A0A(str, EnumC0521Ih.A0Y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9O(String str, Map<String, String> data, String str2, EnumC0516Ic enumC0516Ic) {
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(enumC0516Ic).A02(EnumC0517Id.A00(str2)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9P(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IX adEvent = new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9T(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0N).A06(C0524Ik.A0A(str, EnumC0521Ih.A0a)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9U(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0O).A06(C0524Ik.A0A(str, EnumC0521Ih.A0b)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9W(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0P).A06(C0524Ik.A0A(str, EnumC0521Ih.A0c)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9X(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9Y(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0Q).A06(C0524Ik.A0A(str, EnumC0521Ih.A0g)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9Z(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0U).A06(C0524Ik.A0A(str, EnumC0521Ih.A0i)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9a(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A04).A02(EnumC0517Id.A0T).A06(C0524Ik.A0A(str, EnumC0521Ih.A0j)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9b(String str, Map<String, String> data) {
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0V).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void A9d(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new IW().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0516Ic.A05).A02(EnumC0517Id.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0514Ia
    public final void ADV(String str) {
        new AsyncTaskC0716Qa(this.A00).execute(str);
    }
}
