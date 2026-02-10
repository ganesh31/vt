package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: assets/audience_network.dex */
public class Q3 implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0520Ig A00;

    public Q3(TextureViewSurfaceTextureListenerC0520Ig textureViewSurfaceTextureListenerC0520Ig) {
        this.A00 = textureViewSurfaceTextureListenerC0520Ig;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.A00.A0G && this.A00.A0A != null && motionEvent.getAction() == 1) {
            if (this.A00.A0A.isShowing()) {
                this.A00.A0A.hide();
            } else {
                this.A00.A0A.show();
            }
        }
        return true;
    }
}
