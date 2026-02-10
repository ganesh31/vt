package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class NotificationOpenedActivityHMS extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        processIntent();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) throws JSONException {
        super.onNewIntent(intent);
        processIntent();
    }

    private void processIntent() throws JSONException {
        processOpen(getIntent());
        finish();
    }

    private void processOpen(Intent intent) throws JSONException {
        NotificationPayloadProcessorHMS.handleHMSNotificationOpenIntent(this, intent);
    }
}
