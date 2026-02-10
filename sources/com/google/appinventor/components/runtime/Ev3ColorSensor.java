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
import com.google.appinventor.components.common.ColorSensorMode;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a color sensor on a LEGO MINDSTORMS EV3 robot.", iconName = "images/legoMindstormsEv3.png", nonVisible = true, version = 2)
@SimpleObject
/* loaded from: classes.dex */
public class Ev3ColorSensor extends LegoMindstormsEv3Sensor implements Deleteable {
    private static final int a = 29;
    private static final int b = 30;
    private static final int c = 60;
    private static final int d = 50;

    /* renamed from: a, reason: collision with other field name */
    private Handler f345a;

    /* renamed from: a, reason: collision with other field name */
    private ColorSensorMode f346a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f347a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f348a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f349b;

    /* renamed from: c, reason: collision with other field name */
    private boolean f350c;

    /* renamed from: d, reason: collision with other field name */
    private boolean f351d;
    private int e;
    private int f;
    private int g;
    private int h;

    public Ev3ColorSensor(ComponentContainer componentContainer) {
        super(componentContainer, "Ev3ColorSensor");
        this.f346a = ColorSensorMode.Reflected;
        this.g = -1;
        this.h = 0;
        this.f345a = new Handler();
        Runnable runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Ev3ColorSensor.1
            @Override // java.lang.Runnable
            public void run() {
                if (Ev3ColorSensor.this.bluetooth != null && Ev3ColorSensor.this.bluetooth.IsConnected()) {
                    if (Ev3ColorSensor.this.f346a == ColorSensorMode.Color) {
                        int iA = Ev3ColorSensor.this.a("");
                        if (Ev3ColorSensor.this.g < 0) {
                            Ev3ColorSensor.this.g = iA;
                            Ev3ColorSensor.this.f345a.postDelayed(this, 50L);
                            return;
                        } else {
                            if (iA != Ev3ColorSensor.this.g && Ev3ColorSensor.this.f351d) {
                                Ev3ColorSensor ev3ColorSensor = Ev3ColorSensor.this;
                                ev3ColorSensor.ColorChanged(iA, ev3ColorSensor.a(iA));
                            }
                            Ev3ColorSensor.this.g = iA;
                        }
                    } else {
                        int iA2 = Ev3ColorSensor.this.a("");
                        if (Ev3ColorSensor.this.h < 0) {
                            Ev3ColorSensor.this.h = iA2;
                            Ev3ColorSensor.this.f345a.postDelayed(this, 50L);
                            return;
                        }
                        if (iA2 < Ev3ColorSensor.this.e) {
                            if (Ev3ColorSensor.this.f348a && Ev3ColorSensor.this.h >= Ev3ColorSensor.this.e) {
                                Ev3ColorSensor.this.BelowRange();
                            }
                        } else if (iA2 > Ev3ColorSensor.this.f) {
                            if (Ev3ColorSensor.this.f350c && Ev3ColorSensor.this.h <= Ev3ColorSensor.this.f) {
                                Ev3ColorSensor.this.AboveRange();
                            }
                        } else if (Ev3ColorSensor.this.f349b && (Ev3ColorSensor.this.h < Ev3ColorSensor.this.e || Ev3ColorSensor.this.h > Ev3ColorSensor.this.f)) {
                            Ev3ColorSensor.this.WithinRange();
                        }
                        Ev3ColorSensor.this.h = iA2;
                    }
                }
                Ev3ColorSensor.this.f345a.postDelayed(this, 50L);
            }
        };
        this.f347a = runnable;
        this.f345a.post(runnable);
        TopOfRange(60);
        BottomOfRange(30);
        BelowRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        ColorChangedEventEnabled(false);
        ModeAbstract(ColorSensorMode.Reflected);
    }

    @SimpleFunction(description = "It returns the light level in percentage, or -1 when the light level cannot be read.")
    public int GetLightLevel() {
        if (this.f346a == ColorSensorMode.Color) {
            return -1;
        }
        return a("GetLightLevel");
    }

    @SimpleFunction(description = "It returns the color code from 0 to 7 corresponding to no color, black, blue, green, yellow, red, white and brown.")
    public int GetColorCode() {
        if (this.f346a != ColorSensorMode.Color) {
            return 0;
        }
        return a("GetColorCode");
    }

    @SimpleFunction(description = "Return the color name in one of \"No Color\", \"Black\", \"Blue\", \"Green\", \"Yellow\", \"Red\", \"White\", \"Brown\".")
    public String GetColorName() {
        return this.f346a != ColorSensorMode.Color ? "No Color" : a(a("GetColorName"));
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
    @DesignerProperty(defaultValue = "60", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.f = i;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the light level goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f348a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        this.f348a = z;
    }

    @SimpleEvent(description = "Light level has gone below the range.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the light level goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f349b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        this.f349b = z;
    }

    @SimpleEvent(description = "Light level has gone within the range.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the light level goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f350c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        this.f350c = z;
    }

    @SimpleEvent(description = "Light level has gone above the range.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the ColorChanged event should fire when the Mode property is set to \"color\" and the detected color changes.")
    public boolean ColorChangedEventEnabled() {
        return this.f351d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ColorChangedEventEnabled(boolean z) {
        this.f351d = z;
    }

    @SimpleEvent(description = "Called when the detected color has changed. The ColorChanged event will occur if the Mode property is set to \"color\" and the ColorChangedEventEnabled property is set to True.")
    public void ColorChanged(int i, String str) {
        EventDispatcher.dispatchEvent(this, "ColorChanged", Integer.valueOf(i), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str) {
        int inputPercentage = readInputPercentage(str, 0, this.sensorPortNumber, 29, this.f346a.toInt().intValue());
        if (this.f346a != ColorSensorMode.Color) {
            return inputPercentage;
        }
        if (inputPercentage == 12) {
            return 1;
        }
        if (inputPercentage == 25) {
            return 2;
        }
        if (inputPercentage == 37) {
            return 3;
        }
        if (inputPercentage == 50) {
            return 4;
        }
        if (inputPercentage == 62) {
            return 5;
        }
        if (inputPercentage != 75) {
            return inputPercentage != 87 ? 0 : 7;
        }
        return 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i) {
        if (this.f346a != ColorSensorMode.Color) {
            return "No Color";
        }
        switch (i) {
        }
        return "No Color";
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "reflected", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_EV3_COLOR_SENSOR_MODE)
    public void Mode(@Options(ColorSensorMode.class) String str) {
        ColorSensorMode colorSensorModeFromUnderlyingValue = ColorSensorMode.fromUnderlyingValue(str);
        if (colorSensorModeFromUnderlyingValue == null) {
            this.form.dispatchErrorOccurredEvent(this, "Mode", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, str);
        } else {
            a(colorSensorModeFromUnderlyingValue);
        }
    }

    public void ModeAbstract(ColorSensorMode colorSensorMode) {
        a(colorSensorMode);
    }

    public ColorSensorMode ModeAbstract() {
        return this.f346a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Get the current sensor mode.")
    @Options(ColorSensorMode.class)
    public String Mode() {
        return this.f346a.toUnderlyingValue();
    }

    @SimpleFunction(description = "Enter the color detection mode.")
    @Deprecated
    public void SetColorMode() {
        a(ColorSensorMode.Color);
    }

    @SimpleFunction(description = "Make the sensor read the light level with reflected light.")
    @Deprecated
    public void SetReflectedMode() {
        a(ColorSensorMode.Reflected);
    }

    @SimpleFunction(description = "Make the sensor read the light level without reflected light.")
    @Deprecated
    public void SetAmbientMode() {
        a(ColorSensorMode.Ambient);
    }

    private void a(ColorSensorMode colorSensorMode) {
        this.g = -1;
        this.h = -1;
        this.f346a = colorSensorMode;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsEv3Base, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f345a.removeCallbacks(this.f347a);
        super.onDelete();
    }
}
