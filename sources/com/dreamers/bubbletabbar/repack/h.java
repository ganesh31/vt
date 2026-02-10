package com.dreamers.bubbletabbar.repack;

import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;

/* loaded from: classes.dex */
public final class h {
    private static long a = 350;
    private static float b = 0.15f;

    public static final float a() {
        return TypedValue.applyDimension(2, 12.0f, Resources.getSystem().getDisplayMetrics());
    }

    public static final float a(int i) {
        return TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    public static final void a(ImageView imageView, int i, int i2) {
        n.b(imageView, "<this>");
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(new int[]{R.attr.state_selected}, b(imageView, i2, i));
        stateListAnimator.addState(new int[0], b(imageView, i, i2));
        imageView.setStateListAnimator(stateListAnimator);
        imageView.refreshDrawableState();
    }

    static final /* synthetic */ void a(ImageView imageView, ValueAnimator valueAnimator) {
        n.b(imageView, "$this_colorAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        imageView.setColorFilter(((Integer) animatedValue).intValue());
    }

    private static void a(LinearLayout linearLayout, int i, float f, float f2) {
        n.b(linearLayout, "<this>");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f2);
        GradientDrawable gradientDrawable2 = gradientDrawable;
        DrawableCompat.setTint(DrawableCompat.wrap(gradientDrawable2), Color.argb((int) (Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i)));
        linearLayout.setBackground(gradientDrawable2);
    }

    static final /* synthetic */ void a(TextView textView, ValueAnimator valueAnimator) {
        n.b(textView, "$this_expand");
        if (valueAnimator.getAnimatedFraction() == 0.0f) {
            textView.setVisibility(4);
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        layoutParams.width = ((Integer) animatedValue).intValue();
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            textView.setVisibility(0);
        }
        textView.requestLayout();
    }

    static final /* synthetic */ void a(TextView textView, ViewPropertyAnimator viewPropertyAnimator, LinearLayout linearLayout, int i, float f, ValueAnimator valueAnimator) {
        n.b(textView, "$this_collapse");
        n.b(linearLayout, "$container");
        textView.getLayoutParams().width = (int) (r0.width - (r0.width * valueAnimator.getAnimatedFraction()));
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            textView.setVisibility(8);
            textView.setAlpha(1.0f);
        }
        viewPropertyAnimator.setInterpolator(new LinearInterpolator());
        viewPropertyAnimator.setDuration(a);
        float f2 = b;
        a(linearLayout, i, f2 - (valueAnimator.getAnimatedFraction() * f2), f);
        textView.requestLayout();
    }

    public static final void a(final TextView textView, LinearLayout linearLayout, int i, float f) {
        n.b(textView, "<this>");
        n.b(linearLayout, "container");
        Rect rect = new Rect();
        a(linearLayout, i, b, f);
        textView.getPaint().getTextBounds(textView.getText().toString(), 0, textView.getText().length(), rect);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, rect.width() + textView.getPaddingStart() + 10);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(textView) { // from class: com.dreamers.bubbletabbar.repack.j
            private final TextView a;

            {
                this.a = textView;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.a(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(a);
        valueAnimatorOfInt.start();
    }

    private static Animator b(final ImageView imageView, int i, int i2) {
        n.b(imageView, "<this>");
        final ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(350L);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(valueAnimatorOfObject, imageView) { // from class: com.dreamers.bubbletabbar.repack.i
            private final ImageView a;

            {
                this.a = imageView;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.a(this.a, valueAnimator);
            }
        });
        n.a((Object) valueAnimatorOfObject, "ofObject(ArgbEvaluator(), from, to).apply {\n    duration = durationInMillis\n    addUpdateListener { animator ->\n        val color = animator.animatedValue as Int\n        run { setColorFilter(color) }\n    }\n}");
        return valueAnimatorOfObject;
    }

    public static final void b(final TextView textView, final LinearLayout linearLayout, final int i, final float f) {
        n.b(textView, "<this>");
        n.b(linearLayout, "container");
        final ViewPropertyAnimator viewPropertyAnimatorAlpha = textView.animate().alpha(0.0f);
        viewPropertyAnimatorAlpha.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(textView, viewPropertyAnimatorAlpha, linearLayout, i, f) { // from class: com.dreamers.bubbletabbar.repack.k
            private final TextView a;
            private final ViewPropertyAnimator b;
            private final LinearLayout c;
            private final int d;
            private final float e;

            {
                this.a = textView;
                this.b = viewPropertyAnimatorAlpha;
                this.c = linearLayout;
                this.d = i;
                this.e = f;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.a(this.a, this.b, this.c, this.d, this.e, valueAnimator);
            }
        });
        viewPropertyAnimatorAlpha.start();
    }
}
