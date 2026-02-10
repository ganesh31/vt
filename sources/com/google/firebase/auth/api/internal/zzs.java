package com.google.firebase.auth.api.internal;

import android.content.Context;
import com.google.android.gms.internal.firebase_auth.zzgg;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzs implements zzfp<com.google.android.gms.internal.firebase_auth.zzff> {
    final /* synthetic */ zzeg zza;
    final /* synthetic */ zza zzb;
    private final /* synthetic */ zzgg zzc;
    private final /* synthetic */ Context zzd = null;

    zzs(zza zzaVar, zzgg zzggVar, Context context, zzeg zzegVar) {
        this.zzb = zzaVar;
        this.zzc = zzggVar;
        this.zza = zzegVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(com.google.firebase.auth.internal.zzaa.zza(str));
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zzc.zza(zzffVar.zzd());
        this.zzb.zzb.zza(this.zzd, this.zzc, new zzr(this, this));
    }
}
