package com.google.appinventor.components.runtime.util;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.PhoneNumberUtils;
import android.telephony.SmsMessage;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.Texting;
import com.onesignal.OneSignalDbContract;
import gnu.expr.Declaration;

/* loaded from: classes.dex */
public class SmsBroadcastReceiver extends BroadcastReceiver {
    public static final int NOTIFICATION_ID = 8647;
    public static final String TAG = "SmsBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i(TAG, "onReceive");
        String strA = a(intent);
        String strB = b(intent);
        Log.i(TAG, "Received " + strA + " : " + strB);
        int iIsReceivingEnabled = Texting.isReceivingEnabled(context);
        if (iIsReceivingEnabled == 1) {
            Log.i(TAG, context.getApplicationInfo().packageName + " Receiving is not enabled, ignoring message.");
            return;
        }
        if ((iIsReceivingEnabled == 2 || a(context)) && !Texting.isRunning()) {
            Log.i(TAG, context.getApplicationInfo().packageName + " Texting isn't running, and either receivingEnabled is FOREGROUND or we are the repl.");
            return;
        }
        Texting.handledReceivedMessage(context, strA, strB);
        if (Texting.isRunning()) {
            Log.i(TAG, context.getApplicationInfo().packageName + " App in Foreground, delivering message.");
            return;
        }
        Log.i(TAG, context.getApplicationInfo().packageName + " Texting isn't running, but receivingEnabled == 2, sending notification.");
        a(context, strA, strB);
    }

    private String a(Intent intent) {
        String number = "";
        try {
        } catch (NullPointerException e) {
            Log.w(TAG, "Unable to retrieve originating address from SmsMessage", e);
        }
        if (intent.getAction().equals("com.google.android.apps.googlevoice.SMS_RECEIVED")) {
            return PhoneNumberUtils.formatNumber(intent.getExtras().getString(Texting.PHONE_NUMBER_TAG));
        }
        if (SdkLevel.getLevel() >= 19) {
            for (SmsMessage smsMessage : KitkatUtil.getMessagesFromIntent(intent)) {
                if (smsMessage != null) {
                    String originatingAddress = smsMessage.getOriginatingAddress();
                    if (SdkLevel.getLevel() >= 21) {
                        number = LollipopUtil.formatNumber(originatingAddress);
                    } else {
                        number = PhoneNumberUtils.formatNumber(originatingAddress);
                    }
                }
            }
        } else {
            for (Object obj : (Object[]) intent.getExtras().get("pdus")) {
                number = PhoneNumberUtils.formatNumber(SmsMessage.createFromPdu((byte[]) obj).getOriginatingAddress());
            }
        }
        return number;
    }

    private String b(Intent intent) {
        try {
            if (intent.getAction().equals("com.google.android.apps.googlevoice.SMS_RECEIVED")) {
                return intent.getExtras().getString(Texting.MESSAGE_TAG);
            }
            if (SdkLevel.getLevel() >= 19) {
                StringBuilder sb = new StringBuilder();
                for (SmsMessage smsMessage : KitkatUtil.getMessagesFromIntent(intent)) {
                    if (smsMessage != null) {
                        sb.append(smsMessage.getMessageBody());
                    }
                }
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : (Object[]) intent.getExtras().get("pdus")) {
                sb2.append(SmsMessage.createFromPdu((byte[]) obj).getMessageBody());
            }
            return sb2.toString();
        } catch (NullPointerException e) {
            Log.w(TAG, "Unable to retrieve message body from SmsMessage", e);
            return "";
        }
    }

    private void a(Context context, String str, String str2) {
        Log.i(TAG, "sendingNotification " + str + ":" + str2);
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder();
        sb.append("Package name : ");
        sb.append(packageName);
        Log.i(TAG, sb.toString());
        try {
            String str3 = packageName + ".Screen1";
            Intent intent = new Intent(context, Class.forName(str3));
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(805306368);
            PendingIntent activity = PendingIntent.getActivity(context, 0, intent, Declaration.PACKAGE_ACCESS);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
            NotificationCompat.Builder defaults = new NotificationCompat.Builder(context).setSmallIcon(R.drawable.sym_call_incoming).setTicker(str + " : " + str2).setWhen(System.currentTimeMillis()).setAutoCancel(true).setDefaults(1);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Sms from ");
            sb2.append(str);
            notificationManager.notify(null, NOTIFICATION_ID, defaults.setContentTitle(sb2.toString()).setContentText(str2).setContentIntent(activity).setNumber(Texting.getCachedMsgCount()).build());
            Log.i(TAG, "Notification sent, classname: " + str3);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private boolean a(Context context) {
        try {
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder();
            sb.append(packageName);
            sb.append(".Screen1");
            return Class.forName(sb.toString()).getSuperclass().equals(ReplForm.class);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
