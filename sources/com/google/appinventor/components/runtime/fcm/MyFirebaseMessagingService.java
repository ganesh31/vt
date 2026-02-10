package com.google.appinventor.components.runtime.fcm;

import android.content.Intent;
import android.os.Handler;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.NiotronFirebaseCloudMessaging;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent intent) {
        try {
            FirebaseApp.getInstance();
        } catch (IllegalStateException unused) {
            String[] strArrSplit = getSharedPreferences("NiotronFCM", 0).getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, ",,,,,").split(",");
            FirebaseApp.initializeApp(getApplicationContext(), new FirebaseOptions.Builder().setApiKey(strArrSplit[0]).setProjectId(strArrSplit[1]).setApplicationId(strArrSplit[2]).setGcmSenderId(strArrSplit[3]).setDatabaseUrl(strArrSplit[4]).setStorageBucket(strArrSplit[5]).build());
        }
        super.handleIntent(intent);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        Handler handler = new Handler(getMainLooper());
        final YailDictionary yailDictionary = new YailDictionary();
        for (Map.Entry<String, String> entry : data.entrySet()) {
            yailDictionary.put(entry.getKey(), entry.getValue());
        }
        if (data.containsKey("message-notification")) {
            try {
                MessageStyleNotification.getInstance(this).showNotification(Integer.parseInt(data.get(OSOutcomeConstants.OUTCOME_ID)), data.get("group"), data.get(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE), data.get("sender"), Long.parseLong(data.get("timestamp")), data.get("color"), data.get("largeImage"), JsonUtil.getJsonRepresentation(yailDictionary));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else if (data.containsKey("push-notification")) {
            try {
                PushNotification.getInstance(this).showNotification(Integer.parseInt(data.get(OSOutcomeConstants.OUTCOME_ID)), data.get(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE), data.get(PropertyTypeConstants.PROPERTY_TYPE_TEXT), data.get("color"), data.get("largeImage"), JsonUtil.getJsonRepresentation(yailDictionary));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        handler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.fcm.MyFirebaseMessagingService.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NiotronFirebaseCloudMessaging.GotMessage(yailDictionary);
                } catch (NullPointerException unused) {
                }
            }
        });
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() { // from class: com.google.appinventor.components.runtime.fcm.MyFirebaseMessagingService.2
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
}
