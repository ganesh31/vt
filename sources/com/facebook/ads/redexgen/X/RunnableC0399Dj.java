package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.Dj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0399Dj implements Runnable {
    public final /* synthetic */ RunnableC0400Dk A00;
    public final /* synthetic */ DownloadAction[] A01;

    public RunnableC0399Dj(RunnableC0400Dk runnableC0400Dk, DownloadAction[] downloadActionArr) {
        this.A00 = runnableC0400Dk;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A00.A03) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.A00.A00.A0C);
            this.A00.A00.A0C.clear();
            for (DownloadAction downloadAction : this.A01) {
                this.A00.A00.A02(downloadAction);
            }
            this.A00.A00.A02 = true;
            Iterator it = this.A00.A00.A0D.iterator();
            while (it.hasNext()) {
                ((InterfaceC0402Dm) it.next()).ABD(this.A00.A00);
            }
            if (!arrayList.isEmpty()) {
                this.A00.A00.A0C.addAll(arrayList);
                this.A00.A00.A0B();
            }
            this.A00.A00.A0A();
            for (int i = 0; i < this.A00.A00.A0C.size(); i++) {
                RunnableC0406Dq runnableC0406Dq = (RunnableC0406Dq) this.A00.A00.A0C.get(i);
                if (runnableC0406Dq.A06 == 0) {
                    this.A00.A00.A0D(runnableC0406Dq);
                }
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
