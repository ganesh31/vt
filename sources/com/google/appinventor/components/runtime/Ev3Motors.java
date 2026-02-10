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
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3BinaryParser;
import com.google.appinventor.components.runtime.util.Ev3Constants;

@DesignerComponent(category = ComponentCategory.LEGOMINDSTORMS, description = "A component that provides both high- and low-level interfaces to a LEGO MINDSTORMS EV3 robot, with functions that can control the motors.", iconName = "images/legoMindstormsEv3.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class Ev3Motors extends LegoMindstormsEv3Base {
    private static final double a = 4.32d;

    /* renamed from: a, reason: collision with other field name */
    private static final int f357a = 50;

    /* renamed from: a, reason: collision with other field name */
    private static final String f358a = "ABC";

    /* renamed from: a, reason: collision with other field name */
    private Handler f359a;

    /* renamed from: a, reason: collision with other field name */
    private final Runnable f360a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f361a;
    private double b;

    /* renamed from: b, reason: collision with other field name */
    private int f362b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f363b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f364c;
    private boolean d;
    private boolean e;

    private int a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    private boolean a(int i) {
        return i != 0 && (i & (((i + (-1)) ^ i) ^ (-1))) == 0;
    }

    public Ev3Motors(ComponentContainer componentContainer) {
        super(componentContainer, "Ev3Motors");
        this.f362b = 1;
        this.b = a;
        this.f361a = false;
        this.f363b = true;
        this.f364c = true;
        this.d = false;
        this.c = 0;
        this.e = false;
        this.f359a = new Handler();
        Runnable runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Ev3Motors.1
            @Override // java.lang.Runnable
            public void run() {
                if (Ev3Motors.this.bluetooth != null && Ev3Motors.this.bluetooth.IsConnected()) {
                    Ev3Motors ev3Motors = Ev3Motors.this;
                    int iA = ev3Motors.a("", 0, ev3Motors.f362b);
                    if (!Ev3Motors.this.e) {
                        if (iA != Ev3Motors.this.c && Ev3Motors.this.d) {
                            Ev3Motors.this.TachoCountChanged(iA);
                        }
                    } else {
                        Ev3Motors.this.e = false;
                    }
                    Ev3Motors.this.c = iA;
                }
                Ev3Motors.this.f359a.postDelayed(this, 50L);
            }
        };
        this.f360a = runnable;
        this.f359a.post(runnable);
        MotorPorts(f358a);
        StopBeforeDisconnect(true);
        EnableSpeedRegulation(true);
        ReverseDirection(false);
        WheelDiameter(a);
        TachoCountChangedEventEnabled(false);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The motor ports that the motors are connected to. The ports are specified by a sequence of port letters.", userVisible = false)
    public String MotorPorts() {
        return bitFieldToMotorPortLetters(this.f362b);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = f358a, editorType = "string")
    public void MotorPorts(String str) {
        try {
            this.f362b = motorPortLettersToBitField(str);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "MotorPorts", ErrorMessages.ERROR_EV3_ILLEGAL_MOTOR_PORT, str);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "4.32", editorType = "float")
    public void WheelDiameter(double d) {
        this.b = d;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The diameter of the wheels attached on the motors in centimeters.", userVisible = false)
    public double WheelDiameter() {
        return this.b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ReverseDirection(boolean z) {
        try {
            a("ReverseDirection", 0, this.f362b, z ? -1 : 1);
            this.f361a = z;
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "ReverseDirection", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "ReverseDirection");
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "It specifies if the direction of the motors is reversed.")
    public boolean ReverseDirection() {
        return this.f361a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void EnableSpeedRegulation(boolean z) {
        this.f363b = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The robot adjusts the power to maintain the speed if speed regulation is enabled.")
    public boolean EnableSpeedRegulation() {
        return this.f363b;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether to stop the motor before disconnecting.")
    public boolean StopBeforeDisconnect() {
        return this.f364c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void StopBeforeDisconnect(boolean z) {
        this.f364c = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether the TachoCountChanged event should fire when the angle is changed.")
    public boolean TachoCountChangedEventEnabled() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void TachoCountChangedEventEnabled(boolean z) {
        this.d = z;
    }

    @SimpleFunction(description = "Start to rotate the motors.")
    public void RotateIndefinitely(int i) {
        try {
            if (this.f363b) {
                c("RotateIndefinitely", 0, this.f362b, i);
            } else {
                b("RotateIndefinitely", 0, this.f362b, i);
            }
            b("RotateIndefinitely", 0, this.f362b);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateIndefinitely", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateIndefinitely");
        }
    }

    @SimpleFunction(description = "Rotate the motors in a number of tacho counts.")
    public void RotateInTachoCounts(int i, int i2, boolean z) {
        try {
            if (this.f363b) {
                b("RotateInTachoCounts", 0, this.f362b, i, 0, i2, 0, z);
            } else {
                a("RotateInTachoCounts", 0, this.f362b, i, 0, i2, 0, z);
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateInTachoCounts", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateInTachoCounts");
        }
    }

    @SimpleFunction(description = "Rotate the motors in a period of time.")
    public void RotateInDuration(int i, int i2, boolean z) {
        try {
            if (this.f363b) {
                d("RotateInDuration", 0, this.f362b, i, 0, i2, 0, z);
            } else {
                c("RotateInDuration", 0, this.f362b, i, 0, i2, 0, z);
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateInDuration", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateInDuration");
        }
    }

    @SimpleFunction(description = "Rotate the motors in a distance.")
    public void RotateInDistance(int i, double d, boolean z) {
        int i2 = (int) (((d * 360.0d) / this.b) / 3.141592653589793d);
        try {
            if (this.f363b) {
                b("RotateInDistance", 0, this.f362b, i, 0, i2, 0, z);
            } else {
                a("RotateInDistance", 0, this.f362b, i, 0, i2, 0, z);
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateInDistance", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateInDistance");
        }
    }

    @SimpleFunction(description = "Start to rotate the motors at the same speed.")
    public void RotateSyncIndefinitely(int i, int i2) {
        try {
            if (this.f362b != 0) {
                if (a(this.f362b)) {
                    b("RotateSyncIndefinitely", 0, this.f362b, i);
                } else {
                    a("RotateSyncIndefinitely", 0, this.f362b, i, i2, 0, true);
                }
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateSyncIndefinitely", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateSyncIndefinitely");
        }
    }

    @SimpleFunction(description = "Rotate the motors at the same speed for a distance in cm.")
    public void RotateSyncInDistance(int i, int i2, int i3, boolean z) {
        double d = i2;
        Double.isNaN(d);
        int i4 = (int) (((d * 360.0d) / this.b) / 3.141592653589793d);
        try {
            if (this.f362b != 0) {
                if (a(this.f362b)) {
                    b("RotateSyncInDuration", 0, this.f362b, i, 0, i4, 0, z);
                } else {
                    a("RotateSyncInDuration", 0, this.f362b, i, i3, i4, z);
                }
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateSyncInDuration", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateSyncInDuration");
        }
    }

    @SimpleFunction(description = "Rotate the motors at the same speed in a period of time.")
    public void RotateSyncInDuration(int i, int i2, int i3, boolean z) {
        try {
            if (this.f362b != 0) {
                if (a(this.f362b)) {
                    d("RotateSyncInDuration", 0, this.f362b, i, 0, i2, 0, z);
                } else {
                    b("RotateSyncInDuration", 0, this.f362b, i, i3, i2, z);
                }
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateSyncInDuration", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateSyncInDuration");
        }
    }

    @SimpleFunction(description = "Rotate the motors at the same speed in a number of tacho counts.")
    public void RotateSyncInTachoCounts(int i, int i2, int i3, boolean z) {
        try {
            if (this.f362b != 0) {
                if (a(this.f362b)) {
                    b("RotateSyncInTachoCounts", 0, this.f362b, i, 0, i2, 0, z);
                } else {
                    a("RotateSyncInTachoCounts", 0, this.f362b, i, i3, i2, z);
                }
            }
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "RotateSyncInTachoCounts", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "RotateSyncInTachoCounts");
        }
    }

    @SimpleFunction(description = "Stop the motors of the robot.")
    public void Stop(boolean z) {
        try {
            a("Stop", 0, this.f362b, z);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "Stop", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "Stop");
        }
    }

    @SimpleFunction(description = "Toggle the direction of motors.")
    public void ToggleDirection() {
        try {
            a("ToggleDirection", 0, this.f362b, 0);
            this.f361a = !this.f361a;
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "ToggleDirection", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "ToggleDirection");
        }
    }

    @SimpleFunction(description = "Set the current tacho count to zero.")
    public void ResetTachoCount() {
        try {
            c("ResetTachoCount", 0, this.f362b);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "ResetTachoCount", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "ResetTachoCount");
        }
    }

    @SimpleFunction(description = "Get the current tacho count.")
    public int GetTachoCount() {
        try {
            return a("GetTachoCount", 0, this.f362b);
        } catch (IllegalArgumentException unused) {
            this.form.dispatchErrorOccurredEvent(this, "GetTachoCount", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "GetTachoCount");
            return 0;
        }
    }

    @SimpleEvent(description = "Called when the tacho count has changed.")
    public void TachoCountChanged(int i) {
        EventDispatcher.dispatchEvent(this, "TachoCountChanged", Integer.valueOf(i));
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m72a(String str, int i, int i2) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        this.e = true;
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_RESET, false, 0, 0, "cc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2)), false);
    }

    private void b(String str, int i, int i2) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_START, false, 0, 0, "cc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2)), false);
    }

    private void a(String str, int i, int i2, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_STOP, false, 0, 0, "ccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void a(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i4 < 0 || i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_STEP_POWER, false, 0, 0, "ccccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void b(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i4 < 0 || i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_STEP_SPEED, false, 0, 0, "ccccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void a(String str, int i, int i2, int i3, int i4, int i5, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i4 < -200 || i4 > 200) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_STEP_SYNC, false, 0, 0, "cccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Short.valueOf((short) i4), Integer.valueOf(i5), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void c(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i4 < 0 || i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_TIME_POWER, false, 0, 0, "ccccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void d(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i4 < 0 || i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_TIME_SPEED, false, 0, 0, "ccccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void b(String str, int i, int i2, int i3, int i4, int i5, boolean z) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i5 < 0) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_TIME_SYNC, false, 0, 0, "cccccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100)), Short.valueOf((short) i4), Integer.valueOf(i5), Byte.valueOf(z ? (byte) 1 : (byte) 0)), false);
    }

    private void a(String str, int i, int i2, int i3) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15 || i3 < -1 || i3 > 1) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_POLARITY, false, 0, 0, "ccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) i3)), false);
    }

    private void b(String str, int i, int i2, int i3) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_SPEED, false, 0, 0, "ccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100))), false);
    }

    private void c(String str, int i, int i2, int i3) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_POWER, false, 0, 0, "ccc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2), Byte.valueOf((byte) a(i3, -100, 100))), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str, int i, int i2) {
        int i3;
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        int i4 = ((i2 ^ (i2 - 1)) + 1) >>> 1;
        if (i4 == 1) {
            i3 = 0;
        } else if (i4 == 2) {
            i3 = 1;
        } else if (i4 == 4) {
            i3 = 2;
        } else {
            if (i4 != 8) {
                throw new IllegalArgumentException();
            }
            i3 = 3;
        }
        byte[] bArrSendCommand = sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_GET_COUNT, true, 4, 0, "ccg", Byte.valueOf((byte) i), Byte.valueOf((byte) i3), (byte) 0), true);
        if (bArrSendCommand != null && bArrSendCommand.length == 5 && bArrSendCommand[0] == 2) {
            return ((Integer) Ev3BinaryParser.unpack("xi", bArrSendCommand)[0]).intValue();
        }
        return 0;
    }

    private void c(String str, int i, int i2) {
        if (i < 0 || i > 3 || i2 < 0 || i2 > 15) {
            throw new IllegalArgumentException();
        }
        sendCommand(str, Ev3BinaryParser.encodeDirectCommand(Ev3Constants.Opcode.OUTPUT_CLR_COUNT, false, 0, 0, "cc", Byte.valueOf((byte) i), Byte.valueOf((byte) i2)), false);
    }

    @Override // com.google.appinventor.components.runtime.LegoMindstormsEv3Base, com.google.appinventor.components.runtime.a
    public void beforeDisconnect(BluetoothConnectionBase bluetoothConnectionBase) {
        if (this.f364c) {
            try {
                a("beforeDisconnect", 0, this.f362b, true);
            } catch (IllegalArgumentException unused) {
                this.form.dispatchErrorOccurredEvent(this, "beforeDisconnect", ErrorMessages.ERROR_EV3_ILLEGAL_ARGUMENT, "beforeDisconnect");
            }
        }
    }
}
