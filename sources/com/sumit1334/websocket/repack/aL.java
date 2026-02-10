package com.sumit1334.websocket.repack;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
final class aL {
    static final aK[] a = {new aK(aK.f, ""), new aK(aK.c, "GET"), new aK(aK.c, "POST"), new aK(aK.d, "/"), new aK(aK.d, "/index.html"), new aK(aK.e, "http"), new aK(aK.e, "https"), new aK(aK.b, "200"), new aK(aK.b, "204"), new aK(aK.b, "206"), new aK(aK.b, "304"), new aK(aK.b, "400"), new aK(aK.b, "404"), new aK(aK.b, "500"), new aK("accept-charset", ""), new aK("accept-encoding", "gzip, deflate"), new aK("accept-language", ""), new aK("accept-ranges", ""), new aK("accept", ""), new aK("access-control-allow-origin", ""), new aK("age", ""), new aK("allow", ""), new aK("authorization", ""), new aK("cache-control", ""), new aK("content-disposition", ""), new aK("content-encoding", ""), new aK("content-language", ""), new aK("content-length", ""), new aK("content-location", ""), new aK("content-range", ""), new aK("content-type", ""), new aK("cookie", ""), new aK("date", ""), new aK("etag", ""), new aK("expect", ""), new aK("expires", ""), new aK("from", ""), new aK("host", ""), new aK("if-match", ""), new aK("if-modified-since", ""), new aK("if-none-match", ""), new aK("if-range", ""), new aK("if-unmodified-since", ""), new aK("last-modified", ""), new aK("link", ""), new aK(FirebaseAnalytics.Param.LOCATION, ""), new aK("max-forwards", ""), new aK("proxy-authenticate", ""), new aK("proxy-authorization", ""), new aK("range", ""), new aK("referer", ""), new aK("refresh", ""), new aK("retry-after", ""), new aK("server", ""), new aK("set-cookie", ""), new aK("strict-transport-security", ""), new aK("transfer-encoding", ""), new aK("user-agent", ""), new aK("vary", ""), new aK("via", ""), new aK("www-authenticate", "")};
    static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(a[i].g)) {
                linkedHashMap.put(a[i].g, Integer.valueOf(i));
            }
        }
        b = Collections.unmodifiableMap(linkedHashMap);
    }

    static cc a(cc ccVar) throws IOException {
        int iG = ccVar.g();
        for (int i = 0; i < iG; i++) {
            byte bA = ccVar.a(i);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + ccVar.a());
            }
        }
        return ccVar;
    }
}
