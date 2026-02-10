package cn.colintree.aix.ScrollArrangementHandlers;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.HorizontalScrollArrangement;

@DesignerComponent(category = ComponentCategory.EXTENSION, description = "by ColinTree at http://aix.colintree.cn/", iconName = "data:img/jpg;base64,iVBORw0KGgoAAAANSUhEUgAAABAAAAAQCAYAAAAf8/9hAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAAIVSURBVDhPlVNNj9JQFD1tIahTAgOhCQGRDkNilCGu3LkwMez8Cbp25z/wl7hxLxuWbIiGEHZkArivxBYQkJShTKAf9t52Oo07T3J7X1/POe+811aAj26361H/X7RaLUEgsXf5FfA8eK4D13OD7lfQ7agHc0F3HRup+UeI5BQRQrFHPSrfOOz+JbynwEFoNiA3Ft6JY2N/EAi4x41YHxr45KAoXhg1NOJUofDe0O/xBLQv6/c5TO0JdloVNzMVe/1xZHJYqLCMp7idP8Pt4jlOZonFhARdaFXHeInXr97wJGE8HmN784VNFOktrl5chU+Ab9+7cNOfeRxtQX50jmKxGFU+n4dji3BticfxZ/JZnsUENrh48IFv/kU99w4XmfdYrVZwHIfn+v0+TNPE5cNPEEUxMDiTatjtdjgej0wirNdr7P+k8OP6FxMNw8BisWBeuVyG/nPvJ3eDM6ATrlQq6HQ6LBYEAZlMhuMSiQSapuF0OkFVVSSTSTZiLn2J1WoVkiQFkWJF4tFohFqtxmQSZbNZHA4HbDYb2LYdvkY/AZHvarlcotfr8X4pDW2NVp3NZphMJmyuKAqnZgNC3GAwGECWZTQaDaTTaTYhs0KhgFKphOFwiFQqxVuKDAgkptOmmPP5nIuIuq6j2WyyOJfLoV6vYzqdYrvdgn/ndrsdftn3oMhEoFUpsmVZvAAhkUjwmSmKgr/4UX5IUCJy/wAAAABJRU5ErkJggg==", nonVisible = true, version = 3)
@SimpleObject(external = true)
/* loaded from: classes.dex */
public class HorizontalScrollHandler extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "HorizontalScrollHandler";
    public static final int VERSION = 3;
    private ComponentContainer container;
    private Context context;
    private boolean fadingEdgeEnabled;
    private int oldScrollX;
    private int overScrollMode;
    private boolean scrollBarEnabled;
    private HorizontalScrollView scrollView;
    private boolean userControl;

    public HorizontalScrollHandler(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.oldScrollX = 0;
        this.userControl = true;
        this.scrollBarEnabled = true;
        this.fadingEdgeEnabled = true;
        this.overScrollMode = 1;
        this.scrollView = null;
        this.container = componentContainer;
        this.context = componentContainer.$context();
        Log.d(LOG_TAG, "HorizontalScrollHandler Created");
    }

    private float deviceDensity() {
        return this.container.$form().deviceDensity();
    }

    private int px2dx(int i) {
        return Math.round(i * deviceDensity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dx2px(int i) {
        return Math.round(i / deviceDensity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float dx2px(float f) {
        return f / deviceDensity();
    }

    @SimpleFunction
    public void RegisterScrollView(HorizontalScrollArrangement horizontalScrollArrangement) {
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) horizontalScrollArrangement.getView();
        this.scrollView = horizontalScrollView;
        horizontalScrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: cn.colintree.aix.ScrollArrangementHandlers.HorizontalScrollHandler.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                HorizontalScrollHandler.this.onScroll();
            }
        });
        this.scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: cn.colintree.aix.ScrollArrangementHandlers.HorizontalScrollHandler.2
            private int touchDownPointerId;
            private float touchDownPointerX;
            private boolean touchDownDetected = false;
            private int touchDownScrollX = 0;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    onTouchDown(motionEvent);
                } else if (actionMasked == 2) {
                    if (onMove(motionEvent)) {
                        return true;
                    }
                } else if (actionMasked == 1 || actionMasked == 3) {
                    onTouchUp(motionEvent);
                }
                return !HorizontalScrollHandler.this.UserControl();
            }

            private void onTouchDown(MotionEvent motionEvent) {
                HorizontalScrollHandler.this.TouchDown();
                this.touchDownDetected = true;
                HorizontalScrollHandler horizontalScrollHandler = HorizontalScrollHandler.this;
                this.touchDownScrollX = horizontalScrollHandler.dx2px(horizontalScrollHandler.scrollView.getScrollX());
                this.touchDownPointerId = HorizontalScrollHandler.this.dx2px(motionEvent.getPointerId(0));
                this.touchDownPointerX = HorizontalScrollHandler.this.dx2px(motionEvent.getX(0));
            }

            private boolean onMove(MotionEvent motionEvent) {
                if (this.touchDownDetected) {
                    HorizontalScrollHandler horizontalScrollHandler = HorizontalScrollHandler.this;
                    int iDx2px = horizontalScrollHandler.dx2px(horizontalScrollHandler.scrollView.getScrollX());
                    float fDx2px = HorizontalScrollHandler.this.dx2px(motionEvent.getX(motionEvent.findPointerIndex(this.touchDownPointerId)));
                    if (this.touchDownScrollX <= 0 && iDx2px <= 0) {
                        return HorizontalScrollHandler.this.OverScrollRight(fDx2px - this.touchDownPointerX);
                    }
                    int iMaxScrollPosition = HorizontalScrollHandler.this.MaxScrollPosition();
                    if (this.touchDownScrollX < iMaxScrollPosition || iDx2px < iMaxScrollPosition) {
                        return false;
                    }
                    return HorizontalScrollHandler.this.OverScrollLeft(this.touchDownPointerX - fDx2px);
                }
                onTouchDown(motionEvent);
                return onMove(motionEvent);
            }

            private void onTouchUp(MotionEvent motionEvent) {
                HorizontalScrollHandler.this.TouchUp();
                this.touchDownDetected = false;
            }
        });
        OverScrollMode(OverScrollMode());
        ScrollBarEnabled(ScrollBarEnabled());
        FadingEdgeEnabled(FadingEdgeEnabled());
    }

    @SimpleEvent
    public void ReachLeftEnd() {
        EventDispatcher.dispatchEvent(this, "ReachLeftEnd", new Object[0]);
    }

    @SimpleEvent
    public void ReachRightEnd() {
        EventDispatcher.dispatchEvent(this, "ReachRightEnd", new Object[0]);
    }

    @SimpleEvent
    public void ScrollChanged(int i) {
        EventDispatcher.dispatchEvent(this, "ScrollChanged", Integer.valueOf(i));
        if (i == 0) {
            ReachLeftEnd();
        } else if (MaxScrollPosition() - ScrollPosition() <= 0) {
            ReachRightEnd();
        }
    }

    public void onScroll() {
        int iDx2px = dx2px(this.scrollView.getScrollX());
        if (iDx2px < 0) {
            iDx2px = 0;
        }
        if (this.oldScrollX != iDx2px) {
            ScrollChanged(iDx2px);
            this.oldScrollX = iDx2px;
        }
    }

    @SimpleEvent
    public void TouchDown() {
        EventDispatcher.dispatchEvent(this, "TouchDown", new Object[0]);
    }

    @SimpleEvent
    public void TouchUp() {
        EventDispatcher.dispatchEvent(this, "TouchUp", new Object[0]);
    }

    @SimpleEvent
    public boolean OverScrollRight(float f) {
        if (f > 0.0f) {
            return EventDispatcher.dispatchEvent(this, "OverScrollRight", Float.valueOf(f));
        }
        return false;
    }

    @SimpleEvent
    public boolean OverScrollLeft(float f) {
        if (f > 0.0f) {
            return EventDispatcher.dispatchEvent(this, "OverScrollLeft", Float.valueOf(f));
        }
        return false;
    }

    @SimpleProperty
    public boolean UserControl() {
        return this.userControl;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void UserControl(boolean z) {
        this.userControl = z;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public boolean ScrollBarEnabled() {
        return this.scrollBarEnabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void ScrollBarEnabled(boolean z) {
        this.scrollBarEnabled = z;
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView != null) {
            horizontalScrollView.setHorizontalScrollBarEnabled(z);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public boolean FadingEdgeEnabled() {
        return this.fadingEdgeEnabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void FadingEdgeEnabled(boolean z) {
        this.fadingEdgeEnabled = z;
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView != null) {
            horizontalScrollView.setHorizontalFadingEdgeEnabled(z);
        }
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE)
    public int OverScrollMode() {
        return this.overScrollMode;
    }

    @SimpleProperty(description = "Can be:\n 0: ALWAYS\n1: OVER SCROLL IF CONTENT SCROLLS\n2: NEVER")
    @DesignerProperty(defaultValue = Component.CHIP_TYPE_ACTION, editorType = PropertyTypeConstants.PROPERTY_TYPE_NON_NEGATIVE_INTEGER)
    public void OverScrollMode(int i) {
        if (i != 0 && i != 1 && i != 2) {
            i = 1;
        }
        this.overScrollMode = i;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "The scroll position is the same as the number of pixels that are hidden from view above the scrollable area. If the scroll bar is at the very left, or if the element is not scrollable, this number will be 0.")
    public int ScrollPosition() {
        int iDx2px = dx2px(this.scrollView.getScrollX());
        if (iDx2px < 0) {
            return 0;
        }
        return iDx2px > MaxScrollPosition() ? MaxScrollPosition() : iDx2px;
    }

    @SimpleProperty(category = PropertyCategory.APPEARANCE, description = "Return the maximum position that the ScrollArrangement can reach")
    public int MaxScrollPosition() {
        return dx2px(this.scrollView.getChildAt(r0.getChildCount() - 1).getRight() - this.scrollView.getWidth());
    }

    @SimpleFunction
    public void ScrollLeftEnd() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.fullScroll(17);
    }

    @SimpleFunction
    public void ScrollRightEnd() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.fullScroll(66);
    }

    @SimpleFunction
    public void ArrowScrollLeftward() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.arrowScroll(17);
    }

    @SimpleFunction
    public void ArrowScrollRightward() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.arrowScroll(66);
    }

    @SimpleFunction
    public void PageScrollLeftward() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.pageScroll(17);
    }

    @SimpleFunction
    public void PageScrollRightward() {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.pageScroll(66);
    }

    @SimpleFunction
    public void ScrollTo(int i) {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.scrollTo(px2dx(i), 0);
    }

    @SimpleFunction
    public void ScrollBy(int i) {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.scrollBy(px2dx(i), 0);
    }

    @SimpleFunction
    public void SmoothScrollTo(int i) {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.smoothScrollTo(px2dx(i), 0);
    }

    @SimpleFunction
    public void SmoothScrollBy(int i) {
        HorizontalScrollView horizontalScrollView = this.scrollView;
        if (horizontalScrollView == null) {
            return;
        }
        horizontalScrollView.smoothScrollBy(px2dx(i), 0);
    }
}
