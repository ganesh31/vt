package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0874Wg extends AbstractC0339Ak {
    public static byte[] A04;
    public static String[] A05 = {"WgYXI97W146UztDd2a1JJEY", "PsmwC9oqdyflgYHEgRnESYlgTeL5m", "sr0zZC", "IkxlPpvfN8PqekaVjdRKnPQ5qAHRvCRG", "ReX0ZTUtTZFjxgVLIFehD5WGT1dwWLSU", "UaiZSduPNT4pUzkcj0jxvMNPl1Qynet7", "ONHsqZM0nT", "E3MBww8xLldGzmr6Q6FQJNMbPzNXN"};
    public long A00;
    public ByteBuffer A01;
    public final C0342An A02 = new C0342An();
    public final int A03;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A04 = new byte[]{Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INIT_BYTES, 39};
    }

    static {
        A05();
    }

    public C0874Wg(int i) {
        this.A03 = i;
    }

    public static C0874Wg A02() {
        return new C0874Wg(0);
    }

    private ByteBuffer A04(int i) {
        int i2 = this.A03;
        if (i2 == 1) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            if (A05[6].length() == 5) {
                throw new RuntimeException();
            }
            A05[4] = "fER9zQpCkdGo4Mwu26bVu9SaUs9Fh1Su";
            return byteBufferAllocate;
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.A01;
        throw new IllegalStateException(A03(4, 18, 20) + (byteBuffer == null ? 0 : byteBuffer.capacity()) + A03(0, 3, 74) + i + A03(3, 1, 68));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0339Ak
    public final void A07() {
        super.A07();
        ByteBuffer byteBuffer = this.A01;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final void A08() {
        this.A01.flip();
    }

    public final void A09(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.A01;
        if (byteBuffer == null) {
            this.A01 = A04(i);
            return;
        }
        int position = byteBuffer.capacity();
        int iPosition = this.A01.position();
        int capacity = iPosition + i;
        if (position >= capacity) {
            return;
        }
        ByteBuffer byteBufferA04 = A04(capacity);
        if (iPosition > 0) {
            this.A01.position(0);
            this.A01.limit(iPosition);
            byteBufferA04.put(this.A01);
        }
        this.A01 = byteBufferA04;
        int position2 = A05[6].length();
        if (position2 == 5) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[2] = "FWU9S4";
        strArr[0] = "hmujVtIh5DBUtGb3epSbNIE";
    }

    public final boolean A0A() {
        return A06(1073741824);
    }

    public final boolean A0B() {
        if (this.A01 == null) {
            int i = this.A03;
            if (A05[4].charAt(30) != 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[2] = "8PuFrx";
            strArr[0] = "MogEwKvIx3RF4VQZDhNq5vz";
            if (i == 0) {
                return true;
            }
        }
        return false;
    }
}
