package com.sumit1334.websocket.repack;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: com.sumit1334.websocket.repack.bz, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1090bz implements InvocationHandler {
    boolean a;
    String b;
    private final List c;

    public C1090bz(List list) {
        this.c = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2;
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = C1039ab.b;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.a = true;
            return null;
        }
        if (name.equals("protocols") && objArr.length == 0) {
            return this.c;
        }
        if ((!name.equals("selectProtocol") && !name.equals("select")) || String.class != returnType || objArr.length != 1 || !(objArr[0] instanceof List)) {
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.b = (String) objArr[0];
            return null;
        }
        List list = (List) objArr[0];
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj2 = this.c.get(0);
                break;
            }
            if (this.c.contains(list.get(i))) {
                obj2 = list.get(i);
                break;
            }
            i++;
        }
        String str = (String) obj2;
        this.b = str;
        return str;
    }
}
