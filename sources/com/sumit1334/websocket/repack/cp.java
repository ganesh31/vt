package com.sumit1334.websocket.repack;

import java.util.Arrays;

/* loaded from: classes2.dex */
final class cp extends cc {
    private transient byte[][] c;
    private transient int[] d;

    cp(cb cbVar, int i) {
        super(null);
        cu.a(cbVar.b, 0L, i);
        cn cnVar = cbVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (cnVar.c == cnVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += cnVar.c - cnVar.b;
            i4++;
            cnVar = cnVar.f;
        }
        this.c = new byte[i4][];
        this.d = new int[i4 << 1];
        cn cnVar2 = cbVar.a;
        int i5 = 0;
        while (i2 < i) {
            this.c[i5] = cnVar2.a;
            i2 += cnVar2.c - cnVar2.b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.d;
            iArr[i5] = i2;
            iArr[this.c.length + i5] = cnVar2.b;
            cnVar2.d = true;
            i5++;
            cnVar2 = cnVar2.f;
        }
    }

    private int b(int i) {
        int iBinarySearch = Arrays.binarySearch(this.d, 0, this.c.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    private cc i() {
        return new cc(h());
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final byte a(int i) {
        cu.a(this.d[this.c.length - 1], i, 1L);
        int iB = b(i);
        int i2 = iB == 0 ? 0 : this.d[iB - 1];
        int[] iArr = this.d;
        byte[][] bArr = this.c;
        return bArr[iB][(i - i2) + iArr[bArr.length + iB]];
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final cc a(int i, int i2) {
        return i().a(i, i2);
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final String a() {
        return i().a();
    }

    @Override // com.sumit1334.websocket.repack.cc
    final void a(cb cbVar) {
        int length = this.c.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.d;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            cn cnVar = new cn(this.c[i], i3, (i3 + i4) - i2);
            if (cbVar.a == null) {
                cnVar.g = cnVar;
                cnVar.f = cnVar;
                cbVar.a = cnVar;
            } else {
                cbVar.a.g.a(cnVar);
            }
            i++;
            i2 = i4;
        }
        cbVar.b += i2;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final boolean a(int i, cc ccVar, int i2, int i3) {
        if (g() - i3 < 0) {
            return false;
        }
        int iB = b(0);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.d[iB - 1];
            int iMin = Math.min(i3, ((this.d[iB] - i4) + i4) - i);
            int[] iArr = this.d;
            byte[][] bArr = this.c;
            if (!ccVar.a(i2, bArr[iB], (i - i4) + iArr[bArr.length + iB], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > g() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.d[iB - 1];
            int iMin = Math.min(i3, ((this.d[iB] - i4) + i4) - i);
            int[] iArr = this.d;
            byte[][] bArr2 = this.c;
            if (!cu.a(bArr2[iB], (i - i4) + iArr[bArr2.length + iB], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final String b() {
        return i().b();
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final cc c() {
        return i().c();
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final cc d() {
        return i().d();
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final String e() {
        return i().e();
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc) {
            cc ccVar = (cc) obj;
            if (ccVar.g() == g() && a(0, ccVar, 0, g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final cc f() {
        return i().f();
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final int g() {
        return this.d[this.c.length - 1];
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final byte[] h() {
        int[] iArr = this.d;
        byte[][] bArr = this.c;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.d;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.c[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = this.c.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.c[i2];
            int[] iArr = this.d;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.b = i4;
        return i4;
    }

    @Override // com.sumit1334.websocket.repack.cc
    public final String toString() {
        return i().toString();
    }
}
