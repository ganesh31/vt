package com.google.appinventor.components.runtime;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import java.util.ArrayList;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "UPI (Unified Payment Interface) Payment Gateway. Use this to accept payment using UPI", iconName = "images/upi.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class UPI extends AndroidNonvisibleComponent implements ActivityResultListener {
    private static String e = "Niotron UPI";
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Intent f1710a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1711a;

    /* renamed from: a, reason: collision with other field name */
    private String f1712a;
    private String b;
    private String c;
    private String d;
    public String upiId;

    public UPI(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.upiId = "";
        this.f1711a = componentContainer;
    }

    public void startTransaction(String str) {
        this.f1710a = null;
        this.d = "";
        this.a = 0;
        Uri uriBuild = Uri.parse("upi://pay").buildUpon().appendQueryParameter("pa", this.upiId).appendQueryParameter("pn", this.b).appendQueryParameter("tn", this.c).appendQueryParameter("am", this.f1712a).appendQueryParameter("cu", "INR").build();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uriBuild);
        Intent intentCreateChooser = Intent.createChooser(intent, str);
        if (this.a == 0) {
            this.a = this.form.registerForActivityResult(this);
        }
        if (intentCreateChooser.resolveActivity(this.f1711a.$context().getPackageManager()) != null) {
            try {
                this.f1711a.$context().startActivityForResult(intentCreateChooser, this.a);
            } catch (ActivityNotFoundException e2) {
                Log.d(e, e2.toString());
                ActivityNotFound();
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i == this.a) {
            if (-1 != i2 && i2 != 11) {
                Log.d("UPI", "onActivityResult: Return data is null");
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add("nothing");
                a(arrayList);
                return;
            }
            if (intent != null) {
                String stringExtra = intent.getStringExtra("response");
                Log.d("UPI", "onActivityResult: " + stringExtra);
                ArrayList<String> arrayList2 = new ArrayList<>();
                arrayList2.add(stringExtra);
                a(arrayList2);
                return;
            }
            Log.d("UPI", "onActivityResult: Return data is null");
            ArrayList<String> arrayList3 = new ArrayList<>();
            arrayList3.add("nothing");
            a(arrayList3);
        }
    }

    private void a(ArrayList<String> arrayList) {
        String str = arrayList.get(0);
        Log.d(e, "upiValidation: " + str);
        if (str == null) {
            str = "discard";
        }
        String lowerCase = "";
        String str2 = "";
        String str3 = str2;
        for (String str4 : str.split("&")) {
            String[] strArrSplit = str4.split("=");
            if (strArrSplit.length < 2) {
                str2 = "Payment cancelled by user.";
            } else if (strArrSplit[0].toLowerCase().equals("Status".toLowerCase())) {
                lowerCase = strArrSplit[1].toLowerCase();
            } else if (strArrSplit[0].toLowerCase().equals("ApprovalRefNo".toLowerCase()) || strArrSplit[0].toLowerCase().equals("txnRef".toLowerCase())) {
                str3 = strArrSplit[1];
            }
        }
        if (lowerCase.equalsIgnoreCase("Success")) {
            TransactionSuccessful(this.f1712a);
            Log.d(e, "responseStr: " + str3);
            return;
        }
        if ("Payment cancelled by user.".equals(str2)) {
            TransactionCancelled();
        } else {
            TransactionFailed();
        }
    }

    @SimpleEvent(description = "Triggered when transaction successful")
    public void TransactionSuccessful(String str) {
        EventDispatcher.dispatchEvent(this, "PaymentSuccessful", str);
    }

    @SimpleEvent(description = "Triggered when Payment Fail")
    public void TransactionFailed() {
        EventDispatcher.dispatchEvent(this, "TransactionFailed", new Object[0]);
    }

    @SimpleEvent(description = "Triggered when Payment Cancel")
    public void TransactionCancelled() {
        EventDispatcher.dispatchEvent(this, "TransactionCancelled", new Object[0]);
    }

    @SimpleEvent(description = "Triggered when activity not found")
    public void ActivityNotFound() {
        EventDispatcher.dispatchEvent(this, "ActivityNotFound", new Object[0]);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void UpiId(String str) {
        this.upiId = str.trim();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ReceiverName(String str) {
        this.b = str;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Note(String str) {
        this.c = str;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Amount(String str) {
        this.f1712a = str;
    }

    @SimpleFunction(description = "Starts the payment")
    public void Pay(String str) {
        startTransaction(str);
    }
}
