package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.6 */
/* loaded from: classes2.dex */
public class zzes<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdo<MessageType, BuilderType> {
    protected zzeu zza;
    private final zzeu zzb;

    protected zzes(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzm()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzdo
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzes clone() {
        zzes zzesVar = (zzes) this.zzb.zzn(5, null, null);
        zzesVar.zza = zzd();
        return zzesVar;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public MessageType zzd() {
        if (!this.zza.zzm()) {
            return (MessageType) this.zza;
        }
        this.zza.zzi();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* bridge */ /* synthetic */ zzfw zze() {
        throw null;
    }
}
