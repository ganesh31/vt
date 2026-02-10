package com.google.appinventor.components.runtime;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.HtmlEntities;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.IceCreamSandwichUtil;
import com.google.appinventor.components.runtime.util.KitkatUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.QUtil;
import com.google.appinventor.components.runtime.util.TextViewUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.io.IOException;

@UsesPermissions(permissionNames = "android.permission.INTERNET")
@SimpleObject
/* loaded from: classes.dex */
public abstract class ButtonBase extends AndroidViewComponent implements View.OnClickListener, View.OnFocusChangeListener, View.OnLongClickListener, View.OnTouchListener, AccessibleComponent {
    private static final float a = 10.0f;

    /* renamed from: a, reason: collision with other field name */
    private static final int f206a = -3355444;

    /* renamed from: a, reason: collision with other field name */
    private static final String f207a = "ButtonBase";

    /* renamed from: a, reason: collision with other field name */
    private static final float[] f208a = {10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f, 10.0f};
    private static int g = 0;
    private static int h = 0;

    /* renamed from: a, reason: collision with other field name */
    private Context f209a;

    /* renamed from: a, reason: collision with other field name */
    private ColorStateList f210a;

    /* renamed from: a, reason: collision with other field name */
    private Drawable f211a;

    /* renamed from: a, reason: collision with other field name */
    private final android.widget.Button f212a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f213a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private Drawable f214b;

    /* renamed from: b, reason: collision with other field name */
    private String f215b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f216b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private Drawable f217c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f218c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private boolean f219d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private boolean f220e;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f221f;

    /* renamed from: g, reason: collision with other field name */
    private boolean f222g;

    public abstract void click();

    public boolean longClick() {
        return false;
    }

    public ButtonBase(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f216b = true;
        this.f215b = "";
        this.f214b = null;
        this.f219d = false;
        this.f220e = false;
        this.f212a = new android.widget.Button(componentContainer.$context());
        this.f221f = componentContainer.$form() instanceof ReplForm;
        this.f209a = componentContainer.$context();
        this.f211a = this.f212a.getBackground();
        this.f210a = this.f212a.getTextColors();
        g = KitkatUtil.getMinWidth(this.f212a);
        h = KitkatUtil.getMinHeight(this.f212a);
        componentContainer.$add(this);
        this.f212a.setOnClickListener(this);
        this.f212a.setOnFocusChangeListener(this);
        this.f212a.setOnLongClickListener(this);
        this.f212a.setOnTouchListener(this);
        IceCreamSandwichUtil.setAllCaps(this.f212a, false);
        TextAlignment(1);
        BackgroundColor(0);
        Image("");
        Enabled(true);
        this.d = 0;
        FontSize(14.0f);
        Text("");
        TextColor(0);
        Shape(0);
    }

    public ButtonBase(ComponentContainer componentContainer, android.widget.Button button) {
        super(componentContainer);
        this.f216b = true;
        this.f215b = "";
        this.f214b = null;
        this.f219d = false;
        this.f220e = false;
        this.f212a = button;
    }

    public void Initialize() {
        m36a();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (ShowFeedback() && Build.VERSION.SDK_INT < 21) {
                view.getBackground().setAlpha(70);
                view.invalidate();
            }
            TouchDown();
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        if (ShowFeedback() && Build.VERSION.SDK_INT < 21) {
            view.getBackground().setAlpha(255);
            view.invalidate();
        }
        TouchUp();
        return false;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f212a;
    }

    @SimpleEvent(description = "Indicates that the %type% was pressed down.")
    public void TouchDown() {
        EventDispatcher.dispatchEvent(this, "TouchDown", new Object[0]);
    }

    @SimpleEvent(description = "Indicates that the %type% has been released.")
    public void TouchUp() {
        EventDispatcher.dispatchEvent(this, "TouchUp", new Object[0]);
    }

    @SimpleEvent(description = "Indicates the cursor moved over the %type% so it is now possible to click it.")
    public void GotFocus() {
        EventDispatcher.dispatchEvent(this, "GotFocus", new Object[0]);
    }

