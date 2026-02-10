package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.Method;
import java.util.Arrays;
import kawa.Telnet;

/* renamed from: com.facebook.ads.redexgen.X.64, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass64 {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"o8zuart55Bmx3Pw0EGryupigSLJoPiZx", "bq35BXrVyo2MmN2pvK0AAoIbsBJXmHFn", "Ag4UQwTEuL9TJhKNxG6", "PmxOul6ExA7xevKGmIJ7", "bJjslG0QPgIDYXjJzGe0RXJuWF5PAt6I", "GLZoSVJacutm5kJ9CSmVpuybEaBnhneX", "dIwLXajRtHFv7I4e8IdUhcaSFtkhp8vw", "TtnuuoV6cihzxwpt43jVepBLS"};
    public static final String A03;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, 19, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, 19, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, 19, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT8, 19, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, 19, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, 19, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, 29, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, 22, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, 22, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, 22, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT8, 31, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, 31, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, 31, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_TRUE, 31, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, 31, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, 31, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, 32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, 32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, 32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.STRINGS, 32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, 32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, 32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, 32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ32, 18, 30, 28, Ev3Constants.Opcode.SELECTF, 22, 30, 30, 22, 29, 20, Ev3Constants.Opcode.SELECTF, 16, 31, 21, 3, 30, 24, 21, Ev3Constants.Opcode.SELECTF, 22, 28, 2, Ev3Constants.Opcode.SELECTF, 18, 30, 28, 28, 30, 31, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MOVE16_32, 30, 30, 22, 29, 20, Ev3Constants.Opcode.OR16, 29, 16, 8, Ev3Constants.Opcode.OR32, 20, 3, 7, 24, 18, 20, 2, Ev3Constants.Opcode.AND8, 5, 24, 29, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_F, 15, 39, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, 27, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, 9, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.MOVE8_16, 14, 43, Ev3Constants.Opcode.INIT_BYTES, 43, Ev3Constants.Opcode.MOVE16_32, 3, Ev3Constants.Opcode.AND32, 22, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, 7, Ev3Constants.Opcode.RL8, 35, 32, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.AND32};
        if (A02[0].charAt(25) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[7] = "5c2qL4dH8BvO0Uzn9h0t1hzuT";
        strArr[3] = "iopOujFX2mYmGwDZvEry";
        A01 = bArr;
    }

    static {
        A05();
        A03 = C02335w.class.getSimpleName();
        A00 = A04(173, 52, 75);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.C02335w A00(com.facebook.ads.redexgen.X.C7N r5) {
        /*
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            if (r1 == r0) goto L4b
            com.facebook.ads.redexgen.X.5w r4 = A01(r5)
            if (r4 == 0) goto L36
            java.lang.String r0 = r4.A03()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.AnonymousClass64.A02
            r0 = 0
            r1 = r1[r0]
            r0 = 25
            char r1 = r1.charAt(r0)
            r0 = 76
            if (r1 == r0) goto L2d
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L2d:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AnonymousClass64.A02
            java.lang.String r1 = "uy9l7RLQ2P1HyKRuXc5qKTdvpqbxTZwF"
            r0 = 4
            r2[r0] = r1
            if (r3 == 0) goto L3a
        L36:
            com.facebook.ads.redexgen.X.5w r4 = A02(r5)
        L3a:
            if (r4 == 0) goto L46
            java.lang.String r0 = r4.A03()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L4a
        L46:
            com.facebook.ads.redexgen.X.5w r4 = A03(r5)
        L4a:
            return r4
        L4b:
            r2 = 0
            r1 = 43
            r0 = 9
            java.lang.String r1 = A04(r2, r1, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AnonymousClass64.A00(com.facebook.ads.redexgen.X.7N):com.facebook.ads.redexgen.X.5w");
    }

    @Nullable
    @VisibleForTesting
    public static C02335w A01(C7N c7n) {
        C7R adId = c7n.A04().A7W();
        if (adId != null) {
            return new C02335w(adId.getId(), adId.A8n(), EnumC02325v.A03);
        }
        return null;
    }

    @Nullable
    @VisibleForTesting
    public static C02335w A02(C7N c7n) {
        Object objA00;
        Method methodA02;
        Object objA002;
        Method methodA022 = AnonymousClass65.A02(A00, A04(257, 29, 114), Context.class);
        if (methodA022 == null || (objA00 = AnonymousClass65.A00(null, methodA022, c7n)) == null || ((Integer) objA00).intValue() != 0 || (methodA02 = AnonymousClass65.A02(A04(65, 57, 11), A04(232, 20, 55), Context.class)) == null || (objA002 = AnonymousClass65.A00(null, methodA02, c7n)) == null) {
            return null;
        }
        Method methodA01 = AnonymousClass65.A01(objA002.getClass(), A04(Telnet.WONT, 5, 38), new Class[0]);
        Method methodA012 = AnonymousClass65.A01(objA002.getClass(), A04(286, 24, 120), new Class[0]);
        if (methodA01 == null || methodA012 == null) {
            return null;
        }
        String str = (String) AnonymousClass65.A00(objA002, methodA01, new Object[0]);
        Boolean bool = (Boolean) AnonymousClass65.A00(objA002, methodA012, new Object[0]);
        if (str != null) {
            return new C02335w(str, bool != null && bool.booleanValue(), EnumC02325v.A07);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo] */
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    @VisibleForTesting
    public static C02335w A03(C7N c7n) {
        AnonymousClass63 anonymousClass63 = new AnonymousClass63();
        Intent intent = new Intent(A04(122, 51, 52));
        intent.setPackage(A04(43, 22, 2));
        if (c7n.bindService(intent, anonymousClass63, 1)) {
            try {
                final IBinder iBinderA02 = anonymousClass63.A02();
                ?? r0 = new IInterface(iBinderA02) { // from class: com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo
                    public static byte[] A01;
                    public static String[] A02 = {"", "dlCQJjSx2v0yIAE7uR5", "YVJONne7N3U8xm", "", "eKTK4BSI8P33PVYq98zfXeBzSnXDY", "", "Oc9p6kWmaRe51UGQv0AehnzsYEIJ", "vamZVSY5oxMc9Fm9XA4FwhL"};
                    public IBinder A00;

                    public static String A00(int i, int i2, int i3) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
                        int i4 = 0;
                        while (true) {
                            int length = bArrCopyOfRange.length;
                            String[] strArr = A02;
                            if (strArr[5].length() != strArr[0].length()) {
                                throw new RuntimeException();
                            }
                            A02[3] = "";
                            if (i4 >= length) {
                                return new String(bArrCopyOfRange);
                            }
                            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 80);
                            i4++;
                        }
                    }

                    public static void A01() {
                        A01 = new byte[]{Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, -11, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, -11, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, 43, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, 43, -11, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_32, -11, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.MOVE32_32, -11, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, -11, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, -11, 16, 8, 43, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, 16, 43, 26, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8};
                    }

                    static {
                        A01();
                    }

                    {
                        this.A00 = iBinderA02;
                    }

                    public final String A02() throws RemoteException {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(A00(0, 68, 119));
                            this.A00.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            String string = parcelObtain2.readString();
                            return string != null ? string : A00(0, 0, 88);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    public final boolean A03() throws RemoteException {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(A00(0, 68, 119));
                            boolean z = true;
                            parcelObtain.writeInt(1);
                            this.A00.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() == 0) {
                                z = false;
                            }
                            return z;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.A00;
                    }
                };
                return new C02335w(r0.A02(), r0.A03(), EnumC02325v.A08);
            } catch (Throwable th) {
                try {
                    c7n.A07().A9C(A04(225, 7, 30), C02717s.A1Q, new C02727t(th));
                } finally {
                    c7n.unbindService(anonymousClass63);
                }
            }
        }
        return null;
    }
}
