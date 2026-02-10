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
import com.google.appinventor.components.runtime.util.ErrorMessages;
import java.util.HashMap;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a color sensor on a LEGO MINDSTORMS NXT robot.", iconName = "images/legoMindstormsNxt.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NxtColorSensor extends LegoMindstormsNxtSensor implements Deleteable {
    private static final int a = 256;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1320a = "3";

    /* renamed from: a, reason: collision with other field name */
    private static final java.util.Map<Integer, NxtSensorType> f1321a;
    private static final int b = 767;

    /* renamed from: b, reason: collision with other field name */
    private static final java.util.Map<Integer, Integer> f1322b;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1323a;

    /* renamed from: a, reason: collision with other field name */
    private a f1324a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f1325a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1326a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1327b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1328c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1329d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f1330e;
    private int f;

    private enum a {
        UNKNOWN,
        BELOW_RANGE,
        WITHIN_RANGE,
        ABOVE_RANGE
    }

    static {
        HashMap map = new HashMap();
        f1321a = map;
        map.put(-65536, NxtSensorType.ColorRed);
        java.util.Map<Integer, NxtSensorType> map2 = f1321a;
        Integer numValueOf = Integer.valueOf(Component.COLOR_GREEN);
        map2.put(numValueOf, NxtSensorType.ColorGreen);
        java.util.Map<Integer, NxtSensorType> map3 = f1321a;
        Integer numValueOf2 = Integer.valueOf(Component.COLOR_BLUE);
        map3.put(numValueOf2, NxtSensorType.ColorBlue);
        f1321a.put(16777215, NxtSensorType.ColorNone);
        HashMap map4 = new HashMap();
        f1322b = map4;
        map4.put(1, -16777216);
        f1322b.put(2, numValueOf2);
        f1322b.put(3, numValueOf);
        f1322b.put(4, -256);
        f1322b.put(5, -65536);
        f1322b.put(6, -1);
    }

    public NxtColorSensor(ComponentContainer componentContainer) {
        super(componentContainer, "NxtColorSensor");
        this.f1323a = new Handler();
        this.f1324a = a.UNKNOWN;
        this.c = 16777215;
        this.f1325a = new Runnable() { // from class: com.google.appinventor.components.runtime.NxtColorSensor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                if (NxtColorSensor.this.bluetooth != null && NxtColorSensor.this.bluetooth.IsConnected()) {
                    if (NxtColorSensor.this.f1326a) {
                        LegoMindstormsNxtSensor.a aVarA = NxtColorSensor.this.a("");
                        if (aVarA.f656a) {
                            int iIntValue = ((Integer) aVarA.a).intValue();
                            if (iIntValue != NxtColorSensor.this.c) {
                                NxtColorSensor.this.ColorChanged(iIntValue);
                            }
                            NxtColorSensor.this.c = iIntValue;
                        }
                    } else {
                        LegoMindstormsNxtSensor.a aVarB = NxtColorSensor.this.b("");
                        if (aVarB.f656a) {
                            if (((Integer) aVarB.a).intValue() >= NxtColorSensor.this.d) {
                                if (((Integer) aVarB.a).intValue() > NxtColorSensor.this.e) {
                                    aVar = a.ABOVE_RANGE;
                                } else {
                                    aVar = a.WITHIN_RANGE;
                                }
                            } else {
                                aVar = a.BELOW_RANGE;
                            }
                            if (aVar != NxtColorSensor.this.f1324a) {
                                if (aVar == a.BELOW_RANGE && NxtColorSensor.this.f1328c) {
                                    NxtColorSensor.this.BelowRange();
                                }
                                if (aVar == a.WITHIN_RANGE && NxtColorSensor.this.f1329d) {
                                    NxtColorSensor.this.WithinRange();
                                }
                                if (aVar == a.ABOVE_RANGE && NxtColorSensor.this.f1330e) {
                                    NxtColorSensor.this.AboveRange();
                                }
                            }
                            NxtColorSensor.this.f1324a = aVar;
                        }
                    }
                }
                if (NxtColorSensor.this.a()) {
                    NxtColorSensor.this.f1323a.post(NxtColorSensor.this.f1325a);
                }
            }
        };
        SensorPort("3");
        DetectColor(true);
        ColorChangedEventEnabled(false);
        BottomOfRange(256);
        TopOfRange(b);
        BelowRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
        GenerateColor(16777215);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    protected void initializeSensor(String str) {
        setInputMode(str, this.port, this.f1326a ? NxtSensorType.ColorFull : f1321a.get(Integer.valueOf(this.f)), NxtSensorMode.Raw);
        resetInputScaledValue(str, this.port);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "3", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_SENSOR_PORT)
    public void SensorPort(String str) {
        setSensorPort(str);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the sensor should detect color or light. True indicates that the sensor should detect color; False indicates that the sensor should detect light. If the DetectColor property is set to True, the BelowRange, WithinRange, and AboveRange events will not occur and the sensor will not generate color. If the DetectColor property is set to False, the ColorChanged event will not occur.")
    public boolean DetectColor() {
        return this.f1326a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void DetectColor(boolean z) {
        boolean zA = a();
        this.f1326a = z;
        if (this.bluetooth != null && this.bluetooth.IsConnected()) {
            initializeSensor("DetectColor");
        }
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1323a.removeCallbacks(this.f1325a);
        }
        this.c = 16777215;
        this.f1324a = a.UNKNOWN;
        if (zA || !zA2) {
            return;
        }
        this.f1323a.post(this.f1325a);
    }

    @SimpleFunction(description = "Returns the current detected color, or the color None if the color can not be read or if the DetectColor property is set to False.")
    public int GetColor() {
        if (!checkBluetooth("GetColor")) {
            return 16777215;
        }
        if (!this.f1326a) {
            this.form.dispatchErrorOccurredEvent(this, "GetColor", ErrorMessages.ERROR_NXT_CANNOT_DETECT_COLOR, new Object[0]);
            return 16777215;
        }
        LegoMindstormsNxtSensor.a<Integer> aVarA = a("GetColor");
        if (aVarA.f656a) {
            return aVarA.a.intValue();
        }
        return 16777215;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LegoMindstormsNxtSensor.a<Integer> a(String str) {
        byte[] inputValues = getInputValues(str, this.port);
        if (inputValues != null && getBooleanValueFromBytes(inputValues, 4)) {
            int sWORDValueFromBytes = getSWORDValueFromBytes(inputValues, 12);
            if (f1322b.containsKey(Integer.valueOf(sWORDValueFromBytes))) {
                return new LegoMindstormsNxtSensor.a<>(true, Integer.valueOf(f1322b.get(Integer.valueOf(sWORDValueFromBytes)).intValue()));
            }
        }
        return new LegoMindstormsNxtSensor.a<>(false, null);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the ColorChanged event should fire when the DetectColor property is set to True and the detected color changes.")
    public boolean ColorChangedEventEnabled() {
        return this.f1327b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ColorChangedEventEnabled(boolean z) {
        boolean zA = a();
        this.f1327b = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1323a.removeCallbacks(this.f1325a);
        }
        if (zA || !zA2) {
            return;
        }
        this.c = 16777215;
        this.f1323a.post(this.f1325a);
    }

    @SimpleEvent(description = "Detected color has changed. The ColorChanged event will not occur if the DetectColor property is set to False or if the ColorChangedEventEnabled property is set to False.")
    public void ColorChanged(int i) {
        EventDispatcher.dispatchEvent(this, "ColorChanged", Integer.valueOf(i));
    }

    @SimpleFunction(description = "Returns the current light level as a value between 0 and 1023, or -1 if the light level can not be read or if the DetectColor property is set to True.")
    public int GetLightLevel() {
        if (!checkBluetooth("GetLightLevel")) {
            return -1;
        }
        if (this.f1326a) {
            this.form.dispatchErrorOccurredEvent(this, "GetLightLevel", ErrorMessages.ERROR_NXT_CANNOT_DETECT_LIGHT, new Object[0]);
            return -1;
        }
        LegoMindstormsNxtSensor.a<Integer> aVarB = b("GetLightLevel");
        if (aVarB.f656a) {
            return aVarB.a.intValue();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LegoMindstormsNxtSensor.a<Integer> b(String str) {
        byte[] inputValues = getInputValues(str, this.port);
        if (inputValues != null && getBooleanValueFromBytes(inputValues, 4)) {
            return new LegoMindstormsNxtSensor.a<>(true, Integer.valueOf(getUWORDValueFromBytes(inputValues, 10)));
        }
        return new LegoMindstormsNxtSensor.a<>(false, null);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The bottom of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int BottomOfRange() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "256", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void BottomOfRange(int i) {
        this.d = i;
        this.f1324a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The top of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int TopOfRange() {
        return this.e;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "767", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.e = i;
        this.f1324a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the DetectColor property is set to False and the light level goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f1328c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1328c = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1323a.removeCallbacks(this.f1325a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1324a = a.UNKNOWN;
        this.f1323a.post(this.f1325a);
    }

    @SimpleEvent(description = "Light level has gone below the range. The BelowRange event will not occur if the DetectColor property is set to True or if the BelowRangeEventEnabled property is set to False.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the DetectColor property is set to False and the light level goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f1329d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1329d = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1323a.removeCallbacks(this.f1325a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1324a = a.UNKNOWN;
        this.f1323a.post(this.f1325a);
    }

    @SimpleEvent(description = "Light level has gone within the range. The WithinRange event will not occur if the DetectColor property is set to True or if the WithinRangeEventEnabled property is set to False.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the DetectColor property is set to False and the light level goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f1330e;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1330e = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1323a.removeCallbacks(this.f1325a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1324a = a.UNKNOWN;
        this.f1323a.post(this.f1325a);
    }

    @SimpleEvent(description = "Light level has gone above the range. The AboveRange event will not occur if the DetectColor property is set to True or if the AboveRangeEventEnabled property is set to False.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The color that should generated by the sensor. Only None, Red, Green, or Blue are valid values. The sensor will not generate color when the DetectColor property is set to True.")
    public int GenerateColor() {
        return this.f;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_GENERATED_COLOR)
    public void GenerateColor(int i) {
        if (f1321a.containsKey(Integer.valueOf(i))) {
            this.f = i;
            if (this.bluetooth == null || !this.bluetooth.IsConnected()) {
                return;
            }
            initializeSensor("GenerateColor");
            return;
        }
        this.form.dispatchErrorOccurredEvent(this, "GenerateColor", ErrorMessages.ERROR_NXT_INVALID_GENERATE_COLOR, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        if (this.f1326a) {
            return this.f1327b;
        }
        return this.f1328c || this.f1329d || this.f1330e;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtBase, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f1323a.removeCallbacks(this.f1325a);
        super.onDelete();
    }
}
