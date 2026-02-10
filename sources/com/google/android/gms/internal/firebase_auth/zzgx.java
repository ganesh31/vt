package com.google.android.gms.internal.firebase_auth;

import defpackage.C$r8$backportedMethods$utility$Integer$2$compare;
import java.util.Comparator;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzgx implements Comparator<zzgv> {
    zzgx() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgv zzgvVar, zzgv zzgvVar2) {
        zzgv zzgvVar3 = zzgvVar;
        zzgv zzgvVar4 = zzgvVar2;
        zzha zzhaVar = (zzha) zzgvVar3.iterator();
        zzha zzhaVar2 = (zzha) zzgvVar4.iterator();
        while (zzhaVar.hasNext() && zzhaVar2.hasNext()) {
            int iCompare = C$r8$backportedMethods$utility$Integer$2$compare.compare(zzgv.zzb(zzhaVar.zza()), zzgv.zzb(zzhaVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return C$r8$backportedMethods$utility$Integer$2$compare.compare(zzgvVar3.zza(), zzgvVar4.zza());
    }
}
