package com.onesignal;

/* loaded from: classes2.dex */
class OSThrowable {
    OSThrowable() {
    }

    static class OSMainThreadException extends RuntimeException {
        public OSMainThreadException(String str) {
            super(str);
        }
    }
}
