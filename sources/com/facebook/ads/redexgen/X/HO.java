package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: assets/audience_network.dex */
public final class HO implements QG {
    public static byte[] A07;
    public static String[] A08 = {"Z3ZBH3trhaxMswGoeO0i3WMhBsCqcWgs", "P814sFImmOC", "INcscN3Z5kcfIuBeknVxelrdNm8ANoXs", "RvJjsajerkLdUat3TDI8NPR3DDSWtO", "ZLSXhw", "wxtWSqUF9a7Aw2d1StIocmcoa4QX", "58xAXbC3p", "Zj1UZNXOzFX"};
    public static final String A09;
    public InterfaceC02707r A00;
    public Executor A01;
    public boolean A02;
    public QL A03;
    public final QQ A04 = new C0506Hq();
    public final QV A05;
    public final QW A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final QF A01(QS qs) throws QT {
        String strA07 = A07(220, 7, 7);
        HttpURLConnection httpURLConnection = null;
        QF qfA05 = null;
        boolean z = false;
        try {
            try {
                this.A02 = false;
                HttpURLConnection httpURLConnectionA08 = A08(qs.A05(), KV.A04() ? A09() : null);
                A0H(httpURLConnectionA08, qs);
                A0G(httpURLConnectionA08, qs);
                if (this.A06.A8o()) {
                    this.A06.A9R(httpURLConnectionA08, qs.A06());
                }
                httpURLConnectionA08.connect();
                this.A02 = true;
                Set<String> setA01 = this.A03.A01();
                Set<String> setA02 = this.A03.A02();
                boolean z2 = (setA01 == null || setA01.isEmpty()) ? false : true;
                if (setA02 != null && !setA02.isEmpty()) {
                    z = true;
                }
                if ((httpURLConnectionA08 instanceof HttpsURLConnection) && (z2 || z)) {
                    try {
                        QX.A03((HttpsURLConnection) httpURLConnectionA08, setA01, setA02);
                    } catch (CertificateException e) {
                        this.A00.A9V(strA07, C02717s.A1y, new C02727t(e));
                    } catch (Exception e2) {
                        this.A00.A9V(strA07, C02717s.A1x, new C02727t(e2));
                    }
                }
                if (httpURLConnectionA08.getDoOutput() && qs.A06() != null) {
                    A00(httpURLConnectionA08, qs.A06());
                }
                QF qfA06 = httpURLConnectionA08.getDoInput() ? A06(httpURLConnectionA08) : new HR(httpURLConnectionA08, null);
                if (this.A06.A8o()) {
                    this.A06.A9S(qfA06);
                }
                httpURLConnectionA08.disconnect();
                return qfA06;
            } catch (Exception e3) {
                try {
                    try {
                        qfA05 = A05(null);
                        if (qfA05 == null || qfA05.A7m() <= 0) {
                            throw new QT(e3, qfA05);
                        }
                        if (this.A06.A8o()) {
                            this.A06.A9S(qfA05);
                        }
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        return qfA05;
                    } catch (Exception unused) {
                        Log.e(getClass().getSimpleName(), A07(117, 13, 53), e3);
                        if (qfA05 == null || qfA05.A7m() <= 0) {
                            throw new QT(e3, qfA05);
                        }
                        if (this.A06.A8o()) {
                            this.A06.A9S(qfA05);
                        }
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        return qfA05;
                    }
                } catch (Throwable unused2) {
                    if (qfA05 == null || qfA05.A7m() <= 0) {
                        throw new QT(e3, qfA05);
                    }
                    if (this.A06.A8o()) {
                        this.A06.A9S(qfA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return qfA05;
                }
            }
        } catch (Throwable th) {
            if (this.A06.A8o()) {
                this.A06.A9S(qfA05);
            }
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{16, 18, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, 14, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, 15, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NAN, 15, 14, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT16, 14, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, 14, Ev3Constants.Opcode.CP_EQF, 14, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, 14, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_INPUT, 14, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, 14, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, 9, 30, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, 28, 16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, 16, 13, 16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_NEQ16, 17, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, 1, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, 43, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND32, 13, 28, 31, 7, 26, 3, Ev3Constants.Opcode.CP_GT8, 13, 26, 26, 7, 26, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.MEMORY_WRITE, 127, 32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, 32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 39, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND16, 24, 4, 4, 0, Ev3Constants.Opcode.SELECT32, 0, 2, 31, 8, 9, Ev3Constants.Opcode.MOVE32_8, 31, 3, 4, 127, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_16};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 28 out of bounds for length 26
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017f A[PHI: r16 r18
      0x017f: PHI (r16v4 long) = (r16v1 long), (r16v5 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r18v3 long) = (r18v0 long), (r18v4 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ab A[PHI: r16 r18
      0x01ab: PHI (r16v2 long) = (r16v1 long), (r16v5 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]
      0x01ab: PHI (r18v1 long) = (r18v0 long), (r18v4 long) binds: [B:70:0x01a8, B:65:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.ads.redexgen.X.QF A0J(com.facebook.ads.redexgen.X.QS r25) throws com.facebook.ads.redexgen.X.QT, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.HO.A0J(com.facebook.ads.redexgen.X.QS):com.facebook.ads.redexgen.X.QF");
    }

    static {
        A0A();
        A09 = QG.class.getSimpleName();
    }

    public HO(QL ql, InterfaceC02707r interfaceC02707r, Executor executor) {
        A0B();
        this.A03 = ql;
        this.A06 = new HM(ql.A04());
        final QW qw = this.A06;
        this.A05 = new AbstractC0498Hi(qw) { // from class: com.facebook.ads.redexgen.X.4S
        };
        this.A01 = executor;
        this.A00 = interfaceC02707r;
    }

    private final int A00(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        OutputStream outputStreamADK = null;
        try {
            outputStreamADK = this.A05.ADK(httpURLConnection);
            if (outputStreamADK != null) {
                this.A05.AGA(outputStreamADK, bArr);
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (outputStreamADK != null) {
                try {
                    outputStreamADK.close();
                } catch (Exception unused) {
                }
            }
            return responseCode;
        } catch (Throwable th) {
            if (outputStreamADK != null) {
                try {
                    outputStreamADK.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    @Nullable
    private final QF A02(QS qs) {
        if (this.A03.A04()) {
            A0C(qs);
        }
        QF qfA01 = null;
        try {
            qfA01 = A01(qs);
            return qfA01;
        } catch (QT hre) {
            this.A05.AAy(hre);
            return qfA01;
        } catch (Exception e) {
            this.A05.AAy(new QT(e, qfA01));
            return qfA01;
        }
    }

    @Nullable
    private final QF A03(String str, QU qu, QO qo) {
        return A02(new C0490Ha(str, qu, qo));
    }

    @Nullable
    private final QF A04(String str, String str2, byte[] bArr, QO qo) {
        return A02(new HZ(str, null, str2, bArr, qo));
    }

    private final QF A05(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream = null;
        byte[] responseBody = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                responseBody = this.A05.ADw(errorStream);
            }
            HR hr = new HR(httpURLConnection, responseBody);
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused) {
                }
            }
            return hr;
        } catch (Throwable th) {
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private final QF A06(HttpURLConnection httpURLConnection) throws Exception {
        InputStream inputStreamADJ = null;
        byte[] responseBody = null;
        try {
            inputStreamADJ = this.A05.ADJ(httpURLConnection);
            if (inputStreamADJ != null) {
                responseBody = this.A05.ADw(inputStreamADJ);
            }
            HR hr = new HR(httpURLConnection, responseBody);
            if (inputStreamADJ != null) {
                try {
                    inputStreamADJ.close();
                } catch (Exception unused) {
                }
            }
            return hr;
        } catch (Throwable th) {
            if (inputStreamADJ != null) {
                try {
                    inputStreamADJ.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private final HttpURLConnection A08(String str, @Nullable Proxy proxy) throws IOException {
        try {
            new URL(str);
            TrafficStats.setThreadStatsTag(61453);
            return this.A05.ADI(str, proxy);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(str + A07(18, 19, 115), e);
        }
    }

    public static Proxy A09() throws NumberFormatException {
        Proxy proxy = Proxy.NO_PROXY;
        String property = System.getProperty(A07(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 14, 45));
        String proxyAddress = System.getProperty(A07(206, 14, 74));
        int i = -1;
        if (proxyAddress != null) {
            try {
                i = Integer.parseInt(proxyAddress);
            } catch (NumberFormatException unused) {
                return proxy;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(property);
        String[] strArr = A08;
        String portStr = strArr[0];
        if (portStr.charAt(28) == strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "UW2PAxLqNCWQ7bdKo0A7Pw4nSyNkIv";
        strArr2[6] = "26yRDH09B";
        if (!zIsEmpty && i > 0 && i <= 65535) {
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, i));
        }
        return proxy;
    }

    public static synchronized void A0B() {
        if (CookieHandler.getDefault() == null) {
            CookieHandler.setDefault(new CookieManager());
        }
    }

    private void A0C(QS qs) {
        StringBuilder sb = new StringBuilder(A07(182, 10, 17));
        boolean zEquals = qs.A03().equals(QR.A06);
        String strA07 = A07(41, 1, 33);
        if (zEquals && qs.A06() != null) {
            sb.append(A07(7, 5, 55));
            sb.append(new String(qs.A06(), Charset.forName(A07(130, 5, 42))));
            sb.append(strA07);
        }
        Map<String, String> mapA06 = qs.A02().A06();
        String[] strArr = A08;
        if (strArr[1].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "s0c02ga9sXqOOqZgqzjFkG4II3gfLx";
        strArr2[6] = "iECV1gT3x";
        for (Map.Entry<String, String> entry : mapA06.entrySet()) {
            sb.append(A07(2, 5, 74));
            sb.append(entry.getKey());
            sb.append(A07(66, 1, 118));
            sb.append(entry.getValue());
            sb.append(strA07);
        }
        sb.append(A07(0, 2, 109));
        sb.append(qs.A05());
        sb.append(strA07);
        String string = sb.toString();
        A0E(string, 1, (string.length() / 4000) + 1);
    }

    private void A0D(QS qs, QH qh) {
        QP executor = this.A04.A5m(this, qh, this.A01);
        executor.A5K(qs);
        if (this.A03.A04()) {
            A0C(qs);
        }
    }

    private void A0E(String str, int i, int i2) {
        String str2 = A09 + A07(12, 6, 114) + i + A07(65, 1, 35) + i2;
        if (str.length() > 4000) {
            str.substring(0, 4000);
            A0E(str.substring(4000), i + 1, i2);
        }
    }

    private void A0F(String str, String str2, byte[] bArr, QH qh, QO qo) {
        HZ req = new HZ(str, null, str2, bArr, qo);
        A0D(req, qh);
    }

    private void A0G(HttpURLConnection httpURLConnection, QS qs) {
        Map<String, String> mapA06 = qs.A02().A06();
        QE qeA05 = qs.A02().A05();
        for (String str : mapA06.keySet()) {
            httpURLConnection.setRequestProperty(str, mapA06.get(str));
        }
        if (qeA05 != null) {
            Map<String, String> mapA5Y = qeA05.A5Y(this.A03.A03());
            for (String str2 : mapA5Y.keySet()) {
                httpURLConnection.setRequestProperty(str2, mapA5Y.get(str2));
            }
        }
    }

    private final void A0H(HttpURLConnection httpURLConnection, QS qs) throws IOException {
        QO qoA02 = qs.A02();
        httpURLConnection.setConnectTimeout(qoA02.A00());
        httpURLConnection.setReadTimeout(qoA02.A02());
        this.A05.ADa(httpURLConnection, qs.A03(), qs.A04());
    }

    private final boolean A0I(Throwable th, long j, QS qs) {
        QO qoA02 = qs.A02();
        long elapsedTime = (System.currentTimeMillis() - j) + 10;
        if (this.A06.A8o()) {
            String str = A07(67, 15, 35) + elapsedTime + A07(42, 7, 23) + qoA02.A00() + A07(49, 7, 109) + qoA02.A02();
        }
        if (this.A02) {
            return elapsedTime >= ((long) qoA02.A02());
        }
        long jA00 = qoA02.A00();
        if (A08[5].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[3] = "UT6xnSlzbr9JaeC9T1uoRQiwoDXC3Y";
        strArr[6] = "g5URFCrsk";
        return elapsedTime >= jA00;
    }

    public final QL A0K() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.QG
    @Nullable
    @Deprecated
    public final QF ADS(String str, Map<String, String> parameters) {
        return A03(str, new QU(parameters), this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.QG
    @Nullable
    @Deprecated
    public final QF ADT(String str, byte[] bArr) {
        return A04(str, A07(135, 47, 70), bArr, this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.QG
    public final void ADU(String str, byte[] bArr, QH qh) {
        A0F(str, A07(135, 47, 70), bArr, qh, this.A03.A00());
    }
}
