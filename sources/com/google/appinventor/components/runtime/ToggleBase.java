package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.CompoundButton;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.HtmlEntities;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.QUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;

@SimpleObject
/* loaded from: classes.dex */
public abstract class ToggleBase<T extends CompoundButton> extends AndroidViewComponent implements View.OnFocusChangeListener, CompoundButton.OnCheckedChangeListener, AccessibleComponent {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1680a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1681a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1682b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f1683c;
    private boolean d;
    private boolean e;
    protected T view;

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getHighContrast() {
        return false;
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setHighContrast(boolean z) {
    }

    public ToggleBase(ComponentContainer componentContainer) {
        super(componentContainer);
        this.e = false;
        this.f1680a = componentContainer.$context();
        this.d = componentContainer.$form() instanceof ReplForm;
    }

    protected void initToggle() {
        this.view.setOnFocusChangeListener(this);
        this.view.setOnCheckedChangeListener(this);
        this.container.$add(this);
        BackgroundColor(16777215);
        Enabled(true);
        this.b = 0;
        FontSize(14.0f);
        Text("");
        TextColor(0);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.view;
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setLargeFont(boolean z) {
        if (TextViewUtil.getFontSize(this.view, this.container.$context()) == 24.0d || TextViewUtil.getFontSize(this.view, this.container.$context()) == 14.0f) {
            if (z) {
                TextViewUtil.setFontSize(this.view, 24.0f);
            } else {
                TextViewUtil.setFontSize(this.view, 14.0f);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getLargeFont() {
        return this.e;
    }

    @SimpleEvent(description = "User tapped and released the %type%.")
    public void Changed() {
        EventDispatcher.dispatchEvent(this, "Changed", new Object[0]);
    }

    @SimpleEvent(description = "%type% became the focused component.")
    public void GotFocus() {
        EventDispatcher.dispatchEvent(this, "GotFocus", new Object[0]);
    }

    @SimpleEvent(description = "%type% stopped being the focused component.")
    public void LostFocus() {
        EventDispatcher.dispatchEvent(this, "LostFocus", new Object[0]);
    }

    @SimpleProperty(description = "The background color of the %type% as an alpha-red-green-blue integer.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void BackgroundColor(int i) {
        this.a = i;
        if (i != 0) {
            TextViewUtil.setBackgroundColor(this.view, i);
        } else {
            TextViewUtil.setBackgroundColor(this.view, 16777215);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int BackgroundColor() {
        return this.a;
    }

    @SimpleProperty(description = "True if the %type% is active and clickable.")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        TextViewUtil.setEnabled(this.view, z);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean Enabled() {
        return this.view.isEnabled();
    }

    @SimpleProperty(description = "Set to true if the text of the %type% should be bold.", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f1681a = z;
        TextViewUtil.setFontTypeface(this.view, this.b, z, this.f1682b, this.container.$form());
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CustomFontTypeFace(String str) {
        Typeface typefaceCreateFromFile;
        if (str == null || str.isEmpty() || str == "") {
            return;
        }
        if (!str.contains("/")) {
            if (this.d) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f1680a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f1680a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.view, typefaceCreateFromFile, this.f1681a, this.f1682b, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontBold() {
        return this.f1681a;
    }

    @SimpleProperty(description = "Set to true if the text of the %type% should be italic.", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontItalic(boolean z) {
        this.f1682b = z;
        TextViewUtil.setFontTypeface(this.view, this.b, this.f1681a, z, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontItalic() {
        return this.f1682b;
    }

    @SimpleProperty(description = "Specifies the text font size of the %type% in scale-independent pixels.")
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float f) {
        if (Math.abs(f - 14.0f) < 0.01d || Math.abs(f - 24.0f) < 0.01d) {
            if (this.e || this.container.$form().BigDefaultText()) {
                TextViewUtil.setFontSize(this.view, 24.0f);
                return;
            } else {
                TextViewUtil.setFontSize(this.view, 14.0f);
                return;
            }
        }
        TextViewUtil.setFontSize(this.view, f);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public float FontSize() {
        return TextViewUtil.getFontSize(this.view, this.container.$context());
    }

    @SimpleProperty(description = "Specifies the text font face of the %type%.", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.f1683c = i == 5;
        this.b = i;
        TextViewUtil.setFontTypeface(this.view, i, this.f1681a, this.f1682b, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public int FontTypeface() {
        return this.b;
    }

    @SimpleProperty(description = "Specifies the text displayed by the %type%.")
    @DesignerProperty(editorType = "string")
    public void Text(String str) {
        if (this.f1683c) {
            try {
                TextViewUtil.setText(this.view, HtmlEntities.decodeHtmlText("&#x" + str + ";"));
                return;
            } catch (IllegalArgumentException unused) {
                TextViewUtil.setText(this.view, str);
                return;
            }
        }
        TextViewUtil.setText(this.view, str);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Text() {
        return TextViewUtil.getText(this.view);
    }

    @SimpleProperty(description = "Specifies the text color of the %type% as an alpha-red-green-blue integer.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.c = i;
        if (i != 0) {
            TextViewUtil.setTextColor(this.view, i);
        } else {
            TextViewUtil.setTextColor(this.view, this.container.$form().isDarkTheme() ? -1 : -16777216);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int TextColor() {
        return this.c;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Changed();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            GotFocus();
        } else {
            LostFocus();
        }
    }
}
