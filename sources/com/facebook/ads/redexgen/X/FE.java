package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class FE extends AbstractC0991aM {
    public static byte[] A02;
    public static String[] A03 = {"eZwrQOnpnpQE2xbRo0zNjy7tlobdqdqH", "SFt7WwZUn", "NjRPf9lXQVcUlHZaPZ2tHyzwDKEOZm5m", "vsw9aGbGyLBdbL44W3z8tEYPUFR7w9", "bZApvv", "GYK1wV", "jBSwIULngy0dc0IzE6SbgF9ev3BAFzHy", "9HFC3JFq8"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 27;
            String[] strArr = A03;
            if (strArr[6].charAt(23) == strArr[0].charAt(23)) {
                throw new RuntimeException();
            }
            A03[3] = "uqLwDcTKX4SWJds2FMBMp5QNw2MnWtU";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final List<Intent> A05() throws SecurityException {
        List<C00950k> listA04 = A04();
        ArrayList arrayList = new ArrayList();
        if (listA04 != null) {
            Iterator<C00950k> it = listA04.iterator();
            while (it.hasNext()) {
                Intent intentA00 = A00(it.next());
                if (intentA00 != null) {
                    arrayList.add(intentA00);
                }
            }
        }
        return arrayList;
    }

    public static void A06() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_GT32, -105, -105, -108, -105, Ev3Constants.Opcode.CP_LT16, -107, Ev3Constants.Opcode.TIMER_READY, -105, -104, Ev3Constants.Opcode.RANDOM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.TIMER_READY, -107, -107, -104, Ev3Constants.Opcode.RANDOM, -103, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_DRAW, -97, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_POSITION, -97, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SELECT32, -29, -27, -5, 8, -2, 12, 9, 3, -2, -108, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -105, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, -100, -105, Ev3Constants.Opcode.PORT_CNV_OUTPUT, -100, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POLARITY, -104, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.PORT_CNV_OUTPUT, -108, -106, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POWER, -75, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_EQF, -105, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READY, -104, -8, 7, 7, 10, 0, 11, -4, -10, -5, -8, 11, -8, -3, -15, 2, -5, -11, 4, Ev3Constants.Opcode.READ32, -65, -65, -12, -11, 4, -15, -7, -4, 3, Ev3Constants.Opcode.WRITEF, -7, -12, Ev3Constants.Opcode.WRITE16, -75, 3, -26, -25, Ev3Constants.Opcode.MAILBOX_READY, -27, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READY, -25, -29, -32, -27, -30, -108, -107, Ev3Constants.Opcode.BP2, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_DRAW, -104, -103, -108, -105, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_DRAW, -102, -105, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, -34, -33, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ32, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEFILE, -70, Ev3Constants.Opcode.OUTPUT_POSITION, -68, -67, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -72, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, -65, -71, Ev3Constants.Opcode.ARRAY_READ, -66, -10, -9, -14, -11, -24, -30, -8, -11, -17, -96, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -100, -97, -110, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.OUTPUT_RESET, -97, -103, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.OUTPUT_POWER, -110, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP_SET, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.RANDOM, -103, -103, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.KEEP_ALIVE, -104, Ev3Constants.Opcode.OUTPUT_START, -105, -98, Ev3Constants.Opcode.JR_EQ8, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -72, Ev3Constants.Opcode.MEMORY_WRITE};
    }

    static {
        A06();
        A04 = FE.class.getSimpleName();
    }

    public FE(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, Uri uri, Map<String, String> extraData, @Nullable C00960m c00960m, boolean z) {
        super(c0896Xc, interfaceC0514Ia, str, c00960m, z);
        this.A00 = uri;
        this.A01 = extraData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r3.startsWith(r0) != false) goto L16;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.content.Intent A00(com.facebook.ads.redexgen.X.C00950k r10) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.FE.A00(com.facebook.ads.redexgen.X.0k):android.content.Intent");
    }

    private Intent A01(C00950k c00950k) {
        Intent intent = new Intent(A03(88, 26, 38));
        intent.addFlags(Declaration.IS_DYNAMIC);
        if (!TextUtils.isEmpty(c00950k.A05()) && !TextUtils.isEmpty(c00950k.A04())) {
            intent.setComponent(new ComponentName(c00950k.A05(), c00950k.A04()));
        }
        if (!TextUtils.isEmpty(c00950k.A03())) {
            intent.setData(KT.A00(c00950k.A03()));
        }
        return intent;
    }

    private final Uri A02() {
        String queryParameter = this.A00.getQueryParameter(A03(219, 9, 104));
        if (!TextUtils.isEmpty(queryParameter)) {
            return KT.A00(queryParameter);
        }
        Uri uri = this.A00;
        String storeUrl = A03(211, 8, 63);
        String storeId = uri.getQueryParameter(storeUrl);
        Locale locale = Locale.US;
        Object[] objArr = {storeId};
        String storeUrl2 = A03(126, 22, 117);
        return KT.A00(String.format(locale, storeUrl2, objArr));
    }

    @Nullable
    private List<C00950k> A04() {
        String queryParameter = this.A00.getQueryParameter(A03(114, 12, 124));
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        String appsiteDataString = A03(53, 2, 109);
        if (appsiteDataString.equals(queryParameter)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            String appsiteDataString2 = A03(55, 7, WorkQueueKt.MASK);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(appsiteDataString2);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C00950k c00950kA00 = C00950k.A00(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c00950kA00 != null) {
                        arrayList.add(c00950kA00);
                    }
                }
            }
        } catch (JSONException e) {
            InterfaceC02707r interfaceC02707rA07 = ((AbstractC00900f) this).A00.A07();
            int i2 = C02717s.A23;
            C02727t c02727t = new C02727t(e);
            String appsiteDataString3 = A03(204, 7, 47);
            interfaceC02707rA07.A9C(appsiteDataString3, i2, c02727t);
            String str = A04;
            String appsiteDataString4 = A03(0, 26, 10);
            Log.w(str, appsiteDataString4, e);
        }
        return arrayList;
    }

    private boolean A07() throws SecurityException {
        List<Intent> appLaunchIntents = A05();
        if (appLaunchIntents == null) {
            return false;
        }
        Iterator<Intent> it = appLaunchIntents.iterator();
        while (it.hasNext()) {
            if (KG.A0B(((AbstractC00900f) this).A00, it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean A08() throws KE {
        KS ks = new KS();
        try {
            KS.A0A(ks, ((AbstractC00900f) this).A00, A02(), ((AbstractC00900f) this).A02);
            return true;
        } catch (Exception unused) {
            String str = A03(26, 27, 35) + this.A00.toString();
            String queryParameter = this.A00.getQueryParameter(A03(228, 22, 18));
            if (queryParameter != null && queryParameter.length() > 0) {
                KS.A0A(ks, ((AbstractC00900f) this).A00, KT.A00(queryParameter), ((AbstractC00900f) this).A02);
                return false;
            }
            return false;
        }
    }

    public static boolean A09(C0896Xc c0896Xc, String str) {
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            boolean zA1Y = IK.A1Y(c0896Xc);
            if (A03[3].length() == 13) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[7] = "1LqNNd92i";
            strArr[1] = "QkgxMECyk";
            if (zA1Y) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public final EnumC00890e A0A() throws SecurityException {
        EnumC00890e enumC00890e = null;
        String strA03 = A03(148, 15, 92);
        boolean zA0F = A0F(this.A00);
        if (!zA0F) {
            zA0F = A07();
        }
        if (!zA0F) {
            try {
                strA03 = A08() ? A03(188, 16, 80) : A03(163, 25, 10);
            } catch (Exception unused) {
                enumC00890e = EnumC00890e.A02;
            }
        }
        this.A01.put(strA03, String.valueOf(true));
        return enumC00890e;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0991aM
    public final void A0D() throws SecurityException {
        EnumC00890e enumC00890eA0A = null;
        if (((AbstractC0991aM) this).A02) {
            enumC00890eA0A = A0A();
        } else {
            this.A01.put(A03(188, 16, 80), String.valueOf(true));
        }
        Map<String, String> map = this.A01;
        if (A03[3].length() == 13) {
            throw new RuntimeException();
        }
        A03[2] = "sgzsFq3t5RzUzGxHOqvhuB7Tq08HlvIk";
        A0E(map, enumC00890eA0A);
    }
}
