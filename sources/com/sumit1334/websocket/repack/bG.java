package com.sumit1334.websocket.repack;

import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes2.dex */
public abstract class bG {
    public static bG a(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new bH(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new bI(x509TrustManager.getAcceptedIssuers());
        }
    }

    public abstract X509Certificate a(X509Certificate x509Certificate);
}
