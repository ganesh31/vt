package com.google.appinventor.components.runtime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.telephony.TelephonyManager;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.EndedStatus;
import com.google.appinventor.components.common.StartedStatus;
import com.google.appinventor.components.runtime.util.BulkPermissionRequest;
import com.google.appinventor.components.runtime.util.PhoneCallUtil;

@DesignerComponent(category = ComponentCategory.SOCIAL, description = "<p>A non-visible component that makes a phone call to the number specified in the <code>PhoneNumber</code> property, which can be set either in the Designer or Blocks Editor. The component has a <code>MakePhoneCall</code> method, enabling the program to launch a phone call.</p><p>Often, this component is used with the <code>ContactPicker</code> component, which lets the user select a contact from the ones stored on the phone and sets the <code>PhoneNumber</code> property to the contact's phone number.</p><p>To directly specify the phone number (e.g., 650-555-1212), set the <code>PhoneNumber</code> property to a Text with the specified digits (e.g., \"6505551212\").  Dashes, dots, and parentheses may be included (e.g., \"(650)-555-1212\") but will be ignored; spaces may not be included.</p>", iconName = "images/phoneCall.png", nonVisible = true, version = 3)
@SimpleObject
/* loaded from: classes.dex */
public class PhoneCall extends AndroidNonvisibleComponent implements ActivityResultListener, Component, OnDestroyListener {
    private static final int a = 1346916174;

    /* renamed from: a, reason: collision with other field name */
    private final Context f1407a;

    /* renamed from: a, reason: collision with other field name */
    private final a f1408a;

    /* renamed from: a, reason: collision with other field name */
    private String f1409a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1410a;
    private boolean b;

    private enum b {
        INCOMING_WAITING,
        INCOMING_ANSWERED,
        OUTGOING_WAITING
    }

    public PhoneCall(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1410a = false;
        this.b = false;
        this.f1407a = componentContainer.$context();
        this.form.registerForOnDestroy(this);
        this.form.registerForActivityResult(this, a);
        PhoneNumber("");
        this.f1408a = new a();
    }

    public void Initialize() {
        if (this.form.doesAppDeclarePermission("android.permission.READ_CALL_LOG")) {
            this.form.askPermission(new BulkPermissionRequest(this, "Initialize", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.READ_PHONE_STATE", "android.permission.READ_CALL_LOG") { // from class: com.google.appinventor.components.runtime.PhoneCall.1
                @Override // com.google.appinventor.components.runtime.util.BulkPermissionRequest
                public void onGranted() {
                    PhoneCall.this.a();
                }
            });
        }
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String PhoneNumber() {
        return this.f1409a;
    }

    @SimpleProperty
    @DesignerProperty(editorType = "string")
    public void PhoneNumber(String str) {
        this.f1409a = str;
    }

    @SimpleFunction(description = "Launches the default dialer app set to start a phone call usingthe number in the PhoneNumber property.")
    public void MakePhoneCall() {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.fromParts("tel", this.f1409a, null));
        if (intent.resolveActivity(this.form.getPackageManager()) != null) {
            this.form.startActivityForResult(intent, a);
        }
    }

