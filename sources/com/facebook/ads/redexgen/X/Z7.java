package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class Z7 implements L4<Bundle> {
    public static byte[] A03;
    public final C2C A00;
    public final PI A01;
    public final List<Z6> A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16};
    }

    public Z7(List<C2A> list, Bundle bundle, PI pi) {
        this.A02 = new ArrayList(list.size());
        this.A01 = pi;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 15));
        for (int i = 0; i < list.size(); i++) {
            this.A02.add(new Z6(list.get(i), (Bundle) parcelableArrayList.get(i)));
        }
        this.A00 = (C2C) C0585Ky.A00(bundle.getByteArray(A00(0, 10, 28)));
    }

    public Z7(List<C2A> list, PI pi) {
        this.A02 = new ArrayList(list.size());
        this.A01 = pi;
        Iterator<C2A> it = list.iterator();
        while (it.hasNext()) {
            this.A02.add(new Z6(it.next()));
        }
        this.A00 = new C2C();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, 28), C0585Ky.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A02.size());
        Iterator<Z6> it = this.A02.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = it.next().A05();
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(A00(10, 5, 15), arrayList);
        return bundle;
    }

    public final C2C A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<Z6> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double d, double d2) {
        if (d2 >= 0.0d) {
            this.A00.A05(d, d2);
        }
        double dA82 = this.A01.A82();
        this.A00.A04(d, dA82);
        Iterator<Z6> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A07(d, dA82);
        }
    }
}
