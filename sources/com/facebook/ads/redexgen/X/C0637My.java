package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.My, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0637My extends RelativeLayout {
    public static InterfaceC0596Lj A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public YO A00;
    public C0896Xc A01;
    public C01060w A02;

    @Nullable
    public C0782So A03;

    @Nullable
    public NT A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
            strArr[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 119);
            i4++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, Ev3Constants.Opcode.ARRAY_APPEND, -14, 5, 24, 13, 26, 9, Ev3Constants.Opcode.ARRAY_APPEND, 26, 13, 9, 27, Ev3Constants.Opcode.ARRAY_APPEND, 5, 8, 9, 20, 24, 9, 22, Ev3Constants.Opcode.ARRAY_APPEND, 13, 23, 18, Ev3Constants.Opcode.READF, 24, Ev3Constants.Opcode.ARRAY_APPEND, 7, 22, 9, 5, 24, 9, 8, Ev3Constants.Opcode.ARRAY_APPEND, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A02();
        A09 = (int) (Kk.A02 * 8.0f);
        A08 = A09 * 10;
        A0A = (int) (Kk.A02 * 15.0f);
        A05 = new C0781Sn();
    }

    public C0637My(C0896Xc c0896Xc) throws IllegalStateException {
        super(c0896Xc);
        this.A01 = c0896Xc;
        this.A02 = new C01060w(c0896Xc);
        LL.A0K(this.A02);
        this.A00 = new EA();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<C0677On> A01(AbstractC0961Zs abstractC0961Zs) {
        if (abstractC0961Zs == null) {
            return new ArrayList<>();
        }
        List<C1C> listA0o = abstractC0961Zs.A0o();
        ArrayList<C0677On> arrayList = new ArrayList<>(listA0o.size());
        for (int i = 0; i < listA0o.size(); i++) {
            arrayList.add(new C0677On(i, listA0o.size(), listA0o.get(i)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(C0808Tp c0808Tp, int i) {
        ArrayList<C0677On> arrayListA01 = A01(c0808Tp.A0z());
        this.A02.setCardsInfo(arrayListA01);
        this.A03 = new C0782So(this.A01, arrayListA01, c0808Tp.A0z(), this.A01.A01().A09(), c0808Tp, A05, c0808Tp.A0z().A0m(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        this.A03.A0F(i - A08, 16, 0);
        this.A03.A06();
        setupDotsLayout(c0808Tp, arrayListA01);
    }

    public final void A06(QA qa) {
        C0782So c0782So = this.A03;
        if (c0782So != null) {
            c0782So.A0G(qa);
        } else {
            this.A01.A07().A9C(A00(51, 7, 29), C02717s.A1u, new C02727t(A00(0, 51, 45)));
        }
        this.A02.A23(qa);
    }

    public static InterfaceC0596Lj getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C0782So c0782So;
        if (z && (c0782So = this.A03) != null) {
            c0782So.A0F((i3 - i) - A08, 16, 0);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i) {
        NT nt = this.A04;
        if (nt != null) {
            nt.A00(i);
        }
    }

    private void setupDotsLayout(C0808Tp c0808Tp, ArrayList<C0677On> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new C0780Sm(this));
        this.A04 = new NT(this.A01, c0808Tp.A0z().A0g().A01(), arrayList.size());
        LL.A0K(this.A04);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A0A, 0, 0);
        addView(this.A04, layoutParams);
    }
}
