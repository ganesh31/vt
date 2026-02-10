package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.BluetoothReflection;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SimpleObject
/* loaded from: classes.dex */
public abstract class BluetoothConnectionBase extends AndroidNonvisibleComponent implements Component, Deleteable, OnDestroyListener {
    private byte a;

    /* renamed from: a, reason: collision with other field name */
    private final int f193a;

    /* renamed from: a, reason: collision with other field name */
    private InputStream f194a;

    /* renamed from: a, reason: collision with other field name */
    private OutputStream f195a;

    /* renamed from: a, reason: collision with other field name */
    private Object f196a;

    /* renamed from: a, reason: collision with other field name */
    private String f197a;

    /* renamed from: a, reason: collision with other field name */
    private ByteOrder f198a;

    /* renamed from: a, reason: collision with other field name */
    private final List<a> f199a;
    protected boolean disconnectOnError;
    protected final String logTag;
    protected boolean secure;

    @SimpleEvent(description = "The BluetoothError event is no longer used. Please use the Screen.ErrorOccurred event instead.", userVisible = false)
    public void BluetoothError(String str, String str2) {
    }

    public final void Initialize() {
    }

    protected BluetoothConnectionBase(ComponentContainer componentContainer, String str) {
        this(componentContainer.$form(), str, SdkLevel.getLevel());
        this.form.registerForOnDestroy(this);
    }

    private BluetoothConnectionBase(Form form, String str, int i) throws UnsupportedEncodingException {
        super(form);
        this.f199a = new ArrayList();
        this.logTag = str;
        this.f193a = i;
        this.disconnectOnError = false;
        HighByteFirst(false);
        CharacterEncoding("UTF-8");
        DelimiterByte(0);
        Secure(true);
    }

    protected BluetoothConnectionBase(OutputStream outputStream, InputStream inputStream) {
        this((Form) null, (String) null, 7);
        this.f196a = "Not Null";
        this.f195a = outputStream;
        this.f194a = inputStream;
    }

    void a(a aVar) {
        this.f199a.add(aVar);
    }

    void b(a aVar) {
        this.f199a.remove(aVar);
    }

    private void a() {
        Iterator<a> it = this.f199a.iterator();
        while (it.hasNext()) {
            it.next().afterConnect(this);
        }
    }

    private void b() {
        Iterator<a> it = this.f199a.iterator();
        while (it.hasNext()) {
            it.next().beforeDisconnect(this);
        }
    }

