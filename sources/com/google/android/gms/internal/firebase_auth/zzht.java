package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzif;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzht extends zzhu<zzif.zze> {
    zzht() {
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final boolean zza(zzjn zzjnVar) {
        return zzjnVar instanceof zzif.zzb;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final zzhv<zzif.zze> zza(Object obj) {
        return ((zzif.zzb) obj).zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final zzhv<zzif.zze> zzb(Object obj) {
        zzif.zzb zzbVar = (zzif.zzb) obj;
        if (zzbVar.zzc.zzc()) {
            zzbVar.zzc = (zzhv) zzbVar.zzc.clone();
        }
        return zzbVar.zzc;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final <UT, UB> UB zza(zzke zzkeVar, Object obj, zzhs zzhsVar, zzhv<zzif.zze> zzhvVar, UB ub, zzkz<UT, UB> zzkzVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final void zza(zzls zzlsVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final Object zza(zzhs zzhsVar, zzjn zzjnVar, int i) {
        return zzhsVar.zza(zzjnVar, i);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final void zza(zzke zzkeVar, Object obj, zzhs zzhsVar, zzhv<zzif.zze> zzhvVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzhu
    final void zza(zzgv zzgvVar, Object obj, zzhs zzhsVar, zzhv<zzif.zze> zzhvVar) throws IOException {
        throw new NoSuchMethodError();
    }
}
