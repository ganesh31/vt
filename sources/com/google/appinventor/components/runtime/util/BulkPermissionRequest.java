package com.google.appinventor.components.runtime.util;

import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.Form;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BulkPermissionRequest {
    private Component a;

    /* renamed from: a, reason: collision with other field name */
    private String f1835a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f1836a;

    public abstract void onGranted();

    protected BulkPermissionRequest(Component component, String str, String... strArr) {
        this.a = component;
        this.f1835a = str;
        this.f1836a = strArr;
    }

    public void onDenied(String[] strArr) {
        Form form = (Form) this.a.getDispatchDelegate();
        for (String str : strArr) {
            form.dispatchPermissionDeniedEvent(this.a, this.f1835a, str);
        }
    }

    public final List<String> getPermissions() {
        ArrayList arrayList = new ArrayList(this.f1836a.length);
        Collections.addAll(arrayList, this.f1836a);
        return arrayList;
    }
}
