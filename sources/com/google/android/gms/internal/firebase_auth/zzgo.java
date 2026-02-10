package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzjn;
import java.io.InputStream;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public abstract class zzgo<MessageType extends zzjn> implements zzjx<MessageType> {
    private static final zzhs zza = zzhs.zza();

    private final MessageType zzb(InputStream inputStream, zzhs zzhsVar) throws zzin {
        zzhh zzhiVar;
        if (inputStream == null) {
            byte[] bArr = zzii.zzb;
            zzhiVar = zzhh.zza(bArr, 0, bArr.length, false);
        } else {
            zzhiVar = new zzhi(inputStream);
        }
        MessageType messagetypeZza = zza(zzhiVar, zzhsVar);
        try {
            zzhiVar.zza(0);
            return messagetypeZza;
        } catch (zzin e) {
            throw e.zza(messagetypeZza);
        }
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzjx
    public final /* synthetic */ Object zza(InputStream inputStream, zzhs zzhsVar) throws zzin {
        zzkx zzkxVar;
        zzjn zzjnVarZzb = zzb(inputStream, zzhsVar);
        if (zzjnVarZzb == null || zzjnVarZzb.b_()) {
            return zzjnVarZzb;
        }
        if (zzjnVarZzb instanceof zzgn) {
            zzkxVar = new zzkx((zzgn) zzjnVarZzb);
        } else if (zzjnVarZzb instanceof zzgp) {
            zzkxVar = new zzkx((zzgp) zzjnVarZzb);
        } else {
            zzkxVar = new zzkx(zzjnVarZzb);
        }
        throw new zzin(zzkxVar.getMessage()).zza(zzjnVarZzb);
    }
}
