package com.google.appinventor.components.runtime;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.io.IOException;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "A new component ", iconName = "images/niotronFAB.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronFAB extends AndroidNonvisibleComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    ExtendedFloatingActionButton f960a;

    /* renamed from: a, reason: collision with other field name */
    ComponentContainer f961a;
    private int b;
    private int c;
    private int d;

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "0,0,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
    }

    public NiotronFAB(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.f961a = componentContainer;
        this.f960a = new ExtendedFloatingActionButton(componentContainer.$context());
        componentContainer.$form().setFAB(this.f960a);
        this.f960a.setIconTint(null);
        a();
        HeihMargin("16,16,16,16");
        Text("Text");
        Icon("");
        Extended(false);
    }

    @SimpleProperty(description = "Sets the text")
    @DesignerProperty(defaultValue = "Text", editorType = "string")
    public void Text(String str) {
        this.f961a.$form().getFAB().setText(str);
    }

    @SimpleProperty(description = "Sets the icon")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Icon(@Asset String str) {
        if (!str.isEmpty()) {
            try {
                this.f961a.$form().getFAB().setIcon(MediaUtil.getBitmapDrawable(this.form, str));
            } catch (IOException unused) {
                throw new YailRuntimeError("FAB", "Icon not found");
            }
        } else {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.setPadding(a(12), a(12), a(12), a(12));
            this.f961a.$form().getFAB().setIcon(shapeDrawable);
        }
    }

    @SimpleProperty(description = "Set extended")
    @DesignerProperty(editorType = "boolean")
    public void Extended(boolean z) {
        this.f961a.$form().getFAB().setExtended(z);
    }

    @SimpleProperty(description = "Set text color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.f961a.$form().getFAB().setTextColor(i);
    }

    @SimpleProperty(description = "Set icon color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void IconColor(int i) {
        if (i == 16777215) {
            this.f961a.$form().getFAB().setIconTint(null);
        } else {
            this.f961a.$form().getFAB().setIconTint(ColorStateList.valueOf(i));
        }
    }

    @SimpleProperty(description = "Set background color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_PINK, editorType = "color")
    public void BackgroundColor(int i) {
        this.f961a.$form().getFAB().setBackgroundColor(i);
    }

    @SimpleFunction(description = "Shrinks the FAB")
    public void Shrink() {
        this.f961a.$form().getFAB().shrink();
    }

    @SimpleFunction(description = "Shows the FAB")
    public void Extend() {
        this.f961a.$form().getFAB().extend();
    }

    @SimpleFunction(description = "Hides the FAB")
    public void Hide() {
        this.f961a.$form().getFAB().hide();
    }

    @SimpleFunction(description = "Shows the FAB")
    public void Show() {
        this.f961a.$form().getFAB().show();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "16,16,16,16", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihMargin(String str) {
        String[] strArrSplit = str.split(",");
        this.a = Integer.parseInt(strArrSplit[0]);
        this.c = Integer.parseInt(strArrSplit[1]);
        this.b = Integer.parseInt(strArrSplit[2]);
        this.d = Integer.parseInt(strArrSplit[3]);
        b();
    }

    @SimpleEvent(description = "Invokes when fab clicked")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent(description = "Invokes when fab long clicked")
    public void LongClick() {
        EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
    }

    private void a() {
        this.f961a.$form().getFAB().setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronFAB.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NiotronFAB.this.Click();
            }
        });
        this.f961a.$form().getFAB().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.appinventor.components.runtime.NiotronFAB.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                NiotronFAB.this.LongClick();
                return true;
            }
        });
    }

    private void b() {
        ExtendedFloatingActionButton fab = this.f961a.$form().getFAB();
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) fab.getLayoutParams();
        layoutParams.setMargins(a(this.a), a(this.b), a(this.c), a(this.d));
        fab.setLayoutParams(layoutParams);
    }

    private int a(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }
}
