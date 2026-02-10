package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public abstract class BN extends AbstractC0872We<BK, BJ, FS> implements V6 {
    public static byte[] A01;
    public final String A00;

    static {
        A0J();
    }

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A01 = new byte[]{-68, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_WRITE};
    }

    public abstract FR A0b(byte[] bArr, int i, boolean z) throws FS;

    public BN(String str) throws IllegalStateException {
        super(new BK[2], new BJ[2]);
        this.A00 = str;
        A0Y(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0872We
    /* renamed from: A0E, reason: merged with bridge method [inline-methods] */
    public final FS A0W(BK bk, BJ bj, boolean z) {
        try {
            ByteBuffer inputData = bk.A01;
            bj.A09(((C0874Wg) bk).A00, A0b(inputData.array(), inputData.limit(), z), bk.A00);
            bj.A01(Integer.MIN_VALUE);
            return null;
        } catch (FS e) {
            return e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0872We
    /* renamed from: A0F, reason: merged with bridge method [inline-methods] */
    public final FS A0X(Throwable th) {
        return new FS(A0I(0, 23, 36), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0872We
    /* renamed from: A0G, reason: merged with bridge method [inline-methods] */
    public final BK A0T() {
        return new BK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0872We
    /* renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final BJ A0V() {
        return new BJ(this) { // from class: com.facebook.ads.redexgen.X.3A
            public final BN A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.X.BJ
            public final void A08() {
                this.A00.A0a(this);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0872We
    /* renamed from: A0c, reason: merged with bridge method [inline-methods] */
    public final void A0a(BJ bj) {
        super.A0a(bj);
    }

    @Override // com.facebook.ads.redexgen.X.V6
    public final void AF5(long j) {
    }
}
