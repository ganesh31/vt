package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.android.play.core.review.testing.FakeReviewManager;
import com.google.android.play.core.tasks.OnCompleteListener;
import com.google.android.play.core.tasks.Task;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.FOREGROUND_SERVICE")
@DesignerComponent(category = ComponentCategory.EXTRAS, description = "A new component ", iconName = "images/niotronInAppReview.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "play-core.aar, play-core.jar")
/* loaded from: classes.dex */
public final class NiotronInAppReview extends AndroidNonvisibleComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1054a;

    /* renamed from: a, reason: collision with other field name */
    private ReviewInfo f1055a;

    /* renamed from: a, reason: collision with other field name */
    private ReviewManager f1056a;

    public NiotronInAppReview(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1054a = componentContainer.$context();
        this.a = componentContainer.$context();
        ReviewManager fakeReviewManager = componentContainer.$form() instanceof ReplForm ? new FakeReviewManager(this.f1054a) : ReviewManagerFactory.create(this.f1054a);
        this.f1056a = fakeReviewManager;
        fakeReviewManager.requestReviewFlow().addOnCompleteListener(new OnCompleteListener<ReviewInfo>() { // from class: com.google.appinventor.components.runtime.NiotronInAppReview.1
            @Override // com.google.android.play.core.tasks.OnCompleteListener
            public void onComplete(Task<ReviewInfo> task) {
                if (task.isSuccessful()) {
                    NiotronInAppReview.this.Initialized();
                    NiotronInAppReview.this.f1055a = task.getResult();
                    return;
                }
                NiotronInAppReview.this.ErrorInitializing();
            }
        });
    }

    @SimpleFunction(description = "Request for opening review form")
    public void OpenReviewForm() {
        this.f1056a.launchReviewFlow(this.a, this.f1055a).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: com.google.appinventor.components.runtime.NiotronInAppReview.2
            @Override // com.google.android.play.core.tasks.OnCompleteListener
            public void onComplete(Task<Void> task) {
                NiotronInAppReview.this.ReviewCompleted();
            }
        });
    }

    @SimpleEvent(description = "SDK initialized")
    public void Initialized() {
        EventDispatcher.dispatchEvent(this, "Initialized", new Object[0]);
    }

    @SimpleEvent(description = "Error initializing the SDK")
    public void ErrorInitializing() {
        EventDispatcher.dispatchEvent(this, "ErrorInitializing", new Object[0]);
    }

    @SimpleEvent(description = "Review completed")
    public void ReviewCompleted() {
        EventDispatcher.dispatchEvent(this, "ReviewCompleted", new Object[0]);
    }
}
