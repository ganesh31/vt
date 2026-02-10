package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.7E, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C7E extends T9 {
    public static byte[] A0F;
    public static String[] A0G = {"hEO5MspmmQwWZDjfO9hYkGtE8t8ljCUN", "895GOd6GqHS2SDNwtQvAqIE", "zBXblOu1CdgXx49mdyV8flA", "GxqIbNjcrUQMSJiuMkyJv1mwkudVYaGP", "be3ZgXhlaup3yXbKLr41yKjcTusIQNjx", "HLi8FTj59ZkYUe8FmXrpO0CEflvtIm0o", "7bereGXxKpIS6kk2UNHV0kt11i4QSfeP", "LRvrjmvhZNKPrr4qRukG9JYrfPQqD7wd"};
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public int A00;
    public int A01;

    @Nullable
    public LinearLayout A02;
    public AbstractC0961Zs A03;
    public C6M A04;

    @Nullable
    public C2M A05;

    @Nullable
    public NT A06;
    public C0745Rd A07;

    @DoNotStrip
    public Q9 A08;
    public QA A09;
    public String A0A;
    public List<C0677On> A0B;
    public boolean A0C;
    public final C0896Xc A0D;
    public final LD A0E;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0G;
            if (strArr[0].charAt(22) != strArr[6].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[5] = "I427OJiZERIl1pgFYs7VIJxgJMuHqTWY";
            strArr2[4] = "m1VK8a3APoHjuOOKlTc7gi9yCeUy6Tbh";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
            i4++;
        }
    }

    public static void A0A() {
        A0F = new byte[]{Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT};
    }

    static {
        A0A();
        A0H = (int) (Kk.A02 * 48.0f);
        A0I = (int) (Kk.A02 * 8.0f);
        A0J = (int) (Kk.A02 * 8.0f);
        A0L = (int) (Kk.A02 * 56.0f);
        A0K = (int) (Kk.A02 * 12.0f);
    }

    public C7E(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, C6M c6m, InterfaceC0596Lj interfaceC0596Lj, C0436Eu c0436Eu) {
        super(c0896Xc, interfaceC0514Ia, interfaceC0596Lj, c0436Eu);
        this.A0E = new LD();
        this.A0C = false;
        super.A07 = true;
        super.A06 = new P5(c0896Xc, new C0790Sw(), super.A0A.A0M(), interfaceC0596Lj);
        this.A04 = c6m;
        this.A0D = c0896Xc;
    }

    public C7E(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, C6M c6m, InterfaceC0596Lj interfaceC0596Lj, F1 f1) {
        super(c0896Xc, interfaceC0514Ia, interfaceC0596Lj, f1);
        this.A0E = new LD();
        this.A0C = false;
        this.A04 = c6m;
        this.A0D = c0896Xc;
    }

    private AbstractC0961Zs A00(Intent intent) {
        if (super.A07) {
            return (AbstractC0961Zs) intent.getSerializableExtra(A08(14, 25, 77));
        }
        return (AbstractC0961Zs) intent.getSerializableExtra(A08(0, 14, 93));
    }

    private final void A0B() {
        LinearLayout linearLayout = this.A02;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.A02 = null;
        }
        C2M c2m = this.A05;
        if (c2m != null) {
            c2m.removeAllViews();
            this.A05.A1R();
            this.A05 = null;
        }
        NT nt = this.A06;
        if (nt != null) {
            nt.removeAllViews();
            this.A06 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A0C(int r25, @androidx.annotation.Nullable android.os.Bundle r26) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C7E.A0C(int, android.os.Bundle):void");
    }

    private void A0D(AbstractC0961Zs abstractC0961Zs) {
        this.A03 = abstractC0961Zs;
        this.A0A = this.A03.A0m();
        this.A00 = this.A03.A0A();
        this.A01 = this.A03.A0B();
        List<C1C> listA0o = this.A03.A0o();
        List<AdInfo> adInfoList = new ArrayList<>(listA0o.size());
        this.A0B = adInfoList;
        int i = 0;
        while (true) {
            int size = listA0o.size();
            String[] strArr = A0G;
            String str = strArr[5];
            String str2 = strArr[4];
            int i2 = str.charAt(16);
            if (i2 == str2.charAt(16)) {
                throw new RuntimeException();
            }
            A0G[3] = "1AHb04hcylshFNuVFPVd0IA840Fx90m0";
            if (i < size) {
                C1C c1c = listA0o.get(i);
                List<C0677On> list = this.A0B;
                int i3 = listA0o.size();
                list.add(new C0677On(i, i3, c1c));
                i++;
            } else {
                return;
            }
        }
    }

    private void A0E(C0745Rd c0745Rd) throws IllegalStateException {
        new EA().A0G(this.A05);
        c0745Rd.A0Z(new RR(this));
        this.A06 = new NT(this.A0D, super.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0J);
        layoutParams.setMargins(0, A0K, 0, 0);
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.T9
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void A92(Intent intent, Bundle bundle, C5F c5f) throws IllegalStateException {
        AbstractC0961Zs dataBundle = A00(intent);
        A0V(c5f);
        A0D(dataBundle);
        A0C(c5f.A0H().getResources().getConfiguration().orientation, bundle);
        c5f.A0K(new RQ(this, c5f));
        AbstractC0961Zs dataBundle2 = super.A0A;
        int iA03 = dataBundle2.A0h().A0D().A03();
        if (iA03 > 0) {
            A0T(iA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ABw(boolean z) {
        super.ABw(z);
        C0745Rd c0745Rd = this.A07;
        if (c0745Rd != null) {
            c0745Rd.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ACM(boolean z) {
        super.ACM(z);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void AEZ(Bundle bundle) {
        C0745Rd c0745Rd = this.A07;
        if (c0745Rd != null) {
            c0745Rd.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9
    @ToolbarActionView$ToolbarActionMode
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws IllegalStateException {
        Bundle bundle = new Bundle();
        AEZ(bundle);
        A0B();
        A0C(configuration.orientation, bundle);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void onDestroy() {
        super.onDestroy();
        if (IK.A1Q(this.A0D)) {
            this.A0D.A0A().AFe(this.A05);
        }
        if (!TextUtils.isEmpty(this.A0A)) {
            super.A0C.A99(this.A0A, new NA().A03(this.A09).A02(this.A0E).A05());
        }
        A0B();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0E.A06(this.A0D, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
