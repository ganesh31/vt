package com.google.appinventor.components.runtime;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;

@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "A Slider is a progress bar that adds a draggable thumb. You can touch the thumb and drag left or right to set the slider thumb position. As the Slider thumb is dragged, it will trigger the PositionChanged event, reporting the position of the Slider thumb. The reported position of the Slider thumb can be used to dynamically update another component attribute, such as the font size of a TextBox or the radius of a Ball.", version = 2)
@SimpleObject
/* loaded from: classes.dex */
public class Slider extends AndroidViewComponent implements SeekBar.OnSeekBarChangeListener {
    private static final String a = "Slider";

    /* renamed from: a, reason: collision with other field name */
    private static final boolean f1503a = false;
    private static final String b = "&HFF888888";
    private static final int c = -7829368;

    /* renamed from: c, reason: collision with other field name */
    private static final String f1504c = "&HFFFFC800";
    private static final int d = -14336;

    /* renamed from: a, reason: collision with other field name */
    private float f1505a;

    /* renamed from: a, reason: collision with other field name */
    private int f1506a;

    /* renamed from: a, reason: collision with other field name */
    private final SeekBar f1507a;

    /* renamed from: b, reason: collision with other field name */
    private float f1508b;

    /* renamed from: b, reason: collision with other field name */
    private int f1509b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1510b;

    /* renamed from: c, reason: collision with other field name */
    private float f1511c;
    public final boolean referenceGetThumb;

    private class a {
        private a() {
        }

        public void getThumb(int i) {
            Slider.this.f1507a.getThumb().mutate().setAlpha(i);
        }
    }

