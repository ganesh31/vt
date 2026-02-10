package com.facebook.ads.redexgen.X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC01602z {
    public static byte[] A02;
    public DataSetObserver A00;
    public final DataSetObservable A01 = new DataSetObservable();

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, 28, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, 28, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, 28, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQF, 28, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT8, 28, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, 15, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, 15, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_TRUE, 15, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, 15, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, 15, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE};
    }

    public abstract int A05();

    public abstract boolean A0C(View view, Object obj);

    @Deprecated
    private final Object A00(View view, int i) {
        throw new UnsupportedOperationException(A01(46, 50, 59));
    }

    @Deprecated
    private final void A03(View view, int i, Object obj) {
        throw new UnsupportedOperationException(A01(0, 46, 40));
    }

    public final float A04(int i) {
        return 1.0f;
    }

    public int A06(Object obj) {
        return -1;
    }

    public final Parcelable A07() {
        return null;
    }

    public Object A08(ViewGroup viewGroup, int i) {
        return A00(viewGroup, i);
    }

    public final void A09() {
        synchronized (this) {
            if (this.A00 != null) {
                this.A00.onChanged();
            }
        }
        this.A01.notifyChanged();
    }

    public final void A0A(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.A00 = dataSetObserver;
        }
    }

    public void A0B(ViewGroup viewGroup, int i, Object obj) {
        A03(viewGroup, i, obj);
    }
}
