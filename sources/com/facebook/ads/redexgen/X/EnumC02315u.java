package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC02315u {
    A04(A01(16, 5, 50)),
    A06(A01(27, 5, 29)),
    A05(A01(21, 6, 93));

    public static byte[] A01;
    public static String[] A02 = {"k9IbPcfog7a2vud71ZD1yiSptuKC", "7LgXLJxVBX0dpNGH2cpdo2FqGbwHr2dh", "LRipwKypnEKMqg6PamR7G8YuQckBwe", "JMyIsM6N3mQ5xBBSQQoIEfTakpln9APf", "n5EonvV2d0ynVphuWIfrU3PhJk0DBM6W", "TLMtZWSWcMyBHKhNGVy3rrDPFywR", "JEnYl3ig6b1G3QZnd7pVPdvbWtuLiuax", "SOFQxOre1ZQqrgpFIrPfi6IMKTKD0s"};
    public final String A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[3].charAt(7) != 'N') {
                throw new RuntimeException();
            }
            A02[4] = "tSWii36WTWypzTcQeixtwPDDv3BIvAiF";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 119);
            i4++;
        }
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, 11, -1, 16, 9, 19, 14, 25, 12, 7, 8, 18, 18, 22, 10, 16, 14, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, 10, -3, -8, -7, 3};
    }

    static {
        A02();
    }

    EnumC02315u(String str) {
        this.A00 = str;
    }

    @Nullable
    public static EnumC02315u A00(@Nullable String str) {
        for (EnumC02315u enumC02315u : values()) {
            if (enumC02315u.A00.equals(str)) {
                return enumC02315u;
            }
        }
        return null;
    }
}
