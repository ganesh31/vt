package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class XA implements C7P {
    public static XA A07;
    public static byte[] A08;
    public static String[] A09 = {"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};

    @Nullable
    public C0U A00;

    @Nullable
    public C6Q A01;

    @Nullable
    public C7O A02;

    @Nullable
    public InterfaceC02597e A03;

    @Nullable
    public C8I A04;

    @Nullable
    public InterfaceC0526Im A05;

    @Nullable
    public InterfaceC0466Ga A06;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A09;
            if (strArr[6].length() != strArr[7].length()) {
                break;
            }
            String[] strArr2 = A09;
            strArr2[6] = "Hv2WK1fJh7GnXaP";
            strArr2[7] = "jwUFRNkRPBL5IaL";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i5 = bArrCopyOfRange[i4] - i3;
            String[] strArr3 = A09;
            if (strArr3[4].charAt(26) != strArr3[0].charAt(26)) {
                break;
            }
            String[] strArr4 = A09;
            strArr4[2] = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG";
            strArr4[3] = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw";
            bArrCopyOfRange[i4] = (byte) (i5 - 98);
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A07() {
        A08 = new byte[]{Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ8, -13, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, -13, Ev3Constants.Opcode.FILE, -16, 2, 16, 16, 6, 12, 11, -67, 1, -2, 17, -2, -67, 6, 11, 6, 17, 6, -2, 9, 6, 23, 2, 1, Ev3Constants.Opcode.OR16, 20, 31, 30, Ev3Constants.Opcode.OR16, 35, 2, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, 24, 30, 29, -13, 16, 35, 16, -8, 29, 24, 35, 24, 16, 27, 24, Ev3Constants.Opcode.XOR16, 20, 19};
        if (A09[1].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A09;
        strArr[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        strArr[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A0C(C0895Xb c0895Xb) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c0895Xb);
        this.A06 = A05(c0895Xb, this.A03, A03(c0895Xb));
        A09(c0895Xb, A00(c0895Xb, this.A06));
        A0A(c0895Xb, this.A06);
        A0B(c0895Xb, this.A06);
        if (this.A06 != null) {
            this.A06.A5W();
        }
    }

    static {
        A07();
    }

    @Nullable
    public static InterfaceC02275q A00(C0895Xb c0895Xb, @Nullable InterfaceC0466Ga interfaceC0466Ga) {
        if (!IK.A1J(c0895Xb) || interfaceC0466Ga == null) {
            return null;
        }
        return AbstractC02285r.A00().A01(interfaceC0466Ga);
    }

    public static InterfaceC02597e A01(C0895Xb c0895Xb) {
        return C7f.A00().A01(c0895Xb, new XH());
    }

    public static synchronized XA A02() {
        if (A07 == null) {
            A07 = new XA();
        }
        return A07;
    }

    @Nullable
    public static QG A03(C0895Xb c0895Xb) {
        if (!IK.A1F(c0895Xb)) {
            return null;
        }
        return QY.A01(c0895Xb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C7P
    @Nullable
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized InterfaceC0466Ga A7p() {
        return this.A06;
    }

    @Nullable
    public static InterfaceC0466Ga A05(C0895Xb c0895Xb, InterfaceC02597e interfaceC02597e, @Nullable QG qg) {
        if (!IK.A23(c0895Xb) || qg == null) {
            return null;
        }
        return AbstractC0737Qv.A00().A01(c0895Xb, interfaceC02597e, qg, C0546Jh.A04(c0895Xb), new XB(new C0540Ja(c0895Xb, A06(0, 0, 122), null, JF.A07, AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT ? AdSettings.getTestAdType().getAdTypeString() : null, 0, AdSettings.isTestMode(c0895Xb), AdSettings.isMixedAudience(), new JK(), L3.A01(IK.A0I(c0895Xb)), null, null), c0895Xb), C0735Qt.A00().A00());
    }

    public static void A08() {
        String strA06 = A06(32, 28, 77);
        if (A09[5].length() == 20) {
            throw new RuntimeException();
        }
        A09[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        JO.A05(strA06, A06(8, 24, 59), A06(0, 8, 46));
    }

    public static void A09(C0895Xb c0895Xb, @Nullable InterfaceC02275q interfaceC02275q) {
        if (!IK.A1J(c0895Xb) || interfaceC02275q == null) {
            return;
        }
        AbstractC02255o.A00().A01(interfaceC02275q, c0895Xb);
    }

    public static void A0A(C0895Xb c0895Xb, @Nullable InterfaceC0466Ga interfaceC0466Ga) {
        if (!IK.A0j(c0895Xb) || interfaceC0466Ga == null) {
            return;
        }
        new C6B(c0895Xb, interfaceC0466Ga, new C6C(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C0895Xb c0895Xb, @Nullable InterfaceC0466Ga interfaceC0466Ga) {
        if (interfaceC0466Ga == null) {
            return;
        }
        IN.A00(c0895Xb, interfaceC0466Ga);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final InterfaceC0514Ia A5e(C0895Xb c0895Xb) {
        return UB.A01(c0895Xb);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7O A5t(C7N c7n) {
        if (this.A02 == null) {
            this.A02 = new XC(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C6Q A64() {
        if (this.A01 == null) {
            this.A01 = new C0897Xd();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC02597e A6R(C7N c7n) {
        if (this.A03 == null) {
            this.A03 = A01(c7n.A01());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC02707r A6S(C7N c7n) {
        return new XQ(c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7Q A6c(C7N c7n) {
        return new C0407Dr(this, c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    @Nullable
    public final synchronized C0U A6p(C7N c7n) {
        if (!IK.A0v(c7n)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = C0V.A00().A01(new XF(c7n));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C7S A7X(C7N c7n) {
        return new XD(c7n);
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final C0895Xb A7Y(Context context) {
        C0895Xb sdkContext = C7M.A00();
        if (sdkContext == null) {
            C0895Xb sdkContext2 = new C0895Xb(context, this);
            C7M.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized InterfaceC0526Im A7Z(C0895Xb c0895Xb) {
        if (this.A05 == null) {
            this.A05 = new UI(c0895Xb);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.C7P
    public final synchronized C8I A7f() {
        if (this.A04 == null) {
            this.A04 = new C8I();
            A08();
        }
        return this.A04;
    }
}
