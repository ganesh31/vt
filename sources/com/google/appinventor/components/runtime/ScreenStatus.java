package com.google.appinventor.components.runtime;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import edu.mit.media.funf.FunfManager;
import edu.mit.media.funf.json.IJsonObject;
import edu.mit.media.funf.probe.Probe;
import edu.mit.media.funf.probe.builtin.ScreenProbe;

@DesignerComponent(category = ComponentCategory.INTERNAL, description = "Return information about the  ", iconName = "images/screen_status.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "funf.jar")
@SimpleObject
/* loaded from: classes.dex */
public class ScreenStatus extends ProbeBase {
    private final int a;

    /* renamed from: a, reason: collision with other field name */
    private long f1482a;

    /* renamed from: a, reason: collision with other field name */
    final Handler f1483a;

    /* renamed from: a, reason: collision with other field name */
    private Probe.DataListener f1484a;

    /* renamed from: a, reason: collision with other field name */
    private ScreenProbe f1485a;

    /* renamed from: a, reason: collision with other field name */
    private final String f1486a;
    private final int b;

    /* renamed from: b, reason: collision with other field name */
    private final String f1487b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1488b;

    @SimpleProperty(description = "The default duration (in seconds) of each scan for this probe")
    public float DefaultDuration() {
        return 15.0f;
    }

    @SimpleProperty(description = "The default interval (in seconds) between each scan for this probe")
    public float DefaultInterval() {
        return 900.0f;
    }

    public ScreenStatus(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1486a = "ScreenStatus";
        this.f1487b = "edu.mit.media.funf.probe.builtin.ScreenProbe";
        this.a = TypedValues.Custom.TYPE_INT;
        this.b = 15;
        this.f1484a = new Probe.DataListener() { // from class: com.google.appinventor.components.runtime.ScreenStatus.1
            public void onDataCompleted(IJsonObject iJsonObject, JsonElement jsonElement) {
            }

            public void onDataReceived(IJsonObject iJsonObject, IJsonObject iJsonObject2) {
                Log.i("ScreenStatus", "receive data of running applications");
                Log.i("ScreenStatus", "DATA: " + iJsonObject2.toString());
                if (ScreenStatus.this.enabledSaveToDB) {
                    ScreenStatus.this.saveToDB(iJsonObject, iJsonObject2);
                }
                Message messageObtainMessage = ScreenStatus.this.f1483a.obtainMessage();
                messageObtainMessage.obj = iJsonObject2;
                ScreenStatus.this.f1483a.sendMessage(messageObtainMessage);
            }
        };
        this.f1483a = new Handler() { // from class: com.google.appinventor.components.runtime.ScreenStatus.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                IJsonObject iJsonObject = (IJsonObject) message.obj;
                Log.i("ScreenStatus", "Update component's varibles.....");
                ScreenStatus.this.f1488b = iJsonObject.get("screenOn").getAsBoolean();
                ScreenStatus.this.f1482a = iJsonObject.get("timestamp").getAsLong();
                Log.i("ScreenStatus", " before call ApplicationsInfoReceived()");
                ScreenStatus screenStatus = ScreenStatus.this;
                screenStatus.ScreenInfoReceived(screenStatus.f1482a, ScreenStatus.this.f1488b);
                Log.i("ScreenStatus", " after call ApplicationsInfoReceived()");
            }
        };
        this.form.registerForOnDestroy(this);
        this.mainUIThreadActivity = componentContainer.$context();
        Log.i("ScreenStatus", "Before create probe");
        this.gson = new GsonBuilder().registerTypeAdapterFactory(FunfManager.getProbeFactory(this.mainUIThreadActivity)).create();
        this.f1485a = (ScreenProbe) this.gson.fromJson(new JsonObject(), ScreenProbe.class);
        this.interval = TypedValues.Custom.TYPE_INT;
        this.duration = 15;
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    @SimpleFunction(description = "Enable screen status sensor to run once")
    public void Enabled(boolean z) {
        if (this.enabled != z) {
            this.enabled = z;
        }
        if (z) {
            this.f1485a.registerListener(new Probe.DataListener[]{this.f1484a});
            Log.i("ScreenStatus", "register listener for run-once");
        } else {
            this.f1485a.unregisterListener(new Probe.DataListener[]{this.f1484a});
            Log.i("ScreenStatus", "unregister run-once listener");
        }
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void unregisterDataRequest() {
        Log.i("ScreenStatus", "Unregistering data requests.");
        this.mBoundFunfManager.unrequestAllData2(this.f1484a);
        Log.i("ScreenStatus", "After Unregistering data requests.");
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void registerDataRequest(int i, int i2) {
        Log.i("ScreenStatus", "Registering data requests.");
        JsonElement dataRequest = getDataRequest(i, i2, "edu.mit.media.funf.probe.builtin.ScreenProbe");
        Log.i("ScreenStatus", "Data request: " + dataRequest.toString());
        this.mBoundFunfManager.requestData(this.f1484a, dataRequest);
    }

    @SimpleEvent
    public void ScreenInfoReceived(final long j, final boolean z) {
        if (this.enabled || this.enabledSchedule) {
            this.mainUIThreadActivity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.ScreenStatus.3
                @Override // java.lang.Runnable
                public void run() {
                    Log.i("ScreenStatus", "ScreenInfoReceived() is called");
                    EventDispatcher.dispatchEvent(ScreenStatus.this, "ScreenInfoReceived", Long.valueOf(j), Boolean.valueOf(z));
                }
            });
        }
    }
}
