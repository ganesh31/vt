package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
final class ck extends bW {
    private /* synthetic */ Socket a;

    ck(Socket socket) {
        this.a = socket;
    }

    @Override // com.sumit1334.websocket.repack.bW
    protected final IOException a(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.sumit1334.websocket.repack.bW
    protected final void a() throws IOException {
        Level level;
        StringBuilder sb;
        Logger logger;
        Exception exc;
        try {
            this.a.close();
        } catch (AssertionError e) {
            if (!ch.a(e)) {
                throw e;
            }
            Logger logger2 = ch.a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            exc = e;
            logger = logger2;
            sb.append(this.a);
            logger.log(level, sb.toString(), (Throwable) exc);
        } catch (Exception e2) {
            Logger logger3 = ch.a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            exc = e2;
            logger = logger3;
            sb.append(this.a);
            logger.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
