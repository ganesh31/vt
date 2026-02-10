package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public final class KT {
    public static byte[] A00;
    public static String[] A01 = {"7ohGC5g", "BESl4Xd", "iUgFvmR9fU9rB14tb7We98OmvwePZ1", "TAphUfcpA", "kzqdOSSqZA4kTMjsfdu0WHMTMSeOJpsG", "kkWiSP6EEdgokKFwFZk1KzEPUpP5pdBL", "Sq5ynKeXE6NTcDzdnBNMA", "lzNSrnHLqWOxwLQ"};

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 114);
            if (A01[3].length() == 19) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "rgUP3FcFDVOOAnn";
            strArr[6] = "C5ye4JewP89EotTU6TfsV";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A00 = new byte[]{7, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR, 12, Ev3Constants.Opcode.CP_GTEQ16, 32, 12, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR, 12, Ev3Constants.Opcode.CP_GTEQ16, 32, 12, Ev3Constants.Opcode.MOVE32_16, 15, 12, 24, 10, 13, 12, Ev3Constants.Opcode.MOVEF_8, 9, 8, 30, 3, 20, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, 28, Ev3Constants.Opcode.OR16, 26, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 31, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.COM_GET, 22, 20, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND32, 24, 23, Ev3Constants.Opcode.COM_GET, 24, 43, 22, 24, 35, 39, 28, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, -19, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.AND32, -31, -24, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVEF_8, 39, -26, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, -26, -24, -21, Ev3Constants.Opcode.MOVE32_16, -24, -26, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, -26, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, 39, Ev3Constants.Opcode.MOVE8_32, -26, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, -26, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, -26, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, -26, -24, -21, Ev3Constants.Opcode.MOVE32_16, -24, -12, -26, 10, 43, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, -26, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, 0, -26, -21, Ev3Constants.Opcode.MOVE32_16, -12, -26, 21, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.MOVE8_32, -26, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, 0, -26, -21, Ev3Constants.Opcode.MOVE32_16, -9, -18, 3, -18, -30, -1, -10, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 0, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -18, -5, -15, -1, -4, -10, -15, -30, -1, -10, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -18, 2, 1, -11, -4, -1, -10, 1, 6, -57, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 0, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, 22, 13, Ev3Constants.Opcode.OR32, 13, 1, 30, 21, Ev3Constants.Opcode.WRITE8, 27, 28, 13, 29, Ev3Constants.Opcode.OR16, 17, Ev3Constants.Opcode.WRITE8, 28, 13, 30, 32, -26, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, 31, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, 13, 26, 16, 30, 27, 21, 16, 1, 30, 21, Ev3Constants.Opcode.WRITE8, 27, 28, 13, 29, Ev3Constants.Opcode.OR16, 17, Ev3Constants.Opcode.WRITE8, 28, 13, 30, 32, -26, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, 31, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVEF_8, 39, 27, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, -26, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, 0, -26, -24, -21, Ev3Constants.Opcode.MOVE32_16, -24, -12, -26, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 27, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, -26, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, 0, -26, -24, -21, Ev3Constants.Opcode.MOVE32_16, -24, -12, 1, -8, 13, -8, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, Ev3Constants.Opcode.COM_READDATA, -73, -71, -68, 10, -71, Ev3Constants.Opcode.MEMORY_USAGE, -73, -8, 5, -5, 9, 6, 0, -5, -20, 9, 0, -73, 10, -6, -1, -4, 4, -4, Ev3Constants.Opcode.COM_READDATA, -73, -71, -68, 10, -71, Ev3Constants.Opcode.MEMORY_USAGE};
    }

    static {
        A09();
    }

    public static Uri A00(String str) throws SecurityException {
        Uri uri = Uri.parse(str);
        C0895Xb c0895XbA00 = C7M.A00();
        if (c0895XbA00 != null) {
            boolean zA2D = IK.A2D(c0895XbA00);
            if (A01[4].charAt(6) != 'S') {
                throw new RuntimeException();
            }
            A01[4] = "EnCbrOSPna2eJt3ahTIDz2YGURRqGvvY";
            if (!zA2D) {
                return uri;
            }
        }
        if (!A0D(uri)) {
            Uri androidUri = A01(str);
            return androidUri;
        }
        A0A(str, uri);
        if (A01[0].length() == 17) {
            throw new RuntimeException();
        }
        A01[0] = "gq60LFwB18XMq";
        return uri;
    }

    public static Uri A01(String str) {
        try {
            URI uri = new URI(str);
            if (uri.isOpaque()) {
                Uri androidUri = A03(uri);
                A0B(str, uri, androidUri);
                return androidUri;
            }
            Uri androidUri2 = A02(uri);
            A0C(str, uri, androidUri2, false);
            return androidUri2;
        } catch (URISyntaxException e) {
            throw A04(str, e);
        }
    }

    public static Uri A02(URI uri) {
        return new Uri.Builder().scheme(uri.getScheme()).encodedAuthority(uri.getRawAuthority()).encodedPath(uri.getRawPath()).encodedQuery(uri.getRawQuery()).encodedFragment(uri.getRawFragment()).build();
    }

    public static Uri A03(URI uri) {
        return new Uri.Builder().scheme(uri.getScheme()).encodedOpaquePart(uri.getRawSchemeSpecificPart()).encodedFragment(uri.getRawFragment()).build();
    }

    public static SecurityException A04(String str, URISyntaxException uRISyntaxException) {
        return new SecurityException(String.format(Locale.US, A05(26, 36, 65), str, uRISyntaxException.getMessage()));
    }

    @Nullable
    public static URI A06(Uri uri) {
        try {
            URI uri2 = new URI(uri.toString());
            if (A0F(uri2, uri)) {
                return uri2;
            }
            return null;
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    public static URI A07(String str, Uri uri) {
        try {
            return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment());
        } catch (URISyntaxException e) {
            if (A01[3].length() == 19) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "2Q8u2ghBzy6EIpF";
            strArr[6] = "vCUILh5Fo1xS1klaxOFGD";
            URI uriA06 = A06(uri);
            if (uriA06 != null) {
                return uriA06;
            }
            throw A04(str, e);
        }
    }

    public static URI A08(String str, Uri uri) {
        try {
            return new URI(uri.getScheme(), uri.getSchemeSpecificPart(), uri.getFragment());
        } catch (URISyntaxException e) {
            throw A04(str, e);
        }
    }

    public static void A0A(String str, Uri uri) throws SecurityException {
        if (uri.isOpaque()) {
            URI javaUri = A08(str, uri);
            A0B(str, javaUri, uri);
        } else {
            URI uriA07 = A07(str, uri);
            A0C(str, uriA07, uri, A0F(uriA07, uri));
        }
    }

    public static void A0B(String str, URI uri, Uri uri2) {
        boolean zA0E = A0E(uri.getScheme(), uri2.getScheme());
        boolean zA0E2 = A0E(uri.getSchemeSpecificPart(), uri2.getSchemeSpecificPart());
        if (zA0E && zA0E2) {
            return;
        }
        String strA05 = A05(0, 0, 114);
        if (!zA0E) {
            strA05 = strA05 + String.format(Locale.US, A05(290, 46, 37), uri.getScheme(), uri2.getScheme());
        }
        if (!zA0E2) {
            strA05 = strA05 + String.format(Locale.US, A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 56, 58), uri.getSchemeSpecificPart(), uri2.getSchemeSpecificPart());
        }
        throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), uri.toString(), uri2.toString(), strA05, str));
    }

    public static void A0C(String str, URI uri, Uri uri2, boolean z) {
        boolean zA0E = A0E(uri.getScheme(), uri2.getScheme());
        boolean zA0E2 = A0E(uri.getAuthority(), uri2.getAuthority());
        boolean zA0E3 = A0E(uri.getPath(), uri2.getPath());
        String strA05 = A05(0, 0, 114);
        if (!zA0E) {
            strA05 = strA05 + String.format(Locale.US, A05(290, 46, 37), uri.getScheme(), uri2.getScheme());
        }
        if (!z && !zA0E2) {
            strA05 = strA05 + String.format(Locale.US, A05(140, 52, 27), uri.getAuthority(), uri2.getAuthority());
        }
        if (!zA0E3) {
            strA05 = strA05 + String.format(Locale.US, A05(248, 42, 84), uri.getPath(), uri2.getPath());
        }
        if (zA0E && zA0E2 && zA0E3) {
        } else {
            throw new SecurityException(String.format(Locale.US, A05(63, 77, 84), uri.toString(), uri2.toString(), strA05, str));
        }
    }

    public static boolean A0D(Uri uri) {
        if (uri.getScheme() == null) {
            return true;
        }
        return uri.getScheme().matches(A05(0, 26, 109));
    }

    public static boolean A0E(@Nullable String str, @Nullable String str2) {
        String strA05 = A05(0, 0, 114);
        if (str == null || str.equals(strA05)) {
            return str2 == null || str2.equals(strA05);
        }
        return str.equals(str2);
    }

    public static boolean A0F(URI uri, Uri uri2) {
        String host = uri2.getHost();
        String androidHost = uri.getHost();
        if (androidHost == null && host != null) {
            String androidHost2 = A05(62, 1, 23);
            if (host.contains(androidHost2)) {
                return true;
            }
        }
        return false;
    }
}
