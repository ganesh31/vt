package com.google.android.play.core.appupdate;

import com.google.android.play.core.internal.zzcq;
import com.google.android.play.core.internal.zzcs;

/* compiled from: com.google.android.play:core@@1.10.3 */
/* loaded from: classes2.dex */
public final class zzaa {
    private final zzaa zza = this;
    private final zzcs zzb;
    private final zzcs zzc;
    private final zzcs zzd;
    private final zzcs zze;
    private final zzcs zzf;
    private final zzcs zzg;

    /* synthetic */ zzaa(zzh zzhVar, zzz zzzVar) {
        zzj zzjVar = new zzj(zzhVar);
        this.zzb = zzjVar;
        zzcs zzcsVarZzc = zzcq.zzc(new zzt(zzjVar));
        this.zzc = zzcsVarZzc;
        this.zzd = zzcq.zzc(new zzr(this.zzb, zzcsVarZzc));
        zzcs zzcsVarZzc2 = zzcq.zzc(new zzc(this.zzb));
        this.zze = zzcsVarZzc2;
        zzcs zzcsVarZzc3 = zzcq.zzc(new zzg(this.zzd, zzcsVarZzc2, this.zzb));
        this.zzf = zzcsVarZzc3;
        this.zzg = zzcq.zzc(new zzi(zzcsVarZzc3));
    }

    public final AppUpdateManager zza() {
        return (AppUpdateManager) this.zzg.zza();
    }
}
