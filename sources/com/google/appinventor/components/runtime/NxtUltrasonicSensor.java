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
import com.google.appinventor.components.runtime.util.Ev3Constants;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides a high-level interface to an ultrasonic sensor on a LEGO MINDSTORMS NXT robot.", iconName = "images/legoMindstormsNxt.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NxtUltrasonicSensor extends LegoMindstormsNxtSensor implements Deleteable {
    private static final int a = 30;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1357a = "4";
    private static final int b = 90;

    /* renamed from: a, reason: collision with other field name */
    private Handler f1358a;

    /* renamed from: a, reason: collision with other field name */
    private a f1359a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f1360a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1361a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1362b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1363c;
    private int d;

    private enum a {
        UNKNOWN,
        BELOW_RANGE,
        WITHIN_RANGE,
        ABOVE_RANGE
    }

    public NxtUltrasonicSensor(ComponentContainer componentContainer) {
        super(componentContainer, "NxtUltrasonicSensor");
        this.f1358a = new Handler();
        this.f1359a = a.UNKNOWN;
        this.f1360a = new Runnable() { // from class: com.google.appinventor.components.runtime.NxtUltrasonicSensor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                if (NxtUltrasonicSensor.this.bluetooth != null && NxtUltrasonicSensor.this.bluetooth.IsConnected()) {
                    LegoMindstormsNxtSensor.a aVarA = NxtUltrasonicSensor.this.a("");
                    if (aVarA.f656a) {
                        if (((Integer) aVarA.a).intValue() >= NxtUltrasonicSensor.this.c) {
                            if (((Integer) aVarA.a).intValue() > NxtUltrasonicSensor.this.d) {
                                aVar = a.ABOVE_RANGE;
                            } else {
                                aVar = a.WITHIN_RANGE;
                            }
                        } else {
                            aVar = a.BELOW_RANGE;
                        }
                        if (aVar != NxtUltrasonicSensor.this.f1359a) {
                            if (aVar == a.BELOW_RANGE && NxtUltrasonicSensor.this.f1361a) {
                                NxtUltrasonicSensor.this.BelowRange();
                            }
                            if (aVar == a.WITHIN_RANGE && NxtUltrasonicSensor.this.f1362b) {
                                NxtUltrasonicSensor.this.WithinRange();
                            }
                            if (aVar == a.ABOVE_RANGE && NxtUltrasonicSensor.this.f1363c) {
                                NxtUltrasonicSensor.this.AboveRange();
                            }
                        }
                        NxtUltrasonicSensor.this.f1359a = aVar;
                    }
                }
                if (NxtUltrasonicSensor.this.a()) {
                    NxtUltrasonicSensor.this.f1358a.post(NxtUltrasonicSensor.this.f1360a);
                }
            }
        };
        SensorPort(f1357a);
        BottomOfRange(30);
        TopOfRange(90);
        BelowRangeEventEnabled(false);
        WithinRangeEventEnabled(false);
        AboveRangeEventEnabled(false);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    protected void initializeSensor(String str) {
        setInputMode(str, this.port, NxtSensorType.Digital12C9V, NxtSensorMode.Raw);
        m178a(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m178a(String str) {
        lsWrite(str, this.port, new byte[]{2, Ev3Constants.Opcode.JR_FALSE, 2}, 0);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtSensor
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = f1357a, editorType = PropertyTypeConstants.PROPERTY_TYPE_LEGO_NXT_SENSOR_PORT)
    public void SensorPort(String str) {
        setSensorPort(str);
    }

    @SimpleFunction(description = "Returns the current distance in centimeters as a value between 0 and 254, or -1 if the distance can not be read.")
    public int GetDistance() {
        if (!checkBluetooth("GetDistance")) {
            return -1;
        }
        LegoMindstormsNxtSensor.a<Integer> aVarA = a("GetDistance");
        if (aVarA.f656a) {
            return aVarA.a.intValue();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LegoMindstormsNxtSensor.a<Integer> a(String str) {
        int uBYTEValueFromBytes;
        lsWrite(str, this.port, new byte[]{2, Ev3Constants.Opcode.JR_TRUE}, 1);
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            if (lsGetStatus(str, this.port) > 0) {
                byte[] bArrLsRead = lsRead(str, this.port);
                if (bArrLsRead != null && (uBYTEValueFromBytes = getUBYTEValueFromBytes(bArrLsRead, 4)) >= 0 && uBYTEValueFromBytes <= 254) {
                    return new LegoMindstormsNxtSensor.a<>(true, Integer.valueOf(uBYTEValueFromBytes));
                }
            } else {
                i++;
            }
        }
        return new LegoMindstormsNxtSensor.a<>(false, null);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The bottom of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int BottomOfRange() {
        return this.c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "30", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void BottomOfRange(int i) {
        this.c = i;
        this.f1359a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The top of the range used for the BelowRange, WithinRange, and AboveRange events.")
    public int TopOfRange() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "90", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void TopOfRange(int i) {
        this.d = i;
        this.f1359a = a.UNKNOWN;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the BelowRange event should fire when the distance goes below the BottomOfRange.")
    public boolean BelowRangeEventEnabled() {
        return this.f1361a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BelowRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1361a = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1358a.removeCallbacks(this.f1360a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1359a = a.UNKNOWN;
        this.f1358a.post(this.f1360a);
    }

    @SimpleEvent(description = "Distance has gone below the range.")
    public void BelowRange() {
        EventDispatcher.dispatchEvent(this, "BelowRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the WithinRange event should fire when the distance goes between the BottomOfRange and the TopOfRange.")
    public boolean WithinRangeEventEnabled() {
        return this.f1362b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WithinRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1362b = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1358a.removeCallbacks(this.f1360a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1359a = a.UNKNOWN;
        this.f1358a.post(this.f1360a);
    }

    @SimpleEvent(description = "Distance has gone within the range.")
    public void WithinRange() {
        EventDispatcher.dispatchEvent(this, "WithinRange", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the AboveRange event should fire when the distance goes above the TopOfRange.")
    public boolean AboveRangeEventEnabled() {
        return this.f1363c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AboveRangeEventEnabled(boolean z) {
        boolean zA = a();
        this.f1363c = z;
        boolean zA2 = a();
        if (zA && !zA2) {
            this.f1358a.removeCallbacks(this.f1360a);
        }
        if (zA || !zA2) {
            return;
        }
        this.f1359a = a.UNKNOWN;
        this.f1358a.post(this.f1360a);
    }

    @SimpleEvent(description = "Distance has gone above the range.")
    public void AboveRange() {
        EventDispatcher.dispatchEvent(this, "AboveRange", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return this.f1361a || this.f1362b || this.f1363c;
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsNxtBase, com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        this.f1358a.removeCallbacks(this.f1360a);
        super.onDelete();
    }
}
