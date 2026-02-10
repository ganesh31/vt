package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class UR implements H7 {
    public static byte[] A02;
    public static String[] A03 = {"V9uyJ8pLVYRD0ZldKEQ8Fm6zvmqMDXWy", "Hg71UAiYySRbQdhhlwilCiKnXjev2ePA", "dXXMV49sZASER8PJdu1teXvpuaC", "ItxDGkbDnUyb6oqtSMasVXx46j9iOzYk", "dhSjei0RHB98MxffIoNKZhf7ZhQ", "21gtHhMrMv89rh6v8Px22ucxkmd", "UIi9EoWARjlD8E8YBHi4CxflqQKZlpEG", "jZKVHFEUmyWXIM9jvQw89fwKPj"};
    public static final UR A04;
    public int A00;
    public final Map<String, byte[]> A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{20, Ev3Constants.Opcode.MOVE8_F, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.STRINGS, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, 35, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT32, 35, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQ8, 35, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.XOR32, 35, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, 35, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, 35, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, 35, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ32, 35, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A05(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (String str : map2.keySet()) {
            byte[] bArrA07 = A07(map2.get(str));
            if (bArrA07.length > 10485760) {
                throw new IllegalArgumentException(String.format(A01(20, 55, 92), str, Integer.valueOf(bArrA07.length), 10485760));
            }
            map.put(str, bArrA07);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private boolean A06(Map<String, byte[]> map) {
        if (this.A01.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.A01.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    static {
        A03();
        A04 = new UR(Collections.emptyMap());
    }

    public UR(Map<String, byte[]> metadata) {
        this.A01 = Collections.unmodifiableMap(metadata);
    }

    public static UR A00(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int valueSize = dataInputStream.readInt();
            if (valueSize >= 0) {
                if (A03[5].length() == 7) {
                    throw new RuntimeException();
                }
                A03[5] = "wIzKKnz4WNrtvGk5MZN9OtyZE";
                if (valueSize <= 10485760) {
                    byte[] bArr = new byte[valueSize];
                    dataInputStream.readFully(bArr);
                    map.put(utf, bArr);
                }
            }
            throw new IOException(A01(0, 20, 2) + valueSize);
        }
        return new UR(map);
    }

    public static Map<String, byte[]> A02(Map<String, byte[]> otherMetadata, H9 h9) {
        HashMap map = new HashMap(otherMetadata);
        A04(map, h9.A04());
        A05(map, h9.A05());
        return map;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0005 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A04(java.util.HashMap<java.lang.String, byte[]> r2, java.util.List<java.lang.String> r3) {
        /*
            r1 = 0
        L1:
            int r0 = r3.size()
            if (r1 >= r0) goto L11
            java.lang.Object r0 = r3.get(r1)
            r2.remove(r0)
            int r1 = r1 + 1
            goto L1
        L11:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.UR.A04(java.util.HashMap, java.util.List):void");
    }

    public static byte[] A07(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charset.forName(A01(75, 5, 69)));
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    public final UR A08(H9 h9) {
        Map<String, byte[]> mapA02 = A02(this.A01, h9);
        if (A06(mapA02)) {
            return this;
        }
        return new UR(mapA02);
    }

    public final void A09(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.A01.size());
        for (Map.Entry<String, byte[]> entry : this.A01.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.facebook.ads.redexgen.X.H7
    public final long A5Z(String str, long j) {
        if (this.A01.containsKey(str)) {
            byte[] bytes = this.A01.get(str);
            return ByteBuffer.wrap(bytes).getLong();
        }
        return j;
    }

    @Override // com.facebook.ads.redexgen.X.H7
    public final String A5b(String str, String str2) {
        if (this.A01.containsKey(str)) {
            return new String(this.A01.get(str), Charset.forName(A01(75, 5, 69)));
        }
        return str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return A06(((UR) obj).A01);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.A01.entrySet()) {
                int iHashCode = entry.getKey().hashCode();
                int result = Arrays.hashCode(entry.getValue());
                i += iHashCode ^ result;
            }
            this.A00 = i;
        }
        int result2 = this.A00;
        return result2;
    }
}
