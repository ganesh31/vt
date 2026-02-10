package com.facebook.ads.redexgen.X;

import android.graphics.drawable.ColorDrawable;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.api.AdCompanionViewApi;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class YN extends C5K implements AdCompanionViewApi {
    public static byte[] A05;

    @Nullable
    public AbstractC0961Zs A00;

    @Nullable
    public AdCompanionView A01;

    @Nullable
    public C0896Xc A02;

    @Nullable
    public InterfaceC0514Ia A03;

    @Nullable
    public C02998v A04;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ev3Constants.Opcode.BP0, -108, -110, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ, -108, -108, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP1, -104, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.RANDOM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -103, Ev3Constants.Opcode.BP2, -105, -104, -103, Ev3Constants.Opcode.RANDOM, -103, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1};
    }

    public final void A02() {
        this.A04 = null;
    }

    public final void A03(C0896Xc c0896Xc, AbstractC0961Zs abstractC0961Zs) {
        AdCompanionView adCompanionView = this.A01;
        if (adCompanionView == null) {
            return;
        }
        this.A02 = c0896Xc;
        this.A00 = abstractC0961Zs;
        C3E.A0A(adCompanionView, new ColorDrawable(0));
        this.A03 = this.A02.A09();
        this.A04 = new C02998v(this.A02, this.A03, this.A00, A00(0, 37, 16), 3);
        this.A01.addView(this.A04);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.AdCompanionViewApi
    public final void initialize(AdCompanionView adCompanionView) {
        this.A01 = adCompanionView;
    }
}
