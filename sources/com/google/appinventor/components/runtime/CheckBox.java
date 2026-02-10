package com.google.appinventor.components.runtime;

import android.R;
import android.content.res.ColorStateList;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Checkbox that raises an event when the user clicks on it. There are many properties affecting its appearance that can be set in the Designer or Blocks Editor.", version = 2)
@SimpleObject
/* loaded from: classes.dex */
public final class CheckBox extends ToggleBase<android.widget.CheckBox> {
    private int a;
    private int b;

    public CheckBox(ComponentContainer componentContainer) {
        super(componentContainer);
        this.a = -16744320;
        this.b = Component.COLOR_GRAY;
        this.view = new android.widget.CheckBox(componentContainer.$context());
        Checked(false);
        initToggle();
    }

    public CheckBox(ComponentContainer componentContainer, android.widget.CheckBox checkBox) {
        super(componentContainer);
        this.a = -16744320;
        this.b = Component.COLOR_GRAY;
        this.view = checkBox;
        ((android.widget.CheckBox) this.view).setOnFocusChangeListener(this);
        ((android.widget.CheckBox) this.view).setOnCheckedChangeListener(this);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "True if the box is checked, false otherwise.")
    public boolean Checked() {
        return ((android.widget.CheckBox) this.view).isChecked();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Checked(boolean z) {
        ((android.widget.CheckBox) this.view).setChecked(z);
        ((android.widget.CheckBox) this.view).invalidate();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "&HFF008080", editorType = "color")
    public void SelectedColor(int i) {
        this.a = i;
        ((android.widget.CheckBox) this.view).setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{this.a, this.b}));
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_GRAY, editorType = "color")
    public void UnselectedColor(int i) {
        this.b = i;
        ((android.widget.CheckBox) this.view).setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{this.a, this.b}));
    }
}
