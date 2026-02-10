package com.google.appinventor.components.runtime.util;

import android.R;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.provider.Contacts;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.VideoView;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.errors.PermissionException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MediaUtil {
    private static final String a = "MediaUtil";

    /* renamed from: a, reason: collision with other field name */
    private static final Map<String, File> f1936a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private static ConcurrentHashMap<String, String> f1937a = new ConcurrentHashMap<>(2);

    private enum b {
        ASSET,
        REPL_ASSET,
        SDCARD,
        FILE_URL,
        URL,
        CONTENT_URI,
        CONTACT_URI
    }

    private MediaUtil() {
    }

    static String a(String str) throws IOException {
        try {
            return new File(new URL(str).toURI()).getAbsolutePath();
        } catch (IllegalArgumentException unused) {
            throw new IOException("Unable to determine file path of file url " + str);
        } catch (Exception unused2) {
            throw new IOException("Unable to determine file path of file url " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b b(Form form, String str) {
        if (str.startsWith(QUtil.getExternalStoragePath(form)) || str.startsWith("/sdcard/")) {
            return b.SDCARD;
        }
        if (str.startsWith("content://contacts/")) {
            return b.CONTACT_URI;
        }
        if (str.startsWith("content://")) {
            return b.CONTENT_URI;
        }
        try {
            new URL(str);
            if (str.startsWith("file:")) {
                return b.FILE_URL;
            }
            return b.URL;
        } catch (MalformedURLException unused) {
            if (form instanceof ReplForm) {
                if (((ReplForm) form).isAssetsLoaded()) {
                    return b.REPL_ASSET;
                }
                return b.ASSET;
            }
            return b.ASSET;
        }
    }

    @Deprecated
    public static boolean isExternalFileUrl(String str) {
        Log.w(a, "Calling deprecated version of isExternalFileUrl", new IllegalAccessException());
        StringBuilder sb = new StringBuilder();
        sb.append("file://");
        sb.append(QUtil.getExternalStoragePath(Form.getActiveForm()));
        return str.startsWith(sb.toString()) || str.startsWith("file:///sdcard/");
    }

    public static boolean isExternalFileUrl(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("file://");
        sb.append(QUtil.getExternalStorageDir(context));
        return str.startsWith(sb.toString()) || str.startsWith("file:///sdcard");
    }

    @Deprecated
    public static boolean isExternalFile(String str) {
        Log.w(a, "Calling deprecated version of isExternalFile", new IllegalAccessException());
        return str.startsWith(QUtil.getExternalStoragePath(Form.getActiveForm())) || str.startsWith("/sdcard/") || isExternalFileUrl(Form.getActiveForm(), str);
    }

    public static boolean isExternalFile(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return false;
        }
        return str.startsWith(QUtil.getExternalStoragePath(context)) || str.startsWith("/sdcard/") || isExternalFileUrl(context, str);
    }

    /* renamed from: a, reason: collision with other method in class */
    private static String m289a(Form form, String str) throws IOException {
        if (!f1937a.containsKey(str)) {
            String strM291b = m291b(form, str);
            if (strM291b == null) {
                return null;
            }
            f1937a.put(str, strM291b);
        }
        return f1937a.get(str);
    }

    /* renamed from: b, reason: collision with other method in class */
    private static String m291b(Form form, String str) throws IOException {
        String[] list = form.getAssets().list("");
        int length = Array.getLength(list);
        for (int i = 0; i < length; i++) {
            String str2 = list[i];
            if (str2.equalsIgnoreCase(str)) {
                return str2;
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static InputStream m287a(Form form, String str) throws IOException {
        try {
            return form.getAssets().open(str);
        } catch (IOException e) {
            String strM289a = m289a(form, str);
            if (strM289a == null) {
                throw e;
            }
            return form.getAssets().open(strM289a);
        }
    }

    /* renamed from: com.google.appinventor.components.runtime.util.MediaUtil$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ASSET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.REPL_ASSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.SDCARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.FILE_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.URL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.CONTENT_URI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.CONTACT_URI.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: collision with other method in class */
    public static InputStream m290b(Form form, String str, b bVar) throws IOException {
        InputStream inputStreamOpenContactPhotoInputStream;
        switch (AnonymousClass5.a[bVar.ordinal()]) {
            case 1:
                return m287a(form, str);
            case 2:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                return new FileInputStream(new File(URI.create(form.getAssetPath(str))));
            case 3:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                return new FileInputStream(str);
            case 4:
                if (isExternalFileUrl(form, str) && RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                return form.getContentResolver().openInputStream(Uri.parse(str));
            case 7:
                if (SdkLevel.getLevel() >= 12) {
                    inputStreamOpenContactPhotoInputStream = HoneycombMR1Util.openContactPhotoInputStreamHelper(form.getContentResolver(), Uri.parse(str));
                } else {
                    inputStreamOpenContactPhotoInputStream = Contacts.People.openContactPhotoInputStream(form.getContentResolver(), Uri.parse(str));
                }
                if (inputStreamOpenContactPhotoInputStream != null) {
                    return inputStreamOpenContactPhotoInputStream;
                }
                throw new IOException("Unable to open contact photo " + str + ".");
            default:
                throw new IOException("Unable to open media " + str + ".");
        }
        return new URL(str).openStream();
    }

    public static InputStream openMedia(Form form, String str) throws IOException {
        return m290b(form, str, b(form, str));
    }

    public static File copyMediaToTempFile(Form form, String str) throws IOException {
        return a(form, str, b(form, str));
    }

    private static File a(Form form, String str, b bVar) throws IOException {
        InputStream inputStreamM290b = m290b(form, str, bVar);
        File fileCreateTempFile = null;
        try {
            try {
                fileCreateTempFile = File.createTempFile("AI_Media_", null);
                fileCreateTempFile.deleteOnExit();
                FileUtil.writeStreamToFile(inputStreamM290b, fileCreateTempFile.getAbsolutePath());
                return fileCreateTempFile;
            } catch (IOException e) {
                if (fileCreateTempFile != null) {
                    Log.e(a, "Could not copy media " + str + " to temp file " + fileCreateTempFile.getAbsolutePath());
                    fileCreateTempFile.delete();
                } else {
                    Log.e(a, "Could not copy media " + str + " to temp file.");
                }
                throw e;
            }
        } finally {
            inputStreamM290b.close();
        }
    }

    private static File b(Form form, String str, b bVar) throws IOException {
        File file = f1936a.get(str);
        if (file != null && file.exists()) {
            return file;
        }
        Log.i(a, "Copying media " + str + " to temp file...");
        File fileA = a(form, str, bVar);
        Log.i(a, "Finished copying media " + str + " to temp file " + fileA.getAbsolutePath());
        f1936a.put(str, fileA);
        return fileA;
    }

    public static BitmapDrawable getBitmapDrawable(Form form, String str) throws IOException {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (Form.highQuality) {
            return getHighQualityImage(form, str);
        }
        final Synchronizer synchronizer = new Synchronizer();
        getBitmapDrawableAsync(form, str, new AsyncCallbackPair<BitmapDrawable>() { // from class: com.google.appinventor.components.runtime.util.MediaUtil.1
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str2) {
                synchronizer.error(str2);
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(BitmapDrawable bitmapDrawable) {
                synchronizer.wakeup(bitmapDrawable);
            }
        });
        synchronizer.waitfor();
        BitmapDrawable bitmapDrawable = (BitmapDrawable) synchronizer.getResult();
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        String error = synchronizer.getError();
        if (error.startsWith("PERMISSION_DENIED:")) {
            throw new PermissionException(error.split(":")[1]);
        }
        throw new IOException(error);
    }

    public static BitmapDrawable getHighQualityImage(final Form form, final String str) throws IOException {
        final Synchronizer synchronizer = new Synchronizer();
        final AsyncCallbackPair<BitmapDrawable> asyncCallbackPair = new AsyncCallbackPair<BitmapDrawable>() { // from class: com.google.appinventor.components.runtime.util.MediaUtil.2
            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onFailure(String str2) {
                synchronizer.error(str2);
            }

            @Override // com.google.appinventor.components.runtime.util.AsyncCallbackPair
            public void onSuccess(BitmapDrawable bitmapDrawable) {
                synchronizer.wakeup(bitmapDrawable);
            }
        };
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.util.MediaUtil.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BitmapDrawable drawable = getDrawable();
                    if (drawable == null) {
                        asyncCallbackPair.onFailure("Image Not Found");
                    } else {
                        asyncCallbackPair.onSuccess(drawable);
                    }
                } catch (PermissionException e) {
                    asyncCallbackPair.onFailure("PERMISSION_DENIED:" + e.getPermissionNeeded());
                } catch (Exception e2) {
                    asyncCallbackPair.onFailure(e2.getMessage());
                }
            }

            public BitmapDrawable getDrawable() throws Exception {
                switch (AnonymousClass5.a[MediaUtil.b(form, str).ordinal()]) {
                    case 1:
                        return (BitmapDrawable) Drawable.createFromStream(form.getAssets().open(str), null);
                    case 2:
                        if (RUtil.needsFilePermission(form, str, null)) {
                            form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                        }
                        return (BitmapDrawable) Drawable.createFromPath(new File(URI.create(form.getAssetPath(str))).toString());
                    case 3:
                        if (RUtil.needsFilePermission(form, str, null)) {
                            form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                        }
                        return new BitmapDrawable(BitmapFactory.decodeFile(String.valueOf(new File(str))));
                    case 4:
                        if (MediaUtil.isExternalFileUrl(form, str) && RUtil.needsFilePermission(form, str, null)) {
                            form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                            break;
                        }
                        break;
                    case 5:
                        break;
                    case 6:
                        return new BitmapDrawable(BitmapFactory.decodeStream(form.getContentResolver().openInputStream(Uri.parse(str))));
                    case 7:
                        InputStream inputStreamOpenContactPhotoInputStreamHelper = HoneycombMR1Util.openContactPhotoInputStreamHelper(form.getContentResolver(), Uri.parse(str));
                        if (inputStreamOpenContactPhotoInputStreamHelper != null) {
                            return new BitmapDrawable(BitmapFactory.decodeStream(inputStreamOpenContactPhotoInputStreamHelper));
                        }
                        return new BitmapDrawable(form.getResources(), BitmapFactory.decodeResource(form.getResources(), R.drawable.picture_frame, null));
                    default:
                        return null;
                }
                return new BitmapDrawable(BitmapFactory.decodeStream(new URL(str).openStream()));
            }
        });
        synchronizer.waitfor();
        BitmapDrawable bitmapDrawable = (BitmapDrawable) synchronizer.getResult();
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        String error = synchronizer.getError();
        if (error.startsWith("PERMISSION_DENIED:")) {
            throw new PermissionException(error.split(":")[1]);
        }
        throw new IOException(error);
    }

    public static void getBitmapDrawableAsync(Form form, String str, AsyncCallbackPair<BitmapDrawable> asyncCallbackPair) {
        getBitmapDrawableAsync(form, str, -1, -1, asyncCallbackPair);
    }

    public static void getBitmapDrawableAsync(final Form form, final String str, final int i, final int i2, final AsyncCallbackPair<BitmapDrawable> asyncCallbackPair) {
        if (str == null || str.length() == 0) {
            asyncCallbackPair.onSuccess(null);
        } else {
            final b bVarB = b(form, str);
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.util.MediaUtil.4
                /* JADX WARN: Not initialized variable reg: 5, insn: 0x01c1: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:84:0x01c1 */
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    InputStream inputStreamM290b;
                    InputStream inputStream;
                    BitmapFactory.Options optionsB;
                    BitmapDrawable bitmapDrawable;
                    Log.d(MediaUtil.a, "mediaPath = " + str);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    InputStream inputStream2 = null;
                    try {
                        try {
                            try {
                                inputStreamM290b = MediaUtil.m290b(form, str, bVarB);
                                while (true) {
                                    try {
                                        int i3 = inputStreamM290b.read(bArr);
                                        if (i3 <= 0) {
                                            break;
                                        } else {
                                            byteArrayOutputStream.write(bArr, 0, i3);
                                        }
                                    } catch (PermissionException e) {
                                        e = e;
                                        inputStream2 = inputStreamM290b;
                                        asyncCallbackPair.onFailure("PERMISSION_DENIED:" + e.getPermissionNeeded());
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (IOException e2) {
                                                Log.w(MediaUtil.a, "Unexpected error on close", e2);
                                            }
                                        }
                                        try {
                                            byteArrayOutputStream.close();
                                            return;
                                        } catch (IOException unused) {
                                            return;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        if (bVarB == b.CONTACT_URI) {
                                            asyncCallbackPair.onSuccess(new BitmapDrawable(form.getResources(), BitmapFactory.decodeResource(form.getResources(), R.drawable.picture_frame, null)));
                                            if (inputStreamM290b != null) {
                                                try {
                                                    inputStreamM290b.close();
                                                } catch (IOException e4) {
                                                    Log.w(MediaUtil.a, "Unexpected error on close", e4);
                                                }
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                return;
                                            } catch (IOException unused2) {
                                                return;
                                            }
                                        }
                                        Log.d(MediaUtil.a, "IOException reading file.", e);
                                        asyncCallbackPair.onFailure(e.getMessage());
                                        if (inputStreamM290b != null) {
                                            try {
                                                inputStreamM290b.close();
                                            } catch (IOException e5) {
                                                Log.w(MediaUtil.a, "Unexpected error on close", e5);
                                            }
                                        }
                                        try {
                                            byteArrayOutputStream.close();
                                            return;
                                        } catch (IOException unused3) {
                                            return;
                                        }
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (inputStreamM290b != null) {
                                    try {
                                        inputStreamM290b.close();
                                    } catch (IOException e6) {
                                        Log.w(MediaUtil.a, "Unexpected error on close", e6);
                                    }
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException unused4) {
                                }
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                try {
                                    try {
                                        try {
                                            byteArrayInputStream.mark(byteArray.length);
                                            optionsB = MediaUtil.b(form, byteArrayInputStream, str);
                                            byteArrayInputStream.reset();
                                            bitmapDrawable = new BitmapDrawable(form.getResources(), MediaUtil.b(byteArrayInputStream, (Rect) null, optionsB));
                                            bitmapDrawable.setTargetDensity(form.getResources().getDisplayMetrics());
                                        } catch (Throwable th) {
                                            try {
                                                byteArrayInputStream.close();
                                            } catch (IOException e7) {
                                                Log.w(MediaUtil.a, "Unexpected error on close", e7);
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e8) {
                                        Log.w(MediaUtil.a, "Exception while loading media.", e8);
                                        asyncCallbackPair.onFailure(e8.getMessage());
                                        byteArrayInputStream.close();
                                    }
                                    if (!(i > 0 && i2 >= 0) && (optionsB.inSampleSize != 1 || form.deviceDensity() == 1.0f)) {
                                        asyncCallbackPair.onSuccess(bitmapDrawable);
                                        try {
                                            byteArrayInputStream.close();
                                            return;
                                        } catch (IOException e9) {
                                            Log.w(MediaUtil.a, "Unexpected error on close", e9);
                                            return;
                                        }
                                    }
                                    int iDeviceDensity = (int) (form.deviceDensity() * (i > 0 ? i : bitmapDrawable.getIntrinsicWidth()));
                                    int iDeviceDensity2 = (int) (form.deviceDensity() * (i2 > 0 ? i2 : bitmapDrawable.getIntrinsicHeight()));
                                    Log.d(MediaUtil.a, "form.deviceDensity() = " + form.deviceDensity());
                                    Log.d(MediaUtil.a, "originalBitmapDrawable.getIntrinsicWidth() = " + bitmapDrawable.getIntrinsicWidth());
                                    Log.d(MediaUtil.a, "originalBitmapDrawable.getIntrinsicHeight() = " + bitmapDrawable.getIntrinsicHeight());
                                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(form.getResources(), Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), iDeviceDensity, iDeviceDensity2, false));
                                    bitmapDrawable2.setTargetDensity(form.getResources().getDisplayMetrics());
                                    System.gc();
                                    asyncCallbackPair.onSuccess(bitmapDrawable2);
                                    byteArrayInputStream.close();
                                } catch (IOException e10) {
                                    Log.w(MediaUtil.a, "Unexpected error on close", e10);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (IOException e11) {
                                        Log.w(MediaUtil.a, "Unexpected error on close", e11);
                                    }
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException unused5) {
                                }
                                throw th;
                            }
                        } catch (PermissionException e12) {
                            e = e12;
                        } catch (IOException e13) {
                            e = e13;
                            inputStreamM290b = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(new a(inputStream), rect, options);
    }

    private static class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            long j2 = 0;
            while (j2 < j) {
                long jSkip = this.in.skip(j - j2);
                if (jSkip == 0) {
                    if (read() < 0) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 += jSkip;
            }
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BitmapFactory.Options b(Form form, InputStream inputStream, String str) {
        int height;
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        b(inputStream, (Rect) null, options);
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        Display defaultDisplay = ((WindowManager) form.getSystemService("window")).getDefaultDisplay();
        if (Form.getCompatibilityMode()) {
            i = 720;
            height = 840;
        } else {
            int width = (int) (defaultDisplay.getWidth() / form.deviceDensity());
            height = (int) (defaultDisplay.getHeight() / form.deviceDensity());
            i = width;
        }
        while (i3 / i2 > i && i4 / i2 > height) {
            i2 *= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        Log.d(a, "getBitmapOptions: sampleSize = " + i2 + " mediaPath = " + str + " maxWidth = " + i + " maxHeight = " + height + " display width = " + defaultDisplay.getWidth() + " display height = " + defaultDisplay.getHeight());
        options2.inSampleSize = i2;
        return options2;
    }

    private static AssetFileDescriptor a(Form form, String str) throws IOException {
        try {
            return form.getAssets().openFd(str);
        } catch (IOException e) {
            String strM289a = m289a(form, str);
            if (strM289a == null) {
                throw e;
            }
            return form.getAssets().openFd(strM289a);
        }
    }

    public static int loadSoundPool(SoundPool soundPool, Form form, String str) throws IOException {
        b bVarB = b(form, str);
        switch (AnonymousClass5.a[bVarB.ordinal()]) {
            case 1:
                return soundPool.load(a(form, str), 1);
            case 2:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                return soundPool.load(a(form.getAssetPath(str)), 1);
            case 3:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                return soundPool.load(str, 1);
            case 4:
                if (isExternalFileUrl(form, str) || RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                return soundPool.load(a(str), 1);
            case 5:
            case 6:
                return soundPool.load(b(form, str, bVarB).getAbsolutePath(), 1);
            case 7:
                throw new IOException("Unable to load audio for contact " + str + ".");
            default:
                throw new IOException("Unable to load audio " + str + ".");
        }
    }

    public static void loadMediaPlayer(MediaPlayer mediaPlayer, Form form, String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        switch (AnonymousClass5.a[b(form, str).ordinal()]) {
            case 1:
                AssetFileDescriptor assetFileDescriptorA = a(form, str);
                try {
                    mediaPlayer.setDataSource(assetFileDescriptorA.getFileDescriptor(), assetFileDescriptorA.getStartOffset(), assetFileDescriptorA.getLength());
                    return;
                } finally {
                    assetFileDescriptorA.close();
                }
            case 2:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                mediaPlayer.setDataSource(a(form.getAssetPath(str)));
                return;
            case 3:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                mediaPlayer.setDataSource(str);
                return;
            case 4:
                if (isExternalFileUrl(form, str) || RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                mediaPlayer.setDataSource(a(str));
                return;
            case 5:
                mediaPlayer.setDataSource(str);
                return;
            case 6:
                mediaPlayer.setDataSource(form, Uri.parse(str));
                return;
            case 7:
                throw new IOException("Unable to load audio or video for contact " + str + ".");
            default:
                throw new IOException("Unable to load audio or video " + str + ".");
        }
    }

    public static void loadVideoView(VideoView videoView, Form form, String str) throws IOException {
        b bVarB = b(form, str);
        switch (AnonymousClass5.a[bVarB.ordinal()]) {
            case 1:
            case 5:
                videoView.setVideoPath(b(form, str, bVarB).getAbsolutePath());
                return;
            case 2:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                videoView.setVideoPath(a(form.getAssetPath(str)));
                return;
            case 3:
                if (RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                videoView.setVideoPath(str);
                return;
            case 4:
                if (isExternalFileUrl(form, str) || RUtil.needsFilePermission(form, str, null)) {
                    form.assertPermission("android.permission.READ_EXTERNAL_STORAGE");
                }
                videoView.setVideoPath(a(str));
                return;
            case 6:
                videoView.setVideoURI(Uri.parse(str));
                return;
            case 7:
                throw new IOException("Unable to load video for contact " + str + ".");
            default:
                throw new IOException("Unable to load video " + str + ".");
        }
    }
}
