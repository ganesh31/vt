package com.google.appinventor.components.runtime.util;

import defpackage.C$r8$backportedMethods$utility$Integer$2$compare;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class JavaStringUtils {
    public static final String LOG_TAG_JOIN_STRINGS = "JavaJoinListOfStrings";
    private static final c a;

    /* renamed from: a, reason: collision with other field name */
    private static final Comparator<d> f1906a;

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1907a = false;
    private static final c b;
    private static final c c;

    private static class c {
        public void changeOrder(List<String> list, String str) {
        }

        private c() {
        }
    }

    private static class b extends c {
        private b() {
            super();
        }

        @Override // com.google.appinventor.components.runtime.util.JavaStringUtils.c
        public void changeOrder(List<String> list, String str) {
            Collections.sort(list, new Comparator<String>() { // from class: com.google.appinventor.components.runtime.util.JavaStringUtils.b.1
                @Override // java.util.Comparator
                public int compare(String str2, String str3) {
                    return C$r8$backportedMethods$utility$Integer$2$compare.compare(str3.length(), str2.length());
                }
            });
        }
    }

    private static class a extends c {
        private a() {
            super();
        }

        @Override // com.google.appinventor.components.runtime.util.JavaStringUtils.c
        public void changeOrder(List<String> list, String str) {
            final HashMap map = new HashMap();
            for (String str2 : list) {
                int iIndexOf = str.indexOf(str2);
                if (iIndexOf == -1) {
                    iIndexOf = str.length() + map.size();
                }
                map.put(str2, Integer.valueOf(iIndexOf));
            }
            Collections.sort(list, new Comparator<String>() { // from class: com.google.appinventor.components.runtime.util.JavaStringUtils.a.1
                @Override // java.util.Comparator
                public int compare(String str3, String str4) {
                    int iIntValue = ((Integer) map.get(str3)).intValue();
                    int iIntValue2 = ((Integer) map.get(str4)).intValue();
                    if (iIntValue == iIntValue2) {
                        return C$r8$backportedMethods$utility$Integer$2$compare.compare(str4.length(), str3.length());
                    }
                    return C$r8$backportedMethods$utility$Integer$2$compare.compare(iIntValue, iIntValue2);
                }
            });
        }
    }

    private static class d {
        int a;

        /* renamed from: a, reason: collision with other field name */
        String f1909a;
        int b;

        public d(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.f1909a = str;
        }
    }

    private static class e implements Comparator<d> {
        private e() {
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            if (Math.max(dVar.a, dVar2.a) < Math.min(dVar.b, dVar2.b)) {
                return 0;
            }
            return C$r8$backportedMethods$utility$Integer$2$compare.compare(dVar2.b, dVar.b);
        }
    }

    static {
        a = new c();
        b = new b();
        c = new a();
        f1906a = new e();
    }

    public static String joinStrings(List<Object> list, String str) {
        return a(list, str);
    }

    private static String a(List<Object> list, String str) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Object obj : list) {
            if (z) {
                z = false;
            } else {
                sb.append(str);
            }
            sb.append(obj.toString());
        }
        return sb.toString();
    }

    public static String replaceAllMappingsDictionaryOrder(String str, Map<Object, Object> map) {
        return replaceAllMappings(str, map, a);
    }

    public static String replaceAllMappingsLongestStringOrder(String str, Map<Object, Object> map) {
        return replaceAllMappings(str, map, b);
    }

    public static String replaceAllMappingsEarliestOccurrenceOrder(String str, Map<Object, Object> map) {
        return replaceAllMappings(str, map, c);
    }

    public static String replaceAllMappings(String str, Map<Object, Object> map, c cVar) {
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            String string = entry.getKey().toString();
            String string2 = entry.getValue().toString();
            if (!map2.containsKey(string)) {
                arrayList.add(string);
            }
            map2.put(string, string2);
        }
        cVar.changeOrder(arrayList, str);
        return a(str, map2, arrayList);
    }

    private static String a(String str, Map<String, String> map, List<String> list) {
        TreeSet treeSet = new TreeSet(f1906a);
        for (String str2 : list) {
            Matcher matcher = Pattern.compile(Pattern.quote(str2)).matcher(str);
            String str3 = map.get(str2);
            while (matcher.find()) {
                treeSet.add(new d(matcher.start(), matcher.end(), str3));
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            str = str.substring(0, dVar.a) + dVar.f1909a + str.substring(dVar.b);
        }
        return str;
    }
}
