package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.kawa.functions.LispEscapeFormat;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DeflaterOutputStream;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class X7 implements C8M {

    @Nullable
    public static PackageInfo A03;
    public static EnumC0568Kf A04;

    @Nullable
    public static String A05;
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"rjWu3o3XUIKJimpXtRLH", "N3hUjd9gC1zTrolrzHWDwio6K0KaeF7v", "V8BOZxTrBek9nlJry76rEN1tEiA1lgnf", "2kaCuDD1e44XjFqxj97oS3bW7Y4jUXps", "VcJxC1jbHxk7XwGyeCWvHwY9E4qRcx1x", "dO6RHNbAuKw0kDbwpnJR", "8jPNINbp0cYAxxIn", "ugIdyp1aSJPFHYCiUHctz2XPYC5YD6Ud"};
    public static final C0T[] A09;
    public static final AtomicBoolean A0A;
    public static final AtomicInteger A0B;
    public final C6C A00;
    public final C7N A01;
    public final AnonymousClass82 A02;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A08[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "AJGqtkftO03LFXDJsHlFXR4ujVWNfKsn";
            strArr[7] = "0weTThgY8dzMPuXGgH30KJvXs1017h9U";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 73);
            i4++;
        }
    }

    public static void A08() {
        A07 = new byte[]{Ev3Constants.Opcode.XOR8, 13, 21, 23, 23, 17, 7, 7, 29, 22, 29, 24, 29, 0, 13, 11, 17, 26, 21, 22, 24, 17, 16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, 21, 23, 4, 4, 31, 19, 4, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.JR_EQ32, 28, 29, 22, 11, 17, 12, 1, 13, 30, 5, 5, 14, 7, 20, 8, 4, 25, 14, 20, 14, 29, 14, 5, 31, 24, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, 30, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT16, 5, 13, 12, 1, 9, 28, 1, 7, 6, 23, 27, 13, 26, 30, 1, 11, 13, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, 15, 18, 18, 9, 24, 25, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND16, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_8, 127, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, 28, 10, 28, 28, 6, 0, 1, 16, 27, 6, 2, 10, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTF, 127, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01ba  */
    @Override // com.facebook.ads.redexgen.X.C8M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> A6d() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.X7.A6d():java.util.Map");
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.C8M
    public final String A7l(C8K c8k) throws ExecutionException, InterruptedException, IOException {
        A09(this.A01, true);
        ByteArrayOutputStream byteArrayOutputStream = null;
        Base64OutputStream base64OutputStream = null;
        DeflaterOutputStream deflaterOutputStream = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                Map<String, String> mapA6d = A6d();
                if (TextUtils.isEmpty(C02355y.A00().A03())) {
                    C02355y.A07(this.A01);
                }
                mapA6d.put(A03(280, 4, 52), C02355y.A00().A03());
                mapA6d.put(A03(469, 10, 62), C8R.A06(this.A02, this.A01, false));
                if (IK.A1S(this.A01)) {
                    mapA6d.put(A03(103, 10, 69), C01040u.A01(this.A01).A0K());
                }
                Iterator<Map.Entry<String, String>> it = mapA6d.entrySet().iterator();
                while (it.hasNext()) {
                    if (!c8k.A2O(it.next().getKey())) {
                        it.remove();
                    }
                }
                deflaterOutputStream.write(new JSONObject(mapA6d).toString().getBytes());
                deflaterOutputStream.close();
                String strReplaceAll = byteArrayOutputStream.toString().replaceAll(A03(0, 1, 107), A03(0, 0, 37));
                try {
                    deflaterOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return strReplaceAll;
            } catch (Throwable th) {
                if (deflaterOutputStream != null) {
                    try {
                        deflaterOutputStream.close();
                    } catch (IOException unused2) {
                        throw th;
                    }
                }
                if (base64OutputStream != null) {
                    base64OutputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (IOException e) {
            throw new RuntimeException(A03(LispEscapeFormat.ESCAPE_NORMAL, 26, 17), e);
        }
    }

    static {
        A08();
        A0A = new AtomicBoolean();
        A0B = new AtomicInteger(0);
        A05 = null;
        A06 = false;
        A09 = new C0T[]{C0T.A11, C0T.A0f, C0T.A12, C0T.A1A, C0T.A0w, C0T.A0y, C0T.A1w, C0T.A1x, C0T.A1y};
    }

    public X7(C7N c7n, boolean z, C6C c6c) throws ExecutionException, InterruptedException {
        this.A01 = c7n;
        this.A02 = new AnonymousClass82(c7n);
        this.A00 = c6c;
        A09(c7n, z);
    }

    @Nullable
    public static synchronized PackageInfo A00(C7N c7n) {
        if (!A06) {
            A03 = C0580Kt.A00(c7n);
            A06 = true;
        }
        return A03;
    }

    public static synchronized EnumC0568Kf A01(C7N c7n) {
        if (A04 == null) {
            A04 = C0569Kg.A00(c7n.A04().A8f());
        }
        return A04;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C7N c7n, String str) {
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return C0574Kn.A03(packageManager.getApplicationInfo(str, 0).sourceDir);
        } catch (Exception e) {
            if (A0A.compareAndSet(false, true)) {
                c7n.A07().A9C(A03(488, 7, 81), C02717s.A1P, new C02727t(e));
            }
            return null;
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A09(final C7N c7n, boolean z) throws ExecutionException, InterruptedException {
        if (!A0B.compareAndSet(0, 1)) {
            return;
        }
        A01(c7n);
        try {
            final SharedPreferences sharedPreferencesA00 = C0550Jm.A00(c7n);
            final AnonymousClass82 anonymousClass82 = new AnonymousClass82(c7n);
            final String str = A03(26, 4, 37) + anonymousClass82.A06();
            A05 = sharedPreferencesA00.getString(str, null);
            FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.redexgen.X.8O
                public static byte[] A04;
                public static String[] A05 = {"XdxsWQHKmAYrPa6mv803llFsbG6xUBv1", "0ZMGl2pSIAaZIEqvxPmnMQII5PMyDfzp", "xK6bN8ERsE3qlK", "WJOztIfqKvqLg1zb8DcclROO5I1m6hYl", "NZ35AS4Ok4U2uFg9Bn0RAVLmEZFAhNaA", "i6NGDYiwjEbiTB59W8H8ewYatIcL2Rm5", "tt3j", "3tQ5yRyF2hXRO3n7qZm1zDaXW"};

                public static String A01(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
                    int i4 = 0;
                    while (true) {
                        int length = bArrCopyOfRange.length;
                        if (A05[2].length() != 14) {
                            throw new RuntimeException();
                        }
                        A05[0] = "ijq86j9eF5Bfako4vk0V9m1lrfYXSgO1";
                        if (i4 >= length) {
                            return new String(bArrCopyOfRange);
                        }
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 105);
                        i4++;
                    }
                }

                public static void A02() {
                    A04 = new byte[]{Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT8, 39, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, 39, 127, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF};
                }

                static {
                    A02();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
                @Override // java.util.concurrent.Callable
                /* renamed from: A00, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Boolean call() throws java.lang.Exception {
                    /*
                        r8 = this;
                        r7 = 0
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r0 = 31
                        if (r1 >= r0) goto L17
                        java.lang.String r3 = android.os.Build.VERSION.CODENAME
                        r2 = 0
                        r1 = 1
                        r0 = 70
                        java.lang.String r0 = A01(r2, r1, r0)
                        boolean r0 = r0.equals(r3)
                        if (r0 == 0) goto L3a
                    L17:
                        com.facebook.ads.redexgen.X.7N r0 = r1
                        boolean r0 = com.facebook.ads.redexgen.X.IK.A25(r0)
                        if (r0 == 0) goto L3a
                        com.facebook.ads.redexgen.X.82 r0 = r2
                        java.lang.String r3 = r0.A0B()
                        r2 = 6
                        r1 = 19
                        r0 = 96
                        java.lang.String r0 = A01(r2, r1, r0)
                        boolean r0 = r0.equals(r3)
                        if (r0 == 0) goto L3a
                        com.facebook.ads.redexgen.X.7N r0 = r1
                        java.lang.String r7 = com.facebook.ads.redexgen.X.C0574Kn.A01(r0)
                    L3a:
                        r6 = 1
                        if (r7 != 0) goto L6a
                        com.facebook.ads.redexgen.X.7N r1 = r1
                        java.lang.String r0 = r1.getPackageName()
                        java.lang.String r0 = com.facebook.ads.redexgen.X.X7.A05(r1, r0)
                        com.facebook.ads.redexgen.X.X7.A06(r0)
                    L4a:
                        android.content.SharedPreferences r0 = r3
                        android.content.SharedPreferences$Editor r2 = r0.edit()
                        java.lang.String r1 = r4
                        java.lang.String r0 = com.facebook.ads.redexgen.X.X7.A02()
                        android.content.SharedPreferences$Editor r0 = r2.putString(r1, r0)
                        r0.apply()
                        java.util.concurrent.atomic.AtomicInteger r1 = com.facebook.ads.redexgen.X.X7.A07()
                        r0 = 2
                        r1.set(r0)
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
                        return r0
                    L6a:
                        com.facebook.ads.redexgen.X.7N r0 = r1
                        boolean r0 = com.facebook.ads.redexgen.X.IK.A1D(r0)
                        if (r0 == 0) goto Lc7
                        com.facebook.ads.redexgen.X.7N r1 = r1
                        java.lang.String r0 = r1.getPackageName()
                        java.lang.String r4 = com.facebook.ads.redexgen.X.X7.A05(r1, r0)
                        r2 = 1
                        r1 = 5
                        r0 = 119(0x77, float:1.67E-43)
                        java.lang.String r0 = A01(r2, r1, r0)
                        com.facebook.ads.redexgen.X.7t r5 = new com.facebook.ads.redexgen.X.7t
                        r5.<init>(r0)
                        r5.A03(r6)
                        r5.A04(r6)
                        r0 = 0
                        r5.A08(r0)
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                        r2 = 25
                        r1 = 5
                        r0 = 114(0x72, float:1.6E-43)
                        java.lang.String r0 = A01(r2, r1, r0)
                        r3.put(r0, r7)
                        r2 = 30
                        r1 = 5
                        r0 = 68
                        java.lang.String r0 = A01(r2, r1, r0)
                        r3.put(r0, r4)
                        r5.A05(r3)
                        com.facebook.ads.redexgen.X.7N r0 = r1
                        com.facebook.ads.redexgen.X.7r r4 = r0.A07()
                        int r3 = com.facebook.ads.redexgen.X.C02717s.A1I
                        r2 = 35
                        r1 = 7
                        r0 = 97
                        java.lang.String r0 = A01(r2, r1, r0)
                        r4.A9D(r0, r3, r5)
                    Lc7:
                        com.facebook.ads.redexgen.X.X7.A06(r7)
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C8O.call():java.lang.Boolean");
                }
            });
            Executors.newSingleThreadExecutor().submit(futureTask);
            if (z) {
                futureTask.get();
            }
        } catch (Exception unused) {
            A0B.set(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8M
    public final String A7k() {
        return A7l(C8L.A00());
    }
}
