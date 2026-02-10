package com.google.appinventor.components.runtime;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import edu.mit.media.funf.FunfManager;
import edu.mit.media.funf.json.IJsonObject;
import edu.mit.media.funf.probe.Probe;
import edu.mit.media.funf.probe.builtin.CallLogProbe;
import edu.mit.media.funf.time.TimeUnit;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.READ_CONTACTS")
@DesignerComponent(category = ComponentCategory.INTERNAL, description = "Return information of recent calls. A wrapper around Android.Calllog.Calls (see http://developer.android.com/reference/android/provider/CallLog.Calls.html). Could specifiy \"afterDate\" parameter to only read calllog information after that date. Some of the returning fields (name, number, numberType, numberLabel) can be returned as hashed for privacy reasons", iconName = "images/phoneCall.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "funf.jar")
/* loaded from: classes.dex */
public class CallLogHistory extends ProbeBase {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private long f224a;

    /* renamed from: a, reason: collision with other field name */
    Context f225a;

    /* renamed from: a, reason: collision with other field name */
    final Handler f226a;

    /* renamed from: a, reason: collision with other field name */
    JsonParser f227a;

    /* renamed from: a, reason: collision with other field name */
    private Probe.DataListener f228a;

    /* renamed from: a, reason: collision with other field name */
    private CallLogProbe f229a;

    /* renamed from: a, reason: collision with other field name */
    private final String f230a;

    /* renamed from: a, reason: collision with other field name */
    SimpleDateFormat f231a;
    private final int b;

    /* renamed from: b, reason: collision with other field name */
    private long f232b;

    /* renamed from: b, reason: collision with other field name */
    private final String f233b;
    private final int c;

    /* renamed from: c, reason: collision with other field name */
    private String f234c;
    private String d;
    private String e;
    private String f;
    private String g;

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "MISSED" : "OUTGOING" : "INCOMING";
    }

    @SimpleProperty(description = "The default interval (in seconds) between each scan for this probe")
    public float DefaultInterval() {
        return 86400.0f;
    }

    public CallLogHistory(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f230a = "CallLogProbe";
        this.f233b = "edu.mit.media.funf.probe.builtin.CallLogProbe";
        this.f232b = 0L;
        this.b = 86400;
        this.c = 15;
        this.f231a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.f227a = new JsonParser();
        this.f228a = new Probe.DataListener() { // from class: com.google.appinventor.components.runtime.CallLogHistory.1
            public void onDataCompleted(IJsonObject iJsonObject, JsonElement jsonElement) {
            }

            public void onDataReceived(IJsonObject iJsonObject, IJsonObject iJsonObject2) {
                Log.i("CallLogProbe", "receive data of calllog");
                Log.i("CallLogProbe", "DATA: " + iJsonObject2.toString());
                if (CallLogHistory.this.enabledSaveToDB) {
                    CallLogHistory.this.saveToDB(iJsonObject, iJsonObject2);
                }
                Message messageObtainMessage = CallLogHistory.this.f226a.obtainMessage();
                messageObtainMessage.obj = iJsonObject2;
                CallLogHistory.this.f226a.sendMessage(messageObtainMessage);
            }
        };
        this.f226a = new Handler() { // from class: com.google.appinventor.components.runtime.CallLogHistory.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                IJsonObject iJsonObject = (IJsonObject) message.obj;
                Log.i("CallLogProbe", "Update component's varibles.....");
                if (CallLogHistory.this.f1440a) {
                    String asString = iJsonObject.get("name").getAsString();
                    String asString2 = iJsonObject.get("number").getAsString();
                    String asString3 = iJsonObject.get("numbertype").getAsString();
                    String asString4 = iJsonObject.get("numberlabel").getAsString();
                    JsonObject asJsonObject = CallLogHistory.this.f227a.parse(asString).getAsJsonObject();
                    JsonObject asJsonObject2 = CallLogHistory.this.f227a.parse(asString2).getAsJsonObject();
                    JsonObject asJsonObject3 = CallLogHistory.this.f227a.parse(asString3).getAsJsonObject();
                    JsonObject asJsonObject4 = CallLogHistory.this.f227a.parse(asString4).getAsJsonObject();
                    CallLogHistory.this.f234c = asJsonObject.get("ONE_WAY_HASH").getAsString();
                    CallLogHistory.this.d = asJsonObject2.get("ONE_WAY_HASH").getAsString();
                    CallLogHistory.this.f = asJsonObject3.get("ONE_WAY_HASH").getAsString();
                    CallLogHistory.this.e = asJsonObject4.get("ONE_WAY_HASH").getAsString();
                } else {
                    CallLogHistory.this.f234c = iJsonObject.get("name") == null ? "" : iJsonObject.get("name").getAsString();
                    CallLogHistory.this.d = iJsonObject.get("number") == null ? "" : iJsonObject.get("number").getAsString();
                    CallLogHistory.this.f = iJsonObject.get("numbertype") == null ? "" : iJsonObject.get("numbertype").getAsString();
                    CallLogHistory.this.e = iJsonObject.get("numberlabel") != null ? iJsonObject.get("numberlabel").getAsString() : "";
                }
                CallLogHistory.this.f224a = iJsonObject.get("date").getAsLong();
                CallLogHistory.this.a = iJsonObject.get(TypedValues.TransitionType.S_DURATION).getAsInt();
                CallLogHistory callLogHistory = CallLogHistory.this;
                callLogHistory.g = callLogHistory.a(iJsonObject.get("type").getAsInt());
                CallLogHistory callLogHistory2 = CallLogHistory.this;
                callLogHistory2.CalllogsInfoReceived(callLogHistory2.f224a, CallLogHistory.this.a, CallLogHistory.this.f234c, CallLogHistory.this.d, CallLogHistory.this.f, CallLogHistory.this.g);
            }
        };
        this.form.registerForOnDestroy(this);
        this.f225a = componentContainer.$context();
        this.mainUIThreadActivity = componentContainer.$context();
        Log.i("CallLogProbe", "Before create probe");
        this.gson = new GsonBuilder().registerTypeAdapterFactory(FunfManager.getProbeFactory(this.mainUIThreadActivity)).create();
        this.f229a = (CallLogProbe) this.gson.fromJson(new JsonObject(), CallLogProbe.class);
        this.interval = 86400;
        this.a = 15;
    }

    @SimpleFunction(description = "Specify the date after which the callogs occurred. The formate should be \"YYYY-MM-DD HH:mm:ss\"")
    public void AfterDate(String str) {
        Date date;
        if ("".equals(str)) {
            return;
        }
        try {
            date = this.f231a.parse(str);
        } catch (ParseException e) {
            this.form.dispatchErrorOccurredEvent(this, "AfterDate", ErrorMessages.ERROR_DATE_FORMAT, e.getMessage());
            date = null;
        }
        this.f232b = TimeUnit.MILLISECONDS.toSeconds(date.getTime());
        Log.i("CallLogProbe", "afterDate: " + DateFormat.getDateFormat(this.f225a).format(Long.valueOf(this.f232b * 1000)));
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    @SimpleFunction(description = "Enable calllog history probe to run once")
    public void Enabled(boolean z) {
        if (this.enabled != z) {
            this.enabled = z;
        }
        JsonObject jsonObject = new JsonObject();
        if (z) {
            long j = this.f232b;
            if (j != 0) {
                jsonObject.addProperty("afterDate", Long.valueOf(j));
            }
            jsonObject.addProperty("hideSensitiveData", Boolean.valueOf(this.f1440a));
            CallLogProbe callLogProbe = (CallLogProbe) this.gson.fromJson(jsonObject, CallLogProbe.class);
            this.f229a = callLogProbe;
            callLogProbe.registerListener(new Probe.DataListener[]{this.f228a});
            Log.i("CallLogProbe", "run-once config:" + jsonObject);
            return;
        }
        this.f229a.unregisterListener(new Probe.DataListener[]{this.f228a});
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void unregisterDataRequest() {
        Log.i("CallLogProbe", "Unregistering calllog data requests.");
        this.mBoundFunfManager.unrequestAllData2(this.f228a);
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void registerDataRequest(int i, int i2) {
        Log.i("CallLogProbe", "Registering calllogs requests.");
        JsonObject dataRequest = getDataRequest(i, i2, "edu.mit.media.funf.probe.builtin.CallLogProbe");
        long j = this.f232b;
        if (j != 0) {
            dataRequest.addProperty("afterDate", Long.valueOf(j));
        }
        dataRequest.addProperty("hideSensitiveData", Boolean.valueOf(this.f1440a));
        Log.i("CallLogProbe", "CallLog request: " + dataRequest.toString());
        this.mBoundFunfManager.requestData(this.f228a, dataRequest);
    }

    @SimpleEvent
    public void CalllogsInfoReceived(final long j, final long j2, final String str, final String str2, final String str3, final String str4) {
        if (this.enabled || this.enabledSchedule) {
            this.mainUIThreadActivity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.CallLogHistory.3
                @Override // java.lang.Runnable
                public void run() {
                    Log.i("CallLogProbe", "CalllogsInfoReceived() is called");
                    EventDispatcher.dispatchEvent(CallLogHistory.this, "CalllogsInfoReceived", Long.valueOf(j), Long.valueOf(j2), str, str2, str3, str4);
                }
            });
        }
    }
}
