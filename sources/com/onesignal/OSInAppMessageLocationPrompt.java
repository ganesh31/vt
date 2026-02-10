package com.onesignal;

import com.onesignal.OneSignal;

/* loaded from: classes2.dex */
class OSInAppMessageLocationPrompt extends OSInAppMessagePrompt {
    static final String LOCATION_PROMPT_KEY = "location";

    @Override // com.onesignal.OSInAppMessagePrompt
    String getPromptKey() {
        return "location";
    }

    OSInAppMessageLocationPrompt() {
    }

    @Override // com.onesignal.OSInAppMessagePrompt
    void handlePrompt(OneSignal.OSPromptActionCompletionCallback oSPromptActionCompletionCallback) {
        OneSignal.promptLocation(oSPromptActionCompletionCallback, true);
    }
}
