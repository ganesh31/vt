package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum BillingProductType implements OptionList<Integer> {
    Product(0),
    Subscription(1);

    private static final Map<Integer, BillingProductType> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f16a;

    static {
        for (BillingProductType billingProductType : values()) {
            a.put(billingProductType.toUnderlyingValue(), billingProductType);
        }
    }

    BillingProductType(Integer num) {
        this.f16a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f16a;
    }

    public static BillingProductType fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
