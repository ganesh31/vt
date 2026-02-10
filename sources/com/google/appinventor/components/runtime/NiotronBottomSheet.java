package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;

@DesignerComponent(category = ComponentCategory.MATERIAL, description = "", iconName = "images/bottomsheet.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NiotronBottomSheet extends AndroidNonvisibleComponent implements Component {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private final Context f895a;

    /* renamed from: a, reason: collision with other field name */
    private View f896a;

    /* renamed from: a, reason: collision with other field name */
    private BottomSheetDialog f897a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f898a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f899a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f900b;

    public NiotronBottomSheet(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f899a = true;
        this.f900b = true;
        this.a = -1;
        this.b = 0;
        this.f898a = componentContainer;
        this.f895a = componentContainer.$context();
    }

    @SimpleFunction(description = "Initializes the provided Component/Layout as BottomSheet")
    public void InitializeDialog(AndroidViewComponent androidViewComponent) {
        try {
            View view = androidViewComponent.getView();
            this.f896a = view;
            ((ViewGroup) view.getParent()).removeView(this.f896a);
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.f895a);
            this.f897a = bottomSheetDialog;
            bottomSheetDialog.setContentView(this.f896a);
            b();
        } catch (Exception unused) {
        }
    }

    @SimpleEvent(description = "Triggeres when BottomSheet opened")
    public void BottomSheetOpened() {
        EventDispatcher.dispatchEvent(this, "BottomSheetOpened", new Object[0]);
    }

    @SimpleEvent(description = "Triggeres when BottomSheet dismissed")
    public void BottomSheetDismissed() {
        EventDispatcher.dispatchEvent(this, "BottomSheetDismissed", new Object[0]);
    }

    @SimpleEvent(description = "Triggeres when BottomSheet canceled")
    public void BottomSheetCanceled() {
        EventDispatcher.dispatchEvent(this, "BottomSheetCanceled", new Object[0]);
    }

    @SimpleFunction(description = "Shows the bottomsheet")
    public void ShowDialog() {
        BottomSheetDialog bottomSheetDialog = this.f897a;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.show();
        }
    }

    @SimpleFunction(description = "Hides the bottomsheet")
    public void HideDialog() {
        BottomSheetDialog bottomSheetDialog = this.f897a;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    @SimpleProperty(description = "Makes the dialog cancleable")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Cancelable(boolean z) {
        BottomSheetDialog bottomSheetDialog = this.f897a;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setCancelable(z);
        }
    }

    @SimpleProperty(description = "Returns if the dialog cancleable")
    public boolean Cancelable() {
        if (this.f897a != null) {
            return this.f899a;
        }
        return true;
    }

    @SimpleProperty(description = "Makes the dialog cancleable when touvhed outside of the dialog")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void CancelOnOutsideTouch(boolean z) {
        BottomSheetDialog bottomSheetDialog = this.f897a;
        if (bottomSheetDialog != null) {
            this.f900b = true;
            bottomSheetDialog.setCanceledOnTouchOutside(z);
        }
    }

    @SimpleProperty(description = "Specifies the background color of the bottom sheet")
    @DesignerProperty(defaultValue = Component.DEFAULT_VALUE_COLOR_WHITE, editorType = "color")
    public void BackgroundColor(int i) {
        this.a = i;
    }

    @SimpleProperty(description = "Returns the background color of the bottom sheet")
    public int BackgroundColor() {
        return this.a;
    }

    @SimpleProperty(description = "Specifies the corner radius of the bottom sheet")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_CHOICE, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void CornerRadius(int i) {
        this.b = i;
    }

    @SimpleProperty(description = "Returns the  corner radius of the bottom sheet")
    public int CornerRadius() {
        return this.b;
    }

    @SimpleProperty(description = "Returns the dialog cancleable when touvhed outside of the dialog")
    public boolean CancelOnOutsideTouch() {
        if (this.f897a != null) {
            return this.f900b;
        }
        return true;
    }

    @SimpleProperty(description = "Returns the dialog cancleable when touvhed outside of the dialog")
    public boolean isShowing() {
        BottomSheetDialog bottomSheetDialog = this.f897a;
        if (bottomSheetDialog != null) {
            return bottomSheetDialog.isShowing();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f896a != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(new float[]{a(this.b), a(this.b), a(this.b), a(this.b), 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setColor(this.a);
            ((ViewGroup) this.f896a.getParent()).setBackground(gradientDrawable);
            ((ViewGroup) this.f896a.getParent()).setPadding(0, a(this.b), 0, 0);
        }
    }

    private int a(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    private void b() {
        this.f897a.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.google.appinventor.components.runtime.NiotronBottomSheet.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                NiotronBottomSheet.this.BottomSheetOpened();
                NiotronBottomSheet.this.a();
            }
        });
        this.f897a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.appinventor.components.runtime.NiotronBottomSheet.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                NiotronBottomSheet.this.BottomSheetCanceled();
            }
        });
        this.f897a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.appinventor.components.runtime.NiotronBottomSheet.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                NiotronBottomSheet.this.BottomSheetDismissed();
            }
        });
    }
}
