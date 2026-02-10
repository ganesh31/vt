package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C00950k {
    public static byte[] A06;
    public static String[] A07 = {"DvSn6PhmC3i7LdpG0vBUuRZmjagS5as7", "VQCZ7hz", "zA4klKNJM0QxWDxEFTSTi5yKhMV68", "2vimyyNbMv6AohadWhJSDQSQPpWOARjH", "MVolmMMkLKfWmTv", "tHNO368kkNAVpLeIneqpL6ODf8V7me71", "x8Jgc8MGjZsmc", "KvaBSJwcdZeuQnxX6yqoEJJZ8c4KCJ2u"};
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final List<String> A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C00950k A00(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(A01(50, 7, 38));
        String strOptString2 = jSONObject.optString(A01(0, 7, 110));
        String strOptString3 = jSONObject.optString(A01(7, 11, 76));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(30, 10, 34));
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
                if (A07[5].charAt(9) != 'N') {
                    throw new RuntimeException();
                }
                A07[2] = "wfKFQtpS7p7Zsd7MRi5uYuHrlLf6T";
            }
        }
        return new C00950k(strOptString, strOptString2, strOptString3, arrayList, jSONObject.optString(A01(40, 10, 91)), jSONObject.optString(A01(18, 12, 12)));
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, 35, 43, 31, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL8, 5, 11, 23, Ev3Constants.Opcode.MOVE8_16, 6, 15, 29, 6, 11, 29, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, 26, 11, 9, 1, 11, 13, 15};
    }

    static {
        A02();
    }

    public C00950k(String str, String str2, String str3, List<String> mKeyHashes, String str4, String str5) {
        this.A04 = str;
        this.A01 = str2;
        this.A00 = str3;
        this.A05 = mKeyHashes;
        this.A03 = str4;
        this.A02 = str5;
    }

    public final String A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }

    public final String A05() {
        return this.A04;
    }
}
