package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CN {
    public static byte[] A0B;
    public static final int A0C;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public final int[] A09 = new int[255];
    public final C0492Hc A0A = new C0492Hc(255);

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0B = new byte[]{Ev3Constants.Opcode.JR_GTEQ32, -110, -110, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.OUTPUT_POSITION, -66, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -70, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT32, -107, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -103, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, -70, -69, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LT32, -74, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, -70, Ev3Constants.Opcode.OUTPUT_POSITION, -72, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LT32, -75, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_LT32, -74, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.ARRAY, -70, -65, Ev3Constants.Opcode.ARRAY, -68, -68, -69, -66, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -75, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_EQ8, -65, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -71, Ev3Constants.Opcode.JR_EQ8, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, -75, -65, -75, -69, -70};
    }

    static {
        A01();
        A0C = C0508Hs.A08(A00(0, 4, 33));
    }

    public final void A02() {
        this.A03 = 0;
        this.A04 = 0;
        this.A05 = 0L;
        this.A08 = 0L;
        this.A07 = 0L;
        this.A06 = 0L;
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
    }

    public final boolean A03(BW bw, boolean z) throws InterruptedException, IOException {
        this.A0A.A0V();
        A02();
        boolean hasEnoughBytes = bw.A70() == -1 || bw.A70() - bw.A7K() >= 27;
        if (hasEnoughBytes) {
            boolean hasEnoughBytes2 = bw.ADQ(this.A0A.A00, 0, 27, true);
            if (hasEnoughBytes2) {
                if (this.A0A.A0M() != A0C) {
                    if (z) {
                        return false;
                    }
                    throw new C9Y(A00(4, 46, 60));
                }
                this.A03 = this.A0A.A0E();
                if (this.A03 != 0) {
                    if (z) {
                        return false;
                    }
                    throw new C9Y(A00(50, 31, 66));
                }
                this.A04 = this.A0A.A0E();
                this.A05 = this.A0A.A0J();
                this.A08 = this.A0A.A0K();
                this.A07 = this.A0A.A0K();
                this.A06 = this.A0A.A0K();
                this.A02 = this.A0A.A0E();
                this.A01 = this.A02 + 27;
                this.A0A.A0V();
                bw.ADP(this.A0A.A00, 0, this.A02);
                for (int i = 0; i < this.A02; i++) {
                    this.A09[i] = this.A0A.A0E();
                    int i2 = this.A00;
                    this.A00 = i2 + this.A09[i];
                }
                return true;
            }
        }
        if (z) {
            return false;
        }
        throw new EOFException();
    }
}
