package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.QUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "New Material design buttom. Helps to create button with material design provided by google", iconName = "images/material_textbox.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMaterialButton extends AndroidViewComponent {
    private static final String d = "NiotronMaterialButton";
    private float a;

    /* renamed from: a, reason: collision with other field name */
    private int f1061a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1062a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1063a;

    /* renamed from: a, reason: collision with other field name */
    private MaterialButton f1064a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1065a;

    /* renamed from: a, reason: collision with other field name */
    private String f1066a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1067a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f1068a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    private int f1069b;

    /* renamed from: b, reason: collision with other field name */
    private String f1070b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1071b;
    private float c;

    /* renamed from: c, reason: collision with other field name */
    private int f1072c;

    /* renamed from: c, reason: collision with other field name */
    private String f1073c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1074c;

    /* renamed from: d, reason: collision with other field name */
    private float f1075d;

    /* renamed from: d, reason: collision with other field name */
    private int f1076d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1077d;
    private float e;

    /* renamed from: e, reason: collision with other field name */
    private int f1078e;

    /* renamed from: e, reason: collision with other field name */
    private String f1079e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f1080e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f1081f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;

    public NiotronMaterialButton(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1061a = -10354450;
        this.a = 14.0f;
        this.b = 5.0f;
        this.c = 5.0f;
        this.f1075d = 5.0f;
        this.e = 5.0f;
        this.f1066a = "";
        this.f1070b = "";
        this.f1073c = "";
        this.f1077d = true;
        this.f1081f = true;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.f1065a = componentContainer;
        this.f1062a = componentContainer.$context();
        this.f1071b = componentContainer.$form() instanceof ReplForm;
        this.f1063a = new android.widget.LinearLayout(this.f1062a);
        componentContainer.$add(this);
        Width(-1);
        Height(-1);
        HeihMargin("5,5,5,5");
    }

    @SimpleProperty(description = "Set to true if to create a material textbox with a outline background", userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "True", editorType = "boolean")
    public void Bordered(boolean z) {
        this.f1067a = z;
        if (!z) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f1065a.$context().getSystemService("layout_inflater");
            try {
                this.f1078e = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialbutton2").getInt(null);
            } catch (Exception unused) {
            }
            this.f1064a = (MaterialButton) layoutInflater.inflate(this.f1078e, (ViewGroup) null);
        } else {
            LayoutInflater layoutInflater2 = (LayoutInflater) this.f1065a.$context().getSystemService("layout_inflater");
            try {
                this.f1078e = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialbutton1").getInt(null);
            } catch (Exception unused2) {
            }
            this.f1064a = (MaterialButton) layoutInflater2.inflate(this.f1078e, (ViewGroup) null);
        }
        this.f1063a.removeAllViews();
        this.f1063a.addView(this.f1064a, new LinearLayout.LayoutParams(-1, -1));
        b();
        c();
    }

    @SimpleProperty(description = "Set text color of the button")
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_COLOR, editorType = "color")
    public void TextColor(int i) {
        this.f1061a = i;
        this.f1064a.setTextColor(i);
    }

    @SimpleProperty(description = "Returns the text color")
    public int TextColor() {
        return this.f1061a;
    }

    @SimpleProperty(description = "Sets the text")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Text(String str) {
        this.f1073c = str;
        this.f1064a.setText(str);
    }

    @SimpleProperty(description = "returns the text")
    public String Text() {
        return (String) this.f1064a.getText();
    }

    @SimpleProperty(description = "Sets the text size")
    @DesignerProperty(defaultValue = "14.0", editorType = "float")
    public void TextSize(float f) {
        this.a = f;
        this.f1064a.setTextSize(f);
    }

    @SimpleProperty(description = "Sets the text size")
    public float TextSize() {
        return this.a;
    }

    @SimpleProperty(description = "Corner radius")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void CornerRadius(int i) {
        int iPx = px(i);
        this.h = iPx;
        this.f1064a.setCornerRadius(iPx);
    }

    @SimpleProperty(description = "Sets the font typeface", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.f1074c = i == 5;
        this.f1076d = i;
        TextViewUtil.setFontTypeface(this.f1064a, i, this.f1077d, this.f1080e, this.f1065a.$form());
    }

    @SimpleProperty(description = "Sets the custom font typeface")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CustomFontTypeFace(String str) {
        Typeface typefaceCreateFromFile;
        if (str == null || str.isEmpty() || str == "") {
            return;
        }
        if (!str.contains("/")) {
            if (this.f1071b) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f1062a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f1062a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.f1064a, typefaceCreateFromFile, this.f1077d, this.f1080e, this.f1065a.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Whether the font for the text should be bold.  By default, it is not.", userVisible = false)
    public boolean FontBold() {
        return this.f1077d;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f1077d = z;
        TextViewUtil.setFontTypeface(this.f1064a, this.f1076d, z, this.f1080e, this.f1065a.$form());
    }

    @SimpleProperty(description = "Sets if enabled")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        this.f1081f = z;
        this.f1064a.setEnabled(z);
    }

    @SimpleProperty(description = "Returns if enabled")
    public boolean Enabled() {
        return this.f1081f;
    }

    @SimpleProperty(description = "Sets the icon")
    @DesignerProperty
    public void Icon(@Asset String str) {
        this.f1079e = str;
        if (str.equals("")) {
            return;
        }
        try {
            this.f1064a.setIcon(MediaUtil.getBitmapDrawable(this.f1065a.$form(), str));
        } catch (Exception unused) {
        }
    }

    @SimpleProperty
    public String Icon() {
        return this.f1079e;
    }

    @SimpleProperty(description = "Sets the icon tint", userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void IconTint(int i) {
        this.g = i;
        this.f1064a.setIconTint(ColorStateList.valueOf(i));
    }

    @SimpleProperty(description = "Returns the icon tint")
    public int IconTint() {
        return this.g;
    }

    @SimpleProperty(description = "Sets the background color", userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void BackgroundColor(int i) {
        this.f = i;
        MaterialButton materialButton = this.f1064a;
        if (materialButton != null) {
            materialButton.setBackgroundColor(i);
        }
    }

    @SimpleProperty(description = "Returns the background color")
    public int BackgroundColor() {
        return this.f;
    }

    @SimpleProperty(description = "Sets the ripple color", userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void RippleColor(int i) {
        MaterialButton materialButton = this.f1064a;
        if (materialButton != null) {
            materialButton.setRippleColor(ColorStateList.valueOf(i));
        }
    }

    @SimpleEvent(description = "Raises when button is clicked")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent(description = "Raises when button is long clicked")
    public void LongClick() {
        EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1063a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets the width")
    public void Width(int i) {
        if (i == -1) {
            i = -1;
        }
        super.Width(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets the height")
    public void Height(int i) {
        if (i == -1) {
            i = -1;
        }
        super.Height(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleFunction(description = "Sets padding to the component")
    public void SetPadding(int i, int i2, int i3, int i4) {
        this.j = i;
        this.l = i2;
        this.k = i3;
        this.i = i4;
        a();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets the padding", userVisible = false)
    @DesignerProperty(defaultValue = "16,16,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
        String[] strArrSplit = str.split(",");
        this.i = Integer.parseInt(strArrSplit[0]);
        this.k = Integer.parseInt(strArrSplit[1]);
        this.j = Integer.parseInt(strArrSplit[2]);
        this.l = Integer.parseInt(strArrSplit[3]);
        a();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets paddings", userVisible = false)
    @DesignerProperty(defaultValue = "5,5,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihMargin(String str) {
        super.HeihMargin(str);
    }

    private void a() {
        this.f1064a.setPadding(px(this.i), px(this.j), px(this.k), px(this.l));
    }

    private void b() {
        this.f1064a.setBackgroundColor(this.f);
        this.f1064a.setTextColor(this.f1061a);
    }

    private void c() {
        this.f1064a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialButton.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NiotronMaterialButton.this.Click();
            }
        });
        this.f1064a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialButton.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                NiotronMaterialButton.this.LongClick();
                return true;
            }
        });
    }
}
