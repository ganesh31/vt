package gnu.xquery.util;

import gnu.lists.FilterConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Procedure;

/* loaded from: classes.dex */
public class OrderedTuples extends FilterConsumer {
    Procedure body;
    Object[] comps;
    int first;
    int n;
    int[] next;
    Object[] tuples;

    @Override // gnu.lists.FilterConsumer, gnu.lists.Consumer
    public void writeObject(Object obj) {
        int i = this.n;
        Object[] objArr = this.tuples;
        if (i >= objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            this.tuples = objArr2;
        }
        Object[] objArr3 = this.tuples;
        int i2 = this.n;
        this.n = i2 + 1;
        objArr3[i2] = obj;
    }

    OrderedTuples() {
        super(null);
        this.tuples = new Object[10];
    }

    public static OrderedTuples make$V(Procedure procedure, Object[] objArr) {
        OrderedTuples orderedTuples = new OrderedTuples();
        orderedTuples.comps = objArr;
        orderedTuples.body = procedure;
        return orderedTuples;
    }

    public void run$X(CallContext callContext) throws Throwable {
        this.first = listsort(0);
        emit(callContext);
    }

    void emit(CallContext callContext) throws Throwable {
        int i = this.first;
        while (i >= 0) {
            emit(i, callContext);
            i = this.next[i];
        }
    }

    void emit(int i, CallContext callContext) throws Throwable {
        this.body.checkN((Object[]) this.tuples[i], callContext);
        callContext.runUntilDone();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int cmp(int r16, int r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.util.OrderedTuples.cmp(int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int listsort(int r14) throws java.lang.Throwable {
        /*
            r13 = this;
            int r0 = r13.n
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            int[] r0 = new int[r0]
            r13.next = r0
            r0 = 1
            r2 = 1
        Lc:
            int r3 = r13.n
            if (r2 != r3) goto L83
            int[] r3 = r13.next
            int r2 = r2 - r0
            r3[r2] = r1
            r2 = 1
        L16:
            r3 = 0
            r4 = -1
            r5 = -1
            r6 = 0
        L1a:
            if (r14 < 0) goto L78
            int r7 = r6 + 1
            r9 = r14
            r6 = 0
            r8 = 0
        L21:
            if (r6 >= r2) goto L2f
            int r8 = r8 + 1
            int[] r10 = r13.next
            r9 = r10[r9]
            if (r9 >= 0) goto L2c
            goto L2f
        L2c:
            int r6 = r6 + 1
            goto L21
        L2f:
            r6 = r5
            r5 = r4
            r4 = r14
            r14 = r9
            r9 = r2
        L34:
            if (r8 > 0) goto L3f
            if (r9 <= 0) goto L3b
            if (r14 < 0) goto L3b
            goto L3f
        L3b:
            r4 = r5
            r5 = r6
            r6 = r7
            goto L1a
        L3f:
            if (r8 != 0) goto L4d
            int[] r10 = r13.next
            r10 = r10[r14]
        L45:
            int r9 = r9 + (-1)
            r12 = r8
            r8 = r14
            r14 = r10
        L4a:
            r10 = r9
            r9 = r12
            goto L6c
        L4d:
            if (r9 == 0) goto L62
            if (r14 >= 0) goto L52
            goto L62
        L52:
            int r10 = r13.cmp(r4, r14)
            if (r10 > 0) goto L5d
            int[] r10 = r13.next
            r10 = r10[r4]
            goto L66
        L5d:
            int[] r10 = r13.next
            r10 = r10[r14]
            goto L45
        L62:
            int[] r10 = r13.next
            r10 = r10[r4]
        L66:
            int r8 = r8 + (-1)
            r12 = r8
            r8 = r4
            r4 = r10
            goto L4a
        L6c:
            if (r6 < 0) goto L73
            int[] r11 = r13.next
            r11[r6] = r8
            goto L74
        L73:
            r5 = r8
        L74:
            r6 = r8
            r8 = r9
            r9 = r10
            goto L34
        L78:
            int[] r14 = r13.next
            r14[r5] = r1
            if (r6 > r0) goto L7f
            return r4
        L7f:
            int r2 = r2 * 2
            r14 = r4
            goto L16
        L83:
            int[] r3 = r13.next
            int r4 = r2 + (-1)
            r3[r4] = r2
            int r2 = r2 + 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.util.OrderedTuples.listsort(int):int");
    }
}
