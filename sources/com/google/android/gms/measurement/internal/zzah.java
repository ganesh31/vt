package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.2.0 */
/* loaded from: classes2.dex */
public enum zzah {
    AD_STORAGE("ad_storage"),
    ANALYTICS_STORAGE("analytics_storage");

    public static final zzah[] zzc;
    public final String zzd;

    static {
        zzah zzahVar = ANALYTICS_STORAGE;
        zzc = new zzah[]{AD_STORAGE, zzahVar};
    }

    zzah(String str) {
        this.zzd = str;
    }
}
