package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.AlignmentUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@DesignerComponent(category = ComponentCategory.LAYOUT, description = "A layout with ability to refresh on drag from top", iconName = "images/swiperefreshlayout.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NiotronSwipeRefreshLayout extends AndroidViewComponent implements Component, ComponentContainer {
    private static final String b = "MockSwipeRefreshLayout";
    private final int a;

    /* renamed from: a, reason: collision with other field name */
    private final Activity f1263a;

    /* renamed from: a, reason: collision with other field name */
    private Drawable f1264a;

    /* renamed from: a, reason: collision with other field name */
    private final Handler f1265a;

    /* renamed from: a, reason: collision with other field name */
    private SwipeRefreshLayout f1266a;

    /* renamed from: a, reason: collision with other field name */
    private final LinearLayout f1267a;

    /* renamed from: a, reason: collision with other field name */
    private AlignmentUtil f1268a;

    /* renamed from: a, reason: collision with other field name */
    private String f1269a;

    /* renamed from: a, reason: collision with other field name */
    private List<Component> f1270a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1271a;

    /* renamed from: b, reason: collision with other field name */
    private int f1272b;

    /* renamed from: b, reason: collision with other field name */
    private Drawable f1273b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    public NiotronSwipeRefreshLayout(ComponentContainer componentContainer) throws IllegalArgumentException {
        super(componentContainer);
        this.f1271a = false;
        this.f1270a = new ArrayList();
        this.f1269a = "";
        this.f1265a = new Handler();
        this.e = 5;
        this.f = 5;
        this.g = 5;
        this.h = 5;
        this.i = 1;
        Activity activity$context = componentContainer.$context();
        this.f1263a = activity$context;
        this.a = 0;
        LinearLayout linearLayout = new LinearLayout(activity$context, 0, 100, 100);
        this.f1267a = linearLayout;
        linearLayout.setBaselineAligned(false);
        AlignmentUtil alignmentUtil = new AlignmentUtil(this.f1267a);
        this.f1268a = alignmentUtil;
        this.f1272b = 1;
        this.c = 1;
        alignmentUtil.setHorizontalAlignment(1);
        this.f1268a.setVerticalAlignment(this.c);
        SwipeRefreshLayout swipeRefreshLayout = new SwipeRefreshLayout(this.f1263a);
        this.f1266a = swipeRefreshLayout;
        swipeRefreshLayout.setLayoutParams(new ViewGroup.LayoutParams(100, 100));
        this.f1266a.addView(this.f1267a.getLayoutManager(), new ViewGroup.LayoutParams(-1, -1));
        this.f1273b = getView().getBackground();
        componentContainer.$add(this);
        BackgroundColor(0);
        a();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this.f1263a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this.container.$form();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        this.f1267a.add(androidViewComponent);
        this.f1270a.add(androidViewComponent);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(AndroidViewComponent androidViewComponent, int i) {
        setChildWidth(androidViewComponent, i, 0);
    }

    public void setChildWidth(final AndroidViewComponent androidViewComponent, final int i, final int i2) {
        int iWidth = this.container.$form().Width();
        if (iWidth == 0 && i2 < 2) {
            this.f1265a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronSwipeRefreshLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(NiotronSwipeRefreshLayout.b, "(HVArrangement)Width not stable yet... trying again");
                    NiotronSwipeRefreshLayout.this.setChildWidth(androidViewComponent, i, i2 + 1);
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
            this.f1265a.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.NiotronSwipeRefreshLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(NiotronSwipeRefreshLayout.b, "(HVArrangement)Height not stable yet... trying again");
                    NiotronSwipeRefreshLayout.this.setChildHeight(androidViewComponent, i);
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

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.f1270a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1266a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how contents of the %type% are aligned  horizontally. The choices are: 1 = left aligned, 2 = right aligned,  3 = horizontally centered.  Alignment has no effect if the arrangement's width is automatic.")
    public int AlignHorizontal() {
        return this.f1272b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_HORIZONTAL_ALIGNMENT)
    public void AlignHorizontal(int i) {
        try {
            this.f1268a.setHorizontalAlignment(i);
            this.f1272b = i;
        } catch (IllegalArgumentException unused) {
            this.container.$form().dispatchErrorOccurredEvent(this, "HorizontalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_HORIZONTAL_ALIGNMENT, Integer.valueOf(i));
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how the contents of the %type% are aligned  vertically. The choices are: 1 = aligned at the top, 2 = vertically centered, 3 = aligned at the bottom.  Alignment has no effect if the arrangement's height is automatic.")
    public int AlignVertical() {
        return this.c;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_VERTICAL_ALIGNMENT)
    public void AlignVertical(int i) {
        try {
            this.f1268a.setVerticalAlignment(i);
            this.c = i;
        } catch (IllegalArgumentException unused) {
            this.container.$form().dispatchErrorOccurredEvent(this, "VerticalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_VERTICAL_ALIGNMENT, Integer.valueOf(i));
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Returns the background color of the %type%")
    public int BackgroundColor() {
        return this.d;
    }

    @SimpleProperty(description = "Specifies the background color of the %type%. The background color will not be visible if an Image is being displayed.")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DEFAULT, editorType = "color")
    public void BackgroundColor(int i) {
        this.d = i;
        b();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Image() {
        return this.f1269a;
    }

    @SimpleProperty(description = "Specifies the path of the background image for the %type%.  If there is both an Image and a BackgroundColor, only the Image will be visible.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Image(String str) {
        if (!str.equals(this.f1269a) || this.f1264a == null) {
            if (str == null) {
                str = "";
            }
            this.f1269a = str;
            this.f1264a = null;
            if (str.length() > 0) {
                try {
                    this.f1264a = MediaUtil.getBitmapDrawable(this.container.$form(), this.f1269a);
                } catch (IOException unused) {
                }
            }
            b();
        }
    }

    @SimpleProperty(description = "Sets if the layout is enabled or not")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Enabled(boolean z) {
        this.f1266a.setEnabled(z);
        b();
    }

    @SimpleProperty(description = "")
    public boolean Enabled() {
        return this.f1266a.isEnabled();
    }

    @SimpleProperty(description = "")
    public void Refreshing(boolean z) {
        this.f1266a.setRefreshing(z);
        b();
    }

    @SimpleProperty(description = "")
    public boolean Refreshing() {
        return this.f1266a.isRefreshing();
    }

    @SimpleProperty(description = "")
    public void NestedScrolling(boolean z) {
        this.f1266a.setNestedScrollingEnabled(z);
        b();
    }

    @SimpleProperty(description = "")
    public boolean NestedScrolling() {
        return this.f1266a.isNestedScrollingEnabled();
    }

    @SimpleProperty(description = "")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLUE, editorType = "color")
    public void RefreshBarBackGroundColor(int i) {
        this.f1266a.setProgressBackgroundColorSchemeColor(i);
    }

    @SimpleEvent(description = "")
    public void OnPageRefresh() {
        EventDispatcher.dispatchEvent(this, "OnPageRefresh", new Object[0]);
    }

    private void a() {
        this.f1266a.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.google.appinventor.components.runtime.NiotronSwipeRefreshLayout.3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                NiotronSwipeRefreshLayout.this.OnPageRefresh();
            }
        });
    }

    private void b() {
        if (this.f1264a == null) {
            if (this.d == 0) {
                ViewUtil.setBackgroundDrawable(this.f1267a.getLayoutManager(), this.f1273b);
                return;
            } else {
                ViewUtil.setBackgroundDrawable(this.f1267a.getLayoutManager(), null);
                this.f1267a.getLayoutManager().setBackgroundColor(this.d);
                return;
            }
        }
        ViewUtil.setBackgroundImage(this.f1267a.getLayoutManager(), this.f1264a);
    }
}
