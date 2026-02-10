package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.net.Uri;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

@TargetApi(14)
/* renamed from: com.facebook.ads.redexgen.X.Pu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0710Pu {
    public static byte[] A02;
    public static String[] A03 = {"WzijvlAd9RP1HJzMxCKzeYHnMs2QP54v", "kfrqpsiELz0FvZTPYg", "hAwPDz", "OryCsPOoCbEZ1Kjw18", "JoqBI6chV", "rfkFyJ13DXugB3RLj6H", "rQvj", "kthZXjW83"};
    public final C0394De A00;
    public final C0831Um A01 = new C0831Um();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.RANDOM, -104, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, -31, -33, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.RANDOM, -96, Ev3Constants.Opcode.OUTPUT_READY, -98, -96, -16, -29, -20, -30, -29, -16, -29, -16, -57, -20, -30, -29, -10, -96, -98, -72, -98, -96, Ev3Constants.Opcode.RANDOM, -23, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, -127, -68, Ev3Constants.Opcode.NOTE_TO_FREQ, -75, -70, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ};
    }

    static {
        A02();
    }

    public C0710Pu(C0896Xc c0896Xc) {
        GI trackSelectionFactory = new C0838Ut(this.A01);
        this.A00 = C9H.A00(new C0890Ww(c0896Xc), new B7(trackSelectionFactory), new C0892Wy());
    }

    @VisibleForTesting
    public static String A01(C9F c9f) {
        return A00(41, 11, 55) + c9f.A01 + A00(14, 22, 116) + c9f.A00 + A00(0, 14, 98) + c9f.getCause() + A00(36, 2, 98);
    }

    public static boolean A03() {
        if (A03[0].charAt(3) == 'z') {
            throw new RuntimeException();
        }
        A03[6] = "p35x";
        return true;
    }

    public final int A04() {
        return this.A00.A0J();
    }

    public final int A05() {
        return this.A00.A5u();
    }

    public final long A06() {
        return this.A00.A6L();
    }

    public final long A07() {
        return this.A00.A6X();
    }

    @Nullable
    public final C0708Ps A08() {
        Format vf = this.A00.A0L();
        if (vf == null) {
            return null;
        }
        return new C0708Ps(vf.A0F, vf.A08);
    }

    public final void A09() {
        this.A00.AE4();
    }

    public final void A0A() {
        this.A00.AEf();
    }

    public final void A0B() {
        this.A00.A0M();
    }

    public final void A0C(float f) {
        this.A00.A0N(f);
    }

    public final void A0D(long j) {
        this.A00.AEe(j);
    }

    public final void A0E(@Nullable Surface surface) {
        this.A00.A0O(surface);
    }

    public final void A0F(C0895Xb c0895Xb, Uri uri) {
        if (IK.A2F(c0895Xb, A03())) {
            C0714Py cacheManager = C0714Py.A05(c0895Xb);
            VC vc = new VC(cacheManager.A0F(c0895Xb));
            String strA08 = C0714Py.A08(c0895Xb, uri);
            if (strA08 != null) {
                vc.A00(strA08);
            }
            this.A00.A0P(vc.A01(uri));
            return;
        }
        ET mediaSource = new VC(new C0829Uk(c0895Xb, C0508Hs.A0K(c0895Xb, A00(38, 3, 4)), this.A01)).A01(uri);
        this.A00.A0P(mediaSource);
    }

    public final void A0G(InterfaceC0707Pr interfaceC0707Pr) {
        this.A00.A3F(new JM(this, interfaceC0707Pr));
    }

    public final void A0H(InterfaceC0709Pt interfaceC0709Pt) {
        this.A00.A0Q(new JN(this, interfaceC0709Pt));
    }

    public final void A0I(boolean z) {
        this.A00.AF3(z);
    }

    public final boolean A0J() {
        return this.A00.A7N();
    }

    public final boolean A0K() {
        return this.A00.A0K() != null;
    }
}
