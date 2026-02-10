package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01131d {
    public static byte[] A05;
    public static String[] A06 = {"jJreqFAWfQsm2UlBXjWleQZy51A8w9r3", "B5vxrqY9e1pfFDILbPSJEQZe5Zep9JAF", "7hwRhDIA2xM98ucsNVPICP0872", "8yYdfjKxcW1uK5E8nS4F9bT", "cwoTvwLLOWGZrFwonmn2qn9xu", "wuc4L", "VoE60CbUCih", "1JGxuEjawtyxaKItdz1AQ1lnM"};

    @Nullable
    public C6M A00;
    public NB A01 = NB.A06;

    @Nullable
    @DoNotStrip
    public OM A02;
    public final F1 A03;
    public final InterfaceC01121c A04;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A05 = new byte[]{-97, Ev3Constants.Opcode.MAILBOX_WRITE, -27, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_SET, -57, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.TIMER_READY, -104, -106, -106, -100, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, -57, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_READY, -57, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, -108, 31, Ev3Constants.Opcode.OR32, 29, Ev3Constants.Opcode.OR32, 31, Ev3Constants.Opcode.MOVE8_32, 31, 29, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, 35, Ev3Constants.Opcode.COM_GET, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 25 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A09(C0896Xc c0896Xc, EnumSet<CacheFlag> enumSet) {
        boolean zA0a = this.A03.A0a();
        C6M c6mA04 = A04(c0896Xc);
        c6mA04.A0d(new C0522Ii(this.A03.A0m(), c0896Xc.A09()));
        boolean z = IK.A1c(c0896Xc) && C02235m.A0A(this.A03.A0N());
        if (z) {
            new C02235m(c6mA04, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z, new C0954Zl(this, c0896Xc, zA0a)).A0B();
            return;
        }
        String strA06 = A06(65, 12, 2);
        if (zA0a) {
            C6I c6i = new C6I(this.A03.A0H(), this.A03.A0L(), strA06);
            c6i.A04 = true;
            c6i.A03 = A06(0, 5, 17);
            c6mA04.A0X(c6i);
        }
        c6mA04.A0c(new C6K(this.A03.A0k().A01(), C0676Om.A04, C0676Om.A04, this.A03.A0L(), A06(65, 12, 2)));
        boolean zContains = enumSet.contains(CacheFlag.VIDEO);
        int i = 0;
        boolean zA2G = IK.A2G(c0896Xc, C0710Pu.A03());
        for (C1C c1c : this.A03.A0o()) {
            C6K c6k = new C6K(c1c.A0D().A07(), C01191j.A00(c1c.A0D()), C01191j.A01(c1c.A0D()), this.A03.A0L(), A06(65, 12, 2));
            if (i == 0) {
                c6mA04.A0b(c6k);
            } else {
                c6mA04.A0c(c6k);
            }
            Iterator<String> it = c1c.A0G().A01().iterator();
            while (it.hasNext()) {
                c6mA04.A0c(new C6K(it.next(), -1, -1, this.A03.A0L(), A06(65, 12, 2)));
            }
            if (zContains && !TextUtils.isEmpty(c1c.A0D().A08())) {
                C6I c6i2 = new C6I(c1c.A0D().A08(), this.A03.A0L(), A06(65, 12, 2), c1c.A0D().A05());
                c6i2.A04 = false;
                if (i == 0) {
                    if (!zA0a || zA2G) {
                        c6mA04.A0a(c6i2);
                    } else {
                        c6mA04.A0X(c6i2);
                    }
                } else if (!zA0a || zA2G) {
                    c6mA04.A0Z(c6i2);
                } else {
                    c6mA04.A0Y(c6i2);
                }
            }
            i++;
        }
        c6mA04.A0W(new C0952Zj(this, c0896Xc, zA0a), new C6F(this.A03.A0L(), strA06));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0H(C0896Xc c0896Xc, EnumSet<CacheFlag> enumSet) {
        AdError adErrorA00 = A00(c0896Xc);
        if (adErrorA00 != null) {
            this.A04.AA6(adErrorA00);
            return;
        }
        this.A04.AE1();
        if (A0C() == EnumC0548Jj.A0A) {
            A08(c0896Xc);
        } else {
            A09(c0896Xc, enumSet);
        }
    }

    static {
        A07();
    }

    public C01131d(C0896Xc c0896Xc, C01261q c01261q, InterfaceC01121c interfaceC01121c, @Nullable String str) {
        JSONObject dataObject = c01261q.A03();
        this.A03 = A02(c0896Xc, c01261q, str, dataObject);
        this.A04 = interfaceC01121c;
    }

    @Nullable
    private AdError A00(C0896Xc c0896Xc) {
        if (this.A03.A0o().isEmpty()) {
            c0896Xc.A07().A9C(A06(62, 3, 18), C02717s.A0Z, new C02727t(A06(5, 43, 6)));
            return AdError.internalError(AdError.INTERNAL_ERROR_2006);
        }
        return null;
    }

    public static F1 A02(C0896Xc c0896Xc, C01261q c01261q, @Nullable String str, JSONObject jSONObject) {
        F1 f1A02 = F1.A02(jSONObject, c0896Xc);
        f1A02.A0R(str);
        C8B c8bA01 = c01261q.A01();
        if (c8bA01 != null) {
            f1A02.A0O(c8bA01.A06());
        }
        return f1A02;
    }

    private C6M A04(C0896Xc c0896Xc) {
        C6M c6m = this.A00;
        return c6m != null ? c6m : new C6M(c0896Xc);
    }

    private void A08(C0896Xc c0896Xc) {
        C1X playableData = this.A03.A0h().A0D().A06();
        A0A(playableData != null ? playableData.A0A() : NB.A06);
        C0951Zi c0951Zi = new C0951Zi(this);
        C6M c6m = new C6M(c0896Xc);
        boolean z = IK.A1c(c0896Xc) && C02235m.A0A(this.A03.A0N());
        String[] strArr = A06;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "rsw451NGt86";
        strArr2[2] = "Yd4DtCWl7E1Fg10XBidxjBNo2K";
        if (z) {
            C02235m c02235m = new C02235m(c6m, this.A03.A0N(), this.A03.A0K(), this.A03.A0L(), z, new C0950Zh(this));
            c6m.A0d(new C0522Ii(this.A03.A0m(), c0896Xc.A09()));
            c02235m.A0B();
            return;
        }
        F1 f1 = this.A03;
        String[] strArr3 = A06;
        if (strArr3[1].charAt(24) != strArr3[0].charAt(24)) {
            C01231n.A02(c0896Xc, f1, true, c0951Zi);
            return;
        }
        String[] strArr4 = A06;
        strArr4[6] = "NvwaqOE8NtZ";
        strArr4[2] = "Mi75BUZiVIPk9FHJPOQQgiG4jh";
        C01231n.A02(c0896Xc, f1, true, c0951Zi);
    }

    private void A0A(NB nb) {
        this.A01 = nb;
    }

    public final AbstractC0961Zs A0B() {
        return this.A03;
    }

    public final EnumC0548Jj A0C() {
        if (this.A03.A0a()) {
            return EnumC0548Jj.A04;
        }
        int size = this.A03.A0o().size();
        String[] strArr = A06;
        if (strArr[6].length() != strArr[2].length()) {
            A06[3] = "f4kXngrP8CD5dz";
            if (size > 1) {
                return EnumC0548Jj.A08;
            }
            if (this.A03.A0h().A0D().A06() != null) {
                EnumC0548Jj enumC0548Jj = EnumC0548Jj.A0A;
                String[] strArr2 = A06;
                if (strArr2[7].length() == strArr2[4].length()) {
                    A06[3] = "ny";
                    return enumC0548Jj;
                }
            } else {
                if (A0I()) {
                    EnumC0548Jj enumC0548Jj2 = EnumC0548Jj.A0B;
                    String[] strArr3 = A06;
                    if (strArr3[6].length() == strArr3[2].length()) {
                        throw new RuntimeException();
                    }
                    A06[3] = "JH";
                    return enumC0548Jj2;
                }
                EnumC0548Jj enumC0548Jj3 = EnumC0548Jj.A09;
                if (A06[3].length() == 32) {
                    A06[3] = "ySAy4b6nQ";
                    return enumC0548Jj3;
                }
                String[] strArr4 = A06;
                strArr4[1] = "93R6MUXHMTxUt8WfLt1oZ3ea5zubl3sl";
                strArr4[0] = "9xXPI1nVQC4CSUB4soKlPH985bh9DAt9";
                return enumC0548Jj3;
            }
        }
        throw new RuntimeException();
    }

    public final NB A0D() {
        return this.A01;
    }

    public final String A0E() {
        return this.A03.A0m();
    }

    public final void A0F() {
        this.A04.AFg();
    }

    public final void A0G(Intent intent, RewardData rewardData, String str) {
        this.A03.A0Q(rewardData);
        this.A03.A0T(str);
        intent.putExtra(A06(48, 14, 94), this.A03);
    }

    public final boolean A0I() {
        return !TextUtils.isEmpty(this.A03.A0h().A0D().A08());
    }

    public final boolean A0J() {
        return this.A03.A0W();
    }
}
