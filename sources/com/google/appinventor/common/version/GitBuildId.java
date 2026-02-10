package com.google.appinventor.common.version;

/* loaded from: classes.dex */
public final class GitBuildId {
    public static final String ACRA_URI = "${acra.uri}";
    public static final String ANT_BUILD_DATE = "September 17 2023";
    public static final String GIT_BUILD_FINGERPRINT = "5a30009462dff32c449f321d9e3a7abc1484c047";
    public static final String GIT_BUILD_VERSION = "v185a-1620-g5a3000946";

    public static String getAcraUri() {
        return "";
    }

    public static String getDate() {
        return ANT_BUILD_DATE;
    }

    public static String getFingerprint() {
        return GIT_BUILD_FINGERPRINT;
    }

    public static String getVersion() {
        return GIT_BUILD_VERSION != "" ? GIT_BUILD_VERSION : "none";
    }

    private GitBuildId() {
    }
}
