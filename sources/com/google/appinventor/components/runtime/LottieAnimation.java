package com.google.appinventor.components.runtime;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.airbnb.lottie.LottieAnimationView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.QUtil;
import com.pnikosis.materialishprogress.BuildConfig;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@DesignerComponent(androidMinSdk = 16, category = ComponentCategory.ANIMATION, description = "Lottie Animation lets you add Custom Animation from Lottie. <br>The Source File should be a .json file or a Url Pointing to it. <br> SDK Version: 3.5.0", iconName = "images/lottie Animation.png", nonVisible = false, version = 1)
@UsesLibraries(libraries = "lottie.jar,lottie.aar,okio.jar")
@SimpleObject
/* loaded from: classes.dex */
public class LottieAnimation extends AndroidViewComponent {
    private float a;

    /* renamed from: a, reason: collision with other field name */
    private Context f735a;

    /* renamed from: a, reason: collision with other field name */
    private LottieAnimationView f736a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f737a;
    private float b;

    public LottieAnimation(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f737a = false;
        this.a = 1.0f;
        this.b = 1.0f;
        this.f735a = componentContainer.$context();
        this.f736a = new LottieAnimationView(this.f735a);
        componentContainer.$add(this);
        this.f736a.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.google.appinventor.components.runtime.LottieAnimation.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                LottieAnimation.this.AnimationCanceled();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LottieAnimation.this.AnimationEnded();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                LottieAnimation.this.AnimationRepeated();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LottieAnimation.this.AnimationStarted();
            }
        });
        this.f736a.setOnClickListener(new View.OnClickListener() { // from class: com.google.appinventor.components.runtime.LottieAnimation.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LottieAnimation.this.Click();
            }
        });
        EndFrame(100);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f736a;
    }

    @SimpleFunction(description = "Returns the current frame")
    public int GetCurrentFrame() {
        return this.f736a.getFrame();
    }

    @SimpleFunction(description = "Cancels the animation")
    public void CancelAnimation() {
        this.f736a.cancelAnimation();
    }

    @SimpleFunction(description = "Checks if the amination is going on")
    public boolean IsAnimating() {
        return this.f736a.isAnimating();
    }

    @SimpleFunction(description = "Pauses the animation")
    public void PauseAnimation() {
        this.f736a.pauseAnimation();
    }

    @SimpleFunction(description = "Resumes the animation")
    public void ResumeAnimation() {
        this.f736a.resumeAnimation();
    }

    @SimpleFunction(description = "Sets the animation frame")
    public void SetAnimationFrame(int i) {
        this.f736a.setFrame(i);
    }

    @SimpleFunction(description = "Starts the animation")
    public void StartAnimation() {
        this.f736a.setRepeatMode(this.f737a ? 1 : 0);
        this.f736a.setSpeed(this.a);
        this.f736a.playAnimation();
        this.f736a.setScale(this.b);
    }

    @SimpleEvent(description = "Cancels the animation")
    public void AnimationCanceled() {
        EventDispatcher.dispatchEvent(this, "AnimationCanceled", new Object[0]);
    }

    @SimpleEvent(description = "Animation ended")
    public void AnimationEnded() {
        EventDispatcher.dispatchEvent(this, "AnimationEnded", new Object[0]);
    }

    @SimpleEvent(description = "Animation repeated")
    public void AnimationRepeated() {
        EventDispatcher.dispatchEvent(this, "AnimationRepeated", new Object[0]);
    }

    @SimpleEvent(description = "Animation started")
    public void AnimationStarted() {
        EventDispatcher.dispatchEvent(this, "AnimationStarted", new Object[0]);
    }

    @SimpleEvent(description = "Animation clicked")
    public final void Click() {
        EventDispatcher.dispatchEvent(this, "Click", new Object[0]);
    }

    @SimpleProperty(description = "Set the speed of the animation.")
    @DesignerProperty(defaultValue = BuildConfig.VERSION_NAME, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public final void AnimationSpeed(float f) {
        this.a = f;
    }

    @SimpleProperty(description = "Set the Scale of the animation")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_FLOAT)
    public final void Scale(float f) {
        this.b = f;
    }

    @SimpleProperty(description = "Set the Ending Frame")
    @DesignerProperty(defaultValue = "120", editorType = "integer")
    public final void EndFrame(int i) {
        this.f736a.setMaxFrame(i);
    }

    @SimpleProperty(description = "Set Animation Loop")
    @DesignerProperty(defaultValue = "false", editorType = "boolean")
    public final void Loop(boolean z) {
        this.f737a = z;
    }

    @SimpleProperty(description = "Set The Json File URL")
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_ASSET)
    public final void Source(String str) throws IOException {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f736a.setAnimationFromUrl(str);
            return;
        }
        try {
            if (this.container.$form() instanceof ReplForm) {
                String strA = a(str, false);
                StringBuilder sb = new StringBuilder();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(strA));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                            sb.append('\n');
                        } else {
                            bufferedReader.close();
                            this.f736a.setAnimationFromJson(sb.toString());
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(this.f735a, "Json file not found", 0).show();
                }
            } else {
                this.f736a.setAnimation(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Toast.makeText(this.f735a, "Json file not found", 0).show();
        }
    }

    @SimpleProperty(description = "Set the Starting Frame")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public final void StartFrame(int i) {
        this.f736a.setMinFrame(i);
    }

    @SimpleEvent(description = "Called when Some Error Happens")
    @Deprecated
    public void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccurred", str);
    }

    private String a(String str, boolean z) {
        java.io.File filesDir;
        if (str.startsWith("/")) {
            return QUtil.getExternalStoragePath(this.container.$form(), false, z) + str;
        }
        if (this.container.$form().isRepl()) {
            filesDir = new java.io.File(QUtil.getReplAssetPath(this.container.$form(), false));
        } else {
            filesDir = this.container.$form().getFilesDir();
        }
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }
        return filesDir.getPath() + "/" + str;
    }
}
