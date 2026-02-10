package com.google.appinventor.components.runtime;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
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

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "New Material design textbox. Helps to create textbox with matial design provided by google", iconName = "images/material_textbox.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMaterialSpinner extends AndroidViewComponent {
    private static final String e = "NiotronMaterialTextBox";
    private float a;

    /* renamed from: a, reason: collision with other field name */
    int f1087a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1088a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1089a;

    /* renamed from: a, reason: collision with other field name */
    private AppCompatAutoCompleteTextView f1090a;

    /* renamed from: a, reason: collision with other field name */
    private TextInputLayout f1091a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1092a;

    /* renamed from: a, reason: collision with other field name */
    private String f1093a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1094a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f1095a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    int f1096b;

    /* renamed from: b, reason: collision with other field name */
    private String f1097b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1098b;
    private float c;

    /* renamed from: c, reason: collision with other field name */
    private int f1099c;

    /* renamed from: c, reason: collision with other field name */
    private String f1100c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1101c;
    private float d;

    /* renamed from: d, reason: collision with other field name */
    private int f1102d;

    /* renamed from: d, reason: collision with other field name */
    private String f1103d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1104d;

    /* renamed from: e, reason: collision with other field name */
    private float f1105e;

    /* renamed from: e, reason: collision with other field name */
    private int f1106e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f1107e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private String f1108f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f1109f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;

    public NiotronMaterialSpinner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1093a = "Hint";
        this.f1099c = -16777216;
        this.a = 14.0f;
        this.b = 5.0f;
        this.c = 5.0f;
        this.d = 5.0f;
        this.f1105e = 5.0f;
        this.f1097b = "";
        this.f1100c = "";
        this.f1103d = "";
        this.f1109f = true;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.f1087a = -10354450;
        this.f1096b = -6381922;
        this.f1092a = componentContainer;
        this.f1088a = componentContainer.$context();
        this.f1098b = componentContainer.$form() instanceof ReplForm;
        this.f1089a = new android.widget.LinearLayout(this.f1088a);
        componentContainer.$add(this);
        Width(-1);
        Height(-1);
        HeihMargin("5,5,5,5");
    }

    @SimpleProperty(description = "Set to true if to create a material textbox with a outline background", userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "False", editorType = "boolean")
    public void Bordered(boolean z) {
        this.f1094a = z;
        if (!z) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f1092a.$context().getSystemService("layout_inflater");
            try {
                this.f = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialspinner2").getInt(null);
            } catch (Exception unused) {
            }
            TextInputLayout textInputLayout = (TextInputLayout) layoutInflater.inflate(this.f, (ViewGroup) null);
            this.f1091a = textInputLayout;
            this.f1090a = (AppCompatAutoCompleteTextView) textInputLayout.findViewWithTag("spinner");
        } else {
            LayoutInflater layoutInflater2 = (LayoutInflater) this.f1092a.$context().getSystemService("layout_inflater");
            try {
                this.f = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialspinner1").getInt(null);
            } catch (Exception unused2) {
            }
            TextInputLayout textInputLayout2 = (TextInputLayout) layoutInflater2.inflate(this.f, (ViewGroup) null);
            this.f1091a = textInputLayout2;
            this.f1090a = (AppCompatAutoCompleteTextView) textInputLayout2.findViewWithTag("spinner");
        }
        this.f1090a.setKeyListener(null);
        this.f1091a.setBoxCornerRadii(this.b, this.c, this.d, this.f1105e);
        this.f1091a.setStartIconTintList(ColorStateList.valueOf(this.g));
        this.f1091a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1087a, this.f1096b}));
        this.f1089a.removeAllViews();
        this.f1089a.addView(this.f1091a, new LinearLayout.LayoutParams(-1, -1));
        c();
        d();
    }

    @SimpleProperty(description = "Focused border color")
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_COLOR, editorType = "color")
    public void FocusedBorderColor(int i) {
        this.f1087a = i;
        this.f1091a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1087a, this.f1096b}));
    }

    @SimpleProperty(description = "Returns focused border color")
    public int FocusedBorderColor() {
        return this.f1087a;
    }

    @SimpleProperty(description = "Secondary border color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void SecondaryBorderColor(int i) {
        this.f1096b = i;
        this.f1091a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1087a, this.f1096b}));
    }

    @SimpleProperty(description = "Secondary border color")
    public int SecondaryBorderColor() {
        return this.f1096b;
    }

    @SimpleProperty(description = "Set hint for material spinner")
    @DesignerProperty(defaultValue = "Hint", editorType = "string")
    public void Hint(String str) {
        this.f1093a = str;
        this.f1091a.setHint(str);
    }

    @SimpleProperty(description = "Returns the hint")
    public String Hint() {
        return this.f1090a.getHint().toString();
    }

    @SimpleProperty(description = "Set text color of the spinner")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.f1099c = i;
        this.f1090a.setTextColor(i);
    }

    @SimpleProperty(description = "Returns the text color")
    public int TextColor() {
        return this.f1099c;
    }

    @SimpleProperty(description = "Sets the text")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Text(String str) {
        this.f1103d = str;
        this.f1090a.setText(str);
    }

    @SimpleProperty(description = "returns the text")
    public String Text() {
        return this.f1090a.getText().toString();
    }

    @SimpleProperty(description = "Sets the text size")
    @DesignerProperty(defaultValue = "14.0", editorType = "float")
    public void TextSize(float f) {
        this.a = f;
        this.f1090a.setTextSize(f);
    }

    @SimpleProperty(description = "Returns the text size")
    public float TextSize() {
        return this.a;
    }

    @SimpleProperty(description = "Top right radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusTopRight(int i) {
        float fPx = px(i);
        this.c = fPx;
        this.f1091a.setBoxCornerRadii(this.b, fPx, this.d, this.f1105e);
    }

    @SimpleProperty(description = "Top left radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusTopLeft(int i) {
        float fPx = px(i);
        this.b = fPx;
        this.f1091a.setBoxCornerRadii(fPx, this.c, this.d, this.f1105e);
    }

    @SimpleProperty(description = "Bottom right radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusBottomRight(int i) {
        float fPx = px(i);
        this.f1105e = fPx;
        this.f1091a.setBoxCornerRadii(this.b, this.c, this.d, fPx);
    }

    @SimpleProperty(description = "Bottom left radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusBottomLeft(int i) {
        float fPx = px(i);
        this.d = fPx;
        this.f1091a.setBoxCornerRadii(this.b, this.c, fPx, this.f1105e);
    }

    @SimpleProperty(description = "Sets font typeface", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.f1101c = i == 5;
        this.f1106e = i;
        TextViewUtil.setFontTypeface(this.f1090a, i, this.f1104d, this.f1107e, this.f1092a.$form());
    }

    @SimpleProperty(description = "Sets custom font typeface")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CustomFontTypeFace(String str) {
        Typeface typefaceCreateFromFile;
        if (str == null || str.isEmpty() || str == "") {
            return;
        }
        if (!str.contains("/")) {
            if (this.f1098b) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f1088a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f1088a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.f1090a, typefaceCreateFromFile, this.f1104d, this.f1107e, this.f1092a.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Whether the font for the text should be bold.  By default, it is not.", userVisible = false)
    public boolean FontBold() {
        return this.f1104d;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f1104d = z;
        TextViewUtil.setFontTypeface(this.f1090a, this.f1106e, z, this.f1107e, this.f1092a.$form());
    }

    @SimpleProperty(description = "Set enabled")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        this.f1109f = z;
        this.f1091a.setEnabled(z);
    }

    @SimpleProperty(description = "Get enabled")
    public boolean Enabled() {
        return this.f1109f;
    }

    @SimpleProperty(description = "Set start icon")
    @DesignerProperty
    public void StartIcon(String str) {
        this.f1108f = str;
        if (str.equals("")) {
            return;
        }
        try {
            this.f1091a.setStartIconDrawable(MediaUtil.getBitmapDrawable(this.f1092a.$form(), str));
        } catch (Exception unused) {
        }
    }

    @SimpleProperty(description = "Returns start icon")
    public String StartIcon() {
        return this.f1108f;
    }

    @SimpleProperty(description = "Set start icon tint", userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void StartIconTint(int i) {
        this.g = i;
        this.f1091a.setStartIconTintList(ColorStateList.valueOf(i));
    }

    @SimpleProperty(description = "Gets start icon tint")
    public int StartIconTint() {
        return this.g;
    }

    @SimpleEvent(description = "Raises when focus changes")
    public void OnFocusChange(boolean z) {
        EventDispatcher.dispatchEvent(this, "OnFocusChange", Boolean.valueOf(z));
    }

    @SimpleEvent(description = "Raises when item is selected")
    public void ItemClick(int i) {
        EventDispatcher.dispatchEvent(this, "ItemClick", Integer.valueOf(i));
    }

    @SimpleProperty(description = "Set icon from string")
    @DesignerProperty
    public void ItemsFromString(String str) {
        this.f1090a.setAdapter(new ArrayAdapter(this.f1088a, R.layout.simple_list_item_1, str.split(",")));
        this.f1090a.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialSpinner.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                NiotronMaterialSpinner.this.ItemClick(i);
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1089a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets the width")
    public void Width(int i) {
        if (i == -1) {
            i = ComponentConstants.TEXTBOX_PREFERRED_WIDTH;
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
    @SimpleFunction(description = "Sets the margin")
    public void SetMargin(int i, int i2, int i3, int i4) {
        this.k = i;
        this.m = i2;
        this.l = i3;
        this.j = i4;
        a();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleFunction(description = "Sets padding")
    public void SetPadding(int i, int i2, int i3, int i4) {
        this.o = i;
        this.q = i2;
        this.p = i3;
        this.n = i4;
        b();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets the margin", userVisible = false)
    @DesignerProperty(defaultValue = "5,5,5,5", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihMargin(String str) {
        String[] strArrSplit = str.split(",");
        this.j = Integer.parseInt(strArrSplit[0]);
        this.l = Integer.parseInt(strArrSplit[1]);
        this.k = Integer.parseInt(strArrSplit[2]);
        this.m = Integer.parseInt(strArrSplit[3]);
        a();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets the padding", userVisible = false)
    @DesignerProperty(defaultValue = "17,17,17,17", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
        String[] strArrSplit = str.split(",");
        this.n = Integer.parseInt(strArrSplit[0]);
        this.p = Integer.parseInt(strArrSplit[1]);
        this.o = Integer.parseInt(strArrSplit[2]);
        this.q = Integer.parseInt(strArrSplit[3]);
        b();
    }

    private void a() {
        View view = getView();
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(px(this.j), px(this.k), px(this.l), px(this.m));
            view.setLayoutParams(layoutParams);
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.setMargins(px(this.j), px(this.k), px(this.l), px(this.m));
            view.setLayoutParams(layoutParams2);
        }
    }

    private void b() {
        this.f1090a.setPadding(px(this.n), px(this.o), px(this.p), px(this.q));
    }

    private void c() {
        this.f1091a.setHint(this.f1093a);
        this.f1090a.setTextColor(this.f1099c);
        this.f1090a.setTextSize(this.a);
        this.f1091a.setBoxCornerRadii(this.b, this.c, this.d, this.f1105e);
    }

    private void d() {
        this.f1090a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialSpinner.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                NiotronMaterialSpinner.this.OnFocusChange(z);
            }
        });
    }
}
