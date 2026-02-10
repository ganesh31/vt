package com.google.appinventor.components.runtime;

import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3BinaryParser;
import java.util.Collections;

@SimpleObject
/* loaded from: classes.dex */
public class LegoMindstormsEv3Base extends AndroidNonvisibleComponent implements Component, Deleteable, a {
    private static final int a = 2052;
    protected BluetoothClient bluetooth;
    protected int commandCount;
    protected final String logTag;

    @Override // com.google.appinventor.components.runtime.a
    public void afterConnect(BluetoothConnectionBase bluetoothConnectionBase) {
    }

    public void beforeDisconnect(BluetoothConnectionBase bluetoothConnectionBase) {
    }

    protected LegoMindstormsEv3Base(ComponentContainer componentContainer, String str) {
        super(componentContainer.$form());
        this.logTag = str;
    }

    protected LegoMindstormsEv3Base() {
        super(null);
        this.logTag = null;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The BluetoothClient component that should be used for communication.")
    public BluetoothClient BluetoothClient() {
        return this.bluetooth;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_BLUETOOTHCLIENT)
    public void BluetoothClient(BluetoothClient bluetoothClient) {
        BluetoothClient bluetoothClient2 = this.bluetooth;
        if (bluetoothClient2 != null) {
            bluetoothClient2.b(this);
            this.bluetooth.a((Component) this);
            this.bluetooth = null;
        }
        if (bluetoothClient != null) {
            this.bluetooth = bluetoothClient;
            bluetoothClient.a(this, Collections.singleton(Integer.valueOf(a)));
            this.bluetooth.a((a) this);
            if (this.bluetooth.IsConnected()) {
                afterConnect(this.bluetooth);
            }
        }
    }

    protected final boolean isBluetoothConnected(String str) {
        BluetoothClient bluetoothClient = this.bluetooth;
        if (bluetoothClient == null) {
            this.form.dispatchErrorOccurredEvent(this, str, ErrorMessages.ERROR_EV3_BLUETOOTH_NOT_SET, new Object[0]);
            return false;
        }
        if (bluetoothClient.IsConnected()) {
            return true;
        }
        this.form.dispatchErrorOccurredEvent(this, str, ErrorMessages.ERROR_EV3_NOT_CONNECTED_TO_ROBOT, new Object[0]);
        return false;
    }

    protected final byte[] sendCommand(String str, byte[] bArr, boolean z) throws IllegalArgumentException {
        if (!isBluetoothConnected(str)) {
            return null;
        }
        byte[] bArrPack = Ev3BinaryParser.pack("hh", Short.valueOf((short) (bArr.length + 2)), Short.valueOf((short) this.commandCount));
        this.commandCount++;
        this.bluetooth.write(str, bArrPack);
        this.bluetooth.write(str, bArr);
        if (z) {
            byte[] bArr2 = this.bluetooth.read(str, 4);
            if (bArr2.length == 4) {
                Object[] objArrUnpack = Ev3BinaryParser.unpack("hh", bArr2);
                int iShortValue = ((Short) objArrUnpack[0]).shortValue() - 2;
                ((Short) objArrUnpack[1]).shortValue();
                byte[] bArr3 = this.bluetooth.read(str, iShortValue);
                if (bArr3.length == iShortValue) {
                    return bArr3;
                }
                this.form.dispatchErrorOccurredEvent(this, str, ErrorMessages.ERROR_EV3_INVALID_REPLY, new Object[0]);
                return null;
            }
            this.form.dispatchErrorOccurredEvent(this, str, ErrorMessages.ERROR_EV3_INVALID_REPLY, new Object[0]);
        }
        return null;
    }

    protected final int sensorPortLetterToPortNumber(String str) {
        if (str.length() != 1) {
            throw new IllegalArgumentException("String \"" + str + "\" is not a valid sensor port letter");
        }
        int iCharAt = str.charAt(0) - '1';
        if (iCharAt >= 0 && iCharAt <= 3) {
            return iCharAt;
        }
        throw new IllegalArgumentException("String \"" + str + "\" is not a valid sensor port letter");
    }

    protected final String portNumberToSensorPortLetter(int i) {
        if (i < 0 || i > 3) {
            throw new IllegalArgumentException(i + " is not a valid port number");
        }
        return "" + (i + 49);
    }

    protected final int motorPortLettersToBitField(String str) {
        if (str.length() > 4) {
            throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            switch (str.charAt(i5)) {
                case 'A':
                    if (i != 0) {
                        throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
                    }
                    i = 1;
                    break;
                case 'B':
                    if (i2 != 0) {
                        throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
                    }
                    i2 = 2;
                    break;
                case 'C':
                    if (i3 != 0) {
                        throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
                    }
                    i3 = 4;
                    break;
                case 'D':
                    if (i4 != 0) {
                        throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
                    }
                    i4 = 8;
                    break;
                default:
                    throw new IllegalArgumentException("Malformed motor port letters \"" + str + "\"");
            }
        }
        return i | i2 | i3 | i4;
    }

    protected final String bitFieldToMotorPortLetters(int i) {
        if (i < 0 || i > 15) {
            throw new IllegalArgumentException("Invalid bit field number " + i);
        }
        String str = "";
        if ((i & 1) != 0) {
            str = "A";
        }
        if ((i & 2) != 0) {
            str = str + "B";
        }
        if ((i & 4) != 0) {
            str = str + "C";
        }
        if ((i & 8) == 0) {
            return str;
        }
        return str + "D";
    }

    public void onDelete() {
        BluetoothClient bluetoothClient = this.bluetooth;
        if (bluetoothClient != null) {
            bluetoothClient.b(this);
            this.bluetooth.a((Component) this);
            this.bluetooth = null;
        }
    }
}
