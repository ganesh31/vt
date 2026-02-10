package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
public enum aJ {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);

    public final int g;

    aJ(int i) {
        this.g = i;
    }

    public static aJ a(int i) {
        for (aJ aJVar : (aJ[]) values().clone()) {
            if (aJVar.g == i) {
                return aJVar;
            }
        }
        return null;
    }
}
