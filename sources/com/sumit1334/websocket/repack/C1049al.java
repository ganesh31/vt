package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.sumit1334.websocket.repack.al, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1049al extends RuntimeException {
    private static final Method b;
    public IOException a;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        b = declaredMethod;
    }

    public C1049al(IOException iOException) {
        super(iOException);
        this.a = iOException;
    }

    static void a(IOException iOException, IOException iOException2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = b;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }
}
