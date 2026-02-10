package com.google.android.gms.internal.firebase_auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzjz {
    private static final zzjz zza = new zzjz();
    private final ConcurrentMap<Class<?>, zzkd<?>> zzc = new ConcurrentHashMap();
    private final zzkg zzb = new zzje();

    public static zzjz zza() {
        return zza;
    }

    public final <T> zzkd<T> zza(Class<T> cls) {
        zzii.zza(cls, "messageType");
        zzkd<T> zzkdVar = (zzkd) this.zzc.get(cls);
        if (zzkdVar != null) {
            return zzkdVar;
        }
        zzkd<T> zzkdVarZza = this.zzb.zza(cls);
        zzii.zza(cls, "messageType");
        zzii.zza(zzkdVarZza, "schema");
        zzkd<T> zzkdVar2 = (zzkd) this.zzc.putIfAbsent(cls, zzkdVarZza);
        return zzkdVar2 != null ? zzkdVar2 : zzkdVarZza;
    }

    public final <T> zzkd<T> zza(T t) {
        return zza((Class) t.getClass());
    }

    private zzjz() {
    }
}
