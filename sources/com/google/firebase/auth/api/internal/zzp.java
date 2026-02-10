package com.google.firebase.auth.api.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzp implements zzfp<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzeg zzc;
    private final /* synthetic */ zza zzd;

    zzp(zza zzaVar, String str, String str2, zzeg zzegVar) {
        this.zzd = zzaVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zzc.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        com.google.android.gms.internal.firebase_auth.zzff zzffVar2 = zzffVar;
        com.google.android.gms.internal.firebase_auth.zzfs zzfsVar = new com.google.android.gms.internal.firebase_auth.zzfs();
        zzfsVar.zzb(zzffVar2.zzd()).zzc(this.zza).zzd(this.zzb);
        this.zzd.zza(this.zzc, zzffVar2, zzfsVar, this);
    }
}
