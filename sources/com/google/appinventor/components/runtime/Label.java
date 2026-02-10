package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesAssets;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.HtmlEntities;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.QUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;

@UsesAssets(fileNames = "MaterialIcons-Regular.ttf, fontawesome-webfont.ttf,fa-brands-400.ttf, fa-regular-400.ttf, fa-solid-900.ttf")
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A Label displays a piece of text, which is specified through the <code>Text</code> property.  Other properties, all of which can be set in the Designer or Blocks Editor, control the appearance and placement of the text.", version = 5)
@SimpleObject
/* loaded from: classes.dex */
public final class Label extends AndroidViewComponent implements AccessibleComponent {
    private static final int a = 2;

    /* renamed from: a, reason: collision with other field name */
    private Context f644a;

    /* renamed from: a, reason: collision with other field name */
    private final LinearLayout.LayoutParams f645a;

    /* renamed from: a, reason: collision with other field name */
    private final TextView f646a;

    /* renamed from: a, reason: collision with other field name */
    private String f647a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f648a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private String f649b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f650b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f651c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f652d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f653e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f654f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getHighContrast() {
        return false;
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setHighContrast(boolean z) {
    }

    public Label(ComponentContainer componentContainer) {
        super(componentContainer);
        this.b = 0;
        this.f650b = false;
        this.f651c = false;
        this.k = false;
        this.f646a = new TextView(componentContainer.$context());
        this.g = componentContainer.$form() instanceof ReplForm;
        this.f644a = componentContainer.$context();
        componentContainer.$add(this);
        ViewGroup.LayoutParams layoutParams = this.f646a.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            this.f645a = (LinearLayout.LayoutParams) layoutParams;
            this.b = a(this.f646a, 2);
        } else {
            this.b = 0;
            this.f645a = null;
            Log.e("Label", "Error: The label's view does not have linear layout parameters");
            new RuntimeException().printStackTrace();
        }
        TextAlignment(0);
        BackgroundColor(16777215);
        this.e = 0;
        FontSize(14.0f);
        Text("");
        TextColor(0);
        HTMLFormat(false);
        HasMargins(true);
        Clickable(true);
        LongClickable(false);
    }

