package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.anupkumarpanwar.scratchview.ScratchView;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.util.ArrayList;
import java.util.List;

@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A new component ", iconName = "images/niotronScratchView.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = "scratchview.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronScratchView extends AndroidViewComponent implements Component, ComponentContainer {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1218a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1219a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f1220a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1221a;

    /* renamed from: a, reason: collision with other field name */
    private ScratchView f1222a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1223a;

    /* renamed from: a, reason: collision with other field name */
    private List<Component> f1224a;

    public NiotronScratchView(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1224a = new ArrayList();
        this.f1219a = new Handler();
        this.f1220a = new FrameLayout(componentContainer.$context());
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(componentContainer.$context());
        this.f1221a = linearLayout;
        this.f1220a.addView(linearLayout, -1, -1);
        componentContainer.$add(this);
        this.f1218a = componentContainer.$context();
        this.a = componentContainer.$context();
        this.f1223a = componentContainer;
    }

    @SimpleFunction
    public void Create(@Asset String str, String str2) {
        try {
            ScratchView scratchView = new ScratchView(this.f1218a, MediaUtil.getBitmapDrawable(this.f1223a.$form(), str), this.f1220a.getWidth(), this.f1220a.getHeight(), str2);
            this.f1222a = scratchView;
            scratchView.setRevealListener(new ScratchView.IRevealListener() { // from class: com.google.appinventor.components.runtime.NiotronScratchView.1
                public void onRevealed(ScratchView scratchView2) {
                    NiotronScratchView.this.Revealed();
                }

                public void onRevealPercentChangedListener(ScratchView scratchView2, float f) {
                    NiotronScratchView.this.RevealPercentChange(f);
                }
            });
            this.f1220a.addView((View) this.f1222a, (ViewGroup.LayoutParams) new LinearLayout.LayoutParams(-1, -1));
        } catch (Exception unused) {
        }
    }

    @SimpleFunction
    public void Finish() {
        ((ViewGroup) this.f1222a.getParent()).removeView(this.f1222a);
    }

    @SimpleEvent
    public void Revealed() {
        EventDispatcher.dispatchEvent(this, "Revealed", new Object[0]);
    }

    @SimpleEvent
    public void RevealPercentChange(float f) {
        EventDispatcher.dispatchEvent(this, "RevealPercentChange", Float.valueOf(f));
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1220a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this.f1223a.$context();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this.f1223a.$form();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        this.f1221a.addView(androidViewComponent.getView(), -1, -1);
        this.f1224a.add(androidViewComponent);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(AndroidViewComponent androidViewComponent, int i) {
        setChildWidth(androidViewComponent, i, 0);
    }

    public void setChildWidth(final AndroidViewComponent androidViewComponent, final int i, final int i2) {
        int iWidth = this.f1223a.$form().Width();
        if (iWidth == 0 && i2 < 2) {
            this.f1219a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronScratchView.2
                @Override // java.lang.Runnable
                public void run() {
                    NiotronScratchView.this.setChildWidth(androidViewComponent, i, i2 + 1);
                }
            }, 100L);
        }
        if (i <= -1000) {
            i = (iWidth * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastWidth(i);
        View view = androidViewComponent.getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (i == -2) {
                layoutParams2.width = -1;
            } else if (i == -1) {
                layoutParams2.width = -2;
            } else {
                layoutParams2.width = a(view, i);
            }
            view.requestLayout();
            return;
        }
        Log.e("ViewUtil", "The view does not have linear layout parameters");
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildHeight(final AndroidViewComponent androidViewComponent, final int i) {
        int iHeight = this.f1223a.$form().Height();
        if (iHeight == 0) {
            this.f1219a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronScratchView.3
                @Override // java.lang.Runnable
                public void run() {
                    NiotronScratchView.this.setChildHeight(androidViewComponent, i);
                }
            }, 100L);
        }
        if (i <= -1000) {
            i = (iHeight * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastHeight(i);
        View view = androidViewComponent.getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (i == -2) {
                layoutParams2.height = -1;
                layoutParams2.weight = 0.0f;
            } else if (i == -1) {
                layoutParams2.height = -2;
                layoutParams2.weight = 0.0f;
            } else {
                layoutParams2.height = a(view, i);
                layoutParams2.weight = 0.0f;
            }
            view.requestLayout();
            return;
        }
        Log.e("ViewUtil", "The view does not have linear layout parameters");
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.f1224a;
    }

    private int a(View view, int i) {
        return (int) (view.getContext().getResources().getDisplayMetrics().density * i);
    }
}
