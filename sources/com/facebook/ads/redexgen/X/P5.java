package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;

/* loaded from: assets/audience_network.dex */
public final class P5 {
    public static byte[] A05;
    public static String[] A06 = {"4IoXmskrHF1p6dXqKQn3apqXXvi8", "1tZtBqJSVjxeNtOdqegUYYfHC8", "yIG7nuwjW", "6uVpGgk4XMyp6iT3bnZwHJmMch5uofQt", "GVQj", "RdXauxF0SpMDtL", "yOCZ", "m5Wr6psr3K5zQ"};
    public Executor A00 = LQ.A06;
    public final C0896Xc A01;
    public final InterfaceC0596Lj A02;
    public final MC A03;

    @Nullable
    public final String A04;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQF, 30, 11, 11, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, 10, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, 10, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, 11, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQF, 11, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16};
        String[] strArr = A06;
        if (strArr[4].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[0] = "UxdDTxCBISRzTQMngmIIdhyBS5kV";
        strArr2[5] = "aUHRRDOUc27Pb9";
        A05 = bArr;
    }

    static {
        A04();
    }

    public P5(C0896Xc c0896Xc, MC mc, @Nullable String str, InterfaceC0596Lj interfaceC0596Lj) {
        this.A01 = c0896Xc;
        this.A03 = mc;
        this.A04 = str;
        this.A02 = interfaceC0596Lj;
    }

    @Nullable
    public static String A03(@Nullable RewardData rewardData, String str, String str2) throws SecurityException {
        String urlPrefix;
        if (rewardData != null) {
            String serverSideProxyURL = AdSettings.getUrlPrefix();
            if (serverSideProxyURL == null || serverSideProxyURL.isEmpty()) {
                urlPrefix = A02(68, 60, 14);
            } else {
                String urlPrefix2 = A02(5, 63, 42);
                urlPrefix = String.format(Locale.US, urlPrefix2, serverSideProxyURL);
            }
            Uri uriA00 = KT.A00(urlPrefix);
            Uri.Builder uriBuilder = new Uri.Builder();
            String urlPrefix3 = uriA00.getScheme();
            uriBuilder.scheme(urlPrefix3);
            String urlPrefix4 = uriA00.getAuthority();
            uriBuilder.authority(urlPrefix4);
            String urlPrefix5 = uriA00.getPath();
            uriBuilder.path(urlPrefix5);
            String urlPrefix6 = uriA00.getQuery();
            uriBuilder.query(urlPrefix6);
            String urlPrefix7 = uriA00.getFragment();
            uriBuilder.fragment(urlPrefix7);
            String userID = rewardData.getUserID();
            String urlPrefix8 = A02(134, 4, 59);
            uriBuilder.appendQueryParameter(urlPrefix8, userID);
            String currency = rewardData.getCurrency();
            String urlPrefix9 = A02(128, 2, 25);
            uriBuilder.appendQueryParameter(urlPrefix9, currency);
            String urlPrefix10 = A02(130, 4, 34);
            uriBuilder.appendQueryParameter(urlPrefix10, str);
            String urlPrefix11 = A02(0, 5, 40);
            uriBuilder.appendQueryParameter(urlPrefix11, str2);
            String urlPrefix12 = uriBuilder.build().toString();
            return urlPrefix12;
        }
        return null;
    }

    public final void A05() {
        if (!TextUtils.isEmpty(this.A04)) {
            AsyncTaskC0716Qa asyncTaskC0716Qa = new AsyncTaskC0716Qa(this.A01, new HashMap());
            asyncTaskC0716Qa.A07(new RI(this));
            asyncTaskC0716Qa.executeOnExecutor(this.A00, this.A04);
        }
    }
}
