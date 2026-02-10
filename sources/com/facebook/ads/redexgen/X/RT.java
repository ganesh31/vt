package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.VisibleForTesting;
import com.facebook.infer.annotation.Nullsafe;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.Nullable;
import org.json.JSONObject;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* loaded from: assets/audience_network.dex */
public final class RT {
    public static byte[] A03;
    public static String[] A04 = {"VT4fMDut957REDv81Zf67ZRXVgx5T5a8", "r", "Z8Owoyb", "FnQ4OiwpcdZoDsiJ2m5WJ2Um26YCJsc9", "WRxJAxd2kL6ougEGyIG1Du6QramXeho", "YseYEaNGGUDDQ4eQqZOUPTvdjgKCIPcf", "c4hktFWkJWdy9he8EQ0DeAgF43U5wP0s", "DRA64HFd"};

    @VisibleForTesting
    public BlockingDeque<RU> A00;
    public final int A01;

    @Nullable
    public final String A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A05(List<Long> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            A09(sb, A00(it.next().longValue()));
        }
        return A03(sb.toString());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A07(Map<String, Object> map) {
        return new JSONObject(map).toString();
    }

    public static void A08() {
        A03 = new byte[]{Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, 22, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.XOR32, 13, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, 28, 6, Ev3Constants.Opcode.AND32, 26, 0, 27, 17, Ev3Constants.Opcode.MOVE32_32, 27, 10, 25, 14, 15, 21, 19, 18, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GTF};
    }

    static {
        A08();
    }

    public RT(@Nullable String str) {
        this(str, 2000);
    }

    public RT(@Nullable String str, int i) {
        this.A02 = str;
        this.A01 = i;
        this.A00 = new LinkedBlockingDeque();
    }

    public static long A00(long j) {
        return (j << 1) ^ (j >> 63);
    }

