package com.daimajia.easing.sine;

import com.daimajia.easing.BaseEasingMethod;

/* loaded from: classes.dex */
public class SineEaseInOut extends BaseEasingMethod {
    public SineEaseInOut(float f) {
        super(f);
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float f, float f2, float f3, float f4) {
        double d = f;
        Double.isNaN(d);
        double d2 = f4;
        Double.isNaN(d2);
        return Float.valueOf((((-f3) / 2.0f) * (((float) Math.cos((d * 3.141592653589793d) / d2)) - 1.0f)) + f2);
    }
}
