package com.google.appinventor.components.runtime;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.Sensitivity;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

@DesignerComponent(category = ComponentCategory.SENSORS, description = "Non-visible component that can detect shaking and measure acceleration approximately in three dimensions using SI units (m/s<sup>2</sup>).  The components are: <ul>\n<li> <strong>xAccel</strong>: 0 when the phone is at rest on a flat      surface, positive when the phone is tilted to the right (i.e.,      its left side is raised), and negative when the phone is tilted      to the left (i.e., its right size is raised).</li>\n <li> <strong>yAccel</strong>: 0 when the phone is at rest on a flat      surface, positive when its bottom is raised, and negative when      its top is raised. </li>\n <li> <strong>zAccel</strong>: Equal to -9.8 (earth's gravity in meters per      second per second when the device is at rest parallel to the ground      with the display facing up,      0 when perpendicular to the ground, and +9.8 when facing down.       The value can also be affected by accelerating it with or against      gravity. </li></ul>", iconName = "images/accelerometersensor.png", nonVisible = true, version = 5)
@SimpleObject
/* loaded from: classes.dex */
public class AccelerometerSensor extends AndroidNonvisibleComponent implements SensorEventListener, Deleteable, OnPauseListener, OnResumeListener, SensorComponent {
    private static final double a = 5.0d;

    /* renamed from: a, reason: collision with other field name */
    private static final int f100a = 10;

    /* renamed from: a, reason: collision with other field name */
    private static final String f101a = "AccelerometerSensor";

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f102a = true;
    private static final double b = 13.0d;
    private static final double c = 20.0d;

    /* renamed from: a, reason: collision with other field name */
    private float f103a;

    /* renamed from: a, reason: collision with other field name */
    private long f104a;

    /* renamed from: a, reason: collision with other field name */
    private final Resources f105a;

    /* renamed from: a, reason: collision with other field name */
    private Sensor f106a;

    /* renamed from: a, reason: collision with other field name */
    private final SensorManager f107a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f108a;

    /* renamed from: a, reason: collision with other field name */
    private final WindowManager f109a;

    /* renamed from: a, reason: collision with other field name */
    private Sensitivity f110a;

    /* renamed from: a, reason: collision with other field name */
    private final Queue<Float> f111a;

    /* renamed from: b, reason: collision with other field name */
    private float f112b;

    /* renamed from: b, reason: collision with other field name */
    private int f113b;

    /* renamed from: b, reason: collision with other field name */
    private final Queue<Float> f114b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f115b;

    /* renamed from: c, reason: collision with other field name */
    private float f116c;

    /* renamed from: c, reason: collision with other field name */
    private volatile int f117c;

