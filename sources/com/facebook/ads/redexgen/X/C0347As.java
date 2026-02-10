package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.As, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0347As implements InterfaceC0820Ub {
    public static byte[] A0G;
    public static String[] A0H = {"75NS6XWtOFaqvUAv70pmXpUOnNLqFC62", "xNyAW7YuQe6", "JhVZQGcu6MYhTGFRaY9NVeSWQV9pZEhG", "Kya4laZJ5Yz4z7ubQErhqHVe", "a5xQ9UmIIc2iWER6a0yqQZDBwnw5LxXI", "JNGHth9iM2AZaEQIUYfWNR2mTS", "R", "WvGanvqVoE"};
    public static final AtomicReference<byte[]> A0I;
    public static final Pattern A0J;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C0467Gb A04;
    public InputStream A05;
    public HttpURLConnection A06;
    public boolean A07;
    public final int A08;
    public final int A09;

    @Nullable
    public final C0472Gi A0A;
    public final C0472Gi A0B = new C0472Gi();

    @Nullable
    public final InterfaceC0483Gt<? super C0347As> A0C;

    @Nullable
    public final InterfaceC0494He<String> A0D;
    public final String A0E;
    public final boolean A0F;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 57);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private HttpURLConnection A04(C0467Gb c0467Gb) throws IOException {
        HttpURLConnection httpURLConnectionA05;
        URL url = new URL(c0467Gb.A04.toString());
        byte[] bArr = c0467Gb.A06;
        long j = c0467Gb.A03;
        long j2 = c0467Gb.A02;
        boolean zA02 = c0467Gb.A02(1);
        if (!this.A0F) {
            return A05(url, bArr, j, j2, zA02, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new NoRouteToHostException(A03(125, 20, 38) + i2);
            }
            httpURLConnectionA05 = A05(url, bArr, j, j2, zA02, false);
            int responseCode = httpURLConnectionA05.getResponseCode();
            if (A0H[5].length() == 26) {
                A0H[3] = "FxIBfHo5MrM4KwNe65t8Xtniv5kx6";
                if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && (bArr != null || (responseCode != 307 && responseCode != 308))) {
                    break;
                }
                bArr = null;
                String headerField = httpURLConnectionA05.getHeaderField(A03(86, 8, 11));
                httpURLConnectionA05.disconnect();
                url = A06(url, headerField);
                i = i2;
            } else {
                throw new RuntimeException();
            }
        }
        return httpURLConnectionA05;
    }

    public static void A09() {
        A0G = new byte[]{3, 18, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, 35, 39, Ev3Constants.Opcode.MEMORY_WRITE, 22, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, 29, 28, 6, 23, 28, 6, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MOVEF_32, 23, 28, 21, 6, 26, Ev3Constants.Opcode.MOVE32_32, 22, 23, 13, 28, 23, 13, Ev3Constants.Opcode.CP_LTEQ8, 43, 24, 23, 30, 28, Ev3Constants.Opcode.MOVEF_32, 31, 28, 27, 15, 22, 14, Ev3Constants.Opcode.MOVE8_32, 14, 14, 10, Ev3Constants.Opcode.MOVEF_32, 27, 14, 27, Ev3Constants.Opcode.XOR16, 21, 15, 8, 25, 31, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, 28, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, 28, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, 39, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, 39, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, 26, 5, 25, 30, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, 19, 28, 31, 17, 24, Ev3Constants.Opcode.SELECT16, 9, 18, Ev3Constants.Opcode.SELECT16, 30, 18, 19, 19, 24, 30, 9, Ev3Constants.Opcode.SELECT16, 9, 18, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, 39, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, 39, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, 31, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, 18, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, 31, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, 21, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, 21, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, 15, 21, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GT8, 21, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, 8, 0, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ8, 3, 1, 5, 0, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ8, 3, 1, 7, 0, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ8, 3, 1, 12, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.RL8, 28, 16, 18, Ev3Constants.Opcode.CP_NEQ16, 30, 17, 27, 13, 16, 22, 27, Ev3Constants.Opcode.CP_NEQ16, 16, 20, 23, 11, 11, 15, Ev3Constants.Opcode.CP_NEQ16, 22, 17, 11, 26, 13, 17, 30, 19, Ev3Constants.Opcode.CP_NEQ16, 23, 11, 11, 15, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MOVE16_F, 11, 11, 15, 43, 13, 30, 17, 12, 15, 16, 13, 11, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.MOVEF_8, 23, 10, 17, 20, 26, 27, Ev3Constants.Opcode.MOVE16_32, 17, 15, 10, 11, Ev3Constants.Opcode.RL8, 11, 13, 26, 30, 18, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_NAN, 0, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, 0, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT32, 0, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, 0, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT32, 0, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ32, 10, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS};
    }

    static {
        A09();
        A0J = Pattern.compile(A03(300, 25, 17));
        A0I = new AtomicReference<>();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DefaultHttpDataSource> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.He != com.facebook.ads.internal.exoplayer2.thirdparty.util.Predicate<java.lang.String> */
    public C0347As(String str, @Nullable InterfaceC0494He<String> interfaceC0494He, @Nullable InterfaceC0483Gt<? super C0347As> interfaceC0483Gt, int i, int i2, boolean z, @Nullable C0472Gi c0472Gi) {
        this.A0E = HD.A02(str);
        this.A0D = interfaceC0494He;
        this.A0C = interfaceC0483Gt;
        this.A08 = i;
        this.A09 = i2;
        this.A0F = z;
        this.A0A = c0472Gi;
    }

    private int A00(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A02;
        if (j != -1) {
            long bytesRemaining = j - this.A00;
            if (bytesRemaining == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, bytesRemaining);
        }
        int i3 = this.A05.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.A02 == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.A00 += i3;
        InterfaceC0483Gt<? super C0347As> interfaceC0483Gt = this.A0C;
        if (interfaceC0483Gt != null) {
            interfaceC0483Gt.AAS(this, i3);
        }
        return i3;
    }

    private final long A01() {
        long j = this.A02;
        return j == -1 ? j : j - this.A00;
    }

    public static long A02(HttpURLConnection httpURLConnection) throws NumberFormatException {
        long jMax = -1;
        String headerField = httpURLConnection.getHeaderField(A03(16, 14, 75));
        boolean zIsEmpty = TextUtils.isEmpty(headerField);
        String strA03 = A03(296, 1, 50);
        String strA032 = A03(43, 21, 67);
        if (!zIsEmpty) {
            try {
                jMax = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                Log.e(strA032, A03(166, 27, 62) + headerField + strA03);
            }
        }
        String headerField2 = httpURLConnection.getHeaderField(A03(30, 13, 64));
        if (!TextUtils.isEmpty(headerField2)) {
            Matcher matcher = A0J.matcher(headerField2);
            if (matcher.find()) {
                try {
                    long j = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                    if (jMax < 0) {
                        return j;
                    }
                    if (jMax != j) {
                        Log.w(strA032, A03(64, 22, 5) + headerField + A03(297, 3, 12) + headerField2 + strA03);
                        jMax = Math.max(jMax, j);
                        return jMax;
                    }
                    return jMax;
                } catch (NumberFormatException unused2) {
                    Log.e(strA032, A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, 26, 6) + headerField2 + strA03);
                    return jMax;
                }
            }
            return jMax;
        }
        return jMax;
    }

    private HttpURLConnection A05(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.A08);
        httpURLConnection.setReadTimeout(this.A09);
        C0472Gi c0472Gi = this.A0A;
        if (c0472Gi != null) {
            for (Map.Entry<String, String> entry : c0472Gi.A00().entrySet()) {
                if (A0H[5].length() != 26) {
                    throw new RuntimeException();
                }
                A0H[2] = "kwRG9UknWr0Wgg7Rclu7tRHvEyTV8TJk";
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.A0B.A00().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = A03(325, 6, 40) + j + A03(0, 1, 23);
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(A03(120, 5, 5), str);
        }
        httpURLConnection.setRequestProperty(A03(286, 10, 38), this.A0E);
        if (!z) {
            httpURLConnection.setRequestProperty(A03(1, 15, 106), A03(474, 8, 50));
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod(A03(116, 4, 115));
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public static URL A06(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!A03(469, 5, 16).equals(protocol)) {
                if (A0H[5].length() != 26) {
                    throw new RuntimeException();
                }
                String[] strArr = A0H;
                strArr[0] = "w50J2iwlOiToEn9H8bpLD3B1mxiX4OkW";
                strArr[4] = "U5WpLDBGoG2FZlKlieC8pMIdD1ZiOapt";
                if (!A03(465, 4, 104).equals(protocol)) {
                    String protocol2 = A03(255, 31, 12) + protocol;
                    throw new ProtocolException(protocol2);
                }
            }
            return url2;
        }
        throw new ProtocolException(A03(94, 22, 62));
    }

    private void A07() {
        HttpURLConnection httpURLConnection = this.A06;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(A03(43, 21, 67), A03(219, 36, 43), e);
            }
            this.A06 = null;
        }
    }

    private void A08() throws IOException {
        if (this.A01 == this.A03) {
            return;
        }
        byte[] andSet = A0I.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.A01;
            long j2 = this.A03;
            if (j != j2) {
                int readLength = (int) Math.min(j2 - j, andSet.length);
                int i = this.A05.read(andSet, 0, readLength);
                if (!Thread.currentThread().isInterrupted()) {
                    if (i != -1) {
                        this.A01 += i;
                        InterfaceC0483Gt<? super C0347As> interfaceC0483Gt = this.A0C;
                        if (interfaceC0483Gt != null) {
                            interfaceC0483Gt.AAS(this, i);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    throw new InterruptedIOException();
                }
            } else {
                A0I.set(andSet);
                return;
            }
        }
    }

    public static void A0A(HttpURLConnection httpURLConnection, long j) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (C0508Hs.A02 != 19) {
            int i = C0508Hs.A02;
            String[] strArr = A0H;
            if (strArr[6].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A0H[5] = "h9vUSf3vBaluOAcyH2LsyeRcof";
            if (i != 20) {
                return;
            }
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if (A03(331, 65, 70).equals(name) || A03(396, 69, 23).equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                String className = A03(482, 20, 48);
                Method declaredMethod = superclass.getDeclaredMethod(className, new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        HttpURLConnection httpURLConnection = this.A06;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0467Gb c0467Gb) throws IOException, NumberFormatException {
        String strA03 = A03(145, 21, 68);
        this.A04 = c0467Gb;
        long j = 0;
        this.A00 = 0L;
        this.A01 = 0L;
        try {
            this.A06 = A04(c0467Gb);
            try {
                strA03 = this.A06.getResponseCode();
                if (strA03 < 200 || strA03 > 299) {
                    Map<String, List<String>> headerFields = this.A06.getHeaderFields();
                    A07();
                    C0821Uc exception = new C0821Uc(strA03, headerFields, c0467Gb);
                    if (strA03 == 416) {
                        exception.initCause(new GY(0));
                        throw exception;
                    }
                    throw exception;
                }
                String contentType = this.A06.getContentType();
                InterfaceC0494He<String> interfaceC0494He = this.A0D;
                if (interfaceC0494He == null || interfaceC0494He.A5J(contentType)) {
                    if (strA03 == 200 && c0467Gb.A03 != 0) {
                        j = c0467Gb.A03;
                    }
                    this.A03 = j;
                    if (c0467Gb.A02(1)) {
                        this.A02 = c0467Gb.A02;
                    } else {
                        if (c0467Gb.A02 != -1) {
                            this.A02 = c0467Gb.A02;
                        } else {
                            long jA02 = A02(this.A06);
                            this.A02 = jA02 != -1 ? jA02 - this.A03 : -1L;
                        }
                    }
                    try {
                        this.A05 = this.A06.getInputStream();
                        this.A07 = true;
                        if (A0H[3].length() == 12) {
                            throw new RuntimeException();
                        }
                        A0H[5] = "XiMfcr3WVIXoNOmeCAyNU6k9qp";
                        InterfaceC0483Gt<? super C0347As> interfaceC0483Gt = this.A0C;
                        if (interfaceC0483Gt != null) {
                            interfaceC0483Gt.ACq(this, c0467Gb);
                        }
                        return this.A02;
                    } catch (IOException e) {
                        A07();
                        throw new C0471Gh(e, c0467Gb, 1);
                    }
                }
                A07();
                throw new C0822Ud(contentType, c0467Gb);
            } catch (IOException e2) {
                A07();
                throw new C0471Gh(strA03 + c0467Gb.A04.toString(), e2, c0467Gb, 1);
            }
        } catch (IOException e3) {
            throw new C0471Gh(((String) strA03) + c0467Gb.A04.toString(), e3, c0467Gb, 1);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws C0471Gh {
        try {
            if (this.A05 != null) {
                A0A(this.A06, A01());
                try {
                    this.A05.close();
                } catch (IOException e) {
                    throw new C0471Gh(e, this.A04, 3);
                }
            }
            this.A05 = null;
            A07();
            if (this.A07) {
                this.A07 = false;
                if (A0H[3].length() == 12) {
                    throw new RuntimeException();
                }
                A0H[2] = "ZeceMaPZKUeIsAeOgTMm1DjiML2ItOMm";
                InterfaceC0483Gt<? super C0347As> interfaceC0483Gt = this.A0C;
                if (interfaceC0483Gt != null) {
                    interfaceC0483Gt.ACp(this);
                }
            }
        } catch (Throwable th) {
            this.A05 = null;
            A07();
            if (this.A07) {
                this.A07 = false;
                InterfaceC0483Gt<? super C0347As> interfaceC0483Gt2 = this.A0C;
                if (interfaceC0483Gt2 != null) {
                    interfaceC0483Gt2.ACp(this);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            A08();
            return A00(bArr, i, i2);
        } catch (IOException e) {
            throw new C0471Gh(e, this.A04, 2);
        }
    }
}
