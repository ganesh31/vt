package com.google.android.gms.internal.firebase_auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zziz extends zzix {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zziz() {
        super();
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzix
    final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzix
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzlf.zzf(obj, j);
        if (list instanceof zziy) {
            objUnmodifiableList = ((zziy) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzka) && (list instanceof zzio)) {
                zzio zzioVar = (zzio) list;
                if (zzioVar.zza()) {
                    zzioVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzlf.zza(obj, j, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> zza(Object obj, long j, int i) {
        zziv zzivVar;
        List<L> arrayList;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zziy) {
                arrayList = new zziv(i);
            } else if ((listZzc instanceof zzka) && (listZzc instanceof zzio)) {
                arrayList = ((zzio) listZzc).zza(i);
            } else {
                arrayList = new ArrayList<>(i);
            }
            zzlf.zza(obj, j, arrayList);
            return arrayList;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList2 = new ArrayList(listZzc.size() + i);
            arrayList2.addAll(listZzc);
            zzlf.zza(obj, j, arrayList2);
            zzivVar = arrayList2;
        } else if (listZzc instanceof zzla) {
            zziv zzivVar2 = new zziv(listZzc.size() + i);
            zzivVar2.addAll((zzla) listZzc);
            zzlf.zza(obj, j, zzivVar2);
            zzivVar = zzivVar2;
        } else {
            if (!(listZzc instanceof zzka) || !(listZzc instanceof zzio)) {
                return listZzc;
            }
            zzio zzioVar = (zzio) listZzc;
            if (zzioVar.zza()) {
                return listZzc;
            }
            zzio zzioVarZza = zzioVar.zza(listZzc.size() + i);
            zzlf.zza(obj, j, zzioVarZza);
            return zzioVarZza;
        }
        return zzivVar;
    }

    @Override // com.google.android.gms.internal.firebase_auth.zzix
    final <E> void zza(Object obj, Object obj2, long j) {
        List listZzc = zzc(obj2, j);
        List listZza = zza(obj, j, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zzlf.zza(obj, j, listZzc);
    }

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzlf.zzf(obj, j);
    }
}