    @SimpleFunction(description = "Directly initiates a phone call using the number in the PhoneNumber property.")
    @UsesPermissions({"android.permission.CALL_PHONE"})
    public void MakePhoneCallDirect() {
        if (!this.f1410a) {
            this.form.askPermission("android.permission.CALL_PHONE", new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.PhoneCall.2
                @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                public void HandlePermissionResponse(String str, boolean z) {
                    if (z) {
                        PhoneCall.this.f1410a = true;
                        PhoneCall.this.MakePhoneCallDirect();
                    } else {
                        PhoneCall.this.form.dispatchPermissionDeniedEvent(PhoneCall.this, "MakePhoneCall", "android.permission.CALL_PHONE");
                    }
                }
            });
        } else {
            PhoneCallUtil.makePhoneCall(this.f1407a, this.f1409a);
        }
    }

    @UsesPermissions({"android.permission.PROCESS_OUTGOING_CALLS", "android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE"})
    @SimpleEvent(description = "Event indicating that a phonecall has started. If status is 1, incoming call is ringing; if status is 2, outgoing call is dialled. phoneNumber is the incoming/outgoing phone number.")
    public void PhoneCallStarted(@Options(StartedStatus.class) int i, String str) {
        StartedStatus startedStatusFromUnderlyingValue = StartedStatus.fromUnderlyingValue(Integer.valueOf(i));
        if (startedStatusFromUnderlyingValue != null) {
            PhoneCallStartedAbstract(startedStatusFromUnderlyingValue, str);
        }
    }

    public void PhoneCallStartedAbstract(StartedStatus startedStatus, String str) {
        EventDispatcher.dispatchEvent(this, "PhoneCallStarted", startedStatus.toUnderlyingValue(), str);
    }

    @UsesPermissions({"android.permission.PROCESS_OUTGOING_CALLS", "android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE"})
    @SimpleEvent(description = "Event indicating that a phone call has ended. If status is 1, incoming call is missed or rejected; if status is 2, incoming call is answered before hanging up; if status is 3, outgoing call is hung up. phoneNumber is the ended call phone number.")
    public void PhoneCallEnded(@Options(EndedStatus.class) int i, String str) {
        EndedStatus endedStatusFromUnderlyingValue = EndedStatus.fromUnderlyingValue(Integer.valueOf(i));
        if (endedStatusFromUnderlyingValue != null) {
            PhoneCallEndedAbstract(endedStatusFromUnderlyingValue, str);
        }
    }

    public void PhoneCallEndedAbstract(EndedStatus endedStatus, String str) {
        EventDispatcher.dispatchEvent(this, "PhoneCallEnded", endedStatus.toUnderlyingValue(), str);
    }

    @UsesPermissions({"android.permission.PROCESS_OUTGOING_CALLS", "android.permission.READ_CALL_LOG", "android.permission.READ_PHONE_STATE"})
    @SimpleEvent(description = "Event indicating that an incoming phone call is answered. phoneNumber is the incoming call phone number.")
    public void IncomingCallAnswered(String str) {
        EventDispatcher.dispatchEvent(this, "IncomingCallAnswered", str);
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i == a) {
            PhoneCallStartedAbstract(StartedStatus.Outgoing, "");
        }
    }

    private class a extends BroadcastReceiver {
        private b a = null;

        /* renamed from: a, reason: collision with other field name */
        private String f1412a = "";

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.PHONE_STATE".equals(action)) {
                String stringExtra = intent.getStringExtra("state");
                if (TelephonyManager.EXTRA_STATE_RINGING.equals(stringExtra)) {
                    this.a = b.INCOMING_WAITING;
                    String stringExtra2 = intent.getStringExtra("incoming_number");
                    this.f1412a = stringExtra2;
                    if (stringExtra2 == null) {
                        return;
                    }
                    PhoneCall.this.PhoneCallStartedAbstract(StartedStatus.Incoming, this.f1412a);
                    return;
                }
                if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(stringExtra)) {
                    if (this.a == b.INCOMING_WAITING) {
                        this.a = b.INCOMING_ANSWERED;
                        PhoneCall.this.IncomingCallAnswered(this.f1412a);
                        return;
                    }
                    return;
                }
                if (TelephonyManager.EXTRA_STATE_IDLE.equals(stringExtra)) {
                    if (this.a == b.INCOMING_WAITING) {
                        PhoneCall.this.PhoneCallEndedAbstract(EndedStatus.IncomingRejected, this.f1412a);
                    } else if (this.a == b.INCOMING_ANSWERED) {
                        PhoneCall.this.PhoneCallEndedAbstract(EndedStatus.IncomingEnded, this.f1412a);
                    } else if (this.a == b.OUTGOING_WAITING) {
                        PhoneCall.this.PhoneCallEndedAbstract(EndedStatus.OutgoingEnded, this.f1412a);
                    }
                    this.a = null;
                    this.f1412a = "";
                    return;
                }
                return;
            }
            if ("android.intent.action.NEW_OUTGOING_CALL".equals(action)) {
                this.a = b.OUTGOING_WAITING;
                this.f1412a = intent.getStringExtra("android.intent.extra.PHONE_NUMBER");
                PhoneCall.this.PhoneCallStartedAbstract(StartedStatus.Outgoing, this.f1412a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.NEW_OUTGOING_CALL");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        this.f1407a.registerReceiver(this.f1408a, intentFilter);
        this.b = true;
    }

    private void b() {
        if (this.b) {
            this.f1407a.unregisterReceiver(this.f1408a);
            this.b = false;
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        b();
    }
}
