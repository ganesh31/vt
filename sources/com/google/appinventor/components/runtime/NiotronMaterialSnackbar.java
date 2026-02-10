package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.view.View;
import com.google.android.material.snackbar.Snackbar;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "A new component ", iconName = "images/niotronSnakbar.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMaterialSnackbar extends AndroidNonvisibleComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f1082a;

    /* renamed from: a, reason: collision with other field name */
    private View f1083a;

    /* renamed from: a, reason: collision with other field name */
    private Snackbar f1084a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private View f1085b;
    private int c;
    private int d;
    private int e;

    public NiotronMaterialSnackbar(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = -1;
        this.b = 0;
        this.c = 1;
        this.f1083a = null;
        this.f1082a = componentContainer.$context();
        this.f1085b = componentContainer.$form().findViewById(componentContainer.$form().FRAME_LAYOUT_ID_CONSTANT);
        BackgroundColor(-16777216);
        TextColor(-1);
        ActionTextColor(-1);
    }

    @SimpleFunction(description = "Shows the snackbar")
    public void Show(String str) {
        Snackbar snackbarMake = Snackbar.make(this.f1085b, str, this.b);
        this.f1084a = snackbarMake;
        snackbarMake.setBackgroundTint(this.a);
        this.f1084a.setTextColor(this.e);
        this.f1084a.setAnimationMode(this.c);
        View view = this.f1083a;
        if (view != null) {
            this.f1084a.setAnchorView(view);
        }
        this.f1084a.show();
    }

    @SimpleFunction(description = "Shows snackbar with icon")
    public void ShowWithAction(String str, final String str2) {
        Snackbar snackbarMake = Snackbar.make(this.f1085b, str, this.b);
        this.f1084a = snackbarMake;
        snackbarMake.setAction(str2, new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialSnackbar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NiotronMaterialSnackbar.this.ActionClick(str2);
            }
        });
        this.f1084a.setBackgroundTint(this.a);
        this.f1084a.setTextColor(this.e);
        this.f1084a.setAnimationMode(this.c);
        this.f1084a.setActionTextColor(this.d);
        this.f1084a.setTextColor(this.e);
        View view = this.f1083a;
        if (view != null) {
            this.f1084a.setAnchorView(view);
        }
        this.f1084a.show();
    }

    @SimpleFunction(description = "Returns if the snackbar is showing")
    public boolean IsShowing() {
        Snackbar snackbar = this.f1084a;
        if (snackbar != null) {
            return snackbar.isShown();
        }
        return false;
    }

    @SimpleFunction(description = "Dismisses the snackbar")
    public void Dismiss() {
        Snackbar snackbar = this.f1084a;
        if (snackbar != null) {
            snackbar.dismiss();
        }
    }

    @SimpleProperty(description = "Set action text color of the snackbar")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void ActionTextColor(int i) {
        this.d = i;
    }

    @SimpleProperty(description = "Returns the action text color")
    public int ActionTextColor() {
        return this.d;
    }

    @SimpleProperty(description = "Set action text color of the snackbar")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void TextColor(int i) {
        this.e = i;
    }

    @SimpleProperty(description = "Returns the text color")
    public int TextColor() {
        return this.e;
    }

    @SimpleProperty(description = "Set background color of the snackbar")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void BackgroundColor(int i) {
        this.a = i;
    }

    @SimpleProperty(description = "Returns the background color")
    public int BackgroundColor() {
        return this.a;
    }

    @SimpleProperty(description = "Set duration of the snackbar ")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = "Integer")
    public void Duration(int i) {
        this.b = i;
    }

    @SimpleProperty(description = "Returns the duration")
    public int Duration() {
        return this.b;
    }

    @SimpleProperty(description = "Set animation type 1 or 2")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = "Integer")
    public void AnimationMode(int i) {
        this.c = i;
    }

    @SimpleProperty(description = "Returns the animation mode")
    public int AnimationMode() {
        return this.c;
    }

    @SimpleProperty(description = "Set component so snackbar will be shown above it")
    public void AnchorView(AndroidViewComponent androidViewComponent) {
        this.f1083a = androidViewComponent.getView();
    }

    @SimpleEvent(description = "Action button is clicked")
    public void ActionClick(String str) {
        EventDispatcher.dispatchEvent(this, "ActionClick", str);
    }
}
