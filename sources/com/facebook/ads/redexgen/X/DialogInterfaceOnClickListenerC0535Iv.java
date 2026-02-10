package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* renamed from: com.facebook.ads.redexgen.X.Iv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class DialogInterfaceOnClickListenerC0535Iv implements DialogInterface.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0810Tr A00;

    public DialogInterfaceOnClickListenerC0535Iv(ViewOnClickListenerC0810Tr viewOnClickListenerC0810Tr) {
        this.A00 = viewOnClickListenerC0810Tr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.A00.A01.A0a == null) {
            return;
        }
        this.A00.A01.A0a.A0P(this.A00.A01());
    }
}
