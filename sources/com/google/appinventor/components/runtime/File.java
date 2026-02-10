package com.google.appinventor.components.runtime;

import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.FileScope;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.Continuation;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileAccessMode;
import com.google.appinventor.components.runtime.util.FileOperation;
import com.google.appinventor.components.runtime.util.FileStreamReadOperation;
import com.google.appinventor.components.runtime.util.FileStreamWriteOperation;
import com.google.appinventor.components.runtime.util.FileUtil;
import com.google.appinventor.components.runtime.util.FileWriteOperation;
import com.google.appinventor.components.runtime.util.IOUtils;
import com.google.appinventor.components.runtime.util.ScopedFile;
import com.google.appinventor.components.runtime.util.SingleFileOperation;
import com.google.appinventor.components.runtime.util.Synchronizer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@DesignerComponent(category = ComponentCategory.STORAGE, description = "Non-visible component for storing and retrieving files. Use this component to write or read files on your device. The default behaviour is to write files to the private data directory associated with your App. The Companion is special cased to write files to a public directory for debugging. Use the More information link to read more about how the File component uses paths and scopes to manage access to files.", iconName = "images/file.png", nonVisible = true, version = 4)
@SimpleObject
/* loaded from: classes.dex */
public class File extends AndroidNonvisibleComponent implements Component {
    private static final String a = "FileComponent";

    /* renamed from: a, reason: collision with other field name */
    private FileScope f401a;

    @SimpleProperty(userVisible = false)
    @UsesPermissions({"android.permission.READ_EXTERNAL_STORAGE"})
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ReadPermission(boolean z) {
    }

    @SimpleProperty(userVisible = false)
    @UsesPermissions({"android.permission.WRITE_EXTERNAL_STORAGE"})
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void WritePermission(boolean z) {
    }

    public File(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f401a = FileScope.App;
        DefaultScope(FileScope.App);
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "App", editorType = PropertyTypeConstants.PROPERTY_TYPE_FILESCOPE)
    public void DefaultScope(FileScope fileScope) {
        this.f401a = fileScope;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, userVisible = false)
    @Deprecated
    public void LegacyMode(boolean z) {
        this.f401a = z ? FileScope.Legacy : FileScope.App;
    }

    @SimpleProperty(description = "Allows app to access files from the root of the external storage directory (legacy mode).")
    @Deprecated
    public boolean LegacyMode() {
        return this.f401a == FileScope.Legacy;
    }

    @SimpleProperty
    public void Scope(FileScope fileScope) {
        this.f401a = fileScope;
    }

    @SimpleProperty
    public FileScope Scope() {
        return this.f401a;
    }

