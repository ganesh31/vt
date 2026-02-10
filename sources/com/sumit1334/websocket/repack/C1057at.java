package com.sumit1334.websocket.repack;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.sumit1334.websocket.repack.at, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1057at extends ThreadLocal {
    C1057at() {
    }

    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setLenient(false);
        simpleDateFormat.setTimeZone(C1039ab.e);
        return simpleDateFormat;
    }
}
