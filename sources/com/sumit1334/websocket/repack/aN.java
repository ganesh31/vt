package com.sumit1334.websocket.repack;

import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes2.dex */
final class aN {
    private final cb a;
    private int b;
    private boolean c;
    private int d;
    private aK[] e;
    private int f;
    private int g;
    private int h;

    aN(cb cbVar) {
        this(cbVar, (byte) 0);
    }

    private aN(cb cbVar, byte b) {
        this.b = Integer.MAX_VALUE;
        this.e = new aK[8];
        this.f = r2.length - 1;
        this.g = 0;
        this.h = 0;
        this.d = 4096;
        this.a = cbVar;
    }

    private void a() {
        Arrays.fill(this.e, (Object) null);
        this.f = this.e.length - 1;
        this.g = 0;
        this.h = 0;
    }

    private void a(int i, int i2, int i3) {
        int i4;
        cb cbVar;
        if (i < i2) {
            cbVar = this.a;
            i4 = i | i3;
        } else {
            this.a.h(i3 | i2);
            i4 = i - i2;
            while (i4 >= 128) {
                this.a.h(128 | (i4 & WorkQueueKt.MASK));
                i4 >>>= 7;
            }
            cbVar = this.a;
        }
        cbVar.h(i4);
    }

    private void a(aK aKVar) {
        int i = aKVar.i;
        int i2 = this.d;
        if (i > i2) {
            a();
            return;
        }
        b((this.h + i) - i2);
        int i3 = this.g + 1;
        aK[] aKVarArr = this.e;
        if (i3 > aKVarArr.length) {
            aK[] aKVarArr2 = new aK[aKVarArr.length << 1];
            System.arraycopy(aKVarArr, 0, aKVarArr2, aKVarArr.length, aKVarArr.length);
            this.f = this.e.length - 1;
            this.e = aKVarArr2;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = aKVar;
        this.g++;
        this.h += i;
    }

    private void a(cc ccVar) {
        int iG;
        int i;
        C1079bo.a();
        if (C1079bo.a(ccVar) < ccVar.g()) {
            cb cbVar = new cb();
            C1079bo.a();
            C1079bo.a(ccVar, cbVar);
            ccVar = cbVar.m();
            iG = ccVar.g();
            i = 128;
        } else {
            iG = ccVar.g();
            i = 0;
        }
        a(iG, WorkQueueKt.MASK, i);
        this.a.b(ccVar);
    }

    private int b(int i) {
        int i2 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                if (length < this.f || i <= 0) {
                    break;
                }
                i -= this.e[length].i;
                this.h -= this.e[length].i;
                this.g--;
                i2++;
            }
            aK[] aKVarArr = this.e;
            int i3 = this.f;
            System.arraycopy(aKVarArr, i3 + 1, aKVarArr, i3 + 1 + i2, this.g);
            aK[] aKVarArr2 = this.e;
            int i4 = this.f;
            Arrays.fill(aKVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
            this.f += i2;
        }
        return i2;
    }

    final void a(int i) {
        int iMin = Math.min(i, 16384);
        int i2 = this.d;
        if (i2 == iMin) {
            return;
        }
        if (iMin < i2) {
            this.b = Math.min(this.b, iMin);
        }
        this.c = true;
        this.d = iMin;
        int i3 = this.h;
        if (iMin < i3) {
            if (iMin == 0) {
                a();
            } else {
                b(i3 - iMin);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void a(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.aN.a(java.util.List):void");
    }
}
