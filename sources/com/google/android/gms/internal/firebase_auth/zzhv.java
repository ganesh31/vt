package com.google.android.gms.internal.firebase_auth;

import com.google.android.gms.internal.firebase_auth.zzhx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzhv<T extends zzhx<T>> {
    private static final zzhv zzd = new zzhv(true);
    final zzki<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzhv() {
        this.zza = zzki.zza(16);
    }

    private zzhv(boolean z) {
        this(zzki.zza(0));
        zzb();
    }

    private zzhv(zzki<T, Object> zzkiVar) {
        this.zza = zzkiVar;
        zzb();
    }

    public static <T extends zzhx<T>> zzhv<T> zza() {
        return zzd;
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhv) {
            return this.zza.equals(((zzhv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zzc) {
            return new zzit(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        if (this.zzc) {
            return new zzit(this.zza.zze().iterator());
        }
        return this.zza.zze().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzis)) {
            return obj;
        }
        return zzis.zza();
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                zza(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzis) {
            this.zzc = true;
        }
        this.zza.zza((zzki<T, Object>) t, (T) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zza(com.google.android.gms.internal.firebase_auth.zzlm r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.firebase_auth.zzii.zza(r3)
            int[] r0 = com.google.android.gms.internal.firebase_auth.zzhy.zza
            com.google.android.gms.internal.firebase_auth.zzlt r2 = r2.zza()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof com.google.android.gms.internal.firebase_auth.zzjn
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.firebase_auth.zzis
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.firebase_auth.zzih
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof com.google.android.gms.internal.firebase_auth.zzgv
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            goto L4e
        L4d:
            throw r2
        L4e:
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_auth.zzhv.zza(com.google.android.gms.internal.firebase_auth.zzlm, java.lang.Object):void");
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzhx<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzlt.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzjn) it.next()).b_()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzjn) {
                    if (!((zzjn) value).b_()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzis) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzhv<T> zzhvVar) {
        for (int i = 0; i < zzhvVar.zza.zzc(); i++) {
            zzb(zzhvVar.zza.zzb(i));
        }
        Iterator it = zzhvVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzjt) {
            return ((zzjt) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzjn zzjnVarZzg;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzis) {
            value = zzis.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzhv<T>) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.zza((zzki<T, Object>) key, (T) objZza);
            return;
        }
        if (key.zzc() == zzlt.MESSAGE) {
            Object objZza2 = zza((zzhv<T>) key);
            if (objZza2 == null) {
                this.zza.zza((zzki<T, Object>) key, (T) zza(value));
                return;
            }
            if (objZza2 instanceof zzjt) {
                zzjnVarZzg = key.zza((zzjt) objZza2, (zzjt) value);
            } else {
                zzjnVarZzg = key.zza(((zzjn) objZza2).zzad(), (zzjn) value).zzg();
            }
            this.zza.zza((zzki<T, Object>) key, (T) zzjnVarZzg);
            return;
        }
        this.zza.zza((zzki<T, Object>) key, (T) zza(value));
    }

    static void zza(zzhm zzhmVar, zzlm zzlmVar, int i, Object obj) throws IOException {
        if (zzlmVar == zzlm.zzj) {
            zzjn zzjnVar = (zzjn) obj;
            zzii.zza(zzjnVar);
            zzhmVar.zza(i, 3);
            zzjnVar.zza(zzhmVar);
            zzhmVar.zza(i, 4);
        }
        zzhmVar.zza(i, zzlmVar.zzb());
        switch (zzhy.zzb[zzlmVar.ordinal()]) {
            case 1:
                zzhmVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzhmVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzhmVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzhmVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzhmVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzhmVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzhmVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzhmVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzjn) obj).zza(zzhmVar);
                break;
            case 10:
                zzhmVar.zza((zzjn) obj);
                break;
            case 11:
                if (obj instanceof zzgv) {
                    zzhmVar.zza((zzgv) obj);
                    break;
                } else {
                    zzhmVar.zza((String) obj);
                    break;
                }
            case 12:
                if (obj instanceof zzgv) {
                    zzhmVar.zza((zzgv) obj);
                    break;
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzhmVar.zzb(bArr, 0, bArr.length);
                    break;
                }
            case 13:
                zzhmVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzhmVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzhmVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzhmVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzhmVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzih) {
                    zzhmVar.zza(((zzih) obj).zza());
                    break;
                } else {
                    zzhmVar.zza(((Integer) obj).intValue());
                    break;
                }
        }
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzlt.MESSAGE && !key.zzd() && !key.zze()) {
            if (value instanceof zzis) {
                return zzhm.zzb(entry.getKey().zza(), (zzis) value);
            }
            return zzhm.zzb(entry.getKey().zza(), (zzjn) value);
        }
        return zza((zzhx<?>) key, value);
    }

    static int zza(zzlm zzlmVar, int i, Object obj) {
        int iZze = zzhm.zze(i);
        if (zzlmVar == zzlm.zzj) {
            zzii.zza((zzjn) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzlmVar, obj);
    }

    private static int zzb(zzlm zzlmVar, Object obj) {
        switch (zzhy.zzb[zzlmVar.ordinal()]) {
            case 1:
                return zzhm.zzb(((Double) obj).doubleValue());
            case 2:
                return zzhm.zzb(((Float) obj).floatValue());
            case 3:
                return zzhm.zzd(((Long) obj).longValue());
            case 4:
                return zzhm.zze(((Long) obj).longValue());
            case 5:
                return zzhm.zzf(((Integer) obj).intValue());
            case 6:
                return zzhm.zzg(((Long) obj).longValue());
            case 7:
                return zzhm.zzi(((Integer) obj).intValue());
            case 8:
                return zzhm.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzhm.zzc((zzjn) obj);
            case 10:
                if (obj instanceof zzis) {
                    return zzhm.zza((zzis) obj);
                }
                return zzhm.zzb((zzjn) obj);
            case 11:
                if (obj instanceof zzgv) {
                    return zzhm.zzb((zzgv) obj);
                }
                return zzhm.zzb((String) obj);
            case 12:
                if (obj instanceof zzgv) {
                    return zzhm.zzb((zzgv) obj);
                }
                return zzhm.zzb((byte[]) obj);
            case 13:
                return zzhm.zzg(((Integer) obj).intValue());
            case 14:
                return zzhm.zzj(((Integer) obj).intValue());
            case 15:
                return zzhm.zzh(((Long) obj).longValue());
            case 16:
                return zzhm.zzh(((Integer) obj).intValue());
            case 17:
                return zzhm.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzih) {
                    return zzhm.zzk(((zzih) obj).zza());
                }
                return zzhm.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzhx<?> zzhxVar, Object obj) {
        zzlm zzlmVarZzb = zzhxVar.zzb();
        int iZza = zzhxVar.zza();
        if (zzhxVar.zzd()) {
            int iZza2 = 0;
            if (zzhxVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzlmVarZzb, it.next());
                }
                return zzhm.zze(iZza) + iZza2 + zzhm.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzlmVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzlmVarZzb, iZza, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzhv zzhvVar = new zzhv();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzhvVar.zzb((zzhv) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzhvVar.zzb((zzhv) entry.getKey(), entry.getValue());
        }
        zzhvVar.zzc = this.zzc;
        return zzhvVar;
    }
}
