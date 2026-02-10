package com.google.android.gms.internal.auth;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.6 */
/* loaded from: classes2.dex */
final class zzha extends zzgy {
    zzha() {
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzeu zzeuVar = (zzeu) obj;
        zzgz zzgzVar = zzeuVar.zzc;
        if (zzgzVar != zzgz.zza()) {
            return zzgzVar;
        }
        zzgz zzgzVarZzd = zzgz.zzd();
        zzeuVar.zzc = zzgzVarZzd;
        return zzgzVarZzd;
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* synthetic */ Object zzb(Object obj) {
        return ((zzeu) obj).zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* bridge */ /* synthetic */ Object zzc(Object obj, Object obj2) {
        if (zzgz.zza().equals(obj2)) {
            return obj;
        }
        if (zzgz.zza().equals(obj)) {
            return zzgz.zzc((zzgz) obj, (zzgz) obj2);
        }
        ((zzgz) obj).zzb((zzgz) obj2);
        return obj;
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i, long j) {
        ((zzgz) obj).zzh(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final void zze(Object obj) {
        ((zzeu) obj).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.auth.zzgy
    final /* synthetic */ void zzf(Object obj, Object obj2) {
        ((zzeu) obj).zzc = (zzgz) obj2;
    }
}
