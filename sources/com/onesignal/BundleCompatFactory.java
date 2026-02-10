package com.onesignal;

import android.os.Build;

/* compiled from: BundleCompat.java */
/* loaded from: classes2.dex */
class BundleCompatFactory {
    BundleCompatFactory() {
    }

    static BundleCompat getInstance() {
        if (Build.VERSION.SDK_INT >= 22) {
            return new BundleCompatPersistableBundle();
        }
        return new BundleCompatBundle();
    }
}
