package androidx.core.util;

import androidx.core.util.Predicate;
import defpackage.C$r8$backportedMethods$utility$Objects$1$isNull;

/* loaded from: classes.dex */
public interface Predicate<T> {
    Predicate<T> and(Predicate<? super T> predicate);

    Predicate<T> negate();

    Predicate<T> or(Predicate<? super T> predicate);

    boolean test(T t);

    /* renamed from: androidx.core.util.Predicate$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Predicate $default$and(final Predicate _this, final Predicate predicate) {
            predicate.getClass();
            return new Predicate() { // from class: androidx.core.util.-$$Lambda$Predicate$S-uj_bzEq5DgwoqQ9DhChTgKYas
                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> and(Predicate<? super T> predicate2) {
                    return Predicate.CC.$default$and(this, predicate2);
                }

                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> negate() {
                    return Predicate.CC.$default$negate(this);
                }

                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> or(Predicate<? super T> predicate2) {
                    return Predicate.CC.$default$or(this, predicate2);
                }

                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj) {
                    return Predicate.CC.lambda$and$0(_this, predicate, obj);
                }
            };
        }

        public static /* synthetic */ boolean lambda$and$0(Predicate _this, Predicate predicate, Object obj) {
            return _this.test(obj) && predicate.test(obj);
        }

        public static Predicate $default$negate(final Predicate _this) {
            return new Predicate() { // from class: androidx.core.util.-$$Lambda$Predicate$fPqwPsdP1Us6Aox0nfuGzfrwEB0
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
                    return Predicate.CC.lambda$negate$1(_this, obj);
                }
            };
        }

        public static /* synthetic */ boolean lambda$negate$1(Predicate _this, Object obj) {
            return !_this.test(obj);
        }

        public static Predicate $default$or(final Predicate _this, final Predicate predicate) {
            predicate.getClass();
            return new Predicate() { // from class: androidx.core.util.-$$Lambda$Predicate$6hECMlGpWhEc_VZpF2FUmwezKbk
                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> and(Predicate<? super T> predicate2) {
                    return Predicate.CC.$default$and(this, predicate2);
                }

                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> negate() {
                    return Predicate.CC.$default$negate(this);
                }

                @Override // androidx.core.util.Predicate
                public /* synthetic */ Predicate<T> or(Predicate<? super T> predicate2) {
                    return Predicate.CC.$default$or(this, predicate2);
                }

                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj) {
                    return Predicate.CC.lambda$or$2(_this, predicate, obj);
                }
            };
        }

        public static /* synthetic */ boolean lambda$or$2(Predicate _this, Predicate predicate, Object obj) {
            return _this.test(obj) || predicate.test(obj);
        }

        public static <T> Predicate<T> isEqual(final Object obj) {
            if (obj == null) {
                return new Predicate() { // from class: androidx.core.util.-$$Lambda$Predicate$6hSLKHEwNvqBXO3xg7MD4cmeh68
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
                    public final boolean test(Object obj2) {
                        return C$r8$backportedMethods$utility$Objects$1$isNull.isNull(obj2);
                    }
                };
            }
            return new Predicate() { // from class: androidx.core.util.-$$Lambda$Predicate$IgLLcBqpFAN7N_J5_vI27NZwQRo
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
                public final boolean test(Object obj2) {
                    return obj.equals(obj2);
                }
            };
        }

        public static <T> Predicate<T> not(Predicate<? super T> predicate) {
            predicate.getClass();
            return predicate.negate();
        }
    }
}
