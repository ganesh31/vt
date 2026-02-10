package androidx.core.content;

import androidx.core.util.Predicate;

/* compiled from: lambda */
/* renamed from: androidx.core.content.-$$Lambda$lNdzEwcVp-D4Q_lhsJVTuGYNNZY, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class $$Lambda$lNdzEwcVpD4Q_lhsJVTuGYNNZY implements Predicate {
    public final /* synthetic */ String f$0;

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate<T> and(Predicate<? super T> predicate) {
        return Predicate.CC.$default$and(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate<T> negate() {
        return Predicate.CC.$default$negate(this);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate<T> or(Predicate<? super T> predicate) {
        return Predicate.CC.$default$or(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f$0.equals((String) obj);
    }
}
