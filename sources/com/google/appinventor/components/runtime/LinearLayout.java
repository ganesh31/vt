package com.google.appinventor.components.runtime;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.appinventor.components.annotations.SimpleObject;

@SimpleObject
/* loaded from: classes.dex */
public final class LinearLayout implements Layout {
    private final android.widget.LinearLayout a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f659a;

    LinearLayout(Context context, int i) {
        this(context, i, null, null);
    }

    LinearLayout(Context context, int i, final Integer num, final Integer num2) {
        this.f659a = false;
        if ((num == null && num2 != null) || (num != null && num2 == null)) {
            throw new IllegalArgumentException("LinearLayout - preferredEmptyWidth and preferredEmptyHeight must be either both null or both not null");
        }
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context) { // from class: com.google.appinventor.components.runtime.LinearLayout.1
            @Override // android.widget.LinearLayout, android.view.View
            protected void onMeasure(int i2, int i3) {
                if (num == null || num2 == null) {
                    super.onMeasure(i2, i3);
                } else if (getChildCount() != 0) {
                    super.onMeasure(i2, i3);
                } else {
                    setMeasuredDimension(a(i2, num.intValue()), a(i3, num2.intValue()));
                }
            }

            private int a(int i2, int i3) {
                int mode = View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i2);
                return mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
            }

            @Override // android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                return LinearLayout.this.f659a;
            }
        };
        this.a = linearLayout;
        linearLayout.setOrientation(i != 1 ? 1 : 0);
    }

    @Override // com.google.appinventor.components.runtime.Layout
    public ViewGroup getLayoutManager() {
        return this.a;
    }

    public void setFullClickable(boolean z) {
        this.f659a = z;
    }

    @Override // com.google.appinventor.components.runtime.Layout
    public void add(AndroidViewComponent androidViewComponent) {
        this.a.addView(androidViewComponent.getView(), new LinearLayout.LayoutParams(-2, -2, 0.0f));
    }

    public void setHorizontalGravity(int i) {
        this.a.setHorizontalGravity(i);
    }

    public void setVerticalGravity(int i) {
        this.a.setVerticalGravity(i);
    }

    public void setBaselineAligned(boolean z) {
        this.a.setBaselineAligned(z);
    }
}
