package com.google.firebase.auth.api.internal;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.firebase.FirebaseExceptionMapper;
import java.util.Collections;
import java.util.concurrent.Callable;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzed implements Callable<zzal<zzeu>> {
    private final zzeu zza;
    private final Context zzb;

    public zzed(zzeu zzeuVar, Context context) {
        this.zza = zzeuVar;
        this.zzb = context;
    }

    private final GoogleApi<zzeu> zza(boolean z, Context context) {
        zzeu zzeuVar = (zzeu) this.zza.clone();
        zzeuVar.zza = z;
        return new zzaq(context, zzet.zza, zzeuVar, new FirebaseExceptionMapper());
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzal<zzeu> call() throws Exception {
        int remoteVersion;
        if (zzee.zza == -1 || zzee.zzb == -1) {
            int localVersion = DynamiteModule.getLocalVersion(this.zzb, "com.google.firebase.auth");
            if (localVersion == 0) {
                remoteVersion = 1;
            } else {
                int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.zzb, 12451000);
                remoteVersion = (iIsGooglePlayServicesAvailable == 0 || iIsGooglePlayServicesAvailable == 2) ? DynamiteModule.getRemoteVersion(this.zzb, "com.google.android.gms.firebase_auth") : 0;
            }
            int unused = zzee.zza = remoteVersion;
            int unused2 = zzee.zzb = localVersion;
        }
        return new zzal<>(zzee.zza != 0 ? zza(false, this.zzb) : null, zzee.zzb != 0 ? zza(true, this.zzb) : null, new zzan(zzee.zza, zzee.zzb, Collections.emptyMap()));
    }
}
