package com.google.appinventor.components.common;

import androidx.recyclerview.widget.ItemTouchHelper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum MobPubBannerSize implements OptionList<Integer> {
    HeightFill(-1),
    Height_50(50),
    Height_90(90),
    Height_250(Integer.valueOf(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)),
    Height_280(280);

    private static final Map<Integer, MobPubBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f52a;

    static {
        for (MobPubBannerSize mobPubBannerSize : values()) {
            a.put(mobPubBannerSize.toUnderlyingValue(), mobPubBannerSize);
        }
    }

    MobPubBannerSize(Integer num) {
        this.f52a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f52a;
    }

    public static MobPubBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
