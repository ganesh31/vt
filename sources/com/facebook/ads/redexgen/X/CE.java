package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public final class CE {
    public static byte[] A00;
    public static String[] A01 = {"vniJFRP", "oJtPNZwcQG6hLH64wW6tXvk3sbQ9WwGW", "zry57w6QfhfaFpFxdZgKHC1xYn", "fo4QeY", "i9CLNlynjhorIFu8zs9NEh7lWGRKe1E6", "M5SbcVIJ6zX6bTvbAFwxovtl6mtBjy6T", "O1VKgn8XNf4GQEXWcT9RCCs6YBao3Pp0", "jcDd8FEzgCzhSc3FOh8Nko0kxmmUpCTh"};

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-28, 7, 7, -4, Ev3Constants.Opcode.COM_TEST, 8, 3, 1, -23, 8, -3, 0, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ32, -69, -70, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.WRITE8, -69, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ16, -65, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.JR_LTEQ32};
    }

    static {
        A04();
    }

    public static int A00(byte[] bArr) {
        CD parsedAtom = A01(bArr);
        if (parsedAtom != null) {
            return parsedAtom.A00;
        }
        if (A01[0].length() == 21) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "fw1Vu3";
        strArr[2] = "Fgm9cv2CAdprrHHvAJvClRGcka";
        return -1;
    }

    @Nullable
    public static CD A01(byte[] bArr) {
        C0492Hc c0492Hc = new C0492Hc(bArr);
        if (c0492Hc.A07() < 32) {
            return null;
        }
        c0492Hc.A0Y(0);
        if (c0492Hc.A08() != c0492Hc.A04() + 4 || c0492Hc.A08() != AbstractC0369Bw.A0s) {
            return null;
        }
        int dataSize = AbstractC0369Bw.A01(c0492Hc.A08());
        if (dataSize > 1) {
            Log.w(A02(0, 12, 98), A02(12, 26, 36) + dataSize);
            return null;
        }
        UUID uuid = new UUID(c0492Hc.A0L(), c0492Hc.A0L());
        if (dataSize == 1) {
            int atomType = c0492Hc.A0H() * 16;
            if (A01[0].length() == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "thpi9L";
            strArr[2] = "TMAT5NZ1bWTkNSNpNaLonMSfAF";
            c0492Hc.A0Z(atomType);
        }
        int iA0H = c0492Hc.A0H();
        if (iA0H != c0492Hc.A04()) {
            return null;
        }
        byte[] bArr2 = new byte[iA0H];
        c0492Hc.A0c(bArr2, 0, iA0H);
        return new CD(uuid, dataSize, bArr2);
    }

    @Nullable
    public static UUID A03(byte[] bArr) {
        CD parsedAtom = A01(bArr);
        if (parsedAtom != null) {
            return parsedAtom.A01;
        }
        return null;
    }
}
