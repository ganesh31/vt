package defpackage;

/* renamed from: $r8$backportedMethods$utility$Objects$2$requireNonNullMessage, reason: invalid class name */
/* loaded from: classes.dex */
public /* synthetic */ class C$r8$backportedMethods$utility$Objects$2$requireNonNullMessage {
    public static /* synthetic */ Object requireNonNull(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }
}
