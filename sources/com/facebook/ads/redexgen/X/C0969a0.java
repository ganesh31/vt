package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.a0, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0969a0 implements InterfaceC00930i {
    public static byte[] A08;
    public static String[] A09 = {"a8CS69kVNecuN9Nm4E1lChlBM", "ag8ss2YsLKCBvL1N8ZsAQ7i2G", "9IBuBVemd2S2dbE3BWmY83r4APvNrK7d", "ZoqrROBX", "uf7sNUy4ZjnbrmNcJuZuOOSXLwo6bRiZ", "LuNKGusWtlIWkNNSsxJCgMD8UDEcDleP", "s1ncMgVhGbgxvH35X0QQBiYqSsxlrK3j", "2ghFrXKxVbUZFk6auJt6qCgV8pKBUCZ9"};
    public final EnumC00920h A00;
    public final String A01;
    public final String A02;

    @Nullable
    public final String A03;
    public final String A04;
    public final String A05;

    @Nullable
    public final Collection<String> A06;
    public final Map<String, String> A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0969a0 A00(C0411Dv c0411Dv, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(A01(33, 6, 95));
        String strOptString2 = jSONObject.optString(A01(0, 18, 13));
        String strOptString3 = jSONObject.optString(A01(47, 10, 34));
        String strA02 = C0577Kq.A02(jSONObject, A01(18, 2, 2));
        EnumC00920h enumC00920hA00 = C00940j.A00(jSONObject);
        Collection<String> collectionA03 = C00940j.A03(c0411Dv, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(39, 8, 57));
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (true) {
                boolean zHasNext = itKeys.hasNext();
                if (A09[7].charAt(3) == 'o') {
                    throw new RuntimeException();
                }
                String[] strArr = A09;
                strArr[3] = "3pk8Rtt7";
                strArr[1] = "M9VcdiL4tfZ71WotJMHbX4yrU";
                if (!zHasNext) {
                    break;
                }
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        return new C0969a0(strOptString, strOptString2, enumC00920hA00, collectionA03, map, strOptString3, strA02, C0577Kq.A02(jSONObject, A01(20, 13, 58)));
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A08 = new byte[]{9, 11, 28, 1, 30, 9, 28, 1, 7, 6, Ev3Constants.Opcode.MOVE16_F, 11, 7, 5, 5, 9, 6, 12, 4, 19, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, 43, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, 0, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, 24, Ev3Constants.Opcode.RL32, 35};
    }

    static {
        A02();
    }

    public C0969a0(String str, String str2, EnumC00920h enumC00920h, @Nullable Collection<String> detectionStrings, Map<String, String> metadata, String str3, String str4, @Nullable String str5) {
        this.A04 = str;
        this.A01 = str2;
        this.A00 = enumC00920h;
        this.A06 = detectionStrings;
        this.A07 = metadata;
        this.A05 = str3;
        this.A02 = str4;
        this.A03 = str5;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A04;
    }

    @Nullable
    public final String A05() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00930i
    public final String A6B() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00930i
    @Nullable
    public final Collection<String> A6U() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00930i
    @Nullable
    public final EnumC00920h A6w() {
        return this.A00;
    }
}
