package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ui, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0827Ui implements GX {
    public static byte[] A00;
    public static final GW A01;
    public static final C0827Ui A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE8_F, 2, 26, 26, 14, Ev3Constants.Opcode.CP_LTEQF, 4, 24, 2, 5, 20, 18};
    }

    static {
        A01();
        A02 = new C0827Ui();
        A01 = new C0828Uj();
    }

    public C0827Ui() {
    }

    public /* synthetic */ C0827Ui(C0828Uj c0828Uj) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0467Gb c0467Gb) throws IOException {
        throw new IOException(A00(0, 12, 28));
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        throw new UnsupportedOperationException();
    }
}
