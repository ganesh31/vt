package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_auth.zzlv;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzes implements com.google.firebase.auth.api.internal.zzfw<zzlv.zza> {
    private String zza = zzet.REFRESH_TOKEN.toString();
    private String zzb;

    public zzes(String str) {
        this.zzb = Preconditions.checkNotEmpty(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfw
    public final /* synthetic */ zzjn zza() {
        return (zzlv.zza) ((zzif) zzlv.zza.zza().zza(this.zza).zzb(this.zzb).zzg());
    }
}
