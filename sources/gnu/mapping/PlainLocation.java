package gnu.mapping;

/* loaded from: classes.dex */
public class PlainLocation extends NamedLocation {
    public PlainLocation(Symbol symbol, Object obj) {
        super(symbol, obj);
    }

    public PlainLocation(Symbol symbol, Object obj, Object obj2) {
        super(symbol, obj);
        this.value = obj2;
    }

    @Override // gnu.mapping.Location
    public final Object get(Object obj) {
        return this.base != null ? this.base.get(obj) : this.value == Location.UNBOUND ? obj : this.value;
    }

    @Override // gnu.mapping.Location
    public boolean isBound() {
        return this.base != null ? this.base.isBound() : this.value != Location.UNBOUND;
    }

    @Override // gnu.mapping.Location
    public final void set(Object obj) {
        if (this.base == null) {
            this.value = obj;
            return;
        }
        if (this.value == DIRECT_ON_SET) {
            this.base = null;
            this.value = obj;
        } else if (this.base.isConstant()) {
            getEnvironment().put(getKeySymbol(), getKeyProperty(), obj);
        } else {
            this.base.set(obj);
        }
    }
}
