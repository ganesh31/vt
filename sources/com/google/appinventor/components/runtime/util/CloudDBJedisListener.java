package com.google.appinventor.components.runtime.util;

import android.util.Log;
import com.google.appinventor.components.runtime.CloudDB;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import redis.clients.jedis.JedisPubSub;

/* loaded from: classes.dex */
public class CloudDBJedisListener extends JedisPubSub {
    private static String a = "CloudDB";

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1842a = false;

    /* renamed from: a, reason: collision with other field name */
    private Thread f1843a = Thread.currentThread();
    public CloudDB cloudDB;

    public void onSubscribe(String str, int i) {
    }

    public CloudDBJedisListener(CloudDB cloudDB) {
        this.cloudDB = cloudDB;
    }

    public void onMessage(String str, String str2) throws IOException {
        try {
            List list = (List) JsonUtil.getObjectFromJson(str2, false);
            String str3 = (String) list.get(0);
            for (Object obj : (List) list.get(1)) {
                String jsonRepresentationIfValueFileName = JsonUtil.getJsonRepresentationIfValueFileName(this.cloudDB.getForm(), obj);
                if (jsonRepresentationIfValueFileName == null) {
                    this.cloudDB.DataChanged(str3, obj);
                } else {
                    this.cloudDB.DataChanged(str3, jsonRepresentationIfValueFileName);
                }
            }
        } catch (JSONException e) {
            Log.e(a, "onMessage: JSONException", e);
            this.cloudDB.CloudDBError("System Error: " + e.getMessage());
        }
    }

    public void terminate() {
        this.f1843a.interrupt();
    }
}
