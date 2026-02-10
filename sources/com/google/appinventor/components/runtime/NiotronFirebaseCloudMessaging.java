package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesAssets;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.annotations.UsesServices;
import com.google.appinventor.components.annotations.androidmanifest.ActionElement;
import com.google.appinventor.components.annotations.androidmanifest.IntentFilterElement;
import com.google.appinventor.components.annotations.androidmanifest.ServiceElement;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.fcm.MessageStyleNotification;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.jsoup.helper.HttpConnection;

@SimpleObject
@UsesAssets(fileNames = "reply.png")
@UsesPermissions(permissionNames = "android.permission.INTERNET, com.google.android.c2dm.permission.RECEIVE, android.permission.WAKE_LOCK, android.permission.VIBRATE, android.permission.ACCESS_NETWORK_STATE, android.permission.RECEIVE_BOOT_COMPLETED, com.sec.android.provider.badge.permission.READ, com.sec.android.provider.badge.permission.WRITE, com.htc.launcher.permission.READ_SETTINGS, com.htc.launcher.permission.UPDATE_SHORTCUT, com.sonyericsson.home.permission.BROADCAST_BADGE, com.sonymobile.home.permission.PROVIDER_INSERT_BADGE, com.anddoes.launcher.permission.UPDATE_COUNT, com.majeur.launcher.permission.UPDATE_BADGE, com.huawei.android.launcher.permission.CHANGE_BADGE, com.huawei.android.launcher.permission.READ_SETTINGS, com.huawei.android.launcher.permission.WRITE_SETTINGS, android.permission.READ_APP_BADGE, com.oppo.launcher.permission.READ_SETTINGS, com.oppo.launcher.permission.WRITE_SETTINGS, me.everything.badger.permission.BADGE_COUNT_READ, me.everything.badger.permission.BADGE_COUNT_WRITE, android.permission.FOREGROUND_SERVICE")
@DesignerComponent(category = ComponentCategory.EXPERIMENTAL, description = "Firebase Cloud Messaging", iconName = "images/firebaseCore.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "json-spreadsheet.jar, play-services-tasks.jar, play-services-tasks.aar, play-services-basement.jar, play-services-basement.aar, play-services-base.aar, play-services-base.jar, browser-1.0.0.jar, browser-1.0.0.aar, play-services-location.jar, play-services-location.aar, concurrent-futures.jar, play-services-stats.aar, play-services-stats.jar, play-services-places-placereport.jar, play-services-places-placereport.aar, play-services-iid.jar, play-services-iid.aar, firebase-messaging.jar, firebase-messaging.aar, room-common-2.2.5.jar, firebase-datatransport.jar, firebase-datatransport.aar, firebase-encoders.jar, firebase-encoders-json.aar, firebase-encoders-json.jar, firebase-iid-interop.jar, firebase-iid-interop.aar, firebase-installations.aar, firebase-installations.jar, firebase-installations-interop.aar, firebase-installations-interop.jar, firebase-measurement-connector.aar, firebase-measurement-connector.jar, play-services-cloud-messaging.jar, play-services-cloud-messaging.aar, transport-api.jar, transport-api.aar, transport-backend-cct.jar, transport-backend-cct.aar, transport-runtime.jar, transport-runtime.aar, javax.inject.jar, firebase-components-16.0.0.aar, firebase-components-16.0.0.jar,  firebase-common-19.3.0.aar, firebase-common-19.3.0.jar")
@UsesServices(services = {@ServiceElement(intentFilters = {@IntentFilterElement(actionElements = {@ActionElement(name = "com.google.firebase.MESSAGING_EVENT")})}, name = "com.google.appinventor.components.runtime.fcm.MyFirebaseMessagingService")})
/* loaded from: classes.dex */
public final class NiotronFirebaseCloudMessaging extends AndroidNonvisibleComponent {
    private static NiotronFirebaseCloudMessaging a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f974a;

    /* renamed from: a, reason: collision with other field name */
    private Context f975a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f976a;

    /* renamed from: a, reason: collision with other field name */
    private FirebaseMessaging f977a;

    public NiotronFirebaseCloudMessaging(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f975a = componentContainer.$context();
        this.f974a = componentContainer.$context();
        a = this;
    }

    @SimpleEvent
    public void GotReply(String str, String str2, int i, long j, YailDictionary yailDictionary) {
        SharedPreferences sharedPreferences = this.f975a.getSharedPreferences("NiotronFCM", 0);
        String[] strArrSplit = sharedPreferences.getString("notificationData", "").split(",,##,,split,,##,,");
        try {
            EventDispatcher.dispatchEvent(this, "GotReply", strArrSplit[0], strArrSplit[2], strArrSplit[1], strArrSplit[4], JsonUtil.getObjectFromJson(sharedPreferences.getString("notificationDict", ""), true));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @SimpleEvent
    public void MessageNotificationClicked(String str, int i, YailDictionary yailDictionary) {
        SharedPreferences sharedPreferences = this.f975a.getSharedPreferences("NiotronFCM", 0);
        String[] strArrSplit = sharedPreferences.getString("notificationData1", "").split(",,##,,split,,##,,");
        try {
            EventDispatcher.dispatchEvent(this, "MessageNotificationClicked", strArrSplit[0], strArrSplit[1], JsonUtil.getObjectFromJson(sharedPreferences.getString("notificationDict", ""), true));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @SimpleEvent
    public void SimpleNotificationClicked(int i, String str, String str2, YailDictionary yailDictionary) {
        SharedPreferences sharedPreferences = this.f975a.getSharedPreferences("NiotronFCM", 0);
        String[] strArrSplit = sharedPreferences.getString("pushNotificationData", "").split(",,##,,split,,##,,");
        try {
            EventDispatcher.dispatchEvent(this, "SimpleNotificationClicked", strArrSplit[0], strArrSplit[1], strArrSplit[2], JsonUtil.getObjectFromJson(sharedPreferences.getString("notificationDict", ""), true));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @SimpleFunction(description = "Initialize the FCM Component")
    public void Initialize(Object obj) {
        if (obj instanceof FirebaseCore) {
            if (((FirebaseCore) obj).getFirebaseAppInstance() == null) {
                FailedToInitialize("Firebase Core Component failed to Initialize");
                return;
            }
            this.f977a = FirebaseMessaging.getInstance();
        } else {
            FailedToInitialize("Invalid Firebase Core Component");
        }
        Form form = this.form;
        String strValueOf = String.valueOf(Form.getStartValue());
        if (strValueOf.equals("reply_callback")) {
            GotReply("", "", 0, 0L, YailDictionary.makeDictionary());
        } else if (strValueOf.equals("notificationClick")) {
            MessageNotificationClicked("", 0, YailDictionary.makeDictionary());
        } else if (strValueOf.equals("pushNotificationClick")) {
            SimpleNotificationClicked(0, "", "", YailDictionary.makeDictionary());
        }
    }

    @SimpleEvent(description = "Failed to Initialized FCM Component")
    public void FailedToInitialize(String str) {
        EventDispatcher.dispatchEvent(this, "FailedToInitialize", str);
    }

    @SimpleFunction
    public void SetScreenNameToStart(String str) {
        SharedPreferences.Editor editorEdit = this.f975a.getSharedPreferences("NiotronFCM", 0).edit();
        editorEdit.putString("ActivityName", a(str));
        editorEdit.commit();
    }

    private String a(String str) {
        String[] strArrSplit = this.f974a.getClass().getName().split("\\.");
        return "com.niotron." + strArrSplit[2] + "." + strArrSplit[3] + "." + str;
    }

    @SimpleProperty
    public void Sound(String str) {
        SharedPreferences.Editor editorEdit = this.f975a.getSharedPreferences("NiotronFCM", 0).edit();
        editorEdit.putString("sound", str);
        editorEdit.commit();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) this.f975a.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
            NotificationChannel notificationChannel = new NotificationChannel("FCMNotification", "FCMNotification", 5);
            notificationChannel.setSound(Uri.fromFile(new java.io.File(str)), new AudioAttributes.Builder().setUsage(5).setContentType(1).build());
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @SimpleProperty
    public void SmallIcon(String str) {
        SharedPreferences.Editor editorEdit = this.f975a.getSharedPreferences("NiotronFCM", 0).edit();
        editorEdit.putString("smallIcon", str);
        editorEdit.commit();
    }

    @SimpleFunction
    public void ClearNotification(int i) {
        MessageStyleNotification.getInstance(this.f975a).clearNotification(i);
    }

    @SimpleFunction
    public void GetUserToken() {
        this.f977a.getToken().addOnCompleteListener(new OnCompleteListener<String>() { // from class: com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<String> task) {
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    StringWriter stringWriter = new StringWriter();
                    exception.printStackTrace(new PrintWriter(stringWriter));
                    NiotronFirebaseCloudMessaging.ErrorOccurred(stringWriter.toString());
                    return;
                }
                NiotronFirebaseCloudMessaging.GotUserToken(task.getResult());
            }
        });
    }

    @SimpleFunction
    public void SendNotification(String str, String str2, String str3, String str4, String str5, String str6, YailList yailList, YailDictionary yailDictionary, String str7) {
        sendNotification(str, str2, str3, str4, str5, str6, yailList, yailDictionary, str7);
    }

    @SimpleFunction
    public void SendMessageNotification(String str, String str2, String str3, int i, long j, String str4, String str5, String str6, YailList yailList, String str7) {
        sendMessageNotification(str, str2, str3, i, j, str4, "", str5, str6, yailList, str7);
    }

    @SimpleFunction
    public void SendPushNotification(String str, String str2, int i, String str3, String str4, String str5, String str6, YailList yailList, String str7) {
        sendPushNotification(str, str2, i, str3, str4, str5, str6, yailList, str7);
    }

    @SimpleFunction
    public void SendMessage(String str, String str2, YailList yailList, YailDictionary yailDictionary, String str3) {
        sendData(str, str2, yailList, yailDictionary, str3);
    }

    @SimpleFunction
    public void SubscribeToTopic(final String str) {
        this.f977a.subscribeToTopic(str).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging.2
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<Void> task) {
                NiotronFirebaseCloudMessaging.this.SubscribeToTopicResult(str, task.isSuccessful());
            }
        });
    }

    @SimpleFunction
    public void UnsubscribeFromTopic(final String str) {
        this.f977a.unsubscribeFromTopic(str).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging.3
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<Void> task) {
                NiotronFirebaseCloudMessaging.this.UnsubscribeToTopicResult(str, task.isSuccessful());
            }
        });
    }

    @SimpleEvent
    public void SubscribeToTopicResult(String str, boolean z) {
        EventDispatcher.dispatchEvent(this, "SubscribedToTopic", str, Boolean.valueOf(z));
    }

    @SimpleEvent
    public void UnsubscribeToTopicResult(String str, boolean z) {
        EventDispatcher.dispatchEvent(this, "UnsubscribeToTopicResult", str, Boolean.valueOf(z));
    }

    @SimpleEvent
    public static void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(a, "ErrorOccurred", str);
    }

    @SimpleEvent
    public static void GotUserToken(String str) {
        EventDispatcher.dispatchEvent(a, "GotUserToken", str);
    }

    @SimpleEvent
    public static void GotMessage(YailDictionary yailDictionary) {
        EventDispatcher.dispatchEvent(a, "GotMessage", yailDictionary);
    }

    @SimpleEvent
    public static void NotificationSentResult(int i, String str) {
        EventDispatcher.dispatchEvent(a, "NotificationSentResult", Integer.valueOf(i), str);
    }

    public void sendNotification(String str, String str2, String str3, String str4, String str5, String str6, YailList yailList, YailDictionary yailDictionary, String str7) {
        JSONObject jSONObject;
        String string;
        try {
            jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (yailList.size() == 1) {
                string = yailList.getString(0);
            } else {
                for (String str8 : yailList.toStringArray()) {
                    jSONArray.add(str8);
                }
                string = "";
            }
            HashMap map = new HashMap();
            for (Object obj : yailDictionary.keySet()) {
                map.put(obj.toString(), yailDictionary.get(obj).toString());
            }
            org.json.JSONObject jSONObject2 = new org.json.JSONObject(map);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE, str);
            jSONObject3.put("body", str2);
            jSONObject3.put("color", str3);
            jSONObject3.put("tag", str4);
            jSONObject.put(OneSignalDbContract.NotificationTable.TABLE_NAME, jSONObject3);
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONObject2);
            jSONObject.put("priority", str6);
            jSONObject.put("condition", str5);
            if (!string.equals("")) {
                jSONObject.put(TypedValues.TransitionType.S_TO, string);
            } else {
                jSONObject.put("registration_ids", jSONArray);
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            createPostRequest(jSONObject.toJSONString(), str7);
        } catch (Exception e2) {
            e = e2;
            ErrorOccurred(e.getMessage() + e.toString());
        }
    }

    public void sendMessageNotification(String str, String str2, String str3, int i, long j, String str4, String str5, String str6, String str7, YailList yailList, String str8) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (yailList.size() == 1) {
                string = yailList.getString(0);
            } else {
                for (String str9 : yailList.toStringArray()) {
                    jSONArray.add(str9);
                }
                string = "";
            }
            HashMap map = new HashMap();
            map.put("message-notification", "true");
            map.put(OSOutcomeConstants.OUTCOME_ID, String.valueOf(i));
            map.put("group", str2);
            map.put("timestamp", String.valueOf(j));
            map.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE, str);
            map.put("sender", str3);
            map.put("color", str4);
            map.put("largeIcon", str5);
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new org.json.JSONObject(map));
            jSONObject.put("priority", str7);
            jSONObject.put("condition", str6);
            if (!string.equals("")) {
                jSONObject.put(TypedValues.TransitionType.S_TO, string);
            } else {
                jSONObject.put("registration_ids", jSONArray);
            }
            try {
                createPostRequest(jSONObject.toJSONString(), str8);
            } catch (Exception e) {
                e = e;
                ErrorOccurred(e.getMessage() + e.toString());
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void sendPushNotification(String str, String str2, int i, String str3, String str4, String str5, String str6, YailList yailList, String str7) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (yailList.size() == 1) {
                string = yailList.getString(0);
            } else {
                for (String str8 : yailList.toStringArray()) {
                    jSONArray.add(str8);
                }
                string = "";
            }
            HashMap map = new HashMap();
            map.put("push-notification", "true");
            map.put(OSOutcomeConstants.OUTCOME_ID, String.valueOf(i));
            map.put(PropertyTypeConstants.PROPERTY_TYPE_TEXT, str2);
            map.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE, str);
            map.put("color", str3);
            map.put("largeIcon", str4);
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new org.json.JSONObject(map));
            jSONObject.put("priority", str6);
            jSONObject.put("condition", str5);
            if (!string.equals("")) {
                jSONObject.put(TypedValues.TransitionType.S_TO, string);
            } else {
                jSONObject.put("registration_ids", jSONArray);
            }
            createPostRequest(jSONObject.toJSONString(), str7);
        } catch (Exception e) {
            ErrorOccurred(e.getMessage() + e.toString());
        }
    }

    public void sendData(String str, String str2, YailList yailList, YailDictionary yailDictionary, String str3) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (yailList.size() == 1) {
                string = yailList.getString(0);
            } else {
                for (String str4 : yailList.toStringArray()) {
                    jSONArray.add(str4);
                }
                string = "";
            }
            HashMap map = new HashMap();
            for (Object obj : yailDictionary.keySet()) {
                map.put(obj.toString(), yailDictionary.get(obj).toString());
            }
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new org.json.JSONObject(map));
            jSONObject.put("priority", str2);
            jSONObject.put("condition", str);
            if (!string.equals("")) {
                jSONObject.put(TypedValues.TransitionType.S_TO, string);
            } else {
                jSONObject.put("registration_ids", jSONArray);
            }
            createPostRequest(jSONObject.toJSONString(), str3);
        } catch (Exception e) {
            ErrorOccurred(e.getMessage() + e.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging$4] */
    public void createPostRequest(final String str, final String str2) {
        new Thread() { // from class: com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fcm.googleapis.com/fcm/send").openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty("Authorization", "key=" + str2);
                    httpURLConnection.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json");
                    httpURLConnection.getOutputStream().write(str.getBytes(StandardCharsets.UTF_8));
                    final int responseCode = httpURLConnection.getResponseCode();
                    final String responseMessage = httpURLConnection.getResponseMessage();
                    httpURLConnection.disconnect();
                    NiotronFirebaseCloudMessaging.this.f974a.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            NiotronFirebaseCloudMessaging.NotificationSentResult(responseCode, responseMessage);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }
}
