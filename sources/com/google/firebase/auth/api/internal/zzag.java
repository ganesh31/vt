package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzag implements zzfp<com.google.android.gms.internal.firebase_auth.zzfx> {
    private final /* synthetic */ zzeg zza;
    private final /* synthetic */ zza zzb;

    zzag(zza zzaVar, zzeg zzegVar) {
        this.zzb = zzaVar;
        this.zza = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzfx zzfxVar) {
        com.google.android.gms.internal.firebase_auth.zzfx zzfxVar2 = zzfxVar;
        this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzfxVar2.zzc(), zzfxVar2.zzb(), Long.valueOf(zzfxVar2.zzd()), "Bearer"), null, null, true, null, this.zza, this);
    }
}
