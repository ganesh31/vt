package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.MediaUtil;
import defpackage.C$r8$backportedMethods$utility$Objects$2$equals;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "New Material design buttom. Helps to create button with material design provided by google", iconName = "images/material_textbox.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMaterialToggleButton extends AndroidViewComponent {
    private static final String a = "NiotronMaterialButton";

    /* renamed from: a, reason: collision with other field name */
    private float f1134a;

    /* renamed from: a, reason: collision with other field name */
    private int f1135a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1136a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1137a;

    /* renamed from: a, reason: collision with other field name */
    private MaterialButtonToggleGroup f1138a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1139a;

    /* renamed from: a, reason: collision with other field name */
    private HashMap<String, Integer> f1140a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1141a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f1142a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1143b;
    private int c;
    private int d;
    private int e;

    public NiotronMaterialToggleButton(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1135a = -16777216;
        this.f1134a = 14.0f;
        this.f1143b = true;
        this.f1140a = new HashMap<>();
        this.f1139a = componentContainer;
        this.f1136a = componentContainer.$context();
        this.f1141a = componentContainer.$form() instanceof ReplForm;
        this.f1137a = new android.widget.LinearLayout(this.f1136a);
        MaterialButtonToggleGroup materialButtonToggleGroup = new MaterialButtonToggleGroup(this.f1136a);
        this.f1138a = materialButtonToggleGroup;
        this.f1137a.addView(materialButtonToggleGroup);
        componentContainer.$add(this);
        Width(-1);
        Height(-1);
        b();
        SingleSelection(false);
    }

    @SimpleFunction(description = "Set items in toggle button")
    public void AddItem(String str, @Asset String str2, String str3) throws IOException {
        LayoutInflater layoutInflater = (LayoutInflater) this.f1139a.$context().getSystemService("layout_inflater");
        try {
            this.b = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialbutton3").getInt(null);
        } catch (Exception unused) {
        }
        MaterialButton materialButton = (MaterialButton) layoutInflater.inflate(this.b, (ViewGroup) null);
        int iGenerateViewId = View.generateViewId();
        this.f1140a.put(str3, Integer.valueOf(iGenerateViewId));
        materialButton.setId(iGenerateViewId);
        materialButton.setText(str);
        materialButton.setTextColor(this.f1135a);
        materialButton.setTextSize(this.f1134a);
        materialButton.setCornerRadius(this.e);
        if (str2 != "") {
            materialButton.setIcon(MediaUtil.getBitmapDrawable(this.f1139a.$form(), str2));
        }
        materialButton.setIconTint(ColorStateList.valueOf(this.f1135a));
        this.f1138a.addView(materialButton, new LinearLayout.LayoutParams(-1, -1));
    }

    @SimpleProperty(description = "Set text color of the button")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.f1135a = i;
    }

    @SimpleProperty(description = "Returns the text color")
    public int TextColor() {
        return this.f1135a;
    }

    @SimpleProperty(description = "Sets the text size")
    @DesignerProperty(defaultValue = "14.0", editorType = "float")
    public void TextSize(float f) {
        this.f1134a = f;
    }

    @SimpleProperty(description = "")
    public float TextSize() {
        return this.f1134a;
    }

    @SimpleProperty(description = "Corner radius")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void CornerRadius(int i) {
        this.e = px(i);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        this.f1143b = z;
        this.f1138a.setEnabled(z);
    }

    @SimpleProperty
    public boolean Enabled() {
        return this.f1143b;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void IconTint(int i) {
        this.d = i;
    }

    @SimpleProperty
    public int IconTint() {
        return this.d;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void BackgroundColor(int i) {
        this.c = i;
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f1138a;
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.setBackgroundColor(i);
        }
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void SingleSelection(boolean z) {
        this.f1138a.setSingleSelection(z);
    }

    @SimpleProperty
    public int BackgroundColor() {
        return this.c;
    }

    @SimpleFunction(description = "It will check the button of the given id")
    public void CheckButton(String str) {
        this.f1138a.check(this.f1140a.get(str).intValue());
    }

    @SimpleFunction(description = "It will clear the selection")
    public void ClearSelection() {
        this.f1138a.clearChecked();
    }

    @SimpleFunction(description = "This will return the current checked button id")
    public String GetCheckedButtonId() {
        return getIdByValue(Integer.valueOf(this.f1138a.getCheckedButtonId()));
    }

    @SimpleEvent(description = "Raises when button is clicked")
    public void Click(String str, boolean z) {
        EventDispatcher.dispatchEvent(this, "Click", str, Boolean.valueOf(z));
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1137a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Width(int i) {
        if (i == -1) {
            i = -1;
        }
        super.Width(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Height(int i) {
        if (i == -1) {
            i = -1;
        }
        super.Height(i);
    }

    private void a() {
        this.f1138a.setBackgroundColor(this.c);
    }

    private void b() {
        this.f1138a.addOnButtonCheckedListener(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialToggleButton.1
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            public void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
                NiotronMaterialToggleButton niotronMaterialToggleButton = NiotronMaterialToggleButton.this;
                niotronMaterialToggleButton.Click(niotronMaterialToggleButton.getIdByValue(Integer.valueOf(i)), z);
            }
        });
    }

    public String getIdByValue(Integer num) {
        for (Map.Entry<String, Integer> entry : this.f1140a.entrySet()) {
            if (C$r8$backportedMethods$utility$Objects$2$equals.equals(num, entry.getValue())) {
                return entry.getKey();
            }
        }
        return "";
    }
}
