package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Api;

/* compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* loaded from: classes2.dex */
public final class Common {
    public static final Api<Api.ApiOptions.NoOptions> API;
    public static final Api.ClientKey<zah> CLIENT_KEY = new Api.ClientKey<>();
    public static final zae zaa;
    private static final Api.AbstractClientBuilder zab;

    static {
        zab zabVar = new zab();
        zab = zabVar;
        API = new Api<>("Common.API", zabVar, CLIENT_KEY);
        zaa = new zae();
    }
}
