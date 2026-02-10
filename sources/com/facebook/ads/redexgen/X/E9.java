package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.PointerIconCompat;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: assets/audience_network.dex */
public class E9 extends ViewGroup implements Yt {
    public static byte[] A18;
    public static String[] A19 = {"EzQ8zede2M", "Jhjgeach8ubRdn89CHbftPIFCkhy8Cmz", "AI0RoC", "LwFgY3t3Qwi2PJUU36Pvm2", "gOCwMU1oDfpLVyXTNaTi7eQdHjis00sx", "GZYggCcl1OWg4VOzBYKk2kBvqjxmktta", "Te26Sy6xLG0KtVPzJaOHws0Kts3F9NRb", "K773CdyIAwEU"};
    public static final Interpolator A1A;
    public static final boolean A1B;
    public static final boolean A1C;
    public static final boolean A1D;
    public static final boolean A1E;
    public static final boolean A1F;
    public static final boolean A1G;
    public static final int[] A1H;
    public static final int[] A1I;
    public static final Class<?>[] A1J;
    public C0926Yg A00;
    public C01833x A01;
    public C0925Yf A02;
    public C4A A03;
    public C4N A04;
    public C4V A05;

    @VisibleForTesting
    public C4Z A06;
    public InterfaceC01934i A07;
    public RunnableC02014q A08;
    public YR A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    @VisibleForTesting
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public float A0L;
    public float A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public VelocityTracker A0Y;
    public EdgeEffect A0Z;
    public EdgeEffect A0a;
    public EdgeEffect A0b;
    public EdgeEffect A0c;
    public C01572w A0d;
    public C4Q A0e;
    public C4T A0f;
    public AbstractC01884c A0g;
    public InterfaceC01894d A0h;
    public AbstractC01904e A0i;
    public RecyclerView$SavedState A0j;
    public Runnable A0k;
    public List<RecyclerView.OnChildAttachStateChangeListener> A0l;
    public List<AbstractC01904e> A0m;
    public boolean A0n;
    public boolean A0o;
    public final Rect A0p;
    public final RectF A0q;
    public final C01924h A0r;
    public final C01994o A0s;
    public final C02104z A0t;
    public final Runnable A0u;
    public final ArrayList<C4W> A0v;

    @VisibleForTesting
    public final List<AbstractC02024r> A0w;
    public final int A0x;
    public final int A0y;
    public final Rect A0z;
    public final AccessibilityManager A10;
    public final YU A11;
    public final InterfaceC02094y A12;
    public final ArrayList<InterfaceC01894d> A13;
    public final int[] A14;
    public final int[] A15;
    public final int[] A16;
    public final int[] A17;

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A18, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0N() {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A0N():void");
    }

    public static void A0W() {
        A18 = new byte[]{-74, -74, -96, -74, -20, -1, -5, 13, -74, -34, 5, 2, -6, -5, 8, -74, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READY, -100, -33, Ev3Constants.Opcode.MAILBOX_CLOSE, -22, -22, -21, -16, -100, -34, -31, -100, -30, -21, -15, -22, -32, -100, -34, -15, -16, -100, -27, -16, -100, -27, -17, -100, -22, -31, -33, -31, -17, -17, Ev3Constants.Opcode.MAILBOX_CLOSE, -18, -11, -100, -30, -21, -18, -100, Ev3Constants.Opcode.MEMORY_WRITE, -57, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MEMORY_WRITE, -65, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MEMORY_WRITE, -65, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEDATA, -65, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MEMORY_WRITE, -65, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -57, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_TEST, -104, -12, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LTF, -12, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT8, -12, Ev3Constants.Opcode.MOVE16_16, -12, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_GT8, -12, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_8, -12, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_32, -12, Ev3Constants.Opcode.OUTPUT_STOP, -15, -14, -9, Ev3Constants.Opcode.OUTPUT_STOP, -23, -14, -8, -15, -25, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, -57, -20, -25, Ev3Constants.Opcode.OUTPUT_STOP, -28, -15, -4, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.COM_READY, -14, -9, -20, -14, -15, Ev3Constants.Opcode.READ8, -7, -24, -15, -9, -10, Ev3Constants.Opcode.OUTPUT_STOP, -22, -24, -9, Ev3Constants.Opcode.OUTPUT_STOP, -10, -18, -20, -13, -13, -24, -25, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, -57, 8, 11, 8, 23, 27, 12, 25, -31, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -103, Ev3Constants.Opcode.READ8, -68, 8, -3, 21, 11, 17, 16, Ev3Constants.Opcode.COM_REMOVE, 9, -18, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, -18, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_TRUE, -18, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE8_F, -67, Ev3Constants.Opcode.MAILBOX_TEST, -26, -26, -33, -34, -102, -20, -33, -25, -23, -16, -33, -66, -33, -18, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -33, -34, Ev3Constants.Opcode.COM_READY, -29, -33, -15, -102, -15, -29, -18, -30, -102, Ev3Constants.Opcode.MAILBOX_TEST, -102, -16, -29, -33, -15, -102, -15, -30, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -102, -29, -19, -102, -24, -23, -18, -102, -32, -26, Ev3Constants.Opcode.MAILBOX_TEST, -31, -31, -33, -34, -102, Ev3Constants.Opcode.MAILBOX_TEST, -19, -102, -18, -25, -22, -102, -34, -33, -18, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -33, -34, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, -32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MATH, -32, Ev3Constants.Opcode.COM_READY, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, -101, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READY, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, -32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, -31, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -33, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READDATA, -30, -33, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, -32, -30, -33, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, -26, Ev3Constants.Opcode.MAILBOX_READY, -30, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE32, -32, -32, Ev3Constants.Opcode.MATH, -28, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -26, Ev3Constants.Opcode.MAILBOX_READY, -30, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -65, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, -26, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, -28, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, -31, Ev3Constants.Opcode.WRITE32, -101, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.MAILBOX_TEST, -26, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -32, -31, -33, -30, Ev3Constants.Opcode.COM_READY, -31, -30, -33, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, -65, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, -26, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, -28, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READY, -33, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_CLOSE, -31, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, -31, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_TEST, -31, -32, Ev3Constants.Opcode.MATH, -32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, -30, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY, -32, -31, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MATH, -31, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -27, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_GET, -33, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, -101, Ev3Constants.Opcode.READ16, -25, -12, -12, -11, -6, Ev3Constants.Opcode.OUTPUT_START, -23, -25, -14, -14, Ev3Constants.Opcode.OUTPUT_START, -6, -18, -17, -7, Ev3Constants.Opcode.OUTPUT_START, -13, -21, -6, -18, -11, -22, Ev3Constants.Opcode.OUTPUT_START, -3, -18, -17, -14, -21, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_OPEN, -21, -23, -1, -23, -14, -21, -8, Ev3Constants.Opcode.MAILBOX_READY, -17, -21, -3, Ev3Constants.Opcode.OUTPUT_START, -17, -7, Ev3Constants.Opcode.OUTPUT_START, -23, -11, -13, -10, -5, -6, -17, -12, -19, Ev3Constants.Opcode.OUTPUT_START, -25, Ev3Constants.Opcode.OUTPUT_START, -14, -25, -1, -11, -5, -6, Ev3Constants.Opcode.OUTPUT_START, -11, -8, Ev3Constants.Opcode.OUTPUT_START, -7, -23, -8, -11, -14, -14, -17, -12, -19, -28, 2, 15, 15, 16, 21, Ev3Constants.Opcode.ARRAY, 7, 13, 10, 15, 8, Ev3Constants.Opcode.ARRAY, 24, 10, 21, 9, 16, 22, 21, Ev3Constants.Opcode.ARRAY, 2, Ev3Constants.Opcode.ARRAY, -19, 2, 26, 16, 22, 21, -18, 2, 15, 2, 8, 6, 19, Ev3Constants.Opcode.ARRAY, 20, 6, 21, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY, -28, 2, 13, 13, Ev3Constants.Opcode.ARRAY, 20, 6, 21, -19, 2, 26, 16, 22, 21, -18, 2, 15, 2, 8, 6, 19, Ev3Constants.Opcode.ARRAY, 24, 10, 21, 9, Ev3Constants.Opcode.ARRAY, 2, Ev3Constants.Opcode.ARRAY, 15, 16, 15, Ev3Constants.Opcode.WRITE32, 15, 22, 13, 13, Ev3Constants.Opcode.ARRAY, 2, 19, 8, 22, 14, 6, 15, 21, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_CLOSE, -5, 8, 8, 9, 14, -70, 13, -3, 12, 9, 6, 6, -70, 14, 9, -70, 10, 9, 13, 3, 14, 3, 9, 8, -70, -5, -70, -26, -5, 19, 9, 15, 14, -25, -5, 8, -5, 1, -1, 12, -70, 13, -1, 14, Ev3Constants.Opcode.READ8, -70, Ev3Constants.Opcode.MAILBOX_CLOSE, -5, 6, 6, -70, 13, -1, 14, -26, -5, 19, 9, 15, 14, -25, -5, 8, -5, 1, -1, 12, -70, 17, 3, 14, 2, -70, -5, -70, 8, 9, 8, -57, 8, 15, 6, 6, -70, -5, 12, 1, 15, 7, -1, 8, 14, Ev3Constants.Opcode.READ8, -33, -3, 10, 10, 11, 16, -68, 15, -1, 14, 11, 8, 8, -68, 19, 5, 16, 4, 11, 17, 16, -68, -3, -68, -24, -3, 21, 11, 17, 16, -23, -3, 10, -3, 3, 1, 14, -68, 15, 1, 16, Ev3Constants.Opcode.READ32, -68, -33, -3, 8, 8, -68, 15, 1, 16, -24, -3, 21, 11, 17, 16, -23, -3, 10, -3, 3, 1, 14, -68, 19, 5, 16, 4, -68, -3, -68, 10, 11, 10, Ev3Constants.Opcode.READ16, 10, 17, 8, 8, -68, -3, 14, 3, 17, 9, 1, 10, 16, Ev3Constants.Opcode.READ32, -29, 1, 14, 14, 15, 20, Ev3Constants.Opcode.FILE, 19, 13, 15, 15, 20, 8, Ev3Constants.Opcode.FILE, 19, 3, 18, 15, 12, 12, Ev3Constants.Opcode.FILE, 23, 9, 20, 8, 15, 21, 20, Ev3Constants.Opcode.FILE, 1, Ev3Constants.Opcode.FILE, -20, 1, 25, 15, 21, 20, -19, 1, 14, 1, 7, 5, 18, Ev3Constants.Opcode.FILE, 19, 5, 20, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.FILE, -29, 1, 12, 12, Ev3Constants.Opcode.FILE, 19, 5, 20, -20, 1, 25, 15, 21, 20, -19, 1, 14, 1, 7, 5, 18, Ev3Constants.Opcode.FILE, 23, 9, 20, 8, 
        Ev3Constants.Opcode.FILE, 1, Ev3Constants.Opcode.FILE, 14, 15, 14, Ev3Constants.Opcode.WRITE16, 14, 21, 12, 12, Ev3Constants.Opcode.FILE, 1, 18, 7, 21, 13, 5, 14, 20, Ev3Constants.Opcode.WRITE32, -18, 25, Ev3Constants.Opcode.READ32, 24, 25, 30, Ev3Constants.Opcode.READ32, 29, 15, 30, -10, 11, 35, 25, 31, 30, -16, 28, 25, Ev3Constants.Opcode.AND8, 15, 24, Ev3Constants.Opcode.READ32, 19, 24, Ev3Constants.Opcode.READ32, 22, 11, 35, 25, 31, 30, Ev3Constants.Opcode.READ32, 25, 28, Ev3Constants.Opcode.READ32, 29, 13, 28, 25, 22, 22, Ev3Constants.Opcode.WRITE8, -7, -7, -10, -7, Ev3Constants.Opcode.OUTPUT_POLARITY, -9, -7, -10, -22, -20, -6, -6, -16, -11, -18, Ev3Constants.Opcode.OUTPUT_POLARITY, -6, -22, -7, -10, -13, -13, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_POLARITY, -9, -10, -16, -11, -5, -20, -7, Ev3Constants.Opcode.OUTPUT_POLARITY, -16, -11, -21, -20, -1, Ev3Constants.Opcode.OUTPUT_POLARITY, -19, -10, -7, Ev3Constants.Opcode.OUTPUT_POLARITY, -16, -21, Ev3Constants.Opcode.OUTPUT_POLARITY, -7, 14, Ev3Constants.Opcode.AND32, 28, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, -6, 14, 27, 14, 20, 18, 31, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READF, -20, -99, -34, -31, -34, -19, -15, -30, -17, -99, -34, -15, -15, -34, -32, -27, -30, -31, -72, -99, -16, -24, -26, -19, -19, -26, -21, -28, -99, -23, -34, -10, -20, -14, -15, Ev3Constants.Opcode.WRITE8, -19, -98, -22, -33, -9, -19, -13, -14, -98, -21, -33, -20, -33, -27, -29, -16, -98, -33, -14, -14, -33, -31, -26, -29, -30, -71, -98, -15, -23, -25, -18, -18, -25, -20, -27, -98, -22, -33, -9, -19, -13, -14, -1, Ev3Constants.Opcode.OR16, 30, 17, 27, 20, 28, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.AND32, 23, 24, 27, 20, Ev3Constants.Opcode.WRITEF, 28, 16, 35, 18, 23, 24, 29, 22, Ev3Constants.Opcode.WRITEF, 18, 23, 16, 29, 22, 20, 19, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.AND16, 24, 20, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.WRITEF, 23, 30, 27, 19, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.AND32, 24, 35, 23, Ev3Constants.Opcode.WRITEF, 35, 23, 20, Ev3Constants.Opcode.WRITEF, 29, 20, Ev3Constants.Opcode.AND32, 30, 29, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITEF, 3, 23, 20, Ev3Constants.Opcode.WRITEF, 31, Ev3Constants.Opcode.OR16, 20, Ev3Constants.Opcode.MAILBOX_READY, 27, 16, Ev3Constants.Opcode.XOR8, 30, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.WRITEF, 24, 29, 21, 30, Ev3Constants.Opcode.OR16, 28, 16, 35, 24, 30, 29, Ev3Constants.Opcode.WRITEF, 21, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.WRITEF, 35, 23, 20, Ev3Constants.Opcode.WRITEF, 18, 23, 16, 29, 22, 20, Ev3Constants.Opcode.WRITEF, 23, 30, 27, 19, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.WRITEF, 5, 9, Ev3Constants.Opcode.COM_GET, -7, Ev3Constants.Opcode.XOR8, 31, 31, -4, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, 20, 31, 28, 23, 20, 39, 24, -3, 1, Ev3Constants.Opcode.READF, -6, 25, -9, 12, Ev3Constants.Opcode.AND8, 26, 32, 31, -7, -3, -57, -9, 8, 25, 27, 16, 8, 19, -16, 21, 29, 8, 19, 16, 11, 8, 27, 12, -14, -10, Ev3Constants.Opcode.FILE, -13, 3, 18, 15, 12, 12, -10, 9, 7, 29, 7, 16, 9, 22, -6, 13, 9, 27, 1, 20, 18, Ev3Constants.Opcode.XOR8, 18, 27, 20, Ev3Constants.Opcode.OR16, 5, 24, 20, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.WRITEF, 19, 30, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.WRITEF, 29, 30, 35, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, 31, 31, 30, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OR32, 18, Ev3Constants.Opcode.OR16, 30, 27, 27, 24, 29, 22, Ev3Constants.Opcode.WRITEF, 35, 30, Ev3Constants.Opcode.WRITEF, 16, 29, Ev3Constants.Opcode.WRITEF, 16, 17, Ev3Constants.Opcode.OR32, 30, 27, Ev3Constants.Opcode.AND8, 35, 20, Ev3Constants.Opcode.WRITEF, 31, 30, Ev3Constants.Opcode.OR32, 24, 35, 24, 30, 29, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITEF, 4, Ev3Constants.Opcode.OR32, 20, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OR32, 18, Ev3Constants.Opcode.OR16, 30, 27, 27, 3, 30, -1, 30, Ev3Constants.Opcode.OR32, 24, 35, 24, 30, 29, Ev3Constants.Opcode.WRITEF, 24, 29, Ev3Constants.Opcode.OR32, 35, 20, 16, 19, -72, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, -33, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, -68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITE32, -57, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -57, -33, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -57, Ev3Constants.Opcode.COM_SET, -57, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, 29, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_8, -23, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, -23, 31, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR, 17, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL32, -23, 18, 13, -9, -23, 29, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_16, -23, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, -23, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, -23, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, -23, 10, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, -23, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, -23, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, -23, 21, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, -23, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, -23, 31, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR, -23, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, -9, Ev3Constants.Opcode.COM_GET, -23, 31, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR, 17, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, -23, -6, 3, -10, 25, 17, Ev3Constants.Opcode.ARRAY_WRITE, 6, 11, 8, 8, 7, 20, 7, 16, 22, Ev3Constants.Opcode.ARRAY_WRITE, -8, 11, 7, 25, -22, 17, 14, 6, 7, 20, 21, Ev3Constants.Opcode.ARRAY_WRITE, 10, 3, 24, 7, Ev3Constants.Opcode.ARRAY_WRITE, 22, 10, 7, Ev3Constants.Opcode.ARRAY_WRITE, 21, 3, 15, 7, Ev3Constants.Opcode.ARRAY_WRITE, 21, 22, 3, 4, 14, 7, Ev3Constants.Opcode.ARRAY_WRITE, -21, -26, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, -11, 22, 3, 4, 14, 7, Ev3Constants.Opcode.ARRAY_WRITE, -21, -26, 21, Ev3Constants.Opcode.ARRAY_WRITE, 11, 16, Ev3Constants.Opcode.ARRAY_WRITE, 27, 17, 23, 20, Ev3Constants.Opcode.ARRAY_WRITE, 3, 6, 3, 18, 22, 7, 20, Ev3Constants.Opcode.ARRAY_WRITE, -17, -9, -11, -10, Ev3Constants.Opcode.ARRAY_WRITE, -28, -25, Ev3Constants.Opcode.ARRAY_WRITE, 23, 16, 11, 19, 23, 7, Ev3Constants.Opcode.ARRAY_WRITE, 3, 16, 6, Ev3Constants.Opcode.ARRAY_WRITE, -11, -22, -15, -9, -18, -26, Ev3Constants.Opcode.ARRAY_WRITE, -16, -15, -10, Ev3Constants.Opcode.ARRAY_WRITE, 5, 10, 3, 16, 9, 7, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY_WRITE, -8, 11, 7, 25, -22, 17, 14, 6, 7, 20, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_READY, -29, -10, -14, 4, Ev3Constants.Opcode.OUTPUT_TIME_POWER, 7, 9, 9, 11, 25, 25, 15, 8, 15, 18, 15, 26, 31, 31, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 32, 30, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MAILBOX_TEST, 29, 32, Ev3Constants.Opcode.MAILBOX_TEST, 28, 29, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, 32, -23, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.RL16, 32, 30, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, 32, 31, -11, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, -67, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE8, -34, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, -69, Ev3Constants.Opcode.COM_REMOVE, -66, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, -34, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE16, -65, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, -32, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, -32, -30, Ev3Constants.Opcode.COM_SET, -29, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, -31, -34, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.ARRAY_READ, -34, -28, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MAILBOX_TEST, -34, -33, -105, -104, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READY, -31, Ev3Constants.Opcode.COM_REMOVE, -28, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_WRITEDATA, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -29, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.TIMER_READ_US};
    }

