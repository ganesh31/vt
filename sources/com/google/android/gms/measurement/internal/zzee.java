package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.google.appinventor.components.runtime.Component;
import gnu.bytecode.Access;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.2.0 */
/* loaded from: classes2.dex */
final class zzee implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ Object zzd;
    final /* synthetic */ Object zze;
    final /* synthetic */ zzeh zzf;

    zzee(zzeh zzehVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zzf = zzehVar;
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzew zzewVarZzm = this.zzf.zzt.zzm();
        if (!zzewVarZzm.zzx()) {
            Log.println(6, this.zzf.zzq(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        zzeh zzehVar = this.zzf;
        if (zzehVar.zza == 0) {
            if (zzehVar.zzt.zzf().zzy()) {
                zzeh zzehVar2 = this.zzf;
                zzehVar2.zzt.zzaw();
                zzehVar2.zza = Access.CLASS_CONTEXT;
            } else {
                zzeh zzehVar3 = this.zzf;
                zzehVar3.zzt.zzaw();
                zzehVar3.zza = 'c';
            }
        }
        zzeh zzehVar4 = this.zzf;
        if (zzehVar4.zzb < 0) {
            zzehVar4.zzt.zzf().zzh();
            zzehVar4.zzb = 74029L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        zzeh zzehVar5 = this.zzf;
        String strSubstring = Component.CHIP_TYPE_FILTER + cCharAt + zzehVar5.zza + zzehVar5.zzb + ":" + zzeh.zzo(true, this.zzb, this.zzc, this.zzd, this.zze);
        if (strSubstring.length() > 1024) {
            strSubstring = this.zzb.substring(0, 1024);
        }
        zzeu zzeuVar = zzewVarZzm.zzb;
        if (zzeuVar != null) {
            zzeuVar.zzb(strSubstring, 1L);
        }
    }
}
