package gnu.commonlisp.lang;

import gnu.kawa.lispexpr.ReadTable;

/* compiled from: Lisp2.java */
/* loaded from: classes.dex */
class Lisp2ReadTable extends ReadTable {
    Lisp2ReadTable() {
    }

    @Override // gnu.kawa.lispexpr.ReadTable
    protected Object makeSymbol(String str) {
        return Lisp2.asSymbol(str.intern());
    }
}
