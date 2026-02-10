package com.google.firebase.auth.api.internal;

import android.text.TextUtils;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzh implements zzfp<com.google.android.gms.internal.firebase_auth.zzeu> {
    private final /* synthetic */ zzfq zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ Boolean zzd;
    private final /* synthetic */ com.google.firebase.auth.zzc zze;
    private final /* synthetic */ zzeg zzf;
    private final /* synthetic */ com.google.android.gms.internal.firebase_auth.zzff zzg;

    zzh(zza zzaVar, zzfq zzfqVar, String str, String str2, Boolean bool, com.google.firebase.auth.zzc zzcVar, zzeg zzegVar, com.google.android.gms.internal.firebase_auth.zzff zzffVar) {
        this.zza = zzfqVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bool;
        this.zze = zzcVar;
        this.zzf = zzegVar;
        this.zzg = zzffVar;
    }

    @Override // com.google.firebase.auth.api.internal.zzfq
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.firebase.auth.api.internal.zzfp
    public final /* synthetic */ void zza(com.google.android.gms.internal.firebase_auth.zzeu zzeuVar) {
        List<com.google.android.gms.internal.firebase_auth.zzew> listZzb = zzeuVar.zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        com.google.android.gms.internal.firebase_auth.zzew zzewVar = listZzb.get(0);
        com.google.android.gms.internal.firebase_auth.zzfl zzflVarZzk = zzewVar.zzk();
        List<com.google.android.gms.internal.firebase_auth.zzfj> listZza = zzflVarZzk != null ? zzflVarZzk.zza() : null;
        if (listZza != null && !listZza.isEmpty()) {
            if (TextUtils.isEmpty(this.zzb)) {
                listZza.get(0).zza(this.zzc);
            } else {
                int i = 0;
                while (true) {
                    if (i >= listZza.size()) {
                        break;
                    }
                    if (listZza.get(i).zzd().equals(this.zzb)) {
                        listZza.get(i).zza(this.zzc);
                        break;
                    }
                    i++;
                }
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            zzewVar.zza(bool.booleanValue());
        } else {
            zzewVar.zza(zzewVar.zzh() - zzewVar.zzg() < 1000);
        }
        zzewVar.zza(this.zze);
        this.zzf.zza(this.zzg, zzewVar);
    }
}
