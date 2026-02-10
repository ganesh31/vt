package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: com.facebook.ads.redexgen.X.3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01753p implements InterfaceC0466Ga, InterfaceC0726Qk {
    public static byte[] A0A;
    public static String[] A0B = {"5Oiv1GLvIq7zEHzIHOTPzi3kaYzi9CKu", "OYJ8Vha7o3AKqeq5fQgjy4YAYzCEKBrH", "4fHxCa0vWIAizdOtLSYViH6HX8wZM136", "7SeobKfCaIBp1RCtBr0PVzHsRPnznuT1", "fOxTiSwrZex6", "3vZIMeafrjOpHP1eiyT8MHuy7IIJRNdQ", "XI5vdZH0G6FndxBvW8fNBqRq2FpLqBJ1", "pJZH6qXQIaEu24ksEJ9XliOUqsc1pAkZ"};
    public final C7N A00;
    public final InterfaceC02597e A01;
    public final QG A02;
    public final InterfaceC0727Ql A03;
    public final C0735Qt A04;
    public final InterfaceC0736Qu A05;
    public final String A06;
    public final Map<EnumC0722Qg, C0478Go> A09 = new HashMap();
    public final Map<EnumC0722Qg, C4R> A08 = new HashMap();
    public final List<InterfaceC0740Qy> A07 = new ArrayList();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A04() throws Throwable {
        Map<InterfaceC0721Qf, R1> map = new HashMap<>();
        Map<InterfaceC0468Gd, EnumC0730Qo> map2 = new HashMap<>();
        Map<InterfaceC0468Gd, JSONObject> map3 = new HashMap<>();
        Map<InterfaceC0468Gd, JSONObject> map4 = new HashMap<>();
        synchronized (this) {
            for (InterfaceC0721Qf interfaceC0721Qf : this.A09.values()) {
                if (interfaceC0721Qf.A8r()) {
                    map.put(interfaceC0721Qf, R1.A04);
                } else {
                    map.put(interfaceC0721Qf, R1.A03);
                }
            }
            AtomicReference<JSONObject> atomicReference = new AtomicReference<>();
            AtomicReference<JSONObject> atomicReference2 = new AtomicReference<>();
            for (C4R c4r : this.A08.values()) {
                if (c4r.A8r()) {
                    if (c4r.A07(atomicReference, atomicReference2)) {
                        map2.put(c4r, EnumC0730Qo.A05);
                        map3.put(c4r, atomicReference.get());
                    } else {
                        map2.put(c4r, EnumC0730Qo.A04);
                    }
                    map4.put(c4r, atomicReference2.get());
                }
            }
            Iterator<InterfaceC0740Qy> it = this.A07.iterator();
            if (it.hasNext()) {
                it.next();
                throw new NullPointerException(A01(404, 22, 80));
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference3 = new AtomicReference();
        AtomicReference atomicReference4 = new AtomicReference();
        JSONObject jSONObjectA03 = A03(map, map2, map3, map4);
        String.format(Locale.US, A01(188, 33, 55), this.A06, jSONObjectA03.toString(2));
        this.A02.ADU(this.A06, (A01(327, 8, 88) + URLEncoder.encode(jSONObjectA03.toString())).getBytes(), new GG(this, atomicReference3, atomicReference4, countDownLatch));
        while (countDownLatch.getCount() > 0) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (atomicReference4.get() != null) {
                throw ((Throwable) atomicReference4.get());
            }
            Set<InterfaceC0739Qx> setA02 = A02((JSONObject) atomicReference3.get());
            HashMap map5 = new HashMap();
            HashMap map6 = new HashMap();
            Iterator<InterfaceC0739Qx> it2 = setA02.iterator();
            while (it2.hasNext()) {
                it2.next().A3P(map5, map6);
            }
            this.A03.A5U(A00((JSONObject) atomicReference3.get()));
            Iterator<InterfaceC0740Qy> it3 = this.A07.iterator();
            if (it3.hasNext()) {
                it3.next();
                throw new NullPointerException(A01(381, 23, 105));
            }
        }
    }

    public static void A05() {
        A0A = new byte[]{Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -72, Ev3Constants.Opcode.JR_LT16, -73, Ev3Constants.Opcode.OUTPUT_READY, -72, -71, -73, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_READ, -71, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT16, -104, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -75, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_LT16, -72, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.COM_READY, -1, -1, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -8, -3, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -15, -16, -14, -6, -10, 1, -2, 4, -3, -13, -67, Ev3Constants.Opcode.READ32, -24, -11, -11, -10, -5, Ev3Constants.Opcode.OUTPUT_POLARITY, -22, -7, -20, -24, -5, -20, Ev3Constants.Opcode.OUTPUT_POLARITY, -6, -20, -7, -3, -20, -7, Ev3Constants.Opcode.OUTPUT_POLARITY, -23, -4, -11, -21, -13, -20, Ev3Constants.Opcode.OUTPUT_POLARITY, -2, -16, -5, -17, Ev3Constants.Opcode.OUTPUT_POLARITY, -11, -10, -11, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -6, -20, -7, -3, -20, -7, Ev3Constants.Opcode.OUTPUT_POLARITY, -10, -2, -11, -20, -21, Ev3Constants.Opcode.OUTPUT_POLARITY, -23, -4, -11, -21, -13, -20, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.WRITEF, -12, -4, -25, -14, -17, -22, Ev3Constants.Opcode.OUTPUT_START, -8, -21, -20, -8, -21, -7, -18, Ev3Constants.Opcode.OUTPUT_START, -6, -17, -13, -21, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POSITION, -22, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ8, -57, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, -57, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, -57, -99, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.COM_REMOVE, -101, Ev3Constants.Opcode.ARRAY, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -70, -73, -74, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -73, -74, Ev3Constants.Opcode.JR_GT8, -70, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -71, -67, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -69, -68, Ev3Constants.Opcode.JR_GT8, -68, -73, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, -69, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_EQ16, -69, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, -72, -67, -57, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, -66, Ev3Constants.Opcode.WRITEF, -74, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_LTEQ16, -57, -70, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, -70, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.JR_NEQ32, -104, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, -103, -128, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.COM_READ, -108, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.TIMER_WAIT, -128, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.MOVEF_F, -110, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_BUTTON, -110, -103, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, -101, Ev3Constants.Opcode.OUTPUT_STOP, -100, Ev3Constants.Opcode.OUTPUT_READY, -107, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -96, Ev3Constants.Opcode.OUTPUT_START, -105, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_BUTTON, -106, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ32, -30, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -34, Ev3Constants.Opcode.COM_READDATA, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MEMORY_USAGE, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ8, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.FILE, -73, -74, -108, -57, Ev3Constants.Opcode.FILE, -74, -66, -73, -107, Ev3Constants.Opcode.ARRAY_APPEND, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILENAME, -73, -74, -19, -13, -24, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -20, -23, -24, -29, -12, Ev3Constants.Opcode.MAILBOX_TEST, -18, -29, -23, -24, Ev3Constants.Opcode.FILE, -29, -24, -29, -19, -30, -33, -34, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, -73, Ev3Constants.Opcode.OUTPUT_POWER, -75, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READ, -73, Ev3Constants.Opcode.OUTPUT_RESET, -75, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TEST, -75, Ev3Constants.Opcode.OUTPUT_READ, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_RESET, -74};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private synchronized void A08(Throwable th) {
        Iterator<InterfaceC0740Qy> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            new HashMap();
            new HashMap();
            throw new NullPointerException(A01(381, 23, 105));
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0466Ga
    public final synchronized InterfaceC0721Qf A4R(EnumC0722Qg enumC0722Qg) {
        if (enumC0722Qg.A02() != EnumC0724Qi.A03) {
            throw new IllegalArgumentException(A01(47, 59, 118));
        }
        if (this.A09.containsKey(enumC0722Qg)) {
            return this.A09.get(enumC0722Qg);
        }
        C0478Go c0478Go = new C0478Go(enumC0722Qg);
        this.A09.put(enumC0722Qg, c0478Go);
        Iterator<InterfaceC0740Qy> it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException(A01(357, 24, 65));
        }
        String.format(Locale.US, A01(153, 35, 82), enumC0722Qg);
        return c0478Go;
    }

    static {
        A05();
    }

    public C01753p(C7N c7n, InterfaceC02597e interfaceC02597e, QG qg, String str, InterfaceC0736Qu interfaceC0736Qu, C0735Qt c0735Qt, InterfaceC0725Qj interfaceC0725Qj) {
        this.A00 = c7n;
        this.A01 = interfaceC02597e;
        this.A02 = qg;
        this.A06 = str;
        this.A05 = interfaceC0736Qu;
        this.A04 = c0735Qt;
        this.A03 = interfaceC0725Qj.A4F(this);
    }

    public static int A00(JSONObject jSONObject) throws JSONException {
        int i = jSONObject.getJSONObject(A01(335, 7, 80)).getInt(A01(426, 16, 50));
        if (i > 0) {
            return i;
        }
        throw new JSONException(String.format(Locale.US, A01(129, 24, 117), Integer.valueOf(i)));
    }

    private Set<InterfaceC0739Qx> A02(JSONObject jSONObject) throws JSONException {
        HashSet hashSet = new HashSet();
        JSONObject jSONObject2 = jSONObject.getJSONObject(A01(349, 8, 91));
        JSONObject jSONObject3 = jSONObject.getJSONObject(A01(298, 7, 38));
        for (final C0478Go c0478Go : this.A09.values()) {
            int i = C0738Qw.A01[R2.A00(jSONObject2.getString(c0478Go.A6s().A03())).ordinal()];
            if (i == 1) {
                final JSONObject fingerprint = jSONObject3.getJSONObject(c0478Go.A6s().A03()).getJSONObject(A01(312, 4, 17));
                final JSONObject responseObject = jSONObject3.getJSONObject(c0478Go.A6s().A03()).optJSONObject(A01(TypedValues.AttributesType.TYPE_PATH_ROTATE, 11, 48));
                hashSet.add(new G8(c0478Go, fingerprint, responseObject) { // from class: com.facebook.ads.redexgen.X.3s
                    public final JSONObject A00;

                    @Nullable
                    public final JSONObject A01;

                    {
                        R2 r2 = R2.A03;
                        this.A00 = fingerprint;
                        this.A01 = responseObject;
                    }

                    @Override // com.facebook.ads.redexgen.X.G8, com.facebook.ads.redexgen.X.InterfaceC0739Qx
                    public final void A3P(Map<InterfaceC0721Qf, R2> map, Map<InterfaceC0468Gd, EnumC0731Qp> map2) {
                        super.A00.A05(this.A00, this.A01);
                        super.A3P(map, map2);
                    }
                });
            } else if (i == 2) {
                hashSet.add(new G8(c0478Go) { // from class: com.facebook.ads.redexgen.X.3r
                    {
                        R2 r2 = R2.A04;
                    }
                });
            } else {
                throw new AssertionError();
            }
        }
        for (final C4R c4r : this.A08.values()) {
            int i2 = C0738Qw.A00[EnumC0731Qp.A00(jSONObject2.getString(c4r.A6s().A03())).ordinal()];
            if (i2 == 1) {
                hashSet.add(new GD(c4r) { // from class: com.facebook.ads.redexgen.X.4B
                    {
                        EnumC0731Qp enumC0731Qp = EnumC0731Qp.A04;
                    }
                });
            } else if (i2 == 2) {
                hashSet.add(new GD(c4r) { // from class: com.facebook.ads.redexgen.X.3q
                    {
                        EnumC0731Qp enumC0731Qp = EnumC0731Qp.A05;
                    }

                    @Override // com.facebook.ads.redexgen.X.GD, com.facebook.ads.redexgen.X.InterfaceC0739Qx
                    public final void A3P(Map<InterfaceC0721Qf, R2> map, Map<InterfaceC0468Gd, EnumC0731Qp> map2) {
                        this.A01.A06();
                        super.A3P(map, map2);
                    }
                });
            } else {
                throw new AssertionError();
            }
        }
        return hashSet;
    }

    private JSONObject A03(Map<InterfaceC0721Qf, R1> map, Map<InterfaceC0468Gd, EnumC0730Qo> map2, Map<InterfaceC0468Gd, JSONObject> map3, Map<InterfaceC0468Gd, JSONObject> map4) throws JSONException {
        String strA01;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<InterfaceC0721Qf, R1> entry : map.entrySet()) {
            jSONObject.put(entry.getKey().A6s().A03(), entry.getValue().A02());
        }
        for (Map.Entry<InterfaceC0468Gd, EnumC0730Qo> entry2 : map2.entrySet()) {
            jSONObject.put(entry2.getKey().A6s().A03(), entry2.getValue().A02());
        }
        JSONObject bundleData = new JSONObject();
        Iterator<Map.Entry<InterfaceC0721Qf, R1>> it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            strA01 = A01(TypedValues.AttributesType.TYPE_PATH_ROTATE, 11, 48);
            if (!zHasNext) {
                break;
            }
            Map.Entry<InterfaceC0721Qf, R1> next = it.next();
            if (next.getValue() == R1.A04) {
                JSONObject bundles = new JSONObject();
                InterfaceC0721Qf key = next.getKey();
                bundleData.put(key.A6s().A03(), bundles);
                if (next.getKey().A6s().A04()) {
                    JSONObject request = key.A6n();
                    bundles.put(strA01, request);
                } else {
                    bundles.put(strA01, JSONObject.NULL);
                }
                bundleData.put(key.A6s().A03(), bundles);
            }
        }
        for (Map.Entry<InterfaceC0468Gd, EnumC0730Qo> entry3 : map2.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            InterfaceC0468Gd key2 = entry3.getKey();
            JSONObject request2 = map4.get(entry3.getKey());
            jSONObject2.put(strA01, request2);
            if (entry3.getValue() == EnumC0730Qo.A05) {
                jSONObject2.put(A01(312, 4, 17), map3.get(key2));
                bundleData.put(key2.A6s().A03(), jSONObject2);
            } else {
                String strA03 = key2.A6s().A03();
                String[] strArr = A0B;
                if (strArr[1].charAt(20) == strArr[6].charAt(20)) {
                    throw new RuntimeException();
                }
                A0B[5] = "j6hI8A69HBwx3QyEu85lNgwu8aXeWQ7U";
                bundleData.put(strA03, jSONObject2);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry4 : this.A05.A6e().entrySet()) {
            if (entry4.getValue() != null) {
                jSONObject3.put(entry4.getKey(), entry4.getValue());
            }
        }
        JSONObject syncRequest = new JSONObject();
        syncRequest.put(A01(342, 7, 85), jSONObject);
        syncRequest.put(A01(298, 7, 38), bundleData);
        syncRequest.put(A01(305, 7, 33), jSONObject3);
        return syncRequest;
    }

    public static void A06(String str, AtomicReference<JSONObject> atomicReference, AtomicReference<Throwable> atomicReference2) {
        String.format(Locale.US, A01(221, 28, 68), str);
        try {
            atomicReference.set((JSONObject) new JSONTokener(str).nextValue());
        } catch (ClassCastException | JSONException e) {
            atomicReference2.set(e);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0466Ga, com.facebook.ads.redexgen.X.C7T
    public final void A5W() {
        this.A03.A5V();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0726Qk
    @SuppressLint({"CatchGeneralException"})
    public final void AEV() throws Throwable {
        if (this.A01.A8s()) {
            String str = A01(106, 23, 86) + this.A01.A6Q().A07() + A01(0, 29, 52);
            A08(new R0());
            return;
        }
        try {
            if (!IK.A1W(this.A00) || this.A00.A03().A8k()) {
                A04();
                return;
            }
            throw new IllegalStateException(A01(29, 18, 126));
        } catch (Throwable th) {
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            int iA01 = this.A04.A01();
            if (A0B[5].charAt(3) != 'I') {
                Throwable t = new RuntimeException();
                throw t;
            }
            String[] strArr = A0B;
            strArr[2] = "JEtZyGAVdUTB5WRsJGoBqRot3n7K2sjz";
            strArr[3] = "em0I48mZsoEuthzWerVnjSUWeJS3cW5z";
            objArr[0] = Integer.valueOf(iA01);
            String.format(locale, A01(249, 49, 14), objArr);
            A08(th);
            this.A03.A5U(this.A04.A01());
        }
    }
}
