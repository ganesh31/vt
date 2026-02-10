package com.google.appinventor.components.runtime.view;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.util.ViewUtil;
import org.osmdroid.views.MapView;

/* loaded from: classes.dex */
public class ZoomControlView extends LinearLayout {
    private float a;

    /* renamed from: a, reason: collision with other field name */
    private final Button f2049a;

    /* renamed from: a, reason: collision with other field name */
    private final MapView f2050a;
    private final Button b;

    public ZoomControlView(MapView mapView) {
        super(mapView.getContext());
        this.a = mapView.getContext().getResources().getDisplayMetrics().density;
        this.f2050a = mapView;
        setOrientation(1);
        this.f2049a = new Button(mapView.getContext());
        this.b = new Button(mapView.getContext());
        a(this.f2049a, "+");
        a(this.b, "−");
        this.f2049a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.view.ZoomControlView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ZoomControlView.this.f2050a.getController().zoomIn();
            }
        });
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.view.ZoomControlView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ZoomControlView.this.f2050a.getController().zoomOut();
            }
        });
        ViewUtil.setBackgroundDrawable(this.f2049a, a(this.a));
        ViewUtil.setBackgroundDrawable(this.b, b(this.a));
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_enabled}};
        int[] iArr2 = {Component.COLOR_LTGRAY, -16777216};
        this.f2049a.setTextColor(new ColorStateList(iArr, iArr2));
        this.b.setTextColor(new ColorStateList(iArr, iArr2));
        addView(this.f2049a);
        addView(this.b);
        float f = this.a;
        setPadding((int) (f * 12.0f), (int) (f * 12.0f), 0, 0);
        updateButtons();
    }

    public final void updateButtons() {
        this.f2049a.setEnabled(this.f2050a.canZoomIn());
        this.b.setEnabled(this.f2050a.canZoomOut());
    }

    private void a(Button button, String str) {
        button.setText(str);
        button.setTextSize(22.0f);
        button.setPadding(0, 0, 0, 0);
        button.setWidth((int) (this.a * 30.0f));
        button.setHeight((int) (this.a * 30.0f));
        button.setSingleLine();
        button.setGravity(17);
    }

    private static Drawable a(float f) {
        float f2 = (int) (f * 4.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
        shapeDrawable.getPaint().setColor(-1);
        return shapeDrawable;
    }

    private static Drawable b(float f) {
        float f2 = (int) (f * 4.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2}, null, null));
        shapeDrawable.getPaint().setColor(-1);
        return shapeDrawable;
    }
}
