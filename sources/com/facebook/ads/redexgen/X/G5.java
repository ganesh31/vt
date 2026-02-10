package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: assets/audience_network.dex */
public final class G5 {
    public static byte[] A00;
    public static String[] A01 = {"mrSAwXtvA48pKDbYm7Wldl5aXQuRkGdI", "fbJ004pbEzPzRxWccwuVKG55hrVCh", "rUGvTWjAKrexOA4wkcPi8vLiUWrJjNTX", "GXri66PfJCwBQDboa2OTJvm", "EWHNad80frv4tcDt6njDAOtFLZM1nox1", "w8DKXrbkod7LTDg6ra7kwJaOsoQJy0WV", "9chw5e5", "pdwJMmZou7a5Bc5N0u9b6z7FU4fjoJm4"};
    public static final Pattern A02;
    public static final Pattern A03;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].charAt(7) == 'a') {
                throw new RuntimeException();
            }
            A01[4] = "NgHJChfDsWA9aQDgFnI07vXtmTssrLt0";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 103);
            i4++;
        }
    }

    public static void A03() {
        A00 = new byte[]{7, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_CLOSE, 16, 8, -3, -5, 12, -3, -4, -72, -17, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -18, -20, -20, Ev3Constants.Opcode.FILENAME, -72, -33, 7, 12, -72, -12, 9, 22, 7, 9, 18, 24, 5, 11, 9, 23, Ev3Constants.Opcode.ARRAY_APPEND, 17, 25, 23, 24, Ev3Constants.Opcode.ARRAY_APPEND, 9, 18, 8, Ev3Constants.Opcode.ARRAY_APPEND, 27, 13, 24, 12, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.MOVE16_F, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 30, 1, 1, -7, Ev3Constants.Opcode.CP_LTEQ16, -30, 2, 7, 3, 2, 24, -3, -27, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.FILENAME, -34, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, 3, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -75, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_POSITION};
    }

    static {
        A03();
        A02 = Pattern.compile(A02(52, 16, 114));
        A03 = Pattern.compile(A02(68, 22, 32));
    }

    public static float A00(String str) throws NumberFormatException {
        if (str.endsWith(A02(0, 1, 123))) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException(A02(23, 27, 61));
    }

    public static long A01(String str) throws NumberFormatException {
        long j = 0;
        String[] strArrA0m = C0508Hs.A0m(str, A02(50, 2, 16));
        for (String str2 : C0508Hs.A0l(strArrA0m[0], A02(1, 1, 56))) {
            long value = Long.parseLong(str2);
            j = (60 * j) + value;
        }
        long j2 = j * 1000;
        if (strArrA0m.length == 2) {
            long value2 = Long.parseLong(strArrA0m[1]);
            j2 += value2;
        }
        return 1000 * j2;
    }

    public static void A04(C0492Hc c0492Hc) throws FS {
        String strA0P = c0492Hc.A0P();
        if (strA0P != null && A03.matcher(strA0P).matches()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        String line = A02(2, 21, 49);
        sb.append(line);
        sb.append(strA0P);
        throw new FS(sb.toString());
    }
}
