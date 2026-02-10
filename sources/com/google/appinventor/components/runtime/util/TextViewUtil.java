package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.Html;
import android.widget.TextView;
import com.google.appinventor.components.runtime.Form;

/* loaded from: classes.dex */
public class TextViewUtil {
    private TextViewUtil() {
    }

    public static void setAlignment(TextView textView, int i, boolean z) {
        int i2 = 1;
        if (i == 0) {
            i2 = 3;
        } else if (i != 1) {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            i2 = 5;
        }
        textView.setGravity((z ? 16 : 48) | i2);
        textView.invalidate();
    }

    public static void setBackgroundColor(TextView textView, int i) {
        textView.setBackgroundColor(i);
        textView.invalidate();
    }

    public static boolean isEnabled(TextView textView) {
        return textView.isEnabled();
    }

    public static void setEnabled(TextView textView, boolean z) {
        textView.setEnabled(z);
        textView.invalidate();
    }

    public static float getFontSize(TextView textView, Context context) {
        return textView.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static void setFontSize(TextView textView, float f) {
        textView.setTextSize(f);
        textView.requestLayout();
    }

    public static void setFontTypeface(final TextView textView, final int i, final boolean z, final boolean z2, final Form form) {
        Typeface typeface;
        if (form.screenInitialized) {
            if (i == 0) {
                typeface = textView.getTypeface();
            } else if (i == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i == 2) {
                typeface = Typeface.SERIF;
            } else if (i == 3) {
                typeface = Typeface.MONOSPACE;
            } else if (i == 4) {
                typeface = Typeface.createFromAsset(form.getAssets(), "MaterialIcons-Regular.ttf");
            } else if (i == 5) {
                typeface = Typeface.createFromAsset(form.getAssets(), "fontawesome-webfont.ttf");
            } else {
                throw new IllegalArgumentException();
            }
            int i2 = z ? 1 : 0;
            if (z2) {
                i2 |= 2;
            }
            textView.setTypeface(Typeface.create(typeface, i2));
            textView.requestLayout();
            return;
        }
        form.registerForOnInitialize(new OnInitializeListener() { // from class: com.google.appinventor.components.runtime.util.TextViewUtil.1
            @Override // com.google.appinventor.components.runtime.util.OnInitializeListener
            public void onInitialize() {
                Typeface typeface2;
                int i3 = i;
                if (i3 == 0) {
                    typeface2 = textView.getTypeface();
                } else if (i3 == 1) {
                    typeface2 = Typeface.SANS_SERIF;
                } else if (i3 == 2) {
                    typeface2 = Typeface.SERIF;
                } else if (i3 == 3) {
                    typeface2 = Typeface.MONOSPACE;
                } else if (i3 == 4) {
                    typeface2 = Typeface.createFromAsset(form.getAssets(), "MaterialIcons-Regular.ttf");
                } else if (i3 == 5) {
                    typeface2 = Typeface.createFromAsset(form.getAssets(), "fontawesome-webfont.ttf");
                } else {
                    throw new IllegalArgumentException();
                }
                int i4 = z ? 1 : 0;
                if (z2) {
                    i4 |= 2;
                }
                textView.setTypeface(Typeface.create(typeface2, i4));
                textView.requestLayout();
            }
        });
    }

    public static void setFontTypeface(final TextView textView, final Typeface typeface, final boolean z, final boolean z2, Form form) {
        if (form.screenInitialized) {
            int i = z ? 1 : 0;
            if (z2) {
                i |= 2;
            }
            textView.setTypeface(Typeface.create(typeface, i));
            textView.requestLayout();
            return;
        }
        form.registerForOnInitialize(new OnInitializeListener() { // from class: com.google.appinventor.components.runtime.util.TextViewUtil.2
            @Override // com.google.appinventor.components.runtime.util.OnInitializeListener
            public void onInitialize() {
                int i2 = z ? 1 : 0;
                if (z2) {
                    i2 |= 2;
                }
                textView.setTypeface(Typeface.create(typeface, i2));
                textView.requestLayout();
            }
        });
    }

    public static String getText(TextView textView) {
        return textView.getText().toString();
    }

    public static void setTextHTML(TextView textView, String str) {
        textView.setText(Html.fromHtml(str));
        textView.requestLayout();
    }

    public static void setText(TextView textView, String str) {
        textView.setText(str);
        textView.requestLayout();
    }

    public static void setPadding(TextView textView, int i) {
        textView.setPadding(i, i, 0, 0);
        textView.requestLayout();
    }

    public static void setTextColor(TextView textView, int i) {
        textView.setTextColor(i);
        textView.invalidate();
    }

    public static void setTextColors(TextView textView, ColorStateList colorStateList) {
        textView.setTextColor(colorStateList);
    }

    public static void setMinWidth(TextView textView, int i) {
        textView.setMinWidth(i);
        textView.setMinimumWidth(i);
    }

    public static void setMinHeight(TextView textView, int i) {
        textView.setMinHeight(i);
        textView.setMinimumHeight(i);
    }

    public static void setMinSize(TextView textView, int i, int i2) {
        setMinWidth(textView, i);
        setMinHeight(textView, i2);
    }
}
