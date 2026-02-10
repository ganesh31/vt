package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC01974m {
    public static byte[] A07;
    public static String[] A08 = {"ffTcX10Z9", "veDPHJ", "R", "iWatF5LLo", "0slLts", "p92m", "9", "eFvKPH9TFpfstHyCObyNN72zUjBGeH"};
    public View A01;
    public C4Z A02;
    public E9 A03;
    public boolean A04;
    public boolean A05;
    public int A00 = -1;
    public final C01954k A06 = new C01954k(0, 0);

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, 39, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, 22, 39, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_16, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTF};
        String[] strArr = A08;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A08[7] = "8BqCBekg5p6xdwXQXpIxknueaPhzjw";
        A07 = bArr;
    }

    public abstract void A0G();

    public abstract void A0H(int i, int i2, C01994o c01994o, C01954k c01954k);

    public abstract void A0I(View view, C01994o c01994o, C01954k c01954k);

    static {
        A03();
    }

    private final int A00(View view) {
        return this.A03.A1B(view);
    }

    private final View A01(int i) {
        return this.A03.A06.A1q(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i, int i2) {
        E9 e9 = this.A03;
        if (!this.A05 || this.A00 == -1 || e9 == null) {
            A09();
        }
        this.A04 = false;
        View view = this.A01;
        if (view != null) {
            int iA00 = A00(view);
            int i3 = this.A00;
            String[] strArr = A08;
            if (strArr[4].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "1zDtC4ICw";
            strArr2[0] = "WYaFIbeKL";
            if (iA00 == i3) {
                A0I(this.A01, e9.A0s, this.A06);
                C01954k c01954k = this.A06;
                if (A08[5].length() != 9) {
                    String[] strArr3 = A08;
                    strArr3[6] = "M";
                    strArr3[2] = "Q";
                    c01954k.A05(e9);
                    A09();
                } else {
                    A08[5] = "sldJFA0K947j";
                    c01954k.A05(e9);
                    A09();
                }
            } else {
                Log.e(A02(74, 12, 0), A02(23, 51, 90));
                this.A01 = null;
            }
        }
        if (this.A05) {
            A0H(i, i2, e9.A0s, this.A06);
            boolean hadJumpTarget = this.A06.A06();
            this.A06.A05(e9);
            if (hadJumpTarget) {
                if (this.A05) {
                    this.A04 = true;
                    e9.A08.A07();
                } else {
                    A09();
                }
            }
        }
    }

    public final int A06() {
        return this.A03.A06.A0W();
    }

    public final int A07() {
        return this.A00;
    }

    @Nullable
    public final C4Z A08() {
        return this.A02;
    }

    public final void A09() {
        if (!this.A05) {
            return;
        }
        A0G();
        this.A03.A0s.A0F = -1;
        this.A01 = null;
        this.A00 = -1;
        this.A04 = false;
        this.A05 = false;
        this.A02.A0M(this);
        this.A02 = null;
        this.A03 = null;
    }

    public final void A0A(int i) {
        this.A00 = i;
    }

    public final void A0B(PointF pointF) {
        float fSqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
        float magnitude = pointF.x;
        pointF.x = magnitude / fSqrt;
        float magnitude2 = pointF.y;
        pointF.y = magnitude2 / fSqrt;
    }

    public final void A0C(View view) {
        if (A00(view) == A07()) {
            this.A01 = view;
        }
    }

    public final void A0D(E9 e9, C4Z c4z) {
        this.A03 = e9;
        this.A02 = c4z;
        if (this.A00 != -1) {
            this.A03.A0s.A0F = this.A00;
            this.A05 = true;
            this.A04 = true;
            this.A01 = A01(A07());
            this.A03.A08.A07();
            return;
        }
        throw new IllegalArgumentException(A02(0, 23, 27));
    }

    public final boolean A0E() {
        return this.A04;
    }

    public final boolean A0F() {
        return this.A05;
    }
}
