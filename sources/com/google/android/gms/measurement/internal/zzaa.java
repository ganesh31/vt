package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@21.2.0 */
/* loaded from: classes2.dex */
final class zzaa extends zzkh {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzaa(zzkt zzktVar) {
        super(zzktVar);
    }

    private final zzu zzd(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzu) this.zzc.get(num);
        }
        zzu zzuVar = new zzu(this, this.zza, null);
        this.zzc.put(num, zzuVar);
        return zzuVar;
    }

    private final boolean zzf(int i, int i2) {
        zzu zzuVar = (zzu) this.zzc.get(Integer.valueOf(i));
        if (zzuVar == null) {
            return false;
        }
        return zzuVar.zze.get(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:398:0x0a49, code lost:
    
        r7 = r63.zzt.zzay().zzk();
        r9 = com.google.android.gms.measurement.internal.zzeh.zzn(r63.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0a5d, code lost:
    
        if (r8.zzj() == false) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0a5f, code lost:
    
        r8 = java.lang.Integer.valueOf(r8.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0a68, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0a69, code lost:
    
        r7.zzc("Invalid property filter ID. appId, id", r9, java.lang.String.valueOf(r8));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c8 A[PHI: r0 r5
      0x02c8: PHI (r0v70 java.util.Map) = (r0v46 java.util.Map), (r0v72 java.util.Map), (r0v40 java.util.Map) binds: [B:121:0x02f5, B:110:0x02d0, B:107:0x02c6] A[DONT_GENERATE, DONT_INLINE]
      0x02c8: PHI (r5v17 android.database.Cursor) = (r5v10 android.database.Cursor), (r5v18 android.database.Cursor), (r5v18 android.database.Cursor) binds: [B:121:0x02f5, B:110:0x02d0, B:107:0x02c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0787 A[PHI: r0 r5 r25 r26 r28
      0x0787: PHI (r0v94 java.util.Map) = (r0v96 java.util.Map), (r0v104 java.util.Map) binds: [B:302:0x07b9, B:284:0x0785] A[DONT_GENERATE, DONT_INLINE]
      0x0787: PHI (r5v34 android.database.Cursor) = (r5v35 android.database.Cursor), (r5v38 android.database.Cursor) binds: [B:302:0x07b9, B:284:0x0785] A[DONT_GENERATE, DONT_INLINE]
      0x0787: PHI (r25v4 java.lang.String) = (r25v5 java.lang.String), (r25v7 java.lang.String) binds: [B:302:0x07b9, B:284:0x0785] A[DONT_GENERATE, DONT_INLINE]
      0x0787: PHI (r26v5 com.google.android.gms.measurement.internal.zzas) = (r26v6 com.google.android.gms.measurement.internal.zzas), (r26v10 com.google.android.gms.measurement.internal.zzas) binds: [B:302:0x07b9, B:284:0x0785] A[DONT_GENERATE, DONT_INLINE]
      0x0787: PHI (r28v8 java.lang.String) = (r28v9 java.lang.String), (r28v12 java.lang.String) binds: [B:302:0x07b9, B:284:0x0785] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0930 A[PHI: r0 r9
      0x0930: PHI (r0v144 java.util.Map) = (r0v146 java.util.Map), (r0v152 java.util.Map) binds: [B:364:0x0954, B:353:0x092e] A[DONT_GENERATE, DONT_INLINE]
      0x0930: PHI (r9v30 android.database.Cursor) = (r9v31 android.database.Cursor), (r9v32 android.database.Cursor) binds: [B:364:0x0954, B:353:0x092e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0b33  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0158 A[PHI: r0 r5
      0x0158: PHI (r0v181 java.util.Map) = (r0v180 java.util.Map), (r0v185 java.util.Map) binds: [B:53:0x017a, B:42:0x0156] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r5v56 android.database.Cursor) = (r5v55 android.database.Cursor), (r5v58 android.database.Cursor) binds: [B:53:0x017a, B:42:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bd A[Catch: SQLiteException -> 0x0228, all -> 0x0b2f, TRY_LEAVE, TryCatch #12 {all -> 0x0b2f, blocks: (B:61:0x01b7, B:63:0x01bd, B:67:0x01cb, B:68:0x01d0, B:69:0x01da, B:70:0x01ea, B:75:0x0212, B:72:0x01f7, B:74:0x020b, B:89:0x0234), top: B:446:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cb A[Catch: SQLiteException -> 0x0228, all -> 0x0b2f, TRY_ENTER, TryCatch #12 {all -> 0x0b2f, blocks: (B:61:0x01b7, B:63:0x01bd, B:67:0x01cb, B:68:0x01d0, B:69:0x01da, B:70:0x01ea, B:75:0x0212, B:72:0x01f7, B:74:0x020b, B:89:0x0234), top: B:446:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025d  */
    /* JADX WARN: Type inference failed for: r4v31, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List zza(java.lang.String r64, java.util.List r65, java.util.List r66, java.lang.Long r67, java.lang.Long r68) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzaa.zza(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    protected final boolean zzb() {
        return false;
    }
}
