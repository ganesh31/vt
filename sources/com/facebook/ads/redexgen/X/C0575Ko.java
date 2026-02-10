package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Ko, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0575Ko {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_32, 43, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_LTEQ8, 43, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, 32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.AND32, 39, 9, 14, 16};
    }

    public static String A01(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(15, 4, 23), i);
            jSONObject.put(A00(19, 11, 74), str);
            JSONObject errorMsgObj = jSONObject.put(A00(30, 3, WorkQueueKt.MASK), str2);
            errorMsgObj.toString();
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    @Nullable
    public static String A02(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strA00 = A00(0, 0, 103);
        if (zIsEmpty) {
            return strA00;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return strA00;
        }
        String extension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        return extension;
    }

    public static boolean A04(String str) {
        return A00(0, 15, 88).equalsIgnoreCase(A02(str));
    }
}
