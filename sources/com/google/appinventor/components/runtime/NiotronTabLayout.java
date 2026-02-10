package com.google.appinventor.components.runtime;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.MediaUtil;
import java.io.IOException;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "A new component ", iconName = "images/niotronTabLayout.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronTabLayout extends AndroidViewComponent {
    private static final String a = "NiotronTabLayout";

    /* renamed from: a, reason: collision with other field name */
    private int f1278a;

    /* renamed from: a, reason: collision with other field name */
    private TabLayout f1279a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1280a;
    private int b;

    public NiotronTabLayout(ComponentContainer componentContainer) throws Resources.NotFoundException {
        super(componentContainer);
        this.f1278a = Color.parseColor("#6200EE");
        this.b = Component.COLOR_DKGRAY;
        this.f1280a = componentContainer;
        TabLayout tabLayout = new TabLayout(componentContainer.$context());
        this.f1279a = tabLayout;
        tabLayout.setTabTextColors(this.b, this.f1278a);
        componentContainer.$add(this);
        a();
        IndicatorColor(Component.COLOR_MAGENTA);
    }

    private void a() {
        this.f1279a.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.google.appinventor.components.runtime.NiotronTabLayout.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                NiotronTabLayout.this.Selected(tab.getPosition() + 1);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                NiotronTabLayout.this.ReSelected(tab.getPosition() + 1);
            }
        });
    }

    @SimpleEvent(description = "Invoked when tab item re-selected")
    public void ReSelected(int i) {
        EventDispatcher.dispatchEvent(this, "ReSelected", Integer.valueOf(i));
    }

    @SimpleEvent(description = "Invoked when tab item selected")
    public void Selected(int i) {
        EventDispatcher.dispatchEvent(this, "Selected", Integer.valueOf(i));
    }

    @SimpleProperty(description = "Adds tab item button with text", userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void TabNames(String str) throws Resources.NotFoundException {
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split(",");
        Log.d(a, strArrSplit.toString());
        if (strArrSplit.length < 1) {
            Log.d(a, "Length is less than 1");
            return;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (this.f1279a.getTabAt(i) == null) {
                this.f1279a.addView(new TabItem(this.f1280a.$context()), i);
                Log.d(a, "Tab created");
            }
            this.f1279a.getTabAt(i).setText(strArrSplit[i]);
            Log.d(a, "Tab text set to " + strArrSplit[i]);
        }
    }

    @SimpleProperty(description = "Adds tab item button with icon", userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void TabIcons(String str) throws Resources.NotFoundException {
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split(",");
        Log.d(a, strArrSplit.toString());
        if (strArrSplit.length < 1) {
            Log.d(a, "Tab icons length is less than 1");
            return;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (this.f1279a.getTabAt(i) == null) {
                this.f1279a.addView(new TabItem(this.f1280a.$context()), i);
                Log.d(a, "Tab (icon) created");
            }
            try {
                BitmapDrawable bitmapDrawable = MediaUtil.getBitmapDrawable(this.f1280a.$form(), strArrSplit[i]);
                this.f1279a.getTabAt(i).setIcon(bitmapDrawable);
                StringBuilder sb = new StringBuilder();
                sb.append("Tab icon set ");
                sb.append(bitmapDrawable);
                Log.d(a, sb.toString() == null ? "null" : "ok");
            } catch (IOException unused) {
                throw new YailRuntimeError("TabLayout", "Icon not found, please check asset name properly");
            }
        }
    }

    @SimpleFunction(description = "Adds a tab item with text and icon")
    public void AddTab(String str, @Asset String str2, int i) throws Resources.NotFoundException {
        if (i <= 0) {
            throw new YailRuntimeError("TabLayout", "Index Should Be Greater Than 0 in Add Tab Block");
        }
        int i2 = i - 1;
        this.f1279a.addView(new TabItem(this.f1280a.$context()), i2);
        this.f1279a.getTabAt(i2).setText(str);
        if (str2.isEmpty()) {
            return;
        }
        try {
            this.f1279a.getTabAt(i2).setIcon(MediaUtil.getBitmapDrawable(this.f1280a.$form(), str2));
        } catch (IOException unused) {
            throw new YailRuntimeError("TabLayout", "Icon not found, please check asset name properly");
        }
    }

    @SimpleFunction(description = "Connect View Pager With Tab View")
    public void ConnectViewPager(NiotronViewPager niotronViewPager) throws Resources.NotFoundException {
        this.f1279a.setupWithViewPager((ViewPager) niotronViewPager.getView());
    }

    @SimpleFunction(description = "Remove All Tabs")
    public void RemoveAllTabs() throws Resources.NotFoundException {
        this.f1279a.removeAllTabs();
    }

    @SimpleProperty(description = "Selected indicator color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_MAGENTA, editorType = "color")
    public void IndicatorColor(int i) {
        this.f1279a.setSelectedTabIndicatorColor(i);
    }

    @SimpleProperty(description = "Selected text color")
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_COLOR, editorType = "color")
    public void SelectedTextColor(int i) throws Resources.NotFoundException {
        this.f1278a = i;
        this.f1279a.setTabTextColors(this.b, i);
    }

    @SimpleProperty(description = "Background color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void BackgroundColor(int i) {
        this.f1279a.setBackgroundColor(i);
    }

    @SimpleProperty(description = "Text color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_DKGRAY, editorType = "color")
    public void TextColor(int i) throws Resources.NotFoundException {
        this.b = i;
        this.f1279a.setTabTextColors(i, this.f1278a);
    }

    @SimpleProperty(description = "Show Full Width Tab")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void FullWidthTab(boolean z) {
        this.f1279a.setTabIndicatorFullWidth(z);
    }

    @SimpleProperty(description = "Scrollable Tab View")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Scrollable(boolean z) {
        this.f1279a.setTabMode(!z ? 1 : 0);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1279a;
    }
}
