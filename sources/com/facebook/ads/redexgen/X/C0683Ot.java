package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.widget.ImageView;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.facebook.ads.redexgen.X.Ot, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0683Ot extends ImageView {
    public static byte[] A03;
    public static final int A04;
    public final Paint A00;
    public final EnumC0681Or A01;
    public final InterfaceC0682Os A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{11, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, 29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.AND8, 29, 30, Ev3Constants.Opcode.RL8, 14, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, 43, 32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.INIT_BYTES};
    }

    static {
        A03();
        A04 = (int) (Kk.A02 * 4.0f);
    }

    public C0683Ot(C0896Xc c0896Xc, EnumC0681Or enumC0681Or, InterfaceC0682Os interfaceC0682Os) {
        super(c0896Xc);
        this.A01 = enumC0681Or;
        this.A02 = interfaceC0682Os;
        this.A00 = new Paint();
        this.A00.setColor(-1728053248);
        setColorFilter(-1);
        int i = A04;
        setPadding(i, i, i, i);
        boolean z = this.A01 == EnumC0681Or.A03;
        setContentDescription(z ? A02(0, 10, 106) : A02(10, 11, 109));
        Bitmap arrowIcon = LU.A01(LT.TO_RIGHT_ARROW);
        if (z) {
            Matrix matrix = new Matrix();
            matrix.postRotate(180.0f);
            arrowIcon = Bitmap.createBitmap(arrowIcon, 0, 0, arrowIcon.getWidth(), arrowIcon.getHeight(), matrix, true);
        }
        setImageBitmap(arrowIcon);
        setOnClickListener(new ViewOnClickListenerC0680Oq(this));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int y = getWidth() / 2;
        int x = getHeight() / 2;
        canvas.drawCircle(y, x, Math.min(y, x), this.A00);
        super.onDraw(canvas);
    }
}
