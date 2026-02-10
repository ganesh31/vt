package com.google.android.play.core.internal;

/* compiled from: com.google.android.play:core@@1.10.3 */
/* loaded from: classes2.dex */
public final class zzcq implements zzcs, zzco {
    private static final Object zza = new Object();
    private volatile zzcs zzb;
    private volatile Object zzc = zza;

    private zzcq(zzcs zzcsVar) {
        this.zzb = zzcsVar;
    }

    public static zzco zzb(zzcs zzcsVar) {
        if (zzcsVar instanceof zzco) {
            return (zzco) zzcsVar;
        }
        if (zzcsVar != null) {
            return new zzcq(zzcsVar);
        }
        throw null;
    }

    public static zzcs zzc(zzcs zzcsVar) {
        if (zzcsVar != null) {
            return zzcsVar instanceof zzcq ? zzcsVar : new zzcq(zzcsVar);
        }
        throw null;
    }

    @Override // com.google.android.play.core.internal.zzcs
    public final Object zza() {
        Object objZza = this.zzc;
        if (objZza == zza) {
            synchronized (this) {
                objZza = this.zzc;
                if (objZza == zza) {
                    objZza = this.zzb.zza();
                    Object obj = this.zzc;
                    if (obj != zza && obj != objZza) {
                        String strValueOf = String.valueOf(obj);
                        String strValueOf2 = String.valueOf(objZza);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 118 + String.valueOf(strValueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(strValueOf);
                        sb.append(" & ");
                        sb.append(strValueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.zzc = objZza;
                    this.zzb = null;
                }
            }
        }
        return objZza;
    }
}
