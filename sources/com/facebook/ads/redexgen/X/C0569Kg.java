package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.Kg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0569Kg {
    public static byte[] A00;
    public static final String A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_NEQF, -73, -67, -73, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_NEQF, -105, -71, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -74, -71, -73, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -65, -108, -75, Ev3Constants.Opcode.OUTPUT_START, -71, Ev3Constants.Opcode.OUTPUT_TIME_POWER, 0, 29, 29, Ev3Constants.Opcode.OR32, 19, 18, Ev3Constants.Opcode.WRITE32, 17, 22, 19, 17, 25, Ev3Constants.Opcode.WRITE32, 20, 15, 23, 26, 19, 18, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY, -70, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.UI_DRAW, 127, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, 6, -9, 5, 6, -65, -3, -9, 11, 5};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A08(String str) {
        File[] fileArrListFiles;
        for (String str2 : System.getenv(A01(27, 4, 54)).split(A01(25, 1, 86))) {
            File file = new File(str2);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.getName().equals(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static {
        A05();
        A01 = C0569Kg.class.getSimpleName();
    }

    public static EnumC0568Kf A00(boolean z) {
        try {
            boolean isRooted = A07() || A06() || A08(A01(59, 2, 1));
            return isRooted ? EnumC0568Kf.A04 : EnumC0568Kf.A06;
        } catch (Throwable th) {
            if (z) {
                Log.e(A01, A01(31, 19, WorkQueueKt.MASK), th);
            }
            return EnumC0568Kf.A05;
        }
    }

    @Nullable
    public static String A02(Context context) {
        try {
            return A03(context);
        } catch (Exception unused) {
            return null;
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public static String A03(Context context) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, CertificateException {
        StringBuilder sb = new StringBuilder();
        for (Signature signature : context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures) {
            sb.append(C0574Kn.A04(MessageDigest.getInstance(A01(50, 4, 74)).digest(A04(signature).getEncoded())));
            sb.append(A01(26, 1, 42));
        }
        return sb.toString();
    }

    public static PublicKey A04(Signature signature) throws CertificateException {
        return CertificateFactory.getInstance(A01(54, 5, 32)).generateCertificate(new ByteArrayInputStream(signature.toByteArray())).getPublicKey();
    }

    public static boolean A06() {
        String str = Build.TAGS;
        if (str != null) {
            String buildTags = A01(61, 9, 99);
            if (str.contains(buildTags)) {
                return true;
            }
        }
        return false;
    }

    public static boolean A07() {
        File superUserApk = new File(A01(0, 25, 21));
        return superUserApk.exists();
    }
}
