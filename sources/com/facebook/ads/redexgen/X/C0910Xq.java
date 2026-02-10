package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.Xq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0910Xq implements InterfaceC02245n {
    public static byte[] A02;
    public static final String A03;
    public final InterfaceC02275q A00;
    public final C6M A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, 2, 7, Ev3Constants.Opcode.CP_LT32, 2, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 10, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.AND8, 10, 15, Ev3Constants.Opcode.SELECT16, 35, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, -13, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, 13, -13, -8, Ev3Constants.Opcode.CP_LT32, 25, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, -23, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, 3, -23, -18, Ev3Constants.Opcode.MOVEF_8, -33, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -31, -31, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_READY, -32, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -33, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, -34, -32, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, 19, 12, 9, 12, 13, 21, 12};
    }

    static {
        A02();
        A03 = C0910Xq.class.getSimpleName();
    }

    public C0910Xq(InterfaceC02275q interfaceC02275q, C0895Xb c0895Xb) {
        this.A00 = interfaceC02275q;
        this.A00.A3E(new C0912Xs(this));
        this.A01 = new C6M(c0895Xb);
        A01();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(0, 20, 114), Integer.valueOf(this.A00.A5l().size()));
        }
        for (InterfaceC02305t asset : this.A00.A5l()) {
            int i = C02265p.A00[asset.A7v().ordinal()];
            if (i == 1) {
                A04(asset.getUrl());
            } else if (i == 2) {
                A06(asset.getUrl());
            } else if (i == 3) {
                A05(asset.getUrl());
            }
        }
        this.A01.A0W(new C0911Xr(this), new C6F(A00(81, 36, 11), A00(125, 7, 46)));
    }

    private void A04(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(20, 20, 122), str);
        }
        C6K c6k = new C6K(str, -1, -1, A00(81, 36, 11), A00(125, 7, 46));
        c6k.A01 = A00(117, 8, 90);
        this.A01.A0b(c6k);
    }

    private void A05(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(40, 21, 99), str);
        }
        C6I c6i = new C6I(str, A00(81, 36, 11), A00(125, 7, 46));
        c6i.A04 = true;
        c6i.A02 = A00(117, 8, 90);
        this.A01.A0X(c6i);
    }

    private void A06(String str) {
        if (BuildConfigApi.isDebug()) {
            String.format(Locale.US, A00(61, 20, 89), str);
        }
        C6I c6i = new C6I(str, A00(81, 36, 11), A00(125, 7, 46));
        c6i.A04 = false;
        c6i.A02 = A00(117, 8, 90);
        this.A01.A0a(c6i);
    }
}
