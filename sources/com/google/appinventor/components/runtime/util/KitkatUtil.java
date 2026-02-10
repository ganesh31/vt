package com.google.appinventor.components.runtime.util;

import android.content.Intent;
import android.os.Build;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class KitkatUtil {
    private KitkatUtil() {
    }

    public static List<SmsMessage> getMessagesFromIntent(Intent intent) {
        ArrayList arrayList = new ArrayList();
        SmsMessage[] messagesFromIntent = Telephony.Sms.Intents.getMessagesFromIntent(intent);
        if (messagesFromIntent != null && messagesFromIntent.length >= 0) {
            Collections.addAll(arrayList, messagesFromIntent);
        }
        return arrayList;
    }

    public static int getMinWidth(TextView textView) {
        if (Build.VERSION.SDK_INT >= 16) {
            return textView.getMinWidth();
        }
        return textView.getWidth();
    }

    public static int getMinHeight(TextView textView) {
        if (Build.VERSION.SDK_INT >= 16) {
            return textView.getMinHeight();
        }
        return textView.getHeight();
    }
}
