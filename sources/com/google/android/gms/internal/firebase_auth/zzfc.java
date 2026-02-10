package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzp;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzfc implements com.google.firebase.auth.api.internal.zzel<zzfc, zzp.zzi> {
    @Override // com.google.firebase.auth.api.internal.zzel
    public final zzjx<zzp.zzi> zza() {
        return zzp.zzi.zza();
    }

    @Override // com.google.firebase.auth.api.internal.zzel
    public final /* synthetic */ com.google.firebase.auth.api.internal.zzel zza(zzjn zzjnVar) {
        if (zzjnVar instanceof zzp.zzi) {
            return this;
        }
        throw new IllegalArgumentException("The passed proto must be an instance of GetOobConfirmationCodeResponse.");
    }
}
