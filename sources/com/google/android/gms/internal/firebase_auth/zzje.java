package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzif;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzje implements zzkg {
    private static final zzjo zzb = new zzjd();
    private final zzjo zza;

    public zzje() {
        this(new zzjg(zzid.zza(), zza()));
    }

    private zzje(zzjo zzjoVar) {
        this.zza = (zzjo) zzii.zza(zzjoVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzkg
    public final <T> zzkd<T> zza(Class<T> cls) {
        zzkf.zza((Class<?>) cls);
        zzjl zzjlVarZzb = this.zza.zzb(cls);
        if (zzjlVarZzb.zzb()) {
            if (zzif.class.isAssignableFrom(cls)) {
                return zzju.zza(zzkf.zzc(), zzhw.zza(), zzjlVarZzb.zzc());
            }
            return zzju.zza(zzkf.zza(), zzhw.zzb(), zzjlVarZzb.zzc());
        }
        if (zzif.class.isAssignableFrom(cls)) {
            if (zza(zzjlVarZzb)) {
                return zzjr.zza(cls, zzjlVarZzb, zzjy.zzb(), zzix.zzb(), zzkf.zzc(), zzhw.zza(), zzjm.zzb());
            }
            return zzjr.zza(cls, zzjlVarZzb, zzjy.zzb(), zzix.zzb(), zzkf.zzc(), null, zzjm.zzb());
        }
        if (zza(zzjlVarZzb)) {
            return zzjr.zza(cls, zzjlVarZzb, zzjy.zza(), zzix.zza(), zzkf.zza(), zzhw.zzb(), zzjm.zza());
        }
        return zzjr.zza(cls, zzjlVarZzb, zzjy.zza(), zzix.zza(), zzkf.zzb(), null, zzjm.zza());
    }

    private static boolean zza(zzjl zzjlVar) {
        return zzjlVar.zza() == zzif.zzf.zzh;
    }

    private static zzjo zza() {
        try {
            return (zzjo) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
