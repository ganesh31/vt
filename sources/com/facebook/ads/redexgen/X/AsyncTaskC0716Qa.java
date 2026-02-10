package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.Qa, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class AsyncTaskC0716Qa extends AsyncTask<String, Void, C0717Qb> {
    public static byte[] A05;
    public static String[] A06 = {"iMGBqiSHm2uYyOurEO", "JHkNge3qKUrOixxb", "Efd0ZU7p6XsOViiGEn9FTnCEMV0phXsZ", "Qqux8MYyckh5CceEy", "ksejtLtP", "6qwv67", "yXEFufBpuo", "JuPO8KFa"};
    public static final String A07;
    public static final Set<String> A08;
    public C7N A00;
    public QF A01;
    public QZ A02;
    public Map<String, String> A03;
    public Map<String, String> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final C0717Qb A00(String... strArr) throws Throwable {
        if (C0557Jt.A02(this)) {
            return null;
        }
        try {
            String str = strArr[0];
            if (!TextUtils.isEmpty(str) && !A08.contains(str)) {
                String strA02 = A02(str);
                if (this.A03 != null && !this.A03.isEmpty()) {
                    for (Map.Entry<String, String> entry : this.A03.entrySet()) {
                        strA02 = A03(strA02, entry.getKey(), entry.getValue());
                    }
                }
                int i = 1;
                while (true) {
                    int i2 = i + 1;
                    if (i > 2) {
                        return null;
                    }
                    if (A06(strA02)) {
                        return new C0717Qb(this.A01);
                    }
                    i = i2;
                }
            }
            return null;
        } catch (Throwable th) {
            if (A06[6].length() == 31) {
                throw new RuntimeException();
            }
            A06[6] = "dO3qGWbyMuVAZQTwO1X30zVxIjEEo";
            C0557Jt.A00(th, this);
            return null;
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{Ev3Constants.Opcode.MOVE8_8, 0, 3, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR16, 22, 22, 11, 22, Ev3Constants.Opcode.CP_LT8, 11, 20, 1, 10, 13, 10, 3, Ev3Constants.Opcode.CP_LT8, 17, 22, 8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32};
    }

    static {
        A04();
        A07 = AsyncTaskC0716Qa.class.getSimpleName();
        A08 = new HashSet();
        A08.add(A01(0, 1, 73));
        A08.add(A01(29, 4, 24));
    }

    public AsyncTaskC0716Qa(C7N c7n) {
        this(c7n, null, null);
    }

    public AsyncTaskC0716Qa(C7N c7n, Map<String, String> extraData) {
        this(c7n, extraData, null);
    }

    public AsyncTaskC0716Qa(C7N c7n, @Nullable Map<String, String> extraData, @Nullable Map<String, String> postData) {
        this.A00 = c7n;
        this.A03 = extraData != null ? new HashMap(extraData) : null;
        this.A04 = postData != null ? new HashMap(postData) : null;
    }

    private String A02(String str) {
        try {
            return A03(str, A01(23, 6, 65), C0577Kq.A01(this.A00.A03().A5k()));
        } catch (Exception unused) {
            return str;
        }
    }

    private String A03(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        String strA01 = A01(3, 1, 92);
        if (str.contains(strA01)) {
            strA01 = A01(1, 1, 124);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(strA01);
        sb.append(str2);
        String prepend = A01(2, 1, 100);
        sb.append(prepend);
        String prepend2 = URLEncoder.encode(str3);
        sb.append(prepend2);
        String prepend3 = sb.toString();
        return prepend3;
    }

    private final void A05(C0717Qb response) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A02 != null) {
                this.A02.ADg(response);
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    private boolean A06(String str) {
        QF qfADS;
        QG qgA00 = QY.A00(this.A00);
        try {
            if (this.A04 == null || this.A04.size() == 0) {
                qfADS = qgA00.ADS(str, new QU());
            } else {
                QU params = new QU();
                params.A05(this.A04);
                qfADS = qgA00.ADT(str, params.A08());
            }
            this.A01 = qfADS;
        } catch (Exception e) {
            Log.e(A07, A01(4, 19, 62) + str, e);
        }
        QF qf = this.A01;
        return qf != null && qf.A7m() == 200;
    }

    public final void A07(QZ qz) {
        this.A02 = qz;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ C0717Qb doInBackground(String[] strArr) throws Throwable {
        if (C0557Jt.A02(this)) {
            return null;
        }
        try {
            return A00(strArr);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        QZ qz = this.A02;
        if (qz != null) {
            qz.ADe();
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(C0717Qb c0717Qb) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            A05(c0717Qb);
        } catch (Throwable th) {
            if (A06[3].length() != 17) {
                throw new RuntimeException();
            }
            A06[2] = "KahWFkeddZk466vYoInqTxrEqXEaISmf";
            C0557Jt.A00(th, this);
        }
    }
}
