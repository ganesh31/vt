package com.google.firebase.auth.api.internal;

import com.google.android.gms.internal.firebase_auth.zzgh;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zze implements zzfp<zzgh> {
    private final /* synthetic */ zzeg zza;
    private final /* synthetic */ zza zzb;

    zze(zza zzaVar, zzeg zzegVar) {
        this.zzb = zzaVar;
        this.zza = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(zzgh zzghVar) {
        zzgh zzghVar2 = zzghVar;
        if (!zzghVar2.zzg()) {
            this.zzb.zza(new com.google.android.gms.internal.firebase_auth.zzff(zzghVar2.zzc(), zzghVar2.zzb(), Long.valueOf(zzghVar2.zzd()), "Bearer"), null, null, false, null, this.zza, this);
        } else if (this.zzb.zzc.zzb()) {
            this.zza.zza(new com.google.android.gms.internal.firebase_auth.zzej(zzghVar2.zzf(), zzghVar2.zze(), null));
        } else {
            zza.zza.e("Need to do multi-factor auth, but SDK does not support it.", new Object[0]);
            zza("REQUIRES_SECOND_FACTOR_AUTH");
        }
    }
}
