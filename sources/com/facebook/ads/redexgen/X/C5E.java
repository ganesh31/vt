package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.5E, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C5E implements View.OnLongClickListener {
    public final /* synthetic */ C5F A00;

    public C5E(C5F c5f) {
        this.A00 = c5f;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A00.A0A != null && this.A00.A06 != null) {
            this.A00.A0A.setBounds(0, 0, this.A00.A06.getWidth(), this.A00.A06.getHeight());
            this.A00.A0A.A0D(!this.A00.A0A.A0E());
        }
        return true;
    }
}
