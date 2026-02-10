package com.sumit1334.websocket.repack;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.EOFException;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final class cb implements cq, cr, Cloneable {
    private static final byte[] c = {Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32};
    cn a;
    public long b;

    private String a(long j, Charset charset) {
        cu.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        cn cnVar = this.a;
        if (cnVar.b + j > cnVar.c) {
            return new String(e(j), charset);
        }
        String str = new String(cnVar.a, cnVar.b, (int) j, charset);
        cnVar.b = (int) (cnVar.b + j);
        this.b -= j;
        if (cnVar.b == cnVar.c) {
            this.a = cnVar.a();
            co.a(cnVar);
        }
        return str;
    }

    private String k(long j) {
        return a(j, cu.a);
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int a(byte[] bArr, int i, int i2) {
        cu.a(bArr.length, i, i2);
        cn cnVar = this.a;
        if (cnVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, cnVar.c - cnVar.b);
        System.arraycopy(cnVar.a, cnVar.b, bArr, i, iMin);
        cnVar.b += iMin;
        this.b -= iMin;
        if (cnVar.b == cnVar.c) {
            this.a = cnVar.a();
            co.a(cnVar);
        }
        return iMin;
    }

    public final long a(byte b, long j) {
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        cn cnVar = this.a;
        if (cnVar == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                cnVar = cnVar.g;
                j3 -= cnVar.c - cnVar.b;
            }
        } else {
            while (true) {
                long j4 = (cnVar.c - cnVar.b) + j2;
                if (j4 >= j) {
                    break;
                }
                cnVar = cnVar.f;
                j2 = j4;
            }
            j3 = j2;
        }
        while (j3 < this.b) {
            byte[] bArr = cnVar.a;
            int i = cnVar.c;
            for (int i2 = (int) ((cnVar.b + j) - j3); i2 < i; i2++) {
                if (bArr[i2] == b) {
                    return (i2 - cnVar.b) + j3;
                }
            }
            j3 += cnVar.c - cnVar.b;
            cnVar = cnVar.f;
            j = j3;
        }
        return -1L;
    }

    public final long a(cr crVar) {
        if (crVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA_ = crVar.a_(this, 8192L);
            if (jA_ == -1) {
                return j;
            }
            j += jA_;
        }
    }

    public final cb a(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE;
            } else {
                if (i < 65536) {
                    if (i >= 55296 && i <= 57343) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    i2 = (i >> 12) | 224;
                } else {
                    if (i > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    h((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                h(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            h(i3);
            i = (i & 63) | 128;
        }
        h(i);
        return this;
    }

    public final cb a(cb cbVar, long j, long j2) {
        if (cbVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        cu.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        cbVar.b += j2;
        cn cnVar = this.a;
        while (j >= cnVar.c - cnVar.b) {
            j -= cnVar.c - cnVar.b;
            cnVar = cnVar.f;
        }
        while (j2 > 0) {
            cn cnVar2 = new cn(cnVar);
            cnVar2.b = (int) (cnVar2.b + j);
            cnVar2.c = Math.min(cnVar2.b + ((int) j2), cnVar2.c);
            cn cnVar3 = cbVar.a;
            if (cnVar3 == null) {
                cnVar2.g = cnVar2;
                cnVar2.f = cnVar2;
                cbVar.a = cnVar2;
            } else {
                cnVar3.g.a(cnVar2);
            }
            j2 -= cnVar2.c - cnVar2.b;
            cnVar = cnVar.f;
            j = 0;
        }
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cb b(cc ccVar) {
        if (ccVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        ccVar.a(this);
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cb b(String str) {
        return a(str, 0, str.length());
    }

    public final cb a(String str, int i, int i2) {
        char cCharAt;
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                cn cnVarE = e(1);
                byte[] bArr = cnVarE.a;
                int i4 = cnVarE.c - i;
                int iMin = Math.min(i2, 8192 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt2;
                while (true) {
                    i = i5;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i5 = i + 1;
                    bArr[i + i4] = (byte) cCharAt;
                }
                int i6 = (i4 + i) - cnVarE.c;
                cnVarE.c += i6;
                this.b += i6;
            } else {
                if (cCharAt2 < 2048) {
                    i3 = (cCharAt2 >> 6) | FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    h((cCharAt2 >> '\f') | 224);
                    i3 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        h(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        h((i8 >> 18) | 240);
                        h(((i8 >> 12) & 63) | 128);
                        h(((i8 >> 6) & 63) | 128);
                        h((i8 & 63) | 128);
                        i += 2;
                    }
                }
                h(i3);
                h((cCharAt2 & '?') | 128);
                i++;
            }
        }
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return cs.b;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) {
        if (cbVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cbVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        cu.a(cbVar.b, 0L, j);
        while (j > 0) {
            if (j < cbVar.a.c - cbVar.a.b) {
                cn cnVar = this.a;
                cn cnVar2 = cnVar != null ? cnVar.g : null;
                if (cnVar2 != null && cnVar2.e) {
                    if ((cnVar2.c + j) - (cnVar2.d ? 0 : cnVar2.b) <= 8192) {
                        cbVar.a.a(cnVar2, (int) j);
                        cbVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                cbVar.a = cbVar.a.a((int) j);
            }
            cn cnVar3 = cbVar.a;
            long j2 = cnVar3.c - cnVar3.b;
            cbVar.a = cnVar3.a();
            cn cnVar4 = this.a;
            if (cnVar4 == null) {
                this.a = cnVar3;
                cnVar3.g = cnVar3;
                cnVar3.f = cnVar3;
            } else {
                cnVar4.g.a(cnVar3).b();
            }
            cbVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) {
        if (cbVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        cbVar.a(this, j);
        return j;
    }

    public final byte b(long j) {
        cu.a(this.b, j, 1L);
        cn cnVar = this.a;
        while (true) {
            long j2 = cnVar.c - cnVar.b;
            if (j < j2) {
                return cnVar.a[cnVar.b + ((int) j)];
            }
            j -= j2;
            cnVar = cnVar.f;
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, com.sumit1334.websocket.repack.cr
    public final cb b() {
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cb h(int i) {
        cn cnVarE = e(1);
        byte[] bArr = cnVarE.a;
        int i2 = cnVarE.c;
        cnVarE.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cb c(byte[] bArr) {
        if (bArr != null) {
            return b(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    public final cb b(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        cu.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            cn cnVarE = e(1);
            int iMin = Math.min(i3 - i, 8192 - cnVarE.c);
            System.arraycopy(bArr, i, cnVarE.a, cnVarE.c, iMin);
            i += iMin;
            cnVarE.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void b(cb cbVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            cbVar.a(this, j);
        } else {
            cbVar.a(this, j2);
            throw new EOFException();
        }
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final cb g(int i) {
        cn cnVarE = e(2);
        byte[] bArr = cnVarE.a;
        int i2 = cnVarE.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i3] = (byte) i;
        cnVarE.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cc c(long j) {
        return new cc(e(j));
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq c() {
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final /* synthetic */ cq c(byte[] bArr, int i, int i2) {
        return b(bArr, 0, i2);
    }

    public final /* synthetic */ Object clone() {
        cb cbVar = new cb();
        if (this.b == 0) {
            return cbVar;
        }
        cn cnVar = new cn(this.a);
        cbVar.a = cnVar;
        cnVar.g = cnVar;
        cnVar.f = cnVar;
        cn cnVar2 = this.a;
        while (true) {
            cnVar2 = cnVar2.f;
            if (cnVar2 == this.a) {
                cbVar.b = this.b;
                return cbVar;
            }
            cbVar.a.g.a(new cn(cnVar2));
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final cb f(int i) {
        cn cnVarE = e(4);
        byte[] bArr = cnVarE.a;
        int i2 = cnVarE.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 24);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i >>> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i >>> 8);
        bArr[i5] = (byte) i;
        cnVarE.c = i5 + 1;
        this.b += 4;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.String d(long r7) throws java.io.EOFException {
        /*
            r6 = this;
            r0 = 1
            r2 = 0
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1c
            long r2 = r7 - r0
            byte r4 = r6.b(r2)
            r5 = 13
            if (r4 != r5) goto L1c
            java.lang.String r7 = r6.k(r2)
            r0 = 2
        L18:
            r6.f(r0)
            return r7
        L1c:
            java.lang.String r7 = r6.k(r7)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.cb.d(long):java.lang.String");
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final boolean d() {
        return this.b == 0;
    }

    public final long e() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        cn cnVar = this.a.g;
        return (cnVar.c >= 8192 || !cnVar.e) ? j : j - (cnVar.c - cnVar.b);
    }

    final cn e(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        cn cnVar = this.a;
        if (cnVar != null) {
            cn cnVar2 = cnVar.g;
            return (cnVar2.c + i > 8192 || !cnVar2.e) ? cnVar2.a(co.a()) : cnVar2;
        }
        cn cnVarA = co.a();
        this.a = cnVarA;
        cnVarA.g = cnVarA;
        cnVarA.f = cnVarA;
        return cnVarA;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final byte[] e(long j) throws EOFException {
        cu.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb)) {
            return false;
        }
        cb cbVar = (cb) obj;
        long j = this.b;
        if (j != cbVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        cn cnVar = this.a;
        cn cnVar2 = cbVar.a;
        int i = cnVar.b;
        int i2 = cnVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(cnVar.c - i, cnVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (cnVar.a[i] != cnVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == cnVar.c) {
                cnVar = cnVar.f;
                i = cnVar.b;
            }
            if (i2 == cnVar2.c) {
                cnVar2 = cnVar2.f;
                i2 = cnVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final byte f() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        cn cnVar = this.a;
        int i = cnVar.b;
        int i2 = cnVar.c;
        int i3 = i + 1;
        byte b = cnVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = cnVar.a();
            co.a(cnVar);
        } else {
            cnVar.b = i3;
        }
        return b;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void f(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.c - this.a.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            this.a.b += iMin;
            if (this.a.b == this.a.c) {
                cn cnVar = this.a;
                this.a = cnVar.a();
                co.a(cnVar);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() {
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final cb j(long j) {
        cn cnVarE = e(8);
        byte[] bArr = cnVarE.a;
        int i = cnVarE.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        cnVarE.c = i8 + 1;
        this.b += 8;
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final short g() {
        if (this.b < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        cn cnVar = this.a;
        int i = cnVar.b;
        int i2 = cnVar.c;
        if (i2 - i < 2) {
            return (short) (((f() & 255) << 8) | (f() & 255));
        }
        byte[] bArr = cnVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.b -= 2;
        if (i4 == i2) {
            this.a = cnVar.a();
            co.a(cnVar);
        } else {
            cnVar.b = i4;
        }
        return (short) i5;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int h() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        cn cnVar = this.a;
        int i = cnVar.b;
        int i2 = cnVar.c;
        if (i2 - i < 4) {
            return ((f() & 255) << 24) | ((f() & 255) << 16) | ((f() & 255) << 8) | (f() & 255);
        }
        byte[] bArr = cnVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = cnVar.a();
            co.a(cnVar);
        } else {
            cnVar.b = i8;
        }
        return i9;
    }

    @Override // com.sumit1334.websocket.repack.cq
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final cb i(long j) {
        if (j == 0) {
            return h(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        cn cnVarE = e(iNumberOfTrailingZeros);
        byte[] bArr = cnVarE.a;
        int i = cnVarE.c;
        for (int i2 = (cnVarE.c + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        cnVarE.c += iNumberOfTrailingZeros;
        this.b += iNumberOfTrailingZeros;
        return this;
    }

    public final int hashCode() {
        cn cnVar = this.a;
        if (cnVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = cnVar.c;
            for (int i3 = cnVar.b; i3 < i2; i3++) {
                i = (i * 31) + cnVar.a[i3];
            }
            cnVar = cnVar.f;
        } while (cnVar != this.a);
        return i;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long i() {
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        cn cnVar = this.a;
        int i = cnVar.b;
        int i2 = cnVar.c;
        if (i2 - i < 8) {
            return ((h() & 4294967295L) << 32) | (4294967295L & h());
        }
        byte[] bArr = cnVar.a;
        long j = (bArr[i] & 255) << 56;
        long j2 = j | ((bArr[r8] & 255) << 48);
        long j3 = j2 | ((bArr[r1] & 255) << 40);
        long j4 = j3 | ((bArr[r8] & 255) << 32) | ((bArr[r1] & 255) << 24);
        long j5 = j4 | ((bArr[r6] & 255) << 16);
        long j6 = ((bArr[r1] & 255) << 8) | j5;
        int i3 = i + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
        long j7 = (bArr[r6] & 255) | j6;
        this.b -= 8;
        if (i3 == i2) {
            this.a = cnVar.a();
            co.a(cnVar);
        } else {
            cnVar.b = i3;
        }
        return j7;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final short j() {
        return cu.a(g());
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int k() {
        return cu.a(h());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f A[EDGE_INSN: B:45:0x009f->B:38:0x009f BREAK  A[LOOP:0: B:5:0x000b->B:47:?], SYNTHETIC] */
    @Override // com.sumit1334.websocket.repack.cr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long l() {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La6
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            com.sumit1334.websocket.repack.cn r6 = r15.a
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L13:
            if (r8 >= r9) goto L8b
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L6f
            r11 = 70
            if (r10 > r11) goto L6f
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L4a:
            com.sumit1334.websocket.repack.cb r0 = new com.sumit1334.websocket.repack.cb
            r0.<init>()
            com.sumit1334.websocket.repack.cb r0 = r0.i(r4)
            com.sumit1334.websocket.repack.cb r0 = r0.h(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.n()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6f:
            if (r0 == 0) goto L73
            r1 = 1
            goto L8b
        L73:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L8b:
            if (r8 != r9) goto L97
            com.sumit1334.websocket.repack.cn r7 = r6.a()
            r15.a = r7
            com.sumit1334.websocket.repack.co.a(r6)
            goto L99
        L97:
            r6.b = r8
        L99:
            if (r1 != 0) goto L9f
            com.sumit1334.websocket.repack.cn r6 = r15.a
            if (r6 != 0) goto Lb
        L9f:
            long r1 = r15.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.b = r1
            return r4
        La6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto Lb0
        Laf:
            throw r0
        Lb0:
            goto Laf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.cb.l():long");
    }

    public final cc m() {
        return new cc(p());
    }

    public final String n() {
        try {
            return a(this.b, cu.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final String o() throws EOFException {
        long jA = a((byte) 10, 0L);
        if (jA != -1) {
            return d(jA);
        }
        cb cbVar = new cb();
        a(cbVar, 0L, Math.min(32L, this.b));
        throw new EOFException("\\n not found: size=" + this.b + " content=" + cbVar.m().e() + "…");
    }

    public final byte[] p() {
        try {
            return e(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final void q() {
        try {
            f(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long r() {
        return a((byte) 0, 0L);
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final /* bridge */ /* synthetic */ cq s() {
        return this;
    }

    public final String toString() {
        long j = this.b;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? cc.a : new cp(this, i)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }
}
