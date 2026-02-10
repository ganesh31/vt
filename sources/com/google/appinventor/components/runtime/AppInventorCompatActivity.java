package com.google.appinventor.components.runtime;

import android.R;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatCallback;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.PaintUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.theme.IceCreamSandwichThemeHelper;
import com.google.appinventor.components.runtime.util.theme.ThemeHelper;

/* loaded from: classes.dex */
public class AppInventorCompatActivity extends Activity implements AppCompatCallback {
    private static int b;

    /* renamed from: b, reason: collision with other field name */
    private static boolean f142b;

    /* renamed from: a, reason: collision with other field name */
    android.widget.LinearLayout f143a;

    /* renamed from: a, reason: collision with other field name */
    TextView f144a;

    /* renamed from: a, reason: collision with other field name */
    private AppCompatDelegate f145a;
    protected AppBarLayout appBarLayout;
    protected ThemeHelper themeHelper;
    protected Toolbar toolbar;

    /* renamed from: a, reason: collision with other field name */
    private static final String f140a = AppInventorCompatActivity.class.getSimpleName();
    static final int a = PaintUtil.hexStringToInt(ComponentConstants.DEFAULT_PRIMARY_COLOR);

    /* renamed from: a, reason: collision with other field name */
    private static boolean f141a = false;

    /* renamed from: a, reason: collision with other field name */
    private static Theme f139a = Theme.PACKAGED;
    private static boolean c = false;

    public enum Theme {
        PACKAGED,
        MATERIAL,
        MATERIAL_DARK
    }

    public static void setClassicModeFromYail(boolean z) {
    }

    public boolean isRepl() {
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.AppCompatCallback
    public ActionMode onWindowStartingSupportActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.themeHelper = new IceCreamSandwichThemeHelper(this);
        if (f139a != Theme.PACKAGED) {
            a();
        }
        AppCompatDelegate appCompatDelegateCreate = AppCompatDelegate.create(this, this);
        this.f145a = appCompatDelegateCreate;
        appCompatDelegateCreate.onCreate(bundle);
        super.onCreate(bundle);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        this.f143a = linearLayout;
        linearLayout.setOrientation(1);
        setContentView(this.f143a);
        Toolbar toolbar = new Toolbar(this);
        this.toolbar = toolbar;
        toolbar.setLayoutParams(new Toolbar.LayoutParams(-1, -2));
        AppBarLayout appBarLayout = new AppBarLayout(this);
        this.appBarLayout = appBarLayout;
        appBarLayout.setLayoutParams(new AppBarLayout.LayoutParams(-1, -2));
        this.appBarLayout.addView(this.toolbar);
        this.f145a.setSupportActionBar(this.toolbar);
        f142b = this.themeHelper.hasActionBar();
    }

    public final boolean isAppCompatMode() {
        return this.f145a != null;
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.onPostCreate(bundle);
        }
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.onPostResume();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.onStop();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.onDestroy();
        }
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.setTitle(charSequence);
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        android.widget.LinearLayout linearLayout = this.f143a;
        if (view != linearLayout) {
            linearLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            view = this.f143a;
        }
        AppCompatDelegate appCompatDelegate = this.f145a;
        if (appCompatDelegate != null) {
            appCompatDelegate.setContentView(view);
        } else {
            super.setContentView(view);
        }
    }

    public ActionBar getSupportActionBar() {
        Window.Callback callback = getWindow().getCallback();
        try {
            if (this.f145a == null) {
                return null;
            }
            return this.f145a.getSupportActionBar();
        } catch (IllegalStateException unused) {
            this.f145a = null;
            getWindow().setCallback(callback);
            return null;
        }
    }

    public static boolean isEmulator() {
        return Build.PRODUCT.contains("google_sdk") || Build.PRODUCT.equals("sdk") || Build.PRODUCT.contains("sdk_gphone");
    }

    protected static boolean isActionBarEnabled() {
        return f142b;
    }

    protected void setActionBarEnabled(boolean z) {
        f142b = z;
    }

    public static boolean isClassicMode() {
        return f141a;
    }

    protected void setClassicMode(boolean z) {
        if (!isRepl() || SdkLevel.getLevel() < 11) {
            return;
        }
        f141a = z;
    }

    protected static int getPrimaryColor() {
        return b;
    }

    protected void setPrimaryColor(int i) {
        ActionBar supportActionBar = getSupportActionBar();
        int i2 = i == 0 ? a : i;
        if (supportActionBar == null || i2 == b) {
            return;
        }
        b = i2;
        supportActionBar.setBackgroundDrawable(new ColorDrawable(i));
    }

    protected void styleTitleBar() {
        ActionBar supportActionBar = getSupportActionBar();
        Log.d(f140a, "actionBarEnabled = " + f142b);
        Log.d(f140a, "actionBar = " + supportActionBar);
        if (supportActionBar != null) {
            supportActionBar.setBackgroundDrawable(new ColorDrawable(getPrimaryColor()));
            if (f142b) {
                supportActionBar.show();
            } else {
                supportActionBar.hide();
            }
        }
    }

    protected void setAppInventorTheme(Theme theme) {
        if (theme == f139a) {
            return;
        }
        f139a = theme;
        a();
    }

    /* renamed from: com.google.appinventor.components.runtime.AppInventorCompatActivity$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Theme.values().length];
            a = iArr;
            try {
                iArr[Theme.MATERIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Theme.MATERIAL_DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a() {
        Log.d(f140a, "applyTheme " + f139a);
        int i = AnonymousClass1.a[f139a.ordinal()];
        if (i == 1) {
            setTheme(R.style.Theme.DeviceDefault.Light.NoActionBar);
        } else {
            if (i != 2) {
                return;
            }
            setTheme(R.style.Theme.DeviceDefault.NoActionBar);
        }
    }
}
