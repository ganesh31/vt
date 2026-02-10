package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzga;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzx implements zzfp<zzga> {
    private final /* synthetic */ zzeg zza;
    private final /* synthetic */ zza zzb;

    zzx(zza zzaVar, zzeg zzegVar) {
        this.zzb = zzaVar;
        this.zza = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(zzga zzgaVar) {
        zzga zzgaVar2 = zzgaVar;
        if (!zzgaVar2.zzo()) {
            this.zzb.zza(zzgaVar2, this.zza, this);
        } else if (this.zzb.zzc.zzb()) {
            this.zza.zza(new com.google.android.gms.internal.firebase_auth.zzej(zzgaVar2.zzn(), zzgaVar2.zzm(), zzgaVar2.zzp()));
        } else {
            zza.zza.e("Need to do multi-factor auth, but SDK does not support it.", new Object[0]);
            zza("REQUIRES_SECOND_FACTOR_AUTH");
        }
    }
}
