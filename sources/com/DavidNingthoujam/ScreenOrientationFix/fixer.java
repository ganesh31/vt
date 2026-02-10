package com.DavidNingthoujam.ScreenOrientationFix;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.appinventor.components.common.ScreenOrientation;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes.dex */
public class fixer {
    static boolean check = false;

    public static void OriFix(Context context) throws IllegalAccessException, IllegalArgumentException {
        if (check) {
            return;
        }
        check = true;
        try {
            Field[] declaredFields = ScreenOrientation.class.getDeclaredFields();
            int i = 0;
            while (true) {
                if (i >= declaredFields.length) {
                    break;
                }
                Field field = declaredFields[i];
                if (field.getType().equals(Map.class)) {
                    field.setAccessible(true);
                    Map map = (Map) field.get(ScreenOrientation.class);
                    map.replace("unspecified", ScreenOrientation.User);
                    field.set(ScreenOrientation.class, map);
                    break;
                }
                i++;
            }
            if (i < declaredFields.length) {
                ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.DavidNingthoujam.ScreenOrientationFix.fixer.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        activity.setRequestedOrientation(2);
                    }
                });
            }
        } catch (Exception e) {
            Log.e("ORI", "", e);
        }
    }
}
