package com.google.appinventor.components.runtime;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.FroyoUtil;
import com.google.appinventor.components.runtime.util.OrientationSensorUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;

@DesignerComponent(category = ComponentCategory.SENSORS, description = "<p>Non-visible component providing information about the device's physical orientation in three dimensions: <ul> <li> <strong>Roll</strong>: 0 degrees when the device is level, increases to      90 degrees as the device is tilted up on its left side, and      decreases to -90 degrees when the device is tilted up on its right side.      </li> <li> <strong>Pitch</strong>: 0 degrees when the device is level, up to      90 degrees as the device is tilted so its top is pointing down,      up to 180 degrees as it gets turned over.  Similarly, as the device      is tilted so its bottom points down, pitch decreases to -90      degrees, then further decreases to -180 degrees as it gets turned all the way      over.</li> <li> <strong>Azimuth</strong>: 0 degrees when the top of the device is      pointing north, 90 degrees when it is pointing east, 180 degrees      when it is pointing south, 270 degrees when it is pointing west,      etc.</li></ul>     These measurements assume that the device itself is not moving.</p>", iconName = "images/orientationsensor.png", nonVisible = true, version = 2)
@SimpleObject
/* loaded from: classes.dex */
public class OrientationSensor extends AndroidNonvisibleComponent implements SensorEventListener, Deleteable, OnPauseListener, OnResumeListener {
    private static final int a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1365a = "OrientationSensor";
    private static final int b = 1;
    private static final int c = 2;
    private static final int d = 3;

    /* renamed from: a, reason: collision with other field name */
    private float f1366a;

    /* renamed from: a, reason: collision with other field name */
    private final Sensor f1367a;

    /* renamed from: a, reason: collision with other field name */
    private final SensorManager f1368a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1369a;

    /* renamed from: a, reason: collision with other field name */
    private final float[] f1370a;

    /* renamed from: b, reason: collision with other field name */
    private float f1371b;

    /* renamed from: b, reason: collision with other field name */
    private final Sensor f1372b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1373b;

    /* renamed from: b, reason: collision with other field name */
    private final float[] f1374b;

    /* renamed from: c, reason: collision with other field name */
    private float f1375c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1376c;

    /* renamed from: c, reason: collision with other field name */
    private final float[] f1377c;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1378d;

    /* renamed from: d, reason: collision with other field name */
    private final float[] f1379d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private final float[] f1380e;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public OrientationSensor(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1370a = new float[3];
        this.f1374b = new float[3];
        this.f1377c = new float[9];
        this.f1379d = new float[9];
        this.f1380e = new float[3];
        SensorManager sensorManager = (SensorManager) componentContainer.$context().getSystemService("sensor");
        this.f1368a = sensorManager;
        this.f1367a = sensorManager.getDefaultSensor(1);
        this.f1372b = this.f1368a.getDefaultSensor(2);
        this.form.registerForOnResume(this);
        this.form.registerForOnPause(this);
        Enabled(true);
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m181a() {
        if (this.f1373b) {
            return;
        }
        this.f1368a.registerListener(this, this.f1367a, 3);
        this.f1368a.registerListener(this, this.f1372b, 3);
        this.f1373b = true;
    }

    private void b() {
        if (this.f1373b) {
            this.f1368a.unregisterListener(this);
            this.f1373b = false;
            this.f1376c = false;
            this.f1378d = false;
        }
    }

    @SimpleEvent(description = "Called when the orientation has changed.")
    public void OrientationChanged(float f, float f2, float f3) {
        EventDispatcher.dispatchEvent(this, "OrientationChanged", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Available() {
        return this.f1368a.getSensorList(1).size() > 0 && this.f1368a.getSensorList(2).size() > 0;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.f1369a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        if (this.f1369a != z) {
            this.f1369a = z;
            if (z) {
                m181a();
            } else {
                b();
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Pitch() {
        return this.f1371b;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Roll() {
        return this.f1375c;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Azimuth() {
        return this.f1366a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Angle() {
        return a(this.f1371b, this.f1375c);
    }

    static float a(float f, float f2) {
        return (float) Math.toDegrees(Math.atan2(Math.toRadians(f), -Math.toRadians(f2)));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float Magnitude() {
        return (float) (1.0d - (Math.cos(Math.toRadians(Math.min(90.0f, Math.abs(this.f1371b)))) * Math.cos(Math.toRadians(Math.min(90.0f, Math.abs(this.f1375c))))));
    }

    private int a() {
        Display defaultDisplay = ((WindowManager) this.form.getSystemService("window")).getDefaultDisplay();
        if (SdkLevel.getLevel() >= 8) {
            return FroyoUtil.getRotation(defaultDisplay);
        }
        return defaultDisplay.getOrientation();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f1369a) {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                System.arraycopy(sensorEvent.values, 0, this.f1370a, 0, 3);
                this.f1376c = true;
                this.e = sensorEvent.accuracy;
            } else if (type == 2) {
                System.arraycopy(sensorEvent.values, 0, this.f1374b, 0, 3);
                this.f1378d = true;
            } else {
                Log.e(f1365a, "Unexpected sensor type: " + type);
                return;
            }
            if (this.f1376c && this.f1378d) {
                SensorManager.getRotationMatrix(this.f1377c, this.f1379d, this.f1370a, this.f1374b);
                SensorManager.getOrientation(this.f1377c, this.f1380e);
                this.f1366a = OrientationSensorUtil.normalizeAzimuth((float) Math.toDegrees(this.f1380e[0]));
                this.f1371b = OrientationSensorUtil.normalizePitch((float) Math.toDegrees(this.f1380e[1]));
                this.f1375c = OrientationSensorUtil.normalizeRoll((float) (-Math.toDegrees(this.f1380e[2])));
                int iA = a();
                if (iA != 0) {
                    if (iA == 1) {
                        float f = -this.f1371b;
                        this.f1371b = -this.f1375c;
                        this.f1375c = f;
                    } else if (iA == 2) {
                        this.f1375c = -this.f1375c;
                    } else if (iA == 3) {
                        float f2 = this.f1371b;
                        this.f1371b = this.f1375c;
                        this.f1375c = f2;
                    } else {
                        Log.e(f1365a, "Illegal value for getScreenRotation(): " + iA);
                    }
                }
                OrientationChanged(this.f1366a, this.f1371b, this.f1375c);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        b();
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        b();
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.f1369a) {
            m181a();
        }
    }
}
