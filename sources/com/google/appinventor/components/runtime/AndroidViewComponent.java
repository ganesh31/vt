package com.google.appinventor.components.runtime;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.SimplePropertyCopier;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.util.ErrorMessages;

@SimpleObject
/* loaded from: classes.dex */
public abstract class AndroidViewComponent extends VisibleComponent {
    protected final ComponentContainer container;
    private int a = -3;
    private int b = -3;
    private int c = -3;
    private int d = -3;
    private int e = -1;
    private int f = -1;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;

    public abstract View getView();

    protected AndroidViewComponent(ComponentContainer componentContainer) {
        this.container = componentContainer;
    }

    public int dp(int i) {
        return (int) (i / Resources.getSystem().getDisplayMetrics().density);
    }

    public int px(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the %type% should be visible on the screen. Value is true if the %type% is showing and false if hidden.")
    public boolean Visible() {
        return getView().getVisibility() == 0;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "visibility")
    public void Visible(boolean z) {
        getView().setVisibility(z ? 0 : 8);
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public int Width() {
        return (int) (getView().getWidth() / this.container.$form().deviceDensity());
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Specifies the horizontal width of the %type%, measured in pixels.")
    public void Width(int i) {
        this.container.setChildWidth(this, i);
        this.c = i;
        if (i <= -1000) {
            this.container.$form().registerPercentLength(this, i, Form.PercentStorageRecord.Dim.WIDTH);
        } else {
            this.container.$form().unregisterPercentLength(this, Form.PercentStorageRecord.Dim.WIDTH);
        }
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Specifies the horizontal width of the %type% as a percentage of the width of the Screen.")
    public void WidthPercent(int i) {
        if (i < 0 || i > 100) {
            this.container.$form().dispatchErrorOccurredEvent(this, "WidthPercent", ErrorMessages.ERROR_BAD_PERCENT, Integer.valueOf(i));
        } else {
            Width((-i) - 1000);
        }
    }

    public void setLastWidth(int i) {
        this.a = i;
    }

    public int getSetWidth() {
        int i = this.a;
        return i == -3 ? Width() : i;
    }

    public void setLastHeight(int i) {
        this.b = i;
    }

    public int getSetHeight() {
        int i = this.b;
        return i == -3 ? Height() : i;
    }

    @SimplePropertyCopier
    public void CopyWidth(AndroidViewComponent androidViewComponent) {
        Width(androidViewComponent.c);
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public int Height() {
        return (int) (getView().getHeight() / this.container.$form().deviceDensity());
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Specifies the vertical height of the %type%, measured in pixels.")
    public void Height(int i) {
        this.container.setChildHeight(this, i);
        this.d = i;
        if (i <= -1000) {
            this.container.$form().registerPercentLength(this, i, Form.PercentStorageRecord.Dim.HEIGHT);
        } else {
            this.container.$form().unregisterPercentLength(this, Form.PercentStorageRecord.Dim.HEIGHT);
        }
    }

    @Override // com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Specifies the vertical height of the %type% as a percentage of the height of the Screen.")
    public void HeightPercent(int i) {
        if (i < 0 || i > 100) {
            this.container.$form().dispatchErrorOccurredEvent(this, "HeightPercent", ErrorMessages.ERROR_BAD_PERCENT, Integer.valueOf(i));
        } else {
            Height((-i) - 1000);
        }
    }

    @SimplePropertyCopier
    public void CopyHeight(AndroidViewComponent androidViewComponent) {
        Height(androidViewComponent.d);
    }

    @SimpleProperty(userVisible = false)
    public int Column() {
        return this.e;
    }

    @SimpleProperty(userVisible = false)
    public void Column(int i) {
        this.e = i;
    }

    @SimpleProperty(userVisible = false)
    public int Row() {
        return this.f;
    }

    @SimpleProperty(userVisible = false)
    public void Row(int i) {
        this.f = i;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void MarginTop(int i) {
        this.h = i;
        a();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void MarginRight(int i) {
        this.i = i;
        a();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void MarginLeft(int i) {
        this.g = i;
        a();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void MarginBottom(int i) {
        this.j = i;
        a();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void PaddingTop(int i) {
        this.l = i;
        b();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void PaddingRight(int i) {
        this.m = i;
        b();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void PaddingLeft(int i) {
        this.k = i;
        b();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    @Deprecated
    public void PaddingBottom(int i) {
        this.n = i;
        b();
    }

    @SimpleFunction(description = "Sets margin in the component")
    public void SetMargin(int i, int i2, int i3, int i4) {
        this.h = i;
        this.j = i2;
        this.i = i3;
        this.g = i4;
        a();
    }

    @SimpleFunction(description = "Sets padding in the component")
    public void SetPadding(int i, int i2, int i3, int i4) {
        this.l = i;
        this.n = i2;
        this.m = i3;
        this.k = i4;
        b();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "0,0,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihMargin(String str) {
        String[] strArrSplit = str.split(",");
        this.g = Integer.parseInt(strArrSplit[0]);
        this.i = Integer.parseInt(strArrSplit[1]);
        this.h = Integer.parseInt(strArrSplit[2]);
        this.j = Integer.parseInt(strArrSplit[3]);
        a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "0,0,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
        String[] strArrSplit = str.split(",");
        this.k = Integer.parseInt(strArrSplit[0]);
        this.m = Integer.parseInt(strArrSplit[1]);
        this.l = Integer.parseInt(strArrSplit[2]);
        this.n = Integer.parseInt(strArrSplit[3]);
        b();
    }

    private void a() {
        View view = getView();
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(px(this.g), px(this.h), px(this.i), px(this.j));
            view.setLayoutParams(layoutParams);
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.setMargins(px(this.g), px(this.h), px(this.i), px(this.j));
            view.setLayoutParams(layoutParams2);
        }
    }

    private void b() {
        getView().setPadding(px(this.k), px(this.l), px(this.m), px(this.n));
    }

    @Override // com.google.appinventor.components.runtime.Component
    public HandlesEventDispatching getDispatchDelegate() {
        return this.container.$form();
    }
}
