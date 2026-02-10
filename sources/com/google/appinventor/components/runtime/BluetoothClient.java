package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.BluetoothReflection;
import com.google.appinventor.components.runtime.util.SdkLevel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@UsesPermissions(permissionNames = "android.permission.BLUETOOTH, android.permission.BLUETOOTH_ADMIN")
@DesignerComponent(category = ComponentCategory.CONNECTIVITY, description = "Bluetooth client component", iconName = "images/bluetooth_client_new.png", nonVisible = true, version = 6)
@SimpleObject
/* loaded from: classes.dex */
public final class BluetoothClient extends BluetoothConnectionBase {
    private static final String a = "00001101-0000-1000-8000-00805F9B34FB";

    /* renamed from: a, reason: collision with other field name */
    private final List<Component> f191a;

    /* renamed from: a, reason: collision with other field name */
    private Set<Integer> f192a;

    public BluetoothClient(ComponentContainer componentContainer) {
        super(componentContainer, PropertyTypeConstants.PROPERTY_TYPE_BLUETOOTHCLIENT);
        this.f191a = new ArrayList();
        DisconnectOnError(false);
    }

    @Override // com.google.appinventor.components.runtime.BluetoothConnectionBase
    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Disconnects BluetoothClient automatically when an error occurs.")
    public boolean DisconnectOnError() {
        return this.disconnectOnError;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void DisconnectOnError(boolean z) {
        this.disconnectOnError = z;
    }

    boolean a(Component component, Set<Integer> set) {
        if (this.f191a.isEmpty()) {
            this.f192a = set == null ? null : new HashSet(set);
        } else {
            Set<Integer> set2 = this.f192a;
            if (set2 == null) {
                if (set != null) {
                    return false;
                }
            } else if (set == null || !set2.containsAll(set) || !set.containsAll(this.f192a)) {
                return false;
            }
        }
        this.f191a.add(component);
        return true;
    }

    void a(Component component) {
        this.f191a.remove(component);
        if (this.f191a.isEmpty()) {
            this.f192a = null;
        }
    }

    @SimpleFunction(description = "Checks whether the Bluetooth device with the specified address is paired.")
    public boolean IsDevicePaired(String str) {
        Object bluetoothAdapter = BluetoothReflection.getBluetoothAdapter();
        if (bluetoothAdapter == null) {
            this.form.dispatchErrorOccurredEvent(this, "IsDevicePaired", 501, new Object[0]);
            return false;
        }
        if (!BluetoothReflection.isBluetoothEnabled(bluetoothAdapter)) {
            this.form.dispatchErrorOccurredEvent(this, "IsDevicePaired", 502, new Object[0]);
            return false;
        }
        int iIndexOf = str.indexOf(" ");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        if (!BluetoothReflection.checkBluetoothAddress(bluetoothAdapter, str)) {
            this.form.dispatchErrorOccurredEvent(this, "IsDevicePaired", 503, new Object[0]);
            return false;
        }
        return BluetoothReflection.isBonded(BluetoothReflection.getRemoteDevice(bluetoothAdapter, str));
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "The addresses and names of paired Bluetooth devices")
    public List<String> AddressesAndNames() {
        ArrayList arrayList = new ArrayList();
        Object bluetoothAdapter = BluetoothReflection.getBluetoothAdapter();
        if (bluetoothAdapter != null && BluetoothReflection.isBluetoothEnabled(bluetoothAdapter)) {
            for (Object obj : BluetoothReflection.getBondedDevices(bluetoothAdapter)) {
                if (a(obj)) {
                    String bluetoothDeviceName = BluetoothReflection.getBluetoothDeviceName(obj);
                    arrayList.add(BluetoothReflection.getBluetoothDeviceAddress(obj) + " " + bluetoothDeviceName);
                }
            }
        }
        return arrayList;
    }

    private boolean a(Object obj) {
        if (this.f192a == null) {
            return true;
        }
        Object bluetoothClass = BluetoothReflection.getBluetoothClass(obj);
        if (bluetoothClass == null) {
            return false;
        }
        return this.f192a.contains(Integer.valueOf(BluetoothReflection.getDeviceClass(bluetoothClass)));
    }

    @SimpleFunction(description = "Connect to the Bluetooth device with the specified address and the Serial Port Profile (SPP). Returns true if the connection was successful.")
    public boolean Connect(String str) {
        return a("Connect", str, a);
    }

    @SimpleFunction(description = "Connect to the Bluetooth device with the specified address and UUID. Returns true if the connection was successful.")
    public boolean ConnectWithUUID(String str, String str2) {
        return a("ConnectWithUUID", str, str2);
    }

    private boolean a(String str, String str2, String str3) throws IllegalArgumentException {
        Object bluetoothAdapter = BluetoothReflection.getBluetoothAdapter();
        if (bluetoothAdapter == null) {
            this.form.dispatchErrorOccurredEvent(this, str, 501, new Object[0]);
            return false;
        }
        if (!BluetoothReflection.isBluetoothEnabled(bluetoothAdapter)) {
            this.form.dispatchErrorOccurredEvent(this, str, 502, new Object[0]);
            return false;
        }
        int iIndexOf = str2.indexOf(" ");
        if (iIndexOf != -1) {
            str2 = str2.substring(0, iIndexOf);
        }
        if (!BluetoothReflection.checkBluetoothAddress(bluetoothAdapter, str2)) {
            this.form.dispatchErrorOccurredEvent(this, str, 503, new Object[0]);
            return false;
        }
        Object remoteDevice = BluetoothReflection.getRemoteDevice(bluetoothAdapter, str2);
        if (!BluetoothReflection.isBonded(remoteDevice)) {
            this.form.dispatchErrorOccurredEvent(this, str, 504, new Object[0]);
            return false;
        }
        if (!a(remoteDevice)) {
            this.form.dispatchErrorOccurredEvent(this, str, 505, new Object[0]);
            return false;
        }
        try {
            UUID uuidFromString = UUID.fromString(str3);
            Disconnect();
            try {
                a(remoteDevice, uuidFromString);
                return true;
            } catch (IOException unused) {
                Disconnect();
                this.form.dispatchErrorOccurredEvent(this, str, 507, new Object[0]);
                return false;
            }
        } catch (IllegalArgumentException unused2) {
            this.form.dispatchErrorOccurredEvent(this, str, 506, str3);
            return false;
        }
    }

    private void a(Object obj, UUID uuid) throws IOException {
        Object objCreateRfcommSocketToServiceRecord;
        if (!this.secure && SdkLevel.getLevel() >= 10) {
            objCreateRfcommSocketToServiceRecord = BluetoothReflection.createInsecureRfcommSocketToServiceRecord(obj, uuid);
        } else {
            objCreateRfcommSocketToServiceRecord = BluetoothReflection.createRfcommSocketToServiceRecord(obj, uuid);
        }
        BluetoothReflection.connectToBluetoothSocket(objCreateRfcommSocketToServiceRecord);
        setConnection(objCreateRfcommSocketToServiceRecord);
        Log.i(this.logTag, "Connected to Bluetooth device " + BluetoothReflection.getBluetoothDeviceAddress(obj) + " " + BluetoothReflection.getBluetoothDeviceName(obj) + ".");
    }
}
