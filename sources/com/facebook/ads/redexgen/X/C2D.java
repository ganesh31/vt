package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.adreportingconfig.AdReportingReason;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.2D, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2D {
    public static byte[] A01;
    public static String[] A02 = {"9okEwBsJnxm4XP2uMdCs1TTs0ipxbCrx", "KwR5WWC5sufK43WzM862skA54ooPALBv", "gy93sI55ZIYYvh5J8OUT9qm2p9", "dxYBmhUa98SUIpbIHX6MiqZ5bWUPty4B", "67xZp2aOxtSOd7RgrTL8HL2Ne7", "07dtCbgrw0W8dRsWClXlOnRD4KzojNVd", "fNc2y58JlCy0XZUWB5ryiRvO0DobwJiD", "gLrzPSgUGRY8V9c6gRfYWq9AMfEa3UYZ"};
    public static final String[] A03;
    public final C2J A00;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.COM_GET, -25, -8, -15, Ev3Constants.Opcode.OUTPUT_START, -25, -22, Ev3Constants.Opcode.OUTPUT_START, -25, -7, Ev3Constants.Opcode.OUTPUT_START, -11, -20, -20, -21, -12, -7, -17, -4, -21, Ev3Constants.Opcode.OUTPUT_START, -11, -8, Ev3Constants.Opcode.OUTPUT_START, -17, -12, -25, -10, -10, -8, -11, -10, -8, -17, -25, -6, -21, -69, -34, -102, -30, -29, -34, -34, -33, -24, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, -105, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT16, -7, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, -7, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVEF_16, -7, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ16, -7, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, -7, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, 7, -7, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ32, -7, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, 0, Ev3Constants.Opcode.CP_EQ16, -7, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, -7, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, -7, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, -7, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, -7, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, 24, Ev3Constants.Opcode.READ32, -25, -18, -14, Ev3Constants.Opcode.OUTPUT_RESET, -9, -11, Ev3Constants.Opcode.OUTPUT_RESET, -9, -16, -26, -25, -12, -11, -10, -29, -16, -26, Ev3Constants.Opcode.OUTPUT_RESET, -7, -22, -29, -10, Ev3Constants.Opcode.OUTPUT_RESET, -21, -11, Ev3Constants.Opcode.OUTPUT_RESET, -22, -29, -14, -14, -25, -16, -21, -16, -23, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MAILBOX_WRITE, -22, -5, Ev3Constants.Opcode.OUTPUT_RESET, -21, -11, Ev3Constants.Opcode.OUTPUT_RESET, -10, -22, -21, -11, Ev3Constants.Opcode.OUTPUT_RESET, -21, -16, -29, -14, -14, -12, -15, -14, -12, -21, -29, -10, -25, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_READ, -28, -33, -32, -101, -68, -33, 8, 28, Ev3Constants.Opcode.XOR16, 28, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MAILBOX_TEST, 28, 31, Ev3Constants.Opcode.MAILBOX_TEST, 43, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.XOR16, 30, 32, Ev3Constants.Opcode.RL32, -72, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -34, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, 19, Ev3Constants.Opcode.MOVE16_8, -27, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_16, -27, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, -27, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MAILBOX_TEST, -18, -7, -8, -5, -3, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.READ32, -19, -18, 0, 0, -69, 1, 0, 18, 0, 13, -69, -4, -1, 14, -69, 7, 4, 6, 0, -69, 15, 3, 4, 14, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_WRITE, -22, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_WRITEDATA, -34, Ev3Constants.Opcode.COM_READ, -70, Ev3Constants.Opcode.COM_READ, -28, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READ, -27, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -28, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, 0, 22, 28, 25, -57, 26, 28, 9, 20, 16, 26, 26, 16, 22, 21, -57, 16, 26, -57, 21, 22, 30, -57, 9, 12, 16, 21, 14, -57, 25, 12, 29, 16, 12, 30, 12, 11, Ev3Constants.Opcode.COM_TEST, -4, -2, -17, -14, -19, -15, -10, -3, -9, -15, -13, 1, -19, 3, 0, -9, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_TEST, -29, Ev3Constants.Opcode.COM_REMOVE, -33, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.MAILBOX_OPEN, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, 20, 23, 28, 23, Ev3Constants.Opcode.OR16, 22, 19, 18, 13, 18, 19, Ev3Constants.Opcode.OR16, 17, 32, 23, 30, Ev3Constants.Opcode.OR32, 23, 29, 28, 25, 28, Ev3Constants.Opcode.OR16, 28, Ev3Constants.Opcode.AND32, 27, 24, 23, 18, 27, 28, 23, 24, 18, 20, 23, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, 35, 32, 31, 26, Ev3Constants.Opcode.RL16, 32, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, 26, 28, 31, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 31, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, 31, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_F, 31, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_8, 31, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, 39, -26, -25, -30, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, -33, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -19, -18, -14, -25, -19, -20, -15, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, -28, Ev3Constants.Opcode.MAILBOX_OPEN, -27, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, -25, -23, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY, -23, Ev3Constants.Opcode.MAILBOX_READY, -27, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READY, -22, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_16, -11, -4, -13, -13, -16, -15, -11, -22, -16, -17, -32, -11, -26, -7, -11, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READY, -57, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, 22, 9, 20, 19, 22, 24, 3, 5, 8, 3, 10, 19, 16, 16, 19, 27, 3, 25, 20, 3, 12, 9, 5, 8, 13, 18, 11, 7, -6, 5, 4, 7, 9, -12, -10, -7, -12, 4, 5, 9, -2, 4, 3, 8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LTF};
    }

    static {
        A06();
        A03 = new String[]{A02(452, 7, 20), A02(459, 19, 105), A02(478, 25, 96), A02(503, 15, 30), A02(613, 9, 99), A02(622, 21, 8), A02(643, 27, 68), A02(670, 17, 53), A02(540, 21, 23), A02(ErrorMessages.ERROR_NXT_CANNOT_DETECT_LIGHT, 16, 83), A02(434, 18, 91), A02(398, 20, 78), A02(696, 20, 116), A02(352, 14, 46), A02(561, 25, 112)};
    }

    public C2D(C2J c2j) {
        this.A00 = c2j;
    }

    private String A00() {
        return A03(A02(478, 25, 96), A02(60, 69, 121));
    }

    private String A01() {
        return A03(A02(643, 27, 68), A02(129, 64, 34));
    }

    private String A03(String str, String str2) {
        String strA7o = this.A00.A7o(str, str2);
        if (strA7o == null) {
            return str2;
        }
        String value = A02(586, 4, 39);
        return strA7o.equals(value) ? str2 : strA7o;
    }

    public static List<C2H> A04(String str) throws JSONException {
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase(A02(586, 4, 39))) {
            return new ArrayList();
        }
        JSONArray jSONArray = new JSONArray(str);
        List<AdReportingReason> children = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = (JSONObject) jSONArray.get(i);
            C2H c2h = new C2H(jSONObject.getInt(A02(601, 12, 123)), jSONObject.getString(A02(590, 11, 33)), jSONObject.optString(A02(366, 16, 17)));
            Iterator<C2H> it = A04(jSONObject.optString(A02(382, 16, 100))).iterator();
            while (it.hasNext()) {
                c2h.A06(it.next());
            }
            children.add(c2h);
            if (A02[0].charAt(8) == 'D') {
                throw new RuntimeException();
            }
            A02[1] = "UoOnH9Hv65m0hYQCpY1Dh";
        }
        return children;
    }

    @Nullable
    public static Map<String, String> A05(@Nullable String str) {
        if (str == null || str.isEmpty() || str.equals(A02(350, 2, 65))) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (String str2 : A03) {
                if (!jSONObject.has(str2)) {
                    return null;
                }
                map.put(str2, jSONObject.getString(str2));
            }
            if (A04(jSONObject.getString(A02(670, 17, 53))).size() == 0) {
                A08(C02717s.A27, new C02727t(A02(239, 20, 101)));
                return null;
            }
            if (A04(jSONObject.getString(A02(503, 15, 30))).size() == 0) {
                A08(C02717s.A24, new C02727t(A02(221, 18, 10)));
                return null;
            }
            return map;
        } catch (JSONException e) {
            A08(C02717s.A26, new C02727t(e));
            return null;
        }
    }

    private final void A07() {
        C2I c2iA5A = this.A00.A5A();
        c2iA5A.ADj(A02(ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, 22, 120), 0L);
        c2iA5A.A3O();
    }

    public static void A08(int i, C02727t c02727t) {
        C0895Xb sdkContext = C7M.A00();
        if (sdkContext != null) {
            sdkContext.A07().A9C(A02(687, 9, 5), i, c02727t);
        }
    }

    public final long A09() {
        return this.A00.A71(A02(ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, 22, 120), 0L);
    }

    public final C2H A0A() {
        C2H c2h = new C2H(A00());
        try {
            for (C2H hideAdParent : A04(A03(A02(503, 15, 30), A02(0, 0, 94)))) {
                c2h.A06(hideAdParent);
            }
        } catch (JSONException e) {
            A07();
            A08(C02717s.A25, new C02727t(e));
        }
        return c2h;
    }

    public final C2H A0B() {
        C2H c2h = new C2H(A01());
        try {
            for (C2H reportAdParent : A04(A03(A02(670, 17, 53), A02(0, 0, 94)))) {
                c2h.A06(reportAdParent);
            }
        } catch (JSONException e) {
            A07();
            A08(C02717s.A28, new C02727t(e));
        }
        return c2h;
    }

    public final String A0C() {
        return A03(A02(352, 14, 46), A02(0, 0, 94));
    }

    public final String A0D() {
        return A03(A02(398, 20, 78), A02(312, 38, 71));
    }

    public final String A0E() {
        return A03(A02(ErrorMessages.ERROR_NXT_CANNOT_DETECT_LIGHT, 16, 83), A02(38, 10, 26));
    }

    public final String A0F() {
        return A03(A02(434, 18, 91), A02(48, 12, 9));
    }

    public final String A0G() {
        return A03(A02(459, 19, 105), A02(268, 23, 59));
    }

    public final String A0H() {
        return A03(A02(452, 7, 20), A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, 7, 27));
    }

    public final String A0I() {
        return A03(A02(561, 25, 112), A02(0, 0, 94));
    }

    public final String A0J() {
        return A03(A02(540, 21, 23), A02(200, 21, 91));
    }

    public final String A0K() {
        return A03(A02(622, 21, 8), A02(0, 38, 38));
    }

    public final String A0L() {
        return A03(A02(613, 9, 99), A02(259, 9, 41));
    }

    public final String A0M() {
        return A03(A02(696, 20, 116), A02(291, 21, 17));
    }

    public final void A0N(@Nullable String str) {
        Map<String, String> mapA05 = A05(str);
        if (mapA05 == null || mapA05.size() != A03.length) {
            return;
        }
        C2I c2iA5A = this.A00.A5A();
        for (String str2 : A03) {
            c2iA5A.ADk(str2, mapA05.get(str2));
        }
        c2iA5A.ADj(A02(ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, 22, 120), System.currentTimeMillis());
        c2iA5A.A3O();
    }

    public final boolean A0O(Context context, boolean z) {
        return (z || IK.A1y(context)) && ((A09() > 0L ? 1 : (A09() == 0L ? 0 : -1)) > 0);
    }
}
