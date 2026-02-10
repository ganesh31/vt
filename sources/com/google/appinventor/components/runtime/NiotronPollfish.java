package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.widget.Toast;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PollfishIconPosition;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.pollfish.Pollfish;
import com.pollfish.builder.Params;
import com.pollfish.builder.Position;
import com.pollfish.callback.PollfishClosedListener;
import com.pollfish.callback.PollfishOpenedListener;
import com.pollfish.callback.PollfishSurveyCompletedListener;
import com.pollfish.callback.PollfishSurveyNotAvailableListener;
import com.pollfish.callback.PollfishSurveyReceivedListener;
import com.pollfish.callback.PollfishUserNotEligibleListener;
import com.pollfish.callback.PollfishUserRejectedSurveyListener;
import com.pollfish.callback.SurveyInfo;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, com.google.android.gms.permission.AD_ID")
@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Pollfish ad component for surveys provided by pollfish. <br> SDK Version: 6.4.0", iconName = "images/niotronPollfish.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "pollfish.aar,pollfish.jar,kotlin-stdlib.jar, kotlin-stdlib-common.jar, kotlin-android-extensions-runtime.jar, kotlin-stdlib-jdk7.jar, jetbrains-annotations.jar,play-services-ads.aar, play-services-ads.jar, browser-1.0.0.aar, browser-1.0.0.jar, play-services-ads-base.aar, play-services-ads-base.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-basement.aar, play-services-basement.jar, play-services-ads-lite.aar, play-services-ads-lite.jar, play-services-measurement-sdk-api.aar, play-services-measurement-sdk-api.jar, play-services-measurement-base.aar, play-services-measurement-base.jar, work-runtime.aar, work-runtime.jar, user-messaging-platform.aar, user-messaging-platform.jar, play-services-tasks.jar, play-services-tasks.aar, play-services-appset.jar, play-services-appset.aar")
/* loaded from: classes.dex */
public class NiotronPollfish extends AndroidNonvisibleComponent implements PollfishClosedListener, PollfishOpenedListener, PollfishSurveyCompletedListener, PollfishSurveyNotAvailableListener, PollfishSurveyReceivedListener, PollfishUserNotEligibleListener, PollfishUserRejectedSurveyListener {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1174a;

    /* renamed from: a, reason: collision with other field name */
    private Params f1175a;

    /* renamed from: a, reason: collision with other field name */
    private Position f1176a;

    /* renamed from: a, reason: collision with other field name */
    private String f1177a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1178a;
    private final String b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f1179b;
    private boolean c;

    @SimpleProperty(description = "Set the api key here", userVisible = false)
    @DesignerProperty
    public void ApiKey(String str) {
    }

    public NiotronPollfish(ComponentContainer componentContainer) throws PackageManager.NameNotFoundException {
        super(componentContainer.$form());
        this.f1176a = Position.BOTTOM_RIGHT;
        this.f1178a = true;
        this.f1179b = true;
        this.c = true;
        this.b = "f60355d8-94c2-4b21-a6ac-3d4479b867fc";
        this.f1174a = componentContainer.$context();
        this.a = componentContainer.$context();
        if (this.form instanceof ReplForm) {
            this.f1177a = "f60355d8-94c2-4b21-a6ac-3d4479b867fc";
            this.f1178a = true;
            return;
        }
        String strA = a(this.f1174a);
        this.f1177a = strA;
        if (strA == null || strA.equals("pollfish-default-api-key")) {
            throw new YailRuntimeError("Put your pollfish api key in settings menu", "Pollfish API Key Error");
        }
    }

    @SimpleFunction(description = "Show the survey")
    public void Show() {
        Pollfish.show();
    }

