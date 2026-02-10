package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.ads.internal.util.common.Preconditions;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class X2 implements C8Z {
    public static byte[] A03;
    public static final String A04;
    public final C0895Xb A00;
    public final InterfaceC02888k<IX> A01;
    public final InterfaceC02888k<IX> A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT8, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, 24, Ev3Constants.Opcode.MOVEF_16, 28, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, 10, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, 11, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVEF_16, 29, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 13, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, 23, 13, 15, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, 7, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT8, 7, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_TRUE, 7, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, 7, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 7, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, 7, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_TRUE, 7, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, 13, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, 13, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, 13, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, 13, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, 0, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ16, 13, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, 13, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, 13, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, 13, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, 16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECTF, 16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, 16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT32, 16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, 16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, 29, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, 16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, 29, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, 29, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, 29, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, 29, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, 29, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, 29, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, 12, 43, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, 35, 43, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GT32, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, 13, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, 15, 9, 5, 24, 14, Ev3Constants.Opcode.CP_GT32, 14, 11, 30, 11, 8, 11, 25, 15, Ev3Constants.Opcode.CP_GT32, 12, 11, 3, 6, 31, 24, 15, Ev3Constants.Opcode.CP_GT32, 5, 9, 9, 31, 24, 24, 15, 14, Ev3Constants.Opcode.CP_GT32, 29, 2, 15, 4, Ev3Constants.Opcode.CP_GT32, 24, 15, 11, 14, 3, 4, 13, Ev3Constants.Opcode.CP_GT32, 15, 28, 15, 4, 30, 25, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, 28, 25, 12, 25, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, 2, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, 32, 43, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, 12, 23, 18, 23, 22, 14, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec A[Catch: 8t -> 0x0132, TryCatch #3 {8t -> 0x0132, blocks: (B:33:0x00e0, B:35:0x00ec, B:36:0x00fb, B:22:0x0088, B:24:0x008e, B:26:0x009a, B:27:0x00d6, B:39:0x0104, B:40:0x0108, B:42:0x010e, B:43:0x011e, B:44:0x0122, B:46:0x0128), top: B:59:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A0B(int r13, java.util.Set<java.lang.String> r14, java.util.Set<java.lang.String> r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.X2.A0B(int, java.util.Set, java.util.Set):int");
    }

    static {
        A03();
        A04 = X2.class.getSimpleName();
    }

    public X2(C0895Xb c0895Xb) throws IOException {
        this.A00 = c0895Xb;
        this.A01 = new C0893Wz(C02858h.A00(A00(11, 28, 31), c0895Xb), new X4(this));
        this.A02 = new C0893Wz(C02858h.A00(A00(322, 37, 102), c0895Xb), new X3(this));
    }

    private List<JSONObject> A01(List<JSONObject> list, byte[] bArr, int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            if (i2 == 0) {
                break;
            }
            try {
                list.add(A02(bArr, i, i2));
            } catch (JSONException jsone) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(85, 45, 97), jsone);
                }
                int start = C02717s.A2O;
                A05(start, jsone);
            }
            i += i2;
        }
        return list;
    }

    public static JSONObject A02(byte[] bArr, int i, int i2) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(bArr, i, i + i2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i, String str) {
        C02727t c02727t = new C02727t(str);
        c02727t.A03(1);
        this.A00.A07().A9D(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 15, 107), i, c02727t);
    }

    private void A05(int i, Throwable th) {
        this.A00.A07().A9C(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 15, 107), i, new C02727t(th));
    }

    public static byte[] A07(C7N c7n, String str, IX ix) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(423, 2, 0), str);
            jSONObject.put(A00(466, 5, 3), ix.A08());
            jSONObject.put(A00(471, 4, 106), ix.A06().toString());
            jSONObject.put(A00(462, 4, 86), LC.A02(ix.A04()));
            jSONObject.put(A00(450, 12, 27), LC.A02(ix.A03()));
            jSONObject.put(A00(440, 10, 116), ix.A07());
            String strA00 = A00(ErrorMessages.ERROR_NXT_INVALID_GENERATE_COLOR, 4, 62);
            JSONObject eventJson = new JSONObject(ix.A09());
            jSONObject.put(strA00, eventJson);
            jSONObject.put(A00(ErrorMessages.ERROR_NXT_COULD_NOT_DECODE_ELEMENT, 7, 26), 0);
        } catch (JSONException e) {
            if (c7n.A04().A8f()) {
                Log.e(A04, A00(294, 28, 12), e);
            }
        }
        return jSONObject.toString().getBytes();
    }

    public static byte[] A09(JSONObject jSONObject) {
        return jSONObject.toString().getBytes();
    }

    public final int A0A() {
        try {
            return this.A01.A7U();
        } catch (C02978t e) {
            if (this.A00.A04().A8f()) {
                Log.e(A04, A00(245, 49, 123), e);
                return 0;
            }
            return 0;
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:18:0x0054 */
    /* JADX WARN: Incorrect condition in loop: B:22:0x006e */
    /* JADX WARN: Incorrect condition in loop: B:8:0x002c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<org.json.JSONObject> A0C(int r8) {
        /*
            r7 = this;
            r6 = 0
            r0 = -1
            if (r8 != r0) goto L7
            r6 = 1
            r8 = 30
        L7:
            int[] r1 = new int[r8]
            int r0 = r8 * 1000
            byte[] r4 = new byte[r0]
            java.util.LinkedList r5 = new java.util.LinkedList
            r5.<init>()
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            com.facebook.ads.redexgen.X.8k<com.facebook.ads.redexgen.X.IX> r0 = r7.A01     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            com.facebook.ads.redexgen.X.8j r0 = r0.A5O(r4, r1)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            r3.add(r0)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            int r2 = r0.A5P()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            java.util.List r5 = r7.A01(r5, r4, r1)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
        L28:
            boolean r0 = r0.A9h()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            if (r0 == 0) goto L4c
            if (r2 < r8) goto L32
            if (r6 == 0) goto L4c
        L32:
            if (r6 == 0) goto L35
            goto L3a
        L35:
            int r0 = r8 - r2
            int[] r1 = new int[r0]     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            goto L3e
        L3a:
            r0 = 0
            java.util.Arrays.fill(r1, r0)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
        L3e:
            com.facebook.ads.redexgen.X.8k<com.facebook.ads.redexgen.X.IX> r0 = r7.A01     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            com.facebook.ads.redexgen.X.8j r0 = r0.A5O(r4, r1)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            r3.add(r0)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            java.util.List r5 = r7.A01(r5, r4, r1)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            goto L28
        L4c:
            java.util.Iterator r2 = r5.iterator()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
        L50:
            boolean r0 = r2.hasNext()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            if (r0 == 0) goto L66
            java.lang.Object r0 = r2.next()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            com.facebook.ads.redexgen.X.8k<com.facebook.ads.redexgen.X.IX> r1 = r7.A02     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            byte[] r0 = A09(r0)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            r1.AFV(r0)     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            goto L50
        L66:
            java.util.Iterator r1 = r3.iterator()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
        L6a:
            boolean r0 = r1.hasNext()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r1.next()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            com.facebook.ads.redexgen.X.8j r0 = (com.facebook.ads.redexgen.X.InterfaceC02878j) r0     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            r0.A4l()     // Catch: com.facebook.ads.redexgen.X.C02978t -> L7a
            goto L6a
        L7a:
            r4 = move-exception
            com.facebook.ads.redexgen.X.Xb r0 = r7.A00
            com.facebook.ads.redexgen.X.7S r0 = r0.A04()
            boolean r0 = r0.A8f()
            if (r0 == 0) goto L96
            java.lang.String r3 = com.facebook.ads.redexgen.X.X2.A04
            r2 = 359(0x167, float:5.03E-43)
            r1 = 53
            r0 = 44
            java.lang.String r0 = A00(r2, r1, r0)
            android.util.Log.e(r3, r0, r4)
        L96:
            int r0 = com.facebook.ads.redexgen.X.C02717s.A2L
            r7.A05(r0, r4)
        L9b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.X2.A0C(int):java.util.List");
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void A43() {
        try {
            this.A01.clear();
            this.A02.clear();
        } catch (C02978t e) {
            if (this.A00.A04().A8f()) {
                Log.e(A04, A00(55, 30, 66), e);
            }
            A05(C02717s.A2I, e);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void AG8(final IX ix, final C8W<String> c8w) {
        Executor executor = LQ.A07;
        final InterfaceC02888k<IX> interfaceC02888k = this.A01;
        final C0895Xb c0895Xb = this.A00;
        LN.A00(executor, new AsyncTask<Void, Void, String>(ix, c8w, interfaceC02888k, c0895Xb) { // from class: com.facebook.ads.redexgen.X.8a
            public static byte[] A05;
            public static String[] A06 = {"eZRg0", "9V6E8W", "xj5QhV", "OA95VIvTvwhgOpg1JzD5APn5ld4Fxl09", "KVXKxw3vFVm2nsonOqXLQ2M9", "1wiEXg5TWKy6aTJl", "hr3sX5JQ1zlqribj", "Vt9t5ut5ZgjhHbMTByjzA5y3IT5Rov5"};

            @Nullable
            public C02978t A00;
            public final C7N A01;
            public final C8W<String> A02;
            public final InterfaceC02888k<IX> A03;
            public final IX A04;

            public static String A00(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 55);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A05 = new byte[]{26, Ev3Constants.Opcode.XOR8, 31, 31, 2, 31, Ev3Constants.Opcode.CP_EQ16, 0, 8, 30, 30, 12, 10, 8, Ev3Constants.Opcode.CP_EQ16, 14, 12, 3, 3, 2, 25, Ev3Constants.Opcode.CP_EQ16, 15, 8, Ev3Constants.Opcode.CP_EQ16, 3, 24, 1, 1, 13, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 9, 30, 24, 20, 9, 31, Ev3Constants.Opcode.AND8, 31, 26, 15, 26, 25, 26, 8, 30};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8k != com.facebook.ads.internal.eventstorage.record.RecordDatabase<com.facebook.ads.internal.logging.AdEvent> */
            {
                this.A04 = ix;
                this.A03 = interfaceC02888k;
                this.A02 = c8w;
                this.A01 = c0895Xb;
            }

            @Nullable
            private final String A01(Void... voidArr) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                String string = null;
                try {
                    try {
                        string = UUID.randomUUID().toString();
                        this.A01.A07().A8S(this.A04.A06().toString());
                    } catch (C02978t e) {
                        this.A00 = e;
                        InterfaceC02707r interfaceC02707rA07 = this.A01.A07();
                        String eventId = A00(44, 15, 76);
                        interfaceC02707rA07.A9C(eventId, C02717s.A2M, new C02727t(e));
                    }
                    if (TextUtils.isEmpty(this.A04.A08())) {
                        return null;
                    }
                    if (this.A01.A04().A8f()) {
                        String str = A00(29, 15, 118) + this.A04.A06().toString() + A00(0, 1, 13) + this.A04.A09().toString();
                    }
                    this.A03.AFV(X2.A07(this.A01, string, this.A04));
                    return string;
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    return null;
                }
            }

            private final void A03(String str) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A02.A02(str);
                    } else {
                        this.A02.A01(0, (String) Preconditions.checkNotNull(this.A00.getMessage(), A00(1, 28, 90)));
                    }
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                }
            }

            @Override // android.os.AsyncTask
            @Nullable
            public final /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                try {
                    return A01(voidArr);
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    if (A06[7].length() != 31) {
                        throw new RuntimeException();
                    }
                    A06[1] = "V";
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ void onPostExecute(String str) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return;
                }
                try {
                    A03(str);
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                }
            }
        }, new Void[0]);
    }
}
