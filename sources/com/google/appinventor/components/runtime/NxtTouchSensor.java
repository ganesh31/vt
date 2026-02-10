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
import com.google.appinventor.components.common.NxtSensorMode;
import com.google.appinventor.components.common.NxtSensorType;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.LegoMindstormsNxtSensor;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a touch sensor on a LEGO MINDSTORMS NXT robot.", iconName = "images/legoMindstormsNxt.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NxtTouchSensor extends LegoMindstormsNxtSensor implements Deleteable {
    private static final String a = "1";

    /* renamed from: a, reason: collision with other field name */
    private Handler f1352a;

    /* renamed from: a, reason: collision with other field name */
    private a f1353a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f1354a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1355a;
    private boolean b;

    private enum a {
        UNKNOWN,
        PRESSED,
        RELEASED
    }

    public NxtTouchSensor(ComponentContainer componentContainer) {
        super(componentContainer, "NxtTouchSensor");
        this.f1352a = new Handler();
        this.f1353a = a.UNKNOWN;
        this.f1354a = new Runnable() { // from class: com.google.appinventor.components.runtime.NxtTouchSensor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (NxtTouchSensor.this.bluetooth != null && NxtTouchSensor.this.bluetooth.IsConnected()) {
                    LegoMindstormsNxtSensor.a aVarA = NxtTouchSensor.this.a("");
                    if (aVarA.f656a) {
                        a aVar = ((Boolean) aVarA.a).booleanValue() ? a.PRESSED : a.RELEASED;
                        if (aVar != NxtTouchSensor.this.f1353a) {
                            if (aVar == a.PRESSED && NxtTouchSensor.this.f1355a) {
                                NxtTouchSensor.this.Pressed();
                            }
                            if (aVar == a.RELEASED && NxtTouchSensor.this.b) {
                                NxtTouchSensor.this.Released();
                            }
                        }
                        NxtTouchSensor.this.f1353a = aVar;
                    }
                }
                if (NxtTouchSensor.this.a()) {
                    NxtTouchSensor.this.f1352a.post(NxtTouchSensor.this.f1354a);
                }
            }
        };
        SensorPort("1");
        PressedEventEnabled(false);
        ReleasedEventEnabled(false);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    protected void initializeSensor(String str) {
        setInputMode(str, this.port, NxtSensorType.Touch, NxtSensorMode.Boolean);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "1", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_SENSOR_PORT)
    public void SensorPort(String str) {
        setSensorPort(str);
    }

    @SimpleFunction(description = "Returns true if the touch sensor is pressed.")
    public boolean IsPressed() {
        if (!checkBluetooth("IsPressed")) {
            return false;
        }
        LegoMindstormsNxtSensor.a<Boolean> aVarA = a("IsPressed");
        if (aVarA.f656a) {
            return aVarA.a.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LegoMindstormsNxtSensor.a<Boolean> a(String str) {
        byte[] inputValues = getInputValues(str, this.port);
        if (inputValues != null && getBooleanValueFromBytes(inputValues, 4)) {
            return new LegoMindstormsNxtSensor.a<>(true, Boolean.valueOf(getSWORDValueFromBytes(inputValues, 12) != 0));
        }
        return new LegoMindstormsNxtSensor.a<>(false, null);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the Pressed event should fire when the touch sensor is pressed.")
    public boolean PressedEventEnabled() {
        return this.f1355a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void PressedEventEnabled(boolean z) {
        boolean zA = a();
        this.f1355a = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1352a.removeCallbacks(this.f1354a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1353a = a.UNKNOWN;
        this.f1352a.post(this.f1354a);
    }

    @SimpleEvent(description = "Touch sensor has been pressed.")
    public void Pressed() {
        EventDispatcher.dispatchEvent(this, "Pressed", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the Released event should fire when the touch sensor is released.")
    public boolean ReleasedEventEnabled() {
        return this.b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ReleasedEventEnabled(boolean z) {
        boolean zA = a();
        this.b = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1352a.removeCallbacks(this.f1354a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1353a = a.UNKNOWN;
        this.f1352a.post(this.f1354a);
    }

    @SimpleEvent(description = "Touch sensor has been released.")
    public void Released() {
        EventDispatcher.dispatchEvent(this, "Released", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return this.f1355a || this.b;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtBase, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f1352a.removeCallbacks(this.f1354a);
        super.onDelete();
    }
}
