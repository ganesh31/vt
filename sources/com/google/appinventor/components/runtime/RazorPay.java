package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesActivities;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.annotations.androidmanifest.ActivityElement;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import org.json.JSONException;
import org.json.JSONObject;

@SimpleObject
@UsesActivities(activities = {@ActivityElement(name = "com.google.appinventor.components.runtime.RazorPay$RazorActivity")})
@UsesPermissions(permissionNames = "android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.INTERNAL, description = "Razorpay payment gateway for users. Allows you to receive payment using mulltiple providers", iconName = "images/razorpay.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "razorpay.jar, razorpay.aar")
/* loaded from: classes.dex */
public final class RazorPay extends AndroidNonvisibleComponent {
    private static float a = 100.0f;

    /* renamed from: a, reason: collision with other field name */
    private static Activity f1446a = null;

    /* renamed from: a, reason: collision with other field name */
    private static RazorPay f1447a = null;

    /* renamed from: a, reason: collision with other field name */
    private static String f1448a = "";
    private static String b = "";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static String h = "";
    private static String i = "RazorPay Niotron";

    /* renamed from: a, reason: collision with other field name */
    private Context f1449a;

    public RazorPay(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1449a = componentContainer.$context();
        f1446a = componentContainer.$context();
        f1447a = this;
        Checkout.preload(this.f1449a);
    }

    public static class RazorActivity extends Activity implements PaymentResultListener {
        @Override // android.app.Activity
        public void onCreate(Bundle bundle) throws JSONException {
            super.onCreate(bundle);
            Checkout checkout = new Checkout();
            checkout.setKeyID(RazorPay.h);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", RazorPay.f1448a);
                jSONObject.put("name", RazorPay.f1448a);
                jSONObject.put("description", RazorPay.b);
                jSONObject.put("image", RazorPay.c);
                jSONObject.put(FirebaseAnalytics.Param.CURRENCY, RazorPay.d);
                jSONObject.put("order_id", RazorPay.e);
                jSONObject.put("amount", RazorPay.a);
                jSONObject.put("prefill.email", RazorPay.f);
                jSONObject.put("prefill.contact", RazorPay.g);
                checkout.open(this, jSONObject);
            } catch (Exception e) {
                Log.d(RazorPay.i, e.toString());
                RazorPay.ErrorOccurred(e.toString());
            }
        }

        public void onPaymentSuccess(String str) {
            try {
                RazorPay.OnPaymentSuccessful(str);
            } catch (Exception e) {
                Log.d(RazorPay.i, "Exception in onPaymentSuccess", e);
            }
            finish();
        }

        public void onPaymentError(int i, String str) {
            try {
                RazorPay.OnPaymentFail(i, str);
            } catch (Exception e) {
                Log.d(RazorPay.i, "Exception in onPaymentError", e);
            }
            finish();
        }
    }

    @SimpleProperty(description = "Set API KEY")
    @DesignerProperty(defaultValue = "", editorType = "string")
    @Deprecated
    public void ApiKey(String str) {
        h = str;
    }

    @SimpleProperty(description = "Name of the reciever")
    @Deprecated
    public void RecieverName(String str) {
        f1448a = str;
    }

    @SimpleProperty(description = "Description for the payment")
    @Deprecated
    public void Description(String str) {
        b = str;
    }

    @SimpleProperty(description = "Logo of the receiver")
    @Deprecated
    public void ReceiverLogo(String str) {
        c = str;
    }

    @SimpleProperty(description = "Description for the payment")
    @Deprecated
    public void Currency(String str) {
        d = str;
    }

    @SimpleProperty(description = "Amount for the payment")
    @Deprecated
    public void Amount(float f2) {
        a = f2 * 100.0f;
    }

    @SimpleProperty
    @Deprecated
    public void OrderId(String str) {
        e = str;
    }

    @SimpleProperty(description = "Prefilled email address")
    @Deprecated
    public void PrefillEmail(String str) {
        f = str;
    }

    @SimpleProperty(description = "Prefilled contact number")
    @Deprecated
    public void PrefillContact(String str) {
        g = str;
    }

    @SimpleEvent(description = "Raises on payment successfull")
    @Deprecated
    public static void OnPaymentSuccessful(String str) {
        EventDispatcher.dispatchEvent(f1447a, "PaymentSuccess", str);
    }

    @SimpleEvent(description = "Raises on payment fails")
    @Deprecated
    public static void OnPaymentFail(int i2, String str) {
        EventDispatcher.dispatchEvent(f1447a, "OnPaymentFail", Integer.valueOf(i2), str);
    }

    @SimpleFunction(description = "")
    @Deprecated
    public void StartPayment() {
        f1446a.startActivity(new Intent(f1446a, (Class<?>) RazorActivity.class));
    }

    @SimpleEvent
    @Deprecated
    public static void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(f1447a, "ErrorOccurred", str);
    }
}
