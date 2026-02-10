package com.google.appinventor.components.runtime.util;

import android.util.Log;
import com.google.appinventor.components.runtime.collect.Lists;
import com.google.appinventor.components.runtime.errors.DispatchableError;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import gnu.lists.FString;
import gnu.lists.LList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public class YailDictionary extends LinkedHashMap<Object, Object> implements YailObject<YailList> {
    public static final Object ALL = new Object() { // from class: com.google.appinventor.components.runtime.util.YailDictionary.1
        public String toString() {
            return "ALL_ITEMS";
        }
    };
    private static final String a = "YailDictionary";

    public YailDictionary() {
    }

    public YailDictionary(Map<Object, Object> map) {
        super(map);
    }

    public static YailDictionary makeDictionary() {
        return new YailDictionary();
    }

    public static YailDictionary makeDictionary(Map<Object, Object> map) {
        return new YailDictionary(map);
    }

    public static YailDictionary makeDictionary(Object... objArr) {
        if (objArr.length % 2 == 1) {
            throw new IllegalArgumentException("Expected an even number of key-value entries.");
        }
        YailDictionary yailDictionary = new YailDictionary();
        for (int i = 0; i < objArr.length; i += 2) {
            yailDictionary.put(objArr[i], objArr[i + 1]);
        }
        return yailDictionary;
    }

    public static YailDictionary makeDictionary(List<YailList> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (YailList yailList : list) {
            linkedHashMap.put(yailList.getObject(0), yailList.getObject(1));
        }
        return new YailDictionary(linkedHashMap);
    }

    /* renamed from: a, reason: collision with other method in class */
    private static Boolean m301a(YailList yailList) {
        Iterator it = ((LList) yailList.getCdr()).iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof YailList) || ((YailList) next).size() != 2) {
                return false;
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static YailDictionary alistToDict(YailList yailList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((LList) yailList.getCdr()).iterator();
        while (it.hasNext()) {
            YailList yailList2 = (YailList) it.next();
            Object object = yailList2.getObject(0);
            Object object2 = yailList2.getObject(1);
            boolean z = object2 instanceof YailList;
            if (z) {
                YailList yailList3 = (YailList) object2;
                if (m301a(yailList3).booleanValue()) {
                    linkedHashMap.put(object, alistToDict(yailList3));
                }
            }
            if (z) {
                linkedHashMap.put(object, a((YailList) object2));
            } else {
                linkedHashMap.put(object, object2);
            }
        }
        return new YailDictionary(linkedHashMap);
    }

    private static YailList a(YailList yailList) {
        Object[] objArr = new Object[yailList.size()];
        Iterator it = yailList.iterator();
        it.next();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof YailList) {
                YailList yailList2 = (YailList) next;
                if (m301a(yailList2).booleanValue()) {
                    objArr[i] = alistToDict(yailList2);
                } else {
                    objArr[i] = a(yailList2);
                    if (objArr[i] != next) {
                    }
                }
                z = true;
            } else {
                objArr[i] = next;
            }
            i++;
        }
        return z ? YailList.makeList(objArr) : yailList;
    }

    private static YailList b(YailList yailList) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LList) yailList.getCdr()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof YailDictionary) {
                arrayList.add(dictToAlist((YailDictionary) next));
            } else if (next instanceof YailList) {
                arrayList.add(b((YailList) next));
            } else {
                arrayList.add(next);
            }
        }
        return YailList.makeList((List) arrayList);
    }

    public static YailList dictToAlist(YailDictionary yailDictionary) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Object, Object> entry : yailDictionary.entrySet()) {
            arrayList.add(YailList.makeList(new Object[]{entry.getKey(), entry.getValue()}));
        }
        return YailList.makeList((List) arrayList);
    }

    public void setPair(YailList yailList) {
        put(yailList.getObject(0), yailList.getObject(1));
    }

    /* renamed from: a, reason: collision with other method in class */
    private Object m302a(List<?> list, Object obj) {
        int i = !(list instanceof YailList) ? 1 : 0;
        try {
            if (obj instanceof FString) {
                return list.get(Integer.parseInt(obj.toString()) - i);
            }
            if (obj instanceof String) {
                return list.get(Integer.parseInt((String) obj) - i);
            }
            if (obj instanceof Number) {
                return list.get(((Number) obj).intValue() - i);
            }
            return null;
        } catch (IndexOutOfBoundsException e) {
            Log.w(a, "Requested too large of an index: " + obj, e);
            throw new YailRuntimeError("Requested too large of an index: " + obj, "IndexOutOfBoundsException");
        } catch (NumberFormatException e2) {
            Log.w(a, "Unable to parse key as integer: " + obj, e2);
            throw new YailRuntimeError("Unable to parse key as integer: " + obj, "NumberParseException");
        }
    }

    public Object getObjectAtKeyPath(List<?> list) {
        Object objM302a = this;
        for (Object obj : list) {
            if (objM302a instanceof Map) {
                objM302a = ((Map) objM302a).get(obj);
            } else {
                if (objM302a instanceof YailList) {
                    YailList yailList = (YailList) objM302a;
                    if (m301a(yailList).booleanValue()) {
                        objM302a = alistToDict(yailList).get(obj);
                    }
                }
                if (!(objM302a instanceof List)) {
                    return null;
                }
                objM302a = m302a((List<?>) objM302a, obj);
            }
        }
        return objM302a;
    }

    private static Collection<Object> a(Map<Object, Object> map) {
        return map.values();
    }

    private static Collection<Object> a(List<Object> list) {
        if (!(list instanceof YailList)) {
            return list;
        }
        YailList yailList = (YailList) list;
        if (m301a(yailList).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LList) yailList.getCdr()).iterator();
            while (it.hasNext()) {
                arrayList.add(((YailList) it.next()).getObject(1));
            }
            return arrayList;
        }
        return (Collection) yailList.getCdr();
    }

    private static Collection<Object> a(Object obj) {
        if (obj instanceof Map) {
            return a((Map<Object, Object>) obj);
        }
        if (obj instanceof List) {
            return a((List<Object>) obj);
        }
        return Collections.emptyList();
    }

    private static Object a(YailList yailList, Object obj) {
        Iterator it = ((LList) yailList.getCdr()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof YailList)) {
                break;
            }
            YailList yailList2 = (YailList) next;
            if (yailList2.getObject(0).equals(obj)) {
                return yailList2.getObject(1);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> java.util.List<java.lang.Object> a(java.lang.Object r3, java.util.List<T> r4, java.util.List<java.lang.Object> r5) throws java.lang.NumberFormatException {
        /*
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lc
            if (r3 == 0) goto Lb
            r5.add(r3)
        Lb:
            return r5
        Lc:
            if (r3 != 0) goto Lf
            return r5
        Lf:
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            r1 = 1
            int r2 = r4.size()
            java.util.List r4 = r4.subList(r1, r2)
            java.lang.Object r1 = com.google.appinventor.components.runtime.util.YailDictionary.ALL
            if (r0 != r1) goto L37
            java.util.Collection r3 = a(r3)
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.next()
            a(r0, r4, r5)
            goto L29
        L37:
            boolean r1 = r3 instanceof java.util.Map
            if (r1 == 0) goto L45
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.get(r0)
            a(r3, r4, r5)
            goto L74
        L45:
            boolean r1 = r3 instanceof com.google.appinventor.components.runtime.util.YailList
            if (r1 == 0) goto L60
            r1 = r3
            com.google.appinventor.components.runtime.util.YailList r1 = (com.google.appinventor.components.runtime.util.YailList) r1
            java.lang.Boolean r2 = m301a(r1)
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L60
            java.lang.Object r3 = a(r1, r0)
            if (r3 == 0) goto L74
            a(r3, r4, r5)
            goto L74
        L60:
            boolean r1 = r3 instanceof java.util.List
            if (r1 == 0) goto L74
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            int r0 = a(r1, r0)
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Exception -> L74
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Exception -> L74
            a(r3, r4, r5)     // Catch: java.lang.Exception -> L74
        L74:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.util.YailDictionary.a(java.lang.Object, java.util.List, java.util.List):java.util.List");
    }

    public static <T> List<Object> walkKeyPath(YailObject<?> yailObject, List<T> list) {
        return a(yailObject, list, new ArrayList());
    }

    private static int a(List<?> list, Object obj) throws NumberFormatException {
        int iIntValue;
        int i = !(list instanceof YailList) ? 1 : 0;
        if (obj instanceof Number) {
            iIntValue = ((Number) obj).intValue();
        } else {
            try {
                iIntValue = Integer.parseInt(obj.toString());
            } catch (NumberFormatException unused) {
                throw new DispatchableError(ErrorMessages.ERROR_NUMBER_FORMAT_EXCEPTION, obj.toString());
            }
        }
        int i2 = iIntValue - i;
        if (i2 >= 0 && i2 < (list.size() + 1) - i) {
            return i2;
        }
        try {
            throw new DispatchableError(ErrorMessages.ERROR_INDEX_MISSING_IN_LIST, Integer.valueOf(i2 + i), JsonUtil.getJsonRepresentation(list));
        } catch (JSONException e) {
            Log.e(a, "Unable to serialize object as JSON", e);
            throw new YailRuntimeError(e.getMessage(), "JSON Error");
        }
    }

    private Object a(Object obj, Object obj2) {
        if (obj instanceof YailDictionary) {
            return ((YailDictionary) obj).get(obj2);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            return list.get(a((List<?>) list, obj2));
        }
        Object[] objArr = new Object[1];
        objArr[0] = obj == null ? "null" : obj.getClass().getSimpleName();
        throw new DispatchableError(ErrorMessages.ERROR_INVALID_VALUE_IN_PATH, objArr);
    }

    public void setValueForKeyPath(List<?> list, Object obj) {
        Iterator<?> it = list.iterator();
        if (list.isEmpty()) {
            return;
        }
        Object objA = this;
        while (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                objA = a(objA, next);
            } else if (objA instanceof YailDictionary) {
                ((YailDictionary) objA).put(next, obj);
            } else if (objA instanceof YailList) {
                ((LList) objA).getIterator(a((List<?>) objA, next)).set(obj);
            } else if (objA instanceof List) {
                List list2 = (List) objA;
                list2.set(a((List<?>) list2, next), obj);
            } else {
                throw new DispatchableError(ErrorMessages.ERROR_INVALID_VALUE_IN_PATH);
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj instanceof FString) {
            return super.containsKey(obj.toString());
        }
        return super.containsKey(obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj instanceof FString) {
            return super.containsValue(obj.toString());
        }
        return super.containsValue(obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj instanceof FString) {
            return super.get(obj.toString());
        }
        return super.get(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj instanceof FString) {
            obj = obj.toString();
        }
        if (obj2 instanceof FString) {
            obj2 = obj2.toString();
        }
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj instanceof FString) {
            return super.remove(obj.toString());
        }
        return super.remove(obj);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        try {
            return JsonUtil.getJsonRepresentation(this);
        } catch (JSONException e) {
            throw new YailRuntimeError(e.getMessage(), "JSON Error");
        }
    }

    @Override // com.google.appinventor.components.runtime.util.YailObject
    public Object getObject(int i) {
        if (i < 0 || i >= size()) {
            throw new IndexOutOfBoundsException();
        }
        for (Map.Entry<Object, Object> entry : entrySet()) {
            if (i == 0) {
                return Lists.newArrayList(entry.getKey(), entry.getValue());
            }
            i--;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.appinventor.components.runtime.util.YailObject, java.lang.Iterable
    public Iterator<YailList> iterator() {
        return new a(entrySet().iterator());
    }

    private static class a implements Iterator<YailList> {
        final Iterator<Map.Entry<Object, Object>> a;

        a(Iterator<Map.Entry<Object, Object>> it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public YailList next() {
            Map.Entry<Object, Object> next = this.a.next();
            return YailList.makeList(new Object[]{next.getKey(), next.getValue()});
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }
}
