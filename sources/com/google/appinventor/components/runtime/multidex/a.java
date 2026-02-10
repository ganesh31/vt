package com.google.appinventor.components.runtime.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.google.appinventor.components.runtime.util.IOUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
final class a {
    private static final int a = 3;

    /* renamed from: a, reason: collision with other field name */
    private static final long f1812a = -1;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1813a = "MultiDex";

    /* renamed from: a, reason: collision with other field name */
    private static Method f1814a = null;
    private static final int b = 16384;

    /* renamed from: b, reason: collision with other field name */
    private static final String f1815b = "classes";
    private static final String c = ".dex";
    private static final String d = ".classes";
    private static final String e = ".zip";
    private static final String f = "multidex.version";
    private static final String g = "timestamp";
    private static final String h = "crc";
    private static final String i = "dex.number";

    a() {
    }

    public static boolean mustLoad(Context context, ApplicationInfo applicationInfo) {
        File file = new File(applicationInfo.sourceDir);
        try {
            return a(context, file, b(file));
        } catch (IOException unused) {
            return false;
        }
    }

    static List<File> a(Context context, ApplicationInfo applicationInfo, File file, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List<File> listA;
        List<File> listA2;
        Log.i(f1813a, "MultiDexExtractor.load(" + applicationInfo.sourceDir + ", " + z + ")");
        File file2 = new File(applicationInfo.sourceDir);
        long jB = b(file2);
        if (!z && !a(context, file2, jB)) {
            try {
                listA2 = a(context, file2, file);
            } catch (IOException e2) {
                Log.w(f1813a, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e2);
                listA = a(file2, file);
                a(context, a(file2), jB, listA.size() + 1);
            }
            Log.i(f1813a, "load found " + listA2.size() + " secondary dex files");
            return listA2;
        }
        Log.i(f1813a, "Detected that extraction must be performed.");
        listA = a(file2, file);
        a(context, a(file2), jB, listA.size() + 1);
        listA2 = listA;
        Log.i(f1813a, "load found " + listA2.size() + " secondary dex files");
        return listA2;
    }

    private static List<File> a(Context context, File file, File file2) throws IOException {
        Log.i(f1813a, "loading existing secondary dex files");
        String str = file.getName() + d;
        int i2 = a(context).getInt(i, 1);
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 2; i3 <= i2; i3++) {
            File file3 = new File(file2, str + i3 + e);
            if (file3.isFile()) {
                arrayList.add(file3);
                if (!m240a(file3)) {
                    Log.i(f1813a, "Invalid zip file: " + file3);
                    throw new IOException("Invalid ZIP file.");
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + file3.getPath() + "'");
            }
        }
        return arrayList;
    }

    private static boolean a(Context context, File file, long j) {
        SharedPreferences sharedPreferencesA = a(context);
        return (sharedPreferencesA.getLong("timestamp", -1L) == a(file) && sharedPreferencesA.getLong(h, -1L) == j) ? false : true;
    }

    private static long a(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long b(File file) throws IOException {
        long jA = c.a(file);
        return jA == -1 ? jA - 1 : jA;
    }

    private static List<File> a(File file, File file2) throws IOException {
        String str = file.getName() + d;
        a(file2, str);
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        int i2 = 2;
        try {
            ZipEntry entry = zipFile.getEntry(f1815b + 2 + c);
            while (entry != null) {
                File file3 = new File(file2, str + i2 + e);
                arrayList.add(file3);
                Log.i(f1813a, "Extraction is needed for file " + file3);
                int i3 = 0;
                boolean zM240a = false;
                while (i3 < 3 && !zM240a) {
                    i3++;
                    a(zipFile, entry, file3, str);
                    zM240a = m240a(file3);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(zM240a ? FirebaseAnalytics.Param.SUCCESS : "failed");
                    sb.append(" - length ");
                    sb.append(file3.getAbsolutePath());
                    sb.append(": ");
                    sb.append(file3.length());
                    Log.i(f1813a, sb.toString());
                    if (!zM240a) {
                        file3.delete();
                        if (file3.exists()) {
                            Log.w(f1813a, "Failed to delete corrupted secondary dex '" + file3.getPath() + "'");
                        }
                    }
                }
                if (!zM240a) {
                    throw new IOException("Could not create zip file " + file3.getAbsolutePath() + " for secondary dex (" + i2 + ")");
                }
                i2++;
                entry = zipFile.getEntry(f1815b + i2 + c);
            }
            return arrayList;
        } finally {
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w(f1813a, "Failed to close resource", e2);
            }
        }
    }

    private static void a(Context context, long j, long j2, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SharedPreferences.Editor editorEdit = a(context).edit();
        editorEdit.putLong("timestamp", j);
        editorEdit.putLong(h, j2);
        editorEdit.putInt(i, i2);
        a(editorEdit);
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences(f, Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    private static void a(File file, final String str) throws IOException {
        file.mkdirs();
        if (!file.isDirectory()) {
            throw new IOException("Failed to create dex directory " + file.getPath());
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.google.appinventor.components.runtime.multidex.a.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return !file2.getName().startsWith(str);
            }
        });
        if (fileArrListFiles == null) {
            Log.w(f1813a, "Failed to list secondary dex dir content (" + file.getPath() + ").");
            return;
        }
        for (File file2 : fileArrListFiles) {
            Log.i(f1813a, "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
            if (file2.delete()) {
                Log.i(f1813a, "Deleted old file " + file2.getPath());
            } else {
                Log.w(f1813a, "Failed to delete old file " + file2.getPath());
            }
        }
    }

    private static void a(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(str, e, file.getParentFile());
        Log.i(f1813a, "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i2 = inputStream.read(bArr); i2 != -1; i2 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i2);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                Log.i(f1813a, "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            IOUtils.closeQuietly(f1813a, inputStream);
            fileCreateTempFile.delete();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    static boolean m240a(File file) throws IOException {
        try {
            try {
                try {
                    new ZipFile(file).close();
                    return true;
                } catch (IOException unused) {
                    Log.w(f1813a, "Failed to close zip file: " + file.getAbsolutePath());
                    return false;
                }
            } catch (IOException e2) {
                Log.w(f1813a, "Got an IOException trying to open zip file: " + file.getAbsolutePath(), e2);
                return false;
            }
        } catch (ZipException e3) {
            Log.w(f1813a, "File " + file.getAbsolutePath() + " is not a valid zip file.", e3);
            return false;
        }
    }

    static {
        try {
            f1814a = SharedPreferences.Editor.class.getMethod("apply", new Class[0]);
        } catch (NoSuchMethodException unused) {
            f1814a = null;
        }
    }

    private static void a(SharedPreferences.Editor editor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f1814a;
        if (method != null) {
            try {
                method.invoke(editor, new Object[0]);
                return;
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        editor.commit();
    }
}
