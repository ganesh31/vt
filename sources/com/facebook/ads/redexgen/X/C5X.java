package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5X, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C5X extends AsyncTask<C5Z, Void, Drawable> {
    public static byte[] A03;
    public static String[] A04 = {"1BJo9noXfKND6AuvSNdcB1V3GCwIAiOG", "Zj7TA2K", "dGMOiNue98uIHvh7voSV0LAZFWXYzfEv", "CcnxrNYo5kyWzKS3XGCDqe4PQiCtH", "knheqnusZFI0swerek9wKwEDBcdWqhKt", "XjDOSOe9Ixcmw73z7hfuGI1aFjWKj", "M2ugdIZCKbhB2vBaVocVLhBvD0BsDTY5", "metH7Y2aXkNKgtpuuGKiPWqQd6SU"};
    public final C5Y A00;
    public final C0896Xc A01;
    public final boolean A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @SuppressLint({"CatchGeneralException"})
    private final Drawable A00(C5Z... c5zArr) throws Throwable {
        if (!C0557Jt.A02(this) && c5zArr != null) {
            try {
                if (c5zArr.length >= 1) {
                    String str = c5zArr[0].A01;
                    String str2 = c5zArr[0].A00;
                    Bitmap bitmapA0N = null;
                    try {
                        bitmapA0N = new C6M(this.A01).A0N(str, -1, -1);
                    } catch (Throwable th) {
                        this.A01.A07().A9C(A01(0, 7, 42), C02717s.A1V, new C02727t(th));
                    }
                    if (bitmapA0N != null) {
                        return C0808Tp.A05(this.A01, bitmapA0N, this.A02, str2);
                    }
                    return null;
                }
            } catch (Throwable th2) {
                C0557Jt.A00(th2, this);
                return null;
            }
        }
        return null;
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F};
    }

    static {
        A02();
    }

    public C5X(C0896Xc c0896Xc, C5Y c5y, boolean z) {
        this.A01 = c0896Xc;
        this.A00 = c5y;
        this.A02 = z;
    }

    public /* synthetic */ C5X(C0896Xc c0896Xc, C5Y c5y, boolean z, C0918Xy c0918Xy) {
        this(c0896Xc, c5y, z);
    }

    private final void A03(Drawable drawable) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.ABB(drawable);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    @Override // android.os.AsyncTask
    @SuppressLint({"CatchGeneralException"})
    public final /* bridge */ /* synthetic */ Drawable doInBackground(C5Z[] c5zArr) throws Throwable {
        if (C0557Jt.A02(this)) {
            return null;
        }
        try {
            return A00(c5zArr);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Drawable drawable) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            A03(drawable);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
            String[] strArr = A04;
            if (strArr[0].charAt(5) != strArr[4].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[1] = "H4qVqfS";
            strArr2[7] = "3NPSPTmKkS9byZNXvPXu57LevjUG";
        }
    }
}
