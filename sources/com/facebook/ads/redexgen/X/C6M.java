package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.6M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6M {
    public static AnonymousClass00 A0A;
    public static List<String> A0B;
    public static byte[] A0C;
    public static String[] A0D = {"8gkZjHnxCvZyg7TzwjjGeSdvls9L7Gam", "fcbSC3ja3K2jNylkxCBC51G6bXitMdQ0", "2foOCT", "ocB0m3", "KfMQJM794wt5IuG", "feDb68pnVWWOEqV45c", "KnEa0S3Tnigt4irEXno07XBXpnYxFsFq", "aK1UKkDbG3zR1xh0x3umKxUvmkPLseuR"};
    public static final String A0E;
    public static final Map<String, AnonymousClass06> A0F;
    public static final Map<String, C6O> A0G;
    public long A00;
    public C0522Ii A01;
    public final C6N A03;
    public final C7N A04;
    public final boolean A08;
    public final boolean A09;
    public final Map<String, Bitmap> A07 = Collections.synchronizedMap(new HashMap());
    public final Handler A02 = new Handler(Looper.getMainLooper());
    public final List<Callable<Boolean>> A05 = new ArrayList();
    public final List<Callable<Boolean>> A06 = new ArrayList();

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static AtomicBoolean A0D(ArrayList<Callable<Boolean>> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<Callable<Boolean>> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A0D;
            if (strArr[3].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0D[5] = "";
            if (!zHasNext) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                try {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Boolean bool = (Boolean) ((Future) it2.next()).get();
                        atomicBoolean.set(atomicBoolean.get() && bool != null && bool.booleanValue());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    Log.e(A0E, A08(78, 42, 23), e);
                    atomicBoolean.set(false);
                }
                return atomicBoolean;
            }
            arrayList2.add(LQ.A02().submit(it.next()));
        }
    }

    public static void A0F() {
        A0C = new byte[]{Ev3Constants.Opcode.INFO, -127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 127, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, -105, -101, Ev3Constants.Opcode.JR_LTF, -105, Ev3Constants.Opcode.JR_GT16, -104, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MEMORY_WRITE, -128, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.UI_WRITE, -127, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_TEST, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POSITION, -70, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -75, -72, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, 127, -99, -97, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -99, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -96, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT32, -103, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_READ, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_FALSE, -104, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_DRAW, -106, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.KEEP_ALIVE, -104, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_WAIT, -108, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_READ, -67, -69, -66, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_WRITE, -73, -67, -68, -106, -67, -67, -71, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, -127, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_DRAW, -128, Ev3Constants.Opcode.BP0, -101, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READY, -104, -105, Ev3Constants.Opcode.BP0, -24, -21, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, -27, -24, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_OPEN, -19, -30, -26, -34, Ev3Constants.Opcode.MAILBOX_OPEN, -26, -20, -96, -107, -100, Ev3Constants.Opcode.OUTPUT_POWER};
    }

    static {
        A0F();
        A0E = C6M.class.getSimpleName();
        A0F = Collections.synchronizedMap(new HashMap());
        A0G = Collections.synchronizedMap(new HashMap());
    }

    public C6M(C7N c7n) {
        this.A04 = c7n;
        this.A03 = C6N.A06(c7n.A01());
        this.A08 = IK.A27(c7n);
        this.A09 = IK.A2F(c7n, C0710Pu.A03());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.07] */
    public static synchronized AnonymousClass00 A03(C0895Xb c0895Xb) {
        if (A0A == null) {
            A0A = AnonymousClass01.A00(c0895Xb, new Object() { // from class: com.facebook.ads.redexgen.X.07
                public int A00;
                public int A01;
                public boolean A02;
                public boolean A03;
                public boolean A04;

                public final AnonymousClass07 A00(int i) {
                    this.A00 = i;
                    return this;
                }

                public final AnonymousClass07 A01(int i) {
                    this.A01 = i;
                    return this;
                }

                public final AnonymousClass07 A02(boolean z) {
                    this.A02 = z;
                    return this;
                }

                public final AnonymousClass07 A03(boolean z) {
                    this.A03 = z;
                    return this;
                }

                public final AnonymousClass07 A04(boolean z) {
                    this.A04 = z;
                    return this;
                }

                public final AnonymousClass08 A05() {
                    return new AnonymousClass08(this.A00, this.A02, this.A01, this.A03, this.A04);
                }
            }.A00(IK.A05(c0895Xb)).A02(c0895Xb.A04().A8f()).A01(-1).A03(IK.A0l(c0895Xb)).A04(IK.A2E(c0895Xb)).A05(), A05(c0895Xb));
        }
        return A0A;
    }

    public static AnonymousClass06 A04(C7N c7n, String str) {
        AnonymousClass06 anonymousClass06 = A0F.get(str);
        if (C6P.A06(c7n) && anonymousClass06 != null) {
            AnonymousClass06 storedCacheData = new AnonymousClass06(anonymousClass06);
            return storedCacheData;
        }
        AnonymousClass06 storedCacheData2 = new AnonymousClass06(str);
        return storedCacheData2;
    }

    public static C0L A05(C0895Xb c0895Xb) {
        return new C0900Xg(c0895Xb);
    }

    public static synchronized List<String> A09(C7N c7n) {
        if (A0B == null) {
            A0B = new ArrayList();
            A0J(A0B, c7n);
        }
        return A0B;
    }

    public static void A0H(C7N c7n, String str) {
        C6O c6o;
        if (C6P.A06(c7n) && !TextUtils.isEmpty(str) && (c6o = A0G.get(str)) != null) {
            c6o.A00 = A08(185, 4, 35);
            C0895Xb c0895XbA01 = c7n.A01();
            C0714Py c0714PyA05 = C0714Py.A05(c0895XbA01);
            String strA08 = C0714Py.A08(c0895XbA01, KT.A00(str));
            if (strA08 == null) {
                strA08 = str;
            }
            C6P.A04(c7n, c6o, c0714PyA05.A0H(strA08));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(EnumC0521Ih enumC0521Ih) {
        if (this.A01 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(A08(173, 12, 111), LC.A04(this.A00));
        this.A01.A04(enumC0521Ih, map);
    }

    public static void A0J(List<String> cacheDirs, C7N c7n) {
        A0K(cacheDirs, C1005aa.A01(c7n));
        A0K(cacheDirs, C6N.A07(c7n));
    }

    public static void A0K(List<String> list, File file) {
        String path;
        if (file == null || (path = file.getPath()) == null) {
            return;
        }
        String[] strArr = A0D;
        String str = strArr[3];
        String path2 = strArr[2];
        if (str.length() != path2.length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[3] = "Vghlgc";
        strArr2[2] = "qwUey9";
        String path3 = A08(0, 0, WorkQueueKt.MASK);
        if (path != path3) {
            String path4 = path.toLowerCase(Locale.getDefault());
            list.add(path4);
        }
    }

    @Nullable
    public final Bitmap A0M(String str) {
        return this.A07.get(str);
    }

    @Nullable
    public final Bitmap A0N(String str, int i, int i2) {
        if (this.A08) {
            AnonymousClass06 anonymousClass06A04 = A04(this.A04, str);
            anonymousClass06A04.A03 = A08(185, 4, 35);
            anonymousClass06A04.A01 = i2;
            anonymousClass06A04.A00 = i;
            return A03(this.A04.A01()).AEN(anonymousClass06A04, true).A00();
        }
        return this.A03.A0E(this.A04, str, i, i2, A08(169, 4, 114));
    }

    @Nullable
    public final File A0O(String str) {
        AnonymousClass06 anonymousClass06A04 = A04(this.A04, str);
        anonymousClass06A04.A03 = A08(185, 4, 35);
        return A03(this.A04.A01()).AEO(anonymousClass06A04);
    }

    @Nullable
    public final File A0P(String str) {
        if (this.A08) {
            return A0O(str);
        }
        return this.A03.A0F(str);
    }

    public final String A0Q(String str) {
        if (this.A08) {
            return A0R(str);
        }
        return this.A03.A0G(str);
    }

    public final String A0R(String str) {
        AnonymousClass06 anonymousClass06A04 = A04(this.A04, str);
        anonymousClass06A04.A03 = A08(185, 4, 35);
        String strAEQ = A03(this.A04.A01()).AEQ(anonymousClass06A04);
        return strAEQ != null ? strAEQ : str;
    }

    public final String A0S(String str) {
        if (this.A09) {
            A0H(this.A04, str);
            return str;
        }
        return A0R(str);
    }

    public final void A0T() {
        JO.A05(A08(WorkQueueKt.MASK, 19, 68), A08(30, 16, 60), A08(0, 8, 64));
    }

    public final void A0U() {
        JO.A05(A08(146, 16, 11), A08(46, 14, 66), A08(120, 7, 61));
    }

    public final void A0V() {
        this.A07.clear();
    }

    public final void A0W(@Nullable C6E c6e, C6F c6f) {
        JO.A05(A08(162, 7, 25), A08(60, 18, 50), A08(8, 8, 44));
        this.A00 = System.currentTimeMillis();
        C6P.A02(this.A04, c6f, C6P.A07, A08(16, 14, 19), -1L);
        LQ.A03().execute(new C0901Xh(this, new ArrayList(this.A05), c6e, c6f, new ArrayList(this.A06)));
        this.A05.clear();
        this.A06.clear();
    }

    public final void A0X(C6I c6i) {
        this.A05.add(new C6J(this, c6i));
    }

    public final void A0Y(C6I c6i) {
        c6i.A05 = true;
        this.A06.add(new C6J(this, c6i));
    }

    public final void A0Z(C6I c6i) {
        c6i.A05 = true;
        if (this.A09) {
            this.A06.add(new C6H(this, c6i));
        } else {
            this.A06.add(new C6J(this, c6i));
        }
    }

    public final void A0a(C6I c6i) {
        if (this.A09) {
            this.A05.add(new C6H(this, c6i));
        } else {
            this.A05.add(new C6J(this, c6i));
        }
    }

    public final void A0b(final C6K c6k) {
        Callable<Boolean> callable = new Callable<Boolean>(c6k) { // from class: com.facebook.ads.redexgen.X.6L
            public static byte[] A02;
            public static String[] A03 = {"jwTNBF52XqMGgcVEiQTwvXvSBsl43Bcu", "zl9XISU", "9LwyCiCzMXmNgkxTRjX8XUqiNT4UlidW", "Jar4Zz8ck96tLH67JFbLbWmYESMeU49V", "Yd8bjyjazIom6Oxe2tnjIAJyfdSlHwWG", "VgUZ5KaBAYbzt3oMIew8EQ4BA2c", "hXTgBapwd4emagenALPcDOSBW5zmdf3H", "17k"};
            public final C6K A00;

            public static String A01(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
                int i4 = 0;
                while (true) {
                    int length = bArrCopyOfRange.length;
                    if (A03[1].length() == 32) {
                        throw new RuntimeException();
                    }
                    A03[3] = "";
                    if (i4 >= length) {
                        return new String(bArrCopyOfRange);
                    }
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 48);
                    i4++;
                }
            }

            public static void A02() {
                A02 = new byte[]{-20, -16, -28, -22, -24};
            }

            static {
                A02();
            }

            {
                this.A00 = c6k;
            }

            private final Boolean A00() throws Throwable {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                try {
                    TrafficStats.setThreadStatsTag(61453);
                    AnonymousClass06 anonymousClass06 = new AnonymousClass06(this.A00.A07, this.A00.A06, this.A00.A05, A01(0, 5, 83), this.A00.A01, this.A00.A02);
                    anonymousClass06.A01 = this.A00.A04;
                    anonymousClass06.A00 = this.A00.A03;
                    if (C6P.A06(this.A01.A04)) {
                        C6M.A0F.put(this.A00.A07, anonymousClass06);
                    }
                    boolean z = this.A01.A08;
                    boolean precacheResult = false;
                    if (A03[3].length() != 5) {
                        A03[4] = "CZcPy1KhLDdCOlGcBT5xxsnRB32IUDMD";
                        if (z) {
                            precacheResult = C6M.A03(this.A01.A04.A01()).AEN(anonymousClass06, false).A01();
                        } else if (this.A01.A03.A0D(this.A00) != null) {
                            precacheResult = true;
                        }
                        C6S c6s = this.A00.A00;
                        if (c6s != null && c6s.A02()) {
                            int iA00 = c6s.A00();
                            int iA01 = c6s.A01();
                            if (iA00 <= 0 || iA01 <= 0) {
                                if (this.A01.A08) {
                                    A04(this.A00.A07, anonymousClass06);
                                } else {
                                    A03(this.A00.A03, this.A00.A04);
                                }
                            } else if (this.A01.A08) {
                                anonymousClass06.A00 = iA00;
                                anonymousClass06.A01 = iA01;
                                A04(this.A00.A07, anonymousClass06);
                            } else {
                                A03(iA00, iA01);
                            }
                        }
                        return Boolean.valueOf(precacheResult);
                    }
                    throw new RuntimeException();
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    return null;
                }
            }

            private void A03(int i, int i2) {
                Bitmap bitmapA0E = this.A01.A03.A0E(this.A01.A04, this.A00.A07, i, i2, this.A00.A01);
                if (bitmapA0E == null) {
                    return;
                }
                this.A01.A07.put(this.A00.A07, bitmapA0E);
            }

            private void A04(String str, AnonymousClass06 anonymousClass06) {
                Bitmap bitmapA00 = C6M.A03(this.A01.A04.A01()).AEN(anonymousClass06, true).A00();
                if (bitmapA00 == null) {
                    return;
                }
                this.A01.A07.put(str, bitmapA00);
            }

            @Override // java.util.concurrent.Callable
            public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                try {
                    return A00();
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    return null;
                }
            }
        };
        if (!c6k.A02) {
            this.A05.add(callable);
        } else {
            this.A06.add(callable);
        }
    }

    public final void A0c(C6K c6k) {
        c6k.A02 = true;
        A0b(c6k);
    }

    public final void A0d(C0522Ii c0522Ii) {
        this.A01 = c0522Ii;
    }
}
