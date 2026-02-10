package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class S1 extends N0 {
    public static byte[] A01;
    public final /* synthetic */ OM A00;

    static {
        A04();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, Ev3Constants.Opcode.MOVEF_32, 18, 5, 10, Ev3Constants.Opcode.MOVEF_32, 13, 0, 24, 4, 19, Ev3Constants.Opcode.MOVEF_32, 2, 14, 15, 21, 4, 15, 21, Ev3Constants.Opcode.MOVEF_32, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, Ev3Constants.Opcode.MOVE16_F, 27, 12, 3, Ev3Constants.Opcode.MOVE16_F, 4, 9, 17, 13, 26, Ev3Constants.Opcode.MOVE16_F, 11, 7, 6, 28, 13, 6, 28, Ev3Constants.Opcode.MOVE16_F, 31, 1, 12, 28, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int dynamicWebViewWidth = getDynamicWebViewWidth();
        int dynamicWebViewHeight = getDynamicWebViewHeight();
        if (dynamicWebViewWidth <= 0 || dynamicWebViewHeight <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        float f = dynamicWebViewWidth / dynamicWebViewHeight;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            height = Integer.MAX_VALUE;
            width = viewGroup.getWidth() != 0 ? viewGroup.getWidth() : Integer.MAX_VALUE;
            if (viewGroup.getHeight() != 0) {
                height = viewGroup.getHeight();
            }
        }
        int iA01 = A01(dynamicWebViewWidth, width, i);
        int iA012 = A01(dynamicWebViewHeight, height, i2);
        if ((z2 || z) && Math.abs((iA01 / iA012) - f) > 1.0E-7d) {
            boolean z3 = false;
            if (z2) {
                iA012 = (int) (iA01 / f);
                z3 = true;
            }
            if (!z3 && z) {
                iA01 = (int) (iA012 * f);
            }
        }
        setMeasuredDimension(iA01, iA012);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(OM om, C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A00 = om;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A01(int i, int i2, int i3) {
        int specSize = View.MeasureSpec.getMode(i3);
        int specMode = View.MeasureSpec.getSize(i3);
        if (specSize == Integer.MIN_VALUE) {
            int result = Math.min(i, specMode);
            return Math.min(result, i2);
        }
        if (specSize == 0) {
            return Math.min(i, i2);
        }
        if (specSize != 1073741824) {
            return i;
        }
        return specMode;
    }

    @Override // com.facebook.ads.redexgen.X.N0
    public final WebChromeClient A0D() {
        return new OH(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.N0
    public final WebViewClient A0E() {
        return new OI(this.A00);
    }

    private int getDynamicWebViewHeight() {
        return this.A00.A09.A0N().optInt(A03(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        return this.A00.A09.A0N().optInt(A03(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A00.A02 != null) {
            this.A00.A02.ACm(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