    static {
        A0W();
        A1I = new int[]{R.attr.nestedScrollingEnabled};
        A1H = new int[]{R.attr.clipToPadding};
        A1C = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        A1B = Build.VERSION.SDK_INT >= 23;
        A1D = Build.VERSION.SDK_INT >= 16;
        A1E = Build.VERSION.SDK_INT >= 21;
        A1F = Build.VERSION.SDK_INT <= 15;
        A1G = Build.VERSION.SDK_INT <= 15;
        A1J = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        A1A = new Interpolator() { // from class: com.facebook.ads.redexgen.X.4M
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public E9(Context context) {
        this(context, null);
    }

    public E9(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public E9(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A11 = new YU(this);
        this.A0r = new C01924h(this);
        this.A0t = new C02104z();
        this.A0u = new Runnable() { // from class: com.facebook.ads.redexgen.X.4K
            @Override // java.lang.Runnable
            public final void run() {
                if (!this.A00.A0D || this.A00.isLayoutRequested()) {
                    return;
                }
                if (!this.A00.A0F) {
                    this.A00.requestLayout();
                } else if (this.A00.A0I) {
                    this.A00.A0J = true;
                } else {
                    this.A00.A1J();
                }
            }
        };
        this.A0p = new Rect();
        this.A0z = new Rect();
        this.A0q = new RectF();
        this.A0v = new ArrayList<>();
        this.A13 = new ArrayList<>();
        this.A0O = 0;
        this.A0C = false;
        this.A0U = 0;
        this.A0N = 0;
        this.A05 = new EC();
        this.A0W = 0;
        this.A0V = -1;
        this.A0L = Float.MIN_VALUE;
        this.A0M = Float.MIN_VALUE;
        this.A0o = true;
        this.A08 = new RunnableC02014q(this);
        this.A02 = A1E ? new C0925Yf() : null;
        this.A0s = new C01994o();
        this.A0G = false;
        this.A0H = false;
        this.A0f = new YX(this);
        this.A0K = false;
        this.A14 = new int[2];
        this.A17 = new int[2];
        this.A16 = new int[2];
        this.A15 = new int[2];
        this.A0w = new ArrayList();
        this.A0k = new Runnable() { // from class: com.facebook.ads.redexgen.X.4L
            @Override // java.lang.Runnable
            public final void run() {
                if (this.A00.A05 != null) {
                    this.A00.A05.A0J();
                }
                this.A00.A0K = false;
            }
        };
        this.A12 = new C0920Ya(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A1H, i, 0);
            this.A0B = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.A0B = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A0X = viewConfiguration.getScaledTouchSlop();
        this.A0L = C3F.A00(viewConfiguration, context);
        this.A0M = C3F.A01(viewConfiguration, context);
        this.A0y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A0x = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.A05.A0B(this.A0f);
        A0e();
        A0O();
        if (C3E.A00(this) == 0) {
            C3E.A09(this, 1);
        }
        this.A10 = (AccessibilityManager) getContext().getSystemService(A0I(1831, 13, 81));
        setAccessibilityDelegateCompat(new YR(this));
        setDescendantFocusability(262144);
        setNestedScrollingEnabled(true);
    }

    private int A0B(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            int id2 = view.getId();
            if (id2 != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private final long A0C(AbstractC02024r abstractC02024r) {
        return this.A04.A0A() ? abstractC02024r.A0K() : abstractC02024r.A03;
    }

    @Nullable
    private View A0D() {
        AbstractC02024r abstractC02024rA1F;
        int i = this.A0s.A01 != -1 ? this.A0s.A01 : 0;
        int iA03 = this.A0s.A03();
        for (int i2 = i; i2 < iA03; i2++) {
            AbstractC02024r abstractC02024rA1F2 = A1F(i2);
            if (abstractC02024rA1F2 == null) {
                break;
            }
            if (abstractC02024rA1F2.A0H.hasFocusable()) {
                return abstractC02024rA1F2.A0H;
            }
        }
        int startFocusSearchIndex = Math.min(iA03, i);
        for (int limit = startFocusSearchIndex - 1; limit >= 0 && (abstractC02024rA1F = A1F(limit)) != null; limit--) {
            if (abstractC02024rA1F.A0H.hasFocusable()) {
                return abstractC02024rA1F.A0H;
            }
        }
        return null;
    }

    private final AbstractC02024r A0E(long j) {
        C4N c4n = this.A04;
        if (c4n == null || !c4n.A0A()) {
            return null;
        }
        int iA06 = this.A01.A06();
        AbstractC02024r abstractC02024r = null;
        for (int i = 0; i < iA06; i++) {
            AbstractC02024r holder = A0F(this.A01.A0A(i));
            if (holder != null && !holder.A0c()) {
                long jA0K = holder.A0K();
                String[] strArr = A19;
                String str = strArr[3];
                String str2 = strArr[0];
                int length = str.length();
                int childCount = str2.length();
                if (length == childCount) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A19;
                strArr2[2] = "zZZE93";
                strArr2[7] = "VhF552wVYFMR";
                if (jA0K != j) {
                    continue;
                } else if (this.A01.A0K(holder.A0H)) {
                    abstractC02024r = holder;
                } else {
                    return holder;
                }
            }
        }
        return abstractC02024r;
    }

    public static AbstractC02024r A0F(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (A19[1].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[6] = "BAOGG7B6SgQWpjs0haC4kmkQlPV7A4k9";
        strArr[4] = "PAhaNRNZ3VZ1U75Bha3wwWQKZTmx8jYI";
        return ((C01864a) layoutParams).A00;
    }

    @Nullable
    private final AbstractC02024r A0G(View view) {
        View itemView = A1E(view);
        if (itemView == null) {
            return null;
        }
        return A1H(itemView);
    }

    @Nullable
    public static E9 A0H(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        boolean z = view instanceof E9;
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        A19[1] = "St3OXKQiThZ0lO5vTnfaG6NXMltPJG5W";
        if (z) {
            return (E9) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int count = viewGroup.getChildCount();
        for (int i = 0; i < count; i++) {
            E9 e9A0H = A0H(viewGroup.getChildAt(i));
            if (e9A0H != null) {
                return e9A0H;
            }
        }
        return null;
    }

    private void A0J() {
        A0T();
        setScrollState(0);
    }

    private void A0K() {
        int i = this.A0P;
        this.A0P = 0;
        if (i != 0) {
            boolean zA1t = A1t();
            String[] strArr = A19;
            String str = strArr[2];
            String str2 = strArr[7];
            int length = str.length();
            int flags = str2.length();
            if (length == flags) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[3] = "eU2cwXbbXfV7oR8qPBCYPw";
            strArr2[0] = "cj1lHsGs8Y";
            if (zA1t) {
                AccessibilityEvent event = AccessibilityEvent.obtain();
                event.setEventType(2048);
                C3X.A01(event, i);
                sendAccessibilityEventUnchecked(event);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x019b A[PHI: r7
      0x019b: PHI (r7v1 com.facebook.ads.redexgen.X.4r) = (r7v0 com.facebook.ads.redexgen.X.4r), (r7v2 com.facebook.ads.redexgen.X.4r) binds: [B:53:0x0198, B:50:0x0180] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0L() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A0L():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0M() {
        /*
            r6 = this;
            r6.A1K()
            r6.A1L()
            com.facebook.ads.redexgen.X.4o r1 = r6.A0s
            r0 = 6
            r1.A04(r0)
            com.facebook.ads.redexgen.X.Yg r0 = r6.A00
            r0.A0G()
            com.facebook.ads.redexgen.X.4o r1 = r6.A0s
            com.facebook.ads.redexgen.X.4N r0 = r6.A04
            int r0 = r0.A0D()
            r1.A03 = r0
            com.facebook.ads.redexgen.X.4o r2 = r6.A0s
            r4 = 0
            r2.A00 = r4
            r2.A09 = r4
            com.facebook.ads.redexgen.X.4Z r1 = r6.A06
            com.facebook.ads.redexgen.X.4h r0 = r6.A0r
            r1.A1y(r0, r2)
            com.facebook.ads.redexgen.X.4o r3 = r6.A0s
            r3.A0D = r4
            r0 = 0
            r6.A0j = r0
            boolean r0 = r3.A0C
            if (r0 == 0) goto L72
            com.facebook.ads.redexgen.X.4V r5 = r6.A05
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 3
            r1 = r2[r0]
            r0 = 0
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L85
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "QyMu0uKDVMcIUQ2WaaKkjpUJvINNzfF4"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "jnZHkwnP1Z9tC9uQsacmbdRp3FaoK01F"
            r0 = 4
            r2[r0] = r1
            if (r5 == 0) goto L72
            r0 = 1
        L57:
            r3.A0C = r0
            com.facebook.ads.redexgen.X.4o r3 = r6.A0s
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 1
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 32
            if (r1 == r0) goto L74
            r0 = 4
            r3.A04 = r0
            r6.A1M()
            r6.A1s(r4)
            return
        L72:
            r0 = 0
            goto L57
        L74:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "3IsVIAoReRfPbfS1EeUcjIwVgXkj1JVv"
            r0 = 1
            r2[r0] = r1
            r0 = 4
            r3.A04 = r0
            r6.A1M()
            r6.A1s(r4)
            return
        L85:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A0M():void");
    }

    private void A0O() {
        this.A01 = new C01833x(new YZ(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0P() {
        /*
            r7 = this;
            boolean r0 = r7.A0C
            if (r0 == 0) goto Le
            com.facebook.ads.redexgen.X.Yg r0 = r7.A00
            r0.A0I()
            com.facebook.ads.redexgen.X.4Z r0 = r7.A06
            r0.A1M(r7)
        Le:
            boolean r0 = r7.A0z()
            if (r0 == 0) goto L51
            com.facebook.ads.redexgen.X.Yg r0 = r7.A00
            r0.A0H()
        L19:
            boolean r0 = r7.A0G
            r3 = 0
            if (r0 != 0) goto L22
            boolean r0 = r7.A0H
            if (r0 == 0) goto L4f
        L22:
            r6 = 1
        L23:
            com.facebook.ads.redexgen.X.4o r4 = r7.A0s
            boolean r0 = r7.A0D
            if (r0 == 0) goto L6f
            com.facebook.ads.redexgen.X.4V r0 = r7.A05
            if (r0 == 0) goto L6f
            boolean r0 = r7.A0C
            if (r0 != 0) goto L39
            if (r6 != 0) goto L39
            com.facebook.ads.redexgen.X.4Z r0 = r7.A06
            boolean r0 = r0.A09
            if (r0 == 0) goto L6f
        L39:
            boolean r5 = r7.A0C
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 5
            r1 = r1[r0]
            r0 = 2
            char r1 = r1.charAt(r0)
            r0 = 89
            if (r1 == r0) goto L57
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4f:
            r6 = 0
            goto L23
        L51:
            com.facebook.ads.redexgen.X.Yg r0 = r7.A00
            r0.A0G()
            goto L19
        L57:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "q3lLGfTGOOnJqHZydaTklLew08TAvgTY"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "cayAc0YyiA2wrQyaXaOul4VyYlz5tKdZ"
            r0 = 4
            r2[r0] = r1
            if (r5 == 0) goto L6d
            com.facebook.ads.redexgen.X.4N r0 = r7.A04
            boolean r0 = r0.A0A()
            if (r0 == 0) goto L6f
        L6d:
            r0 = 1
            goto L70
        L6f:
            r0 = 0
        L70:
            r4.A0C = r0
            com.facebook.ads.redexgen.X.4o r1 = r7.A0s
            boolean r0 = r1.A0C
            if (r0 == 0) goto L85
            if (r6 == 0) goto L85
            boolean r0 = r7.A0C
            if (r0 != 0) goto L85
            boolean r0 = r7.A0z()
            if (r0 == 0) goto L85
            r3 = 1
        L85:
            r1.A0B = r3
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 1
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 32
            if (r1 == r0) goto La1
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "gWU7AH"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "O2IXTNL1mXfE"
            r0 = 7
            r2[r0] = r1
            return
        La1:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "vAY5NMbknnGVxibfJ54Fdf4KbFDo9MxQ"
            r0 = 5
            r2[r0] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A0P():void");
    }

    private void A0Q() {
        View viewToFocus;
        if (this.A0o && this.A04 != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() == 131072 && isFocused()) {
                return;
            }
            boolean zIsFocused = isFocused();
            if (A19[5].charAt(2) != 'Y') {
                throw new RuntimeException();
            }
            A19[5] = "GSYhD7ljhsNq0QcPBhSV8ATJlhol3xt1";
            if (!zIsFocused) {
                View focusedChild = getFocusedChild();
                if (A1G && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                    if (this.A01.A05() == 0) {
                        requestFocus();
                        return;
                    }
                } else if (!this.A01.A0K(focusedChild)) {
                    return;
                }
            }
            AbstractC02024r abstractC02024rA0E = null;
            if (this.A0s.A08 != -1 && this.A04.A0A()) {
                abstractC02024rA0E = A0E(this.A0s.A08);
            }
            View viewA0D = null;
            if (abstractC02024rA0E == null || this.A01.A0K(abstractC02024rA0E.A0H) || !abstractC02024rA0E.A0H.hasFocusable()) {
                if (this.A01.A05() > 0) {
                    viewA0D = A0D();
                }
            } else {
                viewA0D = abstractC02024rA0E.A0H;
            }
            if (viewA0D != null) {
                if (this.A0s.A02 != -1 && (viewToFocus = viewA0D.findViewById(this.A0s.A02)) != null && viewToFocus.isFocusable()) {
                    viewA0D = viewToFocus;
                }
                viewA0D.requestFocus();
            }
        }
    }

    private void A0R() {
        boolean zIsFinished = false;
        EdgeEffect edgeEffect = this.A0a;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.A0a.isFinished();
        }
        EdgeEffect edgeEffect2 = this.A0c;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            boolean needsInvalidate = this.A0c.isFinished();
            zIsFinished |= needsInvalidate;
        }
        EdgeEffect edgeEffect3 = this.A0b;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            boolean needsInvalidate2 = this.A0b.isFinished();
            zIsFinished |= needsInvalidate2;
        }
        EdgeEffect edgeEffect4 = this.A0Z;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            boolean needsInvalidate3 = this.A0Z.isFinished();
            zIsFinished |= needsInvalidate3;
        }
        if (zIsFinished) {
            C3E.A07(this);
        }
    }

    private void A0S() {
        C01994o c01994o = this.A0s;
        c01994o.A08 = -1L;
        c01994o.A01 = -1;
        c01994o.A02 = -1;
    }

    private void A0T() {
        VelocityTracker velocityTracker = this.A0Y;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        A1Y(0);
        A0R();
    }

    private void A0U() {
        int iA0G;
        View focusedChild = null;
        if (this.A0o && hasFocus() && this.A04 != null) {
            focusedChild = getFocusedChild();
        }
        AbstractC02024r abstractC02024rA0G = focusedChild == null ? null : A0G(focusedChild);
        if (abstractC02024rA0G == null) {
            A0S();
            return;
        }
        this.A0s.A08 = this.A04.A0A() ? abstractC02024rA0G.A0K() : -1L;
        C01994o c01994o = this.A0s;
        if (this.A0C) {
            iA0G = -1;
        } else {
            iA0G = abstractC02024rA0G.A0c() ? abstractC02024rA0G.A01 : abstractC02024rA0G.A0G();
        }
        c01994o.A01 = iA0G;
        C01994o c01994o2 = this.A0s;
        View child = abstractC02024rA0G.A0H;
        c01994o2.A02 = A0B(child);
    }

    private void A0V() {
        this.A08.A08();
        C4Z c4z = this.A06;
        if (c4z != null) {
            c4z.A0x();
        }
    }

    private final void A0X() {
        int iA06 = this.A01.A06();
        for (int i = 0; i < iA06; i++) {
            C01833x c01833x = this.A01;
            String[] strArr = A19;
            String str = strArr[3];
            String str2 = strArr[0];
            int i2 = str.length();
            int childCount = str2.length();
            if (i2 == childCount) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[3] = "VFyFJGthyduvDNyVUqu48D";
            strArr2[0] = "uBjdUWzzez";
            AbstractC02024r abstractC02024rA0F = A0F(c01833x.A0A(i));
            if (!abstractC02024rA0F.A0h()) {
                abstractC02024rA0F.A0M();
            }
        }
        this.A0r.A0K();
    }

    private final void A0Y() {
        C4N c4n = this.A04;
        String strA0I = A0I(1370, 12, 79);
        if (c4n == null) {
            Log.e(strA0I, A0I(1123, 36, 40));
            return;
        }
        if (this.A06 == null) {
            Log.e(strA0I, A0I(1159, 43, 41));
            return;
        }
        C01994o c01994o = this.A0s;
        c01994o.A0A = false;
        if (c01994o.A04 == 1) {
            A0L();
            this.A06.A1O(this);
            A0M();
        } else if (this.A00.A0K() || this.A06.A0h() != getWidth() || this.A06.A0X() != getHeight()) {
            this.A06.A1O(this);
            A0M();
        } else {
            this.A06.A1O(this);
        }
        A0N();
    }

    private final void A0Z() {
        int state;
        for (int size = this.A0w.size() - 1; size >= 0; size--) {
            AbstractC02024r abstractC02024r = this.A0w.get(size);
            if (abstractC02024r.A0H.getParent() == this && !abstractC02024r.A0h() && (state = abstractC02024r.A02) != -1) {
                C3E.A09(abstractC02024r.A0H, state);
                abstractC02024r.A02 = -1;
            }
        }
        this.A0w.clear();
    }

    private final void A0a() {
        if (this.A0Z != null) {
            return;
        }
        this.A0Z = new EdgeEffect(getContext());
        if (this.A0B) {
            this.A0Z.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            this.A0Z.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    private final void A0b() {
        if (this.A0a != null) {
            return;
        }
        this.A0a = new EdgeEffect(getContext());
        if (this.A0B) {
            EdgeEffect edgeEffect = this.A0a;
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int measuredWidth = getMeasuredWidth() - getPaddingLeft();
            String[] strArr = A19;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[6] = "GMHrLIeJxdXYoHZyaa7kSwSfzExGbrBL";
            strArr2[4] = "0YT1HYXH3vPYSlLI8aOL6WZeFeHH6VHe";
            edgeEffect.setSize(measuredHeight, measuredWidth - getPaddingRight());
            return;
        }
        this.A0a.setSize(getMeasuredHeight(), getMeasuredWidth());
    }

    private final void A0c() {
        if (this.A0b != null) {
            return;
        }
        this.A0b = new EdgeEffect(getContext());
        if (this.A0B) {
            this.A0b.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            this.A0b.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    private final void A0d() {
        if (this.A0c != null) {
            return;
        }
        this.A0c = new EdgeEffect(getContext());
        if (this.A0B) {
            this.A0c.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            return;
        }
        EdgeEffect edgeEffect = this.A0c;
        int measuredWidth = getMeasuredWidth();
        if (A19[1].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[2] = "10JS50";
        strArr[7] = "NY78MD5eAiV9";
        edgeEffect.setSize(measuredWidth, getMeasuredHeight());
    }

    private final void A0e() {
        this.A00 = new C0926Yg(new YY(this));
    }

    private final void A0f() {
        this.A0Z = null;
        this.A0c = null;
        this.A0b = null;
        this.A0a = null;
    }

    private final void A0g() {
        int iA06 = this.A01.A06();
        for (int i = 0; i < iA06; i++) {
            ((C01864a) this.A01.A0A(i).getLayoutParams()).A01 = true;
        }
        this.A0r.A0M();
    }

    private final void A0h() {
        int iA06 = this.A01.A06();
        for (int i = 0; i < iA06; i++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A0A(i));
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0h()) {
                abstractC02024rA0F.A0T(6);
            }
        }
        A0g();
        this.A0r.A0N();
    }

    private final void A0i() {
        int iA06 = this.A01.A06();
        for (int i = 0; i < iA06; i++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A0A(i));
            if (!abstractC02024rA0F.A0h()) {
                abstractC02024rA0F.A0R();
            }
        }
    }

    private void A0j(float f, float f2, float f3, float f4) {
        boolean z = false;
        if (f2 < 0.0f) {
            A0b();
            C01743o.A00(this.A0a, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
            z = true;
        } else if (f2 > 0.0f) {
            A0c();
            C01743o.A00(this.A0b, f2 / getWidth(), f3 / getHeight());
            z = true;
        }
        if (f4 < 0.0f) {
            A0d();
            C01743o.A00(this.A0c, (-f4) / getHeight(), f / getWidth());
            z = true;
        } else if (f4 > 0.0f) {
            A0a();
            C01743o.A00(this.A0Z, f4 / getHeight(), 1.0f - (f / getWidth()));
            z = true;
        }
        if (z || f2 != 0.0f || f4 != 0.0f) {
            C3E.A07(this);
        }
    }

    private final void A0k(int i) {
        C4Z c4z = this.A06;
        AbstractC01904e abstractC01904e = this.A0i;
        if (abstractC01904e != null) {
            abstractC01904e.A0L(this, i);
        }
        List<AbstractC01904e> list = this.A0m;
        String[] strArr = A19;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A19;
        strArr2[2] = "mB2qLC";
        strArr2[7] = "mQXIqdAaLius";
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.A0m.get(size).A0L(this, i);
            }
        }
    }

    private final void A0l(int i, int i2, Interpolator interpolator) {
        C4Z c4z = this.A06;
        if (c4z == null) {
            Log.e(A0I(1370, 12, 79), A0I(924, 97, 75));
            return;
        }
        boolean z = this.A0I;
        if (A19[1].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[2] = "pqK8Y9";
        strArr[7] = "UiASdGbGWO9v";
        if (z) {
            return;
        }
        if (!c4z.A24()) {
            i = 0;
        }
        if (!this.A06.A25()) {
            i2 = 0;
        }
        if (i != 0 || i2 != 0) {
            this.A08.A0D(i, i2, interpolator);
        }
    }

    private void A0m(long j, AbstractC02024r abstractC02024r, AbstractC02024r abstractC02024r2) {
        int iA05 = this.A01.A05();
        for (int i = 0; i < iA05; i++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A09(i));
            if (abstractC02024rA0F != abstractC02024r && A0C(abstractC02024rA0F) == j) {
                C4N c4n = this.A04;
                String strA0I = A0I(1, 17, 65);
                if (c4n != null && c4n.A0A()) {
                    throw new IllegalStateException(A0I(1696, 130, 77) + abstractC02024rA0F + strA0I + abstractC02024r + A1I());
                }
                throw new IllegalStateException(A0I(1508, 188, 116) + abstractC02024rA0F + strA0I + abstractC02024r + A1I());
            }
        }
        Log.e(A0I(1370, 12, 79), A0I(1202, 111, 90) + abstractC02024r2 + A0I(18, 41, 39) + abstractC02024r + A1I());
    }

    private void A0n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        int actionIndex2 = this.A0V;
        if (pointerId != actionIndex2) {
            return;
        }
        int i = actionIndex == 0 ? 1 : 0;
        int actionIndex3 = motionEvent.getPointerId(i);
        this.A0V = actionIndex3;
        int actionIndex4 = (int) (motionEvent.getX(i) + 0.5f);
        this.A0S = actionIndex4;
        this.A0Q = actionIndex4;
        int actionIndex5 = (int) (motionEvent.getY(i) + 0.5f);
        this.A0T = actionIndex5;
        this.A0R = actionIndex5;
    }

    public static void A0o(View view, Rect rect) {
        C01864a c01864a = (C01864a) view.getLayoutParams();
        Rect rect2 = c01864a.A03;
        rect.set((view.getLeft() - rect2.left) - c01864a.leftMargin, (view.getTop() - rect2.top) - c01864a.topMargin, view.getRight() + rect2.right + c01864a.rightMargin, view.getBottom() + rect2.bottom + c01864a.bottomMargin);
    }

    private void A0p(@NonNull View view, @Nullable View view2) {
        View view3 = view2 != null ? view2 : view;
        this.A0p.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams focusedLayoutParams = view3.getLayoutParams();
        if (focusedLayoutParams instanceof C01864a) {
            C01864a c01864a = (C01864a) focusedLayoutParams;
            if (!c01864a.A01) {
                Rect insets = c01864a.A03;
                this.A0p.left -= insets.left;
                this.A0p.right += insets.right;
                this.A0p.top -= insets.top;
                this.A0p.bottom += insets.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.A0p);
            offsetRectIntoDescendantCoords(view, this.A0p);
        }
        this.A06.A1e(this, view, this.A0p, !this.A0D, view2 == null);
    }

    private void A0q(C4N c4n, boolean z, boolean z2) {
        C4N c4n2 = this.A04;
        if (c4n2 != null) {
            YU yu = this.A11;
            String[] strArr = A19;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[6] = "W0We85FJJqvSsXa60a6gd4EA7hDdiGkp";
            strArr2[4] = "7sp9VzUFxAlBM78ItapDbGKr6NkpOVCZ";
            c4n2.A08(yu);
        }
        if (!z || z2) {
            A1O();
        }
        this.A00.A0I();
        C4N c4n3 = this.A04;
        this.A04 = c4n;
        if (c4n != null) {
            c4n.A07(this.A11);
        }
        C4Z c4z = this.A06;
        C01924h c01924h = this.A0r;
        C4N oldAdapter = this.A04;
        c01924h.A0Y(c4n3, oldAdapter, z);
        this.A0s.A0D = true;
        A1Q();
    }

    private void A0r(AbstractC02024r abstractC02024r) {
        View view = abstractC02024r.A0H;
        boolean z = view.getParent() == this;
        this.A0r.A0c(A1H(view));
        if (abstractC02024r.A0e()) {
            C01833x c01833x = this.A01;
            String[] strArr = A19;
            if (strArr[3].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[6] = "yAMck033yUmsKAwrNaBuaPdrYuAtD8a4";
            strArr2[4] = "2F1g5meBaFaT8Ughfaz4Efd5BOFwzFG2";
            c01833x.A0H(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.A01.A0J(view, true);
        } else {
            this.A01.A0E(view);
        }
    }

    public static void A0s(@NonNull AbstractC02024r abstractC02024r) {
        if (abstractC02024r.A09 != null) {
            WeakReference<E9> weakReference = abstractC02024r.A09;
            if (A19[1].length() != 32) {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[6] = "Lp0Vudgnjyr9htx58aJuOXSG6zR0Rms0";
            strArr[4] = "QnOoNSP4qihOpTYseackLt73SA9jbFjz";
            E9 e9 = weakReference.get();
            while (e9 != null) {
                View item = abstractC02024r.A0H;
                if (e9 == item) {
                    return;
                }
                Object parent = e9.getParent();
                if (parent instanceof View) {
                    e9 = (View) parent;
                } else {
                    e9 = null;
                }
            }
            abstractC02024r.A09 = null;
        }
    }

    private void A0t(@NonNull AbstractC02024r abstractC02024r, @NonNull AbstractC02024r abstractC02024r2, @NonNull C4U c4u, @NonNull C4U c4u2, boolean z, boolean z2) {
        abstractC02024r.A0Z(false);
        if (z) {
            A0r(abstractC02024r);
        }
        if (abstractC02024r != abstractC02024r2) {
            if (z2) {
                A0r(abstractC02024r2);
            }
            abstractC02024r.A06 = abstractC02024r2;
            A0r(abstractC02024r);
            this.A0r.A0c(abstractC02024r);
            abstractC02024r2.A0Z(false);
            abstractC02024r2.A07 = abstractC02024r;
        }
        if (this.A05.A0H(abstractC02024r, abstractC02024r2, c4u, c4u2)) {
            A1N();
        }
    }

    private void A0x(int[] iArr) {
        int iA05 = this.A01.A05();
        if (iA05 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int maxPositionPreLayout = Integer.MAX_VALUE;
        int minPositionPreLayout = Integer.MIN_VALUE;
        for (int i = 0; i < iA05; i++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A09(i));
            if (!abstractC02024rA0F.A0h()) {
                int count = abstractC02024rA0F.A0I();
                if (count < maxPositionPreLayout) {
                    maxPositionPreLayout = count;
                }
                if (count > minPositionPreLayout) {
                    minPositionPreLayout = count;
                }
            }
        }
        iArr[0] = maxPositionPreLayout;
        iArr[1] = minPositionPreLayout;
    }

    private boolean A0y() {
        int iA05 = this.A01.A05();
        for (int i = 0; i < iA05; i++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A09(i));
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0h() && abstractC02024rA0F.A0f()) {
                return true;
            }
        }
        return false;
    }

    private boolean A0z() {
        return this.A05 != null && this.A06.A26();
    }

    private boolean A11(int i, int i2) {
        A0x(this.A14);
        int[] iArr = this.A14;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    private final boolean A12(int i, int i2) {
        C4Z c4z = this.A06;
        if (c4z == null) {
            Log.e(A0I(1370, 12, 79), A0I(651, 89, 76));
            return false;
        }
        if (this.A0I) {
            return false;
        }
        boolean zA24 = c4z.A24();
        boolean canScroll = this.A06.A25();
        if (!zA24 || Math.abs(i) < this.A0y) {
            i = 0;
        }
        if (!canScroll || Math.abs(i2) < this.A0y) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        boolean canScrollHorizontal = dispatchNestedPreFling(i, i2);
        if (!canScrollHorizontal) {
            boolean canScrollVertical = zA24 || canScroll;
            dispatchNestedFling(i, i2, canScrollVertical);
            AbstractC01884c abstractC01884c = this.A0g;
            if (abstractC01884c != null) {
                boolean canScrollHorizontal2 = abstractC01884c.A0B(i, i2);
                if (canScrollHorizontal2) {
                    return true;
                }
            }
            if (canScrollVertical) {
                int i3 = 0;
                if (zA24) {
                    i3 = 0 | 1;
                }
                if (canScroll) {
                    i3 |= 2;
                }
                A1x(i3, 1);
                int i4 = this.A0x;
                int nestedScrollAxis = -i4;
                int iMax = Math.max(nestedScrollAxis, Math.min(i, i4));
                int i5 = this.A0x;
                int nestedScrollAxis2 = -i5;
                this.A08.A09(iMax, Math.max(nestedScrollAxis2, Math.min(i2, i5)));
                return true;
            }
        }
        return false;
    }

    private final boolean A13(int i, int i2, MotionEvent motionEvent) {
        int unconsumedY = 0;
        int consumedX = 0;
        int iA1h = 0;
        int unconsumedX = 0;
        A1J();
        if (this.A04 != null) {
            A1K();
            A1L();
            C01372b.A01(A0I(1361, 9, 75));
            A1m(this.A0s);
            if (i != 0) {
                iA1h = this.A06.A1h(i, this.A0r, this.A0s);
                unconsumedY = i - iA1h;
            }
            if (i2 != 0) {
                unconsumedX = this.A06.A1i(i2, this.A0r, this.A0s);
                consumedX = i2 - unconsumedX;
            }
            C01372b.A00();
            A1P();
            A1M();
            A1s(false);
        }
        if (!this.A0v.isEmpty()) {
            invalidate();
        }
        if (A1y(iA1h, unconsumedX, unconsumedY, consumedX, this.A17, 0)) {
            int i3 = this.A0S;
            int[] iArr = this.A17;
            this.A0S = i3 - iArr[0];
            this.A0T -= iArr[1];
            if (motionEvent != null) {
                motionEvent.offsetLocation(iArr[0], iArr[1]);
            }
            int[] iArr2 = this.A15;
            int i4 = iArr2[0];
            int[] iArr3 = this.A17;
            int i5 = i4 + iArr3[0];
            String[] strArr = A19;
            if (strArr[6].charAt(17) != strArr[4].charAt(17)) {
                throw new RuntimeException();
            }
            A19[1] = "TzjapWGLjdNwrlMHhQTvw0KTjubTnl9R";
            iArr2[0] = i5;
            iArr2[1] = iArr2[1] + iArr3[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C01552u.A00(motionEvent, 8194)) {
                float x = motionEvent.getX();
                float f = unconsumedY;
                float y = motionEvent.getY();
                float f2 = consumedX;
                if (A19[1].length() != 32) {
                    throw new RuntimeException();
                }
                A19[1] = "Rb7Wd2rB1Bk4FJnk1H23iqiZozoKDKpI";
                A0j(x, f, y, f2);
            }
            A1a(i, i2);
        }
        if (iA1h != 0 || unconsumedX != 0) {
            A1c(iA1h, unconsumedX);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (iA1h == 0 && unconsumedX == 0) ? false : true;
    }

    private boolean A14(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.A0h != null) {
            if (action == 0) {
                this.A0h = null;
            } else {
                if (action == 3 || action == 1) {
                    this.A0h = null;
                }
                return true;
            }
        }
        if (action != 0) {
            int i = this.A13.size();
            for (int i2 = 0; i2 < i; i2++) {
                InterfaceC01894d interfaceC01894d = this.A13.get(i2);
                if (interfaceC01894d.onInterceptTouchEvent(this, motionEvent)) {
                    this.A0h = interfaceC01894d;
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean A15(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.A0h = null;
        }
        int i = this.A13.size();
        for (int listenerCount = 0; listenerCount < i; listenerCount++) {
            InterfaceC01894d interfaceC01894d = this.A13.get(listenerCount);
            if (interfaceC01894d.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.A0h = interfaceC01894d;
                return true;
            }
        }
        return false;
    }

    private boolean A16(View view, View view2, int i) {
        int absHorizontal;
        if (view2 == null || view2 == this) {
            return false;
        }
        if (view == null) {
            return true;
        }
        if (i == 2 || i == 1) {
            boolean z = this.A06.A0a() == 1;
            boolean rtl = i == 2;
            if (rtl ^ z) {
                absHorizontal = 66;
            } else {
                absHorizontal = 17;
            }
            if (A17(view, view2, absHorizontal)) {
                return true;
            }
            if (i == 2) {
                return A17(view, view2, 130);
            }
            return A17(view, view2, 33);
        }
        return A17(view, view2, i);
    }

    private boolean A17(View view, View view2, int i) {
        this.A0p.set(0, 0, view.getWidth(), view.getHeight());
        this.A0z.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.A0p);
        offsetDescendantRectToMyCoords(view2, this.A0z);
        if (i == 17) {
            return (this.A0p.right > this.A0z.right || this.A0p.left >= this.A0z.right) && this.A0p.left > this.A0z.left;
        }
        String[] strArr = A19;
        if (strArr[6].charAt(17) != strArr[4].charAt(17)) {
            throw new RuntimeException();
        }
        A19[1] = "Yc6OUsH3chOpt4vkJfacRirYduge3wUm";
        if (i == 33) {
            return (this.A0p.bottom > this.A0z.bottom || this.A0p.top >= this.A0z.bottom) && this.A0p.top > this.A0z.top;
        }
        if (i == 66) {
            return (this.A0p.left < this.A0z.left || this.A0p.right <= this.A0z.left) && this.A0p.right < this.A0z.right;
        }
        if (i == 130) {
            return (this.A0p.top < this.A0z.top || this.A0p.bottom <= this.A0z.top) && this.A0p.bottom < this.A0z.bottom;
        }
        throw new IllegalArgumentException(A0I(1844, 37, 102) + i + A1I());
    }

    private final boolean A18(AccessibilityEvent accessibilityEvent) {
        if (A1v()) {
            int iA00 = 0;
            if (accessibilityEvent != null) {
                iA00 = C3X.A00(accessibilityEvent);
            }
            if (iA00 == 0) {
                iA00 = 0;
            }
            int type = this.A0P;
            this.A0P = type | iA00;
            return true;
        }
        return false;
    }

    public final int A1B(View view) {
        AbstractC02024r holder = A0F(view);
        if (holder != null) {
            return holder.A0I();
        }
        return -1;
    }

    public final int A1C(AbstractC02024r abstractC02024r) {
        if (!abstractC02024r.A0k(524) && abstractC02024r.A0a()) {
            return this.A00.A0E(abstractC02024r.A03);
        }
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[2] = "S0wUd1";
        strArr[7] = "zF1SY7WsjbFG";
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r3 != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Rect A1D(android.view.View r9) {
        /*
            r8 = this;
            android.view.ViewGroup$LayoutParams r6 = r9.getLayoutParams()
            com.facebook.ads.redexgen.X.4a r6 = (com.facebook.ads.redexgen.X.C01864a) r6
            boolean r0 = r6.A01
            if (r0 != 0) goto Ld
            android.graphics.Rect r0 = r6.A03
            return r0
        Ld:
            com.facebook.ads.redexgen.X.4o r0 = r8.A0s
            boolean r0 = r0.A07()
            if (r0 == 0) goto L44
            boolean r0 = r6.A01()
            if (r0 != 0) goto L41
            boolean r3 = r6.A03()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 5
            r1 = r1[r0]
            r0 = 2
            char r1 = r1.charAt(r0)
            r0 = 89
            if (r1 == r0) goto L33
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L33:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "R8RZJpxNRYJLmE7KdaIYiTLeL7r3Y7bS"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "BRrnvNJfpVwihHaR5a5gEdBxu0vp26qH"
            r0 = 4
            r2[r0] = r1
            if (r3 == 0) goto L44
        L41:
            android.graphics.Rect r0 = r6.A03
            return r0
        L44:
            android.graphics.Rect r5 = r6.A03
            r4 = 0
            r5.set(r4, r4, r4, r4)
            java.util.ArrayList<com.facebook.ads.redexgen.X.4W> r0 = r8.A0v
            int r3 = r0.size()
            r2 = 0
        L51:
            if (r2 >= r3) goto L8e
            android.graphics.Rect r0 = r8.A0p
            r0.set(r4, r4, r4, r4)
            java.util.ArrayList<com.facebook.ads.redexgen.X.4W> r0 = r8.A0v
            java.lang.Object r7 = r0.get(r2)
            com.facebook.ads.redexgen.X.4W r7 = (com.facebook.ads.redexgen.X.C4W) r7
            android.graphics.Rect r1 = r8.A0p
            com.facebook.ads.redexgen.X.4o r0 = r8.A0s
            r7.A01(r1, r9, r8, r0)
            int r1 = r5.left
            android.graphics.Rect r0 = r8.A0p
            int r0 = r0.left
            int r1 = r1 + r0
            r5.left = r1
            int r1 = r5.top
            android.graphics.Rect r0 = r8.A0p
            int r0 = r0.top
            int r1 = r1 + r0
            r5.top = r1
            int r1 = r5.right
            android.graphics.Rect r0 = r8.A0p
            int r0 = r0.right
            int r1 = r1 + r0
            r5.right = r1
            int r1 = r5.bottom
            android.graphics.Rect r0 = r8.A0p
            int r0 = r0.bottom
            int r1 = r1 + r0
            r5.bottom = r1
            int r2 = r2 + 1
            goto L51
        L8e:
            r6.A01 = r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A1D(android.view.View):android.graphics.Rect");
    }

    @Nullable
    public final View A1E(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final AbstractC02024r A1F(int i) {
        if (this.A0C) {
            return null;
        }
        int iA06 = this.A01.A06();
        AbstractC02024r hidden = null;
        for (int i2 = 0; i2 < iA06; i2++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A0A(i2));
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0c()) {
                int childCount = A1C(abstractC02024rA0F);
                if (childCount != i) {
                    continue;
                } else if (this.A01.A0K(abstractC02024rA0F.A0H)) {
                    hidden = abstractC02024rA0F;
                } else {
                    return abstractC02024rA0F;
                }
            }
        }
        return hidden;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.ads.redexgen.X.AbstractC02024r A1G(int r9, boolean r10) {
        /*
            r8 = this;
            com.facebook.ads.redexgen.X.3x r0 = r8.A01
            int r6 = r0.A06()
            r1 = 0
            r5 = 0
        L8:
            if (r5 >= r6) goto L5f
            com.facebook.ads.redexgen.X.3x r0 = r8.A01
            android.view.View r0 = r0.A0A(r5)
            com.facebook.ads.redexgen.X.4r r4 = A0F(r0)
            if (r4 == 0) goto L22
            boolean r0 = r4.A0c()
            if (r0 != 0) goto L22
            if (r10 == 0) goto L25
            int r0 = r4.A03
            if (r0 == r9) goto L2c
        L22:
            int r5 = r5 + 1
            goto L8
        L25:
            int r0 = r4.A0I()
            if (r0 == r9) goto L2c
            goto L22
        L2c:
            com.facebook.ads.redexgen.X.3x r7 = r8.A01
            android.view.View r3 = r4.A0H
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 6
            r1 = r2[r0]
            r0 = 4
            r2 = r2[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L4a
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4a:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "j0pgcyCAMmCuelBFBaEKhw82BLWYdvOX"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "bxiKg4TrHtXBSvyNTaSo7IOhyUGlGIW4"
            r0 = 4
            r2[r0] = r1
            boolean r0 = r7.A0K(r3)
            if (r0 == 0) goto L5e
            r1 = r4
            goto L22
        L5e:
            return r4
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A1G(int, boolean):com.facebook.ads.redexgen.X.4r");
    }

    public final AbstractC02024r A1H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return A0F(view);
        }
        throw new IllegalArgumentException(A0I(1826, 5, 56) + view + A0I(98, 26, WorkQueueKt.MASK) + this);
    }

    public final String A1I() {
        return A0I(0, 1, 65) + super.toString() + A0I(169, 10, 82) + this.A04 + A0I(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 9, 71) + this.A06 + A0I(179, 10, 10) + getContext();
    }

    public final void A1J() {
        boolean z = this.A0D;
        String strA0I = A0I(1313, 17, 94);
        if (!z || this.A0C) {
            C01372b.A01(strA0I);
            A0Y();
            C01372b.A00();
            return;
        }
        if (!this.A00.A0J()) {
            return;
        }
        if (this.A00.A0L(4)) {
            boolean zA0L = this.A00.A0L(11);
            if (A19[5].charAt(2) != 'Y') {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[6] = "e84NaKOnn7I9zpRn8aasqpcOMtbsg9mo";
            strArr[4] = "iuEMZhfSQYSf3gJ7Ya7A7FZe771rQXKi";
            if (!zA0L) {
                C01372b.A01(A0I(1341, 20, 82));
                A1K();
                A1L();
                this.A00.A0H();
                if (!this.A0J) {
                    if (A0y()) {
                        A0Y();
                    } else {
                        this.A00.A0F();
                    }
                }
                A1s(true);
                A1M();
                C01372b.A00();
                return;
            }
        }
        if (this.A00.A0J()) {
            C01372b.A01(strA0I);
            A0Y();
            C01372b.A00();
        }
    }

    public final void A1K() {
        this.A0O++;
        if (this.A0O == 1 && !this.A0I) {
            this.A0J = false;
        }
    }

    public final void A1L() {
        this.A0U++;
    }

    public final void A1M() {
        A1r(true);
    }

    public final void A1N() {
        if (!this.A0K && this.A0F) {
            C3E.A0D(this, this.A0k);
            this.A0K = true;
        }
    }

    public final void A1O() {
        C4V c4v = this.A05;
        if (c4v != null) {
            c4v.A0I();
        }
        C4Z c4z = this.A06;
        if (c4z != null) {
            c4z.A1I(this.A0r);
            this.A06.A1G(this.A0r);
        }
        this.A0r.A0P();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1P() {
        /*
            r9 = this;
            com.facebook.ads.redexgen.X.3x r0 = r9.A01
            int r8 = r0.A05()
            r7 = 0
        L7:
            if (r7 >= r8) goto L65
            com.facebook.ads.redexgen.X.3x r0 = r9.A01
            android.view.View r2 = r0.A09(r7)
            com.facebook.ads.redexgen.X.4r r1 = r9.A1H(r2)
            if (r1 == 0) goto L5c
            com.facebook.ads.redexgen.X.4r r0 = r1.A07
            if (r0 == 0) goto L5c
            com.facebook.ads.redexgen.X.4r r0 = r1.A07
            android.view.View r6 = r0.A0H
            int r5 = r2.getLeft()
            int r4 = r2.getTop()
            int r0 = r6.getLeft()
            if (r5 != r0) goto L31
            int r0 = r6.getTop()
            if (r4 == r0) goto L5c
        L31:
            int r3 = r6.getWidth()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 2
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L5f
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "Uubm7UlJXcXPQblsDCbwus"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "kvvVMTFBun"
            r0 = 0
            r2[r0] = r1
            int r3 = r3 + r5
            int r0 = r6.getHeight()
            int r0 = r0 + r4
            r6.layout(r5, r4, r3, r0)
        L5c:
            int r7 = r7 + 1
            goto L7
        L5f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A1P():void");
    }

    public final void A1Q() {
        this.A0C = true;
        A0h();
    }

    public final void A1R() {
        List<AbstractC01904e> list = this.A0m;
        if (list != null) {
            list.clear();
        }
    }

    public final void A1S() {
        setScrollState(0);
        A0V();
    }

    public final void A1T(int i) {
        C4Z c4z = this.A06;
        if (c4z == null) {
            return;
        }
        c4z.A1t(i);
        awakenScrollBars();
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[2] = "0QEBPr";
        strArr[7] = "MYIDRbA0xlXg";
    }

    public final void A1U(int i) {
        int iA05 = this.A01.A05();
        for (int i2 = 0; i2 < iA05; i2++) {
            this.A01.A09(i2).offsetLeftAndRight(i);
        }
    }

    public final void A1V(int i) {
        int iA05 = this.A01.A05();
        for (int i2 = 0; i2 < iA05; i2++) {
            this.A01.A09(i2).offsetTopAndBottom(i);
        }
    }

    public final void A1W(int i) {
        if (this.A0I) {
            return;
        }
        A1S();
        C4Z c4z = this.A06;
        if (c4z == null) {
            String strA0I = A0I(1370, 12, 79);
            String[] strArr = A19;
            if (strArr[6].charAt(17) != strArr[4].charAt(17)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A19;
            strArr2[6] = "bKq2dxkRCeugdKx9Xa6GvrcP2g1fh08B";
            strArr2[4] = "kU2aPHyT0THRQATybaGwdbwAtHBBu9qc";
            Log.e(strA0I, A0I(740, 94, 69));
            return;
        }
        c4z.A1t(i);
        awakenScrollBars();
    }

    public final void A1X(int i) {
        if (this.A0I) {
            return;
        }
        C4Z c4z = this.A06;
        String[] strArr = A19;
        if (strArr[3].length() == strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A19;
        strArr2[6] = "WdHf0lV4QkHUB6jMNa4hJVyYAF4qnaeC";
        strArr2[4] = "5gGhKJie0DBDDFfkhapEv4fZOrT4upMj";
        if (c4z != null) {
            c4z.A21(this, this.A0s, i);
            return;
        }
        String[] strArr3 = A19;
        if (strArr3[6].charAt(17) != strArr3[4].charAt(17)) {
            String[] strArr4 = A19;
            strArr4[6] = "tnW8WJDd0hyAXA7zkanproBVQy0r1bMC";
            strArr4[4] = "4Fp0w8uFB0Hn5lDXLaIQvmhL07bdVyXH";
            Log.e(A0I(1370, 10, 13), A0I(858, 46, 16));
            return;
        }
        String[] strArr5 = A19;
        strArr5[3] = "z3A7CLBHtBtrAEYqxn9jPo";
        strArr5[0] = "loKczzo2gT";
        Log.e(A0I(1370, 12, 79), A0I(924, 97, 75));
    }

    public final void A1Y(int i) {
        getScrollingChildHelper().A03(i);
    }

    public final void A1Z(int i, int i2) {
        if (i < 0) {
            A0b();
            this.A0a.onAbsorb(-i);
        } else if (i > 0) {
            A0c();
            this.A0b.onAbsorb(i);
        }
        if (i2 < 0) {
            A0d();
            if (A19[5].charAt(2) != 'Y') {
                throw new RuntimeException();
            }
            A19[1] = "gyhAwDIMjNJoK3bJ2ki6wxmL7XFPannX";
            this.A0c.onAbsorb(-i2);
        } else if (i2 > 0) {
            A0a();
            this.A0Z.onAbsorb(i2);
        }
        if (i != 0 || i2 != 0) {
            C3E.A07(this);
        }
    }

    public final void A1a(int i, int i2) {
        boolean zIsFinished = false;
        EdgeEffect edgeEffect = this.A0a;
        if (edgeEffect != null) {
            boolean needsInvalidate = edgeEffect.isFinished();
            if (!needsInvalidate && i > 0) {
                this.A0a.onRelease();
                zIsFinished = this.A0a.isFinished();
            }
        }
        EdgeEffect edgeEffect2 = this.A0b;
        if (edgeEffect2 != null) {
            boolean needsInvalidate2 = edgeEffect2.isFinished();
            if (!needsInvalidate2 && i < 0) {
                this.A0b.onRelease();
                boolean needsInvalidate3 = this.A0b.isFinished();
                zIsFinished |= needsInvalidate3;
            }
        }
        EdgeEffect edgeEffect3 = this.A0c;
        if (edgeEffect3 != null) {
            boolean needsInvalidate4 = edgeEffect3.isFinished();
            if (!needsInvalidate4 && i2 > 0) {
                EdgeEffect edgeEffect4 = this.A0c;
                if (A19[1].length() != 32) {
                    throw new RuntimeException();
                }
                String[] strArr = A19;
                strArr[3] = "CkvbraPTkuNHVjG6c5toq1";
                strArr[0] = "anwNoWvWLV";
                edgeEffect4.onRelease();
                boolean needsInvalidate5 = this.A0c.isFinished();
                zIsFinished |= needsInvalidate5;
            }
        }
        EdgeEffect edgeEffect5 = this.A0Z;
        if (edgeEffect5 != null) {
            boolean needsInvalidate6 = edgeEffect5.isFinished();
            if (!needsInvalidate6 && i2 < 0) {
                this.A0Z.onRelease();
                boolean needsInvalidate7 = this.A0Z.isFinished();
                zIsFinished |= needsInvalidate7;
            }
        }
        if (zIsFinished) {
            C3E.A07(this);
        }
    }

    public final void A1b(int i, int i2) {
        int iA00 = C4Z.A00(i, getPaddingLeft() + getPaddingRight(), C3E.A03(this));
        int paddingTop = getPaddingTop();
        int width = getPaddingBottom();
        int i3 = paddingTop + width;
        int width2 = C3E.A02(this);
        setMeasuredDimension(iA00, C4Z.A00(i2, i3, width2));
    }

    public final void A1c(int i, int i2) {
        this.A0N++;
        int scrollY = getScrollX();
        int scrollX = getScrollY();
        onScrollChanged(scrollY, scrollX, scrollY, scrollX);
        AbstractC01904e abstractC01904e = this.A0i;
        if (abstractC01904e != null) {
            abstractC01904e.A0M(this, i, i2);
        }
        List<AbstractC01904e> list = this.A0m;
        if (list != null) {
            for (int scrollY2 = list.size() - 1; scrollY2 >= 0; scrollY2--) {
                this.A0m.get(scrollY2).A0M(this, i, i2);
            }
        }
        this.A0N--;
    }

    public final void A1d(int i, int i2) {
        int iA06 = this.A01.A06();
        for (int i3 = 0; i3 < iA06; i3++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A0A(i3));
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0h()) {
                int i4 = abstractC02024rA0F.A03;
                int i5 = A19[5].charAt(2);
                if (i5 != 89) {
                    throw new RuntimeException();
                }
                A19[1] = "WfIl2QLxhpsV1cZ5bwDa0wyCBTSIuEWm";
                if (i4 >= i) {
                    abstractC02024rA0F.A0W(i2, false);
                    this.A0s.A0D = true;
                }
            }
        }
        this.A0r.A0R(i, i2);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1e(int r12, int r13) {
        /*
            r11 = this;
            com.facebook.ads.redexgen.X.3x r0 = r11.A01
            int r7 = r0.A06()
            if (r12 >= r13) goto L7c
            r6 = r12
            r5 = r13
            r4 = -1
        Lb:
            r3 = 0
        Lc:
            if (r3 >= r7) goto L80
            com.facebook.ads.redexgen.X.3x r0 = r11.A01
            android.view.View r0 = r0.A0A(r3)
            com.facebook.ads.redexgen.X.4r r9 = A0F(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 5
            r1 = r1[r0]
            r0 = 2
            char r1 = r1.charAt(r0)
            r0 = 89
            if (r1 == r0) goto L2c
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L2c:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "SA2Eyd"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "XMtlHmP9rGs3"
            r0 = 7
            r2[r0] = r1
            if (r9 == 0) goto L42
            int r0 = r9.A03
            if (r0 < r6) goto L42
            int r0 = r9.A03
            if (r0 <= r5) goto L45
        L42:
            int r3 = r3 + 1
            goto Lc
        L45:
            int r10 = r9.A03
            r8 = 0
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 6
            r1 = r2[r0]
            r0 = 4
            r2 = r2[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L69
            if (r10 != r12) goto L78
        L5e:
            int r0 = r13 - r12
            r9.A0W(r0, r8)
        L63:
            com.facebook.ads.redexgen.X.4o r1 = r11.A0s
            r0 = 1
            r1.A0D = r0
            goto L42
        L69:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "BcaezuMb6aDfAWKozakh45MfYrs0kuIc"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "5erwLY6dW1OUzDMynaZgWLcHWlHtC3ze"
            r0 = 4
            r2[r0] = r1
            if (r10 != r12) goto L78
            goto L5e
        L78:
            r9.A0W(r4, r8)
            goto L63
        L7c:
            r6 = r13
            r5 = r12
            r4 = 1
            goto Lb
        L80:
            com.facebook.ads.redexgen.X.4h r0 = r11.A0r
            r0.A0S(r12, r13)
            r11.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.A1e(int, int):void");
    }

    public final void A1f(int i, int i2) {
        A0l(i, i2, null);
    }

    public final void A1g(int i, int i2, Object obj) {
        int iA06 = this.A01.A06();
        int i3 = i + i2;
        for (int i4 = 0; i4 < iA06; i4++) {
            View viewA0A = this.A01.A0A(i4);
            AbstractC02024r abstractC02024rA0F = A0F(viewA0A);
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0h()) {
                int i5 = abstractC02024rA0F.A03;
                int positionEnd = A19[1].length();
                if (positionEnd != 32) {
                    throw new RuntimeException();
                }
                String[] strArr = A19;
                strArr[2] = "87XYbE";
                strArr[7] = "GV1T0vfadOcw";
                if (i5 >= i) {
                    int childCount = abstractC02024rA0F.A03;
                    if (childCount < i3) {
                        abstractC02024rA0F.A0T(2);
                        abstractC02024rA0F.A0Y(obj);
                        ((C01864a) viewA0A.getLayoutParams()).A01 = true;
                    }
                }
            }
        }
        this.A0r.A0T(i, i2);
    }

    public final void A1h(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iA06 = this.A01.A06();
        for (int i4 = 0; i4 < iA06; i4++) {
            AbstractC02024r abstractC02024rA0F = A0F(this.A01.A0A(i4));
            if (abstractC02024rA0F != null && !abstractC02024rA0F.A0h()) {
                int positionEnd = abstractC02024rA0F.A03;
                if (positionEnd >= i3) {
                    int positionEnd2 = -i2;
                    abstractC02024rA0F.A0W(positionEnd2, z);
                    this.A0s.A0D = true;
                } else {
                    int positionEnd3 = abstractC02024rA0F.A03;
                    if (positionEnd3 >= i) {
                        int childCount = i - 1;
                        int positionEnd4 = -i2;
                        abstractC02024rA0F.A0V(childCount, positionEnd4, z);
                        int childCount2 = A19[1].length();
                        if (childCount2 != 32) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A19;
                        strArr[2] = "dcjb0S";
                        strArr[7] = "CcIDXd599Ygw";
                        this.A0s.A0D = true;
                    } else {
                        continue;
                    }
                }
            }
        }
        this.A0r.A0U(i, i2, z);
        requestLayout();
    }

    public final void A1i(View view) {
        int cnt;
        A0F(view);
        C4N c4n = this.A04;
        List<RecyclerView.OnChildAttachStateChangeListener> list = this.A0l;
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        A19[5] = "qDYnzfveQxKkK3O0opuqDthRtcgsED9a";
        if (list != null && list.size() - 1 >= 0) {
            this.A0l.get(cnt);
            throw new NullPointerException(A0I(1881, 27, 18));
        }
    }

    public final void A1j(View view) {
        int cnt;
        A0F(view);
        C4N c4n = this.A04;
        if (this.A0l != null && r0.size() - 1 >= 0) {
            this.A0l.get(cnt);
            throw new NullPointerException(A0I(1908, 29, 20));
        }
    }

    public final void A1k(AbstractC01904e abstractC01904e) {
        if (this.A0m == null) {
            this.A0m = new ArrayList();
        }
        this.A0m.add(abstractC01904e);
    }

    public final void A1l(AbstractC01904e abstractC01904e) {
        List<AbstractC01904e> list = this.A0m;
        if (list != null) {
            list.remove(abstractC01904e);
        }
    }

    public final void A1m(C01994o c01994o) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.A08.A01;
            c01994o.A06 = overScroller.getFinalX() - overScroller.getCurrX();
            c01994o.A07 = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            c01994o.A06 = 0;
            c01994o.A07 = 0;
        }
    }

    public final void A1n(AbstractC02024r abstractC02024r, C4U c4u) {
        abstractC02024r.A0U(0, 8192);
        if (this.A0s.A0E && abstractC02024r.A0f() && !abstractC02024r.A0c() && !abstractC02024r.A0h()) {
            this.A0t.A08(A0C(abstractC02024r), abstractC02024r);
        }
        this.A0t.A0F(abstractC02024r, c4u);
    }

    public final void A1o(@NonNull AbstractC02024r abstractC02024r, @Nullable C4U c4u, @NonNull C4U c4u2) {
        abstractC02024r.A0Z(false);
        if (this.A05.A0E(abstractC02024r, c4u, c4u2)) {
            A1N();
        }
    }

    public final void A1p(@NonNull AbstractC02024r abstractC02024r, @NonNull C4U c4u, @Nullable C4U c4u2) {
        A0r(abstractC02024r);
        abstractC02024r.A0Z(false);
        if (this.A05.A0F(abstractC02024r, c4u, c4u2)) {
            A1N();
        }
    }

    public final void A1q(String str) {
        if (A1v()) {
            if (str == null) {
                throw new IllegalStateException(A0I(574, 77, 49) + A1I());
            }
            throw new IllegalStateException(str);
        }
        if (this.A0N > 0) {
            Log.w(A0I(1370, 12, 79), A0I(294, 280, 24), new IllegalStateException(A0I(0, 0, 62) + A1I()));
        }
    }

    public final void A1r(boolean z) {
        this.A0U--;
        if (this.A0U < 1) {
            this.A0U = 0;
            if (z) {
                A0K();
                if (A19[1].length() != 32) {
                    throw new RuntimeException();
                }
                String[] strArr = A19;
                strArr[6] = "clcdgLago0QzUCUQna9RqUvMnx3zufId";
                strArr[4] = "dGTmnJIudyc2xKqsUaVYnInX4VXDIHXZ";
                A0Z();
            }
        }
    }

    public final void A1s(boolean z) {
        if (this.A0O < 1) {
            this.A0O = 1;
        }
        if (!z) {
            this.A0J = false;
        }
        if (this.A0O == 1) {
            if (z && this.A0J && !this.A0I && this.A06 != null && this.A04 != null) {
                A0Y();
            }
            if (!this.A0I) {
                this.A0J = false;
            }
        }
        this.A0O--;
    }

    public final boolean A1t() {
        AccessibilityManager accessibilityManager = this.A10;
        if (accessibilityManager != null) {
            boolean zIsEnabled = accessibilityManager.isEnabled();
            String[] strArr = A19;
            if (strArr[6].charAt(17) != strArr[4].charAt(17)) {
                throw new RuntimeException();
            }
            A19[5] = "qqYNnQooq1iBe19qNxONRBmcR9jcXf5d";
            if (zIsEnabled) {
                return true;
            }
        }
        return false;
    }

    public final boolean A1u() {
        return !this.A0D || this.A0C || this.A00.A0J();
    }

    public final boolean A1v() {
        return this.A0U > 0;
    }

    public final boolean A1w(int i) {
        return getScrollingChildHelper().A09(i);
    }

    public final boolean A1x(int i, int i2) {
        return getScrollingChildHelper().A0B(i, i2);
    }

    public final boolean A1y(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().A0D(i, i2, i3, i4, iArr, i5);
    }

    public final boolean A1z(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().A0F(i, i2, iArr, iArr2, i3);
    }

    public final boolean A20(View view) {
        A1K();
        boolean zA0L = this.A01.A0L(view);
        if (zA0L) {
            AbstractC02024r viewHolder = A0F(view);
            this.A0r.A0c(viewHolder);
            this.A0r.A0b(viewHolder);
        }
        boolean removed = !zA0L;
        A1s(removed);
        if (A19[1].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[3] = "2BT72D7B0XXfHPWJs3DbS8";
        strArr[0] = "RgGvPpmRJD";
        return zA0L;
    }

    public final boolean A21(AbstractC02024r abstractC02024r) {
        C4V c4v = this.A05;
        return c4v == null || c4v.A0M(abstractC02024r, abstractC02024r.A0L());
    }

    @VisibleForTesting
    public final boolean A22(AbstractC02024r abstractC02024r, int i) {
        if (A1v()) {
            abstractC02024r.A02 = i;
            this.A0w.add(abstractC02024r);
            return false;
        }
        C3E.A09(abstractC02024r.A0H, i);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C4Z c4z = this.A06;
        if (c4z != null) {
            boolean zA1g = c4z.A1g(this, arrayList, i, i2);
            if (A19[5].charAt(2) != 'Y') {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[2] = "qzNrCd";
            strArr[7] = "bMAkXN6Kp1Dd";
            if (zA1g) {
                return;
            }
        }
        super.addFocusables(arrayList, i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C01864a) && this.A06.A1c((C01864a) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        C4Z c4z = this.A06;
        if (c4z != null && c4z.A24()) {
            return this.A06.A1j(this.A0s);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        C4Z c4z = this.A06;
        if (c4z != null && c4z.A24()) {
            return this.A06.A1k(this.A0s);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        C4Z c4z = this.A06;
        if (c4z == null) {
            return 0;
        }
        boolean zA24 = c4z.A24();
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        A19[1] = "GzwOa56ahdwGOmec9vc3XIggLcxaXOnz";
        if (zA24) {
            return this.A06.A1l(this.A0s);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        C4Z c4z = this.A06;
        if (c4z == null) {
            return 0;
        }
        boolean zA25 = c4z.A25();
        String[] strArr = A19;
        if (strArr[3].length() != strArr[0].length()) {
            String[] strArr2 = A19;
            strArr2[2] = "Wsbuah";
            strArr2[7] = "lDl9g1VSjrmk";
            if (!zA25) {
                return 0;
            }
            C4Z c4z2 = this.A06;
            String[] strArr3 = A19;
            if (strArr3[3].length() != strArr3[0].length()) {
                A19[5] = "sfYwg45p3roym5legx720iFNlg07mmUN";
                return c4z2.A1m(this.A0s);
            }
        }
        throw new RuntimeException();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        C4Z c4z = this.A06;
        if (c4z != null && c4z.A25()) {
            return this.A06.A1n(this.A0s);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        C4Z c4z = this.A06;
        if (c4z == null || !c4z.A25()) {
            return 0;
        }
        C4Z c4z2 = this.A06;
        if (A19[5].charAt(2) != 'Y') {
            throw new RuntimeException();
        }
        String[] strArr = A19;
        strArr[6] = "NPPquBudgt65Kfhzva46C14iIBYgw5ng";
        strArr[4] = "gzaMlk0wrsXS1BjbnaI8sjsGlzE0u55w";
        return c4z2.A1o(this.A0s);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().A08(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().A07(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().A0E(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().A0C(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        dispatchThawSelfOnly(container);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> container) {
        dispatchFreezeSelfOnly(container);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r8) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.draw(android.graphics.Canvas):void");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r9, int r10) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.focusSearch(android.view.View, int):android.view.View");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C4Z c4z = this.A06;
        if (c4z != null) {
            return c4z.A1s();
        }
        throw new IllegalStateException(A0I(1475, 33, 17) + A1I());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        C4Z c4z = this.A06;
        if (c4z != null) {
            return c4z.A0v(getContext(), attributeSet);
        }
        throw new IllegalStateException(A0I(1475, 33, 17) + A1I());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C4Z c4z = this.A06;
        if (c4z != null) {
            C01864a c01864aA0w = c4z.A0w(layoutParams);
            if (A19[1].length() != 32) {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[3] = "4uZ9QAUZcjEo06EXHPHPN1";
            strArr[0] = "ePNmh1lbEA";
            return c01864aA0w;
        }
        throw new IllegalStateException(A0I(1475, 33, 17) + A1I());
    }

    public C4N getAdapter() {
        return this.A04;
    }

    @Override // android.view.View
    public int getBaseline() {
        C4Z c4z = this.A06;
        if (c4z != null) {
            int iA0V = c4z.A0V();
            if (A19[1].length() != 32) {
                throw new RuntimeException();
            }
            A19[1] = "WUntfQVcja1qFzj09nDprclvV6sI7lKs";
            return iA0V;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        C4Q c4q = this.A0e;
        if (c4q == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        return c4q.onGetChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.A0B;
    }

    public YR getCompatAccessibilityDelegate() {
        return this.A09;
    }

    public C4V getItemAnimator() {
        return this.A05;
    }

    public C4Z getLayoutManager() {
        return this.A06;
    }

    public int getMaxFlingVelocity() {
        return this.A0x;
    }

    public int getMinFlingVelocity() {
        return this.A0y;
    }

    public long getNanoTime() {
        if (A1E) {
            return System.nanoTime();
        }
        return 0L;
    }

    @Nullable
    public AbstractC01884c getOnFlingListener() {
        return this.A0g;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.A0o;
    }

    public C4g getRecycledViewPool() {
        return this.A0r.A0H();
    }

    public int getScrollState() {
        return this.A0W;
    }

    private C01572w getScrollingChildHelper() {
        if (this.A0d == null) {
            this.A0d = new C01572w(this);
        }
        return this.A0d;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().A05();
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.A0F;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().A06();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0U = 0;
        boolean z = true;
        this.A0F = true;
        if (!this.A0D || isLayoutRequested()) {
            z = false;
        }
        this.A0D = z;
        C4Z c4z = this.A06;
        if (c4z != null) {
            c4z.A1N(this);
        }
        this.A0K = false;
        if (A1E) {
            this.A03 = C4A.A07.get();
            if (this.A03 == null) {
                this.A03 = new C4A();
                Display displayA04 = C3E.A04(this);
                float f = 60.0f;
                if (!isInEditMode() && displayA04 != null) {
                    float refreshRate = displayA04.getRefreshRate();
                    String[] strArr = A19;
                    if (strArr[2].length() == strArr[7].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A19;
                    strArr2[3] = "HPKMSTrO6rgllPECADdom7";
                    strArr2[0] = "yPSN9KqlOS";
                    if (refreshRate >= 30.0f) {
                        f = refreshRate;
                    }
                }
                this.A03.A00 = (long) (1.0E9f / f);
                C4A.A07.set(this.A03);
            }
            this.A03.A09(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C4A c4a;
        super.onDetachedFromWindow();
        C4V c4v = this.A05;
        if (c4v != null) {
            c4v.A0I();
        }
        A1S();
        this.A0F = false;
        C4Z c4z = this.A06;
        if (c4z != null) {
            c4z.A1U(this, this.A0r);
        }
        this.A0w.clear();
        removeCallbacks(this.A0k);
        this.A0t.A07();
        if (A1E && (c4a = this.A03) != null) {
            c4a.A0A(this);
            this.A03 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.A0v.size();
        for (int i = 0; i < size; i++) {
            this.A0v.get(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.4Z r0 = r6.A06
            r5 = 0
            if (r0 != 0) goto L6
            return r5
        L6:
            boolean r3 = r6.A0I
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 1
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 32
            if (r1 == r0) goto L1b
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L1b:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "hfCCVZ"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "6Rxn0wTGDCgs"
            r0 = 7
            r2[r0] = r1
            if (r3 == 0) goto L2a
            return r5
        L2a:
            int r1 = r7.getAction()
            r0 = 8
            if (r1 != r0) goto L6b
            int r0 = r7.getSource()
            r0 = r0 & 2
            if (r0 == 0) goto L70
            com.facebook.ads.redexgen.X.4Z r0 = r6.A06
            boolean r0 = r0.A25()
            if (r0 == 0) goto L6e
            r0 = 9
            float r0 = r7.getAxisValue(r0)
            float r0 = -r0
        L49:
            com.facebook.ads.redexgen.X.4Z r1 = r6.A06
            boolean r1 = r1.A24()
            if (r1 == 0) goto L6c
            r1 = 10
            float r1 = r7.getAxisValue(r1)
        L57:
            r3 = 0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L60
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 == 0) goto L6b
        L60:
            float r2 = r6.A0L
            float r2 = r2 * r1
            int r2 = (int) r2
            float r1 = r6.A0M
            float r1 = r1 * r0
            int r0 = (int) r1
            r6.A13(r2, r0, r7)
        L6b:
            return r5
        L6c:
            r1 = 0
            goto L57
        L6e:
            r0 = 0
            goto L49
        L70:
            int r4 = r7.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.E9.A19
            r0 = 5
            r1 = r1[r0]
            r0 = 2
            char r1 = r1.charAt(r0)
            r0 = 89
            if (r1 == r0) goto L98
            r4 = r4 & r3
            if (r4 == 0) goto Lb0
        L87:
            r0 = 26
            float r1 = r7.getAxisValue(r0)
            com.facebook.ads.redexgen.X.4Z r0 = r6.A06
            boolean r0 = r0.A25()
            if (r0 == 0) goto La3
            float r0 = -r1
            r1 = 0
            goto L57
        L98:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.E9.A19
            java.lang.String r1 = "SrYzqcFycO4E61WX0CCI79FBiQDWLxq8"
            r0 = 5
            r2[r0] = r1
            r4 = r4 & r3
            if (r4 == 0) goto Lb0
            goto L87
        La3:
            com.facebook.ads.redexgen.X.4Z r0 = r6.A06
            boolean r0 = r0.A24()
            if (r0 == 0) goto Lad
            r0 = 0
            goto L57
        Lad:
            r0 = 0
            r1 = 0
            goto L57
        Lb0:
            r0 = 0
            r1 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0I) {
            return false;
        }
        if (A15(motionEvent)) {
            A0J();
            return true;
        }
        C4Z c4z = this.A06;
        if (c4z == null) {
            return false;
        }
        boolean zA24 = c4z.A24();
        boolean zA25 = this.A06.A25();
        if (this.A0Y == null) {
            this.A0Y = VelocityTracker.obtain();
        }
        this.A0Y.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        String[] strArr = A19;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A19;
        strArr2[3] = "Oz3Y31ex0QABqFtFM6aXix";
        strArr2[0] = "OpGO9pAa6R";
        if (actionMasked == 0) {
            boolean canScrollHorizontally = this.A0n;
            if (canScrollHorizontally) {
                this.A0n = false;
            }
            this.A0V = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.A0S = x;
            this.A0Q = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.A0T = y;
            this.A0R = y;
            if (this.A0W == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.A15;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = 0;
            if (zA24) {
                i = 0 | 1;
            }
            if (zA25) {
                i |= 2;
            }
            A1x(i, 0);
        } else if (actionMasked == 1) {
            this.A0Y.clear();
            A1Y(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.A0V);
            if (iFindPointerIndex < 0) {
                Log.e(A0I(1370, 12, 79), A0I(1063, 46, 50) + this.A0V + A0I(124, 45, 46));
                return false;
            }
            int y2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int index = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.A0W != 1) {
                int i2 = y2 - this.A0Q;
                int actionIndex2 = index - this.A0R;
                int action = 0;
                if (zA24 && Math.abs(i2) > this.A0X) {
                    this.A0S = y2;
                    action = 1;
                }
                if (zA25 && Math.abs(actionIndex2) > this.A0X) {
                    this.A0T = index;
                    action = 1;
                }
                if (action != 0) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            A0J();
        } else if (actionMasked == 5) {
            this.A0V = motionEvent.getPointerId(actionIndex);
            int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.A0S = x2;
            this.A0Q = x2;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.A0T = y3;
            this.A0R = y3;
        } else if (actionMasked == 6) {
            A0n(motionEvent);
        }
        return this.A0W == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C01372b.A01(A0I(1330, 11, 86));
        A0Y();
        C01372b.A00();
        this.A0D = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        if (r3 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c7, code lost:
    
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        if (r3 != false) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (A1v()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            classLoader = getContext().getClassLoader();
        }
        Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
        if (!(state instanceof RecyclerView$SavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        this.A0j = (RecyclerView$SavedState) state;
        super.onRestoreInstanceState(this.A0j.A02());
        if (this.A06 != null && this.A0j.A00 != null) {
            this.A06.A1w(this.A0j.A00);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        RecyclerView$SavedState recyclerView$SavedState = new RecyclerView$SavedState(super.onSaveInstanceState());
        RecyclerView$SavedState state = this.A0j;
        if (state != null) {
            recyclerView$SavedState.A03(state);
        } else {
            C4Z c4z = this.A06;
            if (c4z != null) {
                recyclerView$SavedState.A00 = c4z.A1p();
            } else {
                recyclerView$SavedState.A00 = null;
            }
        }
        return new WrappedParcelable(recyclerView$SavedState);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            A0f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0211  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.E9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        AbstractC02024r abstractC02024rA0F = A0F(view);
        if (abstractC02024rA0F != null) {
            if (abstractC02024rA0F.A0e()) {
                abstractC02024rA0F.A0P();
            } else if (!abstractC02024rA0F.A0h()) {
                throw new IllegalArgumentException(A0I(219, 75, 37) + abstractC02024rA0F + A1I());
            }
        }
        view.clearAnimation();
        A1j(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.A06.A1f(this, this.A0s, view, view2) && view2 != null) {
            A0p(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.A06.A1d(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.A13.size();
        for (int i = 0; i < size; i++) {
            this.A13.get(i);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.A0O == 0 && !this.A0I) {
            super.requestLayout();
        } else {
            this.A0J = true;
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        C4Z c4z = this.A06;
        if (c4z == null) {
            Log.e(A0I(1370, 12, 79), A0I(834, 90, 71));
            return;
        }
        if (this.A0I) {
            return;
        }
        boolean zA24 = c4z.A24();
        boolean canScrollHorizontal = this.A06.A25();
        if (zA24 || canScrollHorizontal) {
            if (!zA24) {
                i = 0;
            }
            A13(i, canScrollHorizontal ? i2 : 0, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w(A0I(1370, 12, 79), A0I(1382, 93, 90));
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (A18(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(YR yr) {
        this.A09 = yr;
        C3E.A0B(this, this.A09);
    }

    public void setAdapter(C4N c4n) {
        setLayoutFrozen(false);
        A0q(c4n, false, true);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(C4Q c4q) {
        if (c4q == this.A0e) {
            return;
        }
        this.A0e = c4q;
        setChildrenDrawingOrderEnabled(this.A0e != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.A0B) {
            A0f();
        }
        this.A0B = z;
        super.setClipToPadding(z);
        if (this.A0D) {
            requestLayout();
        }
    }

    public void setHasFixedSize(boolean z) {
        this.A0E = z;
    }

    public void setItemAnimator(C4V c4v) {
        C4V c4v2 = this.A05;
        if (c4v2 != null) {
            c4v2.A0I();
            this.A05.A0B(null);
        }
        this.A05 = c4v;
        C4V c4v3 = this.A05;
        if (c4v3 != null) {
            C4T c4t = this.A0f;
            if (A19[1].length() != 32) {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[3] = "lbql160khUomfa8gG92Y7q";
            strArr[0] = "AtGY6u7EZb";
            c4v3.A0B(c4t);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.A0r.A0Q(i);
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.A0I) {
            A1q(A0I(PointerIconCompat.TYPE_GRABBING, 42, 85));
            if (!z) {
                this.A0I = false;
                if (this.A0J && this.A06 != null && this.A04 != null) {
                    requestLayout();
                }
                this.A0J = false;
                return;
            }
            long now = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(now, now, 3, 0.0f, 0.0f, 0));
            this.A0I = true;
            this.A0n = true;
            A1S();
        }
    }

    public void setLayoutManager(C4Z c4z) {
        if (c4z == this.A06) {
            return;
        }
        A1S();
        if (this.A06 != null) {
            C4V c4v = this.A05;
            if (c4v != null) {
                c4v.A0I();
            }
            this.A06.A1I(this.A0r);
            this.A06.A1G(this.A0r);
            this.A0r.A0P();
            if (this.A0F) {
                this.A06.A1U(this, this.A0r);
            }
            this.A06.A1P(null);
            this.A06 = null;
        } else {
            this.A0r.A0P();
        }
        this.A01.A0B();
        this.A06 = c4z;
        if (c4z != null) {
            E9 e9 = c4z.A03;
            if (A19[1].length() != 32) {
                throw new RuntimeException();
            }
            String[] strArr = A19;
            strArr[6] = "5zwSvF43vthb6lIFeaOoDRJ244Dq07FI";
            strArr[4] = "COyIsU8he0MLuT7wFa9x9SZ5A7LzgdfA";
            if (e9 == null) {
                this.A06.A1P(this);
                if (this.A0F) {
                    this.A06.A1N(this);
                }
            } else {
                throw new IllegalArgumentException(A0I(ErrorMessages.ERROR_WEB_MALFORMED_URL, 14, 88) + c4z + A0I(59, 39, 9) + c4z.A03.A1I());
            }
        }
        this.A0r.A0O();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().A04(z);
    }

    public void setOnFlingListener(@Nullable AbstractC01884c abstractC01884c) {
        this.A0g = abstractC01884c;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC01904e abstractC01904e) {
        this.A0i = abstractC01904e;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.A0o = z;
    }

    public void setRecycledViewPool(C4g c4g) {
        this.A0r.A0Z(c4g);
    }

    public void setRecyclerListener(InterfaceC01934i interfaceC01934i) {
        this.A07 = interfaceC01934i;
    }

    public void setScrollState(int i) {
        if (i == this.A0W) {
            return;
        }
        this.A0W = i;
        if (i != 2) {
            A0V();
        }
        A0k(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i != 1) {
                Log.w(A0I(1370, 12, 79), A0I(1937, 47, 26) + i + A0I(198, 21, 121));
            } else {
                this.A0X = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.A0X = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC02004p abstractC02004p) {
        this.A0r.A0a(abstractC02004p);
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().A0A(i);
    }

    @Override // android.view.View, com.facebook.ads.redexgen.X.InterfaceC01562v
    public final void stopNestedScroll() {
        getScrollingChildHelper().A02();
    }
}
