package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.appinventor.components.runtime.util.HoneycombUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;

/* loaded from: classes.dex */
public class ScaledFrameLayout extends ViewGroup {
    private static final int a = 1;

    /* renamed from: a, reason: collision with other field name */
    private float f1471a;

    /* renamed from: a, reason: collision with other field name */
    private final Rect f1472a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private final Rect f1473b;
    private int c;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ScaledFrameLayout(Context context) {
        super(context);
        this.f1472a = new Rect();
        this.f1473b = new Rect();
        this.f1471a = 1.0f;
    }

    public ScaledFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaledFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1472a = new Rect();
        this.f1473b = new Rect();
        this.f1471a = 1.0f;
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        canvas.save();
        float f = this.f1471a;
        canvas.scale(f, f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        float f = iArr[0];
        float f2 = this.f1471a;
        int[] iArr2 = {(int) (f * f2), (int) (iArr[1] * f2)};
        Rect rect2 = new Rect((int) (rect.left * this.f1471a), (int) (rect.top * this.f1471a), (int) (rect.right * this.f1471a), (int) (rect.bottom * this.f1471a));
        invalidate(rect2);
        return super.invalidateChildInParent(iArr2, rect2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.setLocation(motionEvent.getX() * (1.0f / this.f1471a), motionEvent.getY() * (1.0f / this.f1471a));
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public void setScale(float f) {
        this.f1471a = f;
        a(getWidth(), getHeight());
    }

    private void a(int i, int i2) {
        float f = this.f1471a;
        setPadding(0, 0, (int) ((i * (f - 1.0f)) / f), (int) ((i2 * (f - 1.0f)) / f));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        a(i, i2);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        this.b = 0;
        this.c = 0;
        int iMax = 0;
        int iCombineMeasuredStates = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                this.b += Math.max(0, childAt.getMeasuredWidth());
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (SdkLevel.getLevel() >= 11) {
                    iCombineMeasuredStates = HoneycombUtil.combineMeasuredStates(this, iCombineMeasuredStates, HoneycombUtil.getMeasuredState(childAt));
                }
            }
        }
        int i4 = 0 + this.b + this.c;
        int iMax2 = Math.max(iMax, getSuggestedMinimumHeight());
        int iMax3 = Math.max(i4, getSuggestedMinimumWidth());
        if (SdkLevel.getLevel() >= 11) {
            setMeasuredDimension(HoneycombUtil.resolveSizeAndState(this, iMax3, i, iCombineMeasuredStates), HoneycombUtil.resolveSizeAndState(this, iMax2, i2, iCombineMeasuredStates << 16));
        } else {
            setMeasuredDimension(resolveSize(iMax3, i), resolveSize(iMax2, i2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                this.f1472a.left = paddingLeft;
                this.f1472a.right = paddingLeft;
                paddingLeft = this.f1472a.right;
                this.f1472a.top = paddingTop;
                this.f1472a.bottom = paddingBottom;
                Gravity.apply(51, measuredWidth, measuredHeight, this.f1472a, this.f1473b);
                childAt.layout(this.f1473b.left, this.f1473b.top, this.f1473b.right, this.f1473b.bottom);
            }
        }
    }
}
