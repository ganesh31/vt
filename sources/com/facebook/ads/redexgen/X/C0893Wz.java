package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Wz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0893Wz<T> implements InterfaceC02888k<T> {
    public static byte[] A06;
    public C02818c A00;
    public C02818c A01;
    public List<C0893Wz<T>.RecordFileBasedFetch> A02 = new ArrayList();
    public boolean A03;
    public final C02808b A04;
    public final C02958r A05;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{-28, 2, 15, Ev3Constants.Opcode.ARRAY, 16, 15, 13, 26, Ev3Constants.Opcode.ARRAY, 5, 6, 13, 6, 21, 6, Ev3Constants.Opcode.ARRAY, 4, 22, 19, 20, 16, 19, 20, Ev3Constants.Opcode.ARRAY, 17, 16, 10, 15, 21, 10, 15, 8, Ev3Constants.Opcode.ARRAY, 2, 21, Ev3Constants.Opcode.ARRAY, 21, 9, 6, Ev3Constants.Opcode.ARRAY, 5, 2, 21, 2, 3, 2, 20, 6, Ev3Constants.Opcode.ARRAY, 20, 21, 2, 19, 21, Ev3Constants.Opcode.MAILBOX_READ, 12, 9, 10, 6, 9, -73, 7, 6, 10, 0, 11, 0, 6, 5, -73, 0, 10, -73, -8, 11, -73, -65, -68, -5, Ev3Constants.Opcode.ARRAY_READ, -68, -5, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, -73, -8, 5, -5, -73, 9, -4, -6, 6, 9, -5, -73, -3, 0, 3, -4, -73, 10, -4, 8, 12, -4, 5, -6, -4, -73, 10, 11, -8, 9, 11, 10, -73, -8, 11, -73, -65, -68, -5, Ev3Constants.Opcode.ARRAY_READ, -68, -5, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, -73, -5, -8, 11, -8, -73, -1, -8, 10, -73, 7, 9, 6, -7, -8, -7, 3, 16, -73, -7, -4, -4, 5, -73, 3, 6, 10, 11, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -28, -31, -30, -34, -31, Ev3Constants.Opcode.TIMER_READ_US, -33, -34, -30, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_OPEN, -30, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READY, -29, Ev3Constants.Opcode.TIMER_READ_US, -105, -108, Ev3Constants.Opcode.COM_GET, -101, -108, Ev3Constants.Opcode.COM_GET, -104, -101, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READDATA, -28, -29, Ev3Constants.Opcode.TIMER_READ_US, -31, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, -34, -31, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, -30, Ev3Constants.Opcode.COM_SET, -32, -28, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, -24, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, -30, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, -108, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, -29, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, -30, Ev3Constants.Opcode.TIMER_READ_US, -33, -31, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_TEST, -24, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_TEST, -34, -30, -29, -27, 0, 8, 11, 4, 3, -65, 19, 14, -65, 0, 3, 3, -65, 3, 0, 19, 0, -65, 19, 14, -65, 11, 14, 6, -72, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_TEST, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, -110, -26, -31, -110, Ev3Constants.Opcode.COM_TEST, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -28, -110, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, -26, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, -27, Ev3Constants.Opcode.COM_WRITEFILE, -9, 18, 26, 29, 22, 21, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.COM_READDATA, 23, 22, Ev3Constants.Opcode.AND16, 20, 25, Ev3Constants.Opcode.COM_READDATA, 21, 18, Ev3Constants.Opcode.AND16, 18, Ev3Constants.Opcode.COM_READDATA, 23, 35, 32, 30, Ev3Constants.Opcode.COM_READDATA, 29, 32, 24, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, -4, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, -4, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, -4, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR, -4, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, 5, 32, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.AND8, 35, -33, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, -33, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, 35, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, -33, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.AND8, -33, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, 43, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_16, 31, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVEF_32, 27, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, 43, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_16, 29, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_32, -7, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, -8, 11, 9, 21, 24, 10, -20, 15, 18, 11, -24, 7, 25, 11, 10, -8, 11, 9, 21, 24, 10, -22, 7, 26, 7, 8, 7, 25, 11, Ev3Constants.Opcode.FILENAME, 15, 25, Ev3Constants.Opcode.FILENAME, 9, 18, 21, 25, 11, 10, -24, 1, -2, 1, 2, 10, 1, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -27, -8, -10, 2, 5, -9, Ev3Constants.Opcode.MAILBOX_WRITE, -4, -1, -8, Ev3Constants.Opcode.COM_TEST, -12, 6, -8, -9, -27, -8, -10, 2, 5, -9, Ev3Constants.Opcode.COM_WRITEFILE, -12, 7, -12, -11, -12, 6, -8, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -7, -8, 7, -10, -5, 11, 29, 26, 27, 23, 26, 5, 2, 21, 2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/Wz<TT;>.RecordFileBasedFetch;)Z */
    public synchronized boolean A06(X0 x0) {
        if (!this.A02.remove(x0)) {
            return false;
        }
        if (x0.A5P() > 0 && x0.A01().A02.A05(x0.A01().A01).equals(this.A01)) {
            this.A01 = x0.A00().A02;
        }
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    public C0893Wz(C02858h c02858h, InterfaceC02938p interfaceC02938p) throws IOException {
        this.A05 = new C02958r(c02858h.A04(A00(ErrorMessages.ERROR_BLUETOOTH_NOT_CONNECTED_TO_DEVICE, 4, 63)), interfaceC02938p);
        this.A04 = new C02808b(new File(c02858h.A05(), A00(509, 6, 70)));
        this.A00 = this.A04.A03();
        A05(interfaceC02938p);
        this.A01 = this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A02(int i, int i2) throws IOException {
        this.A00 = new C02818c(i, i2);
        this.A04.A04(this.A00);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.X0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/Wz<TT;>.RecordFileBasedFetch;)V */
    public synchronized void A03(X0 x0) throws C02978t {
        if (!this.A03) {
            if (A06(x0)) {
                if (x0.A5P() == 0) {
                    return;
                }
                if (this.A00.A04(x0.A00().A02) == 0) {
                    try {
                        Iterator<C02928o> it = x0.A00.iterator();
                        while (it.hasNext()) {
                            if (it.next().A00 == this.A05.A07() && this.A05.A0D()) {
                                A02(this.A05.A06(), 0);
                            } else {
                                A02(this.A05.A06(), x0.A00().A00);
                                break;
                            }
                        }
                        if (this.A01.A04(this.A00) < 0) {
                            this.A01 = this.A00;
                        }
                        return;
                    } catch (IOException e) {
                        throw new C02978t(A00(361, 30, 93), e);
                    }
                }
                throw new C02978t(A00(0, 54, 63));
            }
            throw new C02978t(A00(466, 43, 49));
        }
        throw new C02978t(A00(427, 39, 68));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Incorrect condition in loop: B:7:0x0066 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A05(com.facebook.ads.redexgen.X.InterfaceC02938p r11) throws java.io.IOException {
        /*
            r10 = this;
            com.facebook.ads.redexgen.X.8r r0 = r10.A05
            int r0 = r0.A06()
            r5 = 0
            com.facebook.ads.redexgen.X.8c r3 = new com.facebook.ads.redexgen.X.8c
            r3.<init>(r0, r5)
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r3.A04(r0)
            r4 = 3
            r9 = 2
            r8 = 1
            if (r0 <= 0) goto L5c
            java.util.Locale r7 = java.util.Locale.US
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r0.A02()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r5] = r0
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r0.A03()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r8] = r0
            int r0 = r3.A02()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r9] = r0
            int r0 = r3.A03()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r4] = r0
            r2 = 54
            r1 = 102(0x66, float:1.43E-43)
            r0 = 53
            java.lang.String r0 = A00(r2, r1, r0)
            java.lang.String r0 = java.lang.String.format(r7, r0, r6)
            r11.AEL(r0)
            r10.A00 = r3
        L5b:
            return
        L5c:
            int r1 = r3.A02()
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r0.A02()
            if (r1 >= r0) goto L5b
            com.facebook.ads.redexgen.X.8r r0 = r10.A05
            boolean r0 = r0.A0D()
            if (r0 == 0) goto L7c
            com.facebook.ads.redexgen.X.8c r3 = new com.facebook.ads.redexgen.X.8c
            com.facebook.ads.redexgen.X.8r r0 = r10.A05
            int r0 = r0.A06()
            r3.<init>(r0, r5)
            goto L5c
        L7c:
            java.util.Locale r7 = java.util.Locale.US
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r0.A02()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r5] = r0
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            int r0 = r0.A03()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r8] = r0
            int r0 = r3.A02()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r9] = r0
            r2 = 156(0x9c, float:2.19E-43)
            r1 = 101(0x65, float:1.42E-43)
            r0 = 13
            java.lang.String r0 = A00(r2, r1, r0)
            java.lang.String r0 = java.lang.String.format(r7, r0, r6)
            r11.AEL(r0)
            com.facebook.ads.redexgen.X.8r r0 = r10.A05
            int r2 = r0.A06()
            com.facebook.ads.redexgen.X.8r r0 = r10.A05
            int r1 = r0.A07()
            com.facebook.ads.redexgen.X.8c r0 = new com.facebook.ads.redexgen.X.8c
            r0.<init>(r2, r1)
            r10.A00 = r0
            com.facebook.ads.redexgen.X.8b r1 = r10.A04
            com.facebook.ads.redexgen.X.8c r0 = r10.A00
            r1.A04(r0)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0893Wz.A05(com.facebook.ads.redexgen.X.8p):void");
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.X0 != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.X.InterfaceC02888k
    public final synchronized InterfaceC02878j A5O(byte[] bArr, int[] iArr) throws C02978t {
        C0893Wz<T>.RecordFileBasedFetch x0;
        if (!this.A03) {
            int i = 0;
            int i2 = 0;
            try {
                ArrayList arrayList = new ArrayList();
                boolean z = true;
                while (true) {
                    C02838f sequenceFetchResult = this.A05.A0A(this.A01.A02(), this.A01.A03(), bArr, i, iArr, i2);
                    int iA00 = sequenceFetchResult.A01().A00();
                    int storageOffset = sequenceFetchResult.A01().A01();
                    int i3 = iA00 - storageOffset;
                    int storageOffset2 = sequenceFetchResult.A01().A02();
                    i += storageOffset2;
                    i2 += i3;
                    if (sequenceFetchResult.A01().A03() == EnumC02828d.A02) {
                        arrayList.add(sequenceFetchResult);
                    }
                    if (sequenceFetchResult.A01().A03() == EnumC02828d.A03) {
                        break;
                    }
                    if (sequenceFetchResult.A01().A03() == EnumC02828d.A04) {
                        int countsOffset = this.A05.A06();
                        int storageOffset3 = this.A05.A08();
                        int countsOffset2 = countsOffset + storageOffset3;
                        int storageOffset4 = this.A01.A02();
                        if (countsOffset2 != storageOffset4 + 1) {
                            this.A01 = new C02818c(this.A01.A02() + 1, 0);
                        } else {
                            z = false;
                            break;
                        }
                    } else {
                        this.A01 = this.A01.A05(i3);
                    }
                }
                x0 = new X0(this, arrayList, z);
                this.A02.add(x0);
                if (!arrayList.isEmpty()) {
                    C02818c c02818c = x0.A01().A02;
                    int storageOffset5 = x0.A01().A01;
                    this.A01 = c02818c.A05(storageOffset5);
                }
            } catch (IOException e) {
                throw new C02978t(A00(306, 29, 79), e);
            }
        } else {
            throw new C02978t(A00(391, 36, 119));
        }
        return x0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC02888k
    public final synchronized int A7U() throws C02978t {
        int iA09;
        if (!this.A03) {
            try {
                iA09 = this.A05.A09();
                int iA02 = this.A00.A02();
                int count = this.A05.A06();
                if (iA02 == count) {
                    int count2 = this.A00.A03();
                    iA09 -= count2;
                }
            } catch (IOException e) {
                throw new C02978t(A00(335, 26, 122), e);
            }
        } else {
            throw new C02978t(A00(427, 39, 68));
        }
        return iA09;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC02888k
    public final synchronized void AFV(byte[] bArr) throws C02978t {
        if (!this.A03) {
            try {
                this.A05.A0C(bArr);
            } catch (IOException e) {
                throw new C02978t(A00(257, 25, 61), e);
            }
        } else {
            throw new C02978t(A00(427, 39, 68));
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC02888k
    public final synchronized void clear() throws C02978t {
        try {
            this.A05.A0B();
            A02(this.A05.A06(), 0);
            this.A02.clear();
        } catch (IOException e) {
            throw new C02978t(A00(282, 24, 16), e);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wz != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        this.A02.clear();
        this.A04.close();
        this.A05.close();
    }
}