    @SimpleProperty(description = "Set rewarded mode")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void RewardedMode(boolean z) {
        this.c = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean RewardedMode() {
        return this.f1179b;
    }

    @SimpleProperty(description = "Set to true if \"offerwall mode\" needed, set to false for \"single survey\"")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void OfferWallMode(boolean z) {
        this.f1179b = z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "returns true if \"offerwall mode\", false for \"single survey\"")
    public boolean OfferWallMode() {
        return this.f1179b;
    }

    @SimpleProperty(description = "Set the test mode")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void TestMode(boolean z) {
        this.f1178a = (this.form instanceof ReplForm) || z;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public boolean TestMode() {
        return this.f1178a;
    }

    @SimpleProperty(description = "Set pollfish icon position")
    public void IconPosition(@Options(PollfishIconPosition.class) String str) {
        if (str == PollfishIconPosition.BottomLeft.toUnderlyingValue()) {
            this.f1176a = Position.BOTTOM_LEFT;
            return;
        }
        if (str == PollfishIconPosition.BottomRight.toUnderlyingValue()) {
            this.f1176a = Position.BOTTOM_RIGHT;
            return;
        }
        if (str == PollfishIconPosition.TopLeft.toUnderlyingValue()) {
            this.f1176a = Position.TOP_LEFT;
            return;
        }
        if (str == PollfishIconPosition.TopRight.toUnderlyingValue()) {
            this.f1176a = Position.TOP_RIGHT;
        } else if (str == PollfishIconPosition.MiddleLeft.toUnderlyingValue()) {
            this.f1176a = Position.MIDDLE_LEFT;
        } else {
            if (str == PollfishIconPosition.MiddleRight.toUnderlyingValue()) {
                this.f1176a = Position.MIDDLE_RIGHT;
                return;
            }
            throw new YailRuntimeError("Not valid icon position in pollfish", "Invalid Input");
        }
    }

    @SimpleFunction(description = "Hide the survey")
    public void Hide() {
        Pollfish.hide();
    }

    @SimpleEvent(description = "Triggers when pollfish closed")
    public void Closed() {
        EventDispatcher.dispatchEvent(this, "Closed", new Object[0]);
    }

    @SimpleEvent(description = "Triggers when pollfish survey completed")
    public void SurveyCompleted(String str) {
        EventDispatcher.dispatchEvent(this, "SurveyCompleted", str);
    }

    @SimpleEvent(description = "Triggers when pollfish opened")
    public void Opened() {
        EventDispatcher.dispatchEvent(this, "Opened", new Object[0]);
    }

    @SimpleEvent(description = "Triggers when pollfish survey received")
    public void SurveyReceived(String str) {
        EventDispatcher.dispatchEvent(this, "SurveyReceived", str);
    }

    @SimpleEvent(description = "Triggers when pollfish survey not available")
    public void SurveyNotAvailable() {
        EventDispatcher.dispatchEvent(this, "SurveyNotAvailable", new Object[0]);
    }

    @SimpleEvent(description = "Triggers when user not eligible")
    public void UserNotEligible() {
        EventDispatcher.dispatchEvent(this, "UserNotEligible", new Object[0]);
    }

    @SimpleEvent(description = "Triggers when user rejected pollfish survey")
    public void UserRejectedSurvey() {
        EventDispatcher.dispatchEvent(this, "UserRejectedSurvey", new Object[0]);
    }

    public void onPollfishClosed() {
        Closed();
    }

    public void onPollfishSurveyCompleted(SurveyInfo surveyInfo) {
        String str;
        if (surveyInfo == null) {
            str = "";
        } else {
            str = "{Reward Name : " + surveyInfo.getRewardName() + ",Reward Value : " + surveyInfo.getRewardValue() + ",CPA : " + surveyInfo.getSurveyCPA() + ",IR : " + surveyInfo.getSurveyIR() + ",LOI : " + surveyInfo.getSurveyLOI() + "}";
        }
        SurveyCompleted(str);
    }

    public void onPollfishOpened() {
        Opened();
    }

    public void onPollfishSurveyReceived(SurveyInfo surveyInfo) {
        String str;
        if (surveyInfo == null) {
            str = "";
        } else {
            str = "{Reward Name : " + surveyInfo.getRewardName() + ",Reward Value : " + surveyInfo.getRewardValue() + ",CPA : " + surveyInfo.getSurveyCPA() + ",IR : " + surveyInfo.getSurveyIR() + ",LOI : " + surveyInfo.getSurveyLOI() + "}";
        }
        SurveyReceived(str);
    }

    public void onPollfishSurveyNotAvailable() {
        SurveyNotAvailable();
    }

    public void onUserNotEligible() {
        UserNotEligible();
    }

    public void onUserRejectedSurvey() {
        UserRejectedSurvey();
    }

    @SimpleFunction
    public void InitializePollfish() {
        Toast.makeText(this.f1174a, "Initialized with API : " + this.f1177a.trim(), 0).show();
        this.f1175a = new Params.Builder(this.f1177a.trim()).releaseMode(this.f1178a ^ true).rewardMode(this.c).offerwallMode(this.f1179b).indicatorPosition(this.f1176a).pollfishClosedListener(this).pollfishOpenedListener(this).pollfishSurveyCompletedListener(this).pollfishSurveyNotAvailableListener(this).pollfishUserNotEligibleListener(this).pollfishUserRejectedSurveyListener(this).build();
        Toast.makeText(this.f1174a, "Initialized with API : " + this.f1177a.trim(), 0).show();
        Pollfish.initWith(this.a, this.f1175a);
    }

    private String a(Context context) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData.getString("pollfishapikey", null);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
