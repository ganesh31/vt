package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.onesignal.NotificationBundleProcessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1024b3 {

    @Nullable
    public InterfaceC1027b6 A00;

    @Nullable
    public InterfaceC1025b4 A01;
    public C1012ar A02;
    public final InterfaceC1034bD A04;

    @Nullable
    public final InterfaceC1026b5 A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();

    @VisibleForTesting
    public final InterfaceC1025b4 A03 = new C0459Ft(this);

    public C1024b3(InterfaceC1034bD interfaceC1034bD, @Nullable InterfaceC1026b5 interfaceC1026b5) {
        this.A04 = interfaceC1034bD;
        this.A05 = interfaceC1026b5;
    }

    public static C1024b3 A01() {
        return new C1024b3(new C0463Fx(), null);
    }

    private void A03(AbstractC1028b7 abstractC1028b7, InterfaceC1032bB interfaceC1032bB, InterfaceC0458Fs interfaceC0458Fs) {
        this.A02 = C1012ar.A00(abstractC1028b7, interfaceC1032bB, interfaceC0458Fs);
        InterfaceC1027b6 interfaceC1027b6 = this.A00;
        if (interfaceC1027b6 != null) {
            this.A02.A03(interfaceC1027b6);
        }
        this.A02.A04(this.A03);
    }

    public final void A04(View view) {
        this.A02.A01(view);
    }

    public final void A05(View view, C1030b9 c1030b9) {
        this.A02.A02(view, c1030b9);
    }

    public final void A06(AbstractC1028b7 abstractC1028b7, View view) {
        C0462Fw c0462Fw = new C0462Fw(view, this.A04);
        final InterfaceC1026b5 interfaceC1026b5 = this.A05;
        A03(abstractC1028b7, c0462Fw, new InterfaceC0458Fs(interfaceC1026b5) { // from class: com.facebook.ads.redexgen.X.3m
            public static byte[] A09;
            public static String[] A0A = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", "E", "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
            public static final String A0B;
            public long A00;

            @Nullable
            public InterfaceC1027b6 A01;

            @Nullable
            public final InterfaceC1026b5 A02;
            public final Map<String, C1016av> A06 = new HashMap();
            public final C1017aw A04 = new C1017aw();
            public final C1017aw A03 = new C1017aw();
            public final List<Rect> A05 = new ArrayList(1);
            public final boolean A08 = false;
            public final boolean A07 = false;

            public static String A02(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 91);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A03() {
                A09 = new byte[]{Ev3Constants.Opcode.XOR16, 21, 20, 14, Ev3Constants.Opcode.SELECT16, 11, 20, 24, 10, 13, 18, 20, 19, 9, Ev3Constants.Opcode.SELECT16, 21, 28, 14, Ev3Constants.Opcode.SELECT16, 19, 18, 9, Ev3Constants.Opcode.SELECT16, 31, 24, 24, 19, Ev3Constants.Opcode.SELECT16, 16, 24, 28, 14, 8, 15, 24, 25, Ev3Constants.Opcode.SELECT16, 18, 15, Ev3Constants.Opcode.SELECT16, 20, 14, Ev3Constants.Opcode.SELECT16, 28, Ev3Constants.Opcode.SELECT16, 26, 15, 18, 8, 13, Ev3Constants.Opcode.SELECT16, 10, 21, 20, 30, 21, Ev3Constants.Opcode.SELECT16, 10, 20, 17, 17, Ev3Constants.Opcode.SELECT16, 19, 24, 11, 24, 15, Ev3Constants.Opcode.SELECT16, 15, 24, 9, 8, 15, 19, Ev3Constants.Opcode.SELECT16, 28, Ev3Constants.Opcode.SELECT16, 16, 24, 28, 14, 8, 15, 24, 16, 24, 19, 9, Ev3Constants.Opcode.SELECT16, 14, 20, 19, 30, 24, Ev3Constants.Opcode.SELECT16, 20, 9, Ev3Constants.Opcode.CP_GTEQ32, 14, Ev3Constants.Opcode.SELECT16, 16, 28, 25, 24, Ev3Constants.Opcode.SELECT16, 8, 13, Ev3Constants.Opcode.SELECT16, 18, 27, Ev3Constants.Opcode.SELECT16, 14, 8, 31, 11, 20, 24, 10, 14, Ev3Constants.Opcode.SELECT16, 9, 21, 28, 9, Ev3Constants.Opcode.SELECT16, 30, 18, 8, 17, 25, Ev3Constants.Opcode.SELECT16, 31, 24, Ev3Constants.Opcode.SELECT16, 18, 27, 27, 14, 30, 15, 24, 24, 19, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQ16, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.JR_NEQ16, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32};
            }

            static {
                A03();
                A0B = C01723m.class.getSimpleName();
            }

            {
                this.A02 = interfaceC1026b5;
            }

            public static Rect A00(@Nullable C1016av c1016av) {
                if (c1016av != null && c1016av.A02.top != Integer.MIN_VALUE && c1016av.A02.left != Integer.MIN_VALUE) {
                    Rect rect = c1016av.A02;
                    String[] strArr = A0A;
                    if (strArr[1].length() == strArr[6].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0A;
                    strArr2[1] = NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_ICON;
                    strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                    if (rect.right != Integer.MIN_VALUE && c1016av.A02.bottom != Integer.MIN_VALUE) {
                        return c1016av.A02;
                    }
                }
                throw new IllegalStateException(A02(0, 143, 38));
            }

            private C1016av A01(C1030b9 c1030b9, Rect rect, Rect rect2) {
                C1016av c1016avA03 = this.A06.get(c1030b9.A04);
                if (this.A04.A06(c1030b9)) {
                    if (c1016avA03 != null) {
                        c1016avA03.A01 = EnumC1020az.A04;
                    } else {
                        c1016avA03 = C1016av.A03(this.A00);
                        this.A06.put(c1030b9.A04, c1016avA03);
                    }
                }
                c1016avA03.A02.set(rect2);
                c1016avA03.A03.add(new Rect(rect));
                return c1016avA03;
            }

            private void A04(C1017aw c1017aw) {
                for (C1030b9 c1030b9 : c1017aw.A01()) {
                    C1016av c1016av = this.A06.get(c1030b9.A04);
                    if (c1016av == null) {
                        if (this.A02 != null) {
                            String str = A02(150, 36, 10) + c1030b9.A04;
                            throw new NullPointerException(A02(186, 10, 85));
                        }
                    } else {
                        c1016av.A01 = EnumC1020az.A03;
                        c1016av.A03.clear();
                        c1030b9.A03(this);
                        if (this.A08) {
                            Map<String, C1016av> map = this.A06;
                            String[] strArr = A0A;
                            if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A0A;
                            strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                            strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                            map.remove(c1016av);
                        } else {
                            continue;
                        }
                    }
                }
            }

            private void A05(C1017aw c1017aw) {
                Iterator it = c1017aw.A00().iterator();
                while (it.hasNext()) {
                    ((C1030b9) it.next()).A03(this);
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0458Fs
            public final void A3K(C1030b9 c1030b9, Rect rect, Rect rect2) {
                A01(c1030b9, rect, rect2);
                C1030b9 c1030b92 = c1030b9.A01;
                C1030b9 parentViewpointData = C1030b9.A08;
                if (c1030b92 == parentViewpointData) {
                    return;
                }
                boolean zA06 = this.A03.A06(c1030b92);
                C1016av parentViewProperties = this.A06.get(c1030b92.A04);
                if (zA06) {
                    if (parentViewProperties == null) {
                        parentViewProperties = C1016av.A03(this.A00);
                        parentViewProperties.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                        this.A06.put(c1030b92.A04, parentViewProperties);
                    } else {
                        parentViewProperties.A03.clear();
                        if (!this.A07 || c1030b92.A04()) {
                            parentViewProperties.A01 = EnumC1020az.A04;
                        }
                    }
                }
                parentViewProperties.A03.add(new Rect(rect));
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0458Fs
            public final void A3r(long j, List<Rect> viewportRects) {
                this.A00 = j;
                this.A05.clear();
                Iterator<Rect> it = viewportRects.iterator();
                while (it.hasNext()) {
                    this.A05.add(new Rect(it.next()));
                }
                Iterator it2 = this.A04.A01().iterator();
                while (it2.hasNext()) {
                    this.A06.remove(((C1030b9) it2.next()).A04);
                }
                Iterator it3 = this.A03.A01().iterator();
                while (it3.hasNext()) {
                    this.A06.remove(((C1030b9) it3.next()).A04);
                }
                Iterator<C1016av> it4 = this.A06.values().iterator();
                while (it4.hasNext()) {
                    it4.next().A03.clear();
                }
                this.A04.A04();
                this.A03.A04();
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0458Fs
            public final void A5H() {
                A05(this.A04);
                A04(this.A04);
                A05(this.A03);
                A04(this.A03);
                if (this.A01 != null) {
                    new C1015au(toString(), this, this.A05, this.A04.A00(), this.A03.A00());
                    throw new NullPointerException(A02(143, 7, 67));
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1019ay
            public final void A6q(C1030b9 c1030b9, Rect rect) {
                rect.setEmpty();
                Iterator it = this.A06.get(c1030b9.A04).A03.iterator();
                while (it.hasNext()) {
                    rect.union((Rect) it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1019ay
            public final EnumC1020az A81(C1030b9 c1030b9) {
                return this.A06.get(c1030b9.A04).A01;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1019ay
            public final void A83(Rect rect) {
                rect.setEmpty();
                Iterator<Rect> it = this.A05.iterator();
                while (it.hasNext()) {
                    rect.union(it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1019ay
            public final float A84(C1030b9 c1030b9) {
                C1016av c1016av = this.A06.get(c1030b9.A04);
                if (c1016av != null) {
                    Rect rectA00 = A00(c1016av);
                    int iHeight = rectA00.height() * rectA00.width();
                    int totalVisibleArea = 0;
                    for (Rect rect : c1016av.A03) {
                        totalVisibleArea += rect.height() * rect.width();
                    }
                    return totalVisibleArea / iHeight;
                }
                return 0.0f;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC0458Fs
            public final void AFB(@Nullable InterfaceC1027b6 interfaceC1027b6) {
                this.A01 = interfaceC1027b6;
            }
        });
    }
}
