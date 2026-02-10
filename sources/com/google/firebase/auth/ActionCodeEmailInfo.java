package com.google.firebase.auth;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public abstract class ActionCodeEmailInfo extends ActionCodeInfo {
    public abstract String getPreviousEmail();

    @Override // com.google.firebase.auth.ActionCodeInfo
    public String getEmail() {
        return super.getEmail();
    }
}
