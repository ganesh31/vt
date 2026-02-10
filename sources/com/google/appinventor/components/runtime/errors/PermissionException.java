package com.google.appinventor.components.runtime.errors;

/* loaded from: classes.dex */
public class PermissionException extends RuntimeException {
    private final String a;

    public PermissionException(String str) {
        this.a = str;
    }

    public String getPermissionNeeded() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Unable to complete the operation because the user denied permission: " + this.a;
    }
}
