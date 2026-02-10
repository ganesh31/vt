package com.jdl.NotificationStyle;

import android.R;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.OnDestroyListener;
import com.google.appinventor.components.runtime.PermissionResultHandler;
import com.google.appinventor.components.runtime.util.YailList;
import com.onesignal.OneSignalDbContract;
import gnu.expr.Declaration;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NotificationStyle extends AndroidNonvisibleComponent implements OnDestroyListener {
    static List<Message> MESSAGES = new ArrayList();
    private static final String channelDefault = "ChannelA";
    private static final String iconNotificationDefault = "";
    private static final int importanceChannelDefault = 2;
    private static final int priorityNotificationDefault = 2;
    public Activity activity;
    public Notification.Builder builder;
    private String[] buttonsD;
    private String channel;
    private int colorNoti;
    public ComponentContainer container;
    public Context context;
    private boolean favorite;
    private String group;
    private String iconNotification;
    private int importanceChannel;
    private boolean indeterminate;
    private String largeIcon;
    private int maxProgressD;
    private final MediaSession mediaSession;
    private String message;
    BroadcastReceiver messageBroad;
    public NotificationManager notifManager;
    private boolean ongoingD;
    private boolean pause;
    private int priorityNotification;
    BroadcastReceiver progressBroad;
    BroadcastReceiver receiver;
    private String sender;
    private String subtitle;
    private long timestamp;
    private String title;
    private String titleD;

    private int SetPriority(int i, boolean z) {
        int i2 = 1;
        if (i != 0) {
            int i3 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (z) {
                                return 0;
                            }
                        } else if (z) {
                            i3 = 5;
                        }
                    } else if (z) {
                        i2 = 4;
                    }
                } else if (!z) {
                    return 0;
                }
                return 3;
            }
            if (!z) {
                i3 = -1;
            }
            return i3;
        }
        if (!z) {
            i2 = -2;
        }
        return i2;
    }

    public NotificationStyle(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.channel = channelDefault;
        this.importanceChannel = 2;
        this.priorityNotification = 2;
        this.colorNoti = -16777216;
        this.iconNotification = "";
        this.receiver = new BroadcastReceiver() { // from class: com.jdl.NotificationStyle.NotificationStyle.1
            @Override // android.content.BroadcastReceiver
            public synchronized void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("MUSIC_PLAY")) {
                    NotificationStyle.this.CallbackMusicPlayer("Play");
                } else if (intent.getAction().equals("MUSIC_PAUSE")) {
                    NotificationStyle.this.CallbackMusicPlayer("Pause");
                } else if (intent.getAction().equals("MUSIC_PREVIOUS")) {
                    NotificationStyle.this.CallbackMusicPlayer("Previous");
                } else if (intent.getAction().equals("MUSIC_NEXT")) {
                    NotificationStyle.this.CallbackMusicPlayer("Next");
                } else if (intent.getAction().equals("MUSIC_FAVORITE")) {
                    NotificationStyle.this.favorite = !NotificationStyle.this.favorite;
                    NotificationStyle.this.CallbackMusicPlayer(NotificationStyle.this.favorite ? "Favorite" : "Unfavorite");
                    NotificationStyle.this.musicNotification(NotificationStyle.this.title, NotificationStyle.this.subtitle, NotificationStyle.this.largeIcon, NotificationStyle.this.pause, NotificationStyle.this.favorite);
                }
            }
        };
        this.messageBroad = new BroadcastReceiver() { // from class: com.jdl.NotificationStyle.NotificationStyle.2
            @Override // android.content.BroadcastReceiver
            public synchronized void onReceive(Context context, Intent intent) {
                Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                if (resultsFromIntent != null) {
                    CharSequence charSequence = resultsFromIntent.getCharSequence("key_text_reply");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Message message = new Message(charSequence, null, jCurrentTimeMillis);
                    NotificationStyle.MESSAGES.add(message);
                    NotificationStyle.this.CallbackMessage(charSequence.toString(), jCurrentTimeMillis);
                    NotificationStyle.this.group = intent.getStringExtra("group");
                    NotificationStyle.this.message = message.toString();
                    NotificationStyle.this.sender = "";
                    NotificationStyle.this.timestamp = jCurrentTimeMillis;
                }
            }
        };
        this.progressBroad = new BroadcastReceiver() { // from class: com.jdl.NotificationStyle.NotificationStyle.3
            @Override // android.content.BroadcastReceiver
            public synchronized void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("BUTTON1") || intent.getAction().equals("BUTTON2")) {
                    NotificationStyle.this.CallbackButtonProgress(intent.getStringExtra("nameButton"));
                }
            }
        };
        this.container = componentContainer;
        Activity activity$context = componentContainer.$context();
        this.context = activity$context;
        this.activity = activity$context;
        Channel(channelDefault);
        ImportanceChannel(2);
        PriorityNotification(2);
        IconNotification("");
        this.mediaSession = new MediaSession(this.context, "tag");
        cancelAllNotification();
        this.activity.registerReceiver(this.receiver, new IntentFilter("MUSIC_FAVORITE"));
        this.activity.registerReceiver(this.receiver, new IntentFilter("MUSIC_PAUSE"));
        this.activity.registerReceiver(this.receiver, new IntentFilter("MUSIC_PLAY"));
        this.activity.registerReceiver(this.receiver, new IntentFilter("MUSIC_PREVIOUS"));
        this.activity.registerReceiver(this.receiver, new IntentFilter("MUSIC_NEXT"));
        this.activity.registerReceiver(this.messageBroad, new IntentFilter("MESSAGE_REPLY"));
        this.activity.registerReceiver(this.progressBroad, new IntentFilter("BUTTON1"));
        this.activity.registerReceiver(this.progressBroad, new IntentFilter("BUTTON2"));
        this.form.registerForOnDestroy(this);
    }

    private void sendNotification(String str, String str2, boolean z, final String str3, final String str4, String[] strArr, String str5, final int i) throws FileNotFoundException {
        String strSubstring;
        initChannelNotification(SetPriority(this.importanceChannel, true), "Notif");
        Bitmap bitmap = getBitmap(this.iconNotification, false);
        if (bitmap != null) {
            this.builder.setSmallIcon(Icon.createWithBitmap(bitmap));
        } else {
            this.builder.setSmallIcon(R.drawable.ic_menu_info_details);
        }
        this.builder.setContentTitle(str);
        this.builder.setContentText(str2);
        if (z) {
            this.builder.setStyle(new Notification.BigTextStyle().bigText(str2));
        }
        this.builder.setAutoCancel(true);
        this.builder.setDefaults(-1);
        if (Build.VERSION.SDK_INT < 26) {
            this.builder.setPriority(SetPriority(this.priorityNotification, false));
        }
        this.builder.setColor(this.colorNoti);
        StartApp(str5);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.jdl.NotificationStyle.NotificationStyle.4
            @Override // android.content.BroadcastReceiver
            public synchronized void onReceive(Context context, Intent intent) {
                int intExtra = intent.getIntExtra("notificationId", 0);
                if (intExtra > 0) {
                    String action = intent.getAction();
                    String stringExtra = intent.getStringExtra(ImagesContract.URL);
                    if (NotificationStyle.this.notifManager != null) {
                        NotificationStyle.this.notifManager.cancel(intExtra);
                    }
                    if (stringExtra.contains("://")) {
                        NotificationStyle.this.container.$context().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(stringExtra)));
                    }
                    NotificationStyle.this.CallbackButtonAction(action);
                    NotificationStyle.this.activity.unregisterReceiver(this);
                }
            }
        };
        for (String str6 : strArr) {
            if (str6.contains("|")) {
                String strSubstring2 = str6.substring(0, str6.indexOf("|"));
                strSubstring = str6.substring(str6.indexOf("|") + 1);
                str6 = strSubstring2;
            } else {
                strSubstring = "";
            }
            Intent intent = new Intent(str6);
            intent.putExtra("notificationId", i);
            intent.putExtra(ImagesContract.URL, strSubstring);
            this.builder.addAction(0, str6, PendingIntent.getBroadcast(this.activity, 0, intent, Declaration.PUBLIC_ACCESS));
            this.activity.registerReceiver(broadcastReceiver, new IntentFilter(str6));
        }
        new Thread(new Runnable() { // from class: com.jdl.NotificationStyle.NotificationStyle.5
            @Override // java.lang.Runnable
            public void run() throws FileNotFoundException {
                Bitmap bitmap2 = NotificationStyle.this.getBitmap(str4, false);
                if (bitmap2 != null) {
                    NotificationStyle.this.builder.setLargeIcon(bitmap2);
                }
                Bitmap bitmap3 = NotificationStyle.this.getBitmap(str3, false);
                if (bitmap3 != null) {
                    NotificationStyle.this.builder.setStyle(new Notification.BigPictureStyle().bigPicture(bitmap3));
                }
                NotificationStyle.this.notifManager.notify(i, NotificationStyle.this.builder.build());
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void musicNotification(String str, String str2, final String str3, boolean z, boolean z2) throws FileNotFoundException {
        initChannelNotification(2, "NotifMusic");
        Bitmap bitmap = getBitmap(this.iconNotification, false);
        if (bitmap != null) {
            this.builder.setSmallIcon(Icon.createWithBitmap(bitmap));
        } else {
            this.builder.setSmallIcon(R.drawable.ic_menu_info_details);
        }
        this.builder.setShowWhen(false);
        this.builder.setContentTitle(str);
        this.builder.setContentText(str2);
        if (Build.VERSION.SDK_INT < 26) {
            this.builder.setPriority(0);
        }
        this.builder.setAutoCancel(z);
        this.builder.setOngoing(!z);
        StartApp("Music");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.activity, 0, new Intent("MUSIC_FAVORITE"), Declaration.PUBLIC_ACCESS);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this.activity, 0, new Intent("MUSIC_PAUSE"), Declaration.PUBLIC_ACCESS);
        PendingIntent broadcast3 = PendingIntent.getBroadcast(this.activity, 0, new Intent("MUSIC_PLAY"), Declaration.PUBLIC_ACCESS);
        PendingIntent broadcast4 = PendingIntent.getBroadcast(this.activity, 0, new Intent("MUSIC_PREVIOUS"), Declaration.PUBLIC_ACCESS);
        PendingIntent broadcast5 = PendingIntent.getBroadcast(this.activity, 0, new Intent("MUSIC_NEXT"), Declaration.PUBLIC_ACCESS);
        this.builder.setStyle(new Notification.MediaStyle().setShowActionsInCompactView(1, 2, 3).setMediaSession(this.mediaSession.getSessionToken()));
        Bitmap bitmap2 = getBitmap(z2 ? "favorite.png" : "favorite_border.png", true);
        Bitmap bitmap3 = getBitmap("previous.png", true);
        Bitmap bitmap4 = getBitmap(z ? "play.png" : "pause.png", true);
        Bitmap bitmap5 = getBitmap("next.png", true);
        Notification.Action actionBuild = new Notification.Action.Builder(Icon.createWithBitmap(bitmap2), "Favorite", broadcast).build();
        Notification.Action actionBuild2 = new Notification.Action.Builder(Icon.createWithBitmap(bitmap3), "Previous", broadcast4).build();
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmap4);
        if (z) {
            broadcast2 = broadcast3;
        }
        Notification.Action actionBuild3 = new Notification.Action.Builder(iconCreateWithBitmap, "Pause", broadcast2).build();
        Notification.Action actionBuild4 = new Notification.Action.Builder(Icon.createWithBitmap(bitmap5), "Next", broadcast5).build();
        this.builder.addAction(actionBuild);
        this.builder.addAction(actionBuild2);
        this.builder.addAction(actionBuild3);
        this.builder.addAction(actionBuild4);
        this.builder.setSubText(str2);
        this.builder.setDefaults(-1);
        new Thread(new Runnable() { // from class: com.jdl.NotificationStyle.NotificationStyle.6
            @Override // java.lang.Runnable
            public void run() throws FileNotFoundException {
                Bitmap bitmap6 = NotificationStyle.this.getBitmap(str3, false);
                if (bitmap6 != null) {
                    NotificationStyle.this.builder.setLargeIcon(bitmap6);
                }
                NotificationStyle.this.notifManager.notify(33333, NotificationStyle.this.builder.build());
            }
        }).start();
    }

    private void notificationMessage(String str, String str2, String str3, long j) throws FileNotFoundException {
        initChannelNotification(4, "NotifMesseg");
        StartApp("Message");
        RemoteInput remoteInputBuild = new RemoteInput.Builder("key_text_reply").setLabel("Your answer...").build();
        Intent intent = new Intent("MESSAGE_REPLY");
        intent.putExtra("group", str);
        Notification.Action actionBuild = new Notification.Action.Builder(Icon.createWithBitmap(getBitmap("reply.png", true)), "Reply", PendingIntent.getBroadcast(this.context, 0, intent, Declaration.PUBLIC_ACCESS)).addRemoteInput(remoteInputBuild).build();
        Notification.MessagingStyle messagingStyle = new Notification.MessagingStyle("Me");
        messagingStyle.setConversationTitle(str);
        for (Message message : MESSAGES) {
            messagingStyle.addMessage(new Notification.MessagingStyle.Message(message.getText(), message.getTimestamp(), message.getSender()));
        }
        Bitmap bitmap = getBitmap(this.iconNotification, false);
        if (bitmap != null) {
            this.builder.setSmallIcon(Icon.createWithBitmap(bitmap));
        } else {
            this.builder.setSmallIcon(R.drawable.ic_menu_info_details);
        }
        this.builder.setStyle(messagingStyle);
        this.builder.addAction(actionBuild);
        this.builder.setColor(this.colorNoti);
        if (Build.VERSION.SDK_INT < 26) {
            this.builder.setPriority(1);
        }
        this.builder.setCategory(NotificationCompat.CATEGORY_MESSAGE);
        this.builder.setAutoCancel(true);
        this.builder.setOnlyAlertOnce(true);
        this.notifManager.notify(44444, this.builder.build());
    }

    private void notificationProgress(String str, String str2, String str3, String[] strArr, int i, int i2, boolean z, boolean z2) throws FileNotFoundException {
        initChannelNotification(2, "Progress");
        StartApp("Progress");
        Bitmap bitmap = getBitmap(this.iconNotification, false);
        if (bitmap != null) {
            this.builder.setSmallIcon(Icon.createWithBitmap(bitmap));
        } else {
            this.builder.setSmallIcon(R.drawable.stat_sys_download);
        }
        if (strArr.length > 0) {
            Intent intent = new Intent("BUTTON1");
            intent.putExtra("nameButton", strArr[0]);
            this.builder.addAction(0, strArr[0], PendingIntent.getBroadcast(this.activity, 0, intent, Declaration.PUBLIC_ACCESS));
        }
        if (strArr.length > 1) {
            Intent intent2 = new Intent("BUTTON2");
            intent2.putExtra("nameButton", strArr[1]);
            this.builder.addAction(0, strArr[1], PendingIntent.getBroadcast(this.activity, 0, intent2, Declaration.PUBLIC_ACCESS));
        }
        this.builder.setContentTitle(str);
        this.builder.setContentText(str2);
        this.builder.setSubText(str3);
        this.builder.setColor(this.colorNoti);
        if (Build.VERSION.SDK_INT < 26) {
            this.builder.setPriority(0);
        }
        this.builder.setProgress(i2, i, z);
        this.builder.setAutoCancel(false);
        this.builder.setOngoing(z2);
        this.notifManager.notify(55555, this.builder.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmap(String str, Boolean bool) throws FileNotFoundException {
        InputStream inputStreamOpenAsset;
        try {
            if (bool.booleanValue()) {
                return BitmapFactory.decodeStream(this.form.openAssetForExtension(this, str));
            }
            if (str == "") {
                return null;
            }
            if (str.contains("://")) {
                return BitmapFactory.decodeStream((InputStream) new URL(str).getContent());
            }
            if (str.contains("/")) {
                inputStreamOpenAsset = this.context.getContentResolver().openInputStream(Uri.fromFile(new File(str)));
            } else {
                inputStreamOpenAsset = this.container.$form().openAsset(str);
            }
            return BitmapFactory.decodeStream(inputStreamOpenAsset);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void StartApp(String str) {
        int iCurrentTimeMillis = (int) System.currentTimeMillis();
        Intent intent = new Intent();
        String packageName = this.context.getPackageName();
        String localClassName = this.activity.getLocalClassName();
        String simpleName = this.activity.getClass().getSimpleName();
        if (localClassName.equals(simpleName)) {
            localClassName = packageName + "." + simpleName;
        }
        intent.setClassName(packageName, localClassName);
        intent.setFlags(603979776);
        intent.putExtra("APP_INVENTOR_START", str);
        this.builder.setContentIntent(PendingIntent.getActivity(this.context, iCurrentTimeMillis, intent, Declaration.PUBLIC_ACCESS));
    }

    private void initChannelNotification(int i, String str) {
        if (this.notifManager == null) {
            this.notifManager = (NotificationManager) this.context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = this.notifManager.getNotificationChannel(str);
            if (notificationChannel == null) {
                notificationChannel = new NotificationChannel(str, this.channel, i);
                this.notifManager.createNotificationChannel(notificationChannel);
            }
            notificationChannel.setImportance(i);
            this.builder = new Notification.Builder(this.context, str);
            return;
        }
        this.builder = new Notification.Builder(this.context);
    }

    private void cancelNotification(int i) {
        ((NotificationManager) this.context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME)).cancel(i);
    }

    private void cancelAllNotification() {
        ((NotificationManager) this.context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME)).cancelAll();
    }

    @SimpleFunction
    public void AskNotificationsPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.form.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 7);
        }
    }

    /* renamed from: com.jdl.NotificationStyle.NotificationStyle$7, reason: invalid class name */
    class AnonymousClass7 implements PermissionResultHandler {
        AnonymousClass7() {
        }

        @Override // com.google.appinventor.components.runtime.PermissionResultHandler
        public void HandlePermissionResponse(String str, boolean z) {
            NotificationStyle.this.PermissionResult(z);
        }
    }

    @SimpleEvent(description = "When the user grants / denies notification permission")
    public void PermissionResult(boolean z) {
        EventDispatcher.dispatchEvent(this, "PermissionResult", Boolean.valueOf(z));
    }

    @SimpleFunction
    public boolean HasNotificationsPermission() {
        return ContextCompat.checkSelfPermission(this.form, "android.permission.POST_NOTIFICATIONS") != -1;
    }

    @SimpleProperty(description = "Set Icon notification.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void IconNotification(String str) {
        this.iconNotification = str;
    }

    @SimpleProperty(description = "Starting in Android 8.0 (API level 26), all notifications must be assigned to a channel.")
    @DesignerProperty(defaultValue = channelDefault, editorType = "string")
    public void Channel(String str) {
        this.channel = str;
    }

    @SimpleProperty(description = "Set priority channel.")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_FILTER, editorType = "integer")
    public void ImportanceChannel(int i) {
        this.importanceChannel = i;
    }

    @SimpleProperty(description = "Set priority notification.")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_FILTER, editorType = "integer")
    public void PriorityNotification(int i) {
        this.priorityNotification = i;
    }

    @SimpleProperty(description = "Set priority notification.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void ColorNotification(int i) {
        this.colorNoti = i;
    }

    @SimpleProperty(description = "Get path Icon assets.")
    public String IconNotification() {
        return this.iconNotification;
    }

    @SimpleProperty(description = "Get channnel name.")
    public String Channel() {
        return this.channel;
    }

    @SimpleProperty(description = "Get priority channel.")
    public int ImportanceChannel() {
        return this.importanceChannel;
    }

    @SimpleProperty(description = "Get priority notification.")
    public int PriorityNotification() {
        return this.priorityNotification;
    }

    @SimpleProperty(description = "Get color notification.")
    public int ColorNotification() {
        return this.colorNoti;
    }

    @SimpleFunction(description = "Creates a simple notification with title and subtitle, capable of displaying large texts in the subtitle.")
    public void SimpleNotification(String str, String str2, boolean z, String str3, int i) throws FileNotFoundException {
        sendNotification(str, str2, z, "", "", new String[0], str3, i);
    }

    @SimpleFunction(description = "Displays a large icon in the notification with title and subtitle.")
    public void LargeIconNotification(String str, String str2, boolean z, String str3, String str4, int i) throws FileNotFoundException {
        sendNotification(str, str2, z, "", str3, new String[0], str4, i);
    }

    @SimpleFunction(description = "Creates a notification with a big picture and in addition it is possible to add title, subtitle and large icon.")
    public void BigPictureNotification(String str, String str2, String str3, String str4, String str5, int i) throws FileNotFoundException {
        sendNotification(str, str2, false, str3, str4, new String[0], str5, i);
    }

    @SimpleFunction(description = "Cancels a specific message.")
    public void CancelNotification(int i) {
        cancelNotification(i);
    }

    @SimpleFunction(description = "With this block it is possible to create up to three action buttons in the notification and in addition, it is possible to add as a \"hyperlink\".")
    public void ActionNotification(String str, String str2, boolean z, String str3, String str4, YailList yailList, String str5, int i) throws FileNotFoundException {
        sendNotification(str, str2, z, str3, str4, yailList.toStringArray(), str5, i);
    }

    @SimpleFunction(description = "Starts the MediaStyle notification variables.")
    public void SetupMusicNotification(String str, String str2, String str3, boolean z) {
        this.title = str;
        this.subtitle = str2;
        this.largeIcon = str3;
        this.favorite = z;
    }

    @SimpleFunction(description = "Displays notification of MediaStyle with pause button.")
    public void PlayMusicNotification() throws FileNotFoundException {
        this.pause = false;
        musicNotification(this.title, this.subtitle, this.largeIcon, false, this.favorite);
    }

    @SimpleFunction(description = "Create a notification with a progress bar.")
    public void ProgressNotification(String str, String str2, String str3, YailList yailList, int i, int i2, boolean z, boolean z2) throws FileNotFoundException {
        this.titleD = str;
        String[] stringArray = yailList.toStringArray();
        this.buttonsD = stringArray;
        this.maxProgressD = i2;
        this.ongoingD = z2;
        notificationProgress(this.titleD, str2, str3, stringArray, i, i2, z, z2);
    }

    @SimpleFunction(description = "Adjust the notification progress bar.")
    public void SetProgress(String str, String str2, int i) throws FileNotFoundException {
        notificationProgress(this.titleD, str, str2, this.buttonsD, i, this.maxProgressD, this.indeterminate, this.ongoingD);
    }

    @SimpleFunction(description = "Displays notification of MediaStyle with play button.")
    public void PauseMusicNotification() throws FileNotFoundException {
        this.pause = true;
        musicNotification(this.title, this.subtitle, this.largeIcon, true, this.favorite);
    }

    @SimpleFunction(description = "Through this block, you can show a notification of a received message with the ability to reply in the bar itself.")
    public void ReceiverMessageNotification(String str, String str2, String str3, long j) throws FileNotFoundException {
        MESSAGES.add(new Message(str2, str3 == "" ? null : str3, j));
        notificationMessage(str, str2, str3, j);
    }

    @SimpleFunction(description = "If the user responds to the message in the notification, it will show a loading icon until that block is used.")
    public void ConfirmSendingMessage() throws FileNotFoundException {
        notificationMessage(this.group, this.message, this.sender, this.timestamp);
    }

    @SimpleFunction(description = "Gets whether the song is marked as a favorite.")
    public boolean GetFavorite() {
        return this.favorite;
    }

    @SimpleFunction(description = "Delete MediaStyle notification.")
    public void CancelMusicNotification() {
        cancelNotification(33333);
    }

    @SimpleFunction(description = "Cancels the progress notification.")
    public void CancelProgressNotification() {
        cancelNotification(55555);
    }

    @SimpleFunction(description = "Cancels all notifications.")
    public void CancelAllNotification() {
        cancelAllNotification();
    }

    @SimpleFunction(description = "When calling the MessageReceiverNotification method, it stores the added messages and to remove, use this method.")
    public void ClearAllMessage() {
        MESSAGES = new ArrayList();
    }

    @SimpleEvent(description = "When clicking on any action button, the name of the respective button will be returned by that block.")
    public void CallbackButtonAction(String str) {
        EventDispatcher.dispatchEvent(this, "CallbackButtonAction", str);
    }

    @SimpleEvent(description = "When clicking on any button of the media style notification, the name of the Action is returned in this block.")
    public void CallbackMusicPlayer(String str) {
        EventDispatcher.dispatchEvent(this, "CallbackMusicPlayer", str);
    }

    @SimpleEvent(description = "Return of the message typed in the notification.")
    public void CallbackMessage(String str, long j) {
        EventDispatcher.dispatchEvent(this, "CallbackMessage", str, Long.valueOf(j));
    }

    @SimpleEvent(description = "Returns the name of the action button pressed in the progress notification.")
    public void CallbackButtonProgress(String str) {
        EventDispatcher.dispatchEvent(this, "CallbackButtonProgress", str);
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        NotificationManager notificationManager = this.notifManager;
        if (notificationManager != null) {
            notificationManager.cancel(33333);
        }
    }
}
