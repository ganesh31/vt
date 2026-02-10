package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.HorizontalAlignment;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.VerticalAlignment;
import com.google.appinventor.components.runtime.util.AlignmentUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SimpleObject
/* loaded from: classes.dex */
public class HVArrangement extends AndroidViewComponent implements Component, ComponentContainer {
    private static final String b = "HVArrangement";
    private final int a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f601a;

    /* renamed from: a, reason: collision with other field name */
    private Drawable f602a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f603a;

    /* renamed from: a, reason: collision with other field name */
    private ViewGroup f604a;

    /* renamed from: a, reason: collision with other field name */
    private HorizontalAlignment f605a;

    /* renamed from: a, reason: collision with other field name */
    private VerticalAlignment f606a;

    /* renamed from: a, reason: collision with other field name */
    private final LinearLayout f607a;

    /* renamed from: a, reason: collision with other field name */
    private AlignmentUtil f608a;

    /* renamed from: a, reason: collision with other field name */
    private String f609a;

    /* renamed from: a, reason: collision with other field name */
    private List<Component> f610a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f611a;

    /* renamed from: b, reason: collision with other field name */
    private int f612b;

    /* renamed from: b, reason: collision with other field name */
    private Drawable f613b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f614b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private boolean f615c;

    public HVArrangement(ComponentContainer componentContainer, int i, boolean z) {
        super(componentContainer);
        this.f611a = false;
        this.f605a = HorizontalAlignment.Left;
        this.f606a = VerticalAlignment.Top;
        this.f609a = "";
        this.f610a = new ArrayList();
        this.f614b = false;
        this.f615c = false;
        this.f603a = new Handler();
        this.c = 16777215;
        Activity activity$context = componentContainer.$context();
        this.f601a = activity$context;
        this.a = i;
        this.f611a = z;
        LinearLayout linearLayout = new LinearLayout(activity$context, i, 100, 100);
        this.f607a = linearLayout;
        linearLayout.setBaselineAligned(false);
        AlignmentUtil alignmentUtil = new AlignmentUtil(this.f607a);
        this.f608a = alignmentUtil;
        alignmentUtil.setHorizontalAlignment(this.f605a);
        this.f608a.setVerticalAlignment(this.f606a);
        if (!z) {
            Log.d(b, "Setting up frameContainer = FrameLayout()");
            this.f604a = new FrameLayout(this.f601a);
        } else if (i == 0) {
            Log.d(b, "Setting up frameContainer = ScrollView()");
            this.f604a = new ScrollView(this.f601a);
        } else if (i == 1) {
            Log.d(b, "Setting up frameContainer = HorizontalScrollView()");
            this.f604a = new HorizontalScrollView(this.f601a);
        }
        this.f604a.setLayoutParams(new ViewGroup.LayoutParams(100, 100));
        this.f604a.addView(this.f607a.getLayoutManager(), new ViewGroup.LayoutParams(-1, -1));
        this.f613b = getView().getBackground();
        componentContainer.$add(this);
        BackgroundColor(0);
        Clickable(false);
        LongClickable(false);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this.f601a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this.container.$form();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        this.f607a.add(androidViewComponent);
        this.f610a.add(androidViewComponent);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.f610a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(AndroidViewComponent androidViewComponent, int i) {
        setChildWidth(androidViewComponent, i, 0);
    }

    public void setChildWidth(final AndroidViewComponent androidViewComponent, final int i, final int i2) {
        int iWidth = this.container.$form().Width();
        if (iWidth == 0 && i2 < 2) {
            this.f603a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.HVArrangement.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(HVArrangement.b, "(HVArrangement)Width not stable yet... trying again");
                    HVArrangement.this.setChildWidth(androidViewComponent, i, i2 + 1);
                }
            }, 100L);
        }
        if (i <= -1000) {
            Log.d(b, "HVArrangement.setChildWidth(): width = " + i + " parent Width = " + iWidth + " child = " + androidViewComponent);
            i = (iWidth * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastWidth(i);
        if (this.a == 1) {
            ViewUtil.setChildWidthForHorizontalLayout(androidViewComponent.getView(), i);
        } else {
            ViewUtil.setChildWidthForVerticalLayout(androidViewComponent.getView(), i);
        }
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildHeight(final AndroidViewComponent androidViewComponent, final int i) {
        int iHeight = this.container.$form().Height();
        if (iHeight == 0) {
            this.f603a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.HVArrangement.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(HVArrangement.b, "(HVArrangement)Height not stable yet... trying again");
                    HVArrangement.this.setChildHeight(androidViewComponent, i);
                }
            }, 100L);
        }
        if (i <= -1000) {
            i = (iHeight * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastHeight(i);
        if (this.a == 1) {
            ViewUtil.setChildHeightForHorizontalLayout(androidViewComponent.getView(), i);
        } else {
            ViewUtil.setChildHeightForVerticalLayout(androidViewComponent.getView(), i);
        }
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f604a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how contents of the %type% are aligned  horizontally. The choices are: 1 = left aligned, 2 = right aligned,  3 = horizontally centered.  Alignment has no effect if the arrangement's width is automatic.")
    @Options(HorizontalAlignment.class)
    public int AlignHorizontal() {
        return AlignHorizontalAbstract().toUnderlyingValue().intValue();
    }

    public HorizontalAlignment AlignHorizontalAbstract() {
        return this.f605a;
    }

    public void AlignHorizontalAbstract(HorizontalAlignment horizontalAlignment) {
        this.f608a.setHorizontalAlignment(horizontalAlignment);
        this.f605a = horizontalAlignment;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_HORIZONTAL_ALIGNMENT)
    public void AlignHorizontal(@Options(HorizontalAlignment.class) int i) {
        HorizontalAlignment horizontalAlignmentFromUnderlyingValue = HorizontalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (horizontalAlignmentFromUnderlyingValue == null) {
            this.container.$form().dispatchErrorOccurredEvent(this, "HorizontalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_HORIZONTAL_ALIGNMENT, Integer.valueOf(i));
        } else {
            AlignHorizontalAbstract(horizontalAlignmentFromUnderlyingValue);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how the contents of the %type% are aligned  vertically. The choices are: 1 = aligned at the top, 2 = vertically centered, 3 = aligned at the bottom.  Alignment has no effect if the arrangement's height is automatic.")
    @Options(VerticalAlignment.class)
    public int AlignVertical() {
        return AlignVerticalAbstract().toUnderlyingValue().intValue();
    }

    public VerticalAlignment AlignVerticalAbstract() {
        return this.f606a;
    }

    public void AlignVerticalAbstract(VerticalAlignment verticalAlignment) {
        this.f608a.setVerticalAlignment(verticalAlignment);
        this.f606a = verticalAlignment;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_VERTICAL_ALIGNMENT)
    public void AlignVertical(@Options(VerticalAlignment.class) int i) {
        VerticalAlignment verticalAlignmentFromUnderlyingValue = VerticalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (verticalAlignmentFromUnderlyingValue == null) {
            this.container.$form().dispatchErrorOccurredEvent(this, "VerticalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_VERTICAL_ALIGNMENT, Integer.valueOf(i));
        } else {
            AlignVerticalAbstract(verticalAlignmentFromUnderlyingValue);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the background color of the %type%")
    public int BackgroundColor() {
        return this.f612b;
    }

    @SimpleProperty(description = "Specifies the background color of the %type%. The background color will not be visible if an Image is being displayed.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void BackgroundColor(int i) {
        this.f612b = i;
        a();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Image() {
        return this.f609a;
    }

    @SimpleProperty(description = "Specifies the path of the background image for the %type%.  If there is both an Image and a BackgroundColor, only the Image will be visible.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Image(@Asset String str) {
        if (!str.equals(this.f609a) || this.f602a == null) {
            if (str == null) {
                str = "";
            }
            this.f609a = str;
            this.f602a = null;
            if (str.length() > 0) {
                try {
                    this.f602a = MediaUtil.getBitmapDrawable(this.container.$form(), this.f609a);
                } catch (IOException unused) {
                }
            }
            a();
        }
    }

    @SimpleEvent(description = "Layout clicked")
    public void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleEvent(description = "Layout long clicked")
    public void LongClick() {
        EventDispatcher.dispatchEvent(this, "LongClick", new Object[0]);
    }

    private void a() {
        if (this.f602a == null) {
            if (this.f612b == 0) {
                ViewUtil.setBackgroundDrawable(this.f607a.getLayoutManager(), this.f613b);
            } else {
                ViewUtil.setBackgroundDrawable(this.f607a.getLayoutManager(), null);
                this.f607a.getLayoutManager().setBackgroundColor(this.f612b);
            }
        } else {
            ViewUtil.setBackgroundImage(this.f607a.getLayoutManager(), this.f602a);
        }
        if (this.c != 16777215) {
            Drawable background = this.f607a.getLayoutManager().getBackground();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
            this.f607a.getLayoutManager().setBackground(new RippleDrawable(ColorStateList.valueOf(this.c), background, shapeDrawable));
        }
    }

    @SimpleProperty(description = "Specifies whether the layout should be long clickable or not.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void LongClickable(boolean z) {
        this.f615c = z;
        this.f604a.setLongClickable(z);
        if (this.f615c) {
            this.f604a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.appinventor.components.runtime.HVArrangement.3
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    HVArrangement.this.LongClick();
                    return true;
                }
            });
        } else {
            this.f604a.setOnLongClickListener(null);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the layout should be long clickable or not.")
    public boolean LongClickable() {
        return this.f615c;
    }

    @SimpleProperty(description = "Specifies whether the layout should be clickable or not.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Clickable(boolean z) {
        this.f614b = z;
        this.f604a.setClickable(z);
        if (this.f614b) {
            this.f604a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.HVArrangement.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HVArrangement.this.Click();
                }
            });
        } else {
            this.f604a.setOnClickListener(null);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Specifies whether the layout should be clickable or not.")
    public boolean Clickable() {
        return this.f614b;
    }

    @SimpleProperty(description = "Specifies whether the layout should be full clickable or not.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FullClickable(boolean z) {
        this.f607a.setFullClickable(z);
        if (z) {
            this.f607a.getLayoutManager().setClickable(true);
            this.f607a.getLayoutManager().setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.HVArrangement.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HVArrangement.this.Click();
                }
            });
        } else {
            this.f607a.getLayoutManager().setClickable(false);
            this.f607a.getLayoutManager().setOnClickListener(null);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_NONE, editorType = "color")
    public void TouchColor(int i) {
        this.c = i;
        if (i == 16777215) {
            a();
            return;
        }
        Drawable background = this.f607a.getLayoutManager().getBackground();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
        this.f607a.getLayoutManager().setBackground(new RippleDrawable(ColorStateList.valueOf(i), background, shapeDrawable));
    }

    @SimpleProperty(description = "Sets elevation to layout")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = "float")
    public void Elevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f604a.setOutlineProvider(ViewOutlineProvider.PADDED_BOUNDS);
            this.f604a.setElevation(f);
        }
    }

    @SimpleProperty(description = "")
    public float Elevation() {
        return this.f604a.getElevation();
    }
}