    public Slider(ComponentContainer componentContainer) {
        super(componentContainer);
        this.referenceGetThumb = SdkLevel.getLevel() >= 16;
        this.f1507a = new SeekBar(componentContainer.$context());
        if (SdkLevel.getLevel() >= 21) {
            this.f1507a.setSplitTrack(false);
        }
        this.f1509b = -14336;
        this.f1506a = -7829368;
        a();
        componentContainer.$add(this);
        this.f1505a = 10.0f;
        this.f1508b = 50.0f;
        this.f1511c = 30.0f;
        this.f1510b = true;
        this.f1507a.setOnSeekBarChangeListener(this);
        this.f1507a.setMax(100);
        b();
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1507a.setProgressTintList(ColorStateList.valueOf(this.f1509b));
            if (Build.VERSION.SDK_INT >= 22 || !(this.f1507a.getProgressDrawable() instanceof StateListDrawable)) {
                this.f1507a.setProgressBackgroundTintList(ColorStateList.valueOf(this.f1506a));
                this.f1507a.setProgressBackgroundTintMode(PorterDuff.Mode.MULTIPLY);
                return;
            }
            StateListDrawable stateListDrawable = (StateListDrawable) this.f1507a.getProgressDrawable();
            if (stateListDrawable.getCurrent() instanceof LayerDrawable) {
                Drawable drawableFindDrawableByLayerId = ((LayerDrawable) stateListDrawable.getCurrent()).findDrawableByLayerId(R.id.background);
                drawableFindDrawableByLayerId.setTintList(ColorStateList.valueOf(this.f1506a));
                drawableFindDrawableByLayerId.setTintMode(PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) this.f1507a.getProgressDrawable();
        layerDrawable.setColorFilter(this.f1506a, PorterDuff.Mode.SRC);
        layerDrawable.findDrawableByLayerId(R.id.progress).setColorFilter(this.f1509b, PorterDuff.Mode.SRC);
    }

    private void b() {
        float f = this.f1511c;
        float f2 = this.f1505a;
        this.f1507a.setProgress((int) (((f - f2) / (this.f1508b - f2)) * 100.0f));
    }

    @SimpleProperty(description = "Sets whether or not to display the slider thumb.", userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ThumbEnabled(boolean z) {
        this.f1510b = z;
        int i = z ? 255 : 0;
        if (this.referenceGetThumb) {
            new a().getThumb(i);
        }
        this.f1507a.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.appinventor.components.runtime.Slider.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return !Slider.this.f1510b;
            }
        });
    }

    @SimpleProperty(description = "Sets color of the slider thumb.", userVisible = true)
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLUE, editorType = "color")
    public void ThumbColor(int i) {
        this.f1507a.getThumb().setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns whether or not the slider thumb is being be shown", userVisible = true)
    public boolean ThumbEnabled() {
        return this.f1510b;
    }

    @SimpleProperty(description = "Sets the position of the slider thumb. If this value is greater than MaxValue, then it will be set to same value as MaxValue. If this value is less than MinValue, then it will be set to same value as MinValue.", userVisible = true)
    @DesignerProperty(defaultValue = "30.0", editorType = "float")
    public void ThumbPosition(float f) {
        this.f1511c = Math.max(Math.min(f, this.f1508b), this.f1505a);
        b();
        PositionChanged(this.f1511c);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the position of slider thumb", userVisible = true)
    public float ThumbPosition() {
        return this.f1511c;
    }

    @SimpleProperty(description = "Sets the minimum value of slider.  Changing the minimum value also resets Thumbposition to be halfway between the (new) minimum and the maximum. If the new minimum is greater than the current maximum, then minimum and maximum will both be set to this value.  Setting MinValue resets the thumb position to halfway between MinValue and MaxValue and signals the PositionChanged event.", userVisible = true)
    @DesignerProperty(defaultValue = "10.0", editorType = "float")
    public void MinValue(float f) {
        this.f1505a = f;
        float fMax = Math.max(f, this.f1508b);
        this.f1508b = fMax;
        ThumbPosition((this.f1505a + fMax) / 2.0f);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the value of slider min value.", userVisible = true)
    public float MinValue() {
        return this.f1505a;
    }

    @SimpleProperty(description = "Sets the maximum value of slider.  Changing the maximum value also resets Thumbposition to be halfway between the minimum and the (new) maximum. If the new maximum is less than the current minimum, then minimum and maximum will both be set to this value.  Setting MaxValue resets the thumb position to halfway between MinValue and MaxValue and signals the PositionChanged event.", userVisible = true)
    @DesignerProperty(defaultValue = "50.0", editorType = "float")
    public void MaxValue(float f) {
        this.f1508b = f;
        float fMin = Math.min(f, this.f1505a);
        this.f1505a = fMin;
        ThumbPosition((fMin + this.f1508b) / 2.0f);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the slider max value.", userVisible = true)
    public float MaxValue() {
        return this.f1508b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The color of slider to the left of the thumb.")
    public int ColorLeft() {
        return this.f1509b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "&HFFFFC800", editorType = "color")
    public void ColorLeft(int i) {
        this.f1509b = i;
        a();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The color of slider to the right of the thumb.")
    public int ColorRight() {
        return this.f1506a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "&HFF888888", editorType = "color")
    public void ColorRight(int i) {
        this.f1506a = i;
        a();
    }

    @SimpleProperty(description = "Set thumb image of the slider", userVisible = true)
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void ThumbImage(String str) {
        try {
            this.f1507a.setThumb(MediaUtil.getBitmapDrawable(this.container.$form(), str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1507a;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        float f = this.f1508b;
        float f2 = this.f1505a;
        float f3 = (((f - f2) * i) / 100.0f) + f2;
        this.f1511c = f3;
        PositionChanged(f3);
    }

    @SimpleEvent
    public void PositionChanged(float f) {
        EventDispatcher.dispatchEvent(this, "PositionChanged", Float.valueOf(f));
    }

    @SimpleEvent
    public void TouchUp() {
        EventDispatcher.dispatchEvent(this, "TouchUp", new Object[0]);
    }

    @SimpleEvent
    public void TouchDown() {
        EventDispatcher.dispatchEvent(this, "TouchDown", new Object[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        TouchDown();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        TouchUp();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    public int Height() {
        return getView().getHeight();
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    public void Height(int i) {
        this.container.setChildHeight(this, i);
    }
}
