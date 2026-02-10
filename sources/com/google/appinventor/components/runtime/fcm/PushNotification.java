package com.google.appinventor.components.runtime.fcm;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.OneSignalDbContract;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class PushNotification {
    private static PushNotification a;

    /* renamed from: a, reason: collision with other field name */
    private Notification.Builder f1801a;

    /* renamed from: a, reason: collision with other field name */
    private NotificationManager f1802a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1803a;

    /* renamed from: a, reason: collision with other field name */
    private String f1804a = "FCMNotification";

    public PushNotification(Context context) {
        this.f1803a = context;
    }

    public static PushNotification getInstance(Context context) {
        if (a == null) {
            a = new PushNotification(context);
        }
        return a;
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.google.appinventor.components.runtime.fcm.PushNotification$1] */
    public void showNotification(final int i, String str, String str2, String str3, final String str4, String str5) {
        boolean z;
        Uri defaultUri;
        Icon appIcon;
        initChannelNotification(5, "FCMNotification");
        String str6 = str3 == null ? "#FFFFFF" : str3;
        String packageName = this.f1803a.getPackageName();
        SharedPreferences sharedPreferences = this.f1803a.getSharedPreferences("NiotronFCM", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("pushNotificationData", TextUtils.join(",,##,,split,,##,,", new Object[]{String.valueOf(i), str, str2}));
        editorEdit.putString("notificationDict", str5);
        editorEdit.commit();
        Intent intent = new Intent();
        intent.setClassName(packageName, sharedPreferences.getString("ActivityName", packageName + ".Screen1"));
        intent.putExtra("APP_INVENTOR_START", "pushNotificationClick");
        intent.addFlags(872415232);
        PendingIntent activity = PendingIntent.getActivity(this.f1803a, 0, intent, Build.VERSION.SDK_INT >= 31 ? 1107296256 : 1073741824);
        this.f1801a.setContentText(str2);
        this.f1801a.setContentTitle(str);
        this.f1801a.setContentIntent(activity);
        if (Build.VERSION.SDK_INT < 26) {
            z = true;
            this.f1801a.setPriority(1);
        } else {
            z = true;
        }
        this.f1801a.setAutoCancel(z);
        this.f1801a.setOnlyAlertOnce(z);
        SharedPreferences sharedPreferences2 = this.f1803a.getSharedPreferences("NiotronFCM", 0);
        try {
            if (sharedPreferences2.getString("sound", null) != null) {
                defaultUri = Uri.parse(new File(sharedPreferences2.getString("sound", "")).getPath());
            } else {
                defaultUri = RingtoneManager.getDefaultUri(2);
            }
            this.f1801a.setSound(defaultUri);
            if (sharedPreferences2.getString("smallIcon", null) != null) {
                appIcon = Icon.createWithBitmap(BitmapFactory.decodeFile(sharedPreferences2.getString("smallIcon", "")));
            } else {
                appIcon = getAppIcon();
            }
            this.f1801a.setSmallIcon(appIcon);
        } catch (Exception unused) {
        }
        this.f1801a.setVibrate(new long[]{500, 500, 500, 500, 500, 500, 500, 500, 500});
        this.f1801a.setColor(Color.parseColor(str6));
        if (str4 != null) {
            if (!str4.equals("")) {
                new Thread() { // from class: com.google.appinventor.components.runtime.fcm.PushNotification.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        Bitmap bitmapDecodeStream;
                        Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "Downloading img");
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.connect();
                            bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                        } catch (Exception unused2) {
                            bitmapDecodeStream = null;
                        }
                        if (bitmapDecodeStream == null) {
                            PushNotification.this.f1802a.notify(i, PushNotification.this.f1801a.build());
                            PushNotification.this.playSound();
                            Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "bitmap null");
                        } else {
                            PushNotification.this.f1801a.setLargeIcon(Bitmap.createScaledBitmap(bitmapDecodeStream, 96, 96, false));
                            PushNotification.this.f1802a.notify(i, PushNotification.this.f1801a.build());
                            PushNotification.this.playSound();
                            Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "bitmap added");
                        }
                        Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "Done");
                    }
                }.start();
                return;
            }
            this.f1802a.notify(i, this.f1801a.build());
            playSound();
            Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "Notified");
            return;
        }
        this.f1802a.notify(i, this.f1801a.build());
        playSound();
        Log.e(FirebaseMessaging.INSTANCE_ID_SCOPE, "Notified");
    }

    public void playSound() {
        try {
            RingtoneManager.getRingtone(this.f1803a, RingtoneManager.getDefaultUri(2)).play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearNotification(int i) {
        initChannelNotification(5, "Notifications");
        this.f1802a.cancel(i);
    }

    public Icon getAppIcon() {
        Bitmap bitmapCreateBitmap;
        Drawable applicationIcon = this.f1803a.getPackageManager().getApplicationIcon(this.f1803a.getApplicationInfo());
        if (applicationIcon instanceof BitmapDrawable) {
            bitmapCreateBitmap = ((BitmapDrawable) applicationIcon).getBitmap();
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        }
        return Icon.createWithBitmap(Bitmap.createScaledBitmap(bitmapCreateBitmap, 96, 96, false));
    }

    public Bitmap getBitmap(String str) {
        try {
            return BitmapFactory.decodeStream(this.f1803a.getAssets().open(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void initChannelNotification(int i, String str) {
        if (this.f1802a == null) {
            this.f1802a = (NotificationManager) this.f1803a.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = this.f1802a.getNotificationChannel(str);
            if (notificationChannel == null) {
                notificationChannel = new NotificationChannel(str, this.f1804a, i);
                this.f1802a.createNotificationChannel(notificationChannel);
            }
            notificationChannel.setImportance(i);
            notificationChannel.setVibrationPattern(new long[]{500, 500, 500, 500, 500, 500, 500, 500, 500});
            notificationChannel.enableVibration(true);
            this.f1801a = new Notification.Builder(this.f1803a, str);
            return;
        }
        this.f1801a = new Notification.Builder(this.f1803a);
    }
}
