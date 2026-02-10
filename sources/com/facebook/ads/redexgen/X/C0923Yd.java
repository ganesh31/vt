package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0923Yd extends AbstractC01974m {
    public static byte[] A06;
    public static String[] A07 = {"vpHxNEEeQqkPH9sKp8BAFlo", "ddQd8aXmX57TCv5syYSnMf6Vla22KopM", "0YXj", "UC9R5IJXbgu82zo5LhenPlKKwn23Fltm", "uFeOec4n0AGL9Kfrmk6ECW0KKbKvD", "RgZAHFrUyN4TqtmKiyvyL8Y", "g7LT7F9fn5p79lPzLzvRECTowfucfQY3", "UaBPk1errz52kF5dIu80Mei9ciV9Nkpb"};
    public PointF A02;
    public final float A03;
    public final LinearInterpolator A05 = new LinearInterpolator();
    public final DecelerateInterpolator A04 = new DecelerateInterpolator();
    public int A00 = 0;
    public int A01 = 0;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final int A03(View view, int i) {
        C4Z c4zA08 = A08();
        if (c4zA08 == null || !c4zA08.A25()) {
            return 0;
        }
        C01864a c01864a = (C01864a) view.getLayoutParams();
        return A0N(c4zA08.A0o(view) - c01864a.topMargin, c4zA08.A0j(view) + c01864a.bottomMargin, c4zA08.A0g(), c4zA08.A0X() - c4zA08.A0d(), i);
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{Ev3Constants.Opcode.XOR16, 12, 11, 0, 4, 23, Ev3Constants.Opcode.MOVE16_32, 8, 10, 10, 17, 13, Ev3Constants.Opcode.MOVE16_32, 6, 23, 10, 9, 9, 0, 23, 21, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.MOVE32_16, 32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ8, 35, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, 31, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, 35, 32, 32, 26, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.MOVEF_32, 10, 35, Ev3Constants.Opcode.MOVEF_32, 28, 35, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_EQ8, 0, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 1, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQ16, 10, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, 10, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQ16, 10, 23, 24, 9, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public int A0O(View view, int i) {
        C4Z c4zA08 = A08();
        if (c4zA08 == null || !c4zA08.A24()) {
            return 0;
        }
        C01864a c01864a = (C01864a) view.getLayoutParams();
        return A0N(c4zA08.A0k(view) - c01864a.leftMargin, c4zA08.A0n(view) + c01864a.rightMargin, c4zA08.A0e(), c4zA08.A0h() - c4zA08.A0f(), i);
    }

    static {
        A06();
    }

    public C0923Yd(Context context) {
        this.A03 = A0J(context.getResources().getDisplayMetrics());
    }

    private final int A00() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.A02.y > 0.0f ? 1 : -1;
    }

    private int A01(int i, int i2) {
        int before = i - i2;
        if (i * before <= 0) {
            return 0;
        }
        return before;
    }

    private final void A07(C01954k c01954k) {
        PointF pointFA0P = A0P(A07());
        if (pointFA0P == null || (pointFA0P.x == 0.0f && pointFA0P.y == 0.0f)) {
            c01954k.A03(A07());
            A09();
            return;
        }
        A0B(pointFA0P);
        this.A02 = pointFA0P;
        this.A00 = (int) (pointFA0P.x * 10000.0f);
        this.A01 = (int) (pointFA0P.y * 10000.0f);
        int time = (int) (A0L(10000) * 1.2f);
        c01954k.A04((int) (this.A00 * 1.2f), (int) (this.A01 * 1.2f), time, this.A05);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01974m
    public final void A0G() {
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01974m
    public final void A0H(int i, int i2, C01994o c01994o, C01954k c01954k) {
        if (A06() == 0) {
            A09();
            return;
        }
        this.A00 = A01(this.A00, i);
        this.A01 = A01(this.A01, i2);
        if (this.A00 == 0 && this.A01 == 0) {
            A07(c01954k);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01974m
    public void A0I(View view, C01994o c01994o, C01954k c01954k) {
        int iA0O = A0O(view, A0K());
        int dx = A00();
        int iA03 = A03(view, dx);
        int dy = iA0O * iA0O;
        int dx2 = iA03 * iA03;
        int time = A0M((int) Math.sqrt(dy + dx2));
        if (time > 0) {
            int distance = -iA0O;
            int dy2 = -iA03;
            c01954k.A04(distance, dy2, time, this.A04);
        }
    }

    public float A0J(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int A0K() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.A02.x > 0.0f ? 1 : -1;
    }

    public int A0L(int i) {
        return (int) Math.ceil(Math.abs(i) * this.A03);
    }

    public final int A0M(int i) {
        return (int) Math.ceil(A0L(i) / 0.3356d);
    }

    public final int A0N(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException(A04(113, 93, 122));
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        String[] strArr = A07;
        if (strArr[3].charAt(24) != strArr[6].charAt(24)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "99CH8cQKDxQi0SdQwcjuhFHBueIBqbiA";
        strArr2[4] = "Y2Wuw9nWVBLC0K9LHKlenTQ1gtNyD";
        return 0;
    }

    @Nullable
    public PointF A0P(int i) {
        Object objA08 = A08();
        if (objA08 instanceof InterfaceC01964l) {
            return ((InterfaceC01964l) objA08).A48(i);
        }
        Log.w(A04(0, 20, 70), A04(20, 93, 111) + InterfaceC01964l.class.getCanonicalName());
        return null;
    }
}
