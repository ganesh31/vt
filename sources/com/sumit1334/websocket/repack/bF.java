package com.sumit1334.websocket.repack;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public final class bF implements HostnameVerifier {
    public static final bF a = new bF();

    private bF() {
    }

    public static List a(X509Certificate x509Certificate) throws CertificateParsingException {
        List listA = a(x509Certificate, 7);
        List listA2 = a(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listA.size() + listA2.size());
        arrayList.addAll(listA);
        arrayList.addAll(listA2);
        return arrayList;
    }

    private static List a(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    private static boolean a(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) throws CertificateParsingException {
        X509Certificate x509Certificate;
        try {
            x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
        } catch (SSLException unused) {
        }
        if (C1039ab.b(str)) {
            List listA = a(x509Certificate, 7);
            int size = listA.size();
            for (int i = 0; i < size; i++) {
                if (str.equalsIgnoreCase((String) listA.get(i))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        List listA2 = a(x509Certificate, 2);
        int size2 = listA2.size();
        int i2 = 0;
        boolean z = false;
        while (i2 < size2) {
            if (a(lowerCase, (String) listA2.get(i2))) {
                return true;
            }
            i2++;
            z = true;
        }
        if (!z) {
            bE bEVar = new bE(x509Certificate.getSubjectX500Principal());
            bEVar.c = 0;
            bEVar.d = 0;
            bEVar.e = 0;
            bEVar.f = 0;
            bEVar.g = bEVar.a.toCharArray();
            String strA = bEVar.a();
            String str2 = null;
            if (strA != null) {
                do {
                    String str3 = "";
                    if (bEVar.c != bEVar.b) {
                        char c = bEVar.g[bEVar.c];
                        if (c == '\"') {
                            bEVar.c++;
                            bEVar.d = bEVar.c;
                            bEVar.e = bEVar.d;
                            while (bEVar.c != bEVar.b) {
                                if (bEVar.g[bEVar.c] == '\"') {
                                    do {
                                        bEVar.c++;
                                        if (bEVar.c >= bEVar.b) {
                                            break;
                                        }
                                    } while (bEVar.g[bEVar.c] == ' ');
                                    str3 = new String(bEVar.g, bEVar.d, bEVar.e - bEVar.d);
                                } else {
                                    if (bEVar.g[bEVar.c] == '\\') {
                                        bEVar.g[bEVar.e] = bEVar.d();
                                    } else {
                                        bEVar.g[bEVar.e] = bEVar.g[bEVar.c];
                                    }
                                    bEVar.c++;
                                    bEVar.e++;
                                }
                            }
                            throw new IllegalStateException("Unexpected end of DN: " + bEVar.a);
                        }
                        if (c == '#') {
                            str3 = bEVar.b();
                        } else if (c != '+' && c != ',' && c != ';') {
                            str3 = bEVar.c();
                        }
                        if ("cn".equalsIgnoreCase(strA)) {
                            str2 = str3;
                        } else if (bEVar.c < bEVar.b) {
                            if (bEVar.g[bEVar.c] != ',' && bEVar.g[bEVar.c] != ';' && bEVar.g[bEVar.c] != '+') {
                                throw new IllegalStateException("Malformed DN: " + bEVar.a);
                            }
                            bEVar.c++;
                            strA = bEVar.a();
                        }
                    }
                } while (strA != null);
                throw new IllegalStateException("Malformed DN: " + bEVar.a);
            }
            if (str2 != null) {
                return a(lowerCase, str2);
            }
        }
        return false;
    }
}
