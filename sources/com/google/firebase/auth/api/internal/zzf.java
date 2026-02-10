package com.google.firebase.auth.api.internal;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzf implements zzfp<com.google.android.gms.internal.firebase_auth.zzeu> {
    private final /* synthetic */ zzfq zza;
    private final /* synthetic */ zzeg zzb;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzff zzc;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzfs zzd;
    private final /* synthetic */ zza zze;

    zzf(zza zzaVar, zzfq zzfqVar, zzeg zzegVar, com.google.android.gms.internal.firebase_auth.zzff zzffVar, com.google.android.gms.internal.firebase_auth.zzfs zzfsVar) {
        this.zze = zzaVar;
        this.zza = zzfqVar;
        this.zzb = zzegVar;
        this.zzc = zzffVar;
        this.zzd = zzfsVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzeu zzeuVar) {
        List<com.google.android.gms.internal.firebase_auth.zzew> listZzb = zzeuVar.zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users");
        } else {
            this.zze.zza(this.zzb, this.zzc, listZzb.get(0), this.zzd, this.zza);
        }
    }
}
