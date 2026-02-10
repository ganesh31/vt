package com.onesignal.language;

/* loaded from: classes2.dex */
public class LanguageProviderDevice implements LanguageProvider {
    private static final String CHINESE = "zh";
    private static final String HEBREW_CORRECTED = "he";
    private static final String HEBREW_INCORRECT = "iw";
    private static final String INDONESIAN_CORRECTED = "id";
    private static final String INDONESIAN_INCORRECT = "in";
    private static final String YIDDISH_CORRECTED = "yi";
    private static final String YIDDISH_INCORRECT = "ji";

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    @Override // com.onesignal.language.LanguageProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getLanguage() {
        /*
            r6 = this;
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getLanguage()
            int r1 = r0.hashCode()
            r2 = 3365(0xd25, float:4.715E-42)
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == r2) goto L3f
            r2 = 3374(0xd2e, float:4.728E-42)
            if (r1 == r2) goto L35
            r2 = 3391(0xd3f, float:4.752E-42)
            if (r1 == r2) goto L2b
            r2 = 3886(0xf2e, float:5.445E-42)
            if (r1 == r2) goto L20
            goto L49
        L20:
            java.lang.String r1 = "zh"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L49
            r1 = 3
            goto L4a
        L2b:
            java.lang.String r1 = "ji"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L49
            r1 = 2
            goto L4a
        L35:
            java.lang.String r1 = "iw"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L49
            r1 = 0
            goto L4a
        L3f:
            java.lang.String r1 = "in"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = -1
        L4a:
            if (r1 == 0) goto L77
            if (r1 == r5) goto L74
            if (r1 == r4) goto L70
            if (r1 == r3) goto L53
            return r0
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "-"
            r1.append(r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.getCountry()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        L70:
            java.lang.String r0 = "yi"
            return r0
        L74:
            java.lang.String r0 = "id"
            return r0
        L77:
            java.lang.String r0 = "he"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.language.LanguageProviderDevice.getLanguage():java.lang.String");
    }
}
