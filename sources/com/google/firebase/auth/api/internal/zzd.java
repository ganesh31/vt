package com.google.firebase.auth.api.internal;

import com.google.firebase.auth.EmailAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzd implements zzfp<com.google.android.gms.internal.firebase_auth.zzff> {
    private final /* synthetic */ EmailAuthCredential zza;
    private final /* synthetic */ zzeg zzb;
    private final /* synthetic */ zza zzc;

    zzd(zza zzaVar, EmailAuthCredential emailAuthCredential, zzeg zzegVar) {
        this.zzc = zzaVar;
        this.zza = emailAuthCredential;
        this.zzb = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zzb.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zzc.zza(new com.google.android.gms.internal.firebase_auth.zzer(this.zza, zzffVar.zzd()), this.zzb);
    }
}
