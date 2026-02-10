package com.facebook.ads.redexgen.X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class UE implements IZ {
    public static byte[] A0D;
    public static String[] A0E = {"uc0mqsrp7zbVSSUmEXyUZJQCGufws", "8g6ahr3vPydrTtk22", "YNqtB8iJmO2uVaHpbt6P5K9KH1grqDjF", "oDfi3coiS1yTvP0yt", "tbJDZpprNJoNbXk4MBqAl5O83qYFAo", "QKETic0g2MOurTT1w7cfpFQ", "PRNEoz9kKM8OadepDD5IPPYNQZFvnMHX", "tq93tXY5KQrS9ibGckbvCktGGZhVZKfr"};
    public static final String A0F;
    public int A00;
    public long A01;
    public final long A02;
    public final long A03;
    public final ConnectivityManager A04;
    public final C0895Xb A06;
    public final IY A07;
    public final QG A08;
    public volatile boolean A0C;
    public final Runnable A0A = new UG(this);
    public final Runnable A09 = new UF(this);
    public final ThreadPoolExecutor A0B = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    public final Handler A05 = new Handler(Looper.getMainLooper());

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{Ev3Constants.Opcode.MAILBOX_WRITE, -22, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_SET, -73, Ev3Constants.Opcode.MAILBOX_READY, -26, -29, Ev3Constants.Opcode.COM_SET, -25, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.MAILBOX_OPEN, -23, Ev3Constants.Opcode.MAILBOX_OPEN, -31, -25, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.Opcode.COM_GET, 6, -15, -13, -2, 2, -9, -3, -4, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 5, -10, -9, -6, -13, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -14, -9, 1, -2, -17, 2, -15, -10, -9, -4, -11, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -13, 4, -13, -4, 2, 1, -68, -28, -10, 3, 7, -10, 3, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 1, 3, 0, -12, -10, 4, 4, -10, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 1, -14, 3, 5, -6, -14, -3, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -13, -14, 5, -12, -7, -67, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -12, 0, -1, 5, -6, -1, 6, -6, -1, -8, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 5, 0, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -1, -10, 9, 5, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 0, -1, -10, -65, 27, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, -24, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, -24, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, -24, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, -10, -17, 1, 14, 18, 1, 14, -68, 14, 1, 16, 17, 14, 10, 1, 0, -68, -3, -68, 10, 11, 10, Ev3Constants.Opcode.READ16, 15, 17, -1, -1, 1, 15, 15, 2, 17, 8, -68, 15, 16, -3, 16, 17, 15, -68, -1, 11, 0, 1, -68, 11, 2, -68, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_TEST, -30, -26, Ev3Constants.Opcode.COM_TEST, -30, Ev3Constants.Opcode.KEEP_ALIVE, -25, Ev3Constants.Opcode.COM_READDATA, -29, Ev3Constants.Opcode.KEEP_ALIVE, -27, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.KEEP_ALIVE, -28, -33, Ev3Constants.Opcode.KEEP_ALIVE, -32, -30, -33, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, -29, -29, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.COM_TEST, -26, Ev3Constants.Opcode.COM_TEST, -34, -28, -29, -100, Ev3Constants.Opcode.KEEP_ALIVE, -28, -30, -23, Ev3Constants.Opcode.MAILBOX_WRITE, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_WRITE, -34, -98, -17, 7, 5, 12, 12, 5, 10, 3, -68, 0, 5, 15, 12, -3, 16, -1, 4, -68, 0, 17, 1, -68, 16, 11, -68, 8, -3, -1, 7, -68, 11, 2, -68, -1, 11, 10, 10, 1, -1, 16, 5, 18, 5, 16, 21, Ev3Constants.Opcode.READ32, -31, -12, -12, -27, -19, -16, -12, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, -57, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, -22, -5, -22, -13, -7, -8, Ev3Constants.Opcode.AND8, 21, Ev3Constants.Opcode.RL16, 32, 35, 21, 24};
    }

    static {
        A07();
        A0F = IZ.class.getSimpleName();
    }

    public UE(C0895Xb c0895Xb, IY iy) {
        this.A07 = iy;
        this.A06 = c0895Xb;
        this.A04 = (ConnectivityManager) c0895Xb.getSystemService(A03(293, 12, 10));
        this.A08 = QY.A01(c0895Xb);
        this.A03 = IM.A0K(c0895Xb);
        this.A02 = IM.A0J(c0895Xb);
    }

    public static /* synthetic */ int A00(UE ue) {
        int i = ue.A00 + 1;
        ue.A00 = i;
        return i;
    }

    private void A05() {
        this.A06.A04().A8f();
        this.A00 = 0;
        this.A01 = 0L;
        if (this.A0B.getQueue().size() == 0) {
            this.A07.AAA();
        }
    }

    private void A06() {
        if (this.A00 >= IM.A09(this.A06)) {
            A05();
            A4t();
        } else {
            if (this.A00 == 1) {
                this.A01 = IM.A0I(this.A06);
            } else {
                this.A01 *= 2;
            }
            A4u();
        }
    }

    private void A08(long j) {
        this.A05.postDelayed(this.A09, j);
    }

    private void A09(JSONObject jSONObject) throws JSONException {
        Map<String, String> shortEvnData = this.A06.A03().A4W();
        for (Map.Entry<String, String> entry : shortEvnData.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
    }

    public final void A0B() throws JSONException {
        try {
            NetworkInfo activeNetwork = this.A04.getActiveNetworkInfo();
            if (activeNetwork == null || !activeNetwork.isConnectedOrConnecting()) {
                if (this.A06.A04().A8f()) {
                    Log.e(A0F, A03(240, 46, 68));
                }
                A08(this.A02);
                return;
            }
            this.A06.A04().A8f();
            JSONObject jSONObjectA4K = this.A07.A4K();
            if (jSONObjectA4K == null) {
                this.A06.A04().A8f();
                A05();
                return;
            }
            boolean zA8f = this.A06.A04().A8f();
            String strA03 = A03(309, 6, 45);
            if (zA8f && jSONObjectA4K.has(strA03)) {
                JSONArray jSONArray = jSONObjectA4K.getJSONArray(strA03);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String str = A03(4, 19, 27) + i + A03(0, 3, 88) + jSONArray.get(i);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A03(286, 7, 40), String.valueOf(this.A00));
            A09(jSONObject);
            jSONObjectA4K.put(A03(305, 4, 115), jSONObject);
            QU qu = new QU();
            qu.put(A03(315, 7, 92), jSONObjectA4K.toString());
            QF qfADT = this.A08.ADT(this.A06.A04().A6l(), qu.A08());
            String strA5s = qfADT != null ? qfADT.A5s() : null;
            if (!TextUtils.isEmpty(strA5s) && qfADT != null) {
                if (qfADT.A7m() != 200) {
                    if (this.A06.A04().A8f()) {
                        String responseBody = A0F;
                        Log.e(responseBody, A03(138, 48, 68) + qfADT.A7m() + A03(3, 1, 78));
                    }
                    int iA7m = qfADT.A7m();
                    if (A0E[4].length() != 29) {
                        String[] strArr = A0E;
                        strArr[1] = "880m74azdbQx5kAj6";
                        strArr[3] = "QSHShLBOeb5hWYBY9";
                        if (iA7m == 413 && IK.A1r(this.A06)) {
                            this.A07.ACG();
                            A05();
                            return;
                        } else {
                            if (jSONObjectA4K.has(strA03)) {
                                this.A07.AAh(jSONObjectA4K.getJSONArray(strA03));
                            }
                            A06();
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                if (!this.A07.AAj(new JSONArray(strA5s))) {
                    if (this.A06.A04().A8f()) {
                        Log.w(A0F, A03(186, 54, 24));
                    }
                    A06();
                    return;
                } else {
                    if (this.A07.A8p()) {
                        if (this.A06.A04().A8f()) {
                            Log.i(A0F, A03(58, 55, 57));
                        }
                        A06();
                        return;
                    }
                    A05();
                    return;
                }
            }
            if (this.A06.A04().A8f()) {
                Log.e(A0F, A03(113, 25, 112));
            }
            if (IK.A1i(this.A06) && jSONObjectA4K.has(strA03)) {
                this.A07.AAh(jSONObjectA4K.getJSONArray(strA03));
            }
            A06();
        } catch (Exception e) {
            if (this.A06.A04().A8f()) {
                Log.e(A0F, A03(23, 35, 54), e);
            }
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.X.IZ
    public final void A4t() {
        if (this.A0C) {
            return;
        }
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.IZ
    public final void A4u() {
        this.A0C = true;
        this.A05.removeCallbacks(this.A09);
        A08(this.A03);
    }
}
