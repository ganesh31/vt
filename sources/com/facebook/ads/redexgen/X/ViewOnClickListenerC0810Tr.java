package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Tr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0810Tr implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, C7L {
    public static byte[] A02;
    public final C0896Xc A00;
    public final /* synthetic */ C0808Tp A01;

    static {
        A03();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{43, 14, Ev3Constants.Opcode.CP_GT32, 9, 11, 4, 4, 5, 30, Ev3Constants.Opcode.CP_GT32, 8, 15, Ev3Constants.Opcode.CP_GT32, 9, 6, 3, 9, 1, 15, 14, Ev3Constants.Opcode.CP_GT32, 8, 15, 12, 5, 24, 15, Ev3Constants.Opcode.CP_GT32, 3, 30, Ev3Constants.Opcode.CP_GT32, 3, 25, Ev3Constants.Opcode.CP_GT32, 28, 3, 15, 29, 15, 14, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INIT_BYTES, 20, 16, 19, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, 28, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 25, Ev3Constants.Opcode.CP_LTEQ32, 2, 25, 3, 21, 30, Ev3Constants.Opcode.CP_LTEQ32, 18, 23, 2, 23, Ev3Constants.Opcode.CP_LTEQ32, 4, 19, 21, 25, 4, 18, 19, 18, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, 6, 26, 19, 23, 5, 19, Ev3Constants.Opcode.CP_LTEQ32, 19, 24, 5, 3, 4, 19, Ev3Constants.Opcode.CP_LTEQ32, 2, 25, 3, 21, 30, Ev3Constants.Opcode.CP_LTEQ32, 19, 0, 19, 24, 2, 5, Ev3Constants.Opcode.CP_LTEQ32, 4, 19, 23, 21, 30, Ev3Constants.Opcode.CP_LTEQ32, 2, 30, 19, Ev3Constants.Opcode.CP_LTEQ32, 23, 18, Ev3Constants.Opcode.CP_LTEQ32, 32, 31, 19, 1, Ev3Constants.Opcode.CP_LTEQ32, 20, 15, Ev3Constants.Opcode.CP_LTEQ32, 4, 19, 2, 3, 4, 24, 31, 24, 17, Ev3Constants.Opcode.CP_LTEQ32, 16, 23, 26, 5, 19, Ev3Constants.Opcode.CP_LTEQ32, 31, 16, Ev3Constants.Opcode.CP_LTEQ32, 15, 25, 3, Ev3Constants.Opcode.CP_LTEQ32, 31, 24, 2, 19, 4, 21, 19, 6, 2, Ev3Constants.Opcode.CP_LTEQ32, 2, 30, 19, Ev3Constants.Opcode.CP_LTEQ32, 19, 0, 19, 24, 2, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            boolean zA08 = this.A01.A0f.A08();
            String strA00 = A00(66, 17, 105);
            if (!zA08) {
                Log.e(strA00, A00(83, 115, 77));
            }
            int iA0F = IK.A0F(this.A01.A0c);
            if (iA0F >= 0 && this.A01.A0f.A03() < iA0F) {
                if (this.A01.A0f.A07()) {
                    Log.e(strA00, A00(41, 25, 58));
                    return;
                } else {
                    Log.e(strA00, A00(0, 41, 81));
                    return;
                }
            }
            if (this.A01.A0f.A09(this.A01.A0c)) {
                if (this.A01.A0a != null) {
                    this.A01.A0a.A0N(A01());
                }
            } else {
                if (!IK.A1B(this.A01.A0c)) {
                    A05(A01());
                    return;
                }
                if (this.A01.A0a != null) {
                    this.A01.A0a.A0Q(A01());
                }
                Kj.A00(new DialogInterfaceOnClickListenerC0534Iu(this), new DialogInterfaceOnClickListenerC0535Iv(this), ActivityUtils.A00());
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    public ViewOnClickListenerC0810Tr(C0808Tp c0808Tp, C0896Xc c0896Xc) {
        this.A01 = c0808Tp;
        this.A00 = c0896Xc;
    }

    public /* synthetic */ ViewOnClickListenerC0810Tr(C0808Tp c0808Tp, C0896Xc c0896Xc, U0 u0) {
        this(c0808Tp, c0896Xc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01() {
        Map<String, String> mapA05 = new NA().A03(this.A01.A0R).A02(this.A01.A0f).A05();
        if (this.A01.A0I != null) {
            mapA05.put(A00(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, 3, 11), String.valueOf(this.A01.A0I.A04()));
        }
        if (this.A01.A0W) {
            mapA05.put(A00(198, 3, 116), String.valueOf(this.A01.A0W));
        }
        return mapA05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(Map<String, String> extraData) {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0M(extraData);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C7L
    public final C0896Xc A5d() {
        return this.A00;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A01.A04 == null || this.A01.A0L == null) {
            return false;
        }
        this.A01.A0L.setBounds(0, 0, this.A01.A04.getWidth(), this.A01.A04.getHeight());
        this.A01.A0L.A0D(!this.A01.A0L.A0E());
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A01.A0f.A06(this.A01.A0c, motionEvent, this.A01.A04, view);
        return this.A01.A02 != null && this.A01.A02.onTouch(view, motionEvent);
    }
}
