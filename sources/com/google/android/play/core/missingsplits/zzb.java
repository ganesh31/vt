package com.google.android.play.core.missingsplits;

import android.app.ActivityManager;
import android.content.Context;
import com.google.android.play.core.internal.zzag;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.play:core@@1.10.3 */
/* loaded from: classes2.dex */
final class zzb implements MissingSplitsManager {
    private static final zzag zza = new zzag("MissingSplitsManagerImpl");
    private final Context zzb;
    private final Runtime zzc;
    private final zza zzd;
    private final AtomicReference zze;

    zzb(Context context, Runtime runtime, zza zzaVar, AtomicReference atomicReference) {
        this.zzb = context;
        this.zzc = runtime;
        this.zzd = zzaVar;
        this.zze = atomicReference;
    }

    private final List zza() {
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) this.zzb.getSystemService("activity")).getAppTasks();
        return appTasks != null ? appTasks : Collections.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // com.google.android.play.core.missingsplits.MissingSplitsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean disableAppIfMissingRequiredSplits() throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.missingsplits.zzb.disableAppIfMissingRequiredSplits():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.google.android.play.core.missingsplits.MissingSplitsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isMissingRequiredSplits() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r8.zze
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = r8.zze     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lbf
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> Lbf
            if (r1 != 0) goto Lb1
            java.util.concurrent.atomic.AtomicReference r1 = r8.zze     // Catch: java.lang.Throwable -> Lbf
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lbf
            r3 = 21
            r4 = 1
            r5 = 0
            if (r2 >= r3) goto L1a
        L17:
            r4 = 0
            goto Laa
        L1a:
            android.content.Context r2 = r8.zzb     // Catch: java.lang.Throwable -> Lbf
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Throwable -> Lbf
            android.content.Context r6 = r8.zzb     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            java.lang.String r6 = r6.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            r7 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            if (r2 == 0) goto L17
            android.os.Bundle r6 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            if (r6 == 0) goto L17
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            java.lang.String r7 = "com.android.vending.splits.required"
            java.lang.Object r2 = r2.get(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            boolean r2 = r6.equals(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L97 java.lang.Throwable -> Lbf
            if (r2 == 0) goto L17
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lbf
            if (r2 >= r3) goto L4b
            java.util.Set r2 = java.util.Collections.emptySet()     // Catch: java.lang.Throwable -> Lbf
            goto L82
        L4b:
            android.content.Context r2 = r8.zzb     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            android.content.Context r3 = r8.zzb     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            java.util.HashSet r3 = new java.util.HashSet     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            r3.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            if (r2 == 0) goto L6b
            java.lang.String[] r6 = r2.splitNames     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            if (r6 == 0) goto L6b
            java.lang.String[] r2 = r2.splitNames     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
            java.util.Collections.addAll(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6d java.lang.Throwable -> Lbf
        L6b:
            r2 = r3
            goto L82
        L6d:
            com.google.android.play.core.internal.zzag r2 = com.google.android.play.core.missingsplits.zzb.zza     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lbf
            android.content.Context r6 = r8.zzb     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Throwable -> Lbf
            r3[r5] = r6     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r6 = "App '%s' is not found in PackageManager"
            r2.zze(r6, r3)     // Catch: java.lang.Throwable -> Lbf
            java.util.Set r2 = java.util.Collections.emptySet()     // Catch: java.lang.Throwable -> Lbf
        L82:
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lbf
            if (r3 != 0) goto Laa
            int r3 = r2.size()     // Catch: java.lang.Throwable -> Lbf
            if (r3 != r4) goto L17
            java.lang.String r3 = ""
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> Lbf
            if (r2 == 0) goto L17
            goto Laa
        L97:
            com.google.android.play.core.internal.zzag r2 = com.google.android.play.core.missingsplits.zzb.zza     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lbf
            android.content.Context r4 = r8.zzb     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> Lbf
            r3[r5] = r4     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r4 = "App '%s' is not found in the PackageManager"
            r2.zze(r4, r3)     // Catch: java.lang.Throwable -> Lbf
            goto L17
        Laa:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> Lbf
            r1.set(r2)     // Catch: java.lang.Throwable -> Lbf
        Lb1:
            java.util.concurrent.atomic.AtomicReference r1 = r8.zze     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lbf
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> Lbf
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbf
            return r1
        Lbf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbf
            goto Lc3
        Lc2:
            throw r1
        Lc3:
            goto Lc2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.missingsplits.zzb.isMissingRequiredSplits():boolean");
    }
}
