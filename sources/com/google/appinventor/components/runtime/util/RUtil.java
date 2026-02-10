package com.google.appinventor.components.runtime.util;

import android.os.Build;
import android.os.Environment;
import com.google.appinventor.components.common.FileScope;
import com.google.appinventor.components.runtime.Form;

/* loaded from: classes.dex */
public class RUtil {
    public static boolean needsFilePermission(Form form, String str, FileScope fileScope) {
        if (fileScope == null) {
            if (str.startsWith("//")) {
                return false;
            }
            if (!str.startsWith("/") && !str.startsWith("file:")) {
                return false;
            }
            if (str.startsWith("file:")) {
                str = str.substring(5);
            }
            if (Build.VERSION.SDK_INT < 8) {
                return str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
            }
            String str2 = "file:" + str;
            return FileUtil.isExternalStorageUri(form, str2) && !FileUtil.isAppSpecificExternalUri(form, str2);
        }
        int i = AnonymousClass1.a[fileScope.ordinal()];
        return i != 1 ? i != 2 ? i == 3 : form.isRepl() && Build.VERSION.SDK_INT < 19 : Build.VERSION.SDK_INT < 19;
    }

    /* renamed from: com.google.appinventor.components.runtime.util.RUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FileScope.values().length];
            a = iArr;
            try {
                iArr[FileScope.App.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FileScope.Asset.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FileScope.Shared.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
