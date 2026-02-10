package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC02024r {
    public static byte[] A0I;
    public static String[] A0J = {"RjjM", "koSvj4DxhDjUOCe4EMKks9dnOG3CuiGu", "aGHSBrQSfGZtxcbyILmCKrnGyIhpjEzu", "3xCBACovNHKuv2JvT7we0utPzpikn", "cVLYlYPRz01pIgpGABaAmbt5GOW22sRw", "rNQ6SroUNOr34Wm88sisB9VlrwVLSnji", "gjKr", "5vAD1AgEgb1ZXBUPAvYh"};
    public static final List<Object> A0K;
    public E9 A08;
    public WeakReference<E9> A09;
    public int A0C;
    public final View A0H;
    public int A03 = -1;
    public int A01 = -1;
    public long A05 = -1;
    public int A00 = -1;
    public int A04 = -1;
    public AbstractC02024r A06 = null;
    public AbstractC02024r A07 = null;
    public List<Object> A0A = null;
    public List<Object> A0B = null;
    public int A0D = 0;
    public C01924h A0F = null;
    public boolean A0G = false;
    public int A0E = 0;

    @VisibleForTesting
    public int A02 = -1;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0I = new byte[]{Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQ16, 16, 30, 23, 22, 11, 28, 29, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, 9, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, 9, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT16, 20, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR, 20, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 28, Ev3Constants.Opcode.JR_GTEQF, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, 18, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_TRUE, 18, 25, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_8, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_NEQ16, 22, 26, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT16, 7, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, 16, Ev3Constants.Opcode.RL8, 16, 15, 19, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, 11, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, 16, Ev3Constants.Opcode.XOR32, 11, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.JR_GTEQ16, 31, 2, 19, 27, 32, 31, 19, 1, Ev3Constants.Opcode.CP_LTEQ32, 27, 23, 15, Ev3Constants.Opcode.CP_LTEQ32, 24, 25, 2, Ev3Constants.Opcode.CP_LTEQ32, 20, 19, Ev3Constants.Opcode.CP_LTEQ32, 24, 3, 26, 26, 19};
        String[] strArr = A0J;
        if (strArr[5].charAt(21) != strArr[1].charAt(21)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[5] = "ATZarWDBMn8zDwozKxOA19Yjdj8cqMYP";
        strArr2[1] = "9Y2h7opSRjFz5DGljetO79QOLWaAi3pM";
    }

    static {
        A04();
        A0K = Collections.EMPTY_LIST;
    }

    public AbstractC02024r(View view) {
        if (view != null) {
            this.A0H = view;
            return;
        }
        throw new IllegalArgumentException(A02(264, 24, 92));
    }

    private void A03() {
        if (this.A0A == null) {
            this.A0A = new ArrayList();
            this.A0B = Collections.unmodifiableList(this.A0A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(E9 e9) {
        this.A0E = C3E.A00(this.A0H);
        e9.A22(this, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(E9 e9) {
        e9.A22(this, this.A0E);
        this.A0E = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A09() {
        return (this.A0C & 16) == 0 && C3E.A0G(this.A0H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0A() {
        return (this.A0C & 16) != 0;
    }

    private final boolean A0B() {
        return (this.A0C & 512) != 0 || A0b();
    }

    public final int A0G() {
        E9 e9 = this.A08;
        if (e9 == null) {
            return -1;
        }
        return e9.A1C(this);
    }

    public final int A0H() {
        return this.A00;
    }

    public final int A0I() {
        int i = this.A04;
        return i == -1 ? this.A03 : i;
    }

    public final int A0J() {
        return this.A01;
    }

    public final long A0K() {
        return this.A05;
    }

    public final List<Object> A0L() {
        if ((this.A0C & 1024) == 0) {
            List<Object> list = this.A0A;
            if (list != null) {
                int size = list.size();
                if (A0J[2].charAt(8) == 'd') {
                    throw new RuntimeException();
                }
                String[] strArr = A0J;
                strArr[5] = "2DcmVbWbN7IXAuYZB7QLz9ixHDr4nD2H";
                strArr[1] = "B34awafHihlIJm5KsMjOG9HfWfhHTq0p";
                if (size != 0) {
                    return this.A0B;
                }
            }
            return A0K;
        }
        return A0K;
    }

    public final void A0M() {
        this.A01 = -1;
        this.A04 = -1;
    }

    public final void A0N() {
        List<Object> list = this.A0A;
        if (list != null) {
            list.clear();
        }
        this.A0C &= -1025;
    }

    public final void A0O() {
        this.A0C &= -33;
    }

    public final void A0P() {
        this.A0C &= -257;
    }

    public final void A0Q() {
        this.A0C = 0;
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1L;
        this.A04 = -1;
        this.A0D = 0;
        this.A06 = null;
        this.A07 = null;
        A0N();
        this.A0E = 0;
        this.A02 = -1;
        E9.A0s(this);
    }

    public final void A0R() {
        if (this.A01 == -1) {
            this.A01 = this.A03;
        }
    }

    public final void A0S() {
        this.A0F.A0c(this);
    }

    public final void A0T(int i) {
        this.A0C |= i;
    }

    public final void A0U(int i, int i2) {
        this.A0C = (this.A0C & (i2 ^ (-1))) | (i & i2);
    }

    public final void A0V(int i, int i2, boolean z) {
        A0T(8);
        A0W(i2, z);
        this.A03 = i;
    }

    public final void A0W(int i, boolean z) {
        if (this.A01 == -1) {
            this.A01 = this.A03;
        }
        if (this.A04 == -1) {
            this.A04 = this.A03;
        }
        if (z) {
            this.A04 += i;
        }
        this.A03 += i;
        if (this.A0H.getLayoutParams() != null) {
            ((C01864a) this.A0H.getLayoutParams()).A01 = true;
        }
    }

    public final void A0X(C01924h c01924h, boolean z) {
        this.A0F = c01924h;
        this.A0G = z;
    }

    public final void A0Y(Object obj) {
        if (obj != null) {
            if ((1024 & this.A0C) != 0) {
                return;
            }
            A03();
            this.A0A.add(obj);
            return;
        }
        A0T(1024);
    }

    public final void A0Z(boolean z) {
        int i = this.A0D;
        this.A0D = z ? i - 1 : i + 1;
        if (A0J[4].charAt(7) != 'R') {
            throw new RuntimeException();
        }
        A0J[7] = "l8mjsSEKM";
        int i2 = this.A0D;
        if (i2 < 0) {
            this.A0D = 0;
            Log.e(A02(143, 4, 28), A02(186, 78, 115) + this);
            return;
        }
        if (!z && i2 == 1) {
            int i3 = this.A0C | 16;
            String[] strArr = A0J;
            if (strArr[5].charAt(21) != strArr[1].charAt(21)) {
                throw new RuntimeException();
            }
            A0J[2] = "drml3nLoX5pQWQBc32bzozsnTExNEnJK";
            this.A0C = i3;
            return;
        }
        if (!z || this.A0D != 0) {
            return;
        }
        this.A0C &= -17;
    }

    public final boolean A0a() {
        return (this.A0C & 1) != 0;
    }

    public final boolean A0b() {
        return (this.A0C & 4) != 0;
    }

    public final boolean A0c() {
        return (this.A0C & 8) != 0;
    }

    public final boolean A0d() {
        return this.A0F != null;
    }

    public final boolean A0e() {
        return (this.A0C & 256) != 0;
    }

    public final boolean A0f() {
        return (this.A0C & 2) != 0;
    }

    public final boolean A0g() {
        return (this.A0C & 2) != 0;
    }

    public final boolean A0h() {
        return (this.A0C & 128) != 0;
    }

    public final boolean A0i() {
        return (this.A0C & 32) != 0;
    }

    public final boolean A0j() {
        return (this.A0C & 16) == 0 && !C3E.A0G(this.A0H);
    }

    public final boolean A0k(int i) {
        return (this.A0C & i) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AbstractC02024r.toString():java.lang.String");
    }
}
