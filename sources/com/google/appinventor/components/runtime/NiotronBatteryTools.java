package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.firebase.analytics.FirebaseAnalytics;

@DesignerComponent(category = ComponentCategory.EXTRAS, description = "A new component ", iconName = "images/niotronBatteryTools.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronBatteryTools extends AndroidNonvisibleComponent implements Component, OnDestroyListener, OnResumeListener, OnStopListener {
    private static final String d = "NiotronBatteryTools";
    private float a;

    /* renamed from: a, reason: collision with other field name */
    private int f882a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f883a;

    /* renamed from: a, reason: collision with other field name */
    private final BroadcastReceiver f884a;

    /* renamed from: a, reason: collision with other field name */
    private Context f885a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f886a;

    /* renamed from: a, reason: collision with other field name */
    private String f887a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f888a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private String f889b;
    private String c;

    public NiotronBatteryTools(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f887a = EnvironmentCompat.MEDIA_UNKNOWN;
        this.f882a = 0;
        this.f889b = EnvironmentCompat.MEDIA_UNKNOWN;
        this.c = EnvironmentCompat.MEDIA_UNKNOWN;
        this.a = 0.0f;
        this.b = 0;
        this.f884a = new BroadcastReceiver() { // from class: com.google.appinventor.components.runtime.NiotronBatteryTools.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                NiotronBatteryTools niotronBatteryTools = NiotronBatteryTools.this;
                niotronBatteryTools.c = niotronBatteryTools.new a().getStatus(intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1));
                NiotronBatteryTools niotronBatteryTools2 = NiotronBatteryTools.this;
                niotronBatteryTools2.f889b = niotronBatteryTools2.new a().getPlugged(intent.getIntExtra("plugged", -1));
                int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
                int intExtra2 = intent.getIntExtra("scale", -1);
                if (intExtra < 0 || intExtra2 <= 0) {
                    NiotronBatteryTools.this.f882a = 0;
                } else {
                    NiotronBatteryTools.this.f882a = (intExtra * 100) / intExtra2;
                }
                NiotronBatteryTools niotronBatteryTools3 = NiotronBatteryTools.this;
                niotronBatteryTools3.f887a = niotronBatteryTools3.new a().getHealth(intent.getIntExtra("health", 0));
                NiotronBatteryTools.this.a = intent.getIntExtra("temperature", 0) / 10;
                NiotronBatteryTools.this.b = intent.getIntExtra("voltage", 0);
            }
        };
        this.form.registerForOnStop(this);
        this.form.registerForOnResume(this);
        this.form.registerForOnDestroy(this);
        this.f885a = componentContainer.$context();
        this.f883a = componentContainer.$context();
        a();
    }

    private void a() {
        if (this.f888a) {
            return;
        }
        this.f883a.registerReceiver(this.f884a, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f888a = true;
    }

    private void b() {
        if (this.f888a) {
            this.f883a.unregisterReceiver(this.f884a);
            this.f888a = false;
        }
    }

    @SimpleFunction(description = "Values can be : charging, full, discharging, not charging or unknown.")
    public String Status() {
        return this.c;
    }

    @SimpleFunction(description = "Values can be : usb, ac, wireless or unknown.")
    public String Plugged() {
        return this.f889b;
    }

    @SimpleFunction(description = "Values will be between 0 and 100.")
    public int Level() {
        return this.f882a;
    }

    @SimpleFunction(description = "Returns the current health status. Values can be : cold, dead, good, overheat, over voltage, unknown, unspecified failure.")
    public String Health() {
        return this.f887a;
    }

    @SimpleFunction(description = "Returns the battery temperature in celcius.")
    public float Temperature() {
        return this.a;
    }

    @SimpleFunction(description = "Returns the battery voltage level in millivolts.")
    public int Voltage() {
        return this.b;
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        a();
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        b();
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        b();
    }

    class a {
        a() {
        }

        public String getHealth(int i) {
            switch (i) {
                case 1:
                    return EnvironmentCompat.MEDIA_UNKNOWN.toUpperCase();
                case 2:
                    return "good".toUpperCase();
                case 3:
                    return "overheat".toUpperCase();
                case 4:
                    return "dead".toUpperCase();
                case 5:
                    return "over voltage".toUpperCase();
                case 6:
                    return "unspecified failure".toUpperCase();
                case 7:
                    return "cold".toUpperCase();
                default:
                    return EnvironmentCompat.MEDIA_UNKNOWN.toUpperCase();
            }
        }

        public String getPlugged(int i) {
            if (i == 1) {
                return "ac".toUpperCase();
            }
            if (i == 2) {
                return "usb".toUpperCase();
            }
            if (i == 4) {
                return "wireless".toUpperCase();
            }
            return EnvironmentCompat.MEDIA_UNKNOWN.toUpperCase();
        }

        public String getStatus(int i) {
            if (i == 2) {
                return "charging".toUpperCase();
            }
            if (i == 3) {
                return "discharging".toUpperCase();
            }
            if (i == 4) {
                return "not charging".toUpperCase();
            }
            if (i == 5) {
                return "full".toUpperCase();
            }
            return EnvironmentCompat.MEDIA_UNKNOWN.toUpperCase();
        }
    }
}
