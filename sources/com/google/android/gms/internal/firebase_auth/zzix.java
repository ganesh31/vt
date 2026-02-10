package com.google.android.gms.internal.firebase_auth;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
abstract class zzix {
    private static final zzix zza;
    private static final zzix zzb;

    private zzix() {
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    abstract void zzb(Object obj, long j);

    static zzix zza() {
        return zza;
    }

    static zzix zzb() {
        return zzb;
    }

    static {
        zzja zzjaVar = null;
        zza = new zziz();
        zzb = new zzjc();
    }
}
