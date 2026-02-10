package com.google.appinventor.components.runtime.util;

/* loaded from: classes.dex */
public final class BoundingBox {
    private double a;
    private double b;
    private double c;
    private double d;

    public BoundingBox(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public boolean intersectDestructively(BoundingBox boundingBox) {
        double dMax = Math.max(this.a, boundingBox.a);
        double dMin = Math.min(this.c, boundingBox.c);
        double dMax2 = Math.max(this.b, boundingBox.b);
        double dMin2 = Math.min(this.d, boundingBox.d);
        if (dMax > dMin || dMax2 > dMin2) {
            return false;
        }
        this.a = dMax;
        this.c = dMin;
        this.b = dMax2;
        this.d = dMin2;
        return true;
    }

    public double getLeft() {
        return this.a;
    }

    public double getTop() {
        return this.b;
    }

    public double getRight() {
        return this.c;
    }

    public double getBottom() {
        return this.d;
    }

    public String toString() {
        return "<BoundingBox (left = " + this.a + ", top = " + this.b + ", right = " + this.c + ", bottom = " + this.d + ">";
    }
}
