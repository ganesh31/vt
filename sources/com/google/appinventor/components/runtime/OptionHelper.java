package com.google.appinventor.components.runtime;

import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.OptionList;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class OptionHelper {
    private static final java.util.Map<String, java.util.Map<String, Method>> a = new HashMap();

    public static <T> Object optionListFromValue(Component component, String str, T t) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Options options;
        Object objInvoke;
        Method methodA = a(component, str);
        if (methodA == null || (options = (Options) methodA.getAnnotation(Options.class)) == null) {
            return t;
        }
        Class<? extends OptionList<?>> clsValue = options.value();
        try {
            objInvoke = clsValue.getMethod("fromUnderlyingValue", t.getClass()).invoke(clsValue, t);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return objInvoke != null ? objInvoke : t;
    }

    public static Object[] optionListsFromValues(Component component, String str, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodA;
        if (objArr.length == 0 || (methodA = a(component, str)) == null) {
            return objArr;
        }
        int i = 0;
        for (Annotation[] annotationArr : methodA.getParameterAnnotations()) {
            int length = annotationArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    Annotation annotation = annotationArr[i2];
                    if (annotation.annotationType() == Options.class) {
                        Class<? extends OptionList<?>> clsValue = ((Options) annotation).value();
                        try {
                            Object objInvoke = clsValue.getMethod("fromUnderlyingValue", objArr[i].getClass()).invoke(clsValue, objArr[i]);
                            if (objInvoke != null) {
                                objArr[i] = objInvoke;
                            }
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        }
                    } else {
                        i2++;
                    }
                }
            }
            i++;
        }
        return objArr;
    }

    private static Method a(Component component, String str) throws SecurityException {
        Class<?> cls = component.getClass();
        String simpleName = cls.getSimpleName();
        java.util.Map<String, Method> mapA = a.get(simpleName);
        if (mapA == null) {
            mapA = a(cls);
            a.put(simpleName, mapA);
        }
        return mapA.get(str);
    }

    private static java.util.Map<String, Method> a(Class<?> cls) throws SecurityException {
        HashMap map = new HashMap();
        for (Method method : cls.getMethods()) {
            if ((method.getModifiers() & 1) != 0) {
                String name = method.getName();
                if (((SimpleEvent) method.getAnnotation(SimpleEvent.class)) != null) {
                    map.put(name, method);
                } else if (method.getReturnType() != Void.TYPE) {
                    if (((SimpleFunction) method.getAnnotation(SimpleFunction.class)) != null) {
                        map.put(name, method);
                    } else if (((SimpleProperty) method.getAnnotation(SimpleProperty.class)) != null) {
                        map.put(name, method);
                    }
                }
            }
        }
        return map;
    }
}
