package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Hu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0510Hu {
    public static byte[] A05;
    public static String[] A06 = {"BmLXPPjgF3W3yl6sHxYVjODx4Gc4ZSvN", "I4b0P0MoHEzHAP7yyYIBBQ151YdBHOwS", "TnUUZ2ELhZytD28RyaEX2mWW0X", "N95", "x88QxZ2XVEltUSPssGjwLeARzs7qYdf0", "T8gtGJunXdUSumjdX3X9mxIBVL", "lBAIpAErMYY7sFwVqjboSux", "Abd"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final List<byte[]> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0510Hu A00(C0492Hc c0492Hc) throws C9Y {
        try {
            c0492Hc.A0Z(4);
            int iA0E = (c0492Hc.A0E() & 3) + 1;
            if (iA0E == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA0E2 = c0492Hc.A0E() & 31;
            for (int i = 0; i < iA0E2; i++) {
                arrayList.add(A03(c0492Hc));
            }
            int iA0E3 = c0492Hc.A0E();
            for (int i2 = 0; i2 < iA0E3; i2++) {
                arrayList.add(A03(c0492Hc));
            }
            int i3 = -1;
            int i4 = -1;
            float f = 1.0f;
            if (iA0E2 > 0) {
                HX hxA06 = HY.A06((byte[]) arrayList.get(0), iA0E, ((byte[]) arrayList.get(0)).length);
                i3 = hxA06.A06;
                i4 = hxA06.A02;
                f = hxA06.A00;
            } else {
                String[] strArr = A06;
                if (strArr[3].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "uBIRbiuvHYy0oHv2RJvgJqXQ4A";
                strArr2[5] = "sPpQgCzWXqIb9lVIC566YsDxxs";
            }
            return new C0510Hu(arrayList, iA0E, i3, i4, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C9Y(A01(0, 24, 65), e);
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-14, 31, 31, 28, 31, Ev3Constants.Opcode.WRITE16, 29, 14, 31, 32, 22, 27, 20, Ev3Constants.Opcode.WRITE16, -18, 3, -16, Ev3Constants.Opcode.WRITE16, 16, 28, 27, 19, 22, 20};
    }

    static {
        A02();
    }

    public C0510Hu(List<byte[]> initializationData, int i, int i2, int i3, float f) {
        this.A04 = initializationData;
        this.A02 = i;
        this.A03 = i2;
        this.A01 = i3;
        this.A00 = f;
    }

    public static byte[] A03(C0492Hc c0492Hc) {
        int iA0I = c0492Hc.A0I();
        int offset = c0492Hc.A06();
        c0492Hc.A0Z(iA0I);
        return HH.A08(c0492Hc.A00, offset, iA0I);
    }
}
