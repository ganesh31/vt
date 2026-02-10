package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzft implements com.google.firebase.auth.api.internal.zzel<zzft, zzp.zzm> {
    private String zza;

    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.firebase.auth.api.internal.zzel
    public final zzjx<zzp.zzm> zza() {
        return zzp.zzm.zzb();
    }

    @Override // com.google.firebase.auth.api.internal.zzel
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzel zza(zzjn zzjnVar) {
        if (!(zzjnVar instanceof zzp.zzm)) {
            throw new IllegalArgumentException("The passed proto must be an instance of SendVerificationCodeResponse.");
        }
        this.zza = ((zzp.zzm) zzjnVar).zza();
        return this;
    }
}
