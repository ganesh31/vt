package com.google.firebase.auth.internal;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzap implements Runnable {
    private final /* synthetic */ FederatedSignInActivity zza;

    zzap(FederatedSignInActivity federatedSignInActivity) {
        this.zza = federatedSignInActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza();
        FederatedSignInActivity.zza((Runnable) null);
    }
}
