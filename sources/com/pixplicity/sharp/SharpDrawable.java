package com.pixplicity.sharp;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.PictureDrawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.View;

/* loaded from: classes2.dex */
public class SharpDrawable extends PictureDrawable {
    private int alpha;
    private Bitmap mCacheBitmap;
    private Rect mCacheBounds;
    private float mCacheScale;
    private boolean mCaching;
    private float mScaleX;
    private float mScaleY;
    private static final String TAG = SharpDrawable.class.getSimpleName();
    private static final Bitmap.Config CACHE_CONFIG = Bitmap.Config.ARGB_8888;

    protected void onBeforeScaleAndDraw(Canvas canvas, Picture picture, Rect rect) {
    }

    public SharpDrawable(Picture picture) {
        super(picture);
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mCaching = false;
        this.mCacheScale = 1.0f;
        this.alpha = 255;
    }

    public SharpDrawable(View view, Picture picture) {
        super(picture);
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mCaching = false;
        this.mCacheScale = 1.0f;
        this.alpha = 255;
        prepareView(view);
    }

    public static void prepareView(final View view) {
        if (view == null || Build.VERSION.SDK_INT < 11) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            view.setLayerType(1, null);
        } else {
            view.post(new Runnable() { // from class: com.pixplicity.sharp.SharpDrawable.1
                @Override // java.lang.Runnable
                public void run() {
                    view.setLayerType(1, null);
                }
            });
        }
    }

    @Override // android.graphics.drawable.PictureDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        Rect rect;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Picture picture = getPicture();
        if (picture != null) {
            Rect bounds = getBounds();
            if (!this.mCaching) {
                canvas2 = canvas;
            } else if (this.mCacheBitmap == null || (rect = this.mCacheBounds) == null || !rect.equals(bounds)) {
                resetCache();
                this.mCacheBitmap = Bitmap.createBitmap((int) (bounds.width() * this.mCacheScale), (int) (bounds.height() * this.mCacheScale), CACHE_CONFIG);
                Rect rect2 = this.mCacheBounds;
                if (rect2 == null) {
                    this.mCacheBounds = new Rect(bounds);
                } else {
                    rect2.set(bounds);
                }
                canvas2 = new Canvas(this.mCacheBitmap);
                save(canvas2);
                float f = this.mCacheScale;
                canvas2.scale(f, f);
            } else {
                canvas2 = null;
            }
            if (canvas2 != null) {
                save(canvas2);
                canvas2.clipRect(bounds);
                canvas2.translate(bounds.left, bounds.top);
                onBeforeScaleAndDraw(canvas2, picture, bounds);
                canvas2.scale(this.mScaleX, this.mScaleY, 0.0f, 0.0f);
                canvas2.drawPicture(picture);
                canvas2.restore();
            }
            if (this.mCacheBitmap != null) {
                if (canvas2 != null) {
                    canvas2.restore();
                }
                save(canvas);
                float f2 = this.mCacheScale;
                canvas.scale(1.0f / f2, 1.0f / f2, 0.0f, 0.0f);
                canvas.drawBitmap(this.mCacheBitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
            }
        }
        if (Sharp.LOG_LEVEL >= 3) {
            Log.v(TAG, "Drawing " + hashCode() + " complete in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        Picture picture = getPicture();
        this.mScaleX = (i3 - i) / picture.getWidth();
        this.mScaleY = (i4 - i2) / picture.getHeight();
        super.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    @Override // android.graphics.drawable.PictureDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
        invalidateSelf();
    }

    public void setCaching(boolean z) {
        this.mCaching = z;
    }

    public void setCacheScale(float f) {
        this.mCacheScale = f;
    }

    public void resetCache() {
        if (!this.mCaching) {
            throw new IllegalStateException("Cache is not enabled");
        }
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mCacheBitmap = null;
        }
    }

    private void save(Canvas canvas) {
        if (this.alpha == 255 || Build.VERSION.SDK_INT < 21) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.alpha);
        }
    }
}
