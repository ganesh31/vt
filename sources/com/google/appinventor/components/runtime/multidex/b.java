package com.google.appinventor.components.runtime.multidex;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.GregorianCalendar;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import kotlin.UShort;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes.dex */
class b {
    private static final int a = 1;

    /* renamed from: a, reason: collision with other field name */
    private static final long f1816a = 33639248;

    /* renamed from: a, reason: collision with other field name */
    static final Charset f1817a = Charset.forName("UTF-8");
    private static final int b = 1;

    b() {
    }

    static ZipEntry a(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.getInt() != f1816a) {
            throw new ZipException("Central Directory Entry not found");
        }
        byteBuffer.position(8);
        int i = byteBuffer.getShort() & UShort.MAX_VALUE;
        if ((i & 1) != 0) {
            throw new ZipException("Invalid General Purpose Bit Flag: " + i);
        }
        int i2 = byteBuffer.getShort() & UShort.MAX_VALUE;
        int i3 = byteBuffer.getShort() & UShort.MAX_VALUE;
        int i4 = byteBuffer.getShort() & UShort.MAX_VALUE;
        int i5 = byteBuffer.getShort() & UShort.MAX_VALUE;
        int i6 = byteBuffer.getShort() & UShort.MAX_VALUE;
        int i7 = 65535 & byteBuffer.getShort();
        byteBuffer.position(42);
        byteBuffer.getInt();
        byte[] bArr = new byte[i5];
        byteBuffer.get(bArr, 0, i5);
        ZipEntry zipEntry = new ZipEntry(new String(bArr, 0, i5, f1817a));
        zipEntry.setMethod(i2);
        zipEntry.setTime(a(i3, i4));
        zipEntry.setCrc(byteBuffer.getInt() & 4294967295L);
        zipEntry.setCompressedSize(byteBuffer.getInt() & 4294967295L);
        zipEntry.setSize(4294967295L & byteBuffer.getInt());
        if (i7 > 0) {
            byte[] bArr2 = new byte[i7];
            byteBuffer.get(bArr2, 0, i7);
            zipEntry.setComment(new String(bArr2, 0, i7, f1817a));
        }
        if (i6 > 0) {
            byte[] bArr3 = new byte[i6];
            byteBuffer.get(bArr3, 0, i6);
            zipEntry.setExtra(bArr3);
        }
        return zipEntry;
    }

    private static long a(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i2 >> 9) & WorkQueueKt.MASK) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, (i >> 11) & 31, (i >> 5) & 63, (i & 31) << 1);
        return gregorianCalendar.getTime().getTime();
    }
}
