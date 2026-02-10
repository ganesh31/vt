package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public abstract class YO extends AbstractC01884c {
    public static byte[] A03;
    public static String[] A04 = {"WP5CpU5dCfM1vj2iCgRczyLeS833jqA7", "f0t6mABNpir4NiI1IJBR", "VMSqLwjWc3fXvu7D9B7JwatTJSWiKmSt", "2kGOlvpEajHcc9JJ5BV7kSrV8Uhb9VDh", "BGGgbgkg4NpzKA2XjpG6Q8iHB2GG9zH0", "ziOTckvigWpUqNYWulExTvMWDfbzI1Sq", "WkLWBkQ13lLgYVln8HDaQ7gYbGPRUWfj", "hZJ2tRP2pGaevCKAXmW2Fr9GhnOGACBf"};
    public E9 A00;
    public Scroller A01;
    public final AbstractC01904e A02 = new YP(this);

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        byte[] bArr = {Ev3Constants.Opcode.MAILBOX_CLOSE, 10, -68, 5, 10, 15, 16, -3, 10, -1, 1, -68, 11, 2, -68, -21, 10, -30, 8, 5, 10, 3, -24, 5, 15, 16, 1, 10, 1, 14, -68, -3, 8, 14, 1, -3, 0, 21, -68, 15, 1, 16, Ev3Constants.Opcode.READ32};
        if (A04[2].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A04;
        strArr[3] = "Gfsvb5V6ZkZ1EjPhJmDEOg0wCX37AMGK";
        strArr[5] = "BogmwpJuEiSgKohE6B9VLJKkNQC2pxlX";
        A03 = bArr;
    }

    public abstract int A0C(C4Z c4z, int i, int i2);

    @Nullable
    public abstract View A0D(C4Z c4z);

    @Nullable
    public abstract int[] A0H(@NonNull C4Z c4z, @NonNull View view);

    static {
        A09();
    }

    @Nullable
    private final AbstractC01974m A05(C4Z c4z) {
        return A0E(c4z);
    }

    private void A07() {
        this.A00.A1l(this.A02);
        this.A00.setOnFlingListener(null);
    }

    private void A08() throws IllegalStateException {
        if (this.A00.getOnFlingListener() == null) {
            this.A00.A1k(this.A02);
            this.A00.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException(A06(0, 43, 103));
    }

    private boolean A0A(@NonNull C4Z c4z, int i, int i2) {
        AbstractC01974m abstractC01974mA05;
        if (!(c4z instanceof InterfaceC01964l) || (abstractC01974mA05 = A05(c4z)) == null) {
            return false;
        }
        int iA0C = A0C(c4z, i, i2);
        String[] strArr = A04;
        if (strArr[0].charAt(25) == strArr[7].charAt(25)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "3QNQgzU1MIdfo8xP0zEWa1SfaSPVi8u7";
        strArr2[7] = "BhxrOivCOMjMD1hwED78TbVHZR3oyoMb";
        if (iA0C == -1) {
            return false;
        }
        abstractC01974mA05.A0A(iA0C);
        c4z.A1L(abstractC01974mA05);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01884c
    public final boolean A0B(int i, int i2) {
        C4Z layoutManager = this.A00.getLayoutManager();
        if (layoutManager == null || this.A00.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.A00.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && A0A(layoutManager, i, i2);
    }

    @Nullable
    @Deprecated
    public C0923Yd A0E(C4Z c4z) {
        if (!(c4z instanceof InterfaceC01964l)) {
            return null;
        }
        return new E8(this, this.A00.getContext());
    }

    public final void A0F() {
        C4Z layoutManager;
        View viewA0D;
        E9 e9 = this.A00;
        if (e9 == null || (layoutManager = e9.getLayoutManager()) == null || (viewA0D = A0D(layoutManager)) == null) {
            return;
        }
        int[] iArrA0H = A0H(layoutManager, viewA0D);
        if (iArrA0H[0] != 0 || iArrA0H[1] != 0) {
            this.A00.A1f(iArrA0H[0], iArrA0H[1]);
        }
    }

    public final void A0G(@Nullable E9 e9) throws IllegalStateException {
        E9 e92 = this.A00;
        if (e92 == e9) {
            return;
        }
        if (e92 != null) {
            A07();
        }
        this.A00 = e9;
        if (this.A00 != null) {
            A08();
            this.A01 = new Scroller(this.A00.getContext(), new DecelerateInterpolator());
            A0F();
        }
    }
}
