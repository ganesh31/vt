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

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to a sound sensor on a LEGO MINDSTORMS NXT robot.", iconName = "images/legoMindstormsNxt.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NxtSoundSensor extends LegoMindstormsNxtSensor implements Deleteable {
    private static final int a = 256;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1344a = "2";
    private static final int b = 767;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1345a;

    /* renamed from: a, reason: collision with other field name */
    private a f1346a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f1347a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1348a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1349b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1350c;
    private int d;

    private enum a {
        UNKNOWN,
        BELOW_RANGE,
        WITHIN_RANGE,
        ABOVE_RANGE
    }

    public NxtSoundSensor(ComponentContainer componentContainer) {
        super(componentContainer, "NxtSoundSensor");
        this.f1345a = new Handler();
        this.f1346a = a.UNKNOWN;
        this.f1347a = new Runnable() { // from class: com.google.appinventor.components.runtime.NxtSoundSensor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                if (NxtSoundSensor.this.bluetooth != null && NxtSoundSensor.this.bluetooth.IsConnected()) {
                    LegoMindstormsNxtSensor.a aVarA = NxtSoundSensor.this.a("");
                    if (aVarA.f656a) {
                        if (((Integer) aVarA.a).intValue() >= NxtSoundSensor.this.c) {
                            if (((Integer) aVarA.a).intValue() > NxtSoundSensor.this.d) {
                                aVar = a.ABOVE_RANGE;
                            } else {
                                aVar = a.WITHIN_RANGE;
                            }
                        } else {
                            aVar = a.BELOW_RANGE;
                        }
                        if (aVar != NxtSoundSensor.this.f1346a) {
                            if (aVar == a.BELOW_RANGE && NxtSoundSensor.this.f1348a) {
                                NxtSoundSensor.this.BelowRange();
                            }
                            if (aVar == a.WITHIN_RANGE && NxtSoundSensor.this.f1349b) {
                                NxtSoundSensor.this.WithinRange();
                            }
                            if (aVar == a.ABOVE_RANGE && NxtSoundSensor.this.f1350c) {
                                NxtSoundSensor.this.AboveRange();
                            }
                        }
                        NxtSoundSensor.this.f1346a = aVar;
                    }
                }
                if (NxtSoundSensor.this.a()) {
                    NxtSoundSensor.this.f1345a.post(NxtSoundSensor.this.f1347a);
                }
            }
        };
        SensorPort("2");
        BottomOfRange(256);
        TopOfRange(b);
        BelowRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    protected void initializeSensor(String str) {
        setInputMode(str, this.port, NxtSensorType.SoundDB, NxtSensorMode.Raw);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "2", editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_SENSOR_PORT)
    public void SensorPort(String str) {
        setSensorPort(str);
    }

    @SimpleFunction(description = "Returns the current sound level as a value between 0 and 1023, or -1 if the sound level can not be read.")
    public int GetSoundLevel() {
        if (!checkBluetooth("GetSoundLevel")) {
            return -1;
        }
        LegoMindstormsNxtSensor.a<Integer> aVarA = a("GetSoundLevel");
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
        this.f1346a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The top of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int TopOfRange() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "767", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.d = i;
        this.f1346a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the sound level goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f1348a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1348a = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1345a.removeCallbacks(this.f1347a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1346a = a.UNKNOWN;
        this.f1345a.post(this.f1347a);
    }

    @SimpleEvent(description = "Sound level has gone below the range.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the sound level goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f1349b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1349b = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1345a.removeCallbacks(this.f1347a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1346a = a.UNKNOWN;
        this.f1345a.post(this.f1347a);
    }

    @SimpleEvent(description = "Sound level has gone within the range.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the sound level goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f1350c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1350c = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1345a.removeCallbacks(this.f1347a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1346a = a.UNKNOWN;
        this.f1345a.post(this.f1347a);
    }

    @SimpleEvent(description = "Sound level has gone above the range.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return this.f1348a || this.f1349b || this.f1350c;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtBase, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f1345a.removeCallbacks(this.f1347a);
        super.onDelete();
    }
}