    @SimpleEvent(description = "Indicates the cursor moved away from the %type% so it is now no longer possible to click it.")
    public void LostFocus() {
        EventDispatcher.dispatchEvent(this, "LostFocus", new Object[0]);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Left, center, or right.", userVisible = false)
    public int TextAlignment() {
        return this.b;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTALIGNMENT)
    public void TextAlignment(int i) {
        this.b = i;
        TextViewUtil.setAlignment(this.f212a, i, true);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public int Shape() {
        return this.f;
    }

    @SimpleProperty(description = "Specifies the shape of the %type% (default, rounded, rectangular, oval). The shape will not be visible if an Image is being displayed.", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_BUTTON_SHAPE)
    public void Shape(int i) {
        this.f = i;
        m36a();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Image to display on button.")
    public String Image() {
        return this.f215b;
    }

    @SimpleProperty(description = "Specifies the path of the image of the %type%.  If there is both an Image and a BackgroundColor, only the Image will be visible.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Image(@Asset String str) {
        if (!str.equals(this.f215b) || this.f217c == null) {
            if (str == null) {
                str = "";
            }
            this.f215b = str;
            this.f217c = null;
            if (str.length() > 0) {
                try {
                    this.f217c = MediaUtil.getBitmapDrawable(this.container.$form(), this.f215b);
                } catch (IOException unused) {
                    Log.e(f207a, "Unable to load " + this.f215b);
                }
            }
            m36a();
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the button's background color")
    public int BackgroundColor() {
        return this.c;
    }

    @SimpleProperty(description = "Specifies the background color of the %type%. The background color will not be visible if an Image is being displayed.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void BackgroundColor(int i) {
        this.c = i;
        m36a();
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m36a() {
        Drawable drawable = this.f217c;
        if (drawable == null) {
            if (this.f == 0) {
                int i = this.c;
                if (i == 0) {
                    if (this.f219d || this.container.$form().HighContrast()) {
                        ViewUtil.setBackgroundDrawable(this.f212a, null);
                        ViewUtil.setBackgroundDrawable(this.f212a, m35a());
                        this.f212a.getBackground().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
                    } else {
                        ViewUtil.setBackgroundDrawable(this.f212a, this.f211a);
                    }
                } else if (i == 16777215) {
                    ViewUtil.setBackgroundDrawable(this.f212a, null);
                    ViewUtil.setBackgroundDrawable(this.f212a, m35a());
                    this.f212a.getBackground().setColorFilter(this.c, PorterDuff.Mode.CLEAR);
                } else {
                    ViewUtil.setBackgroundDrawable(this.f212a, null);
                    ViewUtil.setBackgroundDrawable(this.f212a, m35a());
                    this.f212a.getBackground().setColorFilter(this.c, PorterDuff.Mode.SRC_ATOP);
                }
            } else {
                b();
            }
            TextViewUtil.setMinSize(this.f212a, g, h);
            return;
        }
        ViewUtil.setBackgroundImage(this.f212a, drawable);
        TextViewUtil.setMinSize(this.f212a, 0, 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    private Drawable m35a() {
        if (this.f214b == null) {
            Drawable.ConstantState constantState = this.f211a.getConstantState();
            if (constantState != null && Build.VERSION.SDK_INT >= 10) {
                try {
                    this.f214b = constantState.newDrawable().mutate();
                } catch (NullPointerException e) {
                    Log.e(f207a, "Unable to clone button drawable", e);
                    this.f214b = this.f211a;
                }
            } else {
                this.f214b = this.f211a;
            }
        }
        return this.f214b;
    }

    private ColorStateList a() {
        int[][] iArr = {new int[]{R.attr.state_enabled}};
        int colorForState = this.f210a.getColorForState(this.f212a.getDrawableState(), R.attr.state_enabled);
        return new ColorStateList(iArr, new int[]{Color.argb(70, Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState))});
    }

    private void b() {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        int i = this.f;
        if (i == 1) {
            shapeDrawable.setShape(new RoundRectShape(f208a, null, null));
        } else if (i == 2) {
            shapeDrawable.setShape(new RectShape());
        } else if (i == 3) {
            shapeDrawable.setShape(new OvalShape());
        } else {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtil.setBackgroundDrawable(this.f212a, new RippleDrawable(a(), shapeDrawable, shapeDrawable));
        } else {
            ViewUtil.setBackgroundDrawable(this.f212a, shapeDrawable);
        }
        int i2 = this.c;
        if (i2 == 16777215) {
            this.f212a.getBackground().setColorFilter(this.c, PorterDuff.Mode.CLEAR);
        } else if (i2 == 0) {
            if (this.f219d || this.container.$form().HighContrast()) {
                this.f212a.getBackground().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            } else {
                this.f212a.getBackground().setColorFilter(-3355444, PorterDuff.Mode.SRC_ATOP);
            }
        } else {
            this.f212a.getBackground().setColorFilter(this.c, PorterDuff.Mode.SRC_ATOP);
        }
        this.f212a.invalidate();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "If set, user can tap %type% to cause action.")
    public boolean Enabled() {
        return TextViewUtil.isEnabled(this.f212a);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        TextViewUtil.setEnabled(this.f212a, z);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "If set, %type% text is displayed in bold.")
    public boolean FontBold() {
        return this.f213a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontBold(boolean z) {
        this.f213a = z;
        TextViewUtil.setFontTypeface(this.f212a, this.d, z, this.f218c, this.container.$form());
    }

    @SimpleProperty(description = "Specifies if a visual feedback should be shown  for a %type% that has an image as background.")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ShowFeedback(boolean z) {
        this.f216b = z;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the visual feedback state of the %type%")
    public boolean ShowFeedback() {
        return this.f216b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "If set, %type% text is displayed in italics.")
    public boolean FontItalic() {
        return this.f218c;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FontItalic(boolean z) {
        this.f218c = z;
        TextViewUtil.setFontTypeface(this.f212a, this.d, this.f213a, z, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Point size for %type% text.")
    public float FontSize() {
        return TextViewUtil.getFontSize(this.f212a, this.container.$context());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "14.0", editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void FontSize(float f) {
        if (f == 14.0f && this.container.$form().BigDefaultText()) {
            TextViewUtil.setFontSize(this.f212a, 24.0f);
        } else {
            TextViewUtil.setFontSize(this.f212a, f);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Font family for %type% text.", userVisible = false)
    public int FontTypeface() {
        return this.d;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE)
    public void FontTypeface(int i) {
        this.f222g = i == 5;
        this.d = i;
        TextViewUtil.setFontTypeface(this.f212a, i, this.f213a, this.f218c, this.container.$form());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Text to display on %type%.")
    public String Text() {
        return TextViewUtil.getText(this.f212a);
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Text(String str) {
        if (this.f222g) {
            try {
                TextViewUtil.setText(this.f212a, HtmlEntities.decodeHtmlText("&#x" + str + ";"));
                return;
            } catch (IllegalArgumentException unused) {
                TextViewUtil.setText(this.f212a, str);
                return;
            }
        }
        TextViewUtil.setText(this.f212a, str);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Color for button text.")
    public int TextColor() {
        return this.e;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void TextColor(int i) {
        this.e = i;
        if (i != 0) {
            TextViewUtil.setTextColor(this.f212a, i);
        } else if (this.f219d || this.container.$form().HighContrast()) {
            TextViewUtil.setTextColor(this.f212a, -1);
        } else {
            TextViewUtil.setTextColors(this.f212a, this.f210a);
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
            if (this.f221f) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this.f209a, true) + str));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(this.f209a.getAssets(), str);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(str));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        TextViewUtil.setFontTypeface(this.f212a, typefaceCreateFromFile, this.f213a, this.f218c, this.container.$form());
    }

    @SimpleFunction
    public void PerformClick() {
        this.f212a.performClick();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        click();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            GotFocus();
        } else {
            LostFocus();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return longClick();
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
        this.f212a.setAlpha(Float.parseFloat(str));
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setHighContrast(boolean z) {
        if (this.f217c == null && this.f == 0 && this.c == 0) {
            if (z) {
                ViewUtil.setBackgroundDrawable(this.f212a, null);
                ViewUtil.setBackgroundDrawable(this.f212a, m35a());
                this.f212a.getBackground().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            } else {
                ViewUtil.setBackgroundDrawable(this.f212a, this.f211a);
            }
        }
        if (this.e == 0) {
            if (z) {
                TextViewUtil.setTextColor(this.f212a, -1);
            } else {
                TextViewUtil.setTextColors(this.f212a, this.f210a);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getHighContrast() {
        return this.f219d;
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public void setLargeFont(boolean z) {
        if (TextViewUtil.getFontSize(this.f212a, this.container.$context()) == 24.0d || TextViewUtil.getFontSize(this.f212a, this.container.$context()) == 14.0f) {
            if (z) {
                TextViewUtil.setFontSize(this.f212a, 24.0f);
            } else {
                TextViewUtil.setFontSize(this.f212a, 14.0f);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.AccessibleComponent
    public boolean getLargeFont() {
        return this.f220e;
    }
}
