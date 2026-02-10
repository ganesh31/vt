package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzgi;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzq implements zzfp<zzgi> {
    private final /* synthetic */ zzeg zza;
    private final /* synthetic */ zza zzb;

    zzq(zza zzaVar, zzeg zzegVar) {
        this.zzb = zzaVar;
        this.zza = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(zzgi zzgiVar) {
        zzgi zzgiVar2 = zzgiVar;
        this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzgiVar2.zzc(), zzgiVar2.zzb(), Long.valueOf(zzgiVar2.zzd()), "Bearer"), null, null, Boolean.valueOf(zzgiVar2.zze()), null, this.zza, this);
    }
}
