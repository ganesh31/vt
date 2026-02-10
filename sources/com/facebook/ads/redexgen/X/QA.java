package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class QA {
    public static byte[] A0G;
    public static String[] A0H = {"4lWoymCKcFFqvR4KGqpukkAdeBkDHFLG", "4SfXhahvn2cvHTwc", "1H78NFRDPNrHyZuRtW6OfnE16", "5zR7eGXCNOES3F", "tNutlosLurIud7dAWRzPLPvdzTHVgEY0", "XrTXE7Mp98Q", "ALMz8CaD4gcY6rgjWR0f79B0Q", "oMfYSWXrIKFBNYq7bMfMNj8ewYt05Dn"};
    public static final String A0I;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public K1 A04;
    public QB A05;
    public Map<String, Integer> A06;
    public boolean A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final Handler A0B;
    public final View A0C;
    public final C0896Xc A0D;
    public final WeakReference<Q9> A0E;
    public final boolean A0F;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0102, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A08(java.util.Vector<android.graphics.Rect> r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.QA.A08(java.util.Vector):int");
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static QB A0E(View view, int i, C0896Xc c0896Xc) {
        if (view == null) {
            A0N(null, false, A0H(353, 16, 31));
            return new QB(C0Q.A08);
        }
        boolean zA26 = IK.A26(c0896Xc);
        String strA0H = A0H(ErrorMessages.ERROR_NXT_INVALID_DESTINATION_ARGUMENT, 37, 113);
        String strA0H2 = A0H(331, 22, 99);
        if (zA26) {
            if (view.getParent() == null) {
                A0N(view, false, strA0H2);
                return new QB(C0Q.A0K);
            }
            if (!view.isShown()) {
                A0N(view, false, strA0H);
                return new QB(C0Q.A0N);
            }
        } else {
            if (view.getParent() == null) {
                A0N(view, false, strA0H2);
                return new QB(C0Q.A0H);
            }
            if (!view.isShown()) {
                A0N(view, false, strA0H);
                return new QB(C0Q.A0H);
            }
        }
        if (view.getWindowVisibility() != 0) {
            A0N(view, false, A0H(528, 37, 99));
            return new QB(C0Q.A0I);
        }
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            A0N(view, false, A0H(295, 36, 57) + view.getMeasuredWidth() + A0H(27, 4, 45) + view.getMeasuredHeight());
            return new QB(C0Q.A0G);
        }
        if (A00(view) < 0.9f) {
            A0N(view, false, A0H(369, 27, 30));
            return new QB(C0Q.A0B);
        }
        view.getWidth();
        view.getHeight();
        if (A0H[4].charAt(15) == 'A') {
            A0H[4] = "6urEtCeD4ew6lB3ALfyGXwnH3LBfrVYN";
            try {
                view.getLocationOnScreen(new int[2]);
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return new QB(C0Q.A07);
                }
                int i2 = Build.VERSION.SDK_INT;
                if (A0H[1].length() == 16) {
                    A0H[1] = "Od97VXu84qI514kY";
                    if (i2 >= 17) {
                        ((WindowManager) c0896Xc.getSystemService(A0H(594, 6, 109))).getDefaultDisplay().getRealMetrics(new DisplayMetrics());
                    } else {
                        Resources resources = c0896Xc.getResources();
                        if (A0H[5].length() != 11) {
                            throw new RuntimeException();
                        }
                        A0H[5] = "7BlUoPG8r9G";
                        resources.getDisplayMetrics();
                    }
                    Vector<Rect> vectorA0K = A0K(view);
                    int iA08 = A08(vectorA0K);
                    vectorA0K.add(rect);
                    float fA08 = ((A08(vectorA0K) - iA08) * 1.0f) / (view.getMeasuredHeight() * view.getMeasuredWidth());
                    float fA01 = A01(i, view) / 100.0f;
                    if (fA08 < fA01) {
                        A0N(view, false, String.format(Locale.US, A0H(452, 76, 42), Float.valueOf(fA08), Float.valueOf(fA01)));
                        return new QB(C0Q.A04, fA08);
                    }
                    if (!C0589Lc.A03(c0896Xc)) {
                        A0N(view, false, A0H(185, 26, 62));
                        return new QB(C0Q.A0L, fA08);
                    }
                    Map<String, String> mapA01 = C0590Ld.A01(c0896Xc);
                    if (LM.A04(mapA01)) {
                        A0N(view, false, A0H(156, 29, 77));
                        return new QB(C0Q.A0A, fA08);
                    }
                    if (IK.A1V(c0896Xc) && LM.A03(mapA01)) {
                        A0N(view, false, A0H(31, 31, 14));
                        return new QB(C0Q.A05, fA08, mapA01);
                    }
                    A0N(view, true, A0H(396, 19, 63));
                    return new QB(C0Q.A0J, fA08, mapA01);
                }
            } catch (NullPointerException unused) {
                A0N(view, false, A0H(62, 30, 43));
                return new QB(C0Q.A0G);
            }
        }
        throw new RuntimeException();
    }

    public static String A0H(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A0G = new byte[]{Ev3Constants.Opcode.MAILBOX_OPEN, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -26, -23, 30, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_CLOSE, -31, -28, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, -28, Ev3Constants.Opcode.ARRAY_APPEND, 27, 13, 24, 12, Ev3Constants.Opcode.ARRAY_APPEND, 22, 9, 5, 23, 19, 18, -34, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, -19, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, -108, Ev3Constants.Opcode.FILENAME, -28, -15, -15, -14, -9, Ev3Constants.Opcode.OUTPUT_STOP, -22, -24, -9, Ev3Constants.Opcode.OUTPUT_STOP, -17, -14, -26, -28, -9, -20, -14, -15, Ev3Constants.Opcode.OUTPUT_STOP, -14, -15, Ev3Constants.Opcode.OUTPUT_STOP, -10, -26, -11, -24, -24, -15, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_GET, -57, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_READY, -57, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READF, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, -108, -16, 10, 30, 12, 26, 6, 23, 9, Ev3Constants.Opcode.MEMORY_USAGE, 14, 24, Ev3Constants.Opcode.MEMORY_USAGE, 20, 7, 24, 25, 23, 26, 8, 25, 14, 19, 12, Ev3Constants.Opcode.MEMORY_USAGE, 27, 14, 10, 28, Ev3Constants.Opcode.COM_GET, -23, -7, 8, -5, -5, 4, -74, -1, 9, -74, 4, 5, 10, -74, -1, 4, 10, -5, 8, -9, -7, 10, -1, 12, -5, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP_SET, -32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, -32, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE16, -32, Ev3Constants.Opcode.COM_TEST, -30, Ev3Constants.Opcode.COM_READDATA, 28, Ev3Constants.Opcode.INIT_BYTES, 43, Ev3Constants.Opcode.MOVEF_16, -26, -31, -19, -21, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -28, -33, -31, -29, -32, -19, -19, -23, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -33, -30, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -25, -20, -14, -29, -16, -20, -33, -22, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -12, -25, -29, -11, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY_APPEND, -13, -22, -22, Ev3Constants.Opcode.COM_READDATA, -31, -16, -29, -29, -20, -65, -30, Ev3Constants.Opcode.COM_WRITEDATA, -19, -19, -22, -32, -33, -16, -2, Ev3Constants.Opcode.COM_WRITEDATA, -11, -25, -6, -10, 8, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -7, -14, 4, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -6, -1, 7, -6, 4, -6, -13, -3, -10, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, -6, -2, -10, -1, 4, -6, 0, -1, 4, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -71, 8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.XOR8, -4, 31, 17, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MAILBOX_TEST, 35, 28, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MAILBOX_TEST, 43, 28, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, -23, -28, -72, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE16, -32, Ev3Constants.Opcode.MAILBOX_READY, -18, -105, -32, -22, -105, -27, -20, -29, -29, Ev3Constants.Opcode.OUTPUT_SPEED, -29, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, -106, -33, -23, -106, -22, -27, -27, -106, -22, -24, Ev3Constants.Opcode.COM_WRITEFILE, -28, -23, -26, Ev3Constants.Opcode.COM_WRITEFILE, -24, Ev3Constants.Opcode.MAILBOX_TEST, -28, -22, Ev3Constants.Opcode.OUTPUT_POWER, 4, Ev3Constants.Opcode.MAILBOX_OPEN, -5, -19, 0, -4, 14, -73, 0, 10, -73, 13, 0, 10, 0, -7, 3, -4, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MOVE16_32, 10, Ev3Constants.Opcode.RL16, 31, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR, -23, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, -23, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, -23, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_16, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, -23, 31, 18, 28, 18, 11, 21, 14, -9, -17, Ev3Constants.Opcode.ARRAY_READ, -26, Ev3Constants.Opcode.MAILBOX_OPEN, -21, -25, -7, Ev3Constants.Opcode.OUTPUT_RESET, -8, -21, -11, -21, -28, -18, -25, Ev3Constants.Opcode.OUTPUT_RESET, -29, -12, -25, -29, Ev3Constants.Opcode.OUTPUT_RESET, -21, -11, Ev3Constants.Opcode.OUTPUT_RESET, -10, -15, -15, Ev3Constants.Opcode.OUTPUT_RESET, -11, -17, -29, -18, -18, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -24, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_RESET, -8, -21, -11, -21, -28, -18, -25, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, -27, -9, -12, -12, -25, -16, -10, Ev3Constants.Opcode.OUTPUT_RESET, -10, -22, -12, -25, -11, -22, -15, -18, -26, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -24, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, -33, Ev3Constants.Opcode.XOR8, -4, 31, 17, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, 31, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.RL32, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MAILBOX_TEST, 17, 4, 14, 4, -3, 7, 0, -23, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, -15, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE32_F, 31, 18, 14, 32, 10, 11, 21, 14, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, 30, 15, 18, 16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized String A0R() {
        return C0Q.valuesCustom()[this.A05.A01()].toString() + String.format(Locale.US, A0H(0, 9, 96), Float.valueOf(this.A05.A00() * 100.0f));
    }

    static {
        A0M();
        A0I = QA.class.getSimpleName();
    }

    public QA(View view, int i, int i2, boolean z, WeakReference<Q9> weakReference, C0896Xc c0896Xc) {
        this.A0B = new Handler();
        this.A01 = 0;
        this.A02 = 1000;
        this.A08 = true;
        this.A05 = new QB(C0Q.A0M);
        this.A06 = new HashMap();
        this.A03 = 0L;
        this.A00 = 0;
        this.A07 = true;
        this.A0D = c0896Xc;
        this.A0C = view;
        if (this.A0C.getId() == -1) {
            LL.A0K(this.A0C);
        }
        this.A0A = i;
        this.A0E = weakReference;
        this.A0F = z;
        if (i2 < 0) {
            if (BuildConfigApi.isDebug()) {
                Log.w(A0I, A0H(211, 29, 20));
            }
            i2 = 0;
        }
        this.A09 = i2;
    }

    public QA(View view, int i, WeakReference<Q9> weakReference, C0896Xc c0896Xc) {
        this(view, i, 0, false, weakReference, c0896Xc);
    }

    public QA(View view, int i, boolean z, WeakReference<Q9> weakReference, C0896Xc c0896Xc) {
        this(view, i, 0, z, weakReference, c0896Xc);
    }

    @VisibleForTesting
    public static float A00(View view) {
        float alpha = view.getAlpha();
        while (view.getParent() instanceof ViewGroup) {
            view = (View) view.getParent();
            float alpha2 = view.getAlpha();
            if (alpha2 < 0.0f) {
                alpha2 = 0.0f;
            }
            if (alpha2 > 1.0f) {
                alpha2 = 1.0f;
            }
            alpha *= alpha2;
        }
        return alpha;
    }

    @VisibleForTesting
    public static int A01(int i, View view) {
        int width = view.getWidth() * view.getHeight();
        float onePixelPercentage = width > 0 ? 100.0f / width : 100.0f;
        int viewArea = (int) Math.max(i, Math.ceil(onePixelPercentage));
        return viewArea;
    }

    public static /* synthetic */ int A05(QA qa) {
        int i = qa.A00;
        qa.A00 = i + 1;
        return i;
    }

    public static int A09(int[] iArr, int i) {
        int i2 = 0;
        int length = iArr.length;
        while (i2 < length) {
            int low = length - i2;
            int i3 = (low / 2) + i2;
            int low2 = iArr[i3];
            if (low2 == i) {
                return i3;
            }
            int i4 = iArr[i3];
            String[] strArr = A0H;
            String str = strArr[2];
            String str2 = strArr[7];
            int high = str.length();
            int low3 = str2.length();
            if (high == low3) {
                throw new RuntimeException();
            }
            A0H[0] = "QqEyOv5K4c2a7TamOIPTrCyFewVDGSxi";
            if (i4 > i) {
                length = i3;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public static Vector<Rect> A0K(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!(view.getParent() instanceof ViewGroup)) {
            return vector;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
            View childAt = viewGroup.getChildAt(iIndexOfChild);
            boolean z = !(childAt instanceof C0685Ov);
            int childIndex = ((childAt instanceof S1) && QC.A00(childAt)) ? 0 : 1;
            if (z && childIndex != 0) {
                Vector<Rect> rectVector = A0L(childAt);
                vector.addAll(rectVector);
            }
        }
        Vector<Rect> rectVector2 = A0K(viewGroup);
        vector.addAll(rectVector2);
        return vector;
    }

    public static Vector<Rect> A0L(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!view.isShown() || (Build.VERSION.SDK_INT >= 11 && view.getAlpha() <= 0.0f)) {
            return vector;
        }
        boolean isTransparentToolbar = view.getClass().getName().equals(A0H(245, 50, 38)) && view.getBackground() != null && (view.getBackground() instanceof GradientDrawable);
        if ((view instanceof ViewGroup) && (QC.A00(view) || isTransparentToolbar)) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Vector<Rect> visibleRectInView = A0L(viewGroup.getChildAt(i));
                vector.addAll(visibleRectInView);
            }
            return vector;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            vector.add(rect);
        }
        return vector;
    }

    public static void A0N(View view, boolean z, String str) {
        if (BuildConfigApi.isDebug()) {
            StringBuilder sb = new StringBuilder();
            sb.append(A0H(240, 5, 110));
            sb.append(view);
            sb.append(A0H(9, 4, 108));
            sb.append(z ? A0H(579, 8, 81) : A0H(565, 12, 121));
            sb.append(A0H(13, 14, 76));
            sb.append(str);
            sb.toString();
        }
    }

    public final synchronized Map<String, String> A0S() {
        HashMap map;
        map = new HashMap();
        map.put(A0H(589, 3, 84), String.valueOf(this.A05.A01()));
        map.put(A0H(587, 2, 97), String.valueOf(this.A05.A00()));
        map.put(A0H(577, 2, 123), new JSONObject(this.A06).toString());
        map.put(A0H(592, 2, 68), LC.A05(this.A03));
        Map<String, String> viewabilityData = this.A05.A03();
        map.putAll(viewabilityData);
        return map;
    }

    public final synchronized void A0T() {
        this.A05 = new QB(C0Q.A0M);
    }

    public final synchronized void A0U() {
        if (this.A04 != null) {
            A0V();
        }
        if (this.A07) {
            this.A0D.A0E().A36();
        }
        this.A04 = new C4Y(this, this.A0D);
        this.A0B.postDelayed(this.A04, this.A01);
        this.A08 = false;
        this.A00 = 0;
        this.A05 = new QB(C0Q.A0M);
        this.A06 = new HashMap();
    }

    public final synchronized void A0V() {
        if (this.A07) {
            this.A0D.A0E().A37();
        }
        this.A0B.removeCallbacks(this.A04);
        this.A04 = null;
        this.A08 = true;
        this.A00 = 0;
    }

    public final void A0W(int i) {
        this.A01 = i;
    }

    public final void A0X(int i) {
        if (BuildConfigApi.isDebug() && !this.A0F) {
            Log.w(A0I, A0H(92, 64, 14));
        }
        this.A02 = i;
    }

    public final void A0Y(boolean z) {
        this.A07 = z;
    }

    public final synchronized boolean A0Z() {
        return this.A08;
    }
}
