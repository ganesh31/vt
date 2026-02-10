package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.EditText;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONException;

/* loaded from: assets/audience_network.dex */
public class TL implements InterfaceC0587La {
    public static byte[] A04;
    public static String[] A05 = {"ZQ30B3g1EnWzQxn3crjjGmBLF8czgnrz", "nRJ0geoMgiM0DOpSqitarteTb49iW4bu", "zkGhqanHWGORl0FJV2wFc9MBhnbxSqBt", "Ydk0P72aTQrHa0LOhdAcfW", "R4envBHR3aj", "p22B9bEQtnR9xLSz", "XdKDLLdRQiXAjT4HFpZKaT6yuzMG741E", "BfaY"};
    public C0895Xb A00;
    public C8A A01;
    public QG A02;
    public final Executor A03;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ WorkQueueKt.MASK);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A04 = new byte[]{Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, 10, Ev3Constants.Opcode.CP_EQF, 20, 16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, 23, Ev3Constants.Opcode.CP_LTF, 16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, 23, Ev3Constants.Opcode.JR, 21, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, 18, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, 16, Ev3Constants.Opcode.JR_NAN, 20, 21, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, 21, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE8_32, 32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQF, 27, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE32_32, 32, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT8, 32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE16_8, 11, 2, 23, Ev3Constants.Opcode.JR_NAN, 43, 2, 19, 19, 6, 13, 6, 7, Ev3Constants.Opcode.SELECT8, 27, 25, 25, 31, 9, 9, Ev3Constants.Opcode.AND16, 14, 21, 17, 31, 20, 14, 12, 25, 8, 10, 2, 31, 20, Ev3Constants.Opcode.MOVE8_32, 4, 9, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16};
    }

    static {
        A06();
    }

    public TL(Executor executor, C8A c8a, C0896Xc c0896Xc) {
        this.A00 = c0896Xc.A01();
        this.A02 = QY.A01(this.A00);
        this.A03 = executor;
        this.A01 = c8a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A04(String str) throws JSONException {
        QU qu = new QU();
        QU qu2 = new QU();
        QU qu3 = new QU();
        qu.put(A02(257, 15, 96), C02355y.A00().A03());
        qu.put(A02(220, 9, 112), A02(15, 15, 13));
        qu.put(A02(186, 11, 18), A02(0, 15, 38));
        qu.put(A02(174, 12, 5), A02(30, 48, 9));
        qu.put(A02(197, 11, 54), (System.currentTimeMillis() / 1000) + A02(0, 0, 125));
        String strA07 = this.A01.A07();
        if (strA07 != null) {
            qu3.put(A02(208, 12, 70), strA07);
        }
        if (A05[2].charAt(28) != 'S') {
            throw new RuntimeException();
        }
        A05[1] = "6c1y5rO2F72616lTK87Vm3xCzjJjlGKf";
        qu2.put(A02(229, 11, 59), str);
        String clientToken = C0577Kq.A01(qu3);
        qu2.put(A02(248, 9, 102), clientToken);
        String clientToken2 = C0577Kq.A01(qu2);
        qu.A04(A02(240, 8, 47), clientToken2);
        return qu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(C8A c8a) {
        this.A01 = c8a;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0587La
    public final void ACY() {
        Activity activityA00 = ActivityUtils.A00();
        if (activityA00 == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activityA00);
        builder.setTitle(A02(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 14, 28));
        EditText editText = new EditText(activityA00);
        editText.setSingleLine(false);
        editText.setImeOptions(1073741824);
        editText.setHint(A02(84, 65, 44));
        editText.setMaxLines(2);
        editText.setMinLines(2);
        builder.setView(editText);
        builder.setNegativeButton(A02(78, 6, 72), new LX(this));
        builder.setPositiveButton(A02(149, 11, WorkQueueKt.MASK), new LY(this, editText));
        builder.create().show();
    }
}
