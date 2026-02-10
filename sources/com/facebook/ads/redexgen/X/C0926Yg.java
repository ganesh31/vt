package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Yg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0926Yg implements C4H {
    public static byte[] A08;
    public static String[] A09 = {"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
    public int A00;
    public InterfaceC01462k<C01803u> A01;
    public final InterfaceC01793t A02;
    public final C4I A03;
    public final Runnable A04;
    public final ArrayList<C01803u> A05;
    public final ArrayList<C01803u> A06;
    public final boolean A07;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, -74, -66, -75, Ev3Constants.Opcode.JR_LTF, -68, -73, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_LTF, -74, -73, Ev3Constants.Opcode.JR_LTF, -69, Ev3Constants.Opcode.FILE, -73, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -74, -71, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_WAIT, -57, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, -24, -23, -103, -20, -31, -24, -18, -27, Ev3Constants.Opcode.MAILBOX_CLOSE, -103, Ev3Constants.Opcode.MAILBOX_TEST, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -19, -34, Ev3Constants.Opcode.OUTPUT_POLARITY, 30, 19, 26, 32, 23, 15, Ev3Constants.Opcode.READF, 25, 26, 31, Ev3Constants.Opcode.READF, 15, 20, 30, 27, 12, 31, 14, 19, Ev3Constants.Opcode.READF, 12, 15, 15, Ev3Constants.Opcode.READF, 26, 29, Ev3Constants.Opcode.READF, 24, 26, Ev3Constants.Opcode.OR16, 16, Ev3Constants.Opcode.READF, 17, 26, 29, Ev3Constants.Opcode.READF, 27, 29, 16, Ev3Constants.Opcode.READF, 23, 12, Ev3Constants.Opcode.AND8, 26, 32, 31};
    }

    static {
        A03();
    }

    public C0926Yg(InterfaceC01793t interfaceC01793t) {
        this(interfaceC01793t, false);
    }

    public C0926Yg(InterfaceC01793t interfaceC01793t, boolean z) {
        this.A01 = new C0939Yw(30);
        this.A05 = new ArrayList<>();
        this.A06 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC01793t;
        this.A07 = z;
        this.A03 = new C4I(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int A00(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0926Yg.A00(int, int):int");
    }

    private final int A01(int i, int i2) {
        int size = this.A06.size();
        while (i2 < size) {
            C01803u c01803u = this.A06.get(i2);
            int i3 = c01803u.A00;
            if (i3 == 8) {
                int count = c01803u.A02;
                if (count == i) {
                    i = c01803u.A01;
                } else {
                    int count2 = c01803u.A02;
                    if (count2 < i) {
                        i--;
                    }
                    int count3 = c01803u.A01;
                    if (count3 <= i) {
                        i++;
                    }
                }
            } else {
                int count4 = c01803u.A02;
                if (count4 <= i) {
                    int i4 = c01803u.A00;
                    if (i4 == 2) {
                        int i5 = c01803u.A02;
                        int count5 = c01803u.A01;
                        if (i < i5 + count5) {
                            return -1;
                        }
                        int count6 = c01803u.A01;
                        i -= count6;
                    } else {
                        int i6 = c01803u.A00;
                        String[] strArr = A09;
                        String str = strArr[6];
                        String str2 = strArr[5];
                        int i7 = str.charAt(31);
                        int count7 = str2.charAt(31);
                        if (i7 != count7) {
                            throw new RuntimeException();
                        }
                        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
                        if (i6 == 1) {
                            int count8 = c01803u.A01;
                            i += count8;
                        }
                    }
                } else {
                    continue;
                }
            }
            i2++;
        }
        return i;
    }

    private void A04(C01803u c01803u) {
        A09(c01803u);
    }

    private void A05(C01803u c01803u) {
        A09(c01803u);
    }

    private void A06(C01803u c01803u) {
        int i = c01803u.A02;
        int i2 = 0;
        int i3 = c01803u.A02;
        int tmpStart = c01803u.A01;
        int i4 = i3 + tmpStart;
        char c = 65535;
        int i5 = c01803u.A02;
        while (i5 < i4) {
            int tmpEnd = 0;
            if (this.A02.A5S(i5) != null || A0C(i5)) {
                if (c == 0) {
                    A08(A9z(2, i, i2, null));
                    tmpEnd = 1;
                }
                c = 1;
            } else {
                if (c == 1) {
                    A09(A9z(2, i, i2, null));
                    tmpEnd = 1;
                }
                c = 0;
            }
            if (tmpEnd != 0) {
                i5 -= i2;
                i4 -= i2;
                i2 = 1;
            } else {
                i2++;
            }
            i5++;
        }
        int tmpStart2 = c01803u.A01;
        if (i2 != tmpStart2) {
            ADz(c01803u);
            c01803u = A9z(2, i, i2, null);
        }
        if (c == 0) {
            A08(c01803u);
        } else {
            A09(c01803u);
        }
    }

    private void A07(C01803u c01803u) {
        int i = c01803u.A02;
        int i2 = 0;
        int i3 = c01803u.A02;
        int tmpStart = c01803u.A01;
        int position = i3 + tmpStart;
        char c = 65535;
        int type = c01803u.A02;
        while (true) {
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int tmpCount = str.charAt(31);
            int tmpStart2 = str2.charAt(31);
            if (tmpCount != tmpStart2) {
                throw new RuntimeException();
            }
            A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
            if (type < position) {
                if (this.A02.A5S(type) != null || A0C(type)) {
                    if (c == 0) {
                        A08(A9z(4, i, i2, c01803u.A03));
                        i2 = 0;
                        i = type;
                    }
                    c = 1;
                } else {
                    if (c == 1) {
                        A09(A9z(4, i, i2, c01803u.A03));
                        i2 = 0;
                        i = type;
                    }
                    c = 0;
                }
                i2++;
                type++;
            } else {
                int tmpStart3 = c01803u.A01;
                if (i2 != tmpStart3) {
                    Object obj = c01803u.A03;
                    ADz(c01803u);
                    c01803u = A9z(4, i, i2, obj);
                }
                if (c == 0) {
                    A08(c01803u);
                    return;
                } else {
                    A09(c01803u);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A08(com.facebook.ads.redexgen.X.C01803u r12) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0926Yg.A08(com.facebook.ads.redexgen.X.3u):void");
    }

    private void A09(C01803u c01803u) {
        this.A06.add(c01803u);
        int i = c01803u.A00;
        if (i == 1) {
            this.A02.AA0(c01803u.A02, c01803u.A01);
            return;
        }
        if (i == 2) {
            this.A02.AA3(c01803u.A02, c01803u.A01);
            return;
        }
        if (i == 4) {
            this.A02.A9g(c01803u.A02, c01803u.A01, c01803u.A03);
        } else {
            if (i == 8) {
                this.A02.AA1(c01803u.A02, c01803u.A01);
                return;
            }
            throw new IllegalArgumentException(A02(0, 27, 5) + c01803u);
        }
    }

    private final void A0A(C01803u c01803u, int i) {
        this.A02.AAi(c01803u);
        int i2 = c01803u.A00;
        if (i2 == 2) {
            this.A02.AA2(i, c01803u.A01);
        } else {
            if (i2 == 4) {
                this.A02.A9g(i, c01803u.A01, c01803u.A03);
                return;
            }
            throw new IllegalArgumentException(A02(27, 58, 35));
        }
    }

    private final void A0B(List<C01803u> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ADz(list.get(i));
        }
        list.clear();
    }

    private boolean A0C(int i) {
        int size = this.A06.size();
        for (int pos = 0; pos < size; pos++) {
            C01803u c01803u = this.A06.get(pos);
            int i2 = c01803u.A00;
            if (i2 == 8) {
                int i3 = c01803u.A01;
                int count = pos + 1;
                if (A01(i3, count) == i) {
                    return true;
                }
            } else {
                int i4 = c01803u.A00;
                int i5 = A09[4].length();
                if (i5 == 28) {
                    throw new RuntimeException();
                }
                A09[7] = "h3FT";
                if (i4 == 1) {
                    int i6 = c01803u.A02;
                    int count2 = c01803u.A01;
                    int i7 = i6 + count2;
                    for (int i8 = c01803u.A02; i8 < i7; i8++) {
                        int count3 = pos + 1;
                        if (A01(i8, count3) == i) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final int A0D(int i) {
        return A01(i, 0);
    }

    public final int A0E(int i) {
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            C01803u c01803u = this.A05.get(i2);
            int i3 = c01803u.A00;
            if (i3 == 1) {
                int size2 = c01803u.A02;
                if (size2 <= i) {
                    int size3 = c01803u.A01;
                    i += size3;
                }
            } else if (i3 == 2) {
                int size4 = c01803u.A02;
                if (size4 <= i) {
                    int i4 = c01803u.A02;
                    int size5 = c01803u.A01;
                    if (i4 + size5 > i) {
                        return -1;
                    }
                    int size6 = c01803u.A01;
                    i -= size6;
                } else {
                    continue;
                }
            } else if (i3 == 8) {
                int size7 = c01803u.A02;
                if (size7 == i) {
                    i = c01803u.A01;
                } else {
                    int size8 = c01803u.A02;
                    if (size8 < i) {
                        i--;
                    }
                    int size9 = c01803u.A01;
                    if (size9 <= i) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    public final void A0F() {
        int size = this.A06.size();
        for (int i = 0; i < size; i++) {
            this.A02.AAk(this.A06.get(i));
        }
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int size = this.A05.size();
        for (int i = 0; i < size; i++) {
            C01803u c01803u = this.A05.get(i);
            int i2 = c01803u.A00;
            if (i2 == 1) {
                this.A02.AAk(c01803u);
                InterfaceC01793t interfaceC01793t = this.A02;
                int i3 = c01803u.A02;
                int count = c01803u.A01;
                interfaceC01793t.AA0(i3, count);
            } else if (i2 == 2) {
                this.A02.AAk(c01803u);
                InterfaceC01793t interfaceC01793t2 = this.A02;
                int i4 = c01803u.A02;
                int i5 = c01803u.A01;
                if (A09[0].charAt(28) != 65) {
                    A09[0] = "CM7MK7KhSxDopOj0YrHNMoPSB3hYAvlM";
                    interfaceC01793t2.AA2(i4, i5);
                } else {
                    A09[0] = "0a4GBd0juwjU6ZOPGBL8pgIRsQZTAwEC";
                    interfaceC01793t2.AA2(i4, i5);
                }
            } else if (i2 == 4) {
                this.A02.AAk(c01803u);
                InterfaceC01793t interfaceC01793t3 = this.A02;
                int i6 = c01803u.A02;
                int i7 = c01803u.A01;
                if (A09[0].charAt(28) != 65) {
                    throw new RuntimeException();
                }
                A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
                interfaceC01793t3.A9g(i6, i7, c01803u.A03);
            } else if (i2 == 8) {
                this.A02.AAk(c01803u);
                InterfaceC01793t interfaceC01793t4 = this.A02;
                int i8 = c01803u.A02;
                int count2 = c01803u.A01;
                interfaceC01793t4.AA1(i8, count2);
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        A0B(this.A05);
        this.A00 = 0;
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int size = this.A05.size();
        for (int i = 0; i < size; i++) {
            C01803u c01803u = this.A05.get(i);
            int i2 = c01803u.A00;
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int i3 = str.charAt(31);
            int count = str2.charAt(31);
            if (i3 != count) {
                throw new RuntimeException();
            }
            A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
            if (i2 == 1) {
                A04(c01803u);
            } else if (i2 == 2) {
                A06(c01803u);
            } else if (i2 == 4) {
                A07(c01803u);
            } else if (i2 == 8) {
                A05(c01803u);
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        return this.A05.size() > 0;
    }

    public final boolean A0K() {
        return (this.A06.isEmpty() || this.A05.isEmpty()) ? false : true;
    }

    public final boolean A0L(int i) {
        return (this.A00 & i) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.C4H
    public final C01803u A9z(int i, int i2, int i3, Object obj) {
        C01803u op = this.A01.A2P();
        if (op == null) {
            return new C01803u(i, i2, i3, obj);
        }
        op.A00 = i;
        op.A02 = i2;
        op.A01 = i3;
        op.A03 = obj;
        return op;
    }

    @Override // com.facebook.ads.redexgen.X.C4H
    public final void ADz(C01803u c01803u) {
        if (!this.A07) {
            c01803u.A03 = null;
            this.A01.AE7(c01803u);
        }
    }
}
