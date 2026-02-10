package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.kawa.functions.LispEscapeFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class JK {
    public static byte[] A04;
    public static String[] A05 = {"YPLhW1YthHwH", "C5pYKBzTNFhaTyoOn8CLtRZjld8VucJT", "nwsPGMG6WiL6DBh0FHrHZ0R5IXcuLobJ", "gK87iCVuQY9qRaZHEz4I1", "yLpaI56t1HZbTv34O8DVm8KvrNdbdGTz", "u7C3r8DCX9eoMUGzC5EwjUGrObNKQaYD", "hw4dG9XbulEGH2HnH1CXedNx1Lx9pLFE", "teiwDyYVI0VIQpP4hHHpy5xIPHWhYAA5"};
    public final JJ A00;

    @Nullable
    public final Long A01;

    @Nullable
    public final String A02;

    @Nullable
    public final String A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public JK(C7N c7n, @Nullable String str, @Nullable String str2, @Nullable JF jf) throws JB {
        String strA01 = A01(270, 21, 101);
        String strA012 = A01(291, 11, 100);
        String strA013 = A01(247, 14, 65);
        String strA014 = A01(310, 4, 74);
        String strA015 = A01(302, 8, 85);
        if (TextUtils.isEmpty(str)) {
            this.A00 = JJ.A03;
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (JI.A00[JJ.valueOf(jSONObject.getString(strA014).toUpperCase()).ordinal()] != 1) {
                throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(210, 28, 16) + jSONObject.getString(strA014));
            }
            this.A00 = JJ.A02;
            this.A01 = Long.valueOf(jSONObject.getString(A01(LispEscapeFormat.ESCAPE_NORMAL, 6, 45)));
            if (jSONObject.has(strA013)) {
                this.A02 = jSONObject.getString(strA013);
            } else {
                this.A02 = null;
            }
            this.A03 = jSONObject.getString(A01(261, 9, 2));
            if (!jSONObject.getString(strA012).equals(c7n.A04().A80())) {
                throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(0, 54, 78), this.A01, jSONObject.getString(strA012), c7n.A04().A80()));
            }
            if (!jSONObject.getString(strA01).equals(str2)) {
                throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(54, 50, 34), this.A01, jSONObject.getString(strA01), str2));
            }
            HashSet hashSet = new HashSet(Arrays.asList(Integer.valueOf(JF.A0G.A03()), Integer.valueOf(JF.A0J.A03()), Integer.valueOf(JF.A0H.A03()), Integer.valueOf(JF.A0I.A03())));
            if (jSONObject.getInt(strA015) != jf.A03()) {
                if (!hashSet.contains(Integer.valueOf(jSONObject.getInt(strA015))) || !hashSet.contains(Integer.valueOf(jf.A03()))) {
                    throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(104, 48, 77), this.A01, Integer.valueOf(jSONObject.getInt(strA015)), jf));
                }
            }
        } catch (JSONException e) {
            c7n.A07().A9C(A01(238, 3, 37), C02717s.A0P, new C02727t(e));
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-13, 26, 21, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, 21, Ev3Constants.Opcode.COM_READDATA, 23, 32, 35, Ev3Constants.Opcode.COM_READDATA, 4, -11, -4, Ev3Constants.Opcode.COM_READDATA, 39, 22, 35, Ev3Constants.Opcode.AND8, 26, 32, 31, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.COM_READDATA, 19, 22, 26, 31, 24, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, 22, 21, Ev3Constants.Opcode.COM_READDATA, 32, 31, Ev3Constants.Opcode.COM_READDATA, 4, -11, -4, Ev3Constants.Opcode.COM_READDATA, 39, 22, 35, Ev3Constants.Opcode.AND8, 26, 32, 31, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.AND8, -57, -18, -23, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -23, Ev3Constants.Opcode.OUTPUT_SPEED, -21, -12, -9, Ev3Constants.Opcode.OUTPUT_SPEED, -11, -15, -26, -24, -22, -14, -22, -13, -7, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -8, Ev3Constants.Opcode.OUTPUT_SPEED, -25, -22, -18, -13, -20, Ev3Constants.Opcode.OUTPUT_SPEED, -6, -8, -22, -23, Ev3Constants.Opcode.OUTPUT_SPEED, -12, -13, Ev3Constants.Opcode.OUTPUT_SPEED, -11, -15, -26, -24, -22, -14, -22, -13, -7, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -8, -14, 25, 20, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, 20, Ev3Constants.Opcode.COM_READY, 22, 31, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.AND8, 21, 29, 32, 28, 17, Ev3Constants.Opcode.AND8, 21, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, 35, Ev3Constants.Opcode.COM_READY, 18, 21, 25, 30, 23, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.AND16, 35, 21, 20, Ev3Constants.Opcode.COM_READY, 31, 30, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.AND8, 21, 29, 32, 28, 17, Ev3Constants.Opcode.AND8, 21, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, 35, -57, -20, -12, -33, -22, -25, -30, -98, Ev3Constants.Opcode.FILE, -25, -30, Ev3Constants.Opcode.WRITE32, -33, -9, -22, -19, -33, -30, 15, 32, Ev3Constants.Opcode.XOR8, 43, 39, 28, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.MAILBOX_TEST, -32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MOVE8_16, 28, 39, Ev3Constants.Opcode.AND8, 31, Ev3Constants.Opcode.MAILBOX_TEST, 29, 28, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.XOR8, 43, 39, 28, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.READ8, -31, -26, -24, -29, -29, -30, -27, -25, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -75, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_SET, -20, -33, -30, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -25, -20, -29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -23, -8, -15, -14, -7, -12, -17, -7, -12, 6, 13, 8, 3, 24, 13, 17, 9, 3, 24, 19, 15, 9, 18, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, 29, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, 25, Ev3Constants.Opcode.RL8, 29, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 29, 18};
    }

    static {
        A02();
    }

    public JK() {
        this.A00 = JJ.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    }

    @Nullable
    public static JF A00(String str) throws JB {
        try {
            return JF.A00(new JSONObject(str).getInt(A01(302, 8, 85)));
        } catch (JSONException e) {
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
        }
    }

    public static void A03(JF jf) throws JB {
        if (JF.A0F.equals(jf) || JF.A0D.equals(jf) || JF.A0E.equals(jf) || JF.A0C.equals(jf)) {
        } else {
            throw new JB(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(170, 40, 88), Integer.valueOf(jf.A03())));
        }
    }

    @Nullable
    public final String A04() {
        Long l = this.A01;
        if (l == null) {
            return null;
        }
        String string = l.toString();
        if (A05[5].charAt(0) == 'P') {
            throw new RuntimeException();
        }
        A05[2] = "nWWGWN2JOSzWcz2EKeaa2WFuGi6FMoRa";
        return string;
    }

    @Nullable
    public final String A05() {
        return this.A02;
    }

    public final boolean A06() {
        return this.A00 != JJ.A03;
    }
}
