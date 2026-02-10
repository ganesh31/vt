package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSize;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class KY {
    public static byte[] A00;
    public static String[] A01 = {"gFe3mTVqEc", "o3XICwck3thy8t5khkuFfgIyTYcE10rb", "CXZamXhEArpjjLRWzP01hTJHhdHKIPhL", "oFEH5ENhqq8Jzm18l75xaKQx7AXJNwzV", "R1QKRY6v8stJjzPTGoE1sFm3d511QSKK", "fRlItu1oZcW1vgjv2TfsauDW1x1gg146", "rMZj8KW6uJSswCV0wJ61u4oJuHgPLcpr", "VRcOG4k1oxgWu574CIBxVkEWQ"};
    public static final Map<JD, JF> A02;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ8, 25, Ev3Constants.Opcode.CP_GT32, 30, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, 30, 127, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, 30, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, 30, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ32, 30, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, 30, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT32, 16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, 6, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NAN, 6, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, 8};
    }

    static {
        A07();
        A02 = new HashMap();
        A02.put(JD.A08, JF.A0C);
        A02.put(JD.A06, JF.A0E);
        A02.put(JD.A05, JF.A0D);
    }

    public static AdSize A00(JD jd) {
        return AdSize.fromWidthAndHeight(jd.A03(), jd.A02());
    }

    public static AdSize A01(JF jf) {
        for (Map.Entry<JD, JF> entry : A02.entrySet()) {
            if (entry.getValue() == jf) {
                return A00(entry.getKey());
            }
        }
        AdSize adSize = AdSize.BANNER_320_50;
        if (A01[2].charAt(13) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "8yxIcOBY3dyXYw8tx9RnPYEelWv3PiEU";
        strArr[5] = "RuT7gwLbx9UlwnZGushHq4GsGVsr9kdh";
        return adSize;
    }

    public static JD A02(int i) {
        if (i == 4) {
            return JD.A04;
        }
        if (i == 5) {
            return JD.A05;
        }
        if (i == 6) {
            return JD.A06;
        }
        if (i == 7) {
            return JD.A08;
        }
        if (i == 100) {
            return JD.A07;
        }
        throw new IllegalArgumentException(A06(48, 20, 63));
    }

    public static JD A03(int i, int i2) {
        if (JD.A07.A02() == i2 && JD.A07.A03() == i) {
            JD jd = JD.A07;
            if (A01[2].charAt(13) != 'L') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "oPyqycdUDaMLkpnFUSD1lOVVut5Ak4ux";
            strArr[6] = "t44MnsVi8idfM7jbHI01veBsrnLqKP4H";
            return jd;
        }
        if (JD.A04.A02() == i2 && JD.A04.A03() == i) {
            return JD.A04;
        }
        if (JD.A05.A02() == i2 && JD.A05.A03() == i) {
            JD jd2 = JD.A05;
            if (A01[1].charAt(1) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "zTuOoFSTcjvo6siKnZ91TQqR6FN8Kxgy";
            strArr2[6] = "bIxUq8CGRMwo1zGvdui1T5X5wsDAfXTH";
            return jd2;
        }
        if (JD.A06.A02() == i2 && JD.A06.A03() == i) {
            return JD.A06;
        }
        if (JD.A08.A02() == i2 && JD.A08.A03() == i) {
            return JD.A08;
        }
        throw new IllegalArgumentException(A06(0, 48, 39));
    }

    public static JD A04(AdSize adSize) {
        return A03(adSize.getWidth(), adSize.getHeight());
    }

    public static JF A05(JD jd) {
        JF adTemplate = A02.get(jd);
        if (adTemplate == null) {
            JF jf = JF.A0F;
            if (A01[1].charAt(1) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "UG6JCyDXDBzWMb76AfK0hQ3l3bgkgswO";
            strArr[5] = "9YhmwLNWXnVy8pTRO5fFllqJZ4ALiPvn";
            return jf;
        }
        return adTemplate;
    }
}
