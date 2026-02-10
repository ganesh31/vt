package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.facebook.ads.redexgen.X.2G, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2G {
    public static byte[] A03;
    public static String[] A04 = {"WaajtisyqSdmr5n0MmqvTq", "fdIaRasDBQ3mzQVC7YD5nGkHzZAmQvnJ", "WAxtNKI8ST0O8UsrAPtnvhIOfFZAxPRo", "iXpFblfpqQgQYwoemHyqPvk55iTf4XTw", "RtKJcmIp3WHhRmLDIsvrFFxbXoefOAJz", "sGysMZG", "ia7vWYD1O3n4XjJSJMs69oivtzC", "7HN0WjvVbr0DvNKb02v1a"};

    @Nullable
    public C0522Ii A00;
    public final List<String> A02 = new ArrayList();
    public final List<String> A01 = new ArrayList();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NAN, 29, 17, 30, 17, 23, 21, Ev3Constants.Opcode.INIT_BYTES, 17, 20, Ev3Constants.Opcode.INIT_BYTES, 0, 2, 21, 22, 21, 2, 21, 30, 19, 21, 3, Ev3Constants.Opcode.MOVEF_8, 35, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, 32, 12, 32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE};
    }

    static {
        A01();
    }

    public C2G() {
    }

    public C2G(C0522Ii c0522Ii) {
        this.A00 = c0522Ii;
    }

    public final Map<String, String> A02() {
        HashMap map = new HashMap();
        map.put(A00(47, 12, 86), new JSONArray((Collection) this.A02).toString());
        map.put(A00(26, 16, 20), new JSONArray((Collection) this.A01).toString());
        return map;
    }

    public final void A03() {
        this.A02.clear();
        this.A01.clear();
    }

    public final void A04() {
        this.A02.add(A00(5, 21, 55));
        C0522Ii c0522Ii = this.A00;
        if (c0522Ii != null) {
            c0522Ii.A04(EnumC0521Ih.A0B, null);
        }
    }

    public final void A05() {
        this.A02.add(A00(42, 5, 0));
    }

    public final void A06() {
        this.A02.add(A00(59, 20, 118));
        C0522Ii c0522Ii = this.A00;
        if (c0522Ii != null) {
            c0522Ii.A04(EnumC0521Ih.A0C, null);
        }
    }

    public final void A07(int i) {
        this.A01.add(String.valueOf(i));
    }

    public final void A08(C2F c2f) {
        this.A02.add(c2f.A02() + A00(1, 4, 96));
        C0522Ii c0522Ii = this.A00;
        if (c0522Ii != null) {
            c0522Ii.A04(EnumC0521Ih.A09, null);
        }
    }

    public final void A09(C2F c2f, int i) {
        this.A02.add(c2f.A02() + A00(0, 1, 114) + i);
    }

    public final boolean A0A() {
        if (this.A02.isEmpty()) {
            List<String> list = this.A01;
            if (A04[0].length() != 22) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[3] = "1yk3ZSNQ1BStxV76R0ws43k7I6sqjrng";
            strArr[1] = "j3RusJXAZ4GZuuXU7mrgX9kSNDex5H9F";
            if (list.isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
