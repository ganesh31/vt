package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzbb implements Executor {
    private static zzbb zza = new zzbb();
    private Handler zzb = new com.google.android.gms.internal.firebase_auth.zzj(Looper.getMainLooper());

    private zzbb() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zzb.post(runnable);
    }

    public static zzbb zza() {
        return zza;
    }
}
