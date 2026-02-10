package com.google.appinventor.components.runtime;

import android.os.Handler;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a touch sensor on a LEGO MINDSTORMS EV3 robot.", iconName = "images/legoMindstormsEv3.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class Ev3TouchSensor extends LegoMindstormsEv3Sensor implements Deleteable {
    private static final int a = 50;

    /* renamed from: a, reason: collision with other field name */
    private static final String f365a = "touch";
    private static final int b = 16;
    private static final int c = 0;
    private static final int d = 50;

    /* renamed from: a, reason: collision with other field name */
    private Handler f366a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f367a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f368a;

    /* renamed from: b, reason: collision with other field name */
    private String f369b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f370b;
    private int e;
    private int f;

    public Ev3TouchSensor(ComponentContainer componentContainer) {
        super(componentContainer, "Ev3TouchSensor");
        this.f369b = f365a;
        this.e = 0;
        this.f = -1;
        this.f366a = new Handler();
        Runnable runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Ev3TouchSensor.1
            @Override // java.lang.Runnable
            public void run() {
                if (Ev3TouchSensor.this.bluetooth != null && Ev3TouchSensor.this.bluetooth.IsConnected()) {
                    int iA = Ev3TouchSensor.this.a("");
                    if (Ev3TouchSensor.this.f < 0) {
                        Ev3TouchSensor.this.f = iA;
                        Ev3TouchSensor.this.f366a.postDelayed(this, 50L);
                        return;
                    }
                    if (Ev3TouchSensor.this.f < 50) {
                        if (Ev3TouchSensor.this.f370b && iA >= 50) {
                            Ev3TouchSensor.this.Pressed();
                        }
                    } else if (Ev3TouchSensor.this.f368a && iA < 50) {
                        Ev3TouchSensor.this.Released();
                    }
                    Ev3TouchSensor.this.f = iA;
                }
                Ev3TouchSensor.this.f366a.postDelayed(this, 50L);
            }
        };
        this.f367a = runnable;
        this.f366a.post(runnable);
        PressedEventEnabled(false);
        ReleasedEventEnabled(false);
    }

    @SimpleFunction(description = "Returns true if the touch sensor is pressed.")
    public boolean IsPressed() {
        return a("IsPressed") >= 50;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void PressedEventEnabled(boolean z) {
        this.f368a = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the Released event should fire when the touch sensor is pressed.")
    public boolean PressedEventEnabled() {
        return this.f368a;
    }

    @SimpleEvent(description = "Called when the touch sensor is pressed.")
    public void Pressed() {
        EventDispatcher.dispatchEvent(this, "Pressed", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the Released event should fire when the touch sensor is released.")
    public boolean ReleasedEventEnabled() {
        return this.f370b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ReleasedEventEnabled(boolean z) {
        this.f370b = z;
    }

    @SimpleEvent(description = "Called when the touch sensor is pressed.")
    public void Released() {
        EventDispatcher.dispatchEvent(this, "Released", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str) {
        return readInputPercentage(str, 0, this.sensorPortNumber, 16, this.e);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsEv3Base, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f366a.removeCallbacks(this.f367a);
        super.onDelete();
    }
}
