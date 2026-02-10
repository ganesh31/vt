package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4V, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C4V {
    public static byte[] A06;
    public static String[] A07 = {"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
    public C4T A04 = null;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05 = new ArrayList<>();
    public long A00 = 120;
    public long A03 = 120;
    public long A02 = 250;
    public long A01 = 250;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32};
    }

    public abstract boolean A0E(@NonNull AbstractC02024r abstractC02024r, @Nullable C4U c4u, @NonNull C4U c4u2);

    public abstract boolean A0F(@NonNull AbstractC02024r abstractC02024r, @NonNull C4U c4u, @Nullable C4U c4u2);

    public abstract boolean A0G(@NonNull AbstractC02024r abstractC02024r, @NonNull C4U c4u, @NonNull C4U c4u2);

    public abstract boolean A0H(@NonNull AbstractC02024r abstractC02024r, @NonNull AbstractC02024r abstractC02024r2, @NonNull C4U c4u, @NonNull C4U c4u2);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AbstractC02024r abstractC02024r);

    public abstract boolean A0L();

    static {
        A03();
    }

    public static int A00(AbstractC02024r abstractC02024r) {
        int i = abstractC02024r.A0C & 14;
        if (abstractC02024r.A0b()) {
            return 4;
        }
        int flags = i & 4;
        if (flags == 0) {
            int iA0J = abstractC02024r.A0J();
            int iA0G = abstractC02024r.A0G();
            String[] strArr = A07;
            String str = strArr[3];
            String str2 = strArr[1];
            int oldPos = str.length();
            int flags2 = str2.length();
            if (oldPos == flags2) {
                throw new RuntimeException();
            }
            A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
            if (iA0J != -1 && iA0G != -1 && iA0J != iA0G) {
                return i | 2048;
            }
            return i;
        }
        return i;
    }

    private final C4U A01() {
        return new C4U();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    @NonNull
    public final C4U A08(@NonNull C01994o c01994o, @NonNull AbstractC02024r abstractC02024r) {
        return A01().A01(abstractC02024r);
    }

    @NonNull
    public final C4U A09(@NonNull C01994o c01994o, @NonNull AbstractC02024r abstractC02024r, int i, @NonNull List<Object> payloads) {
        return A01().A01(abstractC02024r);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 < count) {
            this.A05.get(0);
            throw new NullPointerException(A02(0, 20, 16));
        }
        this.A05.clear();
    }

    public final void A0B(C4T c4t) {
        this.A04 = c4t;
    }

    public final void A0C(AbstractC02024r abstractC02024r) {
        C4T c4t = this.A04;
        if (c4t != null) {
            c4t.AAB(abstractC02024r);
        }
    }

    public boolean A0D(@NonNull AbstractC02024r abstractC02024r) {
        return true;
    }

    public boolean A0M(@NonNull AbstractC02024r abstractC02024r, @NonNull List<Object> payloads) {
        return A0D(abstractC02024r);
    }
}
