package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wo, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0882Wo implements AV {
    public static byte[] A01;
    public static String[] A02 = {"uFnK", "23brwyJGPu3ZknDoMNdw3hVXVLFEULQy", "FtMR8ROvDO4Zz8SuhvbrIDHAZ1hbcqSx", "4tDbtxEkY45WyXaQwFKWRvOHK17MthWz", "P3L0", "jQPyzSgXTRUrKPul", "L4bq6z2eevSU7Qg95t0o6YCr4fHdh5", "Io3idew6HPzrUVEIzO8xEfp6xkmYSMtW"};
    public final /* synthetic */ C0881Wn A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[5].length() == 27) {
                throw new RuntimeException();
            }
            A02[5] = "3SKjhf7gYf6c2NzhB";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 109);
            i4++;
        }
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, 18, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, 35, 0, 5, 2, 25, 31, 5, 3, Ev3Constants.Opcode.CP_NEQ8, 17, 5, 20, 25, 31, Ev3Constants.Opcode.CP_NEQ8, 4, 25, 29, 21, 3, 4, 17, 29, 0, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ8, 22, 2, 17, 29, 21, Ev3Constants.Opcode.CP_NEQ8, 0, 31, 3, 25, 4, 25, 31, 30, Ev3Constants.Opcode.CP_NEQ8, 29, 25, 3, 29, 17, 4, 19, 24, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_8, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_8};
    }

    static {
        A01();
    }

    public C0882Wo(C0881Wn c0881Wn) {
        this.A00 = c0881Wn;
    }

    public /* synthetic */ C0882Wo(C0881Wn c0881Wn, AY ay) {
        this(c0881Wn);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ABO(long j) {
        Log.w(A00(2, 10, 112), A00(12, 41, 54) + j);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void AC8(long j, long j2, long j3, long j4) {
        StringBuilder sb = new StringBuilder();
        sb.append(A00(53, 52, 29));
        sb.append(j);
        String strA00 = A00(0, 2, 44);
        sb.append(strA00);
        sb.append(j2);
        sb.append(strA00);
        sb.append(j3);
        sb.append(strA00);
        sb.append(j4);
        sb.append(strA00);
        sb.append(this.A00.A03());
        sb.append(strA00);
        sb.append(this.A00.A04());
        String string = sb.toString();
        if (!C0881Wn.A0q) {
            String message = A00(2, 10, 112);
            Log.w(message, string);
            return;
        }
        throw new C0330Ab(string, null);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ACj(long j, long j2, long j3, long j4) {
        StringBuilder sb = new StringBuilder();
        sb.append(A00(105, 50, 113));
        sb.append(j);
        String strA00 = A00(0, 2, 44);
        sb.append(strA00);
        sb.append(j2);
        sb.append(strA00);
        sb.append(j3);
        sb.append(strA00);
        sb.append(j4);
        sb.append(strA00);
        sb.append(this.A00.A03());
        sb.append(strA00);
        sb.append(this.A00.A04());
        String string = sb.toString();
        if (C0881Wn.A0q) {
            throw new C0330Ab(string, null);
        }
        String[] strArr = A02;
        String str = strArr[4];
        String message = strArr[0];
        if (str.length() != message.length()) {
            throw new RuntimeException();
        }
        A02[3] = "q4b4TTgkvPPQBYTsQFxk23ASltXkXf65";
        String message2 = A00(2, 10, 112);
        Log.w(message2, string);
    }

    @Override // com.facebook.ads.redexgen.X.AV
    public final void ACr(int i, long j) {
        if (this.A00.A0R != null) {
            this.A00.A0R.ACs(i, j, SystemClock.elapsedRealtime() - this.A00.A0E);
        }
    }
}
