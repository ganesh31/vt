package com.google.appinventor.components.runtime;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.appinventor.components.annotations.Asset;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.FileScope;
import com.google.appinventor.components.common.HorizontalAlignment;
import com.google.appinventor.components.common.Permission;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.ScreenAnimation;
import com.google.appinventor.components.common.ScreenOrientation;
import com.google.appinventor.components.common.VerticalAlignment;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.collect.Lists;
import com.google.appinventor.components.runtime.collect.Maps;
import com.google.appinventor.components.runtime.collect.Sets;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.multidex.MultiDex;
import com.google.appinventor.components.runtime.util.AlignmentUtil;
import com.google.appinventor.components.runtime.util.AnimationUtil;
import com.google.appinventor.components.runtime.util.BulkPermissionRequest;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.OnInitializeListener;
import com.google.appinventor.components.runtime.util.PaintUtil;
import com.google.appinventor.components.runtime.util.QUtil;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.ViewUtil;
import com.google.appinventor.components.runtime.util.YailList;
import com.pnikosis.materialishprogress.BuildConfig;
import gnu.expr.Declaration;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONException;

@UsesPermissions({"android.permission.INTERNET"})
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Top-level component containing all other components in the program", showOnPalette = false, version = 30)
@SimpleObject
/* loaded from: classes.dex */
public class Form extends AppInventorCompatActivity implements ViewTreeObserver.OnGlobalLayoutListener, Component, ComponentContainer, HandlesEventDispatching {
    public static final String APPINVENTOR_URL_SCHEME = "niotron";
    public static final String ASSETS_PREFIX = "file:///android_asset/";
    public static final int MAX_PERMISSION_NONCE = 100000;

    /* renamed from: a, reason: collision with other field name */
    private static final String f445a = "Form";

    /* renamed from: a, reason: collision with other field name */
    private static boolean f446a = false;
    protected static Form activeForm = null;

    /* renamed from: b, reason: collision with other field name */
    private static final String f447b = "APP_INVENTOR_RESULT";

    /* renamed from: c, reason: collision with other field name */
    private static final String f448c = "APP_INVENTOR_START";
    private static final int d = 1;
    private static String h;
    private static boolean k;
    private static boolean l;

    /* renamed from: a, reason: collision with other field name */
    private float f449a;

    /* renamed from: a, reason: collision with other field name */
    private ProgressDialog f450a;

    /* renamed from: a, reason: collision with other field name */
    private Drawable f451a;

    /* renamed from: a, reason: collision with other field name */
    private Menu f453a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f454a;

    /* renamed from: a, reason: collision with other field name */
    private ActionBarDrawerToggle f455a;

    /* renamed from: a, reason: collision with other field name */
    private CoordinatorLayout f456a;

    /* renamed from: a, reason: collision with other field name */
    private DrawerLayout f457a;

    /* renamed from: a, reason: collision with other field name */
    private FragmentManager f458a;

    /* renamed from: a, reason: collision with other field name */
    private ExtendedFloatingActionButton f459a;

    /* renamed from: a, reason: collision with other field name */
    private HorizontalAlignment f461a;

    /* renamed from: a, reason: collision with other field name */
    private VerticalAlignment f463a;

    /* renamed from: a, reason: collision with other field name */
    private LinearLayout f464a;

    /* renamed from: a, reason: collision with other field name */
    private ScaledFrameLayout f465a;

    /* renamed from: a, reason: collision with other field name */
    private AlignmentUtil f466a;

    /* renamed from: a, reason: collision with other field name */
    private FullScreenVideoUtil f467a;

    /* renamed from: b, reason: collision with other field name */
    private float f474b;

    /* renamed from: d, reason: collision with other field name */
    private String f482d;
    private int f;

    /* renamed from: f, reason: collision with other field name */
    private String f488f;

    /* renamed from: f, reason: collision with other field name */
    private boolean f490f;
    protected String formName;

    /* renamed from: g, reason: collision with other field name */
    private String f491g;

    /* renamed from: g, reason: collision with other field name */
    private boolean f493g;

    /* renamed from: h, reason: collision with other field name */
    private boolean f496h;

    /* renamed from: i, reason: collision with other field name */
    private String f497i;

    /* renamed from: i, reason: collision with other field name */
    private boolean f499i;
    private int j;

    /* renamed from: j, reason: collision with other field name */
    private boolean f502j;

    /* renamed from: k, reason: collision with other field name */
    private int f503k;

    /* renamed from: l, reason: collision with other field name */
    private int f505l;
    public boolean screenInitialized;
    private static final int b = PaintUtil.hexStringToInt(ComponentConstants.DEFAULT_PRIMARY_DARK_COLOR);
    private static final int c = PaintUtil.hexStringToInt(ComponentConstants.DEFAULT_ACCENT_COLOR);
    private static int e = 2;
    public static boolean highQuality = false;
    private static long a = 10000000000L;
    private static boolean q = false;

    /* renamed from: a, reason: collision with other field name */
    private List<Component> f470a = new ArrayList();
    protected final Handler androidUIHandler = new Handler();
    public int FRAME_LAYOUT_ID_CONSTANT = 1500541;

    /* renamed from: b, reason: collision with other field name */
    private boolean f479b = true;

    /* renamed from: c, reason: collision with other field name */
    private boolean f481c = true;

    /* renamed from: d, reason: collision with other field name */
    private boolean f484d = true;

    /* renamed from: e, reason: collision with other field name */
    private boolean f487e = true;
    protected String title = "";

    /* renamed from: e, reason: collision with other field name */
    private String f485e = "";

    /* renamed from: a, reason: collision with other field name */
    private ScreenAnimation f462a = ScreenAnimation.Default;

    /* renamed from: b, reason: collision with other field name */
    private ScreenAnimation f476b = ScreenAnimation.Default;
    private int g = a;

    /* renamed from: h, reason: collision with other field name */
    private int f494h = b;
    private int i = c;

    /* renamed from: a, reason: collision with other field name */
    private final Set<String> f473a = new HashSet();

    /* renamed from: a, reason: collision with other field name */
    private FileScope f460a = FileScope.App;

    /* renamed from: a, reason: collision with other field name */
    private final HashMap<Integer, ActivityResultListener> f468a = Maps.newHashMap();

    /* renamed from: a, reason: collision with other field name */
    private final java.util.Map<Integer, Set<ActivityResultListener>> f471a = Maps.newHashMap();

    /* renamed from: b, reason: collision with other field name */
    private final Set<OnStopListener> f478b = Sets.newHashSet();

    /* renamed from: c, reason: collision with other field name */
    private final Set<OnClearListener> f480c = Sets.newHashSet();

    /* renamed from: d, reason: collision with other field name */
    private final Set<OnNewIntentListener> f483d = Sets.newHashSet();

    /* renamed from: e, reason: collision with other field name */
    private final Set<OnResumeListener> f486e = Sets.newHashSet();

    /* renamed from: f, reason: collision with other field name */
    private final Set<OnOrientationChangeListener> f489f = Sets.newHashSet();

    /* renamed from: g, reason: collision with other field name */
    private final Set<OnPauseListener> f492g = Sets.newHashSet();

    /* renamed from: h, reason: collision with other field name */
    private final Set<OnDestroyListener> f495h = Sets.newHashSet();

    /* renamed from: i, reason: collision with other field name */
    private final Set<OnInitializeListener> f498i = Sets.newHashSet();

    /* renamed from: j, reason: collision with other field name */
    private final Set<OnCreateOptionsMenuListener> f501j = Sets.newHashSet();

    /* renamed from: k, reason: collision with other field name */
    private final Set<OnOptionsItemSelectedListener> f504k = Sets.newHashSet();

    /* renamed from: b, reason: collision with other field name */
    private final HashMap<Integer, PermissionResultHandler> f477b = Maps.newHashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Random f472a = new Random();
    protected String startupValue = "";

    /* renamed from: b, reason: collision with other field name */
    private long f475b = System.nanoTime() - a;

    /* renamed from: m, reason: collision with other field name */
    private boolean f506m = false;

    /* renamed from: n, reason: collision with other field name */
    private boolean f507n = false;

    /* renamed from: a, reason: collision with other field name */
    private Bundle f452a = null;
    private boolean o = false;
    private boolean p = true;
    private int m = -1;
    private int n = -1;

    /* renamed from: a, reason: collision with other field name */
    private LinkedHashMap<Integer, PercentStorageRecord> f469a = new LinkedHashMap<>();

