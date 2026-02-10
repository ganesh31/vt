package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzhx;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
abstract class zzhu<T extends zzhx<T>> {
    zzhu() {
    }

    abstract int zza(Map.Entry<?, ?> entry);

    abstract zzhv<T> zza(Object obj);

    abstract Object zza(zzhs zzhsVar, zzjn zzjnVar, int i);

    abstract <UT, UB> UB zza(zzke zzkeVar, Object obj, zzhs zzhsVar, zzhv<T> zzhvVar, UB ub, zzkz<UT, UB> zzkzVar) throws IOException;

    abstract void zza(zzgv zzgvVar, Object obj, zzhs zzhsVar, zzhv<T> zzhvVar) throws IOException;

    abstract void zza(zzke zzkeVar, Object obj, zzhs zzhsVar, zzhv<T> zzhvVar) throws IOException;

    abstract void zza(zzls zzlsVar, Map.Entry<?, ?> entry) throws IOException;

    abstract boolean zza(zzjn zzjnVar);

    abstract zzhv<T> zzb(Object obj);

    abstract void zzc(Object obj);
}
