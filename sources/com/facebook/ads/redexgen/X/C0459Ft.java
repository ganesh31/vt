package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.Ft, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0459Ft implements InterfaceC1025b4 {
    public final /* synthetic */ C1024b3 A00;

    public C0459Ft(C1024b3 c1024b3) {
        this.A00 = c1024b3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1025b4
    public final void ACU() {
        ArrayList arrayList;
        synchronized (this.A00.A06) {
            arrayList = new ArrayList(this.A00.A06.size());
            for (Runnable runnable : this.A00.A06.values()) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
            }
            this.A00.A06.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        if (this.A00.A01 == null) {
            return;
        }
        this.A00.A01.ACU();
    }
}
