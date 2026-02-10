package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.zzcq;
import com.google.android.play.core.internal.zzcs;
import java.io.File;

/* compiled from: com.google.android.play:core@@1.10.3 */
/* loaded from: classes2.dex */
public final class zze implements zzp {
    private final zze zza = this;
    private final zzcs zzb;
    private final zzcs zzc;
    private final zzcs zzd;
    private final zzcs zze;
    private final zzcs zzf;
    private final zzcs zzg;
    private final zzcs zzh;
    private final zzcs zzi;
    private final zzcs zzj;
    private final zzcs zzk;
    private final zzcs zzl;

    /* synthetic */ zze(zzac zzacVar, zzd zzdVar) {
        zzad zzadVar = new zzad(zzacVar);
        this.zzb = zzadVar;
        this.zzc = zzcq.zzc(new zzbd(zzadVar));
        this.zzd = zzcq.zzc(new zzag(zzacVar));
        this.zze = zzcq.zzc(new zzt(this.zzb));
        zzcs zzcsVarZzc = zzcq.zzc(new zzbf(this.zzb));
        this.zzf = zzcsVarZzc;
        this.zzg = zzcq.zzc(new zzab(this.zzc, this.zzd, this.zze, zzcsVarZzc));
        zzcs zzcsVarZzc2 = zzcq.zzc(new zzaf(this.zzb));
        this.zzh = zzcsVarZzc2;
        zzae zzaeVar = new zzae(zzcsVarZzc2);
        this.zzi = zzaeVar;
        zzcs zzcsVarZzc3 = zzcq.zzc(new com.google.android.play.core.splitinstall.testing.zzr(this.zzb, zzcsVarZzc2, this.zze, zzaeVar));
        this.zzj = zzcsVarZzc3;
        zzcs zzcsVarZzc4 = zzcq.zzc(new zzm(this.zzg, zzcsVarZzc3, this.zzh));
        this.zzk = zzcsVarZzc4;
        this.zzl = zzcq.zzc(new zzah(zzacVar, zzcsVarZzc4));
    }

    @Override // com.google.android.play.core.splitinstall.zzp
    public final SplitInstallManager zza() {
        return (SplitInstallManager) this.zzl.zza();
    }

    @Override // com.google.android.play.core.splitinstall.zzp
    public final File zzb() {
        return (File) this.zzh.zza();
    }
}
