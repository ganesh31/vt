package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Zq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0959Zq extends C1B implements Serializable {
    public static byte[] A06 = null;
    public static String[] A07 = {"Y1a5U13ty71QFnyeZB3YxisAAvg7l3fM", "vP", "roZ2Db2w31DgWTY1oGehTdyGNewX8eXS", "I2NTYMYLYsNyCs0logd6ULXXnbjyHCad", "3brQnbpmNBxYuH5lF741sBi9dGi0pOZr", "3fAMLw4w5Yud0wL2utfDbR4mKZlWQuB2", "wSrWvvXZ9ekOd4qM7VWdouqMZx6NVgDc", "r9"};
    public static final long serialVersionUID = 3751287062553772011L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final String A04 = UUID.randomUUID().toString();
    public final List<C0436Eu> A05;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[0] = "ksKrUe0otL7CQDvNz8iG7T5OcxZuVq1Y";
            strArr2[4] = "xaZ8PqWmutKQFInRkVw3BesrM2XhV7TN";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
            i4++;
        }
    }

    public static void A04() {
        A06 = new byte[]{-17, -14, 1, -7, -2, -9, -1, 4, -11, 6, -9, 8, -9, 3, 9, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.MAILBOX_READ, -29, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, -25, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_REMOVE, -22, -23, -28, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_OPEN, -31, -28, -24, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_SET, -23, -34, -30, Ev3Constants.Opcode.MAILBOX_READ};
    }

    static {
        A04();
    }

    public C0959Zq(List<C0436Eu> list) {
        this.A05 = list;
    }

    public static C0959Zq A02(JSONObject jSONObject, C0896Xc c0896Xc) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(A03(0, 3, 35));
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(C0436Eu.A02(jSONArray.getJSONObject(i), c0896Xc));
        }
        C0959Zq c0959Zq = new C0959Zq(arrayList);
        JSONObject jSONObject2 = jSONObject.getJSONObject(A03(3, 12, 43));
        c0959Zq.A01 = jSONObject2.optInt(A03(15, 17, 120), arrayList.size());
        c0959Zq.A03 = jSONObject2.optInt(A03(32, 24, 126), 0);
        c0959Zq.A02 = jSONObject2.optInt(A03(75, 24, 10), 0);
        c0959Zq.A00 = jSONObject2.optInt(A03(56, 19, 124), 2);
        c0959Zq.A0U(jSONObject2);
        return c0959Zq;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0C() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0D() {
        return this.A03 + this.A02;
    }

    public final int A0b() {
        return this.A00;
    }

    public final int A0c() {
        return this.A01;
    }

    public final int A0d() {
        return this.A02;
    }

    public final C0436Eu A0e(int i) {
        return this.A05.get(i);
    }

    public final String A0f() {
        return this.A04;
    }

    public final void A0g(int i) {
        this.A05.remove(i);
        this.A01--;
    }

    public final boolean A0h() {
        return this.A00 == 0;
    }
}
