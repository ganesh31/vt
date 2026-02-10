package gnu.mapping;

import java.lang.ref.WeakReference;

/* compiled from: Namespace.java */
/* loaded from: classes.dex */
class SymbolRef extends WeakReference {
    SymbolRef next;

    SymbolRef(Symbol symbol, Namespace namespace) {
        super(symbol);
    }

    Symbol getSymbol() {
        return (Symbol) get();
    }

    public String toString() {
        return "SymbolRef[" + getSymbol() + "]";
    }
}
