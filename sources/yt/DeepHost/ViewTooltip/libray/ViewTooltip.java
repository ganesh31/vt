package yt.DeepHost.ViewTooltip.libray;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ViewTooltip {
    private View rootView;
    private final TooltipView tooltip_view;
    private final View view;

    public enum ALIGN {
        START,
        CENTER,
        END
    }

    public interface ListenerDisplay {
        void onDisplay(int i);
    }

    public interface ListenerHide {
        void onHide(int i);
    }

    public enum Position {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    public interface TooltipAnimation {
        void animateEnter(View view, Animator.AnimatorListener animatorListener);

        void animateExit(View view, Animator.AnimatorListener animatorListener);
    }

    private ViewTooltip(MyContext myContext, View view) {
        this.view = view;
        this.tooltip_view = new TooltipView(myContext.getContext());
        NestedScrollView nestedScrollViewFindScrollParent = findScrollParent(view);
        if (nestedScrollViewFindScrollParent != null) {
            nestedScrollViewFindScrollParent.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.1
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    ViewTooltip.this.tooltip_view.setTranslationY(ViewTooltip.this.tooltip_view.getTranslationY() - (i2 - i4));
                }
            });
        }
    }

    private ViewTooltip(MyContext myContext, View view, View view2) {
        this.rootView = view;
        this.view = view2;
        this.tooltip_view = new TooltipView(myContext.getContext());
        NestedScrollView nestedScrollViewFindScrollParent = findScrollParent(view2);
        if (nestedScrollViewFindScrollParent != null) {
            nestedScrollViewFindScrollParent.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.2
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    ViewTooltip.this.tooltip_view.setTranslationY(ViewTooltip.this.tooltip_view.getTranslationY() - (i2 - i4));
                }
            });
        }
    }

    private ViewTooltip(View view) {
        this(new MyContext(getActivityContext(view.getContext())), view);
    }

    public static ViewTooltip on(View view) {
        return new ViewTooltip(new MyContext(getActivityContext(view.getContext())), view);
    }

    public static ViewTooltip on(Fragment fragment, View view) {
        return new ViewTooltip(new MyContext(fragment), view);
    }

    public static ViewTooltip on(Activity activity, View view) {
        return new ViewTooltip(new MyContext(getActivityContext(activity)), view);
    }

    public static ViewTooltip on(Activity activity, View view, View view2) {
        return new ViewTooltip(new MyContext(getActivityContext(activity)), view, view2);
    }

    private NestedScrollView findScrollParent(View view) {
        if (view.getParent() == null || !(view.getParent() instanceof View)) {
            return null;
        }
        if (view.getParent() instanceof NestedScrollView) {
            return (NestedScrollView) view.getParent();
        }
        return findScrollParent((View) view.getParent());
    }

    private static Activity getActivityContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public ViewTooltip position(String str) {
        if (str.equals("TOP")) {
            this.tooltip_view.setPosition(Position.TOP);
        } else if (str.equals("BOTTOM")) {
            this.tooltip_view.setPosition(Position.BOTTOM);
        } else if (str.equals("LEFT")) {
            this.tooltip_view.setPosition(Position.LEFT);
        } else if (str.equals("RIGHT")) {
            this.tooltip_view.setPosition(Position.RIGHT);
        } else {
            this.tooltip_view.setPosition(Position.TOP);
        }
        return this;
    }

    public ViewTooltip withShadow(boolean z) {
        this.tooltip_view.setWithShadow(z);
        return this;
    }

    public ViewTooltip shadowColor(int i) {
        this.tooltip_view.setShadowColor(i);
        return this;
    }

    public ViewTooltip customView(View view) {
        this.tooltip_view.setCustomView(view);
        return this;
    }

    public ViewTooltip customView(int i) {
        this.tooltip_view.setCustomView(((Activity) this.view.getContext()).findViewById(i));
        return this;
    }

    public ViewTooltip arrowWidth(int i) {
        this.tooltip_view.setArrowWidth(i);
        return this;
    }

    public ViewTooltip arrowHeight(int i) {
        this.tooltip_view.setArrowHeight(i);
        return this;
    }

    public ViewTooltip arrowSourceMargin(int i) {
        this.tooltip_view.setArrowSourceMargin(i);
        return this;
    }

    public ViewTooltip arrowTargetMargin(int i) {
        this.tooltip_view.setArrowTargetMargin(i);
        return this;
    }

    public ViewTooltip align(ALIGN align) {
        this.tooltip_view.setAlign(align);
        return this;
    }

    public TooltipView show() {
        Context context = this.tooltip_view.getContext();
        if (context != null && (context instanceof Activity)) {
            View view = this.rootView;
            final ViewGroup viewGroup = view != null ? (ViewGroup) view : (ViewGroup) ((Activity) context).getWindow().getDecorView();
            this.view.postDelayed(new Runnable() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.3
                @Override // java.lang.Runnable
                public void run() {
                    final Rect rect = new Rect();
                    ViewTooltip.this.view.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    Point point = new Point();
                    viewGroup.getGlobalVisibleRect(rect2, point);
                    int[] iArr = new int[2];
                    ViewTooltip.this.view.getLocationOnScreen(iArr);
                    rect.left = iArr[0];
                    rect.top -= point.y;
                    rect.bottom -= point.y;
                    rect.left -= point.x;
                    rect.right -= point.x;
                    viewGroup.addView(ViewTooltip.this.tooltip_view, -2, -2);
                    ViewTooltip.this.tooltip_view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.3.1
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public boolean onPreDraw() {
                            ViewTooltip.this.tooltip_view.setup(rect, viewGroup.getWidth());
                            ViewTooltip.this.tooltip_view.getViewTreeObserver().removeOnPreDrawListener(this);
                            return false;
                        }
                    });
                }
            }, 100L);
        }
        return this.tooltip_view;
    }

    public void close() {
        this.tooltip_view.close();
    }

    public ViewTooltip duration(long j) {
        this.tooltip_view.setDuration(j);
        return this;
    }

    public ViewTooltip color(int i) {
        this.tooltip_view.setColor(i);
        return this;
    }

    public ViewTooltip color(Paint paint) {
        this.tooltip_view.setPaint(paint);
        return this;
    }

    public ViewTooltip onDisplay(ListenerDisplay listenerDisplay) {
        this.tooltip_view.setListenerDisplay(listenerDisplay);
        return this;
    }

    public ViewTooltip onHide(ListenerHide listenerHide) {
        this.tooltip_view.setListenerHide(listenerHide);
        return this;
    }

    public ViewTooltip padding(int i, int i2, int i3, int i4) {
        this.tooltip_view.paddingTop = i2;
        this.tooltip_view.paddingBottom = i4;
        this.tooltip_view.paddingLeft = i;
        this.tooltip_view.paddingRight = i3;
        return this;
    }

    public ViewTooltip animation(TooltipAnimation tooltipAnimation) {
        this.tooltip_view.setTooltipAnimation(tooltipAnimation);
        return this;
    }

    public ViewTooltip text(String str) {
        this.tooltip_view.setText(str);
        return this;
    }

    public ViewTooltip id(int i) {
        this.tooltip_view.setId(i);
        return this;
    }

    public ViewTooltip text(int i) {
        this.tooltip_view.setText(i);
        return this;
    }

    public ViewTooltip corner(int i) {
        this.tooltip_view.setCorner(i);
        return this;
    }

    public ViewTooltip textColor(int i) {
        this.tooltip_view.setTextColor(i);
        return this;
    }

    public ViewTooltip textTypeFace(Typeface typeface) {
        this.tooltip_view.setTextTypeFace(typeface);
        return this;
    }

    public ViewTooltip textSize(int i, float f) {
        this.tooltip_view.setTextSize(i, f);
        return this;
    }

    public ViewTooltip margin(int i, int i2, int i3, int i4) {
        this.tooltip_view.setMargin(i, i2, i3, i4);
        return this;
    }

    public ViewTooltip setTextGravity(int i) {
        this.tooltip_view.setTextGravity(i);
        return this;
    }

    public ViewTooltip clickToHide(boolean z) {
        this.tooltip_view.setClickToHide(z);
        return this;
    }

    public ViewTooltip autoHide(boolean z, long j) {
        this.tooltip_view.setAutoHide(z);
        this.tooltip_view.setDuration(j);
        return this;
    }

    public ViewTooltip distanceWithView(int i) {
        this.tooltip_view.setDistanceWithView(i);
        return this;
    }

    public ViewTooltip border(int i, float f) {
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        this.tooltip_view.setBorderPaint(paint);
        return this;
    }

    public static class FadeTooltipAnimation implements TooltipAnimation {
        private long fadeDuration;

        public FadeTooltipAnimation() {
            this.fadeDuration = 400L;
        }

        public FadeTooltipAnimation(long j) {
            this.fadeDuration = 400L;
            this.fadeDuration = j;
        }

        @Override // yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipAnimation
        public void animateEnter(View view, Animator.AnimatorListener animatorListener) {
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(this.fadeDuration).setListener(animatorListener);
        }

        @Override // yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipAnimation
        public void animateExit(View view, Animator.AnimatorListener animatorListener) {
            view.animate().alpha(0.0f).setDuration(this.fadeDuration).setListener(animatorListener);
        }
    }

    public static class TooltipView extends FrameLayout {
        private static final int MARGIN_SCREEN_BORDER_TOOLTIP = 30;
        private ALIGN align;
        private int arrowHeight;
        private int arrowSourceMargin;
        private int arrowTargetMargin;
        private int arrowWidth;
        private boolean autoHide;
        private Paint borderPaint;
        private Paint bubblePaint;
        private Path bubblePath;
        protected View childView;
        private boolean clickToHide;
        private int color;
        private int corner;
        private int distanceWithView;
        private long duration;
        private int id;
        private ListenerDisplay listenerDisplay;
        private ListenerHide listenerHide;
        private int marginBottom;
        private int marginLeft;
        private int marginRight;
        private int marginTop;
        private int paddingBottom;
        private int paddingLeft;
        private int paddingRight;
        private int paddingTop;
        private Position position;
        private int shadowColor;
        int shadowPadding;
        int shadowWidth;
        private TooltipAnimation tooltipAnimation;
        private Rect viewRect;

        public TooltipView(Context context) {
            super(context);
            this.id = 0;
            this.arrowHeight = 15;
            this.arrowWidth = 15;
            this.arrowSourceMargin = 0;
            this.arrowTargetMargin = 0;
            this.color = Color.parseColor("#1F7C82");
            this.position = Position.BOTTOM;
            this.align = ALIGN.CENTER;
            this.autoHide = true;
            this.duration = 4000L;
            this.tooltipAnimation = new FadeTooltipAnimation();
            this.corner = 30;
            this.paddingTop = 20;
            this.paddingBottom = 30;
            this.paddingRight = 30;
            this.paddingLeft = 30;
            this.marginTop = 0;
            this.marginBottom = 0;
            this.marginRight = 0;
            this.marginLeft = 0;
            this.shadowPadding = 4;
            this.shadowWidth = 8;
            this.distanceWithView = 0;
            this.shadowColor = Color.parseColor("#aaaaaa");
            setWillNotDraw(false);
            TextView textView = new TextView(context);
            this.childView = textView;
            textView.setTextColor(-1);
            addView(this.childView, -2, -2);
            this.childView.setPadding(0, 0, 0, 0);
            Paint paint = new Paint(1);
            this.bubblePaint = paint;
            paint.setColor(this.color);
            this.bubblePaint.setStyle(Paint.Style.FILL);
            this.borderPaint = null;
            setLayerType(1, this.bubblePaint);
            setWithShadow(true);
        }

        public void setCustomView(View view) {
            removeView(this.childView);
            this.childView = view;
            addView(view, -2, -2);
        }

        public void setColor(int i) {
            this.color = i;
            this.bubblePaint.setColor(i);
            postInvalidate();
        }

        public void setShadowColor(int i) {
            this.shadowColor = i;
            postInvalidate();
        }

        public void setMargin(int i, int i2, int i3, int i4) {
            this.marginLeft = i;
            this.marginTop = i2;
            this.marginRight = i3;
            this.marginBottom = i2;
            View view = this.childView;
            view.setPadding(view.getPaddingLeft() + i, this.childView.getPaddingTop() + i2, this.childView.getPaddingRight() + i3, this.childView.getPaddingBottom() + i4);
            postInvalidate();
        }

        public void setPaint(Paint paint) {
            this.bubblePaint = paint;
            setLayerType(1, paint);
            postInvalidate();
        }

        @Override // android.view.View
        public void setId(int i) {
            this.id = i;
        }

        public void setPosition(Position position) {
            this.position = position;
            int i = AnonymousClass4.$SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position[position.ordinal()];
            if (i == 1) {
                setPadding(this.paddingLeft, this.paddingTop, this.paddingRight, this.paddingBottom + this.arrowHeight);
            } else if (i == 2) {
                setPadding(this.paddingLeft, this.paddingTop + this.arrowHeight, this.paddingRight, this.paddingBottom);
            } else if (i == 3) {
                setPadding(this.paddingLeft, this.paddingTop, this.paddingRight + this.arrowHeight, this.paddingBottom);
            } else if (i == 4) {
                setPadding(this.paddingLeft + this.arrowHeight, this.paddingTop, this.paddingRight, this.paddingBottom);
            }
            postInvalidate();
        }

        public void setAlign(ALIGN align) {
            this.align = align;
            postInvalidate();
        }

        public void setText(String str) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setText(Html.fromHtml(str));
            }
            postInvalidate();
        }

        public void setText(int i) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setText(i);
            }
            postInvalidate();
        }

        public void setTextColor(int i) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
            }
            postInvalidate();
        }

        public int getArrowHeight() {
            return this.arrowHeight;
        }

        public void setArrowHeight(int i) {
            this.arrowHeight = i;
            postInvalidate();
        }

        public int getArrowWidth() {
            return this.arrowWidth;
        }

        public void setArrowWidth(int i) {
            this.arrowWidth = i;
            postInvalidate();
        }

        public int getArrowSourceMargin() {
            return this.arrowSourceMargin;
        }

        public void setArrowSourceMargin(int i) {
            this.arrowSourceMargin = i;
            postInvalidate();
        }

        public int getArrowTargetMargin() {
            return this.arrowTargetMargin;
        }

        public void setArrowTargetMargin(int i) {
            this.arrowTargetMargin = i;
            postInvalidate();
        }

        public void setTextTypeFace(Typeface typeface) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setTypeface(typeface);
            }
            postInvalidate();
        }

        public void setTextSize(int i, float f) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setTextSize(i, f);
            }
            postInvalidate();
        }

        public void setTextGravity(int i) {
            View view = this.childView;
            if (view instanceof TextView) {
                ((TextView) view).setGravity(i);
            }
            postInvalidate();
        }

        public void setClickToHide(boolean z) {
            this.clickToHide = z;
        }

        public void setCorner(int i) {
            this.corner = i;
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            int i5 = this.shadowPadding;
            RectF rectF = new RectF(i5, i5, i - (i5 * 2), i2 - (i5 * 2));
            int i6 = this.corner;
            this.bubblePath = drawBubble(rectF, i6, i6, i6, i6);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Path path = this.bubblePath;
            if (path != null) {
                canvas.drawPath(path, this.bubblePaint);
                Paint paint = this.borderPaint;
                if (paint != null) {
                    canvas.drawPath(this.bubblePath, paint);
                }
            }
        }

        public void setListenerDisplay(ListenerDisplay listenerDisplay) {
            this.listenerDisplay = listenerDisplay;
        }

        public void setListenerHide(ListenerHide listenerHide) {
            this.listenerHide = listenerHide;
        }

        public void setTooltipAnimation(TooltipAnimation tooltipAnimation) {
            this.tooltipAnimation = tooltipAnimation;
        }

        protected void startEnterAnimation() {
            this.tooltipAnimation.animateEnter(this, new AnimatorListenerAdapter() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (TooltipView.this.listenerDisplay != null) {
                        TooltipView.this.listenerDisplay.onDisplay(TooltipView.this.id);
                    }
                }
            });
        }

        protected void startExitAnimation(final Animator.AnimatorListener animatorListener) {
            this.tooltipAnimation.animateExit(this, new AnimatorListenerAdapter() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    animatorListener.onAnimationEnd(animator);
                    if (TooltipView.this.listenerHide != null) {
                        TooltipView.this.listenerHide.onHide(TooltipView.this.id);
                    }
                }
            });
        }

        protected void handleAutoRemove() {
            if (this.clickToHide) {
                setOnClickListener(new View.OnClickListener() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (TooltipView.this.clickToHide) {
                            TooltipView.this.remove();
                        }
                    }
                });
            }
            if (this.autoHide) {
                postDelayed(new Runnable() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.4
                    @Override // java.lang.Runnable
                    public void run() {
                        TooltipView.this.remove();
                    }
                }, this.duration);
            }
        }

        public void remove() {
            startExitAnimation(new AnimatorListenerAdapter() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    TooltipView.this.removeNow();
                }
            });
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public void setAutoHide(boolean z) {
            this.autoHide = z;
        }

        public void setupPosition(Rect rect) {
            int width;
            int alignOffset;
            int alignOffset2;
            if (this.position == Position.LEFT || this.position == Position.RIGHT) {
                if (this.position == Position.LEFT) {
                    width = (rect.left - getWidth()) - this.distanceWithView;
                } else {
                    width = rect.right + this.distanceWithView;
                }
                alignOffset = width;
                alignOffset2 = rect.top + getAlignOffset(getHeight(), rect.height());
            } else {
                if (this.position == Position.BOTTOM) {
                    alignOffset2 = rect.bottom + this.distanceWithView;
                } else {
                    alignOffset2 = (rect.top - getHeight()) - this.distanceWithView;
                }
                alignOffset = rect.left + getAlignOffset(getWidth(), rect.width());
            }
            setTranslationX(alignOffset);
            setTranslationY(alignOffset2);
        }

        private int getAlignOffset(int i, int i2) {
            int i3 = AnonymousClass4.$SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$ALIGN[this.align.ordinal()];
            if (i3 == 1) {
                return i2 - i;
            }
            if (i3 != 2) {
                return 0;
            }
            return (i2 - i) / 2;
        }

        private Path drawBubble(RectF rectF, float f, float f2, float f3, float f4) {
            float f5;
            float f6;
            Path path = new Path();
            if (this.viewRect == null) {
                return path;
            }
            float f7 = f < 0.0f ? 0.0f : f;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            float f9 = f4 < 0.0f ? 0.0f : f4;
            float f10 = f3 >= 0.0f ? f3 : 0.0f;
            float f11 = this.position == Position.RIGHT ? this.arrowHeight : this.marginLeft;
            float f12 = this.position == Position.BOTTOM ? this.arrowHeight : this.marginTop;
            float f13 = this.position == Position.LEFT ? this.arrowHeight : this.marginRight;
            int i = this.position == Position.TOP ? this.arrowHeight : this.marginBottom;
            float f14 = f11 + rectF.left;
            float f15 = f12 + rectF.top;
            float f16 = rectF.right - f13;
            float f17 = rectF.bottom - i;
            float fCenterX = this.viewRect.centerX() - getX();
            float f18 = Arrays.asList(Position.TOP, Position.BOTTOM).contains(this.position) ? this.arrowSourceMargin + fCenterX : fCenterX;
            if (Arrays.asList(Position.TOP, Position.BOTTOM).contains(this.position)) {
                fCenterX += this.arrowTargetMargin;
            }
            float f19 = Arrays.asList(Position.RIGHT, Position.LEFT).contains(this.position) ? (f17 / 2.0f) - this.arrowSourceMargin : f17 / 2.0f;
            if (Arrays.asList(Position.RIGHT, Position.LEFT).contains(this.position)) {
                f6 = (f17 / 2.0f) - this.arrowTargetMargin;
                f5 = 2.0f;
            } else {
                f5 = 2.0f;
                f6 = f17 / 2.0f;
            }
            float f20 = f7 / f5;
            float f21 = f14 + f20;
            path.moveTo(f21, f15);
            if (this.position == Position.BOTTOM) {
                path.lineTo(f18 - this.arrowWidth, f15);
                path.lineTo(fCenterX, rectF.top);
                path.lineTo(this.arrowWidth + f18, f15);
            }
            float f22 = f8 / 2.0f;
            path.lineTo(f16 - f22, f15);
            path.quadTo(f16, f15, f16, f22 + f15);
            if (this.position == Position.LEFT) {
                path.lineTo(f16, f19 - this.arrowWidth);
                path.lineTo(rectF.right, f6);
                path.lineTo(f16, this.arrowWidth + f19);
            }
            float f23 = f10 / 2.0f;
            path.lineTo(f16, f17 - f23);
            path.quadTo(f16, f17, f16 - f23, f17);
            if (this.position == Position.TOP) {
                path.lineTo(this.arrowWidth + f18, f17);
                path.lineTo(fCenterX, rectF.bottom);
                path.lineTo(f18 - this.arrowWidth, f17);
            }
            float f24 = f9 / 2.0f;
            path.lineTo(f14 + f24, f17);
            path.quadTo(f14, f17, f14, f17 - f24);
            if (this.position == Position.RIGHT) {
                path.lineTo(f14, this.arrowWidth + f19);
                path.lineTo(rectF.left, f6);
                path.lineTo(f14, f19 - this.arrowWidth);
            }
            path.lineTo(f14, f15 + f20);
            path.quadTo(f14, f15, f21, f15);
            path.close();
            return path;
        }

        public boolean adjustSize(Rect rect, int i) {
            getGlobalVisibleRect(new Rect());
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            boolean z = false;
            boolean z2 = true;
            if (this.position == Position.LEFT && getWidth() > rect.left) {
                layoutParams.width = (rect.left - 30) - this.distanceWithView;
            } else if (this.position == Position.RIGHT && rect.right + getWidth() > i) {
                layoutParams.width = ((i - rect.right) - 30) - this.distanceWithView;
            } else {
                if (this.position == Position.TOP || this.position == Position.BOTTOM) {
                    int i2 = rect.left;
                    int i3 = rect.right;
                    float f = i;
                    if (rect.centerX() + (getWidth() / 2.0f) > f) {
                        float fCenterX = (rect.centerX() + (getWidth() / 2.0f)) - f;
                        i2 = (int) (i2 - fCenterX);
                        i3 = (int) (i3 - fCenterX);
                        setAlign(ALIGN.CENTER);
                    } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                        float f2 = -(rect.centerX() - (getWidth() / 2.0f));
                        i2 = (int) (i2 + f2);
                        i3 = (int) (i3 + f2);
                        setAlign(ALIGN.CENTER);
                    } else {
                        z2 = false;
                    }
                    int i4 = i2 >= 0 ? i2 : 0;
                    if (i3 <= i) {
                        i = i3;
                    }
                    rect.left = i4;
                    rect.right = i;
                    z = z2;
                }
                setLayoutParams(layoutParams);
                postInvalidate();
                return z;
            }
            z = true;
            setLayoutParams(layoutParams);
            postInvalidate();
            return z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onSetup(Rect rect) {
            setupPosition(rect);
            int i = this.shadowPadding;
            RectF rectF = new RectF(i, i, getWidth() - (this.shadowPadding * 2.0f), getHeight() - (this.shadowPadding * 2.0f));
            int i2 = this.corner;
            this.bubblePath = drawBubble(rectF, i2, i2, i2, i2);
            startEnterAnimation();
            handleAutoRemove();
        }

        public void setup(Rect rect, int i) {
            this.viewRect = new Rect(rect);
            final Rect rect2 = new Rect(rect);
            if (!adjustSize(rect2, i)) {
                onSetup(rect2);
            } else {
                getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: yt.DeepHost.ViewTooltip.libray.ViewTooltip.TooltipView.6
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        TooltipView.this.onSetup(rect2);
                        TooltipView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                        return false;
                    }
                });
            }
        }

        public void close() {
            remove();
        }

        public void removeNow() {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        }

        public void closeNow() {
            removeNow();
        }

        public void setWithShadow(boolean z) {
            if (z) {
                this.bubblePaint.setShadowLayer(this.shadowWidth, 0.0f, 0.0f, this.shadowColor);
            } else {
                this.bubblePaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }

        public void setDistanceWithView(int i) {
            this.distanceWithView = i;
        }

        public void setBorderPaint(Paint paint) {
            this.borderPaint = paint;
            postInvalidate();
        }
    }

    /* renamed from: yt.DeepHost.ViewTooltip.libray.ViewTooltip$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$ALIGN;
        static final /* synthetic */ int[] $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position;

        static {
            int[] iArr = new int[ALIGN.values().length];
            $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$ALIGN = iArr;
            try {
                iArr[ALIGN.END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$ALIGN[ALIGN.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Position.values().length];
            $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position = iArr2;
            try {
                iArr2[Position.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position[Position.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position[Position.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$yt$DeepHost$ViewTooltip$libray$ViewTooltip$Position[Position.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class MyContext {
        private Activity activity;
        private Context context;
        private Fragment fragment;

        public MyContext(Activity activity) {
            this.activity = activity;
        }

        public MyContext(Fragment fragment) {
            this.fragment = fragment;
        }

        public MyContext(Context context) {
            this.context = context;
        }

        public Context getContext() {
            Activity activity = this.activity;
            return activity != null ? activity : this.fragment.getActivity();
        }

        public Activity getActivity() {
            Activity activity = this.activity;
            return activity != null ? activity : this.fragment.getActivity();
        }

        public Window getWindow() {
            Activity activity = this.activity;
            if (activity != null) {
                return activity.getWindow();
            }
            Fragment fragment = this.fragment;
            if (fragment instanceof DialogFragment) {
                return ((DialogFragment) fragment).getDialog().getWindow();
            }
            return fragment.getActivity().getWindow();
        }
    }
}
