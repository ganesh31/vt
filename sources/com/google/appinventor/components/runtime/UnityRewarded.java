package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.ACCESS_NETWORK_STATE, android.permission.INTERNET, com.google.android.gms.permission.AD_ID")
@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Rewarded Ads are full-screen ads where users are rewarded for watching the ads completely. <br> SDK Version: 4.7.1", iconName = "images/unityRewarded.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "unity-ads.aar, unity-ads.jar, unity-scaradapter-1920.jar, unity-scaradapter-1950.jar, unity-scaradapter-2000.jar,unity-scaradapter-2100.jar, unity-scaradapter-common.jar, okhttp.jar, okio.jar, startup-runtime.aar, startup-runtime.jar, webkit.aar, webkit.jar,kotlin-stdlib-jdk8.jar, kotlin-stdlib-jdk7.jar, kotlin-stdlib.jar, kotlin-stdlib-common.jar, kotlin-android-extensions-runtime.jar, jetbrains-annotations.jar,kotlinx-coroutines-core-jvm.jar, kotlinx-coroutines.jar")
/* loaded from: classes.dex */
public final class UnityRewarded extends AndroidNonvisibleComponent implements IUnityAdsInitializationListener {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1719a;

    /* renamed from: a, reason: collision with other field name */
    private String f1720a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1721a;

    public UnityRewarded(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1720a = "";
        this.f1721a = false;
        this.f1719a = componentContainer.$context();
        this.a = componentContainer.$context();
    }

    @SimpleFunction(description = "Initialize the SDK. Set testMode to true to see test ads")
    public void InitializeSdk(String str, boolean z) {
        UnityAds.initialize(this.f1719a, str, z);
    }

    @SimpleFunction(description = "Load a Rewarded Ad")
    public void LoadAd(String str) {
        this.f1720a = str;
        UnityAds.load(str, new IUnityAdsLoadListener() { // from class: com.google.appinventor.components.runtime.UnityRewarded.1
            public void onUnityAdsAdLoaded(String str2) {
                UnityRewarded.this.AdLoaded();
            }

            public void onUnityAdsFailedToLoad(String str2, UnityAds.UnityAdsLoadError unityAdsLoadError, String str3) {
                UnityRewarded.this.AdFailedToLoad(unityAdsLoadError.toString());
            }
        });
    }

    @SimpleFunction(description = "Display a Rewarded Ad")
    public void ShowAd() {
        UnityAds.show(this.a, this.f1720a, new IUnityAdsShowListener() { // from class: com.google.appinventor.components.runtime.UnityRewarded.2
            public void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                UnityRewarded.this.AdFailedToShow(unityAdsShowError.toString());
            }

            public void onUnityAdsShowStart(String str) {
                UnityRewarded.this.AdStarted();
            }

            public void onUnityAdsShowClick(String str) {
                UnityRewarded.this.AdClicked();
            }

            public void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                int i = AnonymousClass3.a[unityAdsShowCompletionState.ordinal()];
                UnityRewarded.this.AdFinished(i != 1 ? i != 2 ? "Unknown" : "Completed" : "Skipped");
            }
        });
    }

    /* renamed from: com.google.appinventor.components.runtime.UnityRewarded$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UnityAds.UnityAdsShowCompletionState.values().length];
            a = iArr;
            try {
                iArr[UnityAds.UnityAdsShowCompletionState.SKIPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UnityAds.UnityAdsShowCompletionState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @SimpleEvent(description = "Ad Loaded")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleEvent(description = "Ad Clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed To Load")
    public void AdFailedToLoad(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", str);
    }

    @SimpleEvent(description = "Ad Started Playing")
    public void AdStarted() {
        EventDispatcher.dispatchEvent(this, "AdStarted", new Object[0]);
    }

    @SimpleEvent(description = "Ad Finished Playing. The status returns if its Skipped, Completed or if error occurred")
    public void AdFinished(String str) {
        EventDispatcher.dispatchEvent(this, "AdFinished", str);
    }

    @SimpleEvent(description = "Ad Failed to Display")
    public void AdFailedToShow(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToShow", str);
    }

    @SimpleEvent(description = "Ad Initialization Complete")
    public void InitializationComplete() {
        EventDispatcher.dispatchEvent(this, "InitializationComplete", new Object[0]);
    }

    @SimpleEvent(description = "Ad Initialization Failed")
    public void InitializationFailed(String str) {
        EventDispatcher.dispatchEvent(this, "InitializationFailed", str);
    }

    public void onInitializationComplete() {
        InitializationComplete();
    }

    public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        InitializationFailed(str);
    }
}
