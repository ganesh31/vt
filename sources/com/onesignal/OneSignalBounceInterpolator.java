package com.onesignal;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
class OneSignalBounceInterpolator implements Interpolator {
    private double mAmplitude;
    private double mFrequency;

    OneSignalBounceInterpolator(double d, double d2) {
        this.mAmplitude = 1.0d;
        this.mFrequency = 10.0d;
        this.mAmplitude = d;
        this.mFrequency = d2;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        double d = -f;
        double d2 = this.mAmplitude;
        Double.isNaN(d);
        double dPow = Math.pow(2.718281828459045d, d / d2) * (-1.0d);
        double d3 = this.mFrequency;
        double d4 = f;
        Double.isNaN(d4);
        return (float) ((dPow * Math.cos(d3 * d4)) + 1.0d);
    }
}