    /* renamed from: j, reason: collision with other field name */
    private String f500j = "";

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Activity $context() {
        return this;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public Form $form() {
        return this;
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void AdmobAppId(String str) {
    }

    @SimpleProperty(description = "This is the display name of the installed application in the phone.If the AppName is blank, it will be set to the name of the project when the project is built.", userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void AppName(String str) {
    }

    @SimpleProperty(description = "A JSON string representing the subset for the screen. Authors of template apps can use this to control what components, designer properties, and blocks are available in the project.", userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_SUBSET_JSON)
    public void BlocksToolkit(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ClearTextEnabled(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void Icon(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_MIN_SDK, editorType = PropertyTypeConstants.PROPERTY_TYPE_SDK_VERSIONS)
    public void MinSdkVersion(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void PackageName(String str) {
    }

    @SimpleProperty(description = "The platform the app is running on, for example \"Android\" or \"iOS\".")
    public String Platform() {
        return "Android";
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void PollfishApiKey(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void SplashEnabled(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void SplashImage(String str) {
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_TARGET_SDK, editorType = PropertyTypeConstants.PROPERTY_TYPE_SDK_VERSIONS)
    public void TargetSdkVersion(String str) {
    }

    @SimpleProperty(description = "A URL to use to populate the Tutorial Sidebar while editing a project. Used as a teaching aid.", userVisible = false)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void TutorialURL(String str) {
    }

    @Override // com.google.appinventor.components.runtime.Component
    public HandlesEventDispatching getDispatchDelegate() {
        return this;
    }

    public static class PercentStorageRecord {
        int a;

        /* renamed from: a, reason: collision with other field name */
        AndroidViewComponent f534a;

        /* renamed from: a, reason: collision with other field name */
        Dim f535a;

        public enum Dim {
            HEIGHT,
            WIDTH
        }

        public PercentStorageRecord(AndroidViewComponent androidViewComponent, int i, Dim dim) {
            this.f534a = androidViewComponent;
            this.a = i;
            this.f535a = dim;
        }
    }

    private static class a extends android.os.AsyncTask<Form, Void, Boolean> {
        Form a;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Form... formArr) {
            this.a = formArr[0];
            Log.d(Form.f445a, "Doing Full MultiDex Install");
            MultiDex.install(this.a, true);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) throws PackageManager.NameNotFoundException {
            this.a.mo90a();
        }
    }

    @Override // com.google.appinventor.components.runtime.AppInventorCompatActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        super.onCreate(bundle);
        OnCreate();
        this.f452a = bundle;
        this.f458a = getSupportFragmentManager();
        String name = getClass().getName();
        h = name;
        this.formName = name.substring(name.lastIndexOf(46) + 1);
        Log.d(f445a, "Form " + this.formName + " got onCreate");
        activeForm = this;
        Log.i(f445a, "activeForm is now " + activeForm.formName);
        this.f449a = getResources().getDisplayMetrics().density;
        Log.d(f445a, "deviceDensity = " + this.f449a);
        this.f474b = ScreenDensityUtil.computeCompatibleScaling(this);
        Log.i(f445a, "compatScalingFactor = " + this.f474b);
        LinearLayout linearLayout = new LinearLayout(this, 0);
        this.f464a = linearLayout;
        this.f466a = new AlignmentUtil(linearLayout);
        this.f450a = null;
        if (!q && this.formName.equals("Screen1")) {
            Log.d(f445a, "MULTI: _initialized = " + q + " formName = " + this.formName);
            q = true;
            if (ReplApplication.installed) {
                Log.d(f445a, "MultiDex already installed.");
                mo90a();
                return;
            } else {
                ProgressDialog progressDialogShow = ProgressDialog.show(this, "Please Wait...", "Installation Finishing");
                this.f450a = progressDialogShow;
                progressDialogShow.show();
                new a().execute(this);
                return;
            }
        }
        Log.d(f445a, "NO MULTI: _initialized = " + q + " formName = " + this.formName);
        q = true;
        mo90a();
    }

    /* renamed from: a, reason: collision with other method in class */
    void mo90a() throws PackageManager.NameNotFoundException {
        OnStart();
        Log.d(f445a, "onCreateFinish called " + System.currentTimeMillis());
        ProgressDialog progressDialog = this.f450a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        d();
        e();
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(f448c)) {
            this.startupValue = intent.getStringExtra(f448c);
        }
        this.f467a = new FullScreenVideoUtil(this, this.androidUIHandler);
        getWindow().setSoftInputMode(getWindow().getAttributes().softInputMode | 16);
        $define();
        Initialize();
    }

    private void d() throws PackageManager.NameNotFoundException {
        try {
            Collections.addAll(this.f473a, getPackageManager().getPackageInfo(getPackageName(), 4096).requestedPermissions);
        } catch (Exception e2) {
            Log.e(f445a, "Exception while attempting to learn permissions.", e2);
        }
    }

    private void e() {
        if (isRepl()) {
            ActionBar(this.f506m);
        } else {
            ActionBar(this.themeHelper.hasActionBar());
        }
        Scrollable(false);
        HighContrast(false);
        BigDefaultText(false);
        Sizing("Responsive");
        AboutScreen("");
        BackgroundImage("");
        AlignHorizontal(1);
        AlignVertical(1);
        Title("");
        Subtitle("");
        ShowStatusBar(true);
        TitleVisible(true);
        TitleColor(-1);
        SubtitleColor(-1);
        ShowListsAsJson(true);
        ActionBar(false);
        AccentColor(c);
        PrimaryColor(a);
        PrimaryColorDark(b);
        Theme(ComponentConstants.DEFAULT_THEME);
        ScreenOrientation("unspecified");
        BackgroundColor(0);
        NavigationBarColor(-1);
        OpenScreenAnimationAbstract(ScreenAnimation.Default);
        CloseScreenAnimationAbstract(ScreenAnimation.Default);
        DefaultFileScope(FileScope.App);
        if (isRepl()) {
            Menu menu = this.f453a;
            if (menu != null) {
                menu.clear();
            }
            ActionBarDrawerToggle actionBarDrawerToggle = this.f455a;
            if (actionBarDrawerToggle != null) {
                actionBarDrawerToggle.setDrawerIndicatorEnabled(false);
                this.f455a = null;
            }
            if (this.f457a != null) {
                for (int i = 1; i < this.f457a.getChildCount(); i++) {
                    this.f457a.removeViewAt(i);
                }
            }
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            getSupportActionBar().setDisplayShowHomeEnabled(false);
        }
        ShowAboutInMenu(true);
        StatusBarLightIcons(true);
        ShowNavigationBar(true);
        HighQualityImages(false);
        OpenScreenAnimationAbstract(ScreenAnimation.Default);
        CloseScreenAnimationAbstract(ScreenAnimation.Default);
        DefaultFileScope(FileScope.App);
    }

    @Override // com.google.appinventor.components.runtime.AppInventorCompatActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d(f445a, "onConfigurationChanged() called");
        final int i = configuration.orientation;
        if (i == 2 || i == 1) {
            this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z = true;
                    if (Form.this.f454a == null || (i != 2 ? Form.this.f454a.getHeight() < Form.this.f454a.getWidth() : Form.this.f454a.getWidth() < Form.this.f454a.getHeight())) {
                        z = false;
                    }
                    if (z) {
                        Form.this.f();
                        final FrameLayout frameLayout = Form.this.f454a;
                        Form.this.androidUIHandler.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                FrameLayout frameLayout2 = frameLayout;
                                if (frameLayout2 != null) {
                                    frameLayout2.invalidate();
                                }
                            }
                        }, 100L);
                        Form.this.ScreenOrientationChanged();
                        return;
                    }
                    Form.this.androidUIHandler.post(this);
                }
            });
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        float height = (r0 - this.f465a.getHeight()) / this.f465a.getRootView().getHeight();
        Log.d(f445a, "onGlobalLayout(): diffPercent = " + height);
        if (height < 0.25d) {
            Log.d(f445a, "keyboard hidden!");
            if (this.f507n) {
                this.f507n = false;
                if (k) {
                    this.f465a.setScale(this.f474b);
                    this.f465a.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        Log.d(f445a, "keyboard shown!");
        this.f507n = true;
        ScaledFrameLayout scaledFrameLayout = this.f465a;
        if (scaledFrameLayout != null) {
            scaledFrameLayout.setScale(1.0f);
            this.f465a.invalidate();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (BackPressed()) {
            return;
        }
        AnimationUtil.ApplyCloseScreenAnimation(this, this.f476b);
        super.onBackPressed();
    }

    @SimpleEvent(description = "Device back button pressed.")
    public boolean BackPressed() {
        return EventDispatcher.dispatchEvent(this, "BackPressed", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Log.i(f445a, "Form " + this.formName + " got onActivityResult, requestCode = " + i + ", resultCode = " + i2);
        if (i == 1) {
            OtherScreenClosed(this.f491g, a((intent == null || !intent.hasExtra(f447b)) ? "" : intent.getStringExtra(f447b), "other screen closed"));
            return;
        }
        ActivityResultListener activityResultListener = this.f468a.get(Integer.valueOf(i));
        if (activityResultListener != null) {
            activityResultListener.resultReturned(i, i2, intent);
        }
        Set<ActivityResultListener> set = this.f471a.get(Integer.valueOf(i));
        if (set != null) {
            for (ActivityResultListener activityResultListener2 : (ActivityResultListener[]) set.toArray(new ActivityResultListener[0])) {
                activityResultListener2.resultReturned(i, i2, intent);
            }
        }
    }

    private static Object a(String str, String str2) {
        Object objectFromJson;
        Log.i(f445a, "decodeJSONStringForForm -- decoding JSON representation:" + str);
        try {
            objectFromJson = JsonUtil.getObjectFromJson(str, true);
        } catch (JSONException unused) {
            objectFromJson = "";
        }
        try {
            Log.i(f445a, "decodeJSONStringForForm -- got decoded JSON:" + objectFromJson.toString());
        } catch (JSONException unused2) {
            Form form = activeForm;
            form.dispatchErrorOccurredEvent(form, str2, 903, str);
            return objectFromJson;
        }
        return objectFromJson;
    }

    public int registerForActivityResult(ActivityResultListener activityResultListener) {
        int iA = a();
        this.f468a.put(Integer.valueOf(iA), activityResultListener);
        return iA;
    }

    public void registerForActivityResult(ActivityResultListener activityResultListener, int i) {
        Set<ActivityResultListener> setNewHashSet = this.f471a.get(Integer.valueOf(i));
        if (setNewHashSet == null) {
            setNewHashSet = Sets.newHashSet();
            this.f471a.put(Integer.valueOf(i), setNewHashSet);
        }
        setNewHashSet.add(activityResultListener);
    }

    public void unregisterForActivityResult(ActivityResultListener activityResultListener) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (Map.Entry<Integer, ActivityResultListener> entry : this.f468a.entrySet()) {
            if (activityResultListener.equals(entry.getValue())) {
                arrayListNewArrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayListNewArrayList.iterator();
        while (it.hasNext()) {
            this.f468a.remove((Integer) it.next());
        }
        Iterator<Map.Entry<Integer, Set<ActivityResultListener>>> it2 = this.f471a.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Integer, Set<ActivityResultListener>> next = it2.next();
            next.getValue().remove(activityResultListener);
            if (next.getValue().size() == 0) {
                it2.remove();
            }
        }
    }

    void b() {
        Log.d(f445a, "ReplayFormOrientation()");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f469a.clone();
        this.f469a.clear();
        for (PercentStorageRecord percentStorageRecord : linkedHashMap.values()) {
            if (percentStorageRecord.f535a == PercentStorageRecord.Dim.HEIGHT) {
                percentStorageRecord.f534a.Height(percentStorageRecord.a);
            } else {
                percentStorageRecord.f534a.Width(percentStorageRecord.a);
            }
        }
    }

    private Integer a(AndroidViewComponent androidViewComponent, PercentStorageRecord.Dim dim) {
        if (dim == PercentStorageRecord.Dim.HEIGHT) {
            return Integer.valueOf((androidViewComponent.hashCode() * 2) + 1);
        }
        return Integer.valueOf(androidViewComponent.hashCode() * 2);
    }

    public void registerPercentLength(AndroidViewComponent androidViewComponent, int i, PercentStorageRecord.Dim dim) {
        PercentStorageRecord percentStorageRecord = new PercentStorageRecord(androidViewComponent, i, dim);
        this.f469a.put(a(androidViewComponent, dim), percentStorageRecord);
    }

    public void unregisterPercentLength(AndroidViewComponent androidViewComponent, PercentStorageRecord.Dim dim) {
        this.f469a.remove(a(androidViewComponent, dim));
    }

    private static int a() {
        int i = e;
        e = i + 1;
        return i;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        OnResume();
        Log.i(f445a, "Form " + this.formName + " got onResume");
        activeForm = this;
        if (f446a) {
            h();
            return;
        }
        Iterator<OnResumeListener> it = this.f486e.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public void registerForOnResume(OnResumeListener onResumeListener) {
        this.f486e.add(onResumeListener);
    }

    public void registerForOnOrientationChange(OnOrientationChangeListener onOrientationChangeListener) {
        this.f489f.add(onOrientationChangeListener);
    }

    public void registerForOnInitialize(OnInitializeListener onInitializeListener) {
        this.f498i.add(onInitializeListener);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.d(f445a, "Form " + this.formName + " got onNewIntent " + intent);
        Iterator<OnNewIntentListener> it = this.f483d.iterator();
        while (it.hasNext()) {
            it.next().onNewIntent(intent);
        }
    }

    public void registerForOnNewIntent(OnNewIntentListener onNewIntentListener) {
        this.f483d.add(onNewIntentListener);
    }

    @Override // android.app.Activity
    protected void onPause() {
        OnPause();
        super.onPause();
        Log.i(f445a, "Form " + this.formName + " got onPause");
        Iterator<OnPauseListener> it = this.f492g.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    public void registerForOnPause(OnPauseListener onPauseListener) {
        this.f492g.add(onPauseListener);
    }

    @Override // com.google.appinventor.components.runtime.AppInventorCompatActivity, android.app.Activity
    protected void onStop() {
        OnStop();
        super.onStop();
        Log.i(f445a, "Form " + this.formName + " got onStop");
        Iterator<OnStopListener> it = this.f478b.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    public void registerForOnStop(OnStopListener onStopListener) {
        this.f478b.add(onStopListener);
    }

    public void registerForOnClear(OnClearListener onClearListener) {
        this.f480c.add(onClearListener);
    }

    @Override // com.google.appinventor.components.runtime.AppInventorCompatActivity, android.app.Activity
    protected void onDestroy() {
        OnDestroy();
        Log.i(f445a, "Form " + this.formName + " got onDestroy");
        EventDispatcher.removeDispatchDelegate(this);
        Iterator<OnDestroyListener> it = this.f495h.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        super.onDestroy();
    }

    public void registerForOnDestroy(OnDestroyListener onDestroyListener) {
        this.f495h.add(onDestroyListener);
    }

    public void registerForOnCreateOptionsMenu(OnCreateOptionsMenuListener onCreateOptionsMenuListener) {
        this.f501j.add(onCreateOptionsMenuListener);
    }

    public void registerForOnOptionsItemSelected(OnOptionsItemSelectedListener onOptionsItemSelectedListener) {
        this.f504k.add(onOptionsItemSelectedListener);
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i) {
        if (i == 189) {
            return this.f467a.createFullScreenVideoDialog();
        }
        return super.onCreateDialog(i);
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i, Dialog dialog) {
        if (i == 189) {
            this.f467a.prepareFullScreenVideoDialog(dialog);
        } else {
            super.onPrepareDialog(i, dialog);
        }
    }

    protected void $define() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.appinventor.components.runtime.HandlesEventDispatching
    public boolean canDispatchEvent(Component component, String str) {
        boolean z = this.screenInitialized || (component == this && str.equals("Initialize"));
        if (z) {
            activeForm = this;
        }
        return z;
    }

    @Override // com.google.appinventor.components.runtime.HandlesEventDispatching
    public boolean dispatchEvent(Component component, String str, String str2, Object[] objArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.appinventor.components.runtime.HandlesEventDispatching
    public void dispatchGenericEvent(Component component, String str, boolean z, Object[] objArr) {
        throw new UnsupportedOperationException();
    }

    @SimpleEvent(description = "The Initialize event is run when the Screen starts and is only run once per screen.")
    public void Initialize() {
        this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.12
            @Override // java.lang.Runnable
            public void run() {
                if (Form.this.f454a != null && Form.this.f454a.getWidth() != 0 && Form.this.f454a.getHeight() != 0) {
                    Form.this.SetFont();
                    EventDispatcher.dispatchEvent(Form.this, "Initialize", new Object[0]);
                    if (Form.k) {
                        Form.this.Sizing("Fixed");
                    } else {
                        Form.this.Sizing("Responsive");
                    }
                    Form.this.screenInitialized = true;
                    Iterator it = Form.this.f498i.iterator();
                    while (it.hasNext()) {
                        ((OnInitializeListener) it.next()).onInitialize();
                    }
                    if (Form.activeForm instanceof ReplForm) {
                        ((ReplForm) Form.activeForm).d();
                        return;
                    }
                    return;
                }
                Form.this.androidUIHandler.post(this);
            }
        });
    }

    public void SetFont() {
        String str;
        Typeface typefaceCreateFromFile;
        String str2 = this.f497i;
        if (str2 == null || str2.isEmpty() || (str = this.f497i) == "") {
            return;
        }
        if (!str.contains("/")) {
            if (isRepl()) {
                typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(QUtil.getReplAssetPath(this) + this.f497i));
            } else {
                typefaceCreateFromFile = Typeface.createFromAsset(getAssets(), this.f497i);
            }
        } else {
            typefaceCreateFromFile = Typeface.createFromFile(new java.io.File(this.f497i));
        }
        if (typefaceCreateFromFile == null) {
            return;
        }
        a(this, getWindow().getDecorView(), typefaceCreateFromFile);
    }

    @SimpleEvent(description = "Invokes when the Screen is created")
    @Deprecated
    public void OnCreate() {
        EventDispatcher.dispatchEvent(this, "OnCreate", new Object[0]);
    }

    @SimpleEvent(description = "Invokes when the Screen starts to show the UI")
    @Deprecated
    public void OnStart() {
        EventDispatcher.dispatchEvent(this, "OnStart", new Object[0]);
    }

    @SimpleEvent(description = "Invokes when the Screen is destroyed")
    public void OnDestroy() {
        EventDispatcher.dispatchEvent(this, "OnDestroy", new Object[0]);
    }

    @SimpleEvent(description = "Invokes when Screen is no longer visible to the user")
    public void OnStop() {
        EventDispatcher.dispatchEvent(this, "OnStop", new Object[0]);
    }

    @SimpleEvent(description = "Invoked when the user leaves the Screen")
    public void OnPause() {
        EventDispatcher.dispatchEvent(this, "OnPause", new Object[0]);
    }

    @SimpleEvent(description = "Invoked when the Screen comes to the foreground")
    public void OnResume() {
        EventDispatcher.dispatchEvent(this, "OnResume", new Object[0]);
    }

    @SimpleEvent(description = "Screen orientation changed")
    public void ScreenOrientationChanged() {
        Iterator<OnOrientationChangeListener> it = this.f489f.iterator();
        while (it.hasNext()) {
            it.next().onOrientationChange();
        }
        EventDispatcher.dispatchEvent(this, "ScreenOrientationChanged", new Object[0]);
    }

    @SimpleEvent(description = "Event raised when an error occurs. Only some errors will raise this condition.  For those errors, the system will show a notification by default.  You can use this event handler to prescribe an error behavior different than the default.")
    public void ErrorOccurred(Component component, String str, int i, String str2) {
        String name = component.getClass().getName();
        Log.e(f445a, "Form " + this.formName + " ErrorOccurred, errorNumber = " + i + ", componentType = " + name.substring(name.lastIndexOf(".") + 1) + ", functionName = " + str + ", messages = " + str2);
        if (EventDispatcher.dispatchEvent(this, "ErrorOccurred", component, str, Integer.valueOf(i), str2) || !this.screenInitialized) {
            return;
        }
        new Notifier(this).ShowAlert("Error " + i + ": " + str2);
    }

    public void ErrorOccurredDialog(Component component, String str, int i, String str2, String str3, String str4) {
        String name = component.getClass().getName();
        Log.e(f445a, "Form " + this.formName + " ErrorOccurred, errorNumber = " + i + ", componentType = " + name.substring(name.lastIndexOf(".") + 1) + ", functionName = " + str + ", messages = " + str2);
        if (EventDispatcher.dispatchEvent(this, "ErrorOccurred", component, str, Integer.valueOf(i), str2) || !this.screenInitialized) {
            return;
        }
        new Notifier(this).ShowMessageDialog("Error " + i + ": " + str2, str3, str4);
    }

    public void dispatchPermissionDeniedEvent(Component component, String str, PermissionException permissionException) {
        permissionException.printStackTrace();
        dispatchPermissionDeniedEvent(component, str, permissionException.getPermissionNeeded());
    }

    public void dispatchPermissionDeniedEvent(final Component component, final String str, final String str2) {
        runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.13
            @Override // java.lang.Runnable
            public void run() {
                Form.this.PermissionDenied(component, str, str2);
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.HandlesEventDispatching
    public void dispatchErrorOccurredEvent(final Component component, final String str, final int i, final Object... objArr) {
        runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.14
            @Override // java.lang.Runnable
            public void run() {
                Form.this.ErrorOccurred(component, str, i, ErrorMessages.formatMessage(i, objArr));
            }
        });
    }

    public void dispatchErrorOccurredEventDialog(final Component component, final String str, final int i, final Object... objArr) {
        runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.15
            @Override // java.lang.Runnable
            public void run() {
                String message = ErrorMessages.formatMessage(i, objArr);
                Form.this.ErrorOccurredDialog(component, str, i, message, "Error in " + str, "Dismiss");
            }
        });
    }

    public void runtimeFormErrorOccurredEvent(String str, int i, String str2) {
        Log.d("FORM_RUNTIME_ERROR", "functionName is " + str);
        Log.d("FORM_RUNTIME_ERROR", "errorNumber is " + i);
        Log.d("FORM_RUNTIME_ERROR", "message is " + str2);
        dispatchErrorOccurredEvent(activeForm, str, i, str2);
    }

    public Bundle getOnCreateBundle() {
        return this.f452a;
    }

    public FragmentManager getSupportFragmentManager() {
        return this.f458a;
    }

    @SimpleEvent
    public void PermissionDenied(Component component, String str, @Options(Permission.class) String str2) {
        if (str2.startsWith("android.permission.")) {
            str2 = str2.replace("android.permission.", "");
        }
        if (EventDispatcher.dispatchEvent(this, "PermissionDenied", component, str, str2)) {
            return;
        }
        dispatchErrorOccurredEvent(component, str, ErrorMessages.ERROR_PERMISSION_DENIED, str2);
    }

    @SimpleEvent(description = "Event to handle when the app user has granted a needed permission. This event is only run when permission is granted in response to the AskForPermission method.")
    public void PermissionGranted(@Options(Permission.class) String str) {
        if (str.startsWith("android.permission.")) {
            str = str.replace("android.permission.", "");
        }
        EventDispatcher.dispatchEvent(this, "PermissionGranted", str);
    }

    @SimpleFunction(description = "Ask the user to grant access to a dangerous permission.")
    public void AskForPermission(@Options(Permission.class) String str) {
        if (!str.contains(".")) {
            str = "android.permission." + str;
        }
        askPermission(str, new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.Form.16
            @Override // com.google.appinventor.components.runtime.PermissionResultHandler
            public void HandlePermissionResponse(String str2, boolean z) {
                if (z) {
                    Form.this.PermissionGranted(str2);
                } else {
                    Form form = Form.this;
                    form.PermissionDenied(form, "RequestPermission", str2);
                }
            }
        });
    }

    @SimpleFunction(description = "Move task to back")
    public void MoveTaskToBack() {
        moveTaskToBack(true);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "When checked, we will use high contrast mode")
    public boolean HighContrast() {
        return this.f499i;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void HighContrast(boolean z) {
        this.f499i = z;
        a(this, z);
        f();
    }

    private static void a(ComponentContainer componentContainer, boolean z) {
        for (Component component : componentContainer.getChildren()) {
            if (component instanceof ComponentContainer) {
                a((ComponentContainer) component, z);
            } else if (component instanceof AccessibleComponent) {
                ((AccessibleComponent) component).setHighContrast(z);
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "When checked, we will use high contrast mode")
    public boolean BigDefaultText() {
        return this.f502j;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void BigDefaultText(boolean z) {
        this.f502j = z;
        b(this, z);
        f();
    }

    private static void b(ComponentContainer componentContainer, boolean z) {
        for (Component component : componentContainer.getChildren()) {
            if (component instanceof ComponentContainer) {
                b((ComponentContainer) component, z);
            } else if (component instanceof AccessibleComponent) {
                ((AccessibleComponent) component).setLargeFont(z);
            }
        }
    }

    public void AskForPermissionAbstract(Permission permission) {
        AskForPermission(permission.toUnderlyingValue());
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "When checked, there will be a vertical scrollbar on the screen, and the height of the application can exceed the physical height of the device. When unchecked, the application height is constrained to the height of the device.")
    public boolean Scrollable() {
        return this.f496h;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Scrollable(boolean z) {
        if (this.f496h != z || this.f454a == null) {
            this.f496h = z;
            f();
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void HighQualityImages(boolean z) {
        highQuality = z;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void ScreenFontTypeFace(String str) {
        this.f497i = str;
    }

    private void a(Context context, View view, Typeface typeface) {
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    a(context, viewGroup.getChildAt(i), typeface);
                }
                return;
            }
            if (view instanceof TextView) {
                ((TextView) view).setTypeface(typeface);
            }
        } catch (Exception unused) {
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ShowAboutInMenu(boolean z) {
        Menu menu;
        this.o = z;
        if (z && (menu = this.f453a) != null && this.p) {
            addAboutInfoToMenu(menu);
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ShowOptionsMenu(boolean z) {
        Menu menu;
        this.p = z;
        if (!z && (menu = this.f453a) != null) {
            menu.clear();
        }
        if (this.toolbar.getOverflowIcon() != null) {
            this.toolbar.getOverflowIcon().setTint(this.m);
        }
        if (this.toolbar.getNavigationIcon() != null) {
            this.toolbar.getNavigationIcon().setTint(this.m);
        }
    }

    @SimpleFunction(description = "Call this after MenuInitialize Event")
    public void AddMenuItem(final String str) {
        Menu menu = this.f453a;
        if (menu != null) {
            menu.add(str).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.appinventor.components.runtime.Form.17
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    Form.this.MenuItemClick(str);
                    return true;
                }
            });
        }
    }

    @SimpleFunction(description = "Call this after MenuInitialize Event")
    public void AddMenuItemWithIcon(final String str, @Asset String str2) {
        Menu menu = this.f453a;
        if (menu != null) {
            try {
                menu.add(str).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.appinventor.components.runtime.Form.18
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        Form.this.MenuItemClick(str);
                        return true;
                    }
                }).setIcon(new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(MediaUtil.getBitmapDrawable(this, str2).getBitmap(), px(36), px(36), true)));
            } catch (Exception unused) {
            }
        }
    }

    public int px(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    private CharSequence a(Drawable drawable, String str) {
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        SpannableString spannableString = new SpannableString("    " + str);
        spannableString.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
        return spannableString;
    }

    @SimpleFunction(description = "Call this after MenuInitialize Event")
    public void AddActionBarIcon(@Asset String str, final String str2) {
        Menu menu = this.f453a;
        if (menu != null) {
            try {
                MenuItem onMenuItemClickListener = menu.add(str2).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.appinventor.components.runtime.Form.19
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        Form.this.ActionBarIconClick(str2);
                        return true;
                    }
                });
                onMenuItemClickListener.setIcon(MediaUtil.getBitmapDrawable(this, str));
                onMenuItemClickListener.setShowAsAction(2);
            } catch (Exception unused) {
            }
        }
    }

    @SimpleFunction(description = "Show The Title Bar Back Button, It won't show if sidebar is present in screen and it's icon is showing")
    public void ShowTitleBarBackButton(boolean z) {
        if (this.f455a == null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(z);
            getSupportActionBar().setDisplayShowHomeEnabled(z);
            if (this.toolbar.getOverflowIcon() != null) {
                this.toolbar.getOverflowIcon().setTint(this.m);
            }
            if (this.toolbar.getNavigationIcon() != null) {
                this.toolbar.getNavigationIcon().setTint(this.m);
                return;
            }
            return;
        }
        throw new YailRuntimeError("Cannot show back button in title bar if sidebar is present", "Screen");
    }

    @SimpleFunction(description = "Clears all the existing menus")
    public void ClearMenu() {
        this.f453a.clear();
        if (this.o && this.p) {
            addAboutInfoToMenu(this.f453a);
        }
    }

    @SimpleEvent(description = "Title bar back button clicked")
    public void TitleBarBackButtonClick() {
        EventDispatcher.dispatchEvent(this, "TitleBarBackButtonClick", new Object[0]);
    }

    @SimpleEvent(description = "Title bar icon clicked")
    public void ActionBarIconClick(String str) {
        EventDispatcher.dispatchEvent(this, "ActionBarIconClick", str);
    }

    @SimpleEvent(description = "Menu item clicked")
    public void MenuItemClick(String str) {
        EventDispatcher.dispatchEvent(this, "MenuItemClick", str);
    }

    @SimpleEvent(description = "Menu initialized")
    public void MenuInitialize() {
        EventDispatcher.dispatchEvent(this, "MenuInitialize", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Log.d(f445a, "recomputeLayout called");
        FrameLayout frameLayout = this.f454a;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f143a.removeAllViews();
        if (this.f496h) {
            this.f454a = new ScrollView(this);
            if (Build.VERSION.SDK_INT >= 24) {
                ((ScrollView) this.f454a).setFillViewport(true);
            }
        } else {
            this.f454a = new FrameLayout(this);
        }
        this.f454a.setId(this.FRAME_LAYOUT_ID_CONSTANT);
        this.f454a.addView(this.f464a.getLayoutManager(), new ViewGroup.LayoutParams(-1, -1));
        a(this.f454a);
        Log.d(f445a, "About to create a new ScaledFrameLayout");
        this.f465a = new ScaledFrameLayout(this);
        this.f457a = new DrawerLayout(this);
        this.f456a = new CoordinatorLayout(this);
        this.f465a.addView(this.f454a, new ViewGroup.LayoutParams(-1, -1));
        if (this.appBarLayout.getParent() != null) {
            ((ViewGroup) this.appBarLayout.getParent()).removeView(this.appBarLayout);
        }
        this.f143a.addView(this.appBarLayout);
        this.f143a.addView(this.f456a, new ViewGroup.LayoutParams(-1, -1));
        this.f456a.addView(this.f457a, new ViewGroup.LayoutParams(-1, -1));
        this.f457a.addView(this.f465a, new ViewGroup.LayoutParams(-1, -1));
        this.f454a.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.f465a.requestLayout();
        this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.2
            @Override // java.lang.Runnable
            public void run() {
                if (Form.this.f454a != null && Form.this.f454a.getWidth() != 0 && Form.this.f454a.getHeight() != 0) {
                    if (Form.k) {
                        Form.this.Sizing("Fixed");
                    } else {
                        Form.this.Sizing("Responsive");
                    }
                    Form.this.b();
                    Form.this.f143a.requestLayout();
                    return;
                }
                Form.this.androidUIHandler.post(this);
            }
        });
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int BackgroundColor() {
        return this.f;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void BackgroundColor(int i) {
        if (i == 0) {
            this.f490f = true;
        } else {
            this.f490f = false;
            this.f = i;
        }
        a(this.f454a);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The screen background image.")
    public String BackgroundImage() {
        return this.f485e;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The screen background image.")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public void BackgroundImage(@Asset String str) {
        if (str == null) {
            str = "";
        }
        this.f485e = str;
        try {
            this.f451a = MediaUtil.getBitmapDrawable(this, str);
        } catch (IOException unused) {
            Log.e(f445a, "Unable to load " + this.f485e);
            this.f451a = null;
        }
        a(this.f454a);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, userVisible = false)
    @DesignerProperty(defaultValue = "App", editorType = PropertyTypeConstants.PROPERTY_TYPE_FILESCOPE)
    public void DefaultFileScope(FileScope fileScope) {
        this.f460a = fileScope;
    }

    public FileScope DefaultFileScope() {
        return this.f460a;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The caption for the form, which apears in the title bar")
    public String Title() {
        return getTitle().toString();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Title(String str) {
        this.title = str;
        setTitle(str);
        updateTitle();
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Information about the screen.  It appears when \"About this Application\" is selected from the system menu. Use it to inform people about your app.  In multiple screen apps, each screen has its own AboutScreen info.")
    public String AboutScreen() {
        return this.f482d;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTAREA)
    public void AboutScreen(String str) {
        this.f482d = str;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The title bar is the top gray bar on the screen. This property reports whether the title bar is visible.")
    public boolean TitleVisible() {
        return this.f487e;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void TitleVisible(boolean z) {
        if (z != this.f487e) {
            this.f487e = z;
            if (this.f506m) {
                this.f506m = this.themeHelper.setActionBarVisible(z);
            }
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void TitleColor(int i) {
        this.m = i;
        this.toolbar.setTitleTextColor(i);
        if (this.toolbar.getOverflowIcon() != null) {
            this.toolbar.getOverflowIcon().setTint(i);
        }
        if (this.toolbar.getNavigationIcon() != null) {
            this.toolbar.getNavigationIcon().setTint(i);
        }
        ActionBarDrawerToggle actionBarDrawerToggle = this.f455a;
        if (actionBarDrawerToggle != null) {
            actionBarDrawerToggle.getDrawerArrowDrawable().setColor(this.m);
        }
    }

    @SimpleProperty
    public int TitleColor() {
        return this.m;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public String Subtitle() {
        return this.toolbar.getSubtitle() != null ? this.toolbar.getSubtitle().toString() : "";
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void Subtitle(String str) {
        this.toolbar.setSubtitle(str);
    }

    @SimpleProperty
    public int SubtitleColor() {
        return this.n;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void SubtitleColor(int i) {
        this.n = i;
        this.toolbar.setSubtitleTextColor(i);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The status bar is the topmost bar on the screen. This property reports whether the status bar is visible.")
    public boolean ShowStatusBar() {
        return this.f479b;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ShowStatusBar(boolean z) {
        if (z != this.f479b) {
            if (z) {
                getWindow().addFlags(2048);
                getWindow().clearFlags(1024);
            } else {
                getWindow().addFlags(1024);
                getWindow().clearFlags(2048);
            }
            this.f479b = z;
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ShowNavigationBar(final boolean z) {
        this.f481c = z;
        if (!z) {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 4096 | 2);
        } else if (!this.f484d) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(0);
        }
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.google.appinventor.components.runtime.Form.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (z) {
                    return;
                }
                Form.this.getWindow().getDecorView().setSystemUiVisibility(Form.this.getWindow().getDecorView().getSystemUiVisibility() | 4096 | 2);
            }
        });
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void StatusBarLightIcons(boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f484d = z;
            if (!z) {
                getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8192);
            } else if (!this.f481c) {
                getWindow().getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            } else {
                getWindow().getDecorView().setSystemUiVisibility(0);
            }
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The requested screen orientation, specified as a text value.  Commonly used values are landscape, portrait, sensor, user and unspecified.  See the Android developer documentation for ActivityInfo.Screen_Orientation for the complete list of possible settings.")
    @Options(ScreenOrientation.class)
    public String ScreenOrientation() {
        return ScreenOrientationAbstract().toUnderlyingValue();
    }

    public ScreenOrientation ScreenOrientationAbstract() {
        switch (getRequestedOrientation()) {
            case -1:
                return ScreenOrientation.Unspecified;
            case 0:
                return ScreenOrientation.Landscape;
            case 1:
                return ScreenOrientation.Portrait;
            case 2:
                return ScreenOrientation.User;
            case 3:
                return ScreenOrientation.Behind;
            case 4:
                return ScreenOrientation.Sensor;
            case 5:
                return ScreenOrientation.NoSensor;
            case 6:
                return ScreenOrientation.SensorLandscape;
            case 7:
                return ScreenOrientation.SensorPortrait;
            case 8:
                return ScreenOrientation.ReverseLandscape;
            case 9:
                return ScreenOrientation.ReversePortrait;
            case 10:
                return ScreenOrientation.FullSensor;
            default:
                return ScreenOrientation.Unspecified;
        }
    }

    public void ScreenOrientationAbstract(ScreenOrientation screenOrientation) {
        int orientationConstant = screenOrientation.getOrientationConstant();
        if (orientationConstant > 5 && SdkLevel.getLevel() < 9) {
            dispatchErrorOccurredEvent(this, "ScreenOrientation", 901, screenOrientation);
        } else {
            setRequestedOrientation(orientationConstant);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    @DesignerProperty(defaultValue = "unspecified", editorType = PropertyTypeConstants.PROPERTY_TYPE_SCREEN_ORIENTATION)
    public void ScreenOrientation(@Options(ScreenOrientation.class) String str) {
        ScreenOrientation screenOrientationFromUnderlyingValue = ScreenOrientation.fromUnderlyingValue(str);
        if (screenOrientationFromUnderlyingValue == null) {
            dispatchErrorOccurredEvent(this, "ScreenOrientation", 901, str);
        } else {
            ScreenOrientationAbstract(screenOrientationFromUnderlyingValue);
        }
    }

    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void ActionBar(boolean z) {
        if (this.f506m != z) {
            setActionBarEnabled(z);
            if (z) {
                this.f506m = this.themeHelper.setActionBarVisible(this.f487e);
            } else {
                this.f506m = this.themeHelper.setActionBarVisible(false);
            }
            this.f506m = z;
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how contents of the screen are aligned  horizontally. The choices are: 1 = left aligned, 3 = horizontally centered,  2 = right aligned.")
    @Options(HorizontalAlignment.class)
    public int AlignHorizontal() {
        return this.f461a.toUnderlyingValue().intValue();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_HORIZONTAL_ALIGNMENT)
    public void AlignHorizontal(@Options(HorizontalAlignment.class) int i) {
        HorizontalAlignment horizontalAlignmentFromUnderlyingValue = HorizontalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (horizontalAlignmentFromUnderlyingValue == null) {
            dispatchErrorOccurredEvent(this, "HorizontalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_HORIZONTAL_ALIGNMENT, Integer.valueOf(i));
        } else {
            AlignHorizontalAbstract(horizontalAlignmentFromUnderlyingValue);
        }
    }

    public HorizontalAlignment AlignHorizontalAbstract() {
        return this.f461a;
    }

    public void AlignHorizontalAbstract(HorizontalAlignment horizontalAlignment) {
        this.f466a.setHorizontalAlignment(horizontalAlignment);
        this.f461a = horizontalAlignment;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "A number that encodes how the contents of the arrangement are aligned vertically. The choices are: 1 = aligned at the top, 2 = vertically centered, 3 = aligned at the bottom. Vertical alignment has no effect if the screen is scrollable.")
    @Options(VerticalAlignment.class)
    public int AlignVertical() {
        return AlignVerticalAbstract().toUnderlyingValue().intValue();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_VERTICAL_ALIGNMENT)
    public void AlignVertical(@Options(VerticalAlignment.class) int i) {
        VerticalAlignment verticalAlignmentFromUnderlyingValue = VerticalAlignment.fromUnderlyingValue(Integer.valueOf(i));
        if (verticalAlignmentFromUnderlyingValue == null) {
            dispatchErrorOccurredEvent(this, "VerticalAlignment", ErrorMessages.ERROR_BAD_VALUE_FOR_VERTICAL_ALIGNMENT, Integer.valueOf(i));
        } else {
            AlignVerticalAbstract(verticalAlignmentFromUnderlyingValue);
        }
    }

    public VerticalAlignment AlignVerticalAbstract() {
        return this.f463a;
    }

    public void AlignVerticalAbstract(VerticalAlignment verticalAlignment) {
        this.f466a.setVerticalAlignment(verticalAlignment);
        this.f463a = verticalAlignment;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The animation for switching to another screen. Valid options are default, fade, zoom, slidehorizontal, slidevertical, and none")
    @Options(ScreenAnimation.class)
    public String OpenScreenAnimation() {
        ScreenAnimation screenAnimation = this.f462a;
        if (screenAnimation != null) {
            return screenAnimation.toUnderlyingValue();
        }
        return null;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "default", editorType = PropertyTypeConstants.PROPERTY_TYPE_SCREEN_ANIMATION)
    public void OpenScreenAnimation(@Options(ScreenAnimation.class) String str) {
        ScreenAnimation screenAnimationFromUnderlyingValue = ScreenAnimation.fromUnderlyingValue(str);
        if (screenAnimationFromUnderlyingValue == null) {
            dispatchErrorOccurredEvent(this, "Screen", 905, str);
        } else {
            OpenScreenAnimationAbstract(screenAnimationFromUnderlyingValue);
        }
    }

    public ScreenAnimation OpenScreenAnimationAbstract() {
        return this.f462a;
    }

    public void OpenScreenAnimationAbstract(ScreenAnimation screenAnimation) {
        this.f462a = screenAnimation;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The animation for closing current screen and returning  to the previous screen. Valid options are default, fade, zoom, slidehorizontal, slidevertical, and none")
    @Options(ScreenAnimation.class)
    public String CloseScreenAnimation() {
        if (this.f476b != null) {
            return CloseScreenAnimationAbstract().toUnderlyingValue();
        }
        return null;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "default", editorType = PropertyTypeConstants.PROPERTY_TYPE_SCREEN_ANIMATION)
    public void CloseScreenAnimation(@Options(ScreenAnimation.class) String str) {
        ScreenAnimation screenAnimationFromUnderlyingValue = ScreenAnimation.fromUnderlyingValue(str);
        if (screenAnimationFromUnderlyingValue == null) {
            dispatchErrorOccurredEvent(this, "Screen", 905, str);
        } else {
            CloseScreenAnimationAbstract(screenAnimationFromUnderlyingValue);
        }
    }

    public ScreenAnimation CloseScreenAnimationAbstract() {
        return this.f476b;
    }

    public void CloseScreenAnimationAbstract(ScreenAnimation screenAnimation) {
        this.f476b = screenAnimation;
    }

    @SimpleProperty(description = "An integer value which must be incremented each time a new Android Application Package File (APK) is created for the Google Play Store.")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void VersionCode(int i) {
        this.j = i;
    }

    @SimpleProperty
    public int VersionCode() {
        return this.j;
    }

    @SimpleProperty(description = "A string which can be changed to allow Google Play Store users to distinguish between different versions of the App.")
    @DesignerProperty(defaultValue = BuildConfig.VERSION_NAME, editorType = "string")
    public void VersionName(String str) {
        this.f488f = str;
    }

    @SimpleProperty
    public String VersionName() {
        return this.f488f;
    }

    @SimpleProperty(description = "If set to fixed,  screen layouts will be created for a single fixed-size screen and autoscaled. If set to responsive, screen layouts will use the actual resolution of the device.  See the documentation on responsive design in App Inventor for more information. This property appears on Screen1 only and controls the sizing for all screens in the app.", userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "Responsive", editorType = PropertyTypeConstants.PROPERTY_TYPE_SIZING)
    public void Sizing(String str) {
        Log.d(f445a, "Sizing(" + str + ")");
        this.f503k = (int) (((float) getResources().getDisplayMetrics().widthPixels) / this.f449a);
        this.f505l = (int) (((float) getResources().getDisplayMetrics().heightPixels) / this.f449a);
        if (str.equals("Fixed")) {
            k = true;
            float f = this.f503k;
            float f2 = this.f474b;
            this.f503k = (int) (f / f2);
            this.f505l = (int) (this.f505l / f2);
        } else {
            k = false;
        }
        this.f465a.setScale(k ? this.f474b : 1.0f);
        FrameLayout frameLayout = this.f454a;
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
        Log.d(f445a, "formWidth = " + this.f503k + " formHeight = " + this.f505l);
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "If false, lists will be converted to strings using Lisp notation, i.e., as symbols separated by spaces, e.g., (a 1 b2 (c d). If true, lists will appear as in Json or Python, e.g.  [\"a\", 1, \"b\", 2, [\"c\", \"d\"]].  This property appears only in Screen 1, and the value for Screen 1 determines the behavior for all screens. The property defaults to \"true\" meaning that the App Inventor programmer must explicitly set it to \"false\" if Lisp syntax is desired. In older versions of App Inventor, this setting defaulted to false. Older projects should not have been affected by this default settings update.", userVisible = false)
    @DesignerProperty(alwaysSend = true, defaultValue = "True", editorType = "boolean")
    public void ShowListsAsJson(boolean z) {
        l = z;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, userVisible = false)
    public boolean ShowListsAsJson() {
        return l;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "This is the primary color used for Material UI elements, such as the ActionBar.", userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_COLOR, editorType = "color")
    public void PrimaryColor(int i) {
        setPrimaryColor(i);
    }

    @SimpleProperty
    public int PrimaryColor() {
        return this.g;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "This is the primary color used for darker elements in Material UI.", userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_DARK_COLOR, editorType = "color")
    public void PrimaryColorDark(int i) {
        this.f494h = i;
    }

    @SimpleProperty
    public int PrimaryColorDark() {
        return this.f494h;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "This is the accent color used for highlights and other user interface accents.", userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_ACCENT_COLOR, editorType = "color")
    public void AccentColor(int i) {
        this.i = i;
    }

    @SimpleProperty
    public int AccentColor() {
        return this.i;
    }

    @SimpleProperty(description = "Sets the theme used by the application.", userVisible = false)
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_THEME, editorType = PropertyTypeConstants.PROPERTY_TYPE_THEME)
    public void Theme(String str) {
        if (SdkLevel.getLevel() < 11) {
            this.f = -1;
            a(this.f454a);
            return;
        }
        if (this.f490f) {
            if (str.equalsIgnoreCase("AppTheme")) {
                this.f = -16777216;
            } else {
                this.f = -1;
            }
            a(this.f454a);
        }
        this.f493g = false;
        if (str.equals("Theme.MaterialComponents")) {
            setAppInventorTheme(AppInventorCompatActivity.Theme.MATERIAL_DARK);
        } else if (str.equals(ComponentConstants.DEFAULT_THEME)) {
            setAppInventorTheme(AppInventorCompatActivity.Theme.MATERIAL);
        }
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Screen width (x-size).")
    public int Width() {
        Log.d(f445a, "Form.Width = " + this.f503k);
        return this.f503k;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Screen height (y-size).")
    public int Height() {
        Log.d(f445a, "Form.Height = " + this.f505l);
        return this.f505l;
    }

    @SimpleProperty(description = "Sets navigation bar color")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void NavigationBarColor(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            $context().getWindow().setNavigationBarColor(i);
        }
    }

    @SimpleProperty(description = "Sets status bar color")
    @DesignerProperty(defaultValue = ComponentConstants.DEFAULT_PRIMARY_DARK_COLOR, editorType = "color")
    public void StatusBarColor(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = $context().getWindow();
            window.clearFlags(Declaration.PUBLIC_ACCESS);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    @SimpleProperty(description = "The dotted version number of the platform, such as 4.2.2 or 10.0. This is platform specific and there is no guarantee that it has a particular format.")
    public String PlatformVersion() {
        return Build.VERSION.RELEASE;
    }

    public static void switchForm(String str) {
        String str2 = h;
        if (activeForm != null) {
            StringBuilder sb = new StringBuilder("");
            if (!str2.startsWith(YaVersion.ACCEPTABLE_COMPANION_PACKAGE)) {
                String str3 = h;
                sb.append(str3.substring(0, str3.lastIndexOf(46)));
                sb.append(".");
            }
            sb.append(str);
            activeForm.startNewForm(sb.toString(), null);
            return;
        }
        throw new IllegalStateException("activeForm is null");
    }

    public static void switchFormWithStartValue(String str, Object obj) {
        String str2 = h;
        if (activeForm != null) {
            StringBuilder sb = new StringBuilder("");
            if (!str2.startsWith(YaVersion.ACCEPTABLE_COMPANION_PACKAGE)) {
                String str3 = h;
                sb.append(str3.substring(0, str3.lastIndexOf(46)));
                sb.append(".");
            }
            sb.append(str);
            activeForm.startNewForm(sb.toString(), obj);
            return;
        }
        throw new IllegalStateException("activeForm is null");
    }

    protected void startNewForm(String str, Object obj) {
        String str2;
        String strJsonEncodeForForm;
        Log.i(f445a, "startNewForm:" + str);
        Intent intent = new Intent();
        String packageName = getPackageName();
        if (packageName.startsWith(YaVersion.ACCEPTABLE_COMPANION_PACKAGE)) {
            str2 = packageName + "." + str;
        } else {
            str2 = str;
        }
        intent.setClassName(this, str2);
        String str3 = obj == null ? "open another screen" : "open another screen with start value";
        if (obj != null) {
            Log.i(f445a, "StartNewForm about to JSON encode:" + obj);
            strJsonEncodeForForm = jsonEncodeForForm(obj, str3);
            Log.i(f445a, "StartNewForm got JSON encoding:" + strJsonEncodeForForm);
        } else {
            strJsonEncodeForForm = "";
        }
        intent.putExtra(f448c, strJsonEncodeForForm);
        this.f491g = str;
        Log.i(f445a, "about to start new form" + str);
        try {
            Log.i(f445a, "startNewForm starting activity:" + intent);
            startActivityForResult(intent, 1);
            AnimationUtil.ApplyOpenScreenAnimation(this, this.f462a);
        } catch (ActivityNotFoundException unused) {
            dispatchErrorOccurredEvent(this, str3, 902, str);
        }
    }

    protected static String jsonEncodeForForm(Object obj, String str) {
        String jsonRepresentation;
        Log.i(f445a, "jsonEncodeForForm -- creating JSON representation:" + obj.toString());
        try {
            jsonRepresentation = JsonUtil.getJsonRepresentation(obj);
        } catch (JSONException unused) {
            jsonRepresentation = "";
        }
        try {
            Log.i(f445a, "jsonEncodeForForm -- got JSON representation:" + jsonRepresentation);
        } catch (JSONException unused2) {
            Form form = activeForm;
            form.dispatchErrorOccurredEvent(form, str, 904, obj.toString());
            return jsonRepresentation;
        }
        return jsonRepresentation;
    }

    @SimpleEvent(description = "Event raised when another screen has closed and control has returned to this screen.")
    public void OtherScreenClosed(String str, Object obj) {
        Log.i(f445a, "Form " + this.formName + " OtherScreenClosed, otherScreenName = " + str + ", result = " + obj.toString());
        EventDispatcher.dispatchEvent(this, "OtherScreenClosed", str, obj);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void $add(AndroidViewComponent androidViewComponent) {
        this.f464a.add(androidViewComponent);
        this.f470a.add(androidViewComponent);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public List<? extends Component> getChildren() {
        return this.f470a;
    }

    public float deviceDensity() {
        return this.f449a;
    }

    public float compatScalingFactor() {
        return this.f474b;
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildWidth(final AndroidViewComponent androidViewComponent, final int i) {
        int iWidth = Width();
        if (iWidth == 0) {
            this.androidUIHandler.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.4
                @Override // java.lang.Runnable
                public void run() {
                    System.err.println("(Form)Width not stable yet... trying again");
                    Form.this.setChildWidth(androidViewComponent, i);
                }
            }, 100L);
        }
        System.err.println("Form.setChildWidth(): width = " + i + " parent Width = " + iWidth + " child = " + androidViewComponent);
        if (i <= -1000) {
            i = (iWidth * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastWidth(i);
        ViewUtil.setChildWidthForVerticalLayout(androidViewComponent.getView(), i);
    }

    @Override // com.google.appinventor.components.runtime.ComponentContainer
    public void setChildHeight(final AndroidViewComponent androidViewComponent, final int i) {
        if (Height() == 0) {
            this.androidUIHandler.postDelayed(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.5
                @Override // java.lang.Runnable
                public void run() {
                    System.err.println("(Form)Height not stable yet... trying again");
                    Form.this.setChildHeight(androidViewComponent, i);
                }
            }, 100L);
        }
        if (i <= -1000) {
            i = (Height() * (-(i + 1000))) / 100;
        }
        androidViewComponent.setLastHeight(i);
        ViewUtil.setChildHeightForVerticalLayout(androidViewComponent.getView(), i);
    }

    public static Form getActiveForm() {
        return activeForm;
    }

    public static String getStartText() {
        Form form = activeForm;
        if (form != null) {
            return form.startupValue;
        }
        throw new IllegalStateException("activeForm is null");
    }

    public static Object getStartValue() {
        Form form = activeForm;
        if (form != null) {
            return a(form.startupValue, "get start value");
        }
        throw new IllegalStateException("activeForm is null");
    }

    public static void finishActivity() {
        Form form = activeForm;
        if (form != null) {
            form.closeForm(null);
            return;
        }
        throw new IllegalStateException("activeForm is null");
    }

    public static void finishActivityWithResult(Object obj) {
        Form form = activeForm;
        if (form != null) {
            if (form instanceof ReplForm) {
                ((ReplForm) form).setResult(obj);
                activeForm.closeForm(null);
                return;
            } else {
                String strJsonEncodeForForm = jsonEncodeForForm(obj, "close screen with value");
                Intent intent = new Intent();
                intent.putExtra(f447b, strJsonEncodeForForm);
                activeForm.closeForm(intent);
                return;
            }
        }
        throw new IllegalStateException("activeForm is null");
    }

    public static void finishActivityWithTextResult(String str) {
        if (activeForm != null) {
            Intent intent = new Intent();
            intent.putExtra(f447b, str);
            activeForm.closeForm(intent);
            return;
        }
        throw new IllegalStateException("activeForm is null");
    }

    protected void closeForm(Intent intent) {
        if (intent != null) {
            setResult(-1, intent);
        }
        finish();
        AnimationUtil.ApplyCloseScreenAnimation(this, this.f476b);
    }

    public static void finishApplication() {
        Form form = activeForm;
        if (form != null) {
            form.closeApplicationFromBlocks();
            return;
        }
        throw new IllegalStateException("activeForm is null");
    }

    protected void closeApplicationFromBlocks() {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        h();
    }

    private void h() {
        f446a = true;
        finish();
        if (this.formName.equals("Screen1")) {
            System.exit(0);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        this.f453a = menu;
        ((MenuBuilder) menu).setOptionalIconsVisible(true);
        if (this.o && this.p) {
            addAboutInfoToMenu(menu);
        }
        Iterator<OnCreateOptionsMenuListener> it = this.f501j.iterator();
        while (it.hasNext()) {
            it.next().onCreateOptionsMenu(menu);
        }
        MenuInitialize();
        return true;
    }

    public void addExitButtonToMenu(Menu menu) {
        menu.add(0, 0, 1, "Stop this application").setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.appinventor.components.runtime.Form.6
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                Form.this.i();
                return true;
            }
        }).setIcon(R.drawable.ic_notification_clear_all);
    }

    public void addAboutInfoToMenu(Menu menu) {
        menu.add("About this application").setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.appinventor.components.runtime.Form.7
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                Form.this.j();
                return true;
            }
        });
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            TitleBarBackButtonClick();
            return true;
        }
        Iterator<OnOptionsItemSelectedListener> it = this.f504k.iterator();
        while (it.hasNext()) {
            if (it.next().onOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Runnable runnable = new Runnable() { // from class: com.google.appinventor.components.runtime.Form.8
            @Override // java.lang.Runnable
            public void run() {
                Form.this.g();
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.google.appinventor.components.runtime.Form.9
            @Override // java.lang.Runnable
            public void run() {
            }
        };
        Notifier.twoButtonDialog(this, "Stop this application and exit? You'll need to relaunch the application to use it again.", "Stop application?", "Stop and exit", "Don't stop", false, runnable, runnable2, runnable2);
    }

    void c() {
        this.f500j = "<p><small>Language translation powered by Yandex.Translate</small></p>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Notifier.oneButtonAlert(this, (this.f482d + "<p><small><em>Invented Niotron<br>niotron.com</em></small></p>" + this.f500j).replaceAll("\\n", "<br>"), "About this app", "Got it");
    }

    public void clear() {
        Log.d(f445a, "Form " + this.formName + " clear called");
        this.f464a.getLayoutManager().removeAllViews();
        FrameLayout frameLayout = this.f454a;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f454a = null;
        }
        e();
        this.f478b.clear();
        this.f483d.clear();
        this.f486e.clear();
        this.f489f.clear();
        this.f492g.clear();
        this.f495h.clear();
        this.f498i.clear();
        this.f501j.clear();
        this.f504k.clear();
        this.screenInitialized = false;
        Iterator<OnClearListener> it = this.f480c.iterator();
        while (it.hasNext()) {
            it.next().onClear();
        }
        this.f480c.clear();
        System.err.println("Form.clear() About to do moby GC!");
        System.gc();
        this.f469a.clear();
    }

    public void deleteComponent(Object obj) {
        if (obj instanceof OnStopListener) {
            this.f478b.remove(obj);
        }
        if (obj instanceof OnNewIntentListener) {
            this.f483d.remove(obj);
        }
        if (obj instanceof OnResumeListener) {
            this.f486e.remove(obj);
        }
        if (obj instanceof OnOrientationChangeListener) {
            this.f489f.remove(obj);
        }
        if (obj instanceof OnPauseListener) {
            this.f492g.remove(obj);
        }
        if (obj instanceof OnDestroyListener) {
            this.f495h.remove(obj);
        }
        if (obj instanceof OnInitializeListener) {
            this.f498i.remove(obj);
        }
        if (obj instanceof OnCreateOptionsMenuListener) {
            this.f501j.remove(obj);
        }
        if (obj instanceof OnOptionsItemSelectedListener) {
            this.f504k.remove(obj);
        }
        if (obj instanceof Deleteable) {
            ((Deleteable) obj).onDelete();
        }
    }

    public void dontGrabTouchEventsForComponent() {
        this.f454a.requestDisallowInterceptTouchEvent(true);
    }

    protected boolean toastAllowed() {
        long jNanoTime = System.nanoTime();
        if (jNanoTime <= this.f475b + a) {
            return false;
        }
        this.f475b = jNanoTime;
        return true;
    }

    public void callInitialize(Object obj) throws Throwable {
        try {
            Method method = obj.getClass().getMethod("Initialize", (Class[]) null);
            try {
                Log.i(f445a, "calling Initialize method for Object " + obj.toString());
                method.invoke(obj, (Object[]) null);
            } catch (InvocationTargetException e2) {
                Log.i(f445a, "invoke exception: " + e2.getMessage());
                throw e2.getTargetException();
            }
        } catch (NoSuchMethodException unused) {
        } catch (SecurityException e3) {
            Log.i(f445a, "Security exception " + e3.getMessage());
        }
    }

    public synchronized Bundle fullScreenVideoAction(int i, VideoPlayer videoPlayer, Object obj) {
        return this.f467a.performAction(i, videoPlayer, obj);
    }

    private void a(View view) {
        Drawable colorDrawable;
        Drawable drawable = this.f451a;
        if (this.f485e != "" && drawable != null) {
            colorDrawable = drawable.getConstantState().newDrawable();
            int i = this.f;
            colorDrawable.setColorFilter(i != 0 ? i : -1, PorterDuff.Mode.DST_OVER);
        } else {
            int i2 = this.f;
            colorDrawable = new ColorDrawable(i2 != 0 ? i2 : -1);
        }
        ViewUtil.setBackgroundImage(view, colorDrawable);
        view.invalidate();
    }

    public static boolean getCompatibilityMode() {
        return k;
    }

    @SimpleFunction(description = "Hide the onscreen soft keyboard.")
    public void HideKeyboard() {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = this.f454a;
        }
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    @SimpleFunction(description = "Keeps the screen on")
    public void KeepScreeenOn() {
        $context().getWindow().addFlags(128);
    }

    protected void updateTitle() {
        this.themeHelper.setTitle(this.title);
    }

    public boolean isDarkTheme() {
        return this.f493g;
    }

    public boolean isDeniedPermission(String str) {
        return Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(this, str) == -1;
    }

    public void assertPermission(String str) {
        if (isDeniedPermission(str)) {
            throw new PermissionException(str);
        }
    }

    @SimpleFunction(description = "Checks whether the mentioned permission has been granted, it will return true or false.")
    public boolean IsPermissionGranted(@Options(Permission.class) String str) {
        return ContextCompat.checkSelfPermission($context(), str) == 0;
    }

    @SimpleFunction(description = "When Verifying that all the permissions mentioned in the list have been allowed, it will return true or false.")
    public boolean AreMultiplePermissionGranted(YailList yailList) {
        Boolean bool = true;
        for (String str : yailList.toStringArray()) {
            if (ContextCompat.checkSelfPermission($context(), str) != 0) {
                bool = false;
            }
        }
        return bool.booleanValue();
    }

    public void askPermission(final String str, final PermissionResultHandler permissionResultHandler) {
        if (!isDeniedPermission(str)) {
            permissionResultHandler.HandlePermissionResponse(str, true);
        } else {
            this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.10
                @Override // java.lang.Runnable
                public void run() {
                    int iNextInt = Form.this.f472a.nextInt(Form.MAX_PERMISSION_NONCE);
                    Log.d(Form.f445a, "askPermission: permission = " + str + " requestCode = " + iNextInt);
                    Form.this.f477b.put(Integer.valueOf(iNextInt), permissionResultHandler);
                    ActivityCompat.requestPermissions(this, new String[]{str}, iNextInt);
                }
            });
        }
    }

    public void askPermission(final BulkPermissionRequest bulkPermissionRequest) {
        final List<String> permissions = bulkPermissionRequest.getPermissions();
        Iterator<String> it = permissions.iterator();
        while (it.hasNext()) {
            if (!isDeniedPermission(it.next())) {
                it.remove();
            }
        }
        if (permissions.size() == 0) {
            bulkPermissionRequest.onGranted();
        } else {
            this.androidUIHandler.post(new Runnable() { // from class: com.google.appinventor.components.runtime.Form.11
                @Override // java.lang.Runnable
                public void run() {
                    final Iterator it2 = permissions.iterator();
                    Form.this.askPermission((String) it2.next(), new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.Form.11.1

                        /* renamed from: a, reason: collision with other field name */
                        final List<String> f515a = new ArrayList();

                        @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                        public void HandlePermissionResponse(String str, boolean z) {
                            if (!z) {
                                this.f515a.add(str);
                            }
                            if (it2.hasNext()) {
                                Form.this.askPermission((String) it2.next(), this);
                            } else if (this.f515a.size() == 0) {
                                bulkPermissionRequest.onGranted();
                            } else {
                                bulkPermissionRequest.onDenied((String[]) this.f515a.toArray(new String[0]));
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionResultHandler permissionResultHandler = this.f477b.get(Integer.valueOf(i));
        if (permissionResultHandler == null) {
            Log.e(f445a, "Received permission response which we cannot match.");
            return;
        }
        if (iArr.length > 0) {
            if (iArr[0] == 0) {
                permissionResultHandler.HandlePermissionResponse(strArr[0], true);
            } else {
                permissionResultHandler.HandlePermissionResponse(strArr[0], false);
            }
        } else {
            Log.d(f445a, "onRequestPermissionsResult: grantResults.length = " + iArr.length + " requestCode = " + i);
        }
        this.f477b.remove(Integer.valueOf(i));
    }

    public boolean doesAppDeclarePermission(String str) {
        return this.f473a.contains(str);
    }

    public String getAssetPath(String str) {
        return ASSETS_PREFIX + str;
    }

    public String getCachePath(String str) {
        return "file://" + new java.io.File(getCacheDir(), str).getAbsolutePath();
    }

    public String getDefaultPath(String str) {
        return FileUtil.resolveFileName(this, str, this.f460a);
    }

    public String getPrivatePath(String str) {
        return "file://" + new java.io.File(getFilesDir(), str).getAbsolutePath();
    }

    public InputStream openAsset(String str) throws IOException {
        return a(getAssetPath(str));
    }

    public String getAssetPathForExtension(Component component, String str) throws FileNotFoundException {
        return ASSETS_PREFIX + component.getClass().getPackage().getName() + "/" + str;
    }

    public InputStream openAssetForExtension(Component component, String str) throws IOException {
        return a(getAssetPathForExtension(component, str));
    }

    InputStream a(String str) throws IOException {
        if (str.startsWith(ASSETS_PREFIX)) {
            return getAssets().open(str.substring(22));
        }
        if (str.startsWith("file:")) {
            return FileUtil.openFile(this, URI.create(str));
        }
        return FileUtil.openFile(this, str);
    }

    public Bitmap getBitmapFromAsset(String str) throws IOException {
        if (str.startsWith(ASSETS_PREFIX)) {
            return BitmapFactory.decodeStream(getAssets().open(str.substring(22)));
        }
        if (str.startsWith("file:")) {
            getAssets();
            return BitmapFactory.decodeStream(FileUtil.openFile(URI.create(str)));
        }
        getAssets();
        return BitmapFactory.decodeStream(FileUtil.openFile(str));
    }

    public DrawerLayout getDrawerLayout() {
        return this.f457a;
    }

    public void enableHamburger() {
        ActionBarDrawerToggle actionBarDrawerToggle = new ActionBarDrawerToggle(this, this.f457a, this.toolbar, R.string.untitled, R.string.untitled);
        this.f455a = actionBarDrawerToggle;
        actionBarDrawerToggle.setDrawerIndicatorEnabled(true);
        this.f455a.setDrawerSlideAnimationEnabled(true);
        this.f455a.syncState();
        this.f455a.getDrawerArrowDrawable().setColor(this.m);
    }

    public ActionBarDrawerToggle getToggle() {
        return this.f455a;
    }

    public ExtendedFloatingActionButton getFAB() {
        return this.f459a;
    }

    public void setFAB(ExtendedFloatingActionButton extendedFloatingActionButton) {
        this.f459a = extendedFloatingActionButton;
        this.f456a.addView(extendedFloatingActionButton);
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams();
        layoutParams.gravity = 8388693;
        this.f459a.setLayoutParams(layoutParams);
    }
}
