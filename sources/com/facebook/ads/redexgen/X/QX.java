package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.util.Base64;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: assets/audience_network.dex */
public final class QX {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{4, 30, 0, 30, 3, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECT32, 11, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, 39, Ev3Constants.Opcode.JR_NEQ8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(HttpsURLConnection httpsURLConnection, Set<String> set, Set<String> set2) throws Exception {
        String strA00 = A00(5, 5, 110);
        if (Build.VERSION.SDK_INT == 15) {
            if (A00(0, 5, 49).equals(Build.VERSION.RELEASE)) {
                return;
            }
        }
        try {
            for (Certificate certificate : httpsURLConnection.getServerCertificates()) {
                X509Certificate x509Certificate = (X509Certificate) certificate;
                String strA01 = A01(x509Certificate.getEncoded(), strA00);
                if (set != null && set.contains(strA01)) {
                    return;
                }
                String strA012 = A01(x509Certificate.getPublicKey().getEncoded(), strA00);
                if (set2 != null && set2.contains(strA012)) {
                    return;
                }
            }
            throw new CertificateException(A00(10, 47, 95));
        } catch (Exception e) {
            throw e;
        }
    }

    public static String A01(byte[] bArr, String str) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(str);
        digest.reset();
        return Base64.encodeToString(digest.digest(bArr), 0);
    }
}
