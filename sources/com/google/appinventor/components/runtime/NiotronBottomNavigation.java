package com.google.appinventor.components.runtime;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.io.IOException;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "Bottom navigation view", iconName = "images/bottomnavigation.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = "")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronBottomNavigation extends AndroidViewComponent {
    private static String a = "Bottom Navigation";

    /* renamed from: a, reason: collision with other field name */
    private int f890a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f891a;

    /* renamed from: a, reason: collision with other field name */
    private Context f892a;

    /* renamed from: a, reason: collision with other field name */
    private BottomNavigationView f893a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f894a;
    private int b;
    private int c;
    private int d;

    public NiotronBottomNavigation(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f890a = Component.COLOR_BLUE;
        this.b = Component.COLOR_GRAY;
        this.c = Component.COLOR_BLUE;
        this.d = Component.COLOR_GRAY;
        this.f893a = new BottomNavigationView(componentContainer.$context());
        componentContainer.$add(this);
        this.f894a = componentContainer;
        this.f892a = componentContainer.$context();
        this.f891a = componentContainer.$context();
        Width(-2);
        Height(-1);
        this.f893a.setBackgroundColor(-1);
        c();
        Log.d(a, "Botton nav created");
    }

    @SimpleFunction(description = "Adds a new item")
    public void addItem(String str, @Asset String str2, int i) {
        Log.d(a, "Method called");
        if (str2.length() > 0) {
            try {
                this.f893a.getMenu().add(0, i, 0, str).setIcon(MediaUtil.getBitmapDrawable(this.f894a.$form(), str2));
            } catch (IOException unused) {
            }
        }
    }

    @SimpleFunction(description = "Clears item")
    public void ClearItem(int i) {
        this.f893a.getMenu().removeItem(i);
    }

    @SimpleFunction(description = "Clear all item")
    public void ClearAllItem() {
        this.f893a.getMenu().clear();
    }

    @SimpleProperty(description = "Selected item color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLUE, editorType = "color")
    public void IconSelectedColor(int i) {
        this.f890a = i;
        a();
    }

    @SimpleProperty(description = "Unselected item color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_GRAY, editorType = "color")
    public void IconUnSelectedColor(int i) {
        this.b = i;
        a();
    }

    @SimpleProperty(description = "Title selected color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLUE, editorType = "color")
    public void TitleSelectedColor(int i) {
        this.c = i;
        b();
    }

    @SimpleProperty(description = "Title unselected color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_GRAY, editorType = "color")
    public void TitleUnSelectedColor(int i) {
        this.d = i;
        b();
    }

    @SimpleProperty(description = "Ripple color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_BLUE, editorType = "color")
    public void RippleColor(int i) {
        this.f893a.setItemRippleColor(new ColorStateList(new int[][]{new int[]{-16842912}}, new int[]{i}));
    }

    @SimpleProperty(description = "Set the background color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void BackgroundColor(int i) {
        this.f893a.setBackgroundColor(i);
    }

    @SimpleProperty(description = "Select item")
    public void SelectItem(int i) {
        this.f893a.setSelectedItemId(i);
    }

    @SimpleEvent(description = "On item selected")
    public void OnItemSelected(String str) {
        EventDispatcher.dispatchEvent(this, "OnItemSelected", str);
    }

    @SimpleEvent(description = "On item re selected")
    public void OnItemReSelected(String str) {
        EventDispatcher.dispatchEvent(this, "OnItemReSelected", str);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f893a;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Width(int i) {
        if (i == -1) {
            i = -2;
        }
        super.Width(i);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Height(int i) {
        if (i == -1) {
            i = -1;
        }
        super.Height(i);
    }

    private void a() {
        this.f893a.setItemIconTintList(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{this.b, this.f890a}));
    }

    private void b() {
        this.f893a.setItemTextColor(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{this.d, this.c}));
    }

    private void c() {
        this.f893a.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.google.appinventor.components.runtime.NiotronBottomNavigation.1
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public boolean onNavigationItemSelected(MenuItem menuItem) {
                NiotronBottomNavigation.this.OnItemSelected(menuItem.getTitle().toString());
                return true;
            }
        });
        this.f893a.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.google.appinventor.components.runtime.NiotronBottomNavigation.2
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemReselectedListener
            public void onNavigationItemReselected(MenuItem menuItem) {
                NiotronBottomNavigation.this.OnItemReSelected(menuItem.getTitle().toString());
            }
        });
    }
}