    protected void bluetoothError(String str, int i, Object... objArr) {
        this.form.dispatchErrorOccurredEvent(this, str, i, objArr);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether Bluetooth is available on the device")
    public boolean Available() {
        return BluetoothReflection.getBluetoothAdapter() != null;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether Bluetooth is enabled")
    public boolean Enabled() {
        Object bluetoothAdapter = BluetoothReflection.getBluetoothAdapter();
        return bluetoothAdapter != null && BluetoothReflection.isBluetoothEnabled(bluetoothAdapter);
    }

    protected final void setConnection(Object obj) throws IOException {
        this.f196a = obj;
        this.f194a = new BufferedInputStream(BluetoothReflection.getInputStream(this.f196a));
        this.f195a = new BufferedOutputStream(BluetoothReflection.getOutputStream(this.f196a));
        a();
    }

    @SimpleFunction(description = "Disconnect from the connected Bluetooth device.")
    public final void Disconnect() {
        if (this.f196a != null) {
            b();
            try {
                BluetoothReflection.closeBluetoothSocket(this.f196a);
                Log.i(this.logTag, "Disconnected from Bluetooth device.");
            } catch (IOException e) {
                Log.w(this.logTag, "Error while disconnecting: " + e.getMessage());
            }
            this.f196a = null;
        }
        this.f194a = null;
        this.f195a = null;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "On devices with API level 14 (LEVEL_ICE_CREAM_SANDWICH) or higher, this property returned is accurate. But on old devices with API level lower than 14, it may not return the current state of connection(e.g., it might be disconnected but you may not know until you attempt to read/write the socket.")
    public final boolean IsConnected() {
        if (this.f193a < 14) {
            return this.f196a != null;
        }
        Object obj = this.f196a;
        return obj != null && BluetoothReflection.isBluetoothSocketConnected(obj);
    }

    protected boolean DisconnectOnError() {
        return this.disconnectOnError;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Whether to invoke SSP (Simple Secure Pairing), which is supported on devices with Bluetooth v2.1 or higher. When working with embedded Bluetooth devices, this property may need to be set to False. For Android 2.0-2.2, this property setting will be ignored.")
    public boolean Secure() {
        return this.secure;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Secure(boolean z) {
        this.secure = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean HighByteFirst() {
        return this.f198a == ByteOrder.BIG_ENDIAN;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void HighByteFirst(boolean z) {
        this.f198a = z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "UTF-8", editorType = "string")
    public void CharacterEncoding(String str) throws UnsupportedEncodingException {
        try {
            "check".getBytes(str);
            this.f197a = str;
        } catch (UnsupportedEncodingException unused) {
            bluetoothError("CharacterEncoding", ErrorMessages.ERROR_BLUETOOTH_UNSUPPORTED_ENCODING, str);
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String CharacterEncoding() {
        return this.f197a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void DelimiterByte(int i) {
        byte b = (byte) i;
        int i2 = i >> 8;
        if (i2 != 0 && i2 != -1) {
            bluetoothError("DelimiterByte", 511, Integer.valueOf(i));
        } else {
            this.a = b;
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public int DelimiterByte() {
        return this.a;
    }

    @SimpleFunction(description = "Send text to the connected Bluetooth device.")
    public void SendText(String str) throws IOException {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.f197a);
        } catch (UnsupportedEncodingException e) {
            Log.w(this.logTag, "UnsupportedEncodingException: " + e.getMessage());
            bytes = str.getBytes();
        }
        write("SendText", bytes);
    }

    @SimpleFunction(description = "Send a 1-byte number to the connected Bluetooth device.")
    public void Send1ByteNumber(String str) throws IOException {
        try {
            int iIntValue = Integer.decode(str).intValue();
            byte b = (byte) iIntValue;
            int i = iIntValue >> 8;
            if (i != 0 && i != -1) {
                bluetoothError("Send1ByteNumber", 511, str);
            } else {
                write("Send1ByteNumber", b);
            }
        } catch (NumberFormatException unused) {
            bluetoothError("Send1ByteNumber", 510, str);
        }
    }

    @SimpleFunction(description = "Send a 2-byte number to the connected Bluetooth device.")
    public void Send2ByteNumber(String str) throws IOException {
        int i;
        try {
            int iIntValue = Integer.decode(str).intValue();
            byte[] bArr = new byte[2];
            if (this.f198a == ByteOrder.BIG_ENDIAN) {
                bArr[1] = (byte) (iIntValue & 255);
                i = iIntValue >> 8;
                bArr[0] = (byte) (i & 255);
            } else {
                bArr[0] = (byte) (iIntValue & 255);
                i = iIntValue >> 8;
                bArr[1] = (byte) (i & 255);
            }
            int i2 = i >> 8;
            if (i2 != 0 && i2 != -1) {
                bluetoothError("Send2ByteNumber", 512, str, 2);
            } else {
                write("Send2ByteNumber", bArr);
            }
        } catch (NumberFormatException unused) {
            bluetoothError("Send2ByteNumber", 510, str);
        }
    }

    @SimpleFunction(description = "Send a 4-byte number to the connected Bluetooth device.")
    public void Send4ByteNumber(String str) throws IOException {
        long j;
        try {
            long jLongValue = Long.decode(str).longValue();
            byte[] bArr = new byte[4];
            if (this.f198a == ByteOrder.BIG_ENDIAN) {
                bArr[3] = (byte) (jLongValue & 255);
                bArr[2] = (byte) (r3 & 255);
                bArr[1] = (byte) (r3 & 255);
                j = ((jLongValue >> 8) >> 8) >> 8;
                bArr[0] = (byte) (j & 255);
            } else {
                bArr[0] = (byte) (jLongValue & 255);
                bArr[1] = (byte) (r3 & 255);
                bArr[2] = (byte) (r3 & 255);
                j = ((jLongValue >> 8) >> 8) >> 8;
                bArr[3] = (byte) (j & 255);
            }
            long j2 = j >> 8;
            if (j2 != 0 && j2 != -1) {
                bluetoothError("Send4ByteNumber", 512, str, 4);
            } else {
                write("Send4ByteNumber", bArr);
            }
        } catch (NumberFormatException unused) {
            bluetoothError("Send4ByteNumber", 510, str);
        }
    }

    @SimpleFunction(description = "Send a list of byte values to the connected Bluetooth device.")
    public void SendBytes(YailList yailList) throws IOException {
        Object[] array = yailList.toArray();
        byte[] bArr = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            try {
                int iIntValue = Integer.decode(array[i].toString()).intValue();
                bArr[i] = (byte) (iIntValue & 255);
                int i2 = iIntValue >> 8;
                if (i2 != 0 && i2 != -1) {
                    bluetoothError("SendBytes", ErrorMessages.ERROR_BLUETOOTH_COULD_NOT_FIT_ELEMENT_IN_BYTE, Integer.valueOf(i + 1));
                    return;
                }
            } catch (NumberFormatException unused) {
                bluetoothError("SendBytes", 513, Integer.valueOf(i + 1));
                return;
            }
        }
        write("SendBytes", bArr);
    }

    protected void write(String str, byte b) throws IOException {
        if (!IsConnected()) {
            bluetoothError(str, ErrorMessages.ERROR_BLUETOOTH_NOT_CONNECTED_TO_DEVICE, new Object[0]);
            return;
        }
        try {
            this.f195a.write(b);
            this.f195a.flush();
        } catch (IOException e) {
            Log.e(this.logTag, "IO Exception during Writing" + e.getMessage());
            if (this.disconnectOnError) {
                Disconnect();
            }
            bluetoothError(str, ErrorMessages.ERROR_BLUETOOTH_UNABLE_TO_WRITE, e.getMessage());
        }
    }

    protected void write(String str, byte[] bArr) throws IOException {
        if (!IsConnected()) {
            bluetoothError(str, ErrorMessages.ERROR_BLUETOOTH_NOT_CONNECTED_TO_DEVICE, new Object[0]);
            return;
        }
        try {
            this.f195a.write(bArr);
            this.f195a.flush();
        } catch (IOException e) {
            Log.e(this.logTag, "IO Exception during Writing" + e.getMessage());
            if (this.disconnectOnError) {
                Disconnect();
            }
            bluetoothError(str, ErrorMessages.ERROR_BLUETOOTH_UNABLE_TO_WRITE, e.getMessage());
        }
    }

    @SimpleFunction(description = "Returns an estimate of the number of bytes that can be received without blocking")
    public int BytesAvailableToReceive() {
        if (!IsConnected()) {
            bluetoothError("BytesAvailableToReceive", ErrorMessages.ERROR_BLUETOOTH_NOT_CONNECTED_TO_DEVICE, new Object[0]);
            return 0;
        }
        try {
            return this.f194a.available();
        } catch (IOException e) {
            Log.e(this.logTag, "IO Exception during Getting Receive Availability " + e.getMessage());
            if (this.disconnectOnError) {
                Disconnect();
            }
            bluetoothError("BytesAvailableToReceive", ErrorMessages.ERROR_BLUETOOTH_UNABLE_TO_READ, e.getMessage());
            return 0;
        }
    }

    @SimpleFunction(description = "Receive text from the connected Bluetooth device. If numberOfBytes is less than 0, read until a delimiter byte value is received.")
    public String ReceiveText(int i) throws IOException {
        byte[] bArr = read("ReceiveText", i);
        try {
            if (i < 0) {
                return new String(bArr, 0, bArr.length - 1, this.f197a);
            }
            return new String(bArr, this.f197a);
        } catch (UnsupportedEncodingException e) {
            Log.w(this.logTag, "UnsupportedEncodingException: " + e.getMessage());
            return new String(bArr);
        }
    }

    @SimpleFunction(description = "Receive a signed 1-byte number from the connected Bluetooth device.")
    public int ReceiveSigned1ByteNumber() throws IOException {
        byte[] bArr = read("ReceiveSigned1ByteNumber", 1);
        if (bArr.length != 1) {
            return 0;
        }
        return bArr[0];
    }

    @SimpleFunction(description = "Receive an unsigned 1-byte number from the connected Bluetooth device.")
    public int ReceiveUnsigned1ByteNumber() throws IOException {
        byte[] bArr = read("ReceiveUnsigned1ByteNumber", 1);
        if (bArr.length != 1) {
            return 0;
        }
        return bArr[0] & 255;
    }

    @SimpleFunction(description = "Receive a signed 2-byte number from the connected Bluetooth device.")
    public int ReceiveSigned2ByteNumber() throws IOException {
        int i;
        byte b;
        byte[] bArr = read("ReceiveSigned2ByteNumber", 2);
        if (bArr.length != 2) {
            return 0;
        }
        if (this.f198a == ByteOrder.BIG_ENDIAN) {
            i = bArr[1] & 255;
            b = bArr[0];
        } else {
            i = bArr[0] & 255;
            b = bArr[1];
        }
        return (b << 8) | i;
    }

    @SimpleFunction(description = "Receive a unsigned 2-byte number from the connected Bluetooth device.")
    public int ReceiveUnsigned2ByteNumber() throws IOException {
        int i;
        byte b;
        byte[] bArr = read("ReceiveUnsigned2ByteNumber", 2);
        if (bArr.length != 2) {
            return 0;
        }
        if (this.f198a == ByteOrder.BIG_ENDIAN) {
            i = bArr[1] & 255;
            b = bArr[0];
        } else {
            i = bArr[0] & 255;
            b = bArr[1];
        }
        return ((b & 255) << 8) | i;
    }

    @SimpleFunction(description = "Receive a signed 4-byte number from the connected Bluetooth device.")
    public long ReceiveSigned4ByteNumber() throws IOException {
        int i;
        byte b;
        byte[] bArr = read("ReceiveSigned4ByteNumber", 4);
        if (bArr.length != 4) {
            return 0L;
        }
        if (this.f198a == ByteOrder.BIG_ENDIAN) {
            i = (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
            b = bArr[0];
        } else {
            i = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            b = bArr[3];
        }
        return (b << 24) | i;
    }

    @SimpleFunction(description = "Receive a unsigned 4-byte number from the connected Bluetooth device.")
    public long ReceiveUnsigned4ByteNumber() throws IOException {
        long j;
        byte b;
        byte[] bArr = read("ReceiveUnsigned4ByteNumber", 4);
        if (bArr.length != 4) {
            return 0L;
        }
        if (this.f198a == ByteOrder.BIG_ENDIAN) {
            j = (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
            b = bArr[0];
        } else {
            j = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            b = bArr[3];
        }
        return j | ((b & 255) << 24);
    }

    @SimpleFunction(description = "Receive multiple signed byte values from the connected Bluetooth device. If numberOfBytes is less than 0, read until a delimiter byte value is received.")
    public List<Integer> ReceiveSignedBytes(int i) throws IOException {
        byte[] bArr = read("ReceiveSignedBytes", i);
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            arrayList.add(Integer.valueOf(b));
        }
        return arrayList;
    }

    @SimpleFunction(description = "Receive multiple unsigned byte values from the connected Bluetooth device. If numberOfBytes is less than 0, read until a delimiter byte value is received.")
    public List<Integer> ReceiveUnsignedBytes(int i) throws IOException {
        byte[] bArr = read("ReceiveUnsignedBytes", i);
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            arrayList.add(Integer.valueOf(b & 255));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        bluetoothError(r12, com.google.appinventor.components.runtime.util.ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        bluetoothError(r12, com.google.appinventor.components.runtime.util.ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, new java.lang.Object[0]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final byte[] read(java.lang.String r12, int r13) throws java.io.IOException {
        /*
            r11 = this;
            boolean r0 = r11.IsConnected()
            r1 = 0
            if (r0 != 0) goto L11
            r13 = 515(0x203, float:7.22E-43)
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r11.bluetoothError(r12, r13, r0)
            byte[] r12 = new byte[r1]
            return r12
        L11:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r2 = 518(0x206, float:7.26E-43)
            r3 = 1
            r4 = 517(0x205, float:7.24E-43)
            r5 = -1
            java.lang.String r6 = "IO Exception during Reading "
            if (r13 < 0) goto L66
            byte[] r7 = new byte[r13]
            r8 = 0
        L23:
            if (r8 >= r13) goto L62
            java.io.InputStream r9 = r11.f194a     // Catch: java.io.IOException -> L37
            int r10 = r13 - r8
            int r9 = r9.read(r7, r8, r10)     // Catch: java.io.IOException -> L37
            if (r9 != r5) goto L35
            java.lang.Object[] r13 = new java.lang.Object[r1]     // Catch: java.io.IOException -> L37
            r11.bluetoothError(r12, r2, r13)     // Catch: java.io.IOException -> L37
            goto L62
        L35:
            int r8 = r8 + r9
            goto L23
        L37:
            r13 = move-exception
            java.lang.String r2 = r11.logTag
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r6 = r13.getMessage()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r2, r5)
            boolean r2 = r11.disconnectOnError
            if (r2 == 0) goto L57
            r11.Disconnect()
        L57:
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r13 = r13.getMessage()
            r2[r1] = r13
            r11.bluetoothError(r12, r4, r2)
        L62:
            r0.write(r7, r1, r8)
            goto La7
        L66:
            java.io.InputStream r13 = r11.f194a     // Catch: java.io.IOException -> L7c
            int r13 = r13.read()     // Catch: java.io.IOException -> L7c
            if (r13 != r5) goto L74
            java.lang.Object[] r13 = new java.lang.Object[r1]     // Catch: java.io.IOException -> L7c
            r11.bluetoothError(r12, r2, r13)     // Catch: java.io.IOException -> L7c
            goto La7
        L74:
            r0.write(r13)     // Catch: java.io.IOException -> L7c
            byte r7 = r11.a     // Catch: java.io.IOException -> L7c
            if (r13 != r7) goto L66
            goto La7
        L7c:
            r13 = move-exception
            java.lang.String r2 = r11.logTag
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r6 = r13.getMessage()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r2, r5)
            boolean r2 = r11.disconnectOnError
            if (r2 == 0) goto L9c
            r11.Disconnect()
        L9c:
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r13 = r13.getMessage()
            r2[r1] = r13
            r11.bluetoothError(r12, r4, r2)
        La7:
            byte[] r12 = r0.toByteArray()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.BluetoothConnectionBase.read(java.lang.String, int):byte[]");
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        c();
    }

    @Override // com.google.appinventor.components.runtime.Deleteable
    public void onDelete() {
        c();
    }

    private void c() {
        if (this.f196a != null) {
            Disconnect();
        }
    }
}
