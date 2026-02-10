package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.MediaController;

/* loaded from: classes.dex */
public class CustomMediaController extends MediaController implements View.OnTouchListener {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private View f1856a;

    public CustomMediaController(Context context) {
        super(context);
        this.a = 3000;
    }

    @Override // android.widget.MediaController
    public void show(int i) {
        setVisibility(0);
        super.show(i);
    }

    @Override // android.widget.MediaController
    public void show() {
        setVisibility(0);
        super.show();
    }

    public boolean addTo(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this);
            viewGroup.addView(this, layoutParams);
            return true;
        }
        Log.e("CustomMediaController.addTo", "MediaController not available in fullscreen.");
        return false;
    }

    @Override // android.widget.MediaController
    public void setAnchorView(View view) {
        this.f1856a = view;
        view.setOnTouchListener(this);
        super.setAnchorView(view);
    }

    @Override // android.widget.MediaController
    public void hide() {
        super.hide();
        setVisibility(4);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view != this.f1856a) {
            return false;
        }
        show(this.a);
        return false;
    }
}
