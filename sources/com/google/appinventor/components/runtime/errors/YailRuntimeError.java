package com.google.appinventor.components.runtime.errors;

/* loaded from: classes.dex */
public class YailRuntimeError extends RuntimeError {
    private String a;

    public YailRuntimeError(String str, String str2) {
        super(str);
        this.a = str2;
    }

    public String getErrorType() {
        return this.a;
    }
}
