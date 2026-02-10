package com.sumit1334.websocket.repack;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.sumit1334.websocket.repack.bw, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1087bw {
    private final Method a;
    private final Method b;
    private final Method c;

    private C1087bw(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    static C1087bw a() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls.getMethod("get", new Class[0]);
            method2 = cls.getMethod("open", String.class);
            method = cls.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        return new C1087bw(method3, method2, method);
    }

    final Object a(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, new Object[0]);
                this.b.invoke(objInvoke, str);
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    final boolean a(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj == null) {
            return false;
        }
        try {
            this.c.invoke(obj, new Object[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
