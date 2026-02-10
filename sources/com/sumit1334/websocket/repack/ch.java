package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class ch {
    static final Logger a = Logger.getLogger(ch.class.getName());

    private ch() {
    }

    public static cq a(cq cqVar) {
        return new cl(cqVar);
    }

    public static cq a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        bW bWVarC = c(socket);
        OutputStream outputStream = socket.getOutputStream();
        if (outputStream != null) {
            return new bX(bWVarC, new ci(bWVarC, outputStream));
        }
        throw new IllegalArgumentException("out == null");
    }

    public static cr a(cr crVar) {
        return new cm(crVar);
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static cr b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        bW bWVarC = c(socket);
        InputStream inputStream = socket.getInputStream();
        if (inputStream != null) {
            return new bY(bWVarC, new cj(bWVarC, inputStream));
        }
        throw new IllegalArgumentException("in == null");
    }

    private static bW c(Socket socket) {
        return new ck(socket);
    }
}
