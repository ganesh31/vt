package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzai implements zzfp<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzeg zzb;
    private final /* synthetic */ zza zzc;

    zzai(zza zzaVar, String str, zzeg zzegVar) {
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
        com.google.android.gms.internal.firebase_auth.zzfs zzfsVar = new com.google.android.gms.internal.firebase_auth.zzfs();
        zzfsVar.zzb(zzffVar2.zzd()).zzc(this.zza);
        this.zzc.zza(this.zzb, zzffVar2, zzfsVar, this);
    }
}
