package gnu.text;

import gnu.kawa.util.AbstractWeakHashTable;

/* compiled from: Char.java */
/* loaded from: classes.dex */
class CharMap extends AbstractWeakHashTable<Char, Char> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.kawa.util.AbstractWeakHashTable
    public Char getKeyFromValue(Char r1) {
        return r1;
    }

    CharMap() {
    }

    public Char get(int i) {
        cleanup();
        for (AbstractWeakHashTable.WEntry wEntry = ((AbstractWeakHashTable.WEntry[]) this.table)[hashToIndex(i)]; wEntry != null; wEntry = wEntry.next) {
            Char r1 = (Char) wEntry.getValue();
            if (r1 != null && r1.intValue() == i) {
                return r1;
            }
        }
        Char r0 = new Char(i);
        super.put(r0, r0);
        return r0;
    }

    protected boolean matches(Char r1, Char r2) {
        return r1.intValue() == r2.intValue();
    }
}
