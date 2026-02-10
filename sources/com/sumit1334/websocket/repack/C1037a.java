package com.sumit1334.websocket.repack;

import android.util.Log;
import com.sumit1334.websocket.WebSocketConnector;

/* renamed from: com.sumit1334.websocket.repack.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1037a extends Y {
    final /* synthetic */ WebSocketConnector a;

    public C1037a(WebSocketConnector webSocketConnector) {
        this.a = webSocketConnector;
    }

    @Override // com.sumit1334.websocket.repack.Y
    public final void a(G g, String str) {
        this.a.d = false;
        Log.i("WebSocket Connector", "Closing the socket connection due to ".concat(String.valueOf(str)));
        g.b(null);
        this.a.a.runOnUiThread(new RunnableC1092d(this, str));
    }

    @Override // com.sumit1334.websocket.repack.Y
    public final void a(S s) {
        this.a.d = true;
        Log.i("WebSocket Connector", "Websocket connection has made or connected");
        this.a.a.runOnUiThread(new RunnableC1064b(this, s));
    }

    @Override // com.sumit1334.websocket.repack.Y
    public final void a(String str) {
        this.a.d = true;
        this.a.a.runOnUiThread(new RunnableC1091c(this, str));
    }

    @Override // com.sumit1334.websocket.repack.Y
    public final void a(Throwable th) {
        this.a.d = false;
        Log.e("WebSocket Connector", "Failed to connect due to " + th.getMessage());
        this.a.a.runOnUiThread(new RunnableC1093e(this, th));
    }
}
