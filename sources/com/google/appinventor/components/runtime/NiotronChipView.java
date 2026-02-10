package com.google.appinventor.components.runtime;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.io.IOException;

@DesignerComponent(category = ComponentCategory.INTERNAL, description = "A new component ", iconName = "images/niotronChipView.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronChipView extends AndroidViewComponent {
    private static final String a = "NiotronChipView";

    /* renamed from: a, reason: collision with other field name */
    private float f934a;

    /* renamed from: a, reason: collision with other field name */
    private int f935a;

    /* renamed from: a, reason: collision with other field name */
    private ColorStateList f936a;

    /* renamed from: a, reason: collision with other field name */
    private Chip f937a;
    private float b;

    /* renamed from: b, reason: collision with other field name */
    private int f938b;

    /* renamed from: b, reason: collision with other field name */
    private ColorStateList f939b;

    /* renamed from: b, reason: collision with other field name */
    private String f940b;
    private float c;

    /* renamed from: c, reason: collision with other field name */
    private int f941c;

    /* renamed from: c, reason: collision with other field name */
    private ColorStateList f942c;

    /* renamed from: c, reason: collision with other field name */
    private String f943c;
    private int d;

    /* renamed from: d, reason: collision with other field name */
    private ColorStateList f944d;

    /* renamed from: d, reason: collision with other field name */
    private String f945d;
    private int e;

    /* renamed from: e, reason: collision with other field name */
    private String f946e;

    public NiotronChipView(ComponentContainer componentContainer) throws IllegalAccessException, IllegalArgumentException {
        super(componentContainer);
        this.f935a = 0;
        this.f940b = Component.CHIP_TYPE_ACTION;
        LayoutInflater layoutInflater = (LayoutInflater) componentContainer.$context().getSystemService("layout_inflater");
        try {
            int i = Class.forName("com.google.android.material.R$layout").getField("niotronchip1").getInt(null);
            this.f935a = i;
            this.f937a = (Chip) layoutInflater.inflate(i, (ViewGroup) null);
            componentContainer.$add(this);
            Log.d(a, "Component Created");
        } catch (Exception e) {
            throw new YailRuntimeError(e.getMessage().toString(), "Error");
        }
    }

    @SimpleProperty(description = "Set the chip type", userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_CHIP_TYPE)
    public void ChipType(String str) throws IllegalAccessException, IllegalArgumentException {
        this.f940b = str;
        a();
    }

    @SimpleProperty(description = "Sets the icon")
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Icon(String str) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting Icon");
        this.f943c = str;
        a();
    }

    @SimpleProperty(description = "Sets chip text")
    @DesignerProperty(defaultValue = "Chip", editorType = "string")
    public void Text(String str) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting Text");
        this.f945d = str;
        a();
    }

    @SimpleProperty(description = "Sets chip radius")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void Radius(float f) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting Radius");
        this.f934a = f;
        a();
    }

    @SimpleFunction(description = "Sets the chip text color")
    public void TextColor(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting text color");
        this.f936a = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i2, i});
        a();
    }

    @SimpleFunction(description = "Sets stroke color")
    public void StrokeColor(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting stroke color");
        this.f939b = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i2, i});
        a();
    }

    @SimpleProperty(description = "Sets stroke size")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void StrokeSize(float f) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting stroke size");
        this.b = f;
        a();
    }

    @SimpleProperty(description = "Set close icon")
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void CloseIcon(String str) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting close icon");
        this.f946e = str;
        a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void ChipIconPaddingStart(int i) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip icon start padding");
        this.f938b = i;
        a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void ChipIconPaddingEnd(int i) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip icon end padding");
        this.f941c = i;
        a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void ChipCloseIconPaddingStart(int i) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip close icon start padding");
        this.d = i;
        a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void ChipCloseIconPaddingEnd(int i) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip close icon end padding");
        this.e = i;
        a();
    }

    @SimpleFunction(description = "Sets chip padding")
    public void ChipIconPadding(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip icon padding");
        this.f938b = i;
        this.f941c = i;
        a();
    }

    @SimpleFunction(description = "Sets chip close icon padding")
    public void ChipCloseIconPadding(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip close icon padding");
        this.d = i;
        this.e = i2;
        a();
    }

    @SimpleProperty(description = "Sets chip icon size")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public void IconSize(float f) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting chip icon size");
        this.c = f;
        a();
    }

    @SimpleFunction(description = "Sets chip icon size")
    public void IconColor(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting icon color");
        this.f942c = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i2, i});
        a();
    }

    @SimpleFunction(description = "Sets close icon size")
    public void CloseIconColor(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        Log.d(a, "Setting close icon color");
        this.f944d = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i2, i});
        a();
    }

    @SimpleFunction(description = "Check if the particular chip is checked")
    public boolean isChecked() {
        return this.f937a.isChecked();
    }

    @SimpleEvent(description = "Close icon clicked")
    public void CloseButtonClicked() {
        Log.d(a, "CloseButtonClicked invoked");
        EventDispatcher.dispatchEvent(this, "CloseButtonClicked", new Object[0]);
    }

    @SimpleEvent(description = "Chip clicked")
    public void Clicked() {
        Log.d(a, "Clicked");
        EventDispatcher.dispatchEvent(this, "Clicked", new Object[0]);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f937a;
    }

    private void a() throws IllegalAccessException, IllegalArgumentException {
        BitmapDrawable bitmapDrawable;
        String str = this.f940b;
        if (str == Component.CHIP_TYPE_ACTION) {
            Log.d(a, "Chip Type 1");
            LayoutInflater layoutInflater = (LayoutInflater) this.container.$context().getSystemService("layout_inflater");
            try {
                int i = Class.forName("com.google.android.material.R$layout").getField("niotronchip1").getInt(null);
                this.f935a = i;
                this.f937a = (Chip) layoutInflater.inflate(i, (ViewGroup) null);
            } catch (Exception e) {
                throw new YailRuntimeError(e.getMessage().toString(), "Error");
            }
        } else if (str == Component.CHIP_TYPE_FILTER) {
            Log.d(a, "Chip Type 2");
            LayoutInflater layoutInflater2 = (LayoutInflater) this.container.$context().getSystemService("layout_inflater");
            try {
                int i2 = Class.forName("com.google.android.material.R$layout").getField("niotronchip2").getInt(null);
                this.f935a = i2;
                Chip chip = (Chip) layoutInflater2.inflate(i2, (ViewGroup) null);
                this.f937a = chip;
                chip.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronChipView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NiotronChipView.this.Clicked();
                    }
                });
            } catch (Exception e2) {
                throw new YailRuntimeError(e2.getMessage().toString(), "Error");
            }
        } else if (str == Component.CHIP_TYPE_ENTRY) {
            Log.d(a, "Chip Type 3");
            LayoutInflater layoutInflater3 = (LayoutInflater) this.container.$context().getSystemService("layout_inflater");
            try {
                int i3 = Class.forName("com.google.android.material.R$layout").getField("niotronchip4").getInt(null);
                this.f935a = i3;
                this.f937a = (Chip) layoutInflater3.inflate(i3, (ViewGroup) null);
            } catch (Exception e3) {
                throw new YailRuntimeError(e3.getMessage().toString(), "Error");
            }
        } else if (str == "4") {
            Log.d(a, "Chip Type 4");
            LayoutInflater layoutInflater4 = (LayoutInflater) this.container.$context().getSystemService("layout_inflater");
            try {
                int i4 = Class.forName("com.google.android.material.R$layout").getField("niotronchip3").getInt(null);
                this.f935a = i4;
                Chip chip2 = (Chip) layoutInflater4.inflate(i4, (ViewGroup) null);
                this.f937a = chip2;
                chip2.setCheckable(false);
                this.f937a.setClickable(false);
            } catch (Exception e4) {
                throw new YailRuntimeError(e4.getMessage().toString(), "Error");
            }
        } else {
            throw new YailRuntimeError("Unsupported chip type", "Unknown Chip Type Error" + this.f940b);
        }
        if (this.f943c == "") {
            this.f937a.setChipIcon(null);
        } else {
            try {
                this.f937a.setChipIcon(MediaUtil.getBitmapDrawable(this.container.$form(), this.f943c));
            } catch (IOException unused) {
                throw new YailRuntimeError("No such asset found", "Error");
            }
        }
        if (this.f943c == "") {
            this.f937a.setCloseIcon(null);
            bitmapDrawable = null;
        } else {
            try {
                bitmapDrawable = MediaUtil.getBitmapDrawable(this.container.$form(), this.f943c);
                this.f937a.setCloseIcon(bitmapDrawable);
            } catch (IOException unused2) {
                throw new YailRuntimeError("No such asset found", "Error");
            }
        }
        if (bitmapDrawable != null) {
            this.f937a.setOnCloseIconClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.NiotronChipView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NiotronChipView.this.CloseButtonClicked();
                }
            });
        } else {
            this.f937a.setOnCloseIconClickListener(null);
        }
        if (this.f937a == null) {
            Log.d(a, "Chip is null");
            throw new YailRuntimeError(a, "Chip is null");
        }
        Log.d(a, "Chip is okey");
        this.f937a.setText(this.f945d);
        this.f937a.setChipCornerRadius(this.f934a);
        this.f937a.setTextColor(this.f936a);
        this.f937a.setChipStrokeColor(this.f939b);
        this.f937a.setChipStrokeWidth(this.b);
        this.f937a.setIconStartPadding(this.f938b);
        this.f937a.setIconEndPadding(this.f941c);
        this.f937a.setCloseIconStartPadding(this.d);
        this.f937a.setCloseIconEndPadding(this.e);
        this.f937a.setChipIconSize(this.c);
        this.f937a.setChipIconTint(this.f942c);
        this.f937a.setCloseIconTint(this.f944d);
    }
}
