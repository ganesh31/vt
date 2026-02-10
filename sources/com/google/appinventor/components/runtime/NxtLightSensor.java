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

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a light sensor on a LEGO MINDSTORMS NXT robot.", iconName = "images/legoMindstormsNxt.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NxtLightSensor extends LegoMindstormsNxtSensor implements Deleteable {
    private static final int a = 256;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1335a = "3";
    private static final int b = 767;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1336a;

    /* renamed from: a, reason: collision with other field name */
    private a f1337a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f1338a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1339a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1340b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1341c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1342d;

    private enum a {
        UNKNOWN,
        BELOW_RANGE,
        WITHIN_RANGE,
        ABOVE_RANGE
    }

    public NxtLightSensor(ComponentContainer componentContainer) {
        super(componentContainer, "NxtLightSensor");
        this.f1336a = new Handler();
        this.f1337a = a.UNKNOWN;
        this.f1338a = new Runnable() { // from class: com.google.appinventor.components.runtime.NxtLightSensor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                if (NxtLightSensor.this.bluetooth != null && NxtLightSensor.this.bluetooth.IsConnected()) {
                    LegoMindstormsNxtSensor.a aVarA = NxtLightSensor.this.a("");
                    if (aVarA.f656a) {
                        if (((Integer) aVarA.a).intValue() >= NxtLightSensor.this.c) {
                            if (((Integer) aVarA.a).intValue() > NxtLightSensor.this.d) {
                                aVar = a.ABOVE_RANGE;
                            } else {
                                aVar = a.WITHIN_RANGE;
                            }
                        } else {
                            aVar = a.BELOW_RANGE;
                        }
                        if (aVar != NxtLightSensor.this.f1337a) {
                            if (aVar == a.BELOW_RANGE && NxtLightSensor.this.f1339a) {
                                NxtLightSensor.this.BelowRange();
                            }
                            if (aVar == a.WITHIN_RANGE && NxtLightSensor.this.f1340b) {
                                NxtLightSensor.this.WithinRange();
                            }
                            if (aVar == a.ABOVE_RANGE && NxtLightSensor.this.f1341c) {
                                NxtLightSensor.this.AboveRange();
                            }
                        }
                        NxtLightSensor.this.f1337a = aVar;
                    }
                }
                if (NxtLightSensor.this.a()) {
                    NxtLightSensor.this.f1336a.post(NxtLightSensor.this.f1338a);
                }
            }
        };
        SensorPort("3");
        BottomOfRange(256);
        TopOfRange(b);
        BelowRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
        GenerateLight(false);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    protected void initializeSensor(String str) {
        setInputMode(str, this.port, this.f1342d ? NxtSensorType.LightOn : NxtSensorType.LightOff, NxtSensorMode.Percentage);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "3", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_SENSOR_PORT)
    public void SensorPort(String str) {
        setSensorPort(str);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the light sensor should generate light.")
    public boolean GenerateLight() {
        return this.f1342d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void GenerateLight(boolean z) {
        this.f1342d = z;
        if (this.bluetooth == null || !this.bluetooth.IsConnected()) {
            return;
        }
        initializeSensor("GenerateLight");
    }

    @SimpleFunction(description = "Returns the current light level as a value between 0 and 1023, or -1 if the light level can not be read.")
    public int GetLightLevel() {
        if (!checkBluetooth("GetLightLevel")) {
            return -1;
        }
        LegoMindstormsNxtSensor.a<Integer> aVarA = a("GetLightLevel");
        if (aVarA.f656a) {
            return aVarA.a.intValue();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LegoMindstormsNxtSensor.a<Integer> a(String str) {
        byte[] inputValues = getInputValues(str, this.port);
        if (inputValues != null && getBooleanValueFromBytes(inputValues, 4)) {
            return new LegoMindstormsNxtSensor.a<>(true, Integer.valueOf(getUWORDValueFromBytes(inputValues, 10)));
        }
        return new LegoMindstormsNxtSensor.a<>(false, null);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The bottom of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int BottomOfRange() {
        return this.c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "256", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void BottomOfRange(int i) {
        this.c = i;
        this.f1337a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The top of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int TopOfRange() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "767", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.d = i;
        this.f1337a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the light level goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f1339a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1339a = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1336a.removeCallbacks(this.f1338a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1337a = a.UNKNOWN;
        this.f1336a.post(this.f1338a);
    }

    @SimpleEvent(description = "Light level has gone below the range.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the light level goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f1340b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1340b = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1336a.removeCallbacks(this.f1338a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1337a = a.UNKNOWN;
        this.f1336a.post(this.f1338a);
    }

    @SimpleEvent(description = "Light level has gone within the range.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the light level goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f1341c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1341c = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1336a.removeCallbacks(this.f1338a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1337a = a.UNKNOWN;
        this.f1336a.post(this.f1338a);
    }

    @SimpleEvent(description = "Light level has gone above the range.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return this.f1339a || this.f1340b || this.f1341c;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtBase, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f1336a.removeCallbacks(this.f1338a);
        super.onDelete();
    }
}
