package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

/* loaded from: assets/audience_network.dex */
public final class UQ implements InterfaceC0487Gx {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"PZs3vIZtp1syVhF", "iN5G7Jyo65HiG11v5U3JAI3rcjEJu9Fh", "jWadhCo9gqYR1xuZ5eOebDdRLwIuwzoe", "5aVgPmkb9WO9SFxkSTOlcah0CKuDVehn", "Qok3N", "7mg38N8lomez8u4EtBpwlNJo", "Crj8XVI7aaG6XCZYe", "vguL8XPuWTEOQDWRTomV5"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final US A02;
    public final H5 A03;
    public final File A04;
    public final HashMap<String, ArrayList<InterfaceC0486Gw>> A05;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        String[] strArr = A08;
        if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
            throw new RuntimeException();
        }
        A08[3] = "N0vjWbyGqBS98Run3kOI6tTmnpu8bGoB";
        A07 = new byte[]{Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_8, 10, 14, 19, 15, 6, 32, 2, 0, 11, 6, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQF, 4, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, 2, 3, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, 19, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, 19, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, 19, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, 20, 22, 20, 31, 18, 19, Ev3Constants.Opcode.XOR8, 20, 24, 25, 3, 18, 25, 3, Ev3Constants.Opcode.XOR8, 30, 25, 19, 18, 15, Ev3Constants.Opcode.CP_GTEQ16, 18, 15, 30};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized void A47(File file) throws C0485Gv {
        HD.A04(!this.A01);
        UP upA00 = UP.A00(file, this.A03);
        HD.A04(upA00 != null);
        H4 h4A09 = this.A03.A09(upA00.A04);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA00 = H8.A00(h4A09.A05());
            if (jA00 != -1) {
                HD.A04(upA00.A02 + upA00.A01 <= jA00);
            }
            A0A(upA00);
            this.A03.A0G();
            notifyAll();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    @NonNull
    public final synchronized NavigableSet<H1> A60(String str) {
        H4 h4A09;
        HD.A04(!this.A01);
        h4A09 = this.A03.A09(str);
        return (h4A09 == null || h4A09.A0C()) ? new TreeSet() : new TreeSet((Collection) h4A09.A08());
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public UQ(File file, US us) {
        this(file, us, null, false);
    }

    public UQ(File file, US us, H5 h5) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = us;
            this.A03 = h5;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new HA(this, A03(57, 24, 112), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 88) + file);
    }

    public UQ(File file, US us, byte[] bArr, boolean z) {
        this(file, us, new H5(file, bArr, z));
    }

    private UP A00(String str, long j) throws IOException {
        UP span;
        H4 h4A09 = this.A03.A09(str);
        if (h4A09 == null) {
            UP upA02 = UP.A02(str, j);
            if (A08[7].length() == 15) {
                throw new RuntimeException();
            }
            A08[3] = "R7TEvDOiyk4OKBf9PsOT39P5pIR22NMD";
            return upA02;
        }
        while (true) {
            span = h4A09.A06(j);
            if (!span.A05 || span.A03.exists()) {
                break;
            }
            A05();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized UP AFP(String str, long j) throws InterruptedException, C0485Gv {
        UP span;
        while (true) {
            span = AFQ(str, j);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized UP AFQ(String str, long j) throws C0485Gv {
        HD.A04(!this.A01);
        UP upA00 = A00(str, j);
        if (upA00.A05) {
            UP cacheSpan = this.A03.A09(str).A07(upA00);
            A0C(upA00, cacheSpan);
            return cacheSpan;
        }
        H4 h4A0A = this.A03.A0A(str);
        if (!h4A0A.A0D()) {
            h4A0A.A0B(true);
            return upA00;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() throws IOException {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] fileArrListFiles = this.A04.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals(A03(106, 24, 45))) {
                UP upA00 = file.length() > 0 ? UP.A00(file, this.A03) : null;
                if (upA00 != null) {
                    A0A(upA00);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (C0485Gv e) {
            Log.e(A03(46, 11, 57), A03(81, 25, 105), e);
        }
    }

    private void A05() throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<H4> it = this.A03.A0D().iterator();
        while (it.hasNext()) {
            Iterator<UP> it2 = it.next().A08().iterator();
            while (it2.hasNext()) {
                UP next = it2.next();
                if (!next.A03.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            A08((H1) arrayList.get(i), false);
        }
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(H1 h1) {
        ArrayList<InterfaceC0486Gw> arrayList = this.A05.get(h1.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).ACd(this, h1);
            }
        }
        this.A02.ACd(this, h1);
    }

    private void A08(H1 h1, boolean z) throws C0485Gv {
        H4 h4A09 = this.A03.A09(h1.A04);
        if (h4A09 == null || !h4A09.A0E(h1)) {
            return;
        }
        this.A00 -= h1.A01;
        if (z) {
            try {
                this.A03.A0H(h4A09.A03);
                this.A03.A0G();
            } finally {
                A07(h1);
            }
        }
    }

    private void A0A(UP up) {
        this.A03.A0A(up.A04).A09(up);
        this.A00 += up.A01;
        A0B(up);
    }

    private void A0B(UP up) {
        ArrayList<InterfaceC0486Gw> arrayList = this.A05.get(up.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).ACc(this, up);
            }
        }
        this.A02.ACc(this, up);
    }

    private void A0C(UP up, H1 h1) {
        ArrayList<InterfaceC0486Gw> arrayList = this.A05.get(up.A04);
        if (arrayList != null) {
            int size = arrayList.size();
            String[] strArr = A08;
            if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "YjLi8Ea68WiaTq3";
            strArr2[4] = "ACi8R";
            for (int i = size - 1; i >= 0; i--) {
                arrayList.get(i).ACe(this, up, h1);
            }
        }
        this.A02.ACe(this, up, h1);
    }

    public static synchronized boolean A0D(File file) {
        if (A06) {
            return true;
        }
        return A09.add(file.getAbsoluteFile());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized void A3Q(String str, H9 h9) throws C0485Gv {
        HD.A04(!this.A01);
        this.A03.A0I(str, h9);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized long A5y() {
        HD.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized long A5z(String str, long j, long j2) {
        H4 cachedContent;
        HD.A04(!this.A01);
        cachedContent = this.A03.A09(str);
        return cachedContent != null ? cachedContent.A04(j, j2) : -j2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized long A6E(String str) {
        return H8.A00(A6F(str));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized H7 A6F(String str) {
        HD.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized void AE8(H1 h1) {
        HD.A04(!this.A01);
        H4 h4A09 = this.A03.A09(h1.A04);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        h4A09.A0B(false);
        this.A03.A0H(h4A09.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized void AEF(H1 h1) throws C0485Gv {
        HD.A04(!this.A01);
        A08(h1, true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized void AEs(String str, long j) throws C0485Gv {
        H9 mutations = new H9();
        H8.A05(mutations, j);
        A3Q(str, mutations);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0487Gx
    public final synchronized File AFN(String str, long j, long j2) throws C0485Gv {
        H4 h4A09;
        HD.A04(!this.A01);
        h4A09 = this.A03.A09(str);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.ACf(this, str, j, j2);
        return UP.A04(this.A04, h4A09.A02, j, System.currentTimeMillis());
    }
}
