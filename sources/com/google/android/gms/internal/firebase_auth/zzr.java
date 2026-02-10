package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzif;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public final class zzr extends zzif<zzr, zza> implements zzjp {
    private static final zzr zzk;
    private static volatile zzjx<zzr> zzl;
    private int zzc;
    private Object zze;
    private Object zzg;
    private zzkw zzj;
    private int zzd = 0;
    private int zzf = 0;
    private String zzh = "";
    private String zzi = "";

    private zzr() {
    }

    /* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
    public static final class zza extends zzif.zza<zzr, zza> implements zzjp {
        private zza() {
            super(zzr.zzk);
        }

        /* synthetic */ zza(zzs zzsVar) {
            this();
        }
    }

    public final String zza() {
        return this.zzd == 1 ? (String) this.zze : "";
    }

    public final String zzb() {
        return this.zzh;
    }

    public final String zzc() {
        return this.zzi;
    }

    public final zzkw zzd() {
        zzkw zzkwVar = this.zzj;
        return zzkwVar == null ? zzkw.zzb() : zzkwVar;
    }

    public final String zze() {
        return this.zzf == 5 ? (String) this.zzg : "";
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzif
    protected final Object zza(int i, Object obj, Object obj2) {
        zzs zzsVar = null;
        switch (zzs.zza[i - 1]) {
            case 1:
                return new zzr();
            case 2:
                return new zza(zzsVar);
            case 3:
                return zza(zzk, "\u0001\u0005\u0002\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001;\u0000\u0002\b\u0001\u0003\b\u0002\u0004\t\u0003\u0005;\u0001", new Object[]{"zze", "zzd", "zzg", "zzf", "zzc", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjx<zzr> zzcVar = zzl;
                if (zzcVar == null) {
                    synchronized (zzr.class) {
                        zzcVar = zzl;
                        if (zzcVar == null) {
                            zzcVar = new zzif.zzc<>(zzk);
                            zzl = zzcVar;
                        }
                    }
                }
                return zzcVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static zzr zzf() {
        return zzk;
    }

    static {
        zzr zzrVar = new zzr();
        zzk = zzrVar;
        zzif.zza((Class<zzr>) zzr.class, zzrVar);
    }
}