    public static long A01(List<RU> list, int i, int i2) {
        HashMap map = new HashMap();
        for (int i3 = i + 1; i3 < i + i2; i3++) {
            long jA03 = list.get(i3).A03();
            long jA01 = list.get(i3).A01();
            if (map.containsKey(Long.valueOf(jA03))) {
                map.put(Long.valueOf(jA03), Integer.valueOf(((Integer) map.get(Long.valueOf(jA03))).intValue() + 1));
            } else {
                map.put(Long.valueOf(jA03), 1);
            }
            if (map.containsKey(Long.valueOf(jA01))) {
                map.put(Long.valueOf(jA01), Integer.valueOf(((Integer) map.get(Long.valueOf(jA01))).intValue() + 1));
            } else {
                Long lValueOf = Long.valueOf(jA01);
                int i4 = A04[2].length();
                if (i4 == 25) {
                    throw new RuntimeException();
                }
                String[] strArr = A04;
                strArr[6] = "1vNPfVBSY4dOMHCgW1yzfdLMrSn5bdwR";
                strArr[0] = "JWbjY4s0cXOj2VlFs0Pom5JqAlb5V7T0";
                map.put(lValueOf, 1);
            }
        }
        long jLongValue = 3333;
        int baseCountMax = 0;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (baseCountMax < iIntValue) {
                baseCountMax = iIntValue;
                jLongValue = ((Long) entry.getKey()).longValue();
            }
        }
        for (int baseCountMax2 = i + 1; baseCountMax2 < i + i2; baseCountMax2++) {
            list.get(baseCountMax2).A08(list.get(baseCountMax2).A03() - jLongValue);
            list.get(baseCountMax2).A06(list.get(baseCountMax2).A01() - jLongValue);
            if (A04[7].length() == 7) {
                throw new RuntimeException();
            }
            A04[4] = "Qmxl";
        }
        return jLongValue;
    }

    @SuppressLint({"BadMethodUse-java.lang.String.charAt"})
    public static String A03(String str) {
        String strA02 = A02(0, 64, 117);
        StringBuilder sb = new StringBuilder(str);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int length = sb.length() % 3;
        if (length > 0) {
            while (length < 3) {
                String[] strArr = A04;
                if (strArr[6].charAt(27) != strArr[0].charAt(27)) {
                    throw new RuntimeException();
                }
                A04[2] = "LfiGB0y4";
                sb3.append('=');
                sb.append((char) 0);
                length++;
            }
        }
        for (int n4 = 0; n4 < sb.length(); n4 += 3) {
            int iCharAt = (sb.charAt(n4) << 16) + (sb.charAt(n4 + 1) << '\b') + sb.charAt(n4 + 2);
            int c = (iCharAt >> 18) & 63;
            sb2.append(strA02.charAt(c));
            sb2.append(strA02.charAt((iCharAt >> 12) & 63));
            sb2.append(strA02.charAt((iCharAt >> 6) & 63));
            sb2.append(strA02.charAt(iCharAt & 63));
        }
        StringBuilder r = new StringBuilder();
        String base64chars = sb2.substring(0, sb2.length() - sb3.length());
        r.append(base64chars);
        r.append((Object) sb3);
        String base64chars2 = r.toString();
        return base64chars2;
    }

    @Nullable
    @SuppressLint({"BadMethodUse-java.lang.String.length"})
    public static String A04(@Nullable List<RU> list) {
        if (list == null) {
            return null;
        }
        return A06(list, 0, list.size());
    }

    @Nullable
    @SuppressLint({"BadMethodUse-java.lang.String.length"})
    public static String A06(@Nullable List<RU> list, int i, int i2) {
        if (list == null || list.isEmpty() || i < 0 || i >= list.size() || i2 <= 0 || i + i2 > list.size()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A02(73, 2, 35), list.get(i).A04());
        map.put(A02(92, 7, 20), 1);
        boolean z = false;
        if (i2 > 1) {
            A0A(list, i, i2);
            map.put(A02(64, 9, 58), Long.valueOf(A01(list, i, i2)));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i3 = i + 1;
            while (true) {
                int i4 = i + i2;
                String[] strArr = A04;
                if (strArr[6].charAt(27) == strArr[0].charAt(27)) {
                    A04[3] = "sY72aKe28VDDg4QAKU7aKOljcr02pFxR";
                    if (i3 < i4) {
                        arrayList.add(Long.valueOf(list.get(i3).A03()));
                        arrayList.add(Long.valueOf(list.get(i3).A01()));
                        arrayList.add(Long.valueOf(list.get(i3).A02()));
                        arrayList2.add(Long.valueOf(list.get(i3).A00()));
                        if (list.get(i3).A00() != 0) {
                            z = true;
                        }
                        i3++;
                    } else {
                        map.put(A02(81, 2, 55), A05(arrayList));
                        map.put(A02(75, 6, 36), A05(arrayList2));
                        map.put(A02(83, 9, 29), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    throw new RuntimeException();
                }
            }
        }
        String strA07 = A07(map);
        if (strA07.length() > 900000) {
            return A02(99, 29, 126);
        }
        return strA07;
    }

    public static void A09(StringBuilder sb, long j) {
        while (j >= 128) {
            int b = 128 - 1;
            char c = (char) ((b & j) | 128);
            j >>= 7;
            sb.append(c);
        }
        int b2 = (int) j;
        char c2 = (char) b2;
        String[] strArr = A04;
        String str = strArr[6];
        String str2 = strArr[0];
        int iCharAt = str.charAt(27);
        int b3 = str2.charAt(27);
        if (iCharAt != b3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[6] = "TgLp8xzira9J3G7G7T0jqPUigov5tglm";
        strArr2[0] = "pcTwByMvDCDs4QWUJjAKPoIFXFV5AKB6";
        sb.append(c2);
    }

    public static void A0A(List<RU> list, int i, int i2) {
        long jA00;
        for (int i3 = (i + i2) - 1; i3 > i; i3--) {
            int i4 = i3 - 1;
            list.get(i3).A08(list.get(i3).A03() - list.get(i4).A03());
            int i5 = i3 - 1;
            list.get(i3).A06(list.get(i3).A01() - list.get(i5).A01());
            int i6 = i3 - 1;
            list.get(i3).A07(list.get(i3).A02() - list.get(i6).A02());
            RU ru = list.get(i3);
            int i7 = i3 - 1;
            if (list.get(i7).A00() == -1) {
                jA00 = 0;
            } else {
                int i8 = i3 - 1;
                jA00 = list.get(i3).A00() - list.get(i8).A00();
            }
            ru.A05(jA00);
            list.get(i3).A07(list.get(i3).A02() - list.get(i3).A01());
        }
    }

    public final List<RU> A0B() {
        ArrayList arrayList = new ArrayList();
        this.A00.drainTo(arrayList);
        return arrayList;
    }

    public final void A0C(RU ru) {
        RU ruPeekLast = this.A00.peekLast();
        if (ruPeekLast != null) {
            long jA03 = ruPeekLast.A03();
            if (A04[7].length() == 7) {
                throw new RuntimeException();
            }
            A04[1] = "fQhMIvl";
            if (jA03 == ru.A03() && ruPeekLast.A01() == ru.A01()) {
                return;
            }
        }
        this.A00.add(ru);
    }
}
