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
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import edu.mit.media.funf.FunfManager;
import edu.mit.media.funf.json.IJsonObject;
import edu.mit.media.funf.probe.Probe;
import edu.mit.media.funf.probe.builtin.BatteryProbe;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.BATTERY_STATS")
@DesignerComponent(category = ComponentCategory.INTERNAL, description = "Information about the type and current state of the battery in the device. ", iconName = "images/niotronBatteryTools.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "funf.jar")
/* loaded from: classes.dex */
public class BatterySensor extends ProbeBase {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private long f183a;

    /* renamed from: a, reason: collision with other field name */
    final Handler f184a;

    /* renamed from: a, reason: collision with other field name */
    private Probe.DataListener f185a;

    /* renamed from: a, reason: collision with other field name */
    private BatteryProbe f186a;

    /* renamed from: a, reason: collision with other field name */
    private final String f187a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private final String f188b;
    private final int c;
    private final int d;

    protected BatterySensor(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f187a = "BatterySensor";
        this.f188b = "edu.mit.media.funf.probe.builtin.BatteryProbe";
        this.c = TypedValues.Custom.TYPE_INT;
        this.d = 15;
        this.f185a = new Probe.DataListener() { // from class: com.google.appinventor.components.runtime.BatterySensor.1
            public void onDataCompleted(IJsonObject iJsonObject, JsonElement jsonElement) {
            }

            public void onDataReceived(IJsonObject iJsonObject, IJsonObject iJsonObject2) {
                Log.i("BatterySensor", "receive data of battery info");
                Log.i("BatterySensor", "DATA: " + iJsonObject2.toString());
                if (BatterySensor.this.enabledSaveToDB) {
                    BatterySensor.this.saveToDB(iJsonObject, iJsonObject2);
                }
                Message messageObtainMessage = BatterySensor.this.f184a.obtainMessage();
                messageObtainMessage.obj = iJsonObject2;
                BatterySensor.this.f184a.sendMessage(messageObtainMessage);
            }
        };
        this.f184a = new Handler() { // from class: com.google.appinventor.components.runtime.BatterySensor.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                IJsonObject iJsonObject = (IJsonObject) message.obj;
                Log.i("BatterySensor", "Update component's varibles.....");
                BatterySensor.this.f183a = iJsonObject.get("timestamp").getAsLong();
                BatterySensor.this.a = iJsonObject.get("scale").getAsInt();
                BatterySensor.this.b = iJsonObject.get(FirebaseAnalytics.Param.LEVEL).getAsInt();
                Log.i("BatterySensor", " before call BatteryInfoReceived()");
                BatterySensor batterySensor = BatterySensor.this;
                batterySensor.BatteryInfoReceived(batterySensor.f183a, BatterySensor.this.a, BatterySensor.this.b);
                Log.i("BatterySensor", " after call BatteryInfoReceived()");
            }
        };
        this.form.registerForOnDestroy(this);
        this.mainUIThreadActivity = componentContainer.$context();
        Log.i("BatterySensor", "Before create probe");
        this.gson = new GsonBuilder().registerTypeAdapterFactory(FunfManager.getProbeFactory(this.mainUIThreadActivity)).create();
        this.f186a = (BatteryProbe) this.gson.fromJson(new JsonObject(), BatteryProbe.class);
        this.interval = TypedValues.Custom.TYPE_INT;
        this.duration = 15;
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    @SimpleFunction(description = "Enable battery sensor to run once")
    public void Enabled(boolean z) {
        if (this.enabled != z) {
            this.enabled = z;
        }
        if (z) {
            this.f186a.registerListener(new Probe.DataListener[]{this.f185a});
            Log.i("BatterySensor", "register listener for run-once");
        } else {
            this.f186a.unregisterListener(new Probe.DataListener[]{this.f185a});
            Log.i("BatterySensor", "unregister run-once listener");
        }
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void unregisterDataRequest() {
        Log.i("BatterySensor", "Unregistering data requests.");
        this.mBoundFunfManager.unrequestAllData2(this.f185a);
        Log.i("BatterySensor", "After Unregistering data requests.");
    }

    @Override // com.google.appinventor.components.runtime.ProbeBase
    public void registerDataRequest(int i, int i2) {
        Log.i("BatterySensor", "Registering data requests.");
        JsonElement dataRequest = getDataRequest(i, i2, "edu.mit.media.funf.probe.builtin.BatteryProbe");
        Log.i("BatterySensor", "Data request: " + dataRequest.toString());
        this.mBoundFunfManager.requestData(this.f185a, dataRequest);
    }

    @SimpleEvent
    public void BatteryInfoReceived(final long j, final int i, final int i2) {
        if (this.enabled || this.enabledSchedule) {
            this.mainUIThreadActivity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.BatterySensor.3
                @Override // java.lang.Runnable
                public void run() {
                    Log.i("BatterySensor", "BatteryInfoReceived() is called");
                    EventDispatcher.dispatchEvent(BatterySensor.this, "BatteryInfoReceived", Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2));
                }
            });
        }
    }

    @SimpleProperty(description = "the current battery level of the device")
    public int Level() {
        Log.i("BatterySensor", "returning level: " + this.b);
        return this.b;
    }

    @SimpleProperty(description = "The timestamp of this sensor event.")
    public float Timestamp() {
        Log.i("BatterySensor", "returning timestamp: " + this.f183a);
        return this.f183a;
    }

    @SimpleProperty(description = "Battery SCALE, integer containing the maximum battery level")
    public int Scale() {
        Log.i("BatterySensor", "returning bettery scale: " + this.a);
        return this.a;
    }
}
