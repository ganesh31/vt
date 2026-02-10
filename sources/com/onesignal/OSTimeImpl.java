package com.onesignal;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public class OSTimeImpl implements OSTime {
    @Override // com.onesignal.OSTime
    public long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.onesignal.OSTime
    public long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
