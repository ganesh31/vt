package com.google.appinventor.components.runtime;

import android.graphics.Paint;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.PaintUtil;

@DesignerComponent(category = ComponentCategory.ANIMATION, description = "<p>A round 'sprite' that can be placed on a <code>Canvas</code>, where it can react to touches and drags, interact with other sprites (<code>ImageSprite</code>s and other <code>Ball</code>s) and the edge of the Canvas, and move according to its property values.</p><p>For example, to have a <code>Ball</code> move 4 pixels toward the top of a <code>Canvas</code> every 500 milliseconds (half second), you would set the <code>Speed</code> property to 4 [pixels], the <code>Interval</code> property to 500 [milliseconds], the <code>Heading</code> property to 90 [degrees], and the <code>Enabled</code> property to <code>True</code>.</p><p>The difference between a <code>Ball</code> and an <code>ImageSprite</code> is that the latter can get its appearance from an image file, while a <code>Ball</code>'s appearance can be changed only by varying its <code>PaintColor</code> and <code>Radius</code> properties.</p>", version = 8)
@SimpleObject
/* loaded from: classes.dex */
public final class Ball extends Sprite {
    static final int a = 5;

    /* renamed from: a, reason: collision with other field name */
    private Paint f178a;
    private int b;
    private int c;

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public void Height(int i) {
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public void HeightPercent(int i) {
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public void Width(int i) {
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public void WidthPercent(int i) {
    }

    public Ball(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f178a = new Paint();
        PaintColor(-16777216);
        Radius(5);
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    protected void onDraw(android.graphics.Canvas canvas) {
        if (this.visible) {
            double d = this.xLeft;
            double dDeviceDensity = this.form.deviceDensity();
            Double.isNaN(dDeviceDensity);
            double d2 = this.yTop;
            double dDeviceDensity2 = this.form.deviceDensity();
            Double.isNaN(dDeviceDensity2);
            float fDeviceDensity = this.b * this.form.deviceDensity();
            canvas.drawCircle(((float) (d * dDeviceDensity)) + fDeviceDensity, ((float) (d2 * dDeviceDensity2)) + fDeviceDensity, fDeviceDensity, this.f178a);
        }
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public int Height() {
        return this.b * 2;
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    public int Width() {
        return this.b * 2;
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    public boolean containsPoint(double d, double d2) {
        double d3 = ((d - this.xCenter) * (d - this.xCenter)) + ((d2 - this.yCenter) * (d2 - this.yCenter));
        int i = this.b;
        return d3 <= ((double) (i * i));
    }

    @SimpleProperty(description = "The distance from the edge of the Ball to its center.")
    @DesignerProperty(defaultValue = "5", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void Radius(int i) {
        int i2 = i - this.b;
        if (this.originAtCenter) {
            double d = this.xLeft;
            double d2 = i2;
            Double.isNaN(d2);
            this.xLeft = d - d2;
            double d3 = this.yTop;
            Double.isNaN(d2);
            this.yTop = d3 - d2;
        }
        this.b = i;
        registerChange();
    }

    @SimpleProperty
    public int Radius() {
        return this.b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The color of the Ball.")
    public int PaintColor() {
        return this.c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void PaintColor(int i) {
        this.c = i;
        if (i != 0) {
            PaintUtil.changePaint(this.f178a, i);
        } else {
            PaintUtil.changePaint(this.f178a, -16777216);
        }
        registerChange();
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    @SimpleProperty(description = "Whether the x- and y-coordinates should represent the center of the Ball (true) or its left and top edges (false).", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void OriginAtCenter(boolean z) {
        super.OriginAtCenter(z);
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    @SimpleProperty(description = "The horizontal coordinate of the Ball, increasing as the Ball moves right. If the property OriginAtCenter is true, the coordinate is for the center of the Ball; otherwise, it is for the leftmost point of the Ball.")
    public double X() {
        return super.X();
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    @SimpleProperty(description = "The vertical coordinate of the Ball, increasing as the Ball moves down. If the property OriginAtCenter is true, the coordinate is for the center of the Ball; otherwise, it is for the uppermost point of the Ball.")
    public double Y() {
        return super.Y();
    }

    @Override // com.google.appinventor.components.runtime.Sprite
    @SimpleFunction(description = "Sets the x and y coordinates of the Ball. If CenterAtOrigin is true, the center of the Ball will be placed here. Otherwise, the top left edge of the Ball will be placed at the specified coordinates.")
    public void MoveTo(double d, double d2) {
        super.MoveTo(d, d2);
    }
}
