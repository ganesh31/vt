package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzge implements com.google.firebase.auth.api.internal.zzfw<zzp.zzv> {
    private String zza;
    private String zzb;
    private final String zzc;
    private boolean zzd = true;

    public zzge(String str, String str2, String str3) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = Preconditions.checkNotEmpty(str2);
        this.zzc = str3;
    }

    @Override // com.google.firebase.auth.api.internal.zzfw
    public final /* synthetic */ zzjn zza() {
        zzp.zzv.zza zzaVarZza = zzp.zzv.zza().zza(this.zza).zzb(this.zzb).zza(this.zzd);
        String str = this.zzc;
        if (str != null) {
            zzaVarZza.zzc(str);
        }
        return (zzp.zzv) ((zzif) zzaVarZza.zzg());
    }
}
