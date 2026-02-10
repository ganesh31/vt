package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.redexgen.X.AbstractC0595Li;
import com.facebook.ads.redexgen.X.C01111b;
import com.facebook.ads.redexgen.X.C0522Ii;
import com.facebook.ads.redexgen.X.C0593Lg;
import com.facebook.ads.redexgen.X.C0645Ng;
import com.facebook.ads.redexgen.X.C0676Om;
import com.facebook.ads.redexgen.X.C0896Xc;
import com.facebook.ads.redexgen.X.C1L;
import com.facebook.ads.redexgen.X.C1V;
import com.facebook.ads.redexgen.X.InterfaceC0594Lh;
import com.facebook.ads.redexgen.X.InterfaceC0596Lj;
import com.facebook.ads.redexgen.X.Kk;
import com.facebook.ads.redexgen.X.LL;
import com.facebook.ads.redexgen.X.LT;
import com.facebook.ads.redexgen.X.M4;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC0601Lo;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC0768Sa;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC0595Li {
    public static byte[] A08;
    public static String[] A09 = {"elaUgpg", "xyZ5KhWZZkOCw26QnbyRE89VYXYHkT38", "j2Hg99bd5kkvFLrtwtqoGvtE7T", "FtK0h2Y990QReQxCoMrwn7Y", "09p430KvfvIa5D7TMMbG57be7BWhVuc0", "4K9Dg6G4rdQDm1ubILJxRl9GbBVTjarc", "MQsbPX4", "ODYsITK"};
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;

    @Nullable
    public C0593Lg A00;

    @Nullable
    public InterfaceC0594Lh A01;
    public boolean A02;
    public final RelativeLayout A03;
    public final C0522Ii A04;
    public final InterfaceC0596Lj A05;
    public final M4 A06;
    public final C0676Om A07;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-26, 15, 18, 22, 8, Ev3Constants.Opcode.ARRAY_READ, -28, 7, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, 6, 39, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_GTF};
    }

    static {
        A03();
        A0A = (int) (Kk.A02 * 10.0f);
        A0E = (int) (Kk.A02 * 16.0f);
        int i = A0E;
        int i2 = A0A;
        A0C = i - i2;
        A0D = (i * 2) - i2;
        A0B = (int) (Kk.A02 * 4.0f);
    }

    public FullScreenAdToolbar(C0896Xc c0896Xc, InterfaceC0596Lj interfaceC0596Lj, C0522Ii c0522Ii, @ToolbarActionView$ToolbarActionMode int i) {
        super(c0896Xc);
        this.A02 = true;
        this.A05 = interfaceC0596Lj;
        this.A04 = c0522Ii;
        setGravity(16);
        this.A06 = new M4(c0896Xc, i);
        this.A06.setContentDescription(A02(0, 8, 50));
        this.A06.setActionClickListener(new ViewOnClickListenerC0601Lo(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = A0C;
        layoutParams.setMargins(i2, i2, A0D, i2);
        addView(this.A06, layoutParams);
        this.A03 = new RelativeLayout(c0896Xc);
        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(0, -2);
        containerParams.weight = 1.0f;
        this.A07 = new C0676Om(c0896Xc);
        LinearLayout.LayoutParams pageDetailsParams = new LinearLayout.LayoutParams(-2, -2);
        pageDetailsParams.gravity = 17;
        this.A07.setLayoutParams(pageDetailsParams);
        this.A03.addView(this.A07);
        addView(this.A03, containerParams);
    }

    public FullScreenAdToolbar(C0896Xc c0896Xc, InterfaceC0596Lj interfaceC0596Lj, C0522Ii c0522Ii, @ToolbarActionView$ToolbarActionMode int i, int i2) {
        this(c0896Xc, interfaceC0596Lj, c0522Ii, i);
        A07(c0896Xc, i2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public final void A04(C1L c1l, boolean z) {
        boolean z2 = this.A02;
        int iA04 = c1l.A04(z2);
        this.A07.A01(c1l.A0A(z2), iA04);
        this.A00.setIconColors(iA04);
        this.A00.setContentDescription(A02(8, 9, 117));
        this.A06.A02(c1l, z2, z);
        if (z2) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            LL.A0S(this, gradientDrawable);
            LL.A0Q(this.A00, 0, -16777216, A0B);
            return;
        }
        LL.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public final boolean A05() {
        return this.A06.A03();
    }

    public final void A06(C1V c1v, String str, int i) {
        this.A06.setInitialUnskippableSeconds(i);
        C0593Lg c0593Lg = this.A00;
        if (c0593Lg != null) {
            c0593Lg.setAdDetails(c1v, str, this.A04, this.A05);
        }
    }

    public final void A07(C0896Xc c0896Xc, int i) {
        C0593Lg c0593Lg = this.A00;
        if (c0593Lg != null) {
            LL.A0J(c0593Lg);
            this.A00.removeAllViews();
        }
        this.A00 = new C0593Lg(c0896Xc, i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i2 = A0E;
        layoutParams.setMargins(0, i2 / 2, i2 / 2, i2 / 2);
        addView(this.A00, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public View getDetailsContainer() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    @ToolbarActionView$ToolbarActionMode
    public int getToolbarActionMode() {
        return this.A06.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public int getToolbarHeight() {
        return AbstractC0595Li.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    @Nullable
    public InterfaceC0594Lh getToolbarListener() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setAdReportingVisible(boolean z) {
        this.A00.setVisibility(z ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A07.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setCTAClickListener(ViewOnClickListenerC0768Sa viewOnClickListenerC0768Sa) {
        this.A07.setOnClickListener(C0645Ng.A03(viewOnClickListenerC0768Sa, A02(17, 7, 104)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setFullscreen(boolean z) {
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setPageDetails(C1V c1v, String str, int i, C01111b c01111b) {
        this.A06.setInitialUnskippableSeconds(i);
        this.A07.setPageDetails(c1v);
        C0593Lg c0593Lg = this.A00;
        if (c0593Lg != null) {
            c0593Lg.setAdDetails(c1v, str, this.A04, this.A05);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setPageDetailsVisible(boolean z) {
        this.A03.removeAllViews();
        if (z) {
            RelativeLayout relativeLayout = this.A03;
            C0676Om c0676Om = this.A07;
            if (A09[4].charAt(4) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A09;
            strArr[2] = "uYrc95dj4mq6YR3RipRhNZPjST";
            strArr[3] = "ufyXPPKrvmASdIniU0CJIS9";
            relativeLayout.addView(c0676Om);
        }
        M4 m4 = this.A06;
        String[] strArr2 = A09;
        if (strArr2[2].length() == strArr2[3].length()) {
            m4.setToolbarMessageEnabled(!z);
        } else {
            A09[1] = "RoBBOPMqmB8G6B1FErbRchWOJuWn3pgq";
            m4.setToolbarMessageEnabled(!z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setProgress(float f) {
        this.A06.setProgress(f);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setProgressClickListener(@Nullable View.OnClickListener onClickListener) {
        this.A06.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setProgressImage(@Nullable LT lt) {
        this.A06.setProgressImage(lt);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setProgressImmediate(float f) {
        this.A06.setProgressImmediate(f);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setProgressSpinnerInvisible(boolean z) {
        this.A06.setProgressSpinnerInvisible(z);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setToolbarActionMessage(String str) {
        this.A06.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setToolbarActionMode(@ToolbarActionView$ToolbarActionMode int i) {
        this.A06.setToolbarActionMode(i);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0595Li
    public void setToolbarListener(@Nullable InterfaceC0594Lh interfaceC0594Lh) {
        this.A01 = interfaceC0594Lh;
    }
}
