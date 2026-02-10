package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzeo implements com.google.firebase.auth.api.internal.zzfw<zzp.zzc> {
    private String zza;

    public zzeo(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfw
    public final /* synthetic */ zzjn zza() {
        return (zzp.zzc) ((zzif) zzp.zzc.zza().zza(this.zza).zzg());
    }
}
