package com.google.android.gms.internal.firebase_auth;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
final class zzkf {
    private static final Class<?> zza = zzd();
    private static final zzkz<?, ?> zzb = zza(false);
    private static final zzkz<?, ?> zzc = zza(true);
    private static final zzkz<?, ?> zzd = new zzlb();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzif.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzls zzlsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzls zzlsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zza(i, list);
    }

    public static void zzb(int i, List<zzgv> list, zzls zzlsVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzls zzlsVar, zzkd zzkdVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zza(i, list, zzkdVar);
    }

    public static void zzb(int i, List<?> list, zzls zzlsVar, zzkd zzkdVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzlsVar.zzb(i, list, zzkdVar);
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjb) {
            zzjb zzjbVar = (zzjb) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzhm.zzd(zzjbVar.zzb(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzhm.zzd(list.get(i).longValue());
                i++;
            }
        }
        return iZzd;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzhm.zze(i));
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjb) {
            zzjb zzjbVar = (zzjb) list;
            iZze = 0;
            while (i < size) {
                iZze += zzhm.zze(zzjbVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzhm.zze(list.get(i).longValue());
                i++;
            }
        }
        return iZze;
    }

    static int zzb(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzhm.zze(i));
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjb) {
            zzjb zzjbVar = (zzjb) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhm.zzf(zzjbVar.zzb(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhm.zzf(list.get(i).longValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zzc(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzhm.zze(i));
    }

    static int zzd(List<Integer> list) {
        int iZzk;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            iZzk = 0;
            while (i < size) {
                iZzk += zzhm.zzk(zzigVar.zzc(i));
                i++;
            }
        } else {
            iZzk = 0;
            while (i < size) {
                iZzk += zzhm.zzk(list.get(i).intValue());
                i++;
            }
        }
        return iZzk;
    }

    static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzhm.zze(i));
    }

    static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzhm.zzf(zzigVar.zzc(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzhm.zzf(list.get(i).intValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzhm.zze(i));
    }

    static int zzf(List<Integer> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzhm.zzg(zzigVar.zzc(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzhm.zzg(list.get(i).intValue());
                i++;
            }
        }
        return iZzg;
    }

    static int zzf(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzhm.zze(i));
    }

    static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzhm.zzh(zzigVar.zzc(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzhm.zzh(list.get(i).intValue());
                i++;
            }
        }
        return iZzh;
    }

    static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzhm.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhm.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhm.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhm.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzhm.zze(i) * size;
        if (list instanceof zziy) {
            zziy zziyVar = (zziy) list;
            while (i2 < size) {
                Object objZzb = zziyVar.zzb(i2);
                if (objZzb instanceof zzgv) {
                    iZzb2 = zzhm.zzb((zzgv) objZzb);
                } else {
                    iZzb2 = zzhm.zzb((String) objZzb);
                }
                iZze += iZzb2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzgv) {
                    iZzb = zzhm.zzb((zzgv) obj);
                } else {
                    iZzb = zzhm.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzkd zzkdVar) {
        if (obj instanceof zziw) {
            return zzhm.zza(i, (zziw) obj);
        }
        return zzhm.zzb(i, (zzjn) obj, zzkdVar);
    }

    static int zza(int i, List<?> list, zzkd zzkdVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzhm.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zziw) {
                iZza = zzhm.zza((zziw) obj);
            } else {
                iZza = zzhm.zza((zzjn) obj, zzkdVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzgv> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzhm.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzhm.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzjn> list, zzkd zzkdVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzhm.zzc(i, list.get(i2), zzkdVar);
        }
        return iZzc;
    }

    public static zzkz<?, ?> zza() {
        return zzb;
    }

    public static zzkz<?, ?> zzb() {
        return zzc;
    }

    public static zzkz<?, ?> zzc() {
        return zzd;
    }

    private static zzkz<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzkz) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzjk zzjkVar, T t, T t2, long j) {
        zzlf.zza(t, j, zzjkVar.zza(zzlf.zzf(t, j), zzlf.zzf(t2, j)));
    }

    static <T, FT extends zzhx<FT>> void zza(zzhu<FT> zzhuVar, T t, T t2) {
        zzhv<T> zzhvVarZza = zzhuVar.zza(t2);
        if (zzhvVarZza.zza.isEmpty()) {
            return;
        }
        zzhuVar.zzb(t).zza((zzhv) zzhvVarZza);
    }

    static <T, UT, UB> void zza(zzkz<UT, UB> zzkzVar, T t, T t2) {
        zzkzVar.zza(t, zzkzVar.zzc(zzkzVar.zzb(t), zzkzVar.zzb(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzij zzijVar, UB ub, zzkz<UT, UB> zzkzVar) {
        if (zzijVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (zzijVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zza(i, iIntValue, ub, zzkzVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzijVar.zza(iIntValue2)) {
                    ub = (UB) zza(i, iIntValue2, ub, zzkzVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzkz<UT, UB> zzkzVar) {
        if (ub == null) {
            ub = zzkzVar.zza();
        }
        zzkzVar.zza((zzkz<UT, UB>) ub, i, i2);
        return ub;
    }
}
