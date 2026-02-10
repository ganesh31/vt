package com.google.appinventor.components.runtime.util;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.appinventor.components.runtime.PhoneStatus;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class RetValManager {
    private static final long a = 10000;

    /* renamed from: a, reason: collision with other field name */
    private static final String f1958a = "RetValManager";

    /* renamed from: a, reason: collision with other field name */
    private static final Object f1957a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private static ArrayList<JSONObject> f1959a = new ArrayList<>(10);

    private RetValManager() {
    }

    public static void appendReturnValue(String str, String str2, String str3) {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, str2);
                jSONObject.put("type", "return");
                jSONObject.put("value", str3);
                jSONObject.put("blockid", str);
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static void sendError(String str) {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("type", Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                jSONObject.put("value", str);
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static void pushScreen(String str, Object obj) {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("type", "pushScreen");
                jSONObject.put("screen", str);
                if (obj != null) {
                    jSONObject.put("value", obj.toString());
                }
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static void popScreen(String str) {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("type", "popScreen");
                if (str != null) {
                    jSONObject.put("value", str.toString());
                }
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static void assetTransferred(String str) {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("type", "assetTransferred");
                if (str != null) {
                    jSONObject.put("value", str.toString());
                }
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static void extensionsLoaded() {
        synchronized (f1957a) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("type", "extensionsLoaded");
                boolean zIsEmpty = f1959a.isEmpty();
                f1959a.add(jSONObject);
                if (PhoneStatus.getUseWebRTC()) {
                    a();
                } else if (zIsEmpty) {
                    f1957a.notifyAll();
                }
            } catch (JSONException e) {
                Log.e(f1958a, "Error building retval", e);
            }
        }
    }

    public static String fetch(boolean z) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f1957a) {
            while (f1959a.isEmpty() && z && System.currentTimeMillis() - jCurrentTimeMillis <= 9900) {
                try {
                    f1957a.wait(10000L);
                } catch (InterruptedException unused) {
                }
            }
            JSONArray jSONArray = new JSONArray((Collection) f1959a);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
                jSONObject.put("values", jSONArray);
                f1959a.clear();
                string = jSONObject.toString();
            } catch (JSONException e) {
                Log.e(f1958a, "Error fetching retvals", e);
                return "{\"status\" : \"BAD\", \"message\" : \"Failure in RetValManager\"}";
            }
        }
        return string;
    }

    private static void a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, "OK");
            jSONObject.put("values", new JSONArray((Collection) f1959a));
            ReplForm.returnRetvals(jSONObject.toString());
            f1959a.clear();
        } catch (JSONException e) {
            Log.e(f1958a, "Error building retval", e);
        }
    }
}