    public Label(ComponentContainer componentContainer, TextView textView) {
        super(componentContainer);
        this.b = 0;
        this.f650b = false;
        this.f651c = false;
        this.k = false;
        this.f646a = textView;
        this.g = componentContainer.$form() instanceof ReplForm;
        this.f644a = componentContainer.$context();
        ViewGroup.LayoutParams layoutParams = this.f646a.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            this.f645a = (LinearLayout.LayoutParams) layoutParams;
            this.b = a(this.f646a, 2);
        } else {
            this.b = 0;
            this.f645a = null;
            Log.e("Label", "Error: The label's view does not have linear layout parameters");
            new RuntimeException().printStackTrace();
        }
    }

    private static int a(View view, int i) {
        return Math.round(i * view.getContext().getResources().getDisplayMetrics().density);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f646a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public int TextAlignment() {
        return this.c;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTALIGNMENT)
    public void TextAlignment(int i) {
        this.c = i;
        TextViewUtil.setAlignment(this.f646a, i, false);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int BackgroundColor() {
        return this.d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void BackgroundColor(int i) {
        this.d = i;
        if (i != 0) {
            TextViewUtil.setBackgroundColor(this.f646a, i);
        } else {
            TextViewUtil.setBackgroundColor(this.f646a, 16777215);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontBold() {
        return this.f648a;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f648a = z;
        TextViewUtil.setFontTypeface(this.f646a, this.e, z, this.f652d, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean FontItalic() {
        return this.f652d;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontItalic(boolean z) {
        this.f652d = z;
        TextViewUtil.setFontTypeface(this.f646a, this.e, this.f648a, z, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Reports whether or not the label appears with margins.  All four margins (left, right, top, bottom) are the same.  This property has no effect in the designer, where labels are always shown with margins.", userVisible = true)
    public boolean HasMargins() {
        return this.f653e;
    }

    @SimpleProperty(userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void HasMargins(boolean z) {
        this.f653e = z;
        a(z);
    }

    private void a(boolean z) {
        int i = z ? this.b : 0;
        this.f645a.setMargins(i, i, i, i);
        this.f646a.invalidate();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public float FontSize() {
        return TextViewUtil.getFontSize(this.f646a, this.container.$context());
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float f) {
        if (f == 14.0f && (this.k || this.container.$form().BigDefaultText())) {
            TextViewUtil.setFontSize(this.f646a, 24.0f);
        } else {
            TextViewUtil.setFontSize(this.f646a, f);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public int FontTypeface() {
        return this.e;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.h = i == 5;
        this.e = i;
        TextViewUtil.setFontTypeface(this.f646a, i, this.f648a, this.f652d, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Text() {
        return TextViewUtil.getText(this.f646a);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTAREA)
    public void Text(String str) {
        if (this.h) {
            try {
                TextViewUtil.setText(this.f646a, HtmlEntities.decodeHtmlText("&#x" + str + ";"));
                return;
            } catch (IllegalArgumentException unused) {
                TextViewUtil.setText(this.f646a, str);
            }
        } else {
            TextViewUtil.setText(this.f646a, str);
        }
        if (this.f654f) {
            TextViewUtil.setTextHTML(this.f646a, str);
        } else {
            TextViewUtil.setText(this.f646a, str);
        }
        this.f647a = str;
    }

    @SimpleProperty(description = "Join text in label inline or in new line")
    public final void JoinText(String str) {
        String str2 = TextViewUtil.getText(this.f646a) + str;
        if (this.h) {
            try {
                TextViewUtil.setText(this.f646a, HtmlEntities.decodeHtmlText("&#x" + str2 + ";"));
                return;
            } catch (IllegalArgumentException unused) {
                TextViewUtil.setText(this.f646a, str2);
            }
        } else {
            TextViewUtil.setText(this.f646a, str2);
        }
        if (this.f654f) {
            TextViewUtil.setTextHTML(this.f646a, str2);
        } else {
            TextViewUtil.setText(this.f646a, str2);
        }
        this.f647a = str2;
    }

    @SimpleProperty(description = "Highlight the links, phone numbers and email addresses. Clicking on it will load the given URI")
    @DesignerProperty(defaultValue = "None", editorArgs = {"None", "All", "Email", "Phone", "URLs"}, editorType = PropertyTypeConstants.PROPERTY_TYPE_CHOICES)
    public final void ShowLinks(String str) {
        int i;
        if (str.equalsIgnoreCase("All")) {
            i = 15;
        } else if (str.equalsIgnoreCase("Email")) {
            i = 2;
        } else if (str.equalsIgnoreCase("Phone")) {
            i = 4;
        } else {
            i = str.equalsIgnoreCase("URLs") ? 1 : 16;
        }
        Linkify.addLinks(this.f646a, i);
    }

    @SimpleProperty(description = "Set opacity value between 1 to 10")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = "integer")
    public void Opacity(int i) {
        String str;
        if (i > 9) {
            str = "1f";
        } else {
            str = "0." + i + "f";
        }
        this.f646a.setAlpha(Float.parseFloat(str));
    }

    @SimpleProperty(description = "Set Line Spacing. From 0.0 to nth value")
    public void LineSpacing(float f) {
        this.f646a.setLineSpacing(0.0f, f);
    }

    @SimpleProperty(description = "Set space between words")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = "integer")
    public void WordSpacing(int i) {
        String text = TextViewUtil.getText(this.f646a);
        text.replaceAll("\\s+", " ");
        if (i < 0) {
            i = 1;
        }
        String str = " ";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + " ";
        }
        text.replaceAll("\\s", str);
        if (this.h || this.f654f) {
            return;
        }
        TextViewUtil.setText(this.f646a, text);
        this.f647a = text;
    }

    @SimpleProperty
    public boolean Selectable() {
        return this.f650b;
    }

    @SimpleProperty(description = "Return the number of lines")
    public int CountLines() {
        return this.f646a.getLineCount();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Set test to selectable")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Selectable(boolean z) {
        this.f650b = z;
        this.f646a.setTextIsSelectable(z);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "If true then justified contents by stretching spaces.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void JustifyContent(boolean z) {
        this.f651c = z;
        this.f646a.setJustificationMode(z ? 1 : 0);
    }

    @SimpleProperty
    public boolean JustifyContent() {
        return this.f651c;
    }

    @SimpleFunction(description = "Set shadow under the text")
    public void SetShadow(float f, float f2, float f3, int i) {
        this.f646a.setShadowLayer(f, f2, f3, i);
    }

    @SimpleProperty
    public String HTMLContent() {
        if (this.f654f) {
            return this.f647a;
        }
        return TextViewUtil.getText(this.f646a);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "If true, then this label will show html text else it will show plain text. Note: Not all HTML is supported.")
    public boolean HTMLFormat() {
        return this.f654f;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void HTMLFormat(boolean z) {
        this.f654f = z;
        if (z) {
            TextViewUtil.setTextHTML(this.f646a, TextViewUtil.getText(this.f646a));
        } else {
            TextViewUtil.setText(this.f646a, TextViewUtil.getText(this.f646a));
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int TextColor() {
        return this.f;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLACK, editorType = "color")
    public void TextColor(int i) {
        this.f = i;
        if (i != 0) {
            TextViewUtil.setTextColor(this.f646a, i);
        } else {
            TextViewUtil.setTextColor(this.f646a, this.container.$form().isDarkTheme() ? -1 : -16777216);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CustomFontTypeFace(String str) {
        Typeface typefaceCreateFromFile;
        if (str == null || str.isEmpty() || str == "") {
            return;
        }
        if (!str.contains("/")) {
            if (this.g) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f644a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f644a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.f646a, typefaceCreateFromFile, this.f648a, this.f652d, this.container.$form());
    }

    @SimpleEvent(description = "Triggers when label clicked")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent(description = "Triggers when label long clicked")
    public void LongClick() {
        EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
    }

    @SimpleProperty(description = "Specifies whether the image should be long clickable or not.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void LongClickable(boolean z) {
        this.j = z;
        this.f646a.setLongClickable(z);
        if (this.j) {
            this.f646a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.appinventor.components.runtime.Label.1
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    Label.this.LongClick();
                    return true;
                }
            });
        } else {
            this.f646a.setOnLongClickListener(null);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the image should be long clickable or not.")
    public boolean LongClickable() {
        return this.j;
    }

    @SimpleProperty(description = "Specifies whether the image should be clickable or not.")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Clickable(boolean z) {
        this.i = z;
        this.f646a.setClickable(z);
        if (this.i) {
            this.f646a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.Label.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Label.this.Click();
                }
            });
        } else {
            this.f646a.setOnClickListener(null);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the image should be clickable or not.")
    public boolean Clickable() {
        return this.i;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "None", editorArgs = {"None", "Start", "Center", "End", "Marquee"}, editorType = PropertyTypeConstants.PROPERTY_TYPE_CHOICES)
    public void Ellipsize(String str) {
        if (str.equalsIgnoreCase("Marquee")) {
            this.f646a.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.f646a.setMarqueeRepeatLimit(-1);
            this.f646a.setSingleLine(true);
            this.f646a.setSelected(true);
            return;
        }
        if (str.equalsIgnoreCase("Start")) {
            this.f646a.setEllipsize(TextUtils.TruncateAt.START);
            this.f646a.setSelected(true);
            return;
        }
        if (str.equalsIgnoreCase("Center")) {
            this.f646a.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.f646a.setSelected(true);
        } else if (str.equalsIgnoreCase("End")) {
            this.f646a.setEllipsize(TextUtils.TruncateAt.END);
            this.f646a.setSelected(true);
        } else if (str.equalsIgnoreCase("None")) {
            this.f646a.setEllipsize(null);
            this.f646a.setSingleLine(false);
            this.f646a.setSelected(false);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = "integer")
    public void MaxLines(int i) {
        this.f646a.setLines(i);
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setLargeFont(boolean z) {
        if (TextViewUtil.getFontSize(this.f646a, this.container.$context()) == 24.0d || TextViewUtil.getFontSize(this.f646a, this.container.$context()) == 14.0f) {
            if (z) {
                TextViewUtil.setFontSize(this.f646a, 24.0f);
            } else {
                TextViewUtil.setFontSize(this.f646a, 14.0f);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getLargeFont() {
        return this.k;
    }
}
