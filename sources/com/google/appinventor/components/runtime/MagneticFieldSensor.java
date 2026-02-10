package com.google.appinventor.components.runtime;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.SENSORS, description = "<p>Non-visible component that measures the ambient geomagnetic field for all three physical axes (x, y, z) in Tesla https://en.wikipedia.org/wiki/Tesla_(unit).</p>", iconName = "images/magneticSensor.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class MagneticFieldSensor extends AndroidNonvisibleComponent implements SensorEventListener, Deleteable, OnPauseListener, OnResumeListener, OnStopListener, SensorComponent {
    private double a;

    /* renamed from: a, reason: collision with other field name */
    private float f738a;

    /* renamed from: a, reason: collision with other field name */
    private Sensor f739a;

    /* renamed from: a, reason: collision with other field name */
    private final SensorManager f740a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f741a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f742b;
    private float c;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public MagneticFieldSensor(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f741a = true;
        this.form.registerForOnResume(this);
        this.form.registerForOnStop(this);
        this.form.registerForOnPause(this);
        SensorManager sensorManager = (SensorManager) componentContainer.$context().getSystemService("sensor");
        this.f740a = sensorManager;
        this.f739a = sensorManager.getDefaultSensor(2);
        m121a();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates that there is a magnetic field sensor in the device and it is available.")
    public boolean Available() {
        return this.f740a.getSensorList(2).size() > 0;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates the maximum range the magnetic sensor can reach.")
    public float MaximumRange() {
        return this.f739a.getMaximumRange();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates whether or not the magnetic field sensor is enabled and working.")
    public boolean Enabled() {
        return this.f741a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        if (this.f741a != z) {
            this.f741a = z;
        }
        if (this.f741a) {
            m121a();
        } else {
            b();
        }
    }

    @SimpleEvent(description = "Triggers when magnetic field has changed, setting the new values in parameters.")
    public void MagneticChanged(float f, float f2, float f3, double d) {
        EventDispatcher.dispatchEvent(this, "MagneticChanged", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Double.valueOf(d));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates the absolute strength of the field.")
    public double AbsoluteStrength() {
        return this.a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates the field's strength in the X-axis.")
    public float XStrength() {
        return this.f738a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates the field's strength in the Y-axis.")
    public float YStrength() {
        return this.b;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Indicates the field's strength in the Z-axis.")
    public float ZStrength() {
        return this.c;
    }

    private Sensor a() {
        Sensor defaultSensor = this.f740a.getDefaultSensor(2);
        return defaultSensor != null ? defaultSensor : this.f740a.getDefaultSensor(2);
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.f741a) {
            m121a();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        if (this.f741a) {
            b();
        }
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        if (this.f741a) {
            b();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        b();
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m121a() {
        SensorManager sensorManager;
        Sensor sensor;
        if (this.f742b || (sensorManager = this.f740a) == null || (sensor = this.f739a) == null) {
            return;
        }
        sensorManager.registerListener(this, sensor, 3);
        this.f742b = true;
    }

    private void b() {
        SensorManager sensorManager;
        if (!this.f742b || (sensorManager = this.f740a) == null) {
            return;
        }
        sensorManager.unregisterListener(this);
        this.f742b = false;
        this.f738a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f741a && sensorEvent.sensor.getType() == 2) {
            this.f738a = sensorEvent.values[0];
            this.b = sensorEvent.values[1];
            this.c = sensorEvent.values[2];
            float f = this.f738a;
            float f2 = this.b;
            double dSqrt = Math.sqrt((f * f) + (f2 * f2) + (r9 * r9));
            this.a = dSqrt;
            MagneticChanged(this.f738a, this.b, this.c, dSqrt);
        }
    }
}
