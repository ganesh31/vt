package com.sumit1334.websocket.repack;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sumit1334.websocket.repack.z, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1114z implements InterfaceC1113y {
    C1114z() {
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1113y
    public final List a(String str) throws UnknownHostException {
        if (str != null) {
            return Arrays.asList(InetAddress.getAllByName(str));
        }
        throw new UnknownHostException("hostname == null");
    }
}
