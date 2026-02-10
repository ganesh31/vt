package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;

/* renamed from: com.facebook.ads.redexgen.X.Tp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0808Tp implements com.facebook.ads.Ad, NativeAdBaseApi, Repairable, J6 {
    public static C6M A0k;
    public static byte[] A0l;
    public static String[] A0m = {"Bl7Z7O36thNMsAQG86cT5hXAswukL2TU", "w0l3kgVUfrf8f1EzcfbBJ9JqF1JIQyF1", "3FYeVZ4P9Hva0brxRfDXnSutu97odoaf", "TkemScCQ72wM3yeu7V5OcaIZTlgQuG0T", "aV5nfdXEnoj7uvLi", "brDFWAS69jf159nGVdOYVvf", "WGIwYSb5Wjcv", "W7skGFSknqdZoaqu210O1mF"};
    public static final String A0n;
    public static final WeakHashMap<View, WeakReference<C0808Tp>> A0o;
    public long A00;

    @Nullable
    public Drawable A01;

    @Nullable
    public View.OnTouchListener A02;

    @Nullable
    public View A03;

    @Nullable
    public View A04;

    @Nullable
    public View A05;

    @Nullable
    public View A06;

    @Nullable
    public NativeAdLayout A07;
    public EnumC01090z A08;

    @Nullable
    public C0966Zx A09;

    @Nullable
    public C0433Er A0A;

    @Nullable
    public ZU A0B;

    @Nullable
    public C6S A0C;

    @Nullable
    public C8B A0D;
    public EnumC0532Is A0E;

    @Nullable
    public ViewOnClickListenerC0810Tr A0F;

    @Nullable
    public InterfaceC0807To A0G;

    @Nullable
    public J0 A0H;
    public J1 A0I;
    public JF A0J;

    @Nullable
    public MB A0K;

    @Nullable
    public N8 A0L;

    @Nullable
    @DoNotStrip
    public OM A0M;

    @Nullable
    public C0685Ov A0N;

    @Nullable
    @DoNotStrip
    public Q9 A0O;

    @Nullable
    @DoNotStrip
    public Q9 A0P;

    @Nullable
    public QA A0Q;

    @Nullable
    public QA A0R;

    @Nullable
    public String A0S;

    @Nullable
    public String A0T;
    public WeakReference<YM> A0U;

    @Nullable
    public WeakReference<Q9> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    @Nullable
    public C0976a7 A0a;
    public final C6M A0b;
    public final C0896Xc A0c;

    @Nullable
    public final InterfaceC0537Ix A0d;
    public final J8 A0e;
    public final LD A0f;
    public final String A0g;
    public final String A0h;
    public final List<View> A0i;
    public volatile boolean A0j;

    public static String A0W(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0l, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0d() {
        A0l = new byte[]{Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.KEEP_ALIVE, -100, -107, -108, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MAILBOX_OPEN, -72, -71, -75, -70, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -28, -27, -25, 10, Ev3Constants.Opcode.FILENAME, 20, 21, 26, Ev3Constants.Opcode.FILENAME, 18, 21, 7, 10, 11, 10, Ev3Constants.Opcode.STRINGS, -96, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, -99, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.SELECT8, -99, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.OUTPUT_READY, -99, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.SELECT8, -99, -96, Ev3Constants.Opcode.ARRAY_WRITE, -66, -67, -15, -32, -27, -31, -22, -33, -31, Ev3Constants.Opcode.READ32, -31, -16, -13, -21, -18, -25, -105, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -70, -67, -74, -75, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_NEQ16, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.JR_NEQ16, -98, -74, -75, -70, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 127, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, -32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE32, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ8, -69, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.JR_GTEQ32, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_REMOVE, -34, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.BP0, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, -33, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_TEST, -19, -20, -15, -23, -34, -15, -19, -1, Ev3Constants.Opcode.OUTPUT_READ, -18, -9, -6, Ev3Constants.Opcode.OUTPUT_READ, -15, -21, -9, -10, Ev3Constants.Opcode.OUTPUT_READ, -15, -5, Ev3Constants.Opcode.OUTPUT_READ, -15, -5, Ev3Constants.Opcode.OUTPUT_READ, -11, -15, -5, -5, -15, -10, -17, -74, -73, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, -31, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, -104, -71, -31, -33, -32, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MAILBOX_READY, -34, Ev3Constants.Opcode.MAILBOX_TEST, -30, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, -29, Ev3Constants.Opcode.BP_SET, -97, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SELECT32, 127, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.SELECT32, -75, -97, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.SELECT32, -97, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, -97, Ev3Constants.Opcode.OUTPUT_RESET, -73, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.SELECT32, -75, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.SELECT32, -97, Ev3Constants.Opcode.SELECT32, -108, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STOP, -75, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.SELECT32, 127, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.SELECT32, -97, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.WRITEF, -30, -11, -22, -9, -26, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -30, -27, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -27, -26, -12, -11, -13, -16, -6, -26, -27, Ev3Constants.Opcode.MATH, -96, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, -75, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.SELECTF, -96, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -96, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STOP, -32, -13, -17, 1, Ev3Constants.Opcode.OUTPUT_READY, -21, -10, -4, -17, -21, -18, 3, Ev3Constants.Opcode.OUTPUT_READY, -4, -17, -15, -13, -3, -2, -17, -4, -17, -18, Ev3Constants.Opcode.OUTPUT_READY, 1, -13, -2, -14, Ev3Constants.Opcode.OUTPUT_READY, -21, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MAILBOX_OPEN, -21, -2, -13, 0, -17, Ev3Constants.Opcode.READF, -18, -72, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.READF, -1, -2, -7, Ev3Constants.Opcode.OUTPUT_READY, -1, -8, -4, -17, -15, -13, -3, -2, -17, -4, -13, -8, -15, Ev3Constants.Opcode.OUTPUT_READY, -21, -8, -18, Ev3Constants.Opcode.OUTPUT_READY, -6, -4, -7, -19, -17, -17, -18, -13, -8, -15, -72, Ev3Constants.Opcode.MATH, -96, -100, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_TEST, -100, -98, -96, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, -100, Ev3Constants.Opcode.OUTPUT_TEST, -100, -101, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -96, Ev3Constants.Opcode.OUTPUT_POSITION, -97, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_POSITION, -97, -96, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.TIMER_WAIT, -104, Ev3Constants.Opcode.OUTPUT_POSITION, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -100, Ev3Constants.Opcode.JR_GTEQ8, -101, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.KEEP_ALIVE, -28, -23, -32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MAILBOX_WRITE, -29, Ev3Constants.Opcode.KEEP_ALIVE, -34, -33, -28, Ev3Constants.Opcode.KEEP_ALIVE, -29, -27, -32, -32, -33, -30, -28, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, -98, -104, Ev3Constants.Opcode.OUTPUT_POLARITY, -96, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.KEEP_ALIVE, -98, -97, -99, -102, Ev3Constants.Opcode.OUTPUT_POWER, -107, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, -108, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SPEED, -105, -102, Ev3Constants.Opcode.JR_LTEQF, -102, 7, 10, -4, -1, Ev3Constants.Opcode.MAILBOX_READY, -1, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, -69, -2, -4, 7, 7, 0, -1, -69, 8, 10, 13, 0, -69, 15, 3, -4, 9, -69, 10, 9, -2, 0, -17, -30, -11, -22, -9, -26};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0f(View view, View view2, List<View> list, boolean z) {
        InterfaceC0807To interfaceC0807To;
        if (!A0q()) {
            this.A0c.A0E().AE3();
        }
        if (view == null) {
            String strA0W = A0W(255, 19, 68);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W);
            }
            throw new IllegalArgumentException(strA0W);
        }
        if (list == null || list.size() == 0) {
            String strA0W2 = A0W(171, 30, 64);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W2);
            }
            throw new IllegalArgumentException(strA0W2);
        }
        C0976a7 c0976a7A0C = A0C();
        if (c0976a7A0C == null) {
            String strA0W3 = A0W(20, 13, 126);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W3);
            }
            Log.e(A0n, strA0W3);
            JA ja = new JA(AdErrorType.NATIVE_AD_IS_NOT_LOADED, strA0W3);
            A11().A0E().A2b(LC.A01(this.A00), ja.A03().getErrorCode(), ja.A04());
            if (!IK.A24(this.A0c) || (interfaceC0807To = this.A0G) == null) {
                return;
            }
            interfaceC0807To.AAv(ja);
            return;
        }
        String str = this.A0T;
        boolean z2 = view instanceof FrameLayout;
        String[] strArr = A0m;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[0] = "EctJGKY0XxsuqG0UQd3u1zsk6i1LiKEB";
        strArr2[2] = "xfmrtxxFdZMJNwdY4ICwqytBKlocc6OO";
        if (z2 && str != null) {
            A0g((FrameLayout) view, str);
        }
        NativeAdLayout nativeAdLayout = this.A07;
        if (nativeAdLayout != null) {
            ((Y5) nativeAdLayout.getNativeAdLayoutApi()).A02();
        }
        YM ym = this.A0U.get();
        if (ym != null && c0976a7A0C.A08() == 1) {
            ym.A03(LT.AN_INFO_ICON);
        }
        if (view2 == null) {
            if (this.A0J == JF.A05) {
                AdErrorType adErrorType = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
                String strA0W4 = A0W(234, 21, 66);
                JA ja2 = new JA(adErrorType, strA0W4);
                A11().A0E().A2b(LC.A01(this.A00), ja2.A03().getErrorCode(), ja2.A04());
                InterfaceC0807To interfaceC0807To2 = this.A0G;
                if (interfaceC0807To2 != null) {
                    interfaceC0807To2.AAv(ja2);
                }
                if (AdInternalSettings.isDebugBuild()) {
                    Log.e(A0n, strA0W4);
                    return;
                }
                return;
            }
            AdErrorType adErrorType2 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
            String strA0W5 = A0W(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, 33, 96);
            JA ja3 = new JA(adErrorType2, strA0W5);
            A11().A0E().A2b(LC.A01(this.A00), ja3.A03().getErrorCode(), ja3.A04());
            InterfaceC0807To interfaceC0807To3 = this.A0G;
            if (interfaceC0807To3 != null) {
                interfaceC0807To3.AAv(ja3);
            }
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0n, strA0W5);
                return;
            }
            return;
        }
        boolean z3 = (view2 instanceof AdNativeComponentView) && ((AdNativeComponentView) view2).getAdContentsView() != null;
        boolean z4 = z && (view2 instanceof ImageView);
        if (!z3 && !z4) {
            if (this.A0G != null) {
                JA ja4 = new JA(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0W(510, 31, 72));
                A11().A0E().A2b(LC.A01(this.A00), ja4.A03().getErrorCode(), ja4.A04());
                this.A0G.AAv(ja4);
                return;
            }
            return;
        }
        if (this.A04 != null) {
            Log.w(A0n, A0W(274, 80, 22));
            String[] strArr3 = A0m;
            if (strArr3[7].length() != strArr3[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0m;
            strArr4[7] = "Yitqb4l5O5wHhToyiUZG328";
            strArr4[5] = "n4uNZUYEyoiQJdMJgH58rRy";
            unregisterView();
        }
        if (A0o.containsKey(view) && A0o.get(view).get() != null) {
            Log.w(A0n, A0W(397, 75, 98));
            A0o.get(view).get().unregisterView();
        }
        this.A0F = new ViewOnClickListenerC0810Tr(this, this.A0c, null);
        this.A04 = view;
        this.A06 = view2;
        if (view instanceof ViewGroup) {
            this.A0K = new MB(this.A0c, new C0814Tv(this));
            ((ViewGroup) view).addView(this.A0K);
        }
        if (c0976a7A0C.A0U()) {
            this.A0O = new C0813Tu(this);
            this.A0Q = new QA(view, 1, new WeakReference(this.A0O), this.A0c);
            this.A0Q.A0Y(false);
            this.A0Q.A0X(c0976a7A0C.A09());
            this.A0Q.A0U();
            this.A0c.A0E().A9q();
        }
        ArrayList arrayList = new ArrayList(list);
        View view3 = this.A05;
        if (view3 != null) {
            arrayList.add(view3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A1K((View) it.next());
        }
        int iA00 = A00();
        this.A0P = new C0812Tt(this, view2, z4, c0976a7A0C);
        if (view2 instanceof AdNativeComponentView) {
            this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
        } else {
            this.A03 = view2;
        }
        if (IK.A1Q(this.A0c)) {
            String strA1B = A1B();
            InterfaceC0526Im interfaceC0526ImA0A = A11().A0A();
            View view4 = this.A03;
            if (strA1B == null) {
                strA1B = A0W(0, 0, 21);
            }
            interfaceC0526ImA0A.AFq(view4, strA1B, this.A03 instanceof PH, true);
        }
        this.A0R = new QA(this.A03, iA00, A03(), true, new WeakReference(this.A0P), this.A0c);
        this.A0R.A0Y(!A0q());
        this.A0R.A0W(A01());
        this.A0R.A0X(A02());
        View view5 = this.A03;
        if (view5 instanceof C0637My) {
            ((C0637My) view5).A06(this.A0R);
        }
        this.A09 = new C0966Zx(this.A0c, new C0809Tq(this, null), this.A0R, this.A0a);
        this.A09.A0D(arrayList);
        A0o.put(view, new WeakReference<>(this));
        if (Build.VERSION.SDK_INT < 18 || !IK.A10(this.A0c)) {
            return;
        }
        this.A0L = new N8();
        this.A0L.A0C(this.A0g);
        this.A0L.A0B(this.A0c.getPackageName());
        this.A0L.A0A(this.A0R);
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null && c0976a7.A0E().A03() > 0) {
            AnonymousClass11 anonymousClass11A0E = this.A0a.A0E();
            this.A0L.A08(anonymousClass11A0E.A03(), anonymousClass11A0E.A04());
        }
        C8B c8b = this.A0D;
        if (c8b != null) {
            this.A0L.A09(c8b.A0C());
        } else {
            C0433Er c0433Er = this.A0A;
            if (c0433Er != null && c0433Er.A0G() != null) {
                this.A0L.A09(this.A0A.A0G().A0C());
            }
        }
        View view6 = this.A04;
        String[] strArr5 = A0m;
        if (strArr5[4].length() != strArr5[6].length()) {
            String[] strArr6 = A0m;
            strArr6[4] = "DFdj5aRKmThGOYGM";
            strArr6[6] = "4rU7VADNdisg";
            view6.getOverlay().add(this.A0L);
            return;
        }
        String[] strArr7 = A0m;
        strArr7[7] = "HovrQjOKGOU1glve9p8eAJs";
        strArr7[5] = "lnqkcQfVF9X2NaZpGo2NogE";
        view6.getOverlay().add(this.A0L);
    }

    static {
        A0d();
        A0n = C0808Tp.class.getSimpleName();
        A0o = new WeakHashMap<>();
    }

    public C0808Tp(Context context, String str, @Nullable InterfaceC0537Ix interfaceC0537Ix, boolean z) {
        this.A0h = UUID.randomUUID().toString();
        this.A0J = JF.A05;
        this.A0E = EnumC0532Is.A04;
        this.A08 = EnumC01090z.A03;
        this.A0U = new WeakReference<>(null);
        this.A0i = new ArrayList();
        this.A0f = new LD();
        this.A0Z = false;
        this.A0Y = false;
        this.A00 = -1L;
        if (context instanceof C0896Xc) {
            this.A0c = (C0896Xc) context;
        } else if (!z) {
            this.A0c = C5M.A04(context);
        } else {
            this.A0c = C5M.A02(context);
        }
        this.A0c.A0H(this);
        this.A0g = str;
        this.A0d = interfaceC0537Ix;
        C6M c6m = A0k;
        if (c6m != null) {
            this.A0b = c6m;
        } else {
            this.A0b = new C6M(this.A0c);
        }
        this.A05 = new View(context);
        this.A0e = new J8(this.A0c, this);
    }

    public C0808Tp(C0808Tp c0808Tp) {
        this((Context) c0808Tp.A0c, (String) null, c0808Tp.A0d, true);
        this.A0D = c0808Tp.A0D;
        this.A0a = c0808Tp.A0a;
        this.A0B = c0808Tp.A0B;
        this.A0j = true;
        this.A05 = new View(this.A0c);
    }

    public C0808Tp(C0896Xc c0896Xc, C0976a7 c0976a7, @Nullable C8B c8b, @Nullable InterfaceC0537Ix interfaceC0537Ix) {
        this((Context) c0896Xc, (String) null, interfaceC0537Ix, true);
        this.A0a = c0976a7;
        this.A0D = c8b;
        this.A0j = true;
        this.A05 = new View(c0896Xc);
    }

    public C0808Tp(C0896Xc c0896Xc, C0976a7 c0976a7, @Nullable C8B c8b, InterfaceC0537Ix interfaceC0537Ix, @Nullable ZU zu) {
        this(c0896Xc, c0976a7, c8b, interfaceC0537Ix);
        this.A0B = zu;
    }

    private int A00() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A04();
        }
        C0433Er c0433Er = this.A0A;
        if (c0433Er == null || c0433Er.A0G() == null) {
            return 1;
        }
        return this.A0A.A0G().A04();
    }

    private int A01() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A07();
        }
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null) {
            int iA0C = c0976a7.A0C();
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "EUscbuPuA5cZxxPx7y6ncGc";
            strArr2[5] = "07NrZ6juCFttxvE5hiFlF8c";
            return iA0C;
        }
        C0433Er c0433Er = this.A0A;
        if (c0433Er != null && c0433Er.A0G() != null) {
            return this.A0A.A0G().A07();
        }
        return 0;
    }

    private int A02() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A08();
        }
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null) {
            int iA0D = c0976a7.A0D();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "wlXrbCoONy6aNPfJSLZ4JGG9g8lWOQWJ";
            strArr2[3] = "zMDzXw8vWIk5v34E7N5RdIcOKoPIh5je";
            return iA0D;
        }
        C0433Er c0433Er = this.A0A;
        String[] strArr3 = A0m;
        if (strArr3[4].length() != strArr3[6].length()) {
            String[] strArr4 = A0m;
            strArr4[7] = "IJhE7OuQr9AUmHg0gZAU0NE";
            strArr4[5] = "Tpbr9nnLmrgR8Cas3OKWnYo";
            if (c0433Er == null) {
                return 1000;
            }
        } else {
            String[] strArr5 = A0m;
            strArr5[0] = "x7i9CQzVOJPdqJX1dHOWNRL80PPtBuUS";
            strArr5[2] = "xh5QtfSCbDAINUU48h4MV8p0ljd4aaCa";
            if (c0433Er == null) {
                return 1000;
            }
        }
        if (c0433Er.A0G() != null) {
            return this.A0A.A0G().A08();
        }
        return 1000;
    }

    private int A03() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A09();
        }
        C0433Er c0433Er = this.A0A;
        if (c0433Er == null || c0433Er.A0G() == null) {
            return 0;
        }
        return this.A0A.A0G().A09();
    }

    public static Drawable A05(C0896Xc c0896Xc, Bitmap bitmap, boolean z, @Nullable String str) {
        BitmapDrawable bitmapDrawableA00;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c0896Xc.getResources(), bitmap);
        if (z && (bitmapDrawableA00 = C0684Ou.A00(c0896Xc, str)) != null) {
            Drawable iconViewDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawableA00});
            return iconViewDrawable;
        }
        return bitmapDrawable;
    }

    public static NativeAdBase A0A(Context context, String str, String str2) throws JB {
        JF jfA00 = JK.A00(str2);
        if (jfA00 != null) {
            JF jf = JF.A04;
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "9sjWaS9CbZxjWOFrlYfgckD2h0ahWze6";
            strArr2[2] = "CgLfFBC4KJYZcdRIWMiGUMQeYT9XpqO1";
            if (jfA00 == jf) {
                return new NativeBannerAd(context, str);
            }
            JF template = JF.A05;
            if (jfA00 == template) {
                return new NativeAd(context, str);
            }
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(33, 34, 20), jfA00));
        }
        throw new JB(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(105, 50, 63), str2));
    }

    @Nullable
    private final C0976a7 A0C() {
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null && c0976a7.A0T()) {
            return c0976a7;
        }
        return null;
    }

    private AnonymousClass11 A0F() {
        return A0G(false);
    }

    private AnonymousClass11 A0G(boolean z) {
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null && c0976a7.A0T()) {
            if (z) {
                this.A0a.A0I();
            }
            C0976a7 c0976a72 = this.A0a;
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "bGIdjP48JCmqHZjd8yMcvy0";
            strArr2[5] = "TixE3qv3ULKos9kbBUakVg1";
            return c0976a72.A0E();
        }
        return new AnonymousClass11();
    }

    public static InterfaceC0537Ix A0K() {
        return new C0811Ts();
    }

    public static C0808Tp A0L(NativeAdBaseApi nativeAdBaseApi) {
        if (nativeAdBaseApi instanceof Proxy) {
            return (C0808Tp) ((AnonymousClass56) Proxy.getInvocationHandler(nativeAdBaseApi)).A04();
        }
        return (C0808Tp) nativeAdBaseApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final C0538Iy getAdChoicesIcon() {
        return A0F().A0E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public final C0539Iz getAdStarRating() {
        return A0F().A0H();
    }

    private AdPlacementType A0R() {
        if (this.A0J == JF.A05) {
            return AdPlacementType.NATIVE;
        }
        return AdPlacementType.NATIVE_BANNER;
    }

    private void A0Z() {
        for (View v : this.A0i) {
            v.setOnClickListener(null);
            v.setOnTouchListener(null);
            v.setOnLongClickListener(null);
        }
        this.A0i.clear();
    }

    private void A0a() {
        if (!TextUtils.isEmpty(getAdChoicesLinkUrl())) {
            KS.A0E(new KS(), this.A0c, KT.A00(getAdChoicesLinkUrl()), A1B());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0b() {
        this.A0f.A05();
        this.A0e.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0c() {
        QA qa = this.A0Q;
        if (qa != null) {
            qa.A0V();
            this.A0c.A0E().A9r();
            this.A0Q = null;
        }
    }

    public static void A0e(@Nullable Drawable drawable, ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            imageView.setBackground(null);
        } else {
            imageView.setBackgroundDrawable(null);
        }
    }

    private void A0g(FrameLayout frameLayout, String str) {
        C0685Ov c0685Ov = this.A0N;
        if (c0685Ov != null) {
            frameLayout.removeView(c0685Ov);
        }
        this.A0N = C0684Ou.A01(C5M.A02(this.A0c), str);
        C0685Ov c0685Ov2 = this.A0N;
        if (c0685Ov2 != null) {
            frameLayout.addView(c0685Ov2, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(this.A0N);
        }
    }

    private void A0h(@Nullable C0976a7 c0976a7, boolean z) {
        if (c0976a7 == null) {
            return;
        }
        boolean zEquals = this.A0E.equals(EnumC0532Is.A04);
        String strA0W = A0W(594, 6, 89);
        if (zEquals) {
            AnonymousClass11 anonymousClass11A0E = c0976a7.A0E();
            String clientToken = c0976a7.A6B();
            if (!TextUtils.isEmpty(clientToken)) {
                this.A0b.A0d(new C0522Ii(clientToken, this.A0c.A09()));
            }
            if (anonymousClass11A0E.A0G() != null) {
                C6K c6k = new C6K(anonymousClass11A0E.A0G().getUrl(), anonymousClass11A0E.A0G().getHeight(), anonymousClass11A0E.A0G().getWidth(), c0976a7.A0G(), A0W(594, 6, 89));
                c6k.A00 = this.A0C;
                this.A0b.A0V();
                this.A0b.A0b(c6k);
            }
            if (!this.A0J.equals(JF.A04)) {
                if (anonymousClass11A0E.A0F() != null) {
                    this.A0b.A0b(new C6K(anonymousClass11A0E.A0F().getUrl(), anonymousClass11A0E.A0F().getHeight(), anonymousClass11A0E.A0F().getWidth(), c0976a7.A0G(), A0W(594, 6, 89)));
                }
                List<C0808Tp> listA0H = c0976a7.A0H();
                String[] strArr = A0m;
                if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "BiVeVWtUTguxpSjeMqAkCwQXeKWOVTz4";
                strArr2[3] = "8sdR9nWPZ664Gt9BvBocaDJi5It1hBkX";
                if (listA0H != null) {
                    for (C0808Tp c0808Tp : c0976a7.A0H()) {
                        if (c0808Tp.getAdCoverImage() != null) {
                            this.A0b.A0b(new C6K(c0808Tp.getAdCoverImage().getUrl(), c0808Tp.getAdCoverImage().getHeight(), c0808Tp.getAdCoverImage().getWidth(), c0976a7.A0G(), A0W(594, 6, 89)));
                        }
                    }
                }
                String strA0d = anonymousClass11A0E.A0d();
                if (!TextUtils.isEmpty(strA0d)) {
                    this.A0b.A0a(new C6I(strA0d, c0976a7.A0G(), A0W(594, 6, 89), anonymousClass11A0E.A0A()));
                }
            }
            AbstractC0961Zs abstractC0961ZsA0D = anonymousClass11A0E.A0D();
            if (abstractC0961ZsA0D != null && abstractC0961ZsA0D.A0a()) {
                C6I c6i = new C6I(abstractC0961ZsA0D.A0H(), abstractC0961ZsA0D.A0L(), strA0W);
                c6i.A04 = true;
                c6i.A03 = A0W(0, 5, 0);
                this.A0b.A0X(c6i);
            }
        }
        this.A0b.A0W(new C0815Tw(this, c0976a7, z), new C6F(c0976a7.A0G(), strA0W));
    }

    private void A0i(AnonymousClass12 anonymousClass12) {
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 == null) {
            return;
        }
        c0976a7.A0K(anonymousClass12);
    }

    public static void A0j(NativeAdImageApi nativeAdImageApi, ImageView imageView, C0896Xc c0896Xc) {
        if (nativeAdImageApi != null && imageView != null) {
            new AsyncTaskC0773Sf(imageView, c0896Xc).A05(nativeAdImageApi.getHeight(), nativeAdImageApi.getWidth()).A07(nativeAdImageApi.getUrl());
        }
    }

    private final void A0m(InterfaceC0807To interfaceC0807To) {
        this.A0G = interfaceC0807To;
    }

    private final void A0n(String str) {
        this.A0S = str;
    }

    private void A0o(List<View> list, View view) {
        InterfaceC0537Ix interfaceC0537Ix = this.A0d;
        if (interfaceC0537Ix != null && interfaceC0537Ix.AFE(view)) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                String[] strArr = A0m;
                String str = strArr[7];
                String str2 = strArr[5];
                int i2 = str.length();
                if (i2 != str2.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "SQxDsveS3BVeMl0nUnJayKxDlwKiSRwM";
                strArr2[3] = "CPUPH8uU8pe6dd8URnD7AGDEQ4lKFlLs";
                A0o(list, childAt);
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0p() {
        return A18() == J3.A05 || A18() == J3.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0q() {
        return A0F().A0h();
    }

    public final long A0x() {
        return this.A00;
    }

    @Nullable
    public final C0976a7 A0y() {
        return this.A0a;
    }

    @Nullable
    public final AbstractC0961Zs A0z() {
        return A0F().A0D();
    }

    public final C6M A10() {
        return this.A0b;
    }

    public final C0896Xc A11() {
        return this.A0c;
    }

    @Nullable
    public final ViewOnClickListenerC0810Tr A12() {
        return this.A0F;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* renamed from: A13, reason: merged with bridge method [inline-methods] */
    public final C0538Iy getAdCoverImage() {
        return A0F().A0F();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* renamed from: A14, reason: merged with bridge method [inline-methods] */
    public final C0538Iy getAdIcon() {
        return A0F().A0G();
    }

    @Nullable
    public final InterfaceC0807To A15() {
        return this.A0G;
    }

    @Nullable
    public final J0 A16() {
        return this.A0H;
    }

    public final J1 A17() {
        return this.A0I;
    }

    public final J3 A18() {
        return A0F().A0I();
    }

    public final LD A19() {
        return this.A0f;
    }

    @Nullable
    public final QA A1A() {
        return this.A0R;
    }

    @Nullable
    public final String A1B() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A6B();
    }

    @Nullable
    public final String A1C() {
        return this.A0T;
    }

    @Nullable
    public final String A1D() {
        return A0G(true).A0O();
    }

    @Nullable
    public final String A1E() {
        return A0G(true).A0P();
    }

    @Nullable
    public final String A1F() {
        return A0F().A0c();
    }

    @Nullable
    public final String A1G() {
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 == null || TextUtils.isEmpty(c0976a7.A0E().A0d())) {
            return null;
        }
        return this.A0b.A0S(this.A0a.A0E().A0d());
    }

    @Nullable
    public final List<C0808Tp> A1H() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A0H();
    }

    public final void A1I() {
        if (!C2E.A00(this.A0c.A01()).A0O(this.A0c, false)) {
            A0a();
            return;
        }
        C0896Xc c0896Xc = this.A0c;
        MH mhA01 = MI.A01(c0896Xc, c0896Xc.A09(), A1B(), this.A07);
        if (mhA01 == null) {
            A0a();
        } else {
            ((Y5) this.A07.getNativeAdLayoutApi()).A03(mhA01);
            mhA01.A0K();
        }
    }

    public final void A1J(@Nullable Drawable drawable) {
        this.A01 = drawable;
        A1c(drawable != null, true);
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[4] = "Q96JEqttX0oIb74l";
        strArr2[6] = "mqYIcYUMJzEb";
    }

    public final void A1K(View view) {
        this.A0i.add(view);
        view.setOnClickListener(this.A0F);
        view.setOnTouchListener(this.A0F);
        if (Build.VERSION.SDK_INT >= 18) {
            boolean zA10 = IK.A10(view.getContext());
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "GeTsVetQiODT9yUx";
            strArr2[6] = "UPeG8QvAHkrx";
            if (zA10) {
                view.setOnLongClickListener(this.A0F);
            }
        }
    }

    public final void A1L(View view, ImageView imageView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, imageView, arrayList, true);
    }

    public final void A1M(View view, ImageView imageView, List<View> clickableViews) {
        A0f(view, imageView, clickableViews, true);
    }

    public final void A1N(View view, AdNativeComponentView adNativeComponentView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, adNativeComponentView, arrayList, false);
    }

    public final void A1O(View view, AdNativeComponentView adNativeComponentView, List<View> clickableViews) {
        A0f(view, adNativeComponentView, clickableViews, false);
    }

    public final void A1P(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Y = true;
        }
    }

    public final void A1Q(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Z = true;
        }
    }

    public final void A1R(NativeAdBase nativeAdBase, NativeAdListener nativeAdListener) {
        if (nativeAdListener == null) {
            return;
        }
        A0m(new C0336Ah(nativeAdListener, nativeAdBase));
    }

    public final void A1S(@Nullable NativeAdLayout nativeAdLayout) {
        this.A07 = nativeAdLayout;
    }

    public final void A1T(C0976a7 c0976a7) {
        A0h(c0976a7, true);
        if (this.A0G != null) {
            List<C0808Tp> listA0H = c0976a7.A0H();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "OfB2JsewzcYgCxMvn97l0AOaUV28WOmd";
            strArr2[2] = "fN7XzjPm8qHCAEGwTiZWrbsVWAwnjwvJ";
            if (listA0H != null) {
                C0817Ty c0817Ty = new C0817Ty(this);
                Iterator<C0808Tp> it = c0976a7.A0H().iterator();
                while (it.hasNext()) {
                    it.next().A0i(c0817Ty);
                }
            }
        }
    }

    public final void A1U(@Nullable YM ym) {
        this.A0U = new WeakReference<>(ym);
    }

    public final void A1V(EnumC0532Is enumC0532Is, @Nullable String str, C6S c6s) {
        if (str == null) {
            this.A0c.A0E().A2e();
        } else {
            this.A0c.A0E().A2d();
        }
        this.A00 = System.currentTimeMillis();
        if (this.A0j) {
            AdSettings.IntegrationErrorMode integrationErrorModeA00 = C01271r.A00(this.A0c);
            String strA0W = A0W(564, 30, 115);
            AdSettings.IntegrationErrorMode integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
            if (!integrationErrorMode.equals(integrationErrorModeA00)) {
                JA ja = new JA(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0W(564, 30, 115));
                A11().A0E().A2b(LC.A01(this.A00), ja.A03().getErrorCode(), ja.A04());
                InterfaceC0807To interfaceC0807To = this.A0G;
                if (interfaceC0807To != null) {
                    interfaceC0807To.AAv(ja);
                } else {
                    Log.e(A0W(67, 17, 84), strA0W);
                }
                C02727t c02727t = new C02727t(strA0W);
                A11().A07().A9C(A0W(541, 3, 15), C02717s.A0c, c02727t);
            } else {
                throw new C01321w(strA0W);
            }
        }
        this.A0j = true;
        this.A0E = enumC0532Is;
        if (enumC0532Is.equals(EnumC0532Is.A05)) {
            this.A08 = EnumC01090z.A05;
        }
        this.A0C = c6s;
        C01251p c01251p = new C01251p(this.A0g, this.A0J, A0R(), null, 1);
        c01251p.A05(enumC0532Is);
        c01251p.A06(this.A0S);
        c01251p.A07(this.A0T);
        this.A0A = new C0433Er(this.A0c, c01251p);
        this.A0A.A0O(new C0818Tz(this));
        this.A0A.A0R(str);
    }

    public final void A1W(@Nullable J0 j0) {
        this.A0H = j0;
    }

    public final void A1X(J1 j1) {
        this.A0I = j1;
    }

    public final void A1Y(JF jf) {
        if (!A0q()) {
            if (JF.A04.equals(jf)) {
                C0896Xc c0896Xc = this.A0c;
                String[] strArr = A0m;
                if (strArr[7].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[7] = "er71GFUENUkH6mVEmd80tsw";
                strArr2[5] = "eRFgtOOg0hnVr16Te1PNaNs";
                c0896Xc.A0E().A2h(AdPlacementType.NATIVE_BANNER.toString(), this.A0g);
            } else {
                this.A0c.A0E().A2h(AdPlacementType.NATIVE.toString(), this.A0g);
            }
        }
        this.A0J = jf;
    }

    public final void A1Z(Q9 q9) {
        this.A0V = new WeakReference<>(q9);
    }

    public final void A1a(boolean z) {
        this.A0W = z;
    }

    public final void A1b(boolean z) {
        this.A0X = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1c(boolean r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0808Tp.A1c(boolean, boolean):void");
    }

    public final boolean A1d() {
        return this.A07 == null;
    }

    @Override // com.facebook.ads.redexgen.X.J6
    public final int A6K() {
        View view = this.A06;
        if (view instanceof AdNativeComponentView) {
            View videoView = ((AdNativeComponentView) view).getAdContentsView();
            if (videoView instanceof PH) {
                return ((PH) videoView).getCurrentPosition();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase nativeAdBase) {
        return new J4(this, nativeAdBase);
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        JO.A05(A0W(544, 7, 3), A0W(354, 19, 89), A0W(5, 8, 76));
        if (IK.A1Q(this.A0c)) {
            A11().A0A().AFe(this.A03);
        }
        if (!A0q()) {
            this.A0c.A0E().A2i();
        }
        C0433Er c0433Er = this.A0A;
        if (c0433Er != null) {
            c0433Er.A0T(true);
            this.A0A = null;
        }
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0E.equals(EnumC0532Is.A05)) {
            this.A08 = EnumC01090z.A04;
        }
        this.A0E = EnumC0532Is.A04;
        A0h(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdBodyText() {
        return A0G(true).A0J();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdCallToAction() {
        return A0G(true).A0X();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesImageUrl() {
        if (getAdChoicesIcon() == null) {
            return null;
        }
        C0538Iy adChoicesIcon = getAdChoicesIcon();
        String[] strArr = A0m;
        if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "MRTmAh7YnfwjJHGdoro5GGF";
        strArr2[5] = "5NAjexdbITBZf7E7VHPXfXw";
        return adChoicesIcon.getUrl();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesLinkUrl() {
        return A0F().A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesText() {
        return A0F().A0L();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdHeadline() {
        return A0G(true).A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdLinkDescription() {
        return A0G(true).A0N();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdSocialContext() {
        return A0G(true).A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdTranslation() {
        return A0G(true).A0U();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdUntrimmedBodyText() {
        return A0G(true).A0V();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdvertiserName() {
        return A0G(true).A0W();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C0976a7 c0976a7 = this.A0a;
        if (c0976a7 != null) {
            AnonymousClass11 anonymousClass11A0E = c0976a7.A0E();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "Gk0JtmCCXYpL8dPDyrRdSPBqQO7pSw2M";
            strArr2[3] = "hZFl2ZrFl9W40ZKmdwMt57qcTxbjzHrP";
            C0538Iy nativeAdImage = anonymousClass11A0E.A0F();
            if (nativeAdImage != null) {
                int width = nativeAdImage.getWidth();
                int height = nativeAdImage.getHeight();
                if (height > 0) {
                    return width / height;
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getId() {
        if (!isAdLoaded()) {
            return null;
        }
        String str = this.A0h;
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "iawtn5ImZtHDfKUJHK1ePg9";
        strArr2[5] = "61vZsTsWUXSHOR043CjOsZn";
        return str;
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A0g;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final Drawable getPreloadedIconViewDrawable() {
        C0538Iy c0538IyA0G;
        Bitmap bitmapA0M;
        C0976a7 adapter = this.A0a;
        if (adapter != null && (c0538IyA0G = A0F().A0G()) != null && (bitmapA0M = this.A0b.A0M(c0538IyA0G.getUrl())) != null) {
            C0896Xc c0896XcA11 = A11();
            boolean zA1d = A1d();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "5rXv1LFjMRKkpcU7";
            strArr2[6] = "SFgDKFOuseBk";
            return A05(c0896XcA11, bitmapA0M, zA1d, A1C());
        }
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getPromotedTranslation() {
        return A0G(true).A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getSponsoredTranslation() {
        return A0G(true).A0S();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        C0976a7 c0976a7 = this.A0a;
        return c0976a7 != null && c0976a7.A0S();
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean zA0A = true;
        C0433Er c0433Er = this.A0A;
        if (c0433Er != null) {
            zA0A = c0433Er.A0U();
        } else {
            ZU zu = this.A0B;
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "v5uFzvuQ32LyebguaenlI2Y";
            strArr2[5] = "nsJGpwd0QPZOfVeZMyNRGWR";
            if (zu != null) {
                zA0A = zu.A0A();
            }
        }
        this.A0c.A0E().A4b(zA0A);
        return zA0A;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        C0976a7 c0976a7 = this.A0a;
        return c0976a7 != null && c0976a7.A0T();
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        JO.A05(A0W(558, 6, 14), A0W(373, 24, 23), A0W(551, 7, 7));
        A1V(EnumC0532Is.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C6S(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig nativeLoadAdConfig) {
        JO.A05(A0W(558, 6, 14), A0W(373, 24, 23), A0W(13, 7, 89));
        ((J4) nativeLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        View view = this.A05;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        View view = this.A04;
        if (view != null) {
            view.post(new U0(this));
        }
        String str = A0W(155, 16, 50) + L3.A03(this.A0c, th);
        A11().A0E().A2b(LC.A01(this.A00), 2001, str);
        InterfaceC0807To interfaceC0807To = this.A0G;
        if (interfaceC0807To != null) {
            interfaceC0807To.AAv(new JA(2001, str));
        }
    }

    @Override // com.facebook.ads.Ad
    public final void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        A0n(extraHints.getHints());
        this.A0T = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void unregisterView() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0808Tp.unregisterView():void");
    }
}
