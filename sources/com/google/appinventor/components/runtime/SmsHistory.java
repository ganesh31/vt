package com.google.appinventor.components.runtime;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.format.DateFormat;
import android.util.Log;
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
import edu.mit.media.funf.probe.builtin.SmsProbe;
import edu.mit.media.funf.time.TimeUnit;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.READ_SMS")
@DesignerComponent(category = ComponentCategory.INTERNAL, description = "Messages sent and received by this device using SMS. Sensitive data is hashed for user privacy.Could specifiy \"afterDate\" parameter to only read sms information after that date.", iconName = "images/sms_history.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "funf.jar")
/* loaded from: classes.dex */
public class SmsHistory extends ProbeBase {
    private final int a;

    /* renamed from: a, reason: collision with other field name */
    private long f1512a;

    /* renamed from: a, reason: collision with other field name */
    Context f1513a;

    /* renamed from: a, reason: collision with other field name */
    final Handler f1514a;

    /* renamed from: a, reason: collision with other field name */
    JsonParser f1515a;

    /* renamed from: a, reason: collision with other field name */
    private Probe.DataListener f1516a;

    /* renamed from: a, reason: collision with other field name */
    private SmsProbe f1517a;

    /* renamed from: a, reason: collision with other field name */
    private final String f1518a;

    /* renamed from: a, reason: collision with other field name */
    SimpleDateFormat f1519a;
    private final int b;

    /* renamed from: b, reason: collision with other field name */
    private long f1520b;

    /* renamed from: b, reason: collision with other field name */
    private final String f1521b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1522b;
    private String c;
    private String d;
    private String e;

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i) {
        switch (i) {
            case 1:
                return "INBOX";
            case 2:
                return "SENT";
            case 3:
                return "DRAFT";
            case 4:
                return "OUTBOX";
            case 5:
                return "FAILED";
            case 6:
                return "QUEUED";
            default:
                return "";
        }
    }

    @SimpleProperty(description = "The default interval (in seconds) between each scan for this probe")
    public float DefaultInterval() {
        return 43200.0f;
    }

    public SmsHistory(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1518a = "SmsProbe";
        this.f1521b = "edu.mit.media.funf.probe.builtin.SmsProbe";
        this.a = 43200;
        this.b = 15;
        this.f1519a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.f1520b = 0L;
        this.f1515a = new JsonParser();
        this.f1516a = new Probe.DataListener() { // from class: com.google.appinventor.components.runtime.SmsHistory.1
            public void onDataCompleted(IJsonObject iJsonObject, JsonElement jsonElement) {
            }

            public void onDataReceived(IJsonObject iJsonObject, IJsonObject iJsonObject2) {
                Log.i("SmsProbe", "receive data of calllog");
                Log.i("SmsProbe", "DATA: " + iJsonObject2.toString());
                if (SmsHistory.this.enabledSaveToDB) {
                    SmsHistory.this.saveToDB(iJsonObject, iJsonObject2);
                }
                Message messageObtainMessage = SmsHistory.this.f1514a.obtainMessage();
                messageObtainMessage.obj = iJsonObject2;
                SmsHistory.this.f1514a.sendMessage(messageObtainMessage);
            }
        };
        this.f1514a = new Handler() { // from class: com.google.appinventor.components.runtime.SmsHistory.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                IJsonObject iJsonObject = (IJsonObject) message.obj;
                Log.i("SmsProbe", "Update component's varibles.....");
                if (SmsHistory.this.f1440a) {
                    String asString = iJsonObject.get("address") == null ? "" : iJsonObject.get("address").getAsString();
                    String asString2 = iJsonObject.get("body") == null ? "" : iJsonObject.get("body").getAsString();
                    if (asString == "") {
                        SmsHistory.this.c = "";
                    } else {
                        SmsHistory.this.c = SmsHistory.this.f1515a.parse(asString).getAsJsonObject().get("ONE_WAY_HASH").getAsString();
                    }
                    if (asString2 == "") {
                        SmsHistory.this.d = "";
                    } else {
                        SmsHistory.this.d = SmsHistory.this.f1515a.parse(asString2).getAsJsonObject().get("ONE_WAY_HASH").getAsString();
                    }
                } else {
                    SmsHistory.this.c = iJsonObject.get("address") == null ? "" : iJsonObject.get("address").getAsString();
                    SmsHistory.this.d = iJsonObject.get("body") != null ? iJsonObject.get("body").getAsString() : "";
                }
                SmsHistory.this.f1512a = iJsonObject.get("date").getAsLong();
                SmsHistory.this.f1522b = iJsonObject.get("read").getAsBoolean();
                SmsHistory smsHistory = SmsHistory.this;
                smsHistory.e = smsHistory.a(iJsonObject.get("type").getAsInt());
                SmsHistory smsHistory2 = SmsHistory.this;
                smsHistory2.SmsInfoReceived(smsHistory2.f1512a, SmsHistory.this.c, SmsHistory.this.d, SmsHistory.this.e, SmsHistory.this.f1522b);
            }
        };
        this.form.registerForOnDestroy(this);
        this.f1513a = componentContainer.$context();
        this.mainUIThreadActivity = componentContainer.$context();
        Log.i("SmsProbe", "Before create probe");
        this.gson = new GsonBuilder().registerTypeAdapterFactory(FunfManager.getProbeFactory(this.mainUIThreadActivity)).create();
        this.f1517a = (SmsProbe) this.gson.fromJson(new JsonObject(), SmsProbe.class);
        this.interval = 43200;
        this.duration = 15;
    }

    @SimpleFunction(description = "Specify the date after which the SMS messages occurred. The formate should be \"YYYY-MM-DD HH:mm:ss\". Note everytime when the SMS messages are read, one needs toreset AfterDate if likes to read those messages again.")
    public void AfterDate(String str) {
        Date date;
        if ("".equals(str)) {
            return;
        }
        try {
            date = this.f1519a.parse(str);
        } catch (ParseException e) {
            this.form.dispatchErrorOccurredEvent(this, "AfterDate", ErrorMessages.ERROR_DATE_FORMAT, e.getMessage());
            date = null;
        }
        this.f1520b = TimeUnit.MILLISECONDS.toSeconds(date.getTime());
        Log.i("SmsProbe", "afterDate: " + DateFormat.getDateFormat(this.f1513a).format(Long.valueOf(this.f1520b * 1000)));
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    @SimpleFunction(description = "Enable sms history sensor to run once")
    public void Enabled(boolean z) {
        if (this.enabled != z) {
            this.enabled = z;
        }
        JsonObject jsonObject = new JsonObject();
        if (z) {
            long j = this.f1520b;
            if (j != 0) {
                jsonObject.addProperty("afterDate", Long.valueOf(j));
            }
            jsonObject.addProperty("hideSensitiveData", Boolean.valueOf(this.f1440a));
            SmsProbe smsProbe = (SmsProbe) this.gson.fromJson(jsonObject, SmsProbe.class);
            this.f1517a = smsProbe;
            smsProbe.registerListener(new Probe.DataListener[]{this.f1516a});
            Log.i("SmsProbe", "run-once config for SMS:" + jsonObject);
            return;
        }
        this.f1517a.unregisterListener(new Probe.DataListener[]{this.f1516a});
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void unregisterDataRequest() {
        Log.i("SmsProbe", "Unregistering sms data requests.");
        this.mBoundFunfManager.unrequestAllData2(this.f1516a);
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void registerDataRequest(int i, int i2) {
        Log.i("SmsProbe", "Registering sms requests.");
        JsonObject dataRequest = getDataRequest(i, i2, "edu.mit.media.funf.probe.builtin.SmsProbe");
        long j = this.f1520b;
        if (j != 0) {
            dataRequest.addProperty("afterDate", Long.valueOf(j));
        }
        dataRequest.addProperty("hideSensitiveData", Boolean.valueOf(this.f1440a));
        Log.i("SmsProbe", "CallLog request: " + dataRequest.toString());
        this.mBoundFunfManager.requestData(this.f1516a, dataRequest);
    }

    @SimpleEvent
    public void SmsInfoReceived(final long j, final String str, final String str2, final String str3, final boolean z) {
        if (this.enabled || this.enabledSchedule) {
            this.mainUIThreadActivity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.SmsHistory.3
                @Override // java.lang.Runnable
                public void run() {
                    Log.i("SmsProbe", "SmsInfoReceived() is called");
                    EventDispatcher.dispatchEvent(SmsHistory.this, "SmsInfoReceived", Long.valueOf(j), str, str2, str3, Boolean.valueOf(z));
                }
            });
        }
    }
}
