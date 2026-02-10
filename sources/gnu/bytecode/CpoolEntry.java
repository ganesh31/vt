package gnu.bytecode;

import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class CpoolEntry {
    int hash;
    public int index;
    CpoolEntry next;

    public abstract int getTag();

    public abstract void print(ClassTypeWriter classTypeWriter, int i);

    abstract void write(DataOutputStream dataOutputStream) throws IOException;

    public int getIndex() {
        return this.index;
    }

    public int hashCode() {
        return this.hash;
    }

    void add_hashed(ConstantPool constantPool) {
        CpoolEntry[] cpoolEntryArr = constantPool.hashTab;
        int length = (this.hash & Integer.MAX_VALUE) % cpoolEntryArr.length;
        this.next = cpoolEntryArr[length];
        cpoolEntryArr[length] = this;
    }

    protected CpoolEntry() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CpoolEntry(gnu.bytecode.ConstantPool r7, int r8) {
        /*
            r6 = this;
            r6.<init>()
            r6.hash = r8
            boolean r8 = r7.locked
            if (r8 != 0) goto L61
            int r8 = r7.count
            int r8 = r8 + 1
            r7.count = r8
            r6.index = r8
            gnu.bytecode.CpoolEntry[] r8 = r7.pool
            if (r8 != 0) goto L1c
            r8 = 60
            gnu.bytecode.CpoolEntry[] r8 = new gnu.bytecode.CpoolEntry[r8]
            r7.pool = r8
            goto L3b
        L1c:
            int r8 = r6.index
            gnu.bytecode.CpoolEntry[] r0 = r7.pool
            int r0 = r0.length
            if (r8 < r0) goto L3b
            gnu.bytecode.CpoolEntry[] r8 = r7.pool
            int r8 = r8.length
            gnu.bytecode.CpoolEntry[] r0 = r7.pool
            int r0 = r0.length
            int r0 = r0 * 2
            gnu.bytecode.CpoolEntry[] r0 = new gnu.bytecode.CpoolEntry[r0]
            r1 = 0
        L2e:
            if (r1 >= r8) goto L39
            gnu.bytecode.CpoolEntry[] r2 = r7.pool
            r2 = r2[r1]
            r0[r1] = r2
            int r1 = r1 + 1
            goto L2e
        L39:
            r7.pool = r0
        L3b:
            gnu.bytecode.CpoolEntry[] r8 = r7.hashTab
            if (r8 == 0) goto L54
            int r8 = r6.index
            double r0 = (double) r8
            r2 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            gnu.bytecode.CpoolEntry[] r8 = r7.hashTab
            int r8 = r8.length
            double r4 = (double) r8
            java.lang.Double.isNaN(r4)
            double r4 = r4 * r2
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 < 0) goto L57
        L54:
            r7.rehash()
        L57:
            gnu.bytecode.CpoolEntry[] r8 = r7.pool
            int r0 = r6.index
            r8[r0] = r6
            r6.add_hashed(r7)
            return
        L61:
            java.lang.Error r7 = new java.lang.Error
            java.lang.String r8 = "adding new entry to locked contant pool"
            r7.<init>(r8)
            goto L6a
        L69:
            throw r7
        L6a:
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.bytecode.CpoolEntry.<init>(gnu.bytecode.ConstantPool, int):void");
    }
}
