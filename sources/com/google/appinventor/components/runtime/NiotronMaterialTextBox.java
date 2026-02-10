package com.google.appinventor.components.runtime;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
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

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "New Material design textbox. Helps to create textbox with matial design provided by google", iconName = "images/material_textbox.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronMaterialTextBox extends AndroidViewComponent {
    private static final String e = "NiotronMaterialTextBox";
    private float a;

    /* renamed from: a, reason: collision with other field name */
    int f1110a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1111a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1112a;

    /* renamed from: a, reason: collision with other field name */
    private TextInputEditText f1113a;

    /* renamed from: a, reason: collision with other field name */
    private TextInputLayout f1114a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1115a;

    /* renamed from: a, reason: collision with other field name */
    private String f1116a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1117a;

    /* renamed from: a, reason: collision with other field name */
    private String[] f1118a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    int f1119b;

    /* renamed from: b, reason: collision with other field name */
    private String f1120b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1121b;
    private float c;

    /* renamed from: c, reason: collision with other field name */
    private int f1122c;

    /* renamed from: c, reason: collision with other field name */
    private String f1123c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1124c;
    private float d;

    /* renamed from: d, reason: collision with other field name */
    private int f1125d;

    /* renamed from: d, reason: collision with other field name */
    private String f1126d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f1127d;

    /* renamed from: e, reason: collision with other field name */
    private float f1128e;

    /* renamed from: e, reason: collision with other field name */
    private int f1129e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f1130e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private String f1131f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f1132f;
    private int g;

    /* renamed from: g, reason: collision with other field name */
    private boolean f1133g;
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
    private int r;
    private int s;
    private int t;

    public NiotronMaterialTextBox(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1116a = "Hint";
        this.f1124c = true;
        this.f1122c = -16777216;
        this.f1125d = Component.COLOR_GRAY;
        this.a = 14.0f;
        this.b = px(5);
        this.c = px(5);
        this.d = px(5);
        this.f1128e = px(5);
        this.f1120b = "";
        this.f1123c = "";
        this.f1126d = "";
        this.f1133g = true;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.f1110a = -10354450;
        this.f1119b = -4473925;
        this.t = 16777215;
        this.f1115a = componentContainer;
        this.f1111a = componentContainer.$context();
        this.f1121b = componentContainer.$form() instanceof ReplForm;
        this.f1112a = new android.widget.LinearLayout(this.f1111a);
        componentContainer.$add(this);
        Width(-1);
        Height(-1);
        HeihMargin("5,5,5,5");
    }

    @SimpleProperty(description = "Set to true if to create a material textbox with a outline background", userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "True", editorType = "boolean")
    public void Bordered(boolean z) {
        this.f1117a = z;
        if (!z) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f1115a.$context().getSystemService("layout_inflater");
            try {
                this.h = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialtextfield2").getInt(null);
            } catch (Exception unused) {
            }
            TextInputLayout textInputLayout = (TextInputLayout) layoutInflater.inflate(this.h, (ViewGroup) null);
            this.f1114a = textInputLayout;
            this.f1113a = (TextInputEditText) textInputLayout.findViewWithTag("textbox");
        } else {
            LayoutInflater layoutInflater2 = (LayoutInflater) this.f1115a.$context().getSystemService("layout_inflater");
            try {
                this.h = Class.forName("com.google.android.material.R$layout").getField("niotronmaterialtextfield1").getInt(null);
            } catch (Exception unused2) {
            }
            TextInputLayout textInputLayout2 = (TextInputLayout) layoutInflater2.inflate(this.h, (ViewGroup) null);
            this.f1114a = textInputLayout2;
            this.f1113a = (TextInputEditText) textInputLayout2.findViewWithTag("textbox");
        }
        this.f1114a.setBoxCornerRadii(this.b, this.c, this.d, this.f1128e);
        this.f1114a.setEndIconMode(this.j);
        this.f1114a.setEndIconTintList(ColorStateList.valueOf(this.k));
        this.f1114a.setStartIconTintList(ColorStateList.valueOf(this.i));
        this.f1114a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1119b}));
        this.f1114a.setHintTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1125d}));
        this.f1112a.removeAllViews();
        this.f1112a.addView(this.f1114a, new LinearLayout.LayoutParams(-1, -1));
        a();
        d();
    }

    @SimpleProperty(description = "Sets the background color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void BackgroundColor(int i) {
        this.t = i;
        TextInputLayout textInputLayout = this.f1114a;
        if (textInputLayout != null) {
            textInputLayout.setBoxBackgroundColor(i);
        }
    }

    @SimpleProperty(description = "Returns the background color")
    public int BackgroundColor() {
        return this.t;
    }

    @SimpleProperty(description = "Focused bordered color")
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_COLOR, editorType = "color")
    public void FocusedBorderColor(int i) {
        this.f1110a = i;
        this.f1114a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1119b}));
        this.f1114a.setHintTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1125d}));
        this.f1113a.invalidate();
        this.f1114a.invalidate();
    }

    @SimpleProperty(description = "Focused border color")
    public int FocusedBorderColor() {
        return this.f1110a;
    }

    @SimpleProperty(description = "Secondary border color")
    @DesignerProperty(defaultValue = "&HFFBBBBBB", editorType = "color")
    public void SecondaryBorderColor(int i) {
        this.f1119b = i;
        this.f1114a.setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1119b}));
        this.f1113a.invalidate();
        this.f1114a.invalidate();
    }

    @SimpleProperty(description = "Secondary border color")
    public int SecondaryBorderColor() {
        return this.f1119b;
    }

    @SimpleProperty(description = "Set hint for material textbox")
    @DesignerProperty(defaultValue = "Hint", editorType = "string")
    public void Hint(String str) {
        this.f1116a = str;
        this.f1114a.setHint(str);
    }

    @SimpleProperty(description = "Returns the hint")
    public String Hint() {
        return this.f1113a.getHint().toString();
    }

    @SimpleProperty(description = "Set to to, to make the text box a single line textbox")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void SingleLine(boolean z) {
        this.f1124c = z;
        this.f1113a.setSingleLine(z);
    }

    @SimpleProperty(description = "Get single line")
    public boolean SingleLine() {
        return this.f1124c;
    }

    @SimpleProperty(description = "Set text color of the textbox")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.f1122c = i;
        this.f1113a.setTextColor(i);
    }

    @SimpleProperty(description = "Returns the text color")
    public int TextColor() {
        return this.f1122c;
    }

    public int HintColor() {
        return this.f1125d;
    }

    public void HintColor(int i) {
        this.f1125d = i;
        this.f1114a.setHintTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{this.f1110a, this.f1125d}));
    }

    @SimpleProperty(description = "Specify the input type of the text box, Possible integer values are\n1 for normal text\n2 for number only\n3 for email address\n4 for password text\n5 for phone number\n6 for date time")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_INPUT_TYPE)
    public void InputType(int i) {
        this.f1129e = i;
        if (i == 1) {
            this.f1113a.setInputType(131073);
            return;
        }
        if (i == 2) {
            this.f1113a.setInputType(12290);
            return;
        }
        if (i == 3) {
            this.f1113a.setInputType(32);
            return;
        }
        if (i == 4) {
            this.f1114a.setPasswordVisibilityToggleEnabled(true);
            this.f1113a.setInputType(129);
        } else if (i == 5) {
            this.f1113a.setInputType(3);
        } else if (i == 6) {
            this.f1113a.setInputType(4);
        }
    }

    @SimpleProperty(description = "Returns the input type")
    public int InputType() {
        return this.f1129e;
    }

    @SimpleProperty(description = "Sets the text")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Text(String str) {
        this.f1126d = str;
        this.f1113a.setText(str);
        if (str.length() > 0) {
            this.f1113a.setSelection(str.length() - 1);
        }
    }

    @SimpleFunction(description = "Select text")
    public void SelectText(int i, int i2) {
        this.f1113a.setSelection(i - 1, i2 - 1);
    }

    @SimpleFunction(description = "Set cursor position")
    public void SetCursorPosition(int i) {
        this.f1113a.setSelection(i - 1);
    }

    @SimpleProperty(description = "returns the text")
    public String Text() {
        return this.f1113a.getText().toString();
    }

    @SimpleProperty(description = "Sets the text size")
    @DesignerProperty(defaultValue = "14.0", editorType = "float")
    public void TextSize(float f) {
        this.a = f;
        this.f1113a.setTextSize(f);
    }

    @SimpleProperty(description = "Get text size")
    public float TextSize() {
        return this.a;
    }

    @SimpleProperty(description = "Set the helper text, It will be shown on the bottom of any textbox. To disable it use empty string")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void HelperText(String str) {
        this.f1120b = str;
        if (str == null || str == "") {
            this.f1114a.setHelperText(null);
            this.f1114a.setHelperTextEnabled(false);
        } else {
            this.f1114a.setHelperTextEnabled(true);
            this.f1114a.setHelperText(this.f1120b);
        }
    }

    @SimpleProperty(description = "Returns helper text")
    public String HelperText() {
        return this.f1120b;
    }

    @SimpleProperty(description = "Set the error text, It will be shown on the bottom of any textbox")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void ErrorText(String str) {
        this.f1123c = str;
    }

    @SimpleFunction(description = "Shows error message")
    public void ShowErrorMessage(boolean z) {
        if (!z) {
            this.f1114a.setError(null);
            this.f1114a.setErrorEnabled(false);
        } else {
            this.f1114a.setErrorEnabled(true);
            this.f1114a.setError(this.f1123c);
        }
    }

    @SimpleProperty(description = "Returns the error text")
    public String ErrorText() {
        return this.f1123c;
    }

    @SimpleProperty(description = "Set the maximum length of the counter, It will be shown on the bottom left corner of any textbox. To disable it use 0 number")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void MaxLength(int i) {
        this.f = i;
        if (i == 0) {
            this.f1114a.setCounterMaxLength(0);
            this.f1114a.setCounterEnabled(false);
        } else {
            this.f1114a.setCounterEnabled(true);
            this.f1114a.setCounterMaxLength(this.f);
        }
    }

    @SimpleProperty(description = "Returns max length")
    public int MaxLength() {
        return this.f;
    }

    @SimpleProperty(description = "Top right radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusTopRight(int i) {
        float fPx = px(i);
        this.c = fPx;
        this.f1114a.setBoxCornerRadii(this.b, fPx, this.d, this.f1128e);
    }

    @SimpleProperty(description = "Top left radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusTopLeft(int i) {
        float fPx = px(i);
        this.b = fPx;
        this.f1114a.setBoxCornerRadii(fPx, this.c, this.d, this.f1128e);
    }

    @SimpleProperty(description = "Bottom right radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusBottomRight(int i) {
        float fPx = px(i);
        this.f1128e = fPx;
        this.f1114a.setBoxCornerRadii(this.b, this.c, this.d, fPx);
    }

    @SimpleProperty(description = "Bottom left radious")
    @DesignerProperty(defaultValue = "5", editorType = "float")
    public void RadiusBottomLeft(int i) {
        float fPx = px(i);
        this.d = fPx;
        this.f1114a.setBoxCornerRadii(this.b, this.c, fPx, this.f1128e);
    }

    @SimpleProperty(description = "Top right radious")
    @DesignerProperty(defaultValue = "5", editorType = "integer")
    @Deprecated
    public void RadiousTopRight(int i) {
        float fPx = px(i);
        this.c = fPx;
        this.f1114a.setBoxCornerRadii(this.b, fPx, this.d, this.f1128e);
    }

    @SimpleProperty(description = "Top left radious")
    @DesignerProperty(defaultValue = "5", editorType = "integer")
    @Deprecated
    public void RadiousTopLeft(int i) {
        float fPx = px(i);
        this.b = fPx;
        this.f1114a.setBoxCornerRadii(fPx, this.c, this.d, this.f1128e);
    }

    @SimpleProperty(description = "Bottom right radious")
    @DesignerProperty(defaultValue = "5", editorType = "integer")
    @Deprecated
    public void RadiousBottomRight(int i) {
        float fPx = px(i);
        this.f1128e = fPx;
        this.f1114a.setBoxCornerRadii(this.b, this.c, this.d, fPx);
    }

    @SimpleProperty(description = "Bottom left radious")
    @DesignerProperty(defaultValue = "5", editorType = "integer")
    @Deprecated
    public void RadiousBottomLeft(int i) {
        float fPx = px(i);
        this.d = fPx;
        this.f1114a.setBoxCornerRadii(this.b, this.c, fPx, this.f1128e);
    }

    @SimpleProperty(description = "Sets font typeface", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.f1127d = i == 5;
        this.g = i;
        TextViewUtil.setFontTypeface(this.f1113a, i, this.f1130e, this.f1132f, this.f1115a.$form());
    }

    @SimpleProperty(description = "Sets custom font typeface")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CustomFontTypeFace(String str) {
        Typeface typefaceCreateFromFile;
        if (str == null || str.isEmpty() || str == "") {
            return;
        }
        if (!str.contains("/")) {
            if (this.f1121b) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f1111a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f1111a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.f1113a, typefaceCreateFromFile, this.f1130e, this.f1132f, this.f1115a.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Whether the font for the text should be bold.  By default, it is not.", userVisible = false)
    public boolean FontBold() {
        return this.f1130e;
    }

    @SimpleProperty(description = "Sets font bold", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f1130e = z;
        TextViewUtil.setFontTypeface(this.f1113a, this.g, z, this.f1132f, this.f1115a.$form());
    }

    @SimpleFunction(description = "Hide the keyboard.  Only multiline text boxes need this. \tSingle line text boxes close the keyboard when the users presses the Done key.")
    public void HideKeyboard() {
        ((InputMethodManager) this.f1115a.$context().getSystemService("input_method")).hideSoftInputFromWindow(this.f1114a.getWindowToken(), 0);
    }

    @SimpleFunction(description = "Show the keyboard.")
    public void ShowKeyboard() {
        this.f1114a.requestFocus();
        ((InputMethodManager) this.f1115a.$context().getSystemService("input_method")).showSoftInput(this.f1114a, 1);
    }

    @SimpleProperty(description = "Sets enabled")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        this.f1133g = z;
        this.f1114a.setEnabled(z);
    }

    @SimpleProperty(description = "Returns enabled")
    public boolean Enabled() {
        return this.f1133g;
    }

    @SimpleProperty(description = "Sets start icon")
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void StartIcon(@Asset String str) {
        this.f1131f = str;
        if (str.equals("")) {
            return;
        }
        try {
            this.f1114a.setStartIconDrawable(MediaUtil.getBitmapDrawable(this.f1115a.$form(), str));
        } catch (Exception unused) {
        }
    }

    @SimpleProperty(description = "Returns the start icon")
    public String StartIcon() {
        return this.f1131f;
    }

    @SimpleProperty(description = "Sets start icon tint", userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void StartIconTint(int i) {
        this.i = i;
        this.f1114a.setStartIconTintList(ColorStateList.valueOf(i));
    }

    @SimpleProperty(description = "Returns start icon tint")
    public int StartIconTint() {
        return this.i;
    }

    @SimpleProperty(description = "Sets end icon mode")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void EndIconMode(int i) {
        this.j = i;
        this.f1114a.setEndIconMode(i);
    }

    @SimpleProperty(description = "Returns end icon mode")
    public int EndIconMode() {
        return this.j;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void EndIconTint(int i) {
        this.k = i;
        this.f1114a.setEndIconTintList(ColorStateList.valueOf(i));
    }

    @SimpleProperty(description = "Returns end icon tint")
    public int EndIconTint() {
        return this.k;
    }

    @SimpleProperty(description = "Sets if cursor visible")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void CursorVisible(boolean z) {
        this.f1113a.setCursorVisible(z);
    }

    @SimpleEvent(description = "Raises when focus changes")
    public void OnFocusChange(boolean z) {
        EventDispatcher.dispatchEvent(this, "OnFocusChange", Boolean.valueOf(z));
    }

    @SimpleEvent(description = "Raises when text changes")
    public void OnTextChange(String str) {
        EventDispatcher.dispatchEvent(this, "OnTextChange", str);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1112a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets width")
    public void Width(int i) {
        if (i == -1) {
            i = ComponentConstants.TEXTBOX_PREFERRED_WIDTH;
        }
        super.Width(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(description = "Sets height")
    public void Height(int i) {
        if (i == -1) {
            i = 56;
        }
        super.Height(i);
    }

    private void a() {
        this.f1114a.setHint(this.f1116a);
        this.f1113a.setSingleLine(this.f1124c);
        this.f1113a.setTextColor(this.f1122c);
        this.f1113a.setHintTextColor(this.f1125d);
        this.f1113a.setTextSize(this.a);
        this.f1114a.setBoxCornerRadii(this.b, this.c, this.d, this.f1128e);
        int i = this.f1129e;
        if (i == 1) {
            this.f1113a.setInputType(1);
        } else if (i == 2) {
            this.f1113a.setInputType(2);
        } else if (i == 3) {
            this.f1113a.setInputType(32);
        } else if (i == 4) {
            this.f1113a.setInputType(129);
        } else if (i == 5) {
            this.f1113a.setInputType(3);
        } else if (i == 6) {
            this.f1113a.setInputType(4);
        }
        this.f1113a.invalidate();
        this.f1114a.invalidate();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleFunction(description = "Sets margin")
    public void SetMargin(int i, int i2, int i3, int i4) {
        this.m = i;
        this.o = i2;
        this.n = i3;
        this.l = i4;
        b();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleFunction(description = "Sets padding")
    public void SetPadding(int i, int i2, int i3, int i4) {
        this.q = i;
        this.s = i2;
        this.r = i3;
        this.p = i4;
        c();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets margin", userVisible = false)
    @DesignerProperty(defaultValue = "5,5,5,5", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihMargin(String str) {
        String[] strArrSplit = str.split(",");
        this.l = Integer.parseInt(strArrSplit[0]);
        this.n = Integer.parseInt(strArrSplit[1]);
        this.m = Integer.parseInt(strArrSplit[2]);
        this.o = Integer.parseInt(strArrSplit[3]);
        b();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(description = "Sets padding", userVisible = false)
    @DesignerProperty(defaultValue = "17,17,17,17", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
        String[] strArrSplit = str.split(",");
        this.p = Integer.parseInt(strArrSplit[0]);
        this.r = Integer.parseInt(strArrSplit[1]);
        this.q = Integer.parseInt(strArrSplit[2]);
        this.s = Integer.parseInt(strArrSplit[3]);
        c();
    }

    private void b() {
        View view = getView();
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(px(this.l), px(this.m), px(this.n), px(this.o));
            view.setLayoutParams(layoutParams);
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.setMargins(px(this.l), px(this.m), px(this.n), px(this.o));
            view.setLayoutParams(layoutParams2);
        }
    }

    private void c() {
        this.f1113a.setPadding(px(this.p), px(this.q), px(this.r), px(this.s));
    }

    private void d() {
        this.f1113a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.google.appinventor.components.runtime.NiotronMaterialTextBox.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                NiotronMaterialTextBox.this.OnFocusChange(z);
            }
        });
        this.f1113a.addTextChangedListener(new TextWatcher() { // from class: com.google.appinventor.components.runtime.NiotronMaterialTextBox.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                NiotronMaterialTextBox.this.OnTextChange(charSequence.toString());
            }
        });
    }
}