    /* renamed from: c, reason: collision with other field name */
    private final Queue<Float> f118c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f119c;
    private int d;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public AccelerometerSensor(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f111a = new LinkedList();
        this.f114b = new LinkedList();
        this.f118c = new LinkedList();
        this.f119c = false;
        this.form.registerForOnResume(this);
        this.form.registerForOnPause(this);
        this.f115b = true;
        this.f105a = componentContainer.$context().getResources();
        this.f109a = (WindowManager) componentContainer.$context().getSystemService("window");
        SensorManager sensorManager = (SensorManager) componentContainer.$context().getSystemService("sensor");
        this.f107a = sensorManager;
        this.f106a = sensorManager.getDefaultSensor(1);
        this.f108a = new Handler();
        a();
        MinimumInterval(400);
        SensitivityAbstract(Sensitivity.Moderate);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The minimum interval, in milliseconds, between phone shakes")
    public int MinimumInterval() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "400", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void MinimumInterval(int i) {
        this.d = i;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how sensitive the accelerometer is. The choices are: 1 = weak, 2 = moderate,  3 = strong.")
    @Options(Sensitivity.class)
    public int Sensitivity() {
        return this.f110a.toUnderlyingValue().intValue();
    }

    public Sensitivity SensitivityAbstract() {
        return this.f110a;
    }

    public void SensitivityAbstract(Sensitivity sensitivity) {
        this.f110a = sensitivity;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_FILTER, editorType = PropertyTypeConstants.PROPERTY_TYPE_ACCELEROMETER_SENSITIVITY)
    public void Sensitivity(@Options(Sensitivity.class) int i) {
        Sensitivity sensitivityFromUnderlyingValue = Sensitivity.fromUnderlyingValue(Integer.valueOf(i));
        if (sensitivityFromUnderlyingValue == null) {
            this.form.dispatchErrorOccurredEvent(this, "Sensitivity", ErrorMessages.ERROR_BAD_VALUE_FOR_ACCELEROMETER_SENSITIVITY, Integer.valueOf(i));
        } else {
            SensitivityAbstract(sensitivityFromUnderlyingValue);
        }
    }

    @SimpleEvent
    public void AccelerationChanged(float f, float f2, float f3) {
        this.f103a = f;
        this.f112b = f2;
        this.f116c = f3;
        a(this.f111a, f);
        a(this.f114b, f2);
        a(this.f118c, f3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m22a(this.f111a, f) || m22a(this.f114b, f2) || m22a(this.f118c, f3)) {
            long j = this.f104a;
            if (j == 0 || jCurrentTimeMillis >= j + this.d) {
                this.f104a = jCurrentTimeMillis;
                Shaking();
            }
        }
        EventDispatcher.dispatchEvent(this, "AccelerationChanged", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    public int getDeviceDefaultOrientation() {
        if (Build.VERSION.SDK_INT < 8) {
            return 1;
        }
        Configuration configuration = this.f105a.getConfiguration();
        int rotation = this.f109a.getDefaultDisplay().getRotation();
        Log.d(f101a, "rotation = " + rotation);
        Log.d(f101a, "config.orientation = " + configuration.orientation);
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    @SimpleEvent
    public void Shaking() {
        EventDispatcher.dispatchEvent(this, "Shaking", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Returns whether the accelerometer is available on the device.")
    public boolean Available() {
        return this.f107a.getSensorList(1).size() > 0;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.f115b;
    }

    private void a() {
        this.f108a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.AccelerometerSensor.1
            @Override // java.lang.Runnable
            public void run() {
                AccelerometerSensor accelerometerSensor = AccelerometerSensor.this;
                accelerometerSensor.f117c = accelerometerSensor.getDeviceDefaultOrientation();
                Log.d(AccelerometerSensor.f101a, "deviceDefaultOrientation = " + AccelerometerSensor.this.f117c);
                Log.d(AccelerometerSensor.f101a, "Configuration.ORIENTATION_LANDSCAPE = 2");
                Log.d(AccelerometerSensor.f101a, "Configuration.ORIENTATION_PORTRAIT = 1");
            }
        }, 32L);
        this.f107a.registerListener(this, this.f106a, 1);
    }

    private void b() {
        this.f107a.unregisterListener(this);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        if (this.f115b == z) {
            return;
        }
        this.f115b = z;
        if (z) {
            a();
        } else {
            b();
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float XAccel() {
        return this.f103a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float YAccel() {
        return this.f112b;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public float ZAccel() {
        return this.f116c;
    }

    private void a(Queue<Float> queue, float f) {
        if (queue.size() >= 10) {
            queue.remove();
        }
        queue.add(Float.valueOf(f));
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m22a(Queue<Float> queue, float f) {
        Iterator<Float> it = queue.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        float fAbs = Math.abs((fFloatValue / queue.size()) - f);
        int i = AnonymousClass2.a[this.f110a.ordinal()];
        if (i == 1) {
            return ((double) fAbs) > c;
        }
        if (i == 2) {
            double d = fAbs;
            return d > b && d < c;
        }
        if (i != 3) {
            return false;
        }
        double d2 = fAbs;
        return d2 > a && d2 < b;
    }

    /* renamed from: com.google.appinventor.components.runtime.AccelerometerSensor$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Sensitivity.values().length];
            a = iArr;
            try {
                iArr[Sensitivity.Weak.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Sensitivity.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Sensitivity.Strong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @SimpleProperty(description = "Prior to the release that added this property the AccelerometerSensor component passed through sensor values directly as received from the Android system. However these values do not compensate for tablets that default to Landscape mode, requiring the MIT App Inventor programmer to compensate. However compensating would result in incorrect results in Portrait mode devices such as phones. We now detect Landscape mode tablets and perform the compensation. However if your project is already compensating for the change, you will now get incorrect results. Although our preferred solution is for you to update your project, you can also just set this property to “true” and our compensation code will be deactivated. Note: We recommend that you update your project as we may remove this property in a future release.", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void LegacyMode(boolean z) {
        this.f119c = z;
    }

    public boolean LegacyMode() {
        return this.f119c;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f115b) {
            float[] fArr = sensorEvent.values;
            if (this.f117c == 2 && !this.f119c) {
                this.f103a = fArr[1];
                this.f112b = -fArr[0];
            } else {
                this.f103a = fArr[0];
                this.f112b = fArr[1];
            }
            this.f116c = fArr[2];
            this.f113b = sensorEvent.accuracy;
            AccelerationChanged(this.f103a, this.f112b, this.f116c);
        }
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        if (this.f115b) {
            a();
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        if (this.f115b) {
            b();
        }
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        if (this.f115b) {
            b();
        }
    }
}
