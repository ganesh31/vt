package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Go, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0478Go implements InterfaceC0721Qf {
    public static byte[] A05;
    public static String[] A06 = {"yJwczGSbba5UrkwzZOW60Je1LUoZxQIl", "oZp", "SLRT1bjVboXCxkvYGWPu27FVIHxKKecJ", "WHpvXVjPup", "", "gRWAa43vtpEz38T6Kt4HiTmitjJp6SmI", "", "QpBNbg2dQWhW"};

    @Nullable
    public JSONObject A00;

    @Nullable
    public JSONObject A01;
    public final EnumC0722Qg A03;
    public final List<InterfaceC0723Qh> A04 = new ArrayList();
    public boolean A02 = false;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        if (A06[7].length() != 12) {
            throw new RuntimeException();
        }
        A06[3] = "GbTE4j9vTw";
        A05 = new byte[]{Ev3Constants.Opcode.MOVE32_32, 13, 22, 28, 20, 29, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, 11, Ev3Constants.Opcode.CP_GTEQ8, 28, 25, 12, 25, Ev3Constants.Opcode.CP_GTEQ8, 13, 8, 28, 25, 12, 29, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, 28, 25, 12, 25, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT16, 11, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, 30, 17, 22, 31, 29, 10, 8, 10, 17, 22, 12, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT16, 11, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ16, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, 32, 23, 12, 6, 14, 7, Ev3Constants.Opcode.JR_TRUE, 11, 17, Ev3Constants.Opcode.JR_TRUE, 12, 13, 22, Ev3Constants.Opcode.JR_TRUE, 16, 7, 3, 6, 27, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_32, 35, 35, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF};
    }

    static {
        A03();
    }

    public C0478Go(EnumC0722Qg enumC0722Qg) {
        this.A03 = enumC0722Qg;
    }

    private boolean A04(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return false;
        }
        if (jSONObject == null || jSONObject2 == null) {
            return true;
        }
        boolean zA02 = C0720Qe.A02(jSONObject, jSONObject2);
        String[] strArr = A06;
        if (strArr[0].charAt(8) != strArr[2].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[4] = "";
        strArr2[6] = "";
        return true ^ zA02;
    }

    public final synchronized boolean A05(JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject != null) {
            if (jSONObject2 == null && this.A03.A04()) {
                throw new IllegalArgumentException(A02(132, 19, 0));
            }
            if (jSONObject2 == null || this.A03.A04()) {
                if (!A04(this.A01, jSONObject2) && !A04(this.A00, jSONObject)) {
                    return false;
                }
                this.A00 = jSONObject;
                this.A01 = jSONObject2;
                this.A02 = true;
                Iterator<InterfaceC0723Qh> it = this.A04.iterator();
                while (it.hasNext()) {
                    it.next().A3v();
                }
                try {
                    Locale locale = Locale.US;
                    String strA02 = A02(0, 57, 99);
                    Object[] objArr = new Object[3];
                    objArr[0] = this.A03;
                    objArr[1] = this.A00 == null ? A02(151, 4, 56) : this.A00.toString(2);
                    objArr[2] = this.A01 == null ? A02(151, 4, 56) : this.A01.toString(2);
                    String.format(locale, strA02, objArr);
                } catch (JSONException unused) {
                }
                return true;
            }
            throw new IllegalArgumentException(A02(113, 19, 22));
        }
        throw new IllegalArgumentException(A02(101, 12, 84));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0721Qf
    public final synchronized void A3G(InterfaceC0723Qh interfaceC0723Qh) {
        this.A04.add(interfaceC0723Qh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0721Qf
    public final synchronized JSONObject A6P() {
        if (this.A00 != null) {
        } else {
            throw new IllegalStateException(A02(82, 19, 121));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0721Qf
    public final synchronized JSONObject A6n() {
        if (this.A03.A04()) {
            if (this.A01 != null) {
            } else {
                throw new IllegalStateException(A02(82, 19, 121));
            }
        } else {
            throw new IllegalStateException(A02(57, 25, 0));
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0721Qf
    public final EnumC0722Qg A6s() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0721Qf
    public final synchronized boolean A8r() {
        return this.A02;
    }
}
