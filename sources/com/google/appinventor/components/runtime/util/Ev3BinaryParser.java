package com.google.appinventor.components.runtime.util;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class Ev3BinaryParser {
    private static byte a = 0;
    private static byte b = -128;
    private static byte c = 0;
    private static byte d = 64;
    private static byte e = 0;
    private static byte f = 32;
    private static byte g = 16;
    private static byte h = 8;
    private static byte i = 31;
    private static byte j = 32;
    private static byte k = 63;
    private static byte l = 7;
    private static byte m = 0;
    private static byte n = 1;
    private static byte o = 2;
    private static byte p = 3;
    private static byte q = 4;

    private static class a {
        public char a;

        /* renamed from: a, reason: collision with other field name */
        public int f1862a;

        public a(char c, int i) {
            this.a = c;
            this.f1862a = i;
        }
    }

    public static byte[] pack(String str, Object... objArr) throws IllegalArgumentException {
        int i2;
        boolean z;
        int i3;
        int i4;
        String[] strArrSplit = str.split("(?<=\\D)");
        int length = strArrSplit.length;
        a[] aVarArr = new a[length];
        int i5 = 0;
        int length2 = 0;
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            String str2 = strArrSplit[i6];
            char cCharAt = str2.charAt(str2.length() - 1);
            if (str2.length() != 1) {
                i2 = Integer.parseInt(str2.substring(0, str2.length() - 1));
                if (i2 < 1) {
                    throw new IllegalArgumentException("Illegal format string");
                }
                z = true;
            } else {
                i2 = 1;
                z = false;
            }
            if (cCharAt == 'B') {
                length2 += i2;
                i5++;
            } else if (cCharAt == 'F') {
                i3 = i2 * 4;
                length2 += i3;
                i5++;
            } else {
                if (cCharAt == 'L') {
                    i3 = i2 * 8;
                } else if (cCharAt != 'S') {
                    if (cCharAt == 'b') {
                        length2 += i2;
                    } else if (cCharAt == 'f') {
                        i4 = i2 * 4;
                        length2 += i4;
                    } else {
                        if (cCharAt == 'l') {
                            i4 = i2 * 8;
                        } else if (cCharAt == 's') {
                            if (i2 != ((String) objArr[i5]).length()) {
                                throw new IllegalArgumentException("Illegal format string");
                            }
                            length2 += i2;
                            i5++;
                        } else if (cCharAt == 'x') {
                            length2 += i2;
                        } else if (cCharAt != 'H') {
                            if (cCharAt != 'I') {
                                if (cCharAt != 'h') {
                                    if (cCharAt != 'i') {
                                        throw new IllegalArgumentException("Illegal format string");
                                    }
                                    i4 = i2 * 4;
                                } else {
                                    i4 = i2 * 2;
                                }
                            }
                            i3 = i2 * 4;
                        } else {
                            i3 = i2 * 2;
                        }
                        length2 += i4;
                    }
                    i5 += i2;
                } else {
                    if (z) {
                        throw new IllegalArgumentException("Illegal format string");
                    }
                    length2 += ((String) objArr[i5]).length() + 1;
                    i5++;
                }
                length2 += i3;
                i5++;
            }
            aVarArr[i6] = new a(cCharAt, i2);
        }
        if (i5 != objArr.length) {
            throw new IllegalArgumentException("Illegal format string");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            a aVar = aVarArr[i8];
            char c2 = aVar.a;
            if (c2 == 'B') {
                byteBufferAllocate.put((byte[]) objArr[i7]);
            } else if (c2 == 'F') {
                for (int i9 = 0; i9 < aVar.f1862a; i9++) {
                    byteBufferAllocate.putFloat(((float[]) objArr[i7])[i9]);
                }
            } else if (c2 == 'L') {
                for (int i10 = 0; i10 < aVar.f1862a; i10++) {
                    byteBufferAllocate.putLong(((long[]) objArr[i7])[i10]);
                }
            } else if (c2 != 'S') {
                if (c2 == 'b') {
                    for (int i11 = 0; i11 < aVar.f1862a; i11++) {
                        byteBufferAllocate.put(((Byte) objArr[i7]).byteValue());
                        i7++;
                    }
                } else if (c2 == 'f') {
                    for (int i12 = 0; i12 < aVar.f1862a; i12++) {
                        byteBufferAllocate.putFloat(((Float) objArr[i7]).floatValue());
                        i7++;
                    }
                } else if (c2 == 'l') {
                    for (int i13 = 0; i13 < aVar.f1862a; i13++) {
                        byteBufferAllocate.putLong(((Long) objArr[i7]).longValue());
                        i7++;
                    }
                } else if (c2 == 's') {
                    try {
                        byteBufferAllocate.put(((String) objArr[i7]).getBytes("US-ASCII"));
                    } catch (UnsupportedEncodingException unused) {
                        throw new IllegalArgumentException();
                    }
                } else if (c2 == 'x') {
                    for (int i14 = 0; i14 < aVar.f1862a; i14++) {
                        byteBufferAllocate.put((byte) 0);
                    }
                } else if (c2 == 'H') {
                    for (int i15 = 0; i15 < aVar.f1862a; i15++) {
                        byteBufferAllocate.putShort(((short[]) objArr[i7])[i15]);
                    }
                } else if (c2 == 'I') {
                    for (int i16 = 0; i16 < aVar.f1862a; i16++) {
                        byteBufferAllocate.putInt(((int[]) objArr[i7])[i16]);
                    }
                } else if (c2 == 'h') {
                    for (int i17 = 0; i17 < aVar.f1862a; i17++) {
                        byteBufferAllocate.putShort(((Short) objArr[i7]).shortValue());
                        i7++;
                    }
                } else if (c2 == 'i') {
                    for (int i18 = 0; i18 < aVar.f1862a; i18++) {
                        byteBufferAllocate.putInt(((Integer) objArr[i7]).intValue());
                        i7++;
                    }
                }
            } else {
                try {
                    byteBufferAllocate.put(((String) objArr[i7]).getBytes("US-ASCII"));
                    byteBufferAllocate.put((byte) 0);
                } catch (UnsupportedEncodingException unused2) {
                    throw new IllegalArgumentException();
                }
            }
            i7++;
        }
        return byteBufferAllocate.array();
    }

    public static Object[] unpack(String str, byte[] bArr) throws IllegalArgumentException {
        int i2;
        String[] strArrSplit = str.split("(?<=\\D)");
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        for (String str2 : strArrSplit) {
            boolean z = true;
            char cCharAt = str2.charAt(str2.length() - 1);
            if (str2.length() > 1) {
                i2 = Integer.parseInt(str2.substring(0, str2.length() - 1));
                if (i2 < 1) {
                    throw new IllegalArgumentException("Illegal format string");
                }
            } else {
                i2 = 1;
                z = false;
            }
            if (cCharAt != '$') {
                if (cCharAt == 'B') {
                    byte[] bArr2 = new byte[i2];
                    byteBufferWrap.get(bArr2, 0, i2);
                    arrayList.add(bArr2);
                } else if (cCharAt == 'F') {
                    float[] fArr = new float[i2];
                    for (int i3 = 0; i3 < i2; i3++) {
                        fArr[i3] = byteBufferWrap.getFloat();
                    }
                    arrayList.add(fArr);
                } else if (cCharAt == 'L') {
                    long[] jArr = new long[i2];
                    for (int i4 = 0; i4 < i2; i4++) {
                        jArr[i4] = byteBufferWrap.getLong();
                    }
                    arrayList.add(jArr);
                } else if (cCharAt == 'S') {
                    if (z) {
                        throw new IllegalArgumentException("Illegal format string");
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        byte b2 = byteBufferWrap.get();
                        if (b2 == 0) {
                            break;
                        }
                        stringBuffer.append((char) b2);
                    }
                    arrayList.add(stringBuffer.toString());
                } else if (cCharAt == 'b') {
                    for (int i5 = 0; i5 < i2; i5++) {
                        arrayList.add(Byte.valueOf(byteBufferWrap.get()));
                    }
                } else if (cCharAt == 'f') {
                    for (int i6 = 0; i6 < i2; i6++) {
                        arrayList.add(Float.valueOf(byteBufferWrap.getFloat()));
                    }
                } else if (cCharAt == 'l') {
                    for (int i7 = 0; i7 < i2; i7++) {
                        arrayList.add(Long.valueOf(byteBufferWrap.getLong()));
                    }
                } else if (cCharAt == 's') {
                    byte[] bArr3 = new byte[i2];
                    byteBufferWrap.get(bArr3, 0, i2);
                    try {
                        arrayList.add(new String(bArr3, "US-ASCII"));
                    } catch (UnsupportedEncodingException unused) {
                        throw new IllegalArgumentException();
                    }
                } else if (cCharAt == 'x') {
                    for (int i8 = 0; i8 < i2; i8++) {
                        byteBufferWrap.get();
                    }
                } else if (cCharAt == 'H') {
                    short[] sArr = new short[i2];
                    for (short s = 0; s < i2; s = (short) (s + 1)) {
                        sArr[s] = byteBufferWrap.getShort();
                    }
                    arrayList.add(sArr);
                } else if (cCharAt == 'I') {
                    int[] iArr = new int[i2];
                    for (int i9 = 0; i9 < i2; i9++) {
                        iArr[i9] = byteBufferWrap.getInt();
                    }
                    arrayList.add(iArr);
                } else if (cCharAt == 'h') {
                    for (int i10 = 0; i10 < i2; i10++) {
                        arrayList.add(Short.valueOf(byteBufferWrap.getShort()));
                    }
                } else if (cCharAt == 'i') {
                    for (int i11 = 0; i11 < i2; i11++) {
                        arrayList.add(Integer.valueOf(byteBufferWrap.getInt()));
                    }
                }
            } else {
                if (z) {
                    throw new IllegalArgumentException("Illegal format string");
                }
                if (byteBufferWrap.hasRemaining()) {
                    throw new IllegalArgumentException("Illegal format string");
                }
            }
            throw new IllegalArgumentException("Illegal format string");
        }
        return arrayList.toArray();
    }

    public static byte[] encodeLC0(byte b2) {
        if (b2 < -31 || b2 > 31) {
            throw new IllegalArgumentException("Encoded value must be in range [0, 127]");
        }
        return new byte[]{(byte) (b2 & k)};
    }

    public static byte[] encodeLC1(byte b2) {
        return new byte[]{(byte) (((byte) (b | c)) | n), (byte) (b2 & 255)};
    }

    public static byte[] encodeLC2(short s) {
        return new byte[]{(byte) (((byte) (b | c)) | o), (byte) (s & 255), (byte) ((s >>> 8) & 255)};
    }

    public static byte[] encodeLC4(int i2) {
        return new byte[]{(byte) (((byte) (b | c)) | p), (byte) (i2 & 255), (byte) ((i2 >>> 8) & 255), (byte) ((i2 >>> 16) & 255), (byte) ((i2 >>> 24) & 255)};
    }

    public static byte[] encodeLV0(int i2) {
        return new byte[]{(byte) ((i2 & i) | a | d | e)};
    }

    public static byte[] encodeLV1(int i2) {
        return new byte[]{(byte) (b | d | e | n), (byte) (i2 & 255)};
    }

    public static byte[] encodeLV2(int i2) {
        return new byte[]{(byte) (b | d | e | o), (byte) (i2 & 255), (byte) ((i2 >>> 8) & 255)};
    }

    public static byte[] encodeLV4(int i2) {
        return new byte[]{(byte) (b | d | e | p), (byte) (i2 & 255), (byte) ((i2 >>> 8) & 255), (byte) ((i2 >>> 16) & 255), (byte) ((i2 >>> 24) & 255)};
    }

    public static byte[] encodeGV0(int i2) {
        return new byte[]{(byte) ((i2 & i) | a | d | f)};
    }

    public static byte[] encodeGV1(int i2) {
        return new byte[]{(byte) (b | d | f | n), (byte) (i2 & 255)};
    }

    public static byte[] encodeGV2(int i2) {
        return new byte[]{(byte) (b | d | f | o), (byte) (i2 & 255), (byte) ((i2 >>> 8) & 255)};
    }

    public static byte[] encodeGV4(int i2) {
        return new byte[]{(byte) (b | d | f | p), (byte) (i2 & 255), (byte) ((i2 >>> 8) & 255), (byte) ((i2 >>> 16) & 255), (byte) ((i2 >>> 24) & 255)};
    }

    public static byte[] encodeSystemCommand(byte b2, boolean z, Object... objArr) {
        int length = objArr.length;
        int length2 = 2;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                Object obj = objArr[i2];
                if (obj instanceof Byte) {
                    length2++;
                } else if (obj instanceof Short) {
                    length2 += 2;
                } else if (obj instanceof Integer) {
                    length2 += 4;
                } else if (obj instanceof String) {
                    length2 += ((String) obj).length() + 1;
                } else {
                    throw new IllegalArgumentException("Parameters should be one of the class types: Byte, Short, Integer, String");
                }
                i2++;
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.put(z ? (byte) 1 : (byte) -127);
                byteBufferAllocate.put(b2);
                for (Object obj2 : objArr) {
                    if (obj2 instanceof Byte) {
                        byteBufferAllocate.put(((Byte) obj2).byteValue());
                    } else if (obj2 instanceof Short) {
                        byteBufferAllocate.putShort(((Short) obj2).shortValue());
                    } else if (obj2 instanceof Integer) {
                        byteBufferAllocate.putInt(((Integer) obj2).intValue());
                    } else if (obj2 instanceof String) {
                        try {
                            byteBufferAllocate.put(((String) obj2).getBytes("US-ASCII"));
                            byteBufferAllocate.put((byte) 0);
                        } catch (UnsupportedEncodingException unused) {
                            throw new IllegalArgumentException("Non-ASCII string encoding is not supported");
                        }
                    } else {
                        throw new IllegalArgumentException("Parameters should be one of the class types: Byte, Short, Integer, String");
                    }
                }
                return byteBufferAllocate.array();
            }
        }
    }

    public static byte[] encodeDirectCommand(byte b2, boolean z, int i2, int i3, String str, Object... objArr) {
        if (i2 < 0 || i2 > 1023 || i3 < 0 || i3 > 63 || str.length() != objArr.length) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            Object obj = objArr[i4];
            if (cCharAt != 'c') {
                if (cCharAt != 'g') {
                    if (cCharAt != 'l') {
                        if (cCharAt == 's') {
                            if (!(obj instanceof String)) {
                                throw new IllegalArgumentException();
                            }
                            try {
                                arrayList.add((((String) obj) + (char) 0).getBytes("US-ASCII"));
                            } catch (UnsupportedEncodingException unused) {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            throw new IllegalArgumentException("Illegal format string");
                        }
                    } else if (obj instanceof Byte) {
                        Byte b3 = (Byte) obj;
                        if (b3.byteValue() <= 31 && b3.byteValue() >= -31) {
                            arrayList.add(encodeLV0(b3.byteValue()));
                        } else {
                            arrayList.add(encodeLV1(b3.byteValue()));
                        }
                    } else if (obj instanceof Short) {
                        arrayList.add(encodeLV2(((Short) obj).shortValue()));
                    } else if (obj instanceof Integer) {
                        arrayList.add(encodeLV4(((Integer) obj).intValue()));
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else if (obj instanceof Byte) {
                    Byte b4 = (Byte) obj;
                    if (b4.byteValue() <= 31 && b4.byteValue() >= -31) {
                        arrayList.add(encodeGV0(b4.byteValue()));
                    } else {
                        arrayList.add(encodeGV1(b4.byteValue()));
                    }
                } else if (obj instanceof Short) {
                    arrayList.add(encodeGV2(((Short) obj).shortValue()));
                } else if (obj instanceof Integer) {
                    arrayList.add(encodeGV4(((Integer) obj).intValue()));
                } else {
                    throw new IllegalArgumentException();
                }
            } else if (obj instanceof Byte) {
                Byte b5 = (Byte) obj;
                if (b5.byteValue() <= 31 && b5.byteValue() >= -31) {
                    arrayList.add(encodeLC0(b5.byteValue()));
                } else {
                    arrayList.add(encodeLC1(b5.byteValue()));
                }
            } else if (obj instanceof Short) {
                arrayList.add(encodeLC2(((Short) obj).shortValue()));
            } else if (obj instanceof Integer) {
                arrayList.add(encodeLC4(((Integer) obj).intValue()));
            } else {
                throw new IllegalArgumentException();
            }
        }
        int length = 4;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.put(z ? (byte) 0 : (byte) -128);
        byteBufferAllocate.put(new byte[]{(byte) (i2 & 255), (byte) ((i3 << 2) | ((i2 >>> 8) & 3))});
        byteBufferAllocate.put(b2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byteBufferAllocate.put((byte[]) it2.next());
        }
        return byteBufferAllocate.array();
    }
}
