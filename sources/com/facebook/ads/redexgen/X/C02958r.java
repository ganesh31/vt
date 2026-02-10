package com.facebook.ads.redexgen.X;

import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02958r implements Closeable {
    public static byte[] A03;
    public static String[] A04 = {"Gii7pzXwK3MpiHC8B9NJqbzL", "8Pqq6WSNf8vKrPOx7XSY9C7", "LI4waC8pDZc7B2Ob9Mw4umyD0YVp7Iep", "HQVOS1q9k5iJuCSZxlwiHtDpSPIo2CAf", "0wBrPWYDPAFL7IDgbo0bQ8s", "e5cW7wYXRGqKaYX8", "aNUR51q123XM3tsFczjtkJvp", "F8bzMC9kGkJ5CLi2olbpsia5Bq7Sq0"};
    public final C02858h A01;
    public final Deque<C02948q> A02 = new LinkedList();
    public boolean A00 = false;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] ^ i3;
            if (A04[5].length() != 16) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[0] = "u097qyCEcqL0dCUFF3RqUSqj";
            strArr[6] = "TBb0mUAcLDsBFXHpNBOq9rzF";
            bArrCopyOfRange[i4] = (byte) (i5 ^ 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {5, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT32, 39, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_LT32, 39, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 35, Ev3Constants.Opcode.XOR32, 13, 5, 0, 9, 8, Ev3Constants.Opcode.CP_EQ8, 24, 3, Ev3Constants.Opcode.CP_EQ8, 8, 9, 0, 9, 24, 9, Ev3Constants.Opcode.CP_EQ8, 10, 5, 0, 9, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, 31, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, 12, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, 12, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, 12, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, 12, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, 12, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, 12, 11, 9, Ev3Constants.Opcode.SELECTF, 11, 28, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ32, 127, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, 28, 29, Ev3Constants.Opcode.SELECT32, 16, 28, 29, 7, 26, 20, 6, 28, 6, 0, Ev3Constants.Opcode.CP_NEQF, 29, 18, 30, 22, 23, Ev3Constants.Opcode.CP_NEQF, 21, 26, 31, 22, Ev3Constants.Opcode.CP_NEQF, 26, 29, Ev3Constants.Opcode.CP_NEQF, 31, 28, 20, 20, 26, 29, 20, Ev3Constants.Opcode.CP_NEQF, 23, 26, 1, 22, 16, 7, 28, 1, 10, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, 23, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, 30, 26, 29, Ev3Constants.Opcode.CP_NEQF, 26, 0, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, 23, 29, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, 32, Ev3Constants.Opcode.MOVEF_16, 43, 9, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.XOR32, 28, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL8, 35, 32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ8, 30, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, 30, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, 30, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, 4, 30, 25, 27, Ev3Constants.Opcode.CP_EQ16, 25};
        String[] strArr = A04;
        if (strArr[3].charAt(18) != strArr[2].charAt(18)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[3] = "rXUNYUFSY3Wwjf0Rt9wI3pKgcM0mrVi5";
        strArr2[2] = "NbfmFkvRWQfztm8Xt0wszzyUhHEjBSFU";
        A03 = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized int A09() throws IOException {
        int iA01;
        if (this.A00) {
            throw new IOException(A02(227, 33, 62));
        }
        iA01 = 0;
        Iterator<C02948q> it = this.A02.iterator();
        while (it.hasNext()) {
            iA01 += it.next().A01();
        }
        return iA01;
    }

    static {
        A03();
    }

    public C02958r(C02858h c02858h, InterfaceC02938p interfaceC02938p) throws NumberFormatException, IOException {
        this.A01 = c02858h;
        A05(c02858h, interfaceC02938p);
        if (this.A02.isEmpty()) {
            A00();
        }
    }

    private C02948q A00() throws IOException {
        int iA00 = -1;
        if (!this.A02.isEmpty()) {
            iA00 = this.A02.getLast().A00();
        }
        int i = iA00 + 1;
        this.A02.add(new C02948q(i, new C02918n(new File(this.A01.A05(), A01(i)))));
        return this.A02.getLast();
    }

    @VisibleForTesting
    public static String A01(int i) {
        return Integer.toString(i);
    }

    private void A04(int i, File file) throws IOException {
        C02918n c02918n = new C02918n(file);
        c02918n.A05();
        this.A02.addFirst(new C02948q(i, c02918n));
    }

    private void A05(C02858h c02858h, InterfaceC02938p interfaceC02938p) throws NumberFormatException, IOException {
        File[] fileArrListFiles = c02858h.A05().listFiles();
        if (fileArrListFiles != null) {
            HashMap map = new HashMap();
            HashSet<File> hashSet = new HashSet();
            int i = -1;
            for (File file : fileArrListFiles) {
                try {
                    int i2 = Integer.parseInt(file.getName());
                    map.put(Integer.valueOf(i2), file);
                    if (i2 > i) {
                        i = i2;
                    }
                } catch (NumberFormatException unused) {
                    hashSet.add(file);
                    interfaceC02938p.AEL(String.format(Locale.US, A02(260, 39, 79), file.getCanonicalPath()));
                }
            }
            if (!map.isEmpty()) {
                int i3 = i;
                while (map.containsKey(Integer.valueOf(i3 - 1))) {
                    i3--;
                }
                Iterator it = new HashSet(map.keySet()).iterator();
                while (it.hasNext()) {
                    int minFileNumber = ((Integer) it.next()).intValue();
                    if (minFileNumber < i3) {
                        interfaceC02938p.AEL(String.format(Locale.US, A02(166, 61, 2), Integer.valueOf(minFileNumber), Integer.valueOf(i3)));
                        hashSet.add((File) map.remove(Integer.valueOf(minFileNumber)));
                    }
                }
                while (i >= i3) {
                    Integer numValueOf = Integer.valueOf(i);
                    if (A04[7].length() == 23) {
                        throw new RuntimeException();
                    }
                    A04[5] = "fmCLvQkSN3nY4ZJN";
                    File file2 = (File) map.get(numValueOf);
                    try {
                        A04(i, file2);
                        map.remove(Integer.valueOf(i));
                        i--;
                    } catch (IOException e) {
                        interfaceC02938p.AEM(String.format(Locale.US, A02(104, 62, 43), file2.getCanonicalPath(), Integer.valueOf(i)), e);
                        hashSet.addAll(map.values());
                    }
                }
            }
            for (File file3 : hashSet) {
                if (!file3.delete()) {
                    interfaceC02938p.AEL(String.format(Locale.US, A02(40, 26, 29), file3.getCanonicalPath()));
                }
            }
            return;
        }
        throw new IOException(String.format(Locale.US, A02(66, 38, 93), c02858h.A05().getCanonicalPath()));
    }

    public final synchronized int A06() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return -1;
            }
            return this.A02.getFirst().A00();
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized int A07() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return 0;
            }
            return this.A02.getFirst().A01();
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized int A08() throws IOException {
        if (!this.A00) {
        } else {
            throw new IOException(A02(227, 33, 62));
        }
        return this.A02.size();
    }

    public final synchronized C02838f A0A(int i, int i2, byte[] bArr, int i3, int[] iArr, int i4) throws IOException {
        if (!this.A00) {
            for (C02948q file : this.A02) {
                if (file.A00() == i) {
                    return new C02838f(i, file.A02(i2, bArr, i3, iArr, i4));
                }
            }
            return new C02838f(-1, new C8e(EnumC02828d.A04, -1, -1, 0));
        }
        throw new IOException(A02(227, 33, 62));
    }

    public final synchronized void A0B() throws IOException {
        if (!this.A00) {
            Iterator<C02948q> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A04();
            }
            this.A02.clear();
            A00();
        } else {
            throw new IOException(A02(227, 33, 62));
        }
    }

    public final synchronized void A0C(byte[] bArr) throws IOException {
        if (!this.A00) {
            if ((this.A02.isEmpty() || !this.A02.getLast().A05(bArr)) && !A00().A05(bArr)) {
                throw new IOException(A02(0, 40, 55));
            }
        } else {
            throw new IOException(A02(227, 33, 62));
        }
    }

    public final synchronized boolean A0D() throws IOException {
        if (!this.A00) {
            if (this.A02.size() > 1) {
                C02948q first = this.A02.getFirst();
                this.A02.removeFirst();
                first.A04();
                return true;
            }
            return false;
        }
        throw new IOException(A02(227, 33, 62));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Iterator<C02948q> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A03();
        }
    }
}
