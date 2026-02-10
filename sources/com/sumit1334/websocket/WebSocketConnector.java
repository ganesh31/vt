package com.sumit1334.websocket;

import android.app.Activity;
import android.util.Log;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.OnDestroyListener;
import com.sumit1334.websocket.repack.G;
import com.sumit1334.websocket.repack.I;

/* loaded from: classes2.dex */
public class WebSocketConnector extends AndroidNonvisibleComponent implements Component, OnDestroyListener {
    private final Activity a;
    private final I b;
    private G c;
    private boolean d;

    public WebSocketConnector(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = componentContainer.$context();
        componentContainer.$form().registerForOnDestroy(this);
        this.b = new I();
        this.d = false;
        Log.i("WebSocket Connector", "WebSocket: Extension Initialized");
    }

    private void a() {
        G g = this.c;
        if (g != null) {
            g.b("Disconnected by the user");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b A[Catch: Exception -> 0x0134, TryCatch #0 {Exception -> 0x0134, blocks: (B:5:0x000e, B:7:0x0015, B:9:0x0023, B:10:0x0032, B:14:0x0055, B:16:0x005b, B:18:0x0088, B:20:0x0090, B:22:0x0097, B:24:0x009f, B:25:0x00a4, B:27:0x00f2, B:28:0x00f9, B:29:0x00fa, B:30:0x0109, B:31:0x010a, B:32:0x0119, B:33:0x011a, B:34:0x012a, B:11:0x0037, B:13:0x0045, B:35:0x012b, B:36:0x0133), top: B:40:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011a A[Catch: Exception -> 0x0134, TryCatch #0 {Exception -> 0x0134, blocks: (B:5:0x000e, B:7:0x0015, B:9:0x0023, B:10:0x0032, B:14:0x0055, B:16:0x005b, B:18:0x0088, B:20:0x0090, B:22:0x0097, B:24:0x009f, B:25:0x00a4, B:27:0x00f2, B:28:0x00f9, B:29:0x00fa, B:30:0x0109, B:31:0x010a, B:32:0x0119, B:33:0x011a, B:34:0x012a, B:11:0x0037, B:13:0x0045, B:35:0x012b, B:36:0x0133), top: B:40:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Connect(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.WebSocketConnector.Connect(java.lang.String):void");
    }

    public void Connected(String str) {
        EventDispatcher.dispatchEvent(this, "Connected", str);
    }

    public void Disconnect() {
        if (this.c != null) {
            a();
        } else {
            ErrorOccurred("WebSocket is not connected yet");
        }
    }

    public void Disconnected(String str) {
        EventDispatcher.dispatchEvent(this, "Disconnected", str);
    }

    public void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccurred", str);
    }

    public boolean IsConnected() {
        return this.d;
    }

    public void MessageReceived(String str) {
        EventDispatcher.dispatchEvent(this, "MessageReceived", str);
    }

    public void SendMessage(String str) {
        G g = this.c;
        if (g != null) {
            g.a(str);
        } else {
            ErrorOccurred("WebSocket is not connected yet");
        }
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        this.d = false;
        a();
    }
}
