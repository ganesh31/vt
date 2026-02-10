package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.view.View;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ViewUtil;
import java.util.ArrayList;
import java.util.List;

@DesignerComponent(category = ComponentCategory.LAYOUT, description = "<p>A formatting element in which to place components that should be displayed in tabular form.</p>", version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class TableArrangement extends AndroidViewComponent implements Component, ComponentContainer {
    private final Activity a;

    /* renamed from: a, reason: collision with other field name */
    private final TableLayout f1603a;

    /* renamed from: a, reason: collision with other field name */
    private List<Component> f1604a;

    public TableArrangement(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1604a = new ArrayList();
        Activity activity$context = componentContainer.$context();
        this.a = activity$context;
        this.f1603a = new TableLayout(activity$context, 2, 2);
        componentContainer.$add(this);
    }

    @SimpleProperty(userVisible = false)
    public int Columns() {
        return this.f1603a.m206a();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_FILTER, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void Columns(int i) {
        this.f1603a.a(i);
    }

    @SimpleProperty(userVisible = false)
    public int Rows() {
        return this.f1603a.m207b();
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_FILTER, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void Rows(int i) {
        this.f1603a.b(i);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this.a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this.container.$form();
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        this.f1603a.add(androidViewComponent);
        this.f1604a.add(androidViewComponent);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.f1604a;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(AndroidViewComponent androidViewComponent, int i) {
        System.err.println("TableArrangment.setChildWidth: width = " + i + " component = " + androidViewComponent);
        if (i <= -1000) {
            int iWidth = this.container.$form().Width();
            if (iWidth <= -1000 || iWidth > 0) {
                System.err.println("%%TableArrangement.setChildWidth(): width = " + i + " parent Width = " + iWidth + " child = " + androidViewComponent);
                i = (iWidth * (-(i + 1000))) / 100;
            } else {
                i = -1;
            }
        }
        androidViewComponent.setLastWidth(i);
        ViewUtil.setChildWidthForTableLayout(androidViewComponent.getView(), i);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildHeight(AndroidViewComponent androidViewComponent, int i) {
        if (i <= -1000) {
            int iHeight = this.container.$form().Height();
            i = (iHeight <= -1000 || iHeight > 0) ? (iHeight * (-(i + 1000))) / 100 : -1;
        }
        androidViewComponent.setLastHeight(i);
        ViewUtil.setChildHeightForTableLayout(androidViewComponent.getView(), i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1603a.getLayoutManager();
    }
}
