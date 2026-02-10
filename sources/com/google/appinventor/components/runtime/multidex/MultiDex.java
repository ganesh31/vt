package com.google.appinventor.components.runtime.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public final class MultiDex {
    private static final int a = 20;

    /* renamed from: a, reason: collision with other field name */
    static final String f1807a = "MultiDex";
    private static final int b = 4;
    private static final int c = 2;
    private static final int d = 1;

    /* renamed from: b, reason: collision with other field name */
    private static final String f1810b = "secondary-dexes";

    /* renamed from: c, reason: collision with other field name */
    private static final String f1811c = "code_cache" + File.separator + f1810b;

    /* renamed from: a, reason: collision with other field name */
    private static final Set<String> f1808a = new HashSet();

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1809a = a(System.getProperty("java.vm.version"));

    private MultiDex() {
    }

    public static boolean install(Context context, boolean z) {
        f1808a.clear();
        Log.i(f1807a, "install: doIt = " + z);
        if (f1809a) {
            Log.i(f1807a, "VM has multidex support, MultiDex support library is disabled.");
            return true;
        }
        if (Build.VERSION.SDK_INT < 4) {
            throw new RuntimeException("Multi dex installation failed. SDK " + Build.VERSION.SDK_INT + " is unsupported. Min SDK version is 4.");
        }
        try {
            ApplicationInfo applicationInfoA = a(context);
            if (applicationInfoA == null) {
                Log.d(f1807a, "applicationInfo is null, returning");
                return true;
            }
            synchronized (f1808a) {
                String str = applicationInfoA.sourceDir;
                if (f1808a.contains(str)) {
                    return true;
                }
                f1808a.add(str);
                if (Build.VERSION.SDK_INT > 20) {
                    Log.w(f1807a, "MultiDex is not guaranteed to work in SDK version " + Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");
                }
                try {
                    ClassLoader classLoader = context.getClassLoader();
                    if (classLoader == null) {
                        Log.e(f1807a, "Context class loader is null. Must be running in test mode. Skip patching.");
                        return true;
                    }
                    try {
                        m239a(context);
                    } catch (Throwable th) {
                        Log.w(f1807a, "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.", th);
                    }
                    File file = new File(applicationInfoA.dataDir, f1811c);
                    if (!z && com.google.appinventor.components.runtime.multidex.a.mustLoad(context, applicationInfoA)) {
                        Log.d(f1807a, "Returning because of mustLoad");
                        return false;
                    }
                    Log.d(f1807a, "Proceeding with installation...");
                    List<File> listA = com.google.appinventor.components.runtime.multidex.a.a(context, applicationInfoA, file, false);
                    if (a(listA)) {
                        a(classLoader, file, listA);
                    } else {
                        Log.w(f1807a, "Files were not valid zip files.  Forcing a reload.");
                        List<File> listA2 = com.google.appinventor.components.runtime.multidex.a.a(context, applicationInfoA, file, true);
                        if (a(listA2)) {
                            a(classLoader, file, listA2);
                        } else {
                            throw new RuntimeException("Zip files were not valid.");
                        }
                    }
                    Log.i(f1807a, "install done");
                    return true;
                } catch (RuntimeException e) {
                    Log.w(f1807a, "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e);
                    return true;
                }
            }
        } catch (Exception e2) {
            Log.e(f1807a, "Multidex installation failure", e2);
            throw new RuntimeException("Multi dex installation failed (" + e2.getMessage() + ").");
        }
    }

    private static ApplicationInfo a(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager == null || packageName == null) {
                return null;
            }
            return packageManager.getApplicationInfo(packageName, 128);
        } catch (RuntimeException e) {
            Log.w(f1807a, "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
            return null;
        }
    }

    static boolean a(String str) throws NumberFormatException {
        boolean z = false;
        if (str != null) {
            Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
            if (matcher.matches()) {
                try {
                    int i = Integer.parseInt(matcher.group(1));
                    int i2 = Integer.parseInt(matcher.group(2));
                    if (i > 2 || (i == 2 && i2 >= 1)) {
                        z = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("VM with version ");
        sb.append(str);
        sb.append(z ? " has multidex support" : " does not have multidex support");
        Log.i(f1807a, sb.toString());
        return z;
    }

    private static void a(ClassLoader classLoader, File file, List<File> list) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
        if (list.isEmpty()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            if (Build.VERSION.SDK_INT >= 14) {
                a.b(classLoader, list, file);
                return;
            } else {
                c.b(classLoader, list);
                return;
            }
        }
        b.b(classLoader, list, file);
    }

    private static boolean a(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            if (!com.google.appinventor.components.runtime.multidex.a.m240a(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field b(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method b(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Object obj, String str, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Field fieldB = b(obj, str);
        Object[] objArr2 = (Object[]) fieldB.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldB.set(obj, objArr3);
    }

    /* renamed from: a, reason: collision with other method in class */
    private static void m239a(Context context) throws Exception {
        File file = new File(context.getFilesDir(), f1810b);
        if (file.isDirectory()) {
            Log.i(f1807a, "Clearing old secondary dex dir (" + file.getPath() + ").");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                Log.w(f1807a, "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : fileArrListFiles) {
                Log.i(f1807a, "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (file2.delete()) {
                    Log.i(f1807a, "Deleted old file " + file2.getPath());
                } else {
                    Log.w(f1807a, "Failed to delete old file " + file2.getPath());
                }
            }
            if (!file.delete()) {
                Log.w(f1807a, "Failed to delete secondary dex dir " + file.getPath());
                return;
            }
            Log.i(f1807a, "Deleted old secondary dex dir " + file.getPath());
        }
    }

    private static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
            IOException[] iOExceptionArr;
            Object obj = MultiDex.b(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            MultiDex.b(obj, "dexElements", a(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Log.w(MultiDex.f1807a, "Exception in makeDexElement", (IOException) it.next());
                }
                Field fieldB = MultiDex.b(classLoader, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) fieldB.get(classLoader);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                fieldB.set(classLoader, iOExceptionArr);
            }
        }

        private static Object[] a(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            return (Object[]) MultiDex.b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class}).invoke(obj, arrayList, file, arrayList2);
        }
    }

    private static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
            Object obj = MultiDex.b(classLoader, "pathList").get(classLoader);
            MultiDex.b(obj, "dexElements", a(obj, (ArrayList<File>) new ArrayList(list), file));
        }

        private static Object[] a(Object obj, ArrayList<File> arrayList, File file) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            return (Object[]) MultiDex.b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, arrayList, file);
        }
    }

    private static final class c {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(ClassLoader classLoader, List<File> list) throws IllegalAccessException, NoSuchFieldException, IOException, IllegalArgumentException {
            int size = list.size();
            Field fieldB = MultiDex.b(classLoader, "path");
            StringBuilder sb = new StringBuilder((String) fieldB.get(classLoader));
            String[] strArr = new String[size];
            File[] fileArr = new File[size];
            ZipFile[] zipFileArr = new ZipFile[size];
            DexFile[] dexFileArr = new DexFile[size];
            ListIterator<File> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                File next = listIterator.next();
                String absolutePath = next.getAbsolutePath();
                sb.append(':');
                sb.append(absolutePath);
                int iPreviousIndex = listIterator.previousIndex();
                strArr[iPreviousIndex] = absolutePath;
                fileArr[iPreviousIndex] = next;
                zipFileArr[iPreviousIndex] = new ZipFile(next);
                dexFileArr[iPreviousIndex] = DexFile.loadDex(absolutePath, absolutePath + ".dex", 0);
            }
            fieldB.set(classLoader, sb.toString());
            MultiDex.b(classLoader, "mPaths", strArr);
            MultiDex.b(classLoader, "mFiles", fileArr);
            MultiDex.b(classLoader, "mZips", zipFileArr);
            MultiDex.b(classLoader, "mDexs", dexFileArr);
        }
    }
}
