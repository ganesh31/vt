package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes2.dex */
final class aM {
    private final List a;
    private final cr b;
    private int c;
    private aK[] d;
    private int e;
    private int f;
    private int g;

    aM(cr crVar) {
        this(crVar, (byte) 0);
    }

    private aM(cr crVar, byte b) {
        this.a = new ArrayList();
        this.d = new aK[8];
        this.e = r2.length - 1;
        this.f = 0;
        this.g = 0;
        this.c = 4096;
        this.b = ch.a(crVar);
    }

    private int a(int i) {
        int i2 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                if (length < this.e || i <= 0) {
                    break;
                }
                i -= this.d[length].i;
                this.g -= this.d[length].i;
                this.f--;
                i2++;
            }
            aK[] aKVarArr = this.d;
            int i3 = this.e;
            System.arraycopy(aKVarArr, i3 + 1, aKVarArr, i3 + 1 + i2, this.f);
            this.e += i2;
        }
        return i2;
    }

    private int a(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            int iE = e();
            if ((iE & 128) == 0) {
                return i2 + (iE << i4);
            }
            i2 += (iE & WorkQueueKt.MASK) << i4;
            i4 += 7;
        }
    }

    private void a(aK aKVar) {
        this.a.add(aKVar);
        int i = aKVar.i;
        int i2 = this.c;
        if (i > i2) {
            d();
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        aK[] aKVarArr = this.d;
        if (i3 > aKVarArr.length) {
            aK[] aKVarArr2 = new aK[aKVarArr.length << 1];
            System.arraycopy(aKVarArr, 0, aKVarArr2, aKVarArr.length, aKVarArr.length);
            this.e = this.d.length - 1;
            this.d = aKVarArr2;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = aKVar;
        this.f++;
        this.g += i;
    }

    private int b(int i) {
        return this.e + 1 + i;
    }

    private cc c(int i) {
        aK aKVar;
        if (d(i)) {
            aKVar = aL.a[i];
        } else {
            aK[] aKVarArr = this.d;
            aK[] aKVarArr2 = aL.a;
            aKVar = aKVarArr[b(i - 61)];
        }
        return aKVar.g;
    }

    private void c() {
        int i = this.c;
        int i2 = this.g;
        if (i < i2) {
            if (i == 0) {
                d();
            } else {
                a(i2 - i);
            }
        }
    }

    private void d() {
        Arrays.fill(this.d, (Object) null);
        this.e = this.d.length - 1;
        this.f = 0;
        this.g = 0;
    }

    private static boolean d(int i) {
        if (i < 0) {
            return false;
        }
        aK[] aKVarArr = aL.a;
        return i <= 60;
    }

    private int e() {
        return this.b.f() & 255;
    }

    private cc f() {
        int iE = e();
        boolean z = (iE & 128) == 128;
        int iA = a(iE, WorkQueueKt.MASK);
        return z ? cc.a(C1079bo.a().a(this.b.e(iA))) : this.b.c(iA);
    }

    final void a() {
        aK aKVar;
        List list;
        aK aKVar2;
        while (!this.b.d()) {
            int iF = this.b.f() & 255;
            if (iF == 128) {
                throw new IOException("index == 0");
            }
            if ((iF & 128) == 128) {
                int iA = a(iF, WorkQueueKt.MASK) - 1;
                if (!d(iA)) {
                    aK[] aKVarArr = aL.a;
                    int iB = b(iA - 61);
                    if (iB >= 0) {
                        aK[] aKVarArr2 = this.d;
                        if (iB <= aKVarArr2.length - 1) {
                            this.a.add(aKVarArr2[iB]);
                        }
                    }
                    throw new IOException("Header index too large " + (iA + 1));
                }
                this.a.add(aL.a[iA]);
            } else {
                if (iF == 64) {
                    aKVar = new aK(aL.a(f()), f());
                } else if ((iF & 64) == 64) {
                    aKVar = new aK(c(a(iF, 63) - 1), f());
                } else if ((iF & 32) == 32) {
                    int iA2 = a(iF, 31);
                    this.c = iA2;
                    if (iA2 < 0 || iA2 > 4096) {
                        throw new IOException("Invalid dynamic table size update " + this.c);
                    }
                    c();
                } else {
                    if (iF == 16 || iF == 0) {
                        cc ccVarA = aL.a(f());
                        cc ccVarF = f();
                        list = this.a;
                        aKVar2 = new aK(ccVarA, ccVarF);
                    } else {
                        cc ccVarC = c(a(iF, 15) - 1);
                        cc ccVarF2 = f();
                        list = this.a;
                        aKVar2 = new aK(ccVarC, ccVarF2);
                    }
                    list.add(aKVar2);
                }
                a(aKVar);
            }
        }
    }

    public final List b() {
        ArrayList arrayList = new ArrayList(this.a);
        this.a.clear();
        return arrayList;
    }
}
