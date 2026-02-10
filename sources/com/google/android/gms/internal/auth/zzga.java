package com.google.android.gms.internal.auth;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.6 */
/* loaded from: classes2.dex */
final class zzga implements zzgh {
    private final zzfw zza;
    private final zzgy zzb;
    private final zzel zzc;

    private zzga(zzgy zzgyVar, zzel zzelVar, zzfw zzfwVar) {
        this.zzb = zzgyVar;
        this.zzc = zzelVar;
        this.zza = zzfwVar;
    }

    static zzga zzb(zzgy zzgyVar, zzel zzelVar, zzfw zzfwVar) {
        return new zzga(zzgyVar, zzelVar, zzfwVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object obj) {
        return this.zzb.zzb(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        zzfw zzfwVar = this.zza;
        return zzfwVar instanceof zzeu ? ((zzeu) zzfwVar).zzc() : ((zzes) ((zzeu) zzfwVar).zzn(5, null, null)).zzd();
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object obj) {
        this.zzb.zze(obj);
        this.zzc.zzb(obj);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object obj, Object obj2) {
        zzgj.zzf(this.zzb, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzds zzdsVar) throws IOException {
        zzeu zzeuVar = (zzeu) obj;
        if (zzeuVar.zzc == zzgz.zza()) {
            zzeuVar.zzc = zzgz.zzd();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object obj, Object obj2) {
        return this.zzb.zzb(obj).equals(this.zzb.zzb(obj2));
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object obj) {
        this.zzc.zza(obj);
        throw null;
    }
}