    @SimpleFunction
    public void MakeDirectory(FileScope fileScope, String str, final Continuation<Boolean> continuation) {
        if (fileScope == FileScope.Asset) {
            this.form.dispatchErrorOccurredEvent(this, "MakeDirectory", ErrorMessages.ERROR_CANNOT_MAKE_DIRECTORY, str);
        } else {
            new SingleFileOperation(this.form, this, "MakeDirectory", str, fileScope, FileAccessMode.WRITE, false) { // from class: com.google.appinventor.components.runtime.File.1
                @Override // com.google.appinventor.components.runtime.util.SingleFileOperation
                public void processFile(ScopedFile scopedFile) {
                    java.io.File fileResolve = scopedFile.resolve(this.form);
                    if (fileResolve.exists()) {
                        if (fileResolve.isDirectory()) {
                            onSuccess();
                            return;
                        } else {
                            reportError(ErrorMessages.ERROR_FILE_EXISTS_AT_PATH, fileResolve.getAbsolutePath());
                            return;
                        }
                    }
                    if (fileResolve.mkdirs()) {
                        onSuccess();
                    } else {
                        reportError(ErrorMessages.ERROR_CANNOT_MAKE_DIRECTORY, fileResolve.getAbsolutePath());
                    }
                }

                public void onSuccess() {
                    this.form.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            continuation.call(true);
                        }
                    });
                }
            }.run();
        }
    }

    @SimpleFunction
    public void RemoveDirectory(FileScope fileScope, String str, final boolean z, Continuation<Boolean> continuation) throws FileUtil.FileException {
        if (fileScope == FileScope.Asset) {
            this.form.dispatchErrorOccurredEvent(this, "RemoveDirectory", ErrorMessages.ERROR_CANNOT_REMOVE_DIRECTORY, str);
            return;
        }
        final Synchronizer synchronizer = new Synchronizer();
        new FileOperation.Builder(this.form, this, "RemoveDirectory").addFile(fileScope, str, FileAccessMode.WRITE).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.3
            @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
            public void call(ScopedFile[] scopedFileArr) {
                try {
                    synchronizer.wakeup(Boolean.valueOf(FileUtil.removeDirectory(scopedFileArr[0].resolve(File.this.form), z)));
                } catch (Exception e) {
                    synchronizer.caught(e);
                }
            }
        }).build().run();
        AsynchUtil.finish(synchronizer, continuation);
    }

    @SimpleFunction
    public void ListDirectory(FileScope fileScope, String str, Continuation<List<String>> continuation) throws FileUtil.FileException {
        if (fileScope == FileScope.Asset && !this.form.isRepl()) {
            try {
                continuation.call(FileUtil.listDirectory(this.form, new ScopedFile(fileScope, str)));
                return;
            } catch (IOException unused) {
                this.form.dispatchErrorOccurredEvent(this, "ListDirectory", ErrorMessages.ERROR_CANNOT_LIST_DIRECTORY, str);
                return;
            }
        }
        if (!str.contains("/")) {
            str = str + "/";
        }
        final Synchronizer synchronizer = new Synchronizer();
        new FileOperation.Builder(this.form, this, "ListDirectory").setAskPermission(true).setAsynchronous(true).addFile(fileScope, str, FileAccessMode.READ).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.4
            @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
            public void call(ScopedFile[] scopedFileArr) throws IOException {
                Log.d(File.a, "Listing directory " + scopedFileArr[0]);
                List<String> listListDirectory = FileUtil.listDirectory(File.this.form, scopedFileArr[0]);
                if (listListDirectory == null) {
                    listListDirectory = Collections.emptyList();
                }
                synchronizer.wakeup(listListDirectory);
            }
        }).build().run();
        AsynchUtil.finish(synchronizer, continuation);
    }

    @SimpleFunction
    public void IsDirectory(FileScope fileScope, String str, Continuation<Boolean> continuation) throws IOException, FileUtil.FileException {
        if (fileScope == FileScope.Asset && !this.form.isRepl()) {
            try {
                String[] list = this.form.getAssets().list(str);
                Log.d(a, "contents of " + str + " = " + Arrays.toString(list));
                continuation.call(Boolean.valueOf(list != null && list.length > 0));
                return;
            } catch (IOException unused) {
                this.form.dispatchErrorOccurredEvent(this, "IsDirectory", ErrorMessages.ERROR_DIRECTORY_DOES_NOT_EXIST, str);
                return;
            }
        }
        final Synchronizer synchronizer = new Synchronizer();
        new FileOperation.Builder(this.form, this, "IsDirectory").addFile(fileScope, str, FileAccessMode.READ).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.5
            @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
            public void call(ScopedFile[] scopedFileArr) {
                Log.d(File.a, "IsDirectory " + scopedFileArr[0]);
                synchronizer.wakeup(Boolean.valueOf(scopedFileArr[0].resolve(File.this.form).isDirectory()));
            }
        }).build().run();
        AsynchUtil.finish(synchronizer, continuation);
    }

    @SimpleFunction
    public void CopyFile(FileScope fileScope, String str, FileScope fileScope2, String str2, Continuation<Boolean> continuation) throws FileUtil.FileException {
        if (fileScope2 == FileScope.Asset) {
            this.form.dispatchErrorOccurredEvent(this, "CopyFile", ErrorMessages.ERROR_CANNOT_WRITE_ASSET, str2);
            throw new StopBlocksExecution();
        }
        final Synchronizer synchronizer = new Synchronizer();
        new FileOperation.Builder(this.form, this, "CopyFile").addFile(fileScope, str, FileAccessMode.READ).addFile(fileScope2, str2, FileAccessMode.WRITE).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
            public void call(ScopedFile[] scopedFileArr) throws Throwable {
                OutputStream outputStream;
                InputStream inputStreamOpenForReading;
                java.io.File parentFile = scopedFileArr[1].resolve(File.this.form).getParentFile();
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    File.this.form.dispatchErrorOccurredEvent(File.this, "CopyFile", ErrorMessages.ERROR_CANNOT_MAKE_DIRECTORY, parentFile.getAbsolutePath());
                    synchronizer.caught(new IOException());
                    return;
                }
                OutputStream outputStreamOpenForWriting = null;
                try {
                    inputStreamOpenForReading = FileUtil.openForReading(File.this.form, scopedFileArr[0]);
                } catch (IOException e) {
                    e = e;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    outputStream = null;
                }
                try {
                    outputStreamOpenForWriting = FileUtil.openForWriting(File.this.form, scopedFileArr[1]);
                    FileUtil.copy(inputStreamOpenForReading, outputStreamOpenForWriting);
                    IOUtils.closeQuietly(File.a, inputStreamOpenForReading);
                    IOUtils.closeQuietly(File.a, outputStreamOpenForWriting);
                    synchronizer.wakeup(true);
                } catch (IOException e2) {
                    e = e2;
                    outputStream = outputStreamOpenForWriting;
                    outputStreamOpenForWriting = inputStreamOpenForReading;
                    try {
                        Log.w(File.a, "Unable to copy file", e);
                        File.this.form.dispatchErrorOccurredEvent(File.this, "CopyFile", ErrorMessages.ERROR_CANNOT_COPY_MEDIA, scopedFileArr[0].getFileName());
                        synchronizer.caught(e);
                        IOUtils.closeQuietly(File.a, outputStreamOpenForWriting);
                        IOUtils.closeQuietly(File.a, outputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        IOUtils.closeQuietly(File.a, outputStreamOpenForWriting);
                        IOUtils.closeQuietly(File.a, outputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = outputStreamOpenForWriting;
                    outputStreamOpenForWriting = inputStreamOpenForReading;
                    IOUtils.closeQuietly(File.a, outputStreamOpenForWriting);
                    IOUtils.closeQuietly(File.a, outputStream);
                    throw th;
                }
            }
        }).build().run();
        AsynchUtil.finish(synchronizer, continuation);
    }

    @SimpleFunction
    public void MoveFile(FileScope fileScope, String str, FileScope fileScope2, String str2, Continuation<Boolean> continuation) throws FileUtil.FileException {
        if (fileScope == FileScope.Asset) {
            this.form.dispatchErrorOccurredEvent(this, "MoveFile", ErrorMessages.ERROR_CANNOT_DELETE_ASSET, str);
        } else {
            if (fileScope2 == FileScope.Asset) {
                this.form.dispatchErrorOccurredEvent(this, "MoveFile", ErrorMessages.ERROR_CANNOT_WRITE_ASSET, str2);
                return;
            }
            final Synchronizer synchronizer = new Synchronizer();
            new FileOperation.Builder(this.form, this, "MoveFile").addFile(fileScope, str, FileAccessMode.READ).addFile(fileScope2, str2, FileAccessMode.WRITE).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.7
                @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
                public void call(ScopedFile[] scopedFileArr) throws IOException {
                    synchronizer.wakeup(Boolean.valueOf(FileUtil.moveFile(File.this.form, scopedFileArr[0], scopedFileArr[1])));
                }
            }).build().run();
            AsynchUtil.finish(synchronizer, continuation);
        }
    }

    @SimpleFunction
    public void Exists(FileScope fileScope, String str, Continuation<Boolean> continuation) throws FileUtil.FileException {
        final Synchronizer synchronizer = new Synchronizer();
        new FileOperation.Builder(this.form, this, "Exists").addFile(fileScope, str, FileAccessMode.READ).addCommand(new FileOperation.FileInvocation() { // from class: com.google.appinventor.components.runtime.File.8
            @Override // com.google.appinventor.components.runtime.util.FileOperation.FileInvocation
            public void call(ScopedFile[] scopedFileArr) {
                synchronizer.wakeup(Boolean.valueOf(scopedFileArr[0].resolve(File.this.form).exists()));
            }
        }).build().run();
        AsynchUtil.finish(synchronizer, continuation);
    }

    @SimpleFunction
    public String MakeFullPath(FileScope fileScope, String str) {
        return FileUtil.resolveFileName(this.form, str, fileScope);
    }

    @SimpleFunction(description = "Saves text to a file. If the filename begins with a slash (/) the file is written to the sdcard. For example writing to /myFile.txt will write the file to /sdcard/myFile.txt. If the filename does not start with a slash, it will be written in the programs private data directory where it will not be accessible to other programs on the phone. There is a special exception for the AI Companion where these files are written to /sdcard/AppInventor/data to facilitate debugging. Note that this block will overwrite a file if it already exists.\n\nIf you want to add content to a file use the append block.")
    public void SaveFile(String str, String str2) throws FileUtil.FileException {
        a(str2, "SaveFile", str, false);
    }

    @SimpleFunction(description = "Appends text to the end of a file storage, creating the file if it does not exist. See the help text under SaveFile for information about where files are written.")
    public void AppendToFile(String str, String str2) throws FileUtil.FileException {
        a(str2, "AppendToFile", str, true);
    }

    @SimpleFunction(description = "Reads text from a file in storage. Prefix the filename with / to read from a specific file on the SD card. for instance /myFile.txt will read the file /sdcard/myFile.txt. To read assets packaged with an application (also works for the Companion) start the filename with // (two slashes). If a filename does not start with a slash, it will be read from the applications private storage (for packaged apps) and from /sdcard/AppInventor/data for the Companion.")
    public void ReadFrom(String str) {
        try {
            new FileStreamReadOperation(this.form, this, "ReadFrom", str, this.f401a, true) { // from class: com.google.appinventor.components.runtime.File.9
                @Override // com.google.appinventor.components.runtime.util.FileStreamReadOperation
                public boolean process(String str2) {
                    final String strNormalizeNewLines = IOUtils.normalizeNewLines(str2);
                    this.form.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            File.this.GotText(strNormalizeNewLines);
                        }
                    });
                    return true;
                }

                @Override // com.google.appinventor.components.runtime.util.FileStreamOperation
                public void onError(IOException iOException) {
                    if (iOException instanceof FileNotFoundException) {
                        Log.e(File.a, "FileNotFoundException", iOException);
                        this.form.dispatchErrorOccurredEvent(File.this, "ReadFrom", ErrorMessages.ERROR_CANNOT_FIND_FILE, this.fileName);
                    } else {
                        Log.e(File.a, "IOException", iOException);
                        this.form.dispatchErrorOccurredEvent(File.this, "ReadFrom", ErrorMessages.ERROR_CANNOT_READ_FILE, this.fileName);
                    }
                }
            }.run();
        } catch (StopBlocksExecution unused) {
        }
    }

    @SimpleFunction(description = "Deletes a file from storage. Prefix the filename with / to delete a specific file in the SD card, for instance /myFile.txt. will delete the file /sdcard/myFile.txt. If the file does not begin with a /, then the file located in the programs private storage will be deleted. Starting the file with // is an error because assets files cannot be deleted.")
    public void Delete(String str) {
        if (str.startsWith("//")) {
            this.form.dispatchErrorOccurredEvent(this, "Delete", ErrorMessages.ERROR_CANNOT_DELETE_ASSET, str);
        } else {
            try {
                new FileWriteOperation(this.form, this, "Delete", str, this.f401a, false, true) { // from class: com.google.appinventor.components.runtime.File.10
                    @Override // com.google.appinventor.components.runtime.util.FileStreamOperation, com.google.appinventor.components.runtime.util.SingleFileOperation
                    public void processFile(ScopedFile scopedFile) {
                        java.io.File fileResolve = scopedFile.resolve(this.form);
                        if (!fileResolve.exists() || fileResolve.delete()) {
                            return;
                        }
                        this.form.dispatchErrorOccurredEvent(File.this, "Delete", ErrorMessages.ERROR_CANNOT_DELETE_FILE, this.fileName);
                    }
                }.run();
            } catch (StopBlocksExecution unused) {
            }
        }
    }

    private void a(final String str, String str2, final String str3, boolean z) throws FileUtil.FileException {
        if (str.startsWith("//")) {
            this.form.dispatchErrorOccurredEvent(this, str2, ErrorMessages.ERROR_CANNOT_WRITE_ASSET, str);
            return;
        }
        if (str.startsWith("/")) {
            FileUtil.checkExternalStorageWriteable();
        }
        try {
            new FileStreamWriteOperation(this.form, this, str2, str, this.f401a, z, true) { // from class: com.google.appinventor.components.runtime.File.2
                @Override // com.google.appinventor.components.runtime.util.FileStreamOperation, com.google.appinventor.components.runtime.util.SingleFileOperation
                public void processFile(ScopedFile scopedFile) throws IOException {
                    boolean zCreateNewFile;
                    java.io.File fileResolve = scopedFile.resolve(this.form);
                    if (!fileResolve.exists()) {
                        try {
                            IOUtils.mkdirs(fileResolve);
                            zCreateNewFile = fileResolve.createNewFile();
                        } catch (IOException unused) {
                            Log.e(File.a, "Unable to create file " + fileResolve.getAbsolutePath());
                            zCreateNewFile = false;
                        }
                        if (!zCreateNewFile) {
                            this.form.dispatchErrorOccurredEvent(File.this, this.method, ErrorMessages.ERROR_CANNOT_CREATE_FILE, fileResolve.getAbsolutePath());
                            return;
                        }
                    }
                    super.processFile(scopedFile);
                }

                @Override // com.google.appinventor.components.runtime.util.FileStreamWriteOperation
                public boolean process(OutputStreamWriter outputStreamWriter) throws IOException {
                    outputStreamWriter.write(str3);
                    outputStreamWriter.flush();
                    this.form.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            File.this.AfterFileSaved(str);
                        }
                    });
                    return true;
                }

                @Override // com.google.appinventor.components.runtime.util.FileStreamOperation
                public void onError(IOException iOException) {
                    super.onError(iOException);
                    this.form.dispatchErrorOccurredEvent(File.this, this.method, ErrorMessages.ERROR_CANNOT_WRITE_TO_FILE, getFile().getAbsolutePath());
                }
            }.run();
        } catch (StopBlocksExecution unused) {
        }
    }

    @SimpleEvent(description = "Event indicating that the contents from the file have been read.")
    public void GotText(String str) {
        EventDispatcher.dispatchEvent(this, "GotText", str);
    }

    @SimpleEvent(description = "Event indicating that the contents of the file have been written.")
    public void AfterFileSaved(String str) {
        EventDispatcher.dispatchEvent(this, "AfterFileSaved", str);
    }
}
