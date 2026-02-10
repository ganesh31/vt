package com.google.appinventor.components.runtime;

import android.os.Handler;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.UltrasonicSensorUnit;
import com.google.appinventor.components.runtime.util.ErrorMessages;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to an ultrasonic sensor on a LEGO MINDSTORMS EV3 robot.", iconName = "images/legoMindstormsEv3.png", nonVisible = true, version = 2)
@SimpleObject
/* loaded from: classes.dex */
public class Ev3UltrasonicSensor extends LegoMindstormsEv3Sensor implements Deleteable {
    private static final int a = 30;
    private static final int b = 30;
    private static final int c = 90;
    private static final int d = 50;

    /* renamed from: a, reason: collision with other field name */
    private double f371a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f372a;

    /* renamed from: a, reason: collision with other field name */
    private UltrasonicSensorUnit f373a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f374a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f375a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f376b;

    /* renamed from: c, reason: collision with other field name */
    private boolean f377c;
    private int e;
    private int f;

    public Ev3UltrasonicSensor(ComponentContainer componentContainer) {
        super(componentContainer, "Ev3UltrasonicSensor");
        this.f373a = UltrasonicSensorUnit.Centimeters;
        this.f371a = -1.0d;
        this.f372a = new Handler();
        Runnable runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Ev3UltrasonicSensor.1
            @Override // java.lang.Runnable
            public void run() {
                if (Ev3UltrasonicSensor.this.bluetooth != null && Ev3UltrasonicSensor.this.bluetooth.IsConnected()) {
                    double dA = Ev3UltrasonicSensor.this.a("");
                    if (Ev3UltrasonicSensor.this.f371a < 0.0d) {
                        Ev3UltrasonicSensor.this.f371a = dA;
                        Ev3UltrasonicSensor.this.f372a.postDelayed(this, 50L);
                        return;
                    }
                    if (dA < Ev3UltrasonicSensor.this.e) {
                        if (Ev3UltrasonicSensor.this.f375a && Ev3UltrasonicSensor.this.f371a >= Ev3UltrasonicSensor.this.e) {
                            Ev3UltrasonicSensor.this.BelowRange();
                        }
                    } else if (dA > Ev3UltrasonicSensor.this.f) {
                        if (Ev3UltrasonicSensor.this.f377c && Ev3UltrasonicSensor.this.f371a <= Ev3UltrasonicSensor.this.f) {
                            Ev3UltrasonicSensor.this.AboveRange();
                        }
                    } else if (Ev3UltrasonicSensor.this.f376b && (Ev3UltrasonicSensor.this.f371a < Ev3UltrasonicSensor.this.e || Ev3UltrasonicSensor.this.f371a > Ev3UltrasonicSensor.this.f)) {
                        Ev3UltrasonicSensor.this.WithinRange();
                    }
                    Ev3UltrasonicSensor.this.f371a = dA;
                }
                Ev3UltrasonicSensor.this.f372a.postDelayed(this, 50L);
            }
        };
        this.f374a = runnable;
        this.f372a.post(runnable);
        TopOfRange(90);
        BottomOfRange(30);
        BelowRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        UnitAbstract(UltrasonicSensorUnit.Centimeters);
    }

    @SimpleFunction(description = "Returns the current distance in centimeters as a value between 0 and 254, or -1 if the distance can not be read.")
    public double GetDistance() {
        return a("GetDistance");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double a(String str) {
        double inputSI = readInputSI(str, 0, this.sensorPortNumber, 30, this.f373a.toInt().intValue());
        if (inputSI == 255.0d) {
            return -1.0d;
        }
        return inputSI;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The bottom of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int BottomOfRange() {
        return this.e;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "30", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void BottomOfRange(int i) {
        this.e = i;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The top of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int TopOfRange() {
        return this.f;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "90", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.f = i;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the distance goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f375a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        this.f375a = z;
    }

    @SimpleEvent(description = "Called when the detected distance has gone below the range.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the distance goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f376b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        this.f376b = z;
    }

    @SimpleEvent(description = "Called when the detected distance has gone within the range.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the distance goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f377c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        this.f377c = z;
    }

    @SimpleEvent(description = "Called when the detected distance has gone above the range.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "cm", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_EV3_ULTRASONIC_SENSOR_MODE)
    public void Unit(@Options(UltrasonicSensorUnit.class) String str) {
        UltrasonicSensorUnit ultrasonicSensorUnitFromUnderlyingValue = UltrasonicSensorUnit.fromUnderlyingValue(str);
        if (ultrasonicSensorUnitFromUnderlyingValue == null) {
            this.form.dispatchErrorOccurredEvent(this, "Unit", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, str);
        } else {
            a(ultrasonicSensorUnitFromUnderlyingValue);
        }
    }

    public void UnitAbstract(UltrasonicSensorUnit ultrasonicSensorUnit) {
        a(ultrasonicSensorUnit);
    }

    public UltrasonicSensorUnit UnitAbstract() {
        return this.f373a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The distance unit, which can be either \"cm\" or \"inch\".")
    @Options(UltrasonicSensorUnit.class)
    public String Unit() {
        return this.f373a.toUnderlyingValue();
    }

    @SimpleFunction(description = "Measure the distance in centimeters.")
    @Deprecated
    public void SetCmUnit() {
        a(UltrasonicSensorUnit.Centimeters);
    }

    @SimpleFunction(description = "Measure the distance in inches.")
    @Deprecated
    public void SetInchUnit() {
        a(UltrasonicSensorUnit.Inches);
    }

    private void a(UltrasonicSensorUnit ultrasonicSensorUnit) {
        this.f371a = -1.0d;
        this.f373a = ultrasonicSensorUnit;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsEv3Base, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f372a.removeCallbacks(this.f374a);
        super.onDelete();
    }
}
