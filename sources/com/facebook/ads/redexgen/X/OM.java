package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class OM {
    public static byte[] A0K;
    public static final AtomicInteger A0L;
    public static final AtomicInteger A0M;

    @Nullable
    public OB A02;

    @Nullable
    public OK A03;

    @Nullable
    public OL A04;

    @Nullable
    public QA A05;
    public final int A08;
    public final AbstractC0961Zs A09;
    public final C6M A0A;
    public final C0896Xc A0B;
    public final InterfaceC0514Ia A0C;
    public final C0522Ii A0D;
    public final O9 A0E;
    public final S1 A0F;
    public final OX A0G;
    public final OY A0H;
    public final LinkedList<OJ> A0J = new LinkedList<>();
    public LD A01 = new LD();
    public boolean A07 = true;
    public boolean A06 = false;
    public long A00 = -1;
    public final String A0I = UUID.randomUUID().toString();

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0K = new byte[]{Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, 39, Ev3Constants.Opcode.MOVE32_16, 13, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 5, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, 5, 0, Ev3Constants.Opcode.MOVE16_32, 1, 20, 11, 22, 16, 13, 10, 3, Ev3Constants.Opcode.OR32, 13, 10, 13, 23, 12, 1, 0, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, 23, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, 32, 43, Ev3Constants.Opcode.AND32, 39, 20, 21, 13, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, 10, 9, 28, 11, 0, 13, 12, Ev3Constants.Opcode.RL32, 26, 9, 5, 13, Ev3Constants.Opcode.RL8, 9, 28, 9, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 10, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, 25, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, 127, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTF, 20, 27, 25, Ev3Constants.Opcode.CP_EQF, 27, 21, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQF, 4, 11, 9, Ev3Constants.Opcode.SELECTF, 11, 5, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, 15, 0, 2, Ev3Constants.Opcode.CP_LTEQ8, 0, 11, 7, 0, 2, Ev3Constants.Opcode.CP_LTEQ8, 0, 11, 7, 0, 2, Ev3Constants.Opcode.CP_LTEQ8, 0, 14, 28, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, 20, 2, 19, Ev3Constants.Opcode.AND32, 18, 19, 15, Ev3Constants.Opcode.RL8, 2, 30, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, 20, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, 20, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, 8, 10, 127, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, 22, 25, 27, Ev3Constants.Opcode.CP_EQ16, 25, 18, 25, 27, Ev3Constants.Opcode.CP_EQ16, 25, 23, 2, 20, 5, Ev3Constants.Opcode.MOVE8_F, 16, 2, 20, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE8_32, 30, 31, 23, 24, 22, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, 2, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, 2, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, 26, 27, 3, Ev3Constants.Opcode.MOVE32_8, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_F, 29, 2, 15, 14, 4, Ev3Constants.Opcode.RL32, 29, 14, 5, 31, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, 24, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, 24, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, 24, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ8, 14, 17, 29, 15, Ev3Constants.Opcode.XOR32, 29, 25, 28, 1, Ev3Constants.Opcode.RL8, 23, 43, 16, 23, 15, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 11, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NAN};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0i(Map<String, String> map) throws JSONException {
        String strA0A = A0A(87, 16, 106);
        if (map.containsKey(strA0A) && IK.A1R(this.A0B)) {
            try {
                JSONArray jSONArray = new JSONArray(map.get(strA0A));
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getString(i));
                    String string = jSONArray2.getString(0);
                    String string2 = jSONArray2.getString(1);
                    String string3 = jSONArray2.getString(2);
                    String string4 = jSONArray2.getString(3);
                    if (string != null && string2 != null && string3 != null) {
                        RU ru = new RU(this.A09.A0m(), Long.parseLong(string), Long.parseLong(string2), Long.parseLong(string3));
                        ru.A05(Long.parseLong(string4));
                        arrayList.add(ru);
                    }
                }
                String strA04 = RT.A04(arrayList);
                HashMap map2 = new HashMap();
                map2.put(A0A(115, 6, 84), strA04);
                if (strA04 != null) {
                    this.A0C.A9U(this.A09.A0m(), map2);
                }
            } catch (Exception e) {
                this.A0B.A07().A9C(A0A(274, 14, 27), 3600, new C02727t(e));
            }
        }
        if (map.containsKey(strA0A)) {
            map.remove(strA0A);
        }
        this.A0C.A9B(this.A09.A0m(), new NA(map).A03(this.A05).A05());
    }

    static {
        A0D();
        A0M = new AtomicInteger();
        A0L = new AtomicInteger();
    }

    public OM(C0896Xc c0896Xc, AbstractC0961Zs abstractC0961Zs, InterfaceC0514Ia interfaceC0514Ia, int i) {
        this.A0B = c0896Xc;
        this.A0C = interfaceC0514Ia;
        this.A09 = abstractC0961Zs;
        this.A08 = i;
        this.A0F = new S1(this, c0896Xc);
        this.A0A = new C6M(this.A0B);
        this.A0D = new C0522Ii(abstractC0961Zs.A0m(), interfaceC0514Ia);
        this.A0E = new O9(abstractC0961Zs.A0L(), abstractC0961Zs.A0h().A0D().A08(), i);
        this.A0H = OZ.A00(this.A0B, abstractC0961Zs.A0N(), this.A0A, this.A0D, this.A0E, A0H());
        this.A0G = new OX(this.A0B, this, interfaceC0514Ia, this.A0E, this.A0I, abstractC0961Zs.A0m());
    }

    public static AtomicInteger A0B() {
        return A0L;
    }

    private void A0C() {
        A0F(new OJ(A0A(288, 22, 101), new String[]{this.A0I, A0A(1, 6, 11)}));
        String assets = Base64.encodeToString(this.A0H.A05.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109));
        String assets2 = this.A0I;
        A0F(new OJ(A0A(310, 26, 60), new String[]{assets, assets2}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public synchronized void A0E() {
        if (this.A06) {
            while (!this.A0J.isEmpty()) {
                OJ ojPoll = this.A0J.poll();
                if (ojPoll != null) {
                    this.A0F.A05(String.format(Locale.US, ojPoll.A00, ojPoll.A02));
                    if (ojPoll.A01) {
                        this.A0D.A04(EnumC0521Ih.A0L, null);
                        this.A0B.A0E().A4y(ojPoll.A00);
                    }
                }
            }
        }
    }

    private synchronized void A0F(OJ oj) {
        this.A0J.offer(oj);
        A0E();
    }

    private boolean A0H() {
        return !A0I();
    }

    private boolean A0I() {
        return IK.A2G(this.A0B, C0710Pu.A03());
    }

    public final C0522Ii A0K() {
        return this.A0D;
    }

    public final LD A0L() {
        return this.A01;
    }

    public final O9 A0M() {
        return this.A0E;
    }

    @Nullable
    public final OB A0N() {
        return this.A02;
    }

    public final S1 A0O() {
        return this.A0F;
    }

    public final void A0P() {
        A0F(new OJ(A0A(23, 26, 102), new String[]{this.A0I}));
    }

    public final void A0Q() {
        A0F(new OJ(A0A(49, 25, 3), new String[]{this.A0I}));
    }

    public final void A0R() {
        this.A07 = true;
    }

    public final void A0S() {
        this.A07 = false;
    }

    public final void A0T() {
        A0F(new OJ(A0A(121, 23, 21), new String[]{this.A0I}));
    }

    public final void A0U() {
        A0F(new OJ(A0A(168, 27, 62), new String[]{this.A0I}));
    }

    public final void A0V() {
        A0F(new OJ(A0A(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 22, 46), new String[]{this.A0I}));
    }

    public final void A0W() {
        A0F(new OJ(A0A(404, 22, 122), new String[]{this.A0I}));
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void A0X() throws JSONException {
        String str;
        if (Build.VERSION.SDK_INT > 16) {
            this.A0F.addJavascriptInterface(this.A0G, A0A(7, 16, 78));
        }
        this.A0D.A04(EnumC0521Ih.A0O, null);
        if (this.A08 == 3) {
            str = this.A0H.A00;
        } else {
            str = this.A0H.A01;
        }
        this.A0F.loadUrl(str);
        this.A00 = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            String url = A0A(372, 3, 81);
            jSONObject.put(url, str);
            jSONObject.put(A0A(103, 12, 53), ON.A00());
            jSONObject.put(A0A(362, 10, 79), A0M.getAndIncrement());
            jSONObject.put(A0A(74, 13, 65), A0L);
        } catch (JSONException unused) {
        }
        this.A0B.A0E().A54(jSONObject.toString());
        A0C();
    }

    public final void A0Y() {
        A0F(new OJ(A0A(144, 24, 73), new String[]{this.A0I}));
    }

    public final void A0Z(LD ld) {
        this.A01 = ld;
    }

    public final void A0a(@Nullable OB ob) {
        this.A02 = ob;
    }

    public final void A0b(OK ok) {
        this.A03 = ok;
    }

    public final void A0c(OL ol) {
        this.A04 = ol;
    }

    public final void A0d(S0 s0) {
        this.A0G.A0N(s0);
    }

    public final void A0e(@Nullable QA qa) {
        this.A05 = qa;
    }

    public final void A0f(String str) {
        A0F(new OJ(A0A(247, 27, 21), new String[]{this.A0I, str}));
    }

    public final void A0g(String str, String str2) {
        A0F(new OJ(A0A(217, 30, 37), new String[]{this.A0I, str, str2}));
    }

    public final void A0h(String str, JSONObject jSONObject) {
        A0F(new OJ(A0A(375, 29, 105), new String[]{this.A0I, str, jSONObject.toString()}, false));
    }

    public final void A0j(JSONObject jSONObject) {
        A0F(new OJ(A0A(336, 26, 115), new String[]{Base64.encodeToString(jSONObject.toString().getBytes(), 0).replace(A0A(0, 1, 45), A0A(0, 0, 109)), this.A0I}));
    }

    public final boolean A0k() {
        return this.A0G.A0O();
    }

    public final boolean A0l() {
        return this.A07;
    }
}
