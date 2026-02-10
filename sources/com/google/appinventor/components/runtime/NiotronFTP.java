package com.google.appinventor.components.runtime;

import android.os.Handler;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.commons.net.ftp.FTPClient;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE, android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.CONNECTIVITY, description = "A new component ", iconName = "images/fTP.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "commons-net.jar")
/* loaded from: classes.dex */
public final class NiotronFTP extends AndroidNonvisibleComponent {
    private Handler a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f962a;

    /* renamed from: a, reason: collision with other field name */
    private String f963a;

    /* renamed from: a, reason: collision with other field name */
    private FTPClient f964a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    public NiotronFTP(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f963a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "NiotronFTP";
        this.f962a = componentContainer;
        this.f964a = new FTPClient();
        this.a = new Handler();
    }

    @SimpleFunction(description = "Connects to the FTP Server")
    public void Connect() {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (NiotronFTP.this.b == "") {
                        NiotronFTP.this.f964a.connect(NiotronFTP.this.f963a);
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.Connected();
                            }
                        });
                    } else {
                        NiotronFTP.this.f964a.connect(NiotronFTP.this.f963a + ":" + NiotronFTP.this.b);
                    }
                } catch (IOException e) {
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.ConnectError();
                        }
                    });
                    Log.d(NiotronFTP.this.f, e.toString());
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Disconnects the FTP Server")
    public void Disconnect() {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NiotronFTP.this.f964a.disconnect();
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.Disconnected();
                        }
                    });
                } catch (IOException e) {
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.DisconnectError();
                        }
                    });
                    Log.d(NiotronFTP.this.f, e.toString());
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Logs in the user")
    public void Login() {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (NiotronFTP.this.f964a.login(NiotronFTP.this.c, NiotronFTP.this.d)) {
                        if (!NiotronFTP.this.e.isEmpty()) {
                            NiotronFTP.this.f964a.changeWorkingDirectory(NiotronFTP.this.e);
                        }
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.LoginResult(true);
                            }
                        });
                        return;
                    }
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.LoginResult(false);
                        }
                    });
                } catch (IOException e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.5.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.LoginResult(false);
                        }
                    });
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Logs out the user")
    public void Logout() {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NiotronFTP.this.f964a.logout();
                } catch (IOException e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Makes a new directory")
    public void MakeDirectory(final String str) {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NiotronFTP.this.f964a.makeDirectory(str);
                } catch (IOException e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Deletes the specified directory")
    public void DeleteDirectory(final String str) {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NiotronFTP.this.f964a.removeDirectory(str);
                } catch (IOException e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Downloads the file specified")
    public void DownloadFile(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.9
            @Override // java.lang.Runnable
            public void run() throws IOException {
                try {
                    NiotronFTP.this.f964a.enterLocalPassiveMode();
                    NiotronFTP.this.f964a.setFileType(2);
                    FileOutputStream fileOutputStream = new FileOutputStream(new java.io.File(str));
                    boolean zRetrieveFile = NiotronFTP.this.f964a.retrieveFile(str2, fileOutputStream);
                    fileOutputStream.close();
                    if (zRetrieveFile) {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.DownloadSuccessful();
                            }
                        });
                    } else {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.9.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.DownloadFailed();
                            }
                        });
                    }
                } catch (Exception e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.9.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.DownloadFailed();
                        }
                    });
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Uploads the file specified")
    public void UploadFile(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.10
            @Override // java.lang.Runnable
            public void run() throws IOException {
                try {
                    NiotronFTP.this.f964a.enterLocalPassiveMode();
                    NiotronFTP.this.f964a.setFileType(2);
                    FileInputStream fileInputStream = new FileInputStream(new java.io.File(str));
                    boolean zStoreFile = NiotronFTP.this.f964a.storeFile("/" + str2, fileInputStream);
                    fileInputStream.close();
                    if (zStoreFile) {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.10.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.UploadSuccessful();
                            }
                        });
                    } else {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.10.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.UploadFailed();
                            }
                        });
                    }
                } catch (Exception e) {
                    Log.d(NiotronFTP.this.f, e.toString());
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.10.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.UploadFailed();
                        }
                    });
                }
            }
        }).start();
    }

    @SimpleFunction(description = "Returns the list of available files")
    @Deprecated
    public YailList GetFileList() {
        try {
            return YailList.makeList(this.f964a.listNames());
        } catch (IOException unused) {
            return YailList.makeEmptyList();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.appinventor.components.runtime.NiotronFTP$11] */
    @SimpleFunction(description = "Returns the list of available files")
    public void GetListOfFiles() {
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronFTP.11
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                final YailList yailListMakeEmptyList = YailList.makeEmptyList();
                try {
                    yailListMakeEmptyList = YailList.makeList(NiotronFTP.this.f964a.listNames());
                } catch (IOException unused) {
                }
                NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NiotronFTP.this.GotFileList(yailListMakeEmptyList);
                    }
                });
            }
        }.start();
    }

    @SimpleFunction(description = "Renames the remote file")
    public void Rename(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (NiotronFTP.this.f964a.rename(str, str2)) {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.RenameSuccessful();
                            }
                        });
                    } else {
                        NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                NiotronFTP.this.RenameFailed();
                            }
                        });
                    }
                } catch (IOException unused) {
                    NiotronFTP.this.a.post(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFTP.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFTP.this.RenameFailed();
                        }
                    });
                }
            }
        }).start();
    }

    @SimpleProperty(description = "Set the FTP server host here")
    @DesignerProperty
    public void Host(String str) {
        this.f963a = str;
    }

    @SimpleProperty(description = "Set the FTP server host here")
    @DesignerProperty
    public void Password(String str) {
        this.d = str;
    }

    @SimpleProperty(description = "FTP FTP port")
    @DesignerProperty
    public void Port(String str) {
        this.b = str;
    }

    @SimpleProperty(description = "Set FTP username")
    @DesignerProperty
    public void Username(String str) {
        this.c = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.appinventor.components.runtime.NiotronFTP$3] */
    @SimpleProperty(description = "Set the working directory")
    @DesignerProperty
    public void WorkingDirectory(final String str) {
        this.e = str;
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronFTP.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    NiotronFTP.this.f964a.changeWorkingDirectory(str);
                } catch (Exception unused) {
                }
            }
        }.start();
    }

    @SimpleEvent(description = "Upload successful")
    public void UploadSuccessful() {
        EventDispatcher.dispatchEvent(this, "UploadSuccessful", new Object[0]);
    }

    @SimpleEvent(description = "Upload failed")
    public void UploadFailed() {
        EventDispatcher.dispatchEvent(this, "UploadFailed", new Object[0]);
    }

    @SimpleEvent(description = "Download successful")
    public void DownloadSuccessful() {
        EventDispatcher.dispatchEvent(this, "DownloadSuccessful", new Object[0]);
    }

    @SimpleEvent(description = "Download failed")
    public void DownloadFailed() {
        EventDispatcher.dispatchEvent(this, "DownloadFailed", new Object[0]);
    }

    @SimpleFunction(description = "Got List Of Files")
    public void GotFileList(YailList yailList) {
        EventDispatcher.dispatchEvent(this, "GotFileList", yailList);
    }

    @SimpleEvent(description = "Error while connecting")
    public void ConnectError() {
        EventDispatcher.dispatchEvent(this, "ConnectError", new Object[0]);
    }

    @SimpleEvent(description = "Connected to server")
    public void Connected() {
        EventDispatcher.dispatchEvent(this, "Connected", new Object[0]);
    }

    @SimpleEvent(description = "Error while disconnecting")
    public void DisconnectError() {
        EventDispatcher.dispatchEvent(this, "DisconnectError", new Object[0]);
    }

    @SimpleEvent(description = "Disconnected from server")
    public void Disconnected() {
        EventDispatcher.dispatchEvent(this, "Disconnected", new Object[0]);
    }

    @SimpleEvent(description = "Renaming file successful")
    public void RenameSuccessful() {
        EventDispatcher.dispatchEvent(this, "RenameSuccessful", new Object[0]);
    }

    @SimpleEvent(description = "Renaming file failed")
    public void RenameFailed() {
        EventDispatcher.dispatchEvent(this, "RenameFailed", new Object[0]);
    }

    @SimpleEvent(description = "Login result got")
    public void LoginResult(boolean z) {
        EventDispatcher.dispatchEvent(this, "LoginResult", Boolean.valueOf(z));
    }
}
