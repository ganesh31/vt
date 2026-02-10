package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum EndedStatus implements OptionList<Integer> {
    IncomingRejected(1),
    IncomingEnded(2),
    OutgoingEnded(3);

    private static final Map<Integer, EndedStatus> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f29a;

    static {
        for (EndedStatus endedStatus : values()) {
            a.put(endedStatus.toUnderlyingValue(), endedStatus);
        }
    }

    EndedStatus(int i) {
        this.f29a = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return Integer.valueOf(this.f29a);
    }

    public static EndedStatus fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
