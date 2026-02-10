package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzv implements zzfp<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ String zza;
    final /* synthetic */ zzeg zzb;
    final /* synthetic */ zza zzc;

    zzv(zza zzaVar, String str, zzeg zzegVar) {
        this.zzc = zzaVar;
        this.zza = str;
        this.zzb = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zzb.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        this.zzc.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzev(zzffVar2.zzd()), new zzy(this, this, zzffVar2));
    }
}
