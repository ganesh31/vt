package de.bodymindpower.mfile;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.PermissionResultHandler;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.repackaged.org.json.HTTP;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.FileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public final class MFile extends AndroidNonvisibleComponent {
    public Activity activity;
    private final Context context;
    private boolean hasReadAccess;
    private boolean hasWriteAccess;
    private boolean isRepl;
    private boolean legacy;

    public MFile(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.isRepl = false;
        this.hasWriteAccess = false;
        this.hasReadAccess = false;
        this.legacy = true;
        if (this.form instanceof ReplForm) {
            this.isRepl = true;
        }
        this.activity = componentContainer.$context();
        Activity activity$context = componentContainer.$context();
        this.context = activity$context;
        this.hasWriteAccess = activity$context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        this.hasReadAccess = this.context.checkCallingOrSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    @SimpleProperty(description = "Allows app to write to Application Specific Directory instead of Private Directory")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void LegacyMode(boolean z) {
        this.legacy = z;
    }

    @SimpleFunction(description = "Returns external storage path")
    public String GetExternalStoragePath() {
        return getExternalStoragePath();
    }

    @SimpleFunction(description = "Returns app's private storage directory path")
    public String GetPrivateDirPath() {
        return this.activity.getFilesDir().getAbsolutePath();
    }

    @SimpleFunction(description = "Returns application specific directory path")
    public String GetApplicationSpecificDirPath() {
        return this.context.getExternalFilesDir(null).getAbsolutePath();
    }

    @SimpleFunction(description = "Returns the absolute path to the application specific cache directory on the filesystem")
    public String GetCacheDirPath() {
        return this.activity.getCacheDir().getAbsolutePath();
    }

    @SimpleFunction(description = "Saves text to a file. If the filename begins with a slash (/) the file is written to the sdcard. For example writing to /myFile.txt will write the file to /sdcard/myFile.txt. If the filename does not start with a slash, it will be written in the programs private data directory where it will not be accessible to other programs on the phone. There is a special exception for the AI/Kodular Companion where these files are written to /sdcard/AppInventor/data (and /sdcard/Makeroid/data for Kodular) to facilitate debugging. Note that this block will overwrite a file if it already exists.\n\nIf you want to add content to a file use the append block.")
    public void SaveFile(String str, String str2) {
        Write(str2, str, false);
    }

    public String getAbsoluteFilePath(String str) {
        if (str.isEmpty()) {
            return str;
        }
        String externalStoragePath = getExternalStoragePath();
        if (str.startsWith("file:///")) {
            return str.substring(7);
        }
        if (str.startsWith("//")) {
            String strSubstring = str.substring(2);
            if (!this.isRepl) {
                return str;
            }
            return getReplFilePath() + strSubstring;
        }
        if (str.startsWith("/")) {
            if (str.startsWith(externalStoragePath)) {
                return str;
            }
            return externalStoragePath + str;
        }
        if (this.legacy) {
            return GetApplicationSpecificDirPath() + File.separator + str;
        }
        return GetPrivateDirPath() + File.separator + str;
    }

    public void Write(final String str, final String str2, final boolean z) {
        if (!this.context.getExternalFilesDir(null).exists()) {
            this.context.getExternalFilesDir(null).mkdirs();
        }
        if (str.startsWith("/")) {
            if (str.contains(GetApplicationSpecificDirPath()) || str.contains(GetPrivateDirPath()) || str.contains(GetCacheDirPath())) {
                AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.1
                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        MFile.this.save(str, str2, z);
                    }
                });
                return;
            }
            if (!this.hasWriteAccess) {
                new Handler().post(new Runnable() { // from class: de.bodymindpower.mfile.MFile.2
                    @Override // java.lang.Runnable
                    public void run() {
                        MFile.this.form.askPermission("android.permission.WRITE_EXTERNAL_STORAGE", new PermissionResultHandler() { // from class: de.bodymindpower.mfile.MFile.2.1
                            @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                            public void HandlePermissionResponse(String str3, boolean z2) {
                                MFile.this.hasWriteAccess = z2;
                            }
                        });
                    }
                });
            }
            if (this.hasWriteAccess) {
                AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.3
                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        MFile mFile = MFile.this;
                        mFile.save(mFile.getAbsoluteFilePath(str), str2, z);
                    }
                });
                return;
            }
            return;
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.4
            @Override // java.lang.Runnable
            public void run() throws IOException {
                MFile mFile = MFile.this;
                mFile.save(mFile.getAbsoluteFilePath(str), str2, z);
            }
        });
    }

    public void save(final String str, String str2, boolean z) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            outputStreamWriter.write(str2);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            fileOutputStream.close();
            this.activity.runOnUiThread(new Runnable() { // from class: de.bodymindpower.mfile.MFile.5
                @Override // java.lang.Runnable
                public void run() {
                    MFile.this.AfterFileSaved(str);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @SimpleFunction(description = "Appends text to the end of a file storage, creating the file if it does not exist. See the help text under SaveFile for information about where files are written.")
    public void AppendToFile(String str, String str2) {
        Write(str2, str, true);
    }

    @SimpleFunction(description = "Reads text from a file in storage. Prefix the filename with / to read from a specific file on the SD card. for instance /myFile.txt will read the file /sdcard/myFile.txt. To read assets packaged with an application (also works for the Companion) start the filename with // (two slashes). If a filename does not start with a slash, it will be read from the applications private storage (for packaged apps) and from /sdcard/AppInventor/data for the AI Companion and /sdcard/Makeroid/data for Kodular Companion.")
    public void ReadFrom(final String str) {
        try {
            if (str.startsWith("//")) {
                final InputStream inputStreamOpenAsset = this.form.openAsset(str.substring(2));
                AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.6
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        MFile.this.AsyncRead(inputStreamOpenAsset, str);
                    }
                });
                return;
            }
            if (str.startsWith("/")) {
                if (!str.contains(GetApplicationSpecificDirPath()) && !str.contains(GetPrivateDirPath()) && !str.contains(GetCacheDirPath())) {
                    if (!this.hasReadAccess) {
                        new Handler().post(new Runnable() { // from class: de.bodymindpower.mfile.MFile.8
                            @Override // java.lang.Runnable
                            public void run() {
                                MFile.this.form.askPermission("android.permission.READ_EXTERNAL_STORAGE", new PermissionResultHandler() { // from class: de.bodymindpower.mfile.MFile.8.1
                                    @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                                    public void HandlePermissionResponse(String str2, boolean z) {
                                        MFile.this.hasReadAccess = z;
                                    }
                                });
                            }
                        });
                    }
                    if (this.hasReadAccess) {
                        final FileInputStream fileInputStreamOpenFile = FileUtil.openFile(getAbsoluteFilePath(str));
                        AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.9
                            @Override // java.lang.Runnable
                            public void run() throws Throwable {
                                MFile.this.AsyncRead(fileInputStreamOpenFile, str);
                            }
                        });
                        return;
                    }
                    return;
                }
                final FileInputStream fileInputStream = new FileInputStream(str);
                AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.7
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        MFile.this.AsyncRead(fileInputStream, str);
                    }
                });
                return;
            }
            final String absoluteFilePath = getAbsoluteFilePath(str);
            final FileInputStream fileInputStream2 = new FileInputStream(absoluteFilePath);
            AsynchUtil.runAsynchronously(new Runnable() { // from class: de.bodymindpower.mfile.MFile.10
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    MFile.this.AsyncRead(fileInputStream2, absoluteFilePath);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AsyncRead(InputStream inputStream, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                try {
                    inputStreamReader = new InputStreamReader(inputStream);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[4096];
                while (true) {
                    int i = inputStreamReader.read(cArr, 0, 4096);
                    if (i <= 0) {
                        break;
                    } else {
                        stringWriter.write(cArr, 0, i);
                    }
                }
                final String strNormalizeNewLines = normalizeNewLines(stringWriter.toString());
                this.activity.runOnUiThread(new Runnable() { // from class: de.bodymindpower.mfile.MFile.11
                    @Override // java.lang.Runnable
                    public void run() {
                        MFile.this.GotText(strNormalizeNewLines);
                    }
                });
                inputStreamReader.close();
            } catch (IOException e2) {
                e = e2;
                inputStreamReader2 = inputStreamReader;
                e.printStackTrace();
                if (inputStreamReader2 != null) {
                    inputStreamReader2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader2 = inputStreamReader;
                if (inputStreamReader2 != null) {
                    try {
                        inputStreamReader2.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private String normalizeNewLines(String str) {
        return str.replaceAll(HTTP.CRLF, "\n");
    }

    @SimpleEvent(description = "Event indicating that the contents from the file have been read.")
    public void GotText(String str) {
        EventDispatcher.dispatchEvent(this, "GotText", str);
    }

    @SimpleEvent(description = "Event indicating that the contents of the file have been written.")
    public void AfterFileSaved(String str) {
        EventDispatcher.dispatchEvent(this, "AfterFileSaved", str);
    }

    public String getExternalStoragePath() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.context.getExternalFilesDir(null).getAbsolutePath();
        }
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    private String getReplFilePath() {
        if (Build.VERSION.SDK_INT >= 29) {
            return getExternalStoragePath() + "/data/";
        }
        return getExternalStoragePath() + "/AppInventor/data/";
    }

    @SimpleFunction(description = "Deletes a file. Use a full path: file:///...")
    public void Delete(String str) {
        File file = new File(getAbsoluteFilePath(str));
        if (file.exists()) {
            file.delete();
        }
    }

    @SimpleFunction(description = "Check if a file exists. Use a full path: file:///...")
    public boolean Exists(String str) {
        return new File(getAbsoluteFilePath(str)).exists();
    }

    @SimpleFunction(description = "Creates a new directory if it does not exists. On Android 11+ you can only create it in the Shared folders: /Documents & /Download. Use a full path: file:///...")
    public void CreateDirectory(String str) {
        File file = new File(getAbsoluteFilePath(str));
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    @SimpleProperty(description = "Get the API Level of the device.")
    public int SdkVersion() {
        return Build.VERSION.SDK_INT;
    }
}
