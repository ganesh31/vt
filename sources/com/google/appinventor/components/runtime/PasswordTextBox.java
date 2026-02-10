package com.google.appinventor.components.runtime;

import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.INTERNAL, description = "<p>A box for entering passwords.  This is the same as the ordinary <code>TextBox</code> component except this does not display the characters typed by the user.</p><p>The value of the text in the box can be found or set through the <code>Text</code> property. If blank, the <code>Hint</code> property, which appears as faint text in the box, can provide the user with guidance as to what to type.</p> <p>Text boxes are usually used with the <code>Button</code> component, with the user clicking on the button when text entry is complete.</p>", version = 5)
@SimpleObject
/* loaded from: classes.dex */
public final class PasswordTextBox extends TextBoxBase {
    private boolean a;
    private boolean b;

    public PasswordTextBox(ComponentContainer componentContainer) {
        super(componentContainer, new EditText(componentContainer.$context()));
        this.view.setSingleLine(true);
        this.view.setTransformationMethod(new PasswordTransformationMethod());
        this.view.setImeOptions(6);
        PasswordVisible(false);
        NumbersOnly(false);
    }

    @SimpleProperty(description = "Visibility of password.")
    public void PasswordVisible(boolean z) {
        this.a = z;
        a(this.b, z);
    }

    @SimpleProperty(description = "Visibility of password.")
    public boolean PasswordVisible() {
        return this.a;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "If true, then this password text box accepts only numbers as keyboard input.  Numbers can include a decimal point and an optional leading minus sign.  This applies to keyboard input only.  Even if NumbersOnly is true, you can use [set Text to] to enter any text at all.")
    public boolean NumbersOnly() {
        return this.b;
    }

    @SimpleProperty(description = "If true, then this password text box accepts only numbers as keyboard input.  Numbers can include a decimal point and an optional leading minus sign.  This applies to keyboard input only.  Even if NumbersOnly is true, you can use [set Text to] to enter any text at all.")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void NumbersOnly(boolean z) {
        this.b = z;
        a(z, this.a);
    }

    private void a(boolean z, boolean z2) {
        if (z2 && z) {
            this.view.setInputType(2);
            return;
        }
        if (z2 && !z) {
            this.view.setInputType(145);
            return;
        }
        if (z && !z2) {
            this.view.setInputType(18);
        } else {
            if (z || z2) {
                return;
            }
            this.view.setInputType(129);
        }
    }
}
