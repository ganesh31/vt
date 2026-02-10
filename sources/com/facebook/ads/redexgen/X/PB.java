package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class PB {
    public static byte[] A09;
    public static String[] A0A = {"gG8B5BBzXX0tXn8mAXm3GrlCsmKREgEL", "fszKDaGs6AGUXXOQg2WnNIBtS95Yz1Wh", "pnaE4meNhzrzHKSDh8PgaIlwU76aGgw8", "2ARCPk0NRRRG", "SMbVAXo8eG5PUWUAvoNRrVLTO99Zprm", "yA01QlsAfT3JJVyfy2ZKp77MLzjsBWHz", "Xgpz8alFBhAPNTQJpcXFzk4NTQQyuYWJ", "Svb9BuXOcdwLltO0M440Yd8RGfHrN1wk"};
    public final C0896Xc A00;
    public final InterfaceC0514Ia A01;
    public final RA A02;
    public final RT A06;
    public final String A07;

    @Nullable
    public final Map<String, String> A08;
    public final AbstractC0672Oi A04 = new AbstractC0672Oi() { // from class: com.facebook.ads.redexgen.X.7C
        public static String[] A01 = {"m3H5fDZT", "tfUidThth72U8se7Apa4PT2ZGwk9ZGOU", "C7sqCneijRx2oiAJ7jgCjnbvSplD6Hvu", "CUEN1UWJGCJ8qOG4MMTMPK9Ub", "uwIe", "I7QxkSDWYBotgEGySbiUy5NvkBUV0QEh", "dizwBFytggLGpocgnk6CXcKxg", "vsUFvcPPfrfWhSaT8AiBmEZ9b5CjjyAT"};

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.C8V
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(AnonymousClass71 anonymousClass71) {
            RU ru = new RU(this.A00.A07, anonymousClass71.A03(), anonymousClass71.A01(), anonymousClass71.A02());
            if (anonymousClass71.A00() >= 0.05d) {
                ru.A05(anonymousClass71.A01());
            }
            this.A00.A06.A0C(ru);
            String[] strArr = A01;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[2] = "q64iGrGvaw5ijPmr6ZKPys7vT4QnDerr";
            strArr2[5] = "OAtIhinrRl4iSEKbz1e7g3lvuawk4XhB";
        }
    };
    public final NY A05 = new NY() { // from class: com.facebook.ads.redexgen.X.7B
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.C8V
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C02556z c02556z) {
            this.A00.A09();
        }
    };
    public final PO A03 = new PO() { // from class: com.facebook.ads.redexgen.X.79
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.C8V
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(AnonymousClass72 anonymousClass72) {
            this.A00.A09();
        }
    };

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A09 = new byte[]{Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, 43};
    }

    static {
        A08();
    }

    public PB(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, RA ra, String str, @Nullable Map<String, String> extraParams) {
        this.A00 = c0896Xc;
        this.A01 = interfaceC0514Ia;
        this.A07 = str;
        this.A08 = extraParams;
        this.A02 = ra;
        this.A06 = new RT(this.A07);
        this.A02.getEventBus().A03(this.A04, this.A05, this.A03);
    }

    private Map<String, String> A07(String str) {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.A08;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put(A05(0, 6, 56), str);
        return map;
    }

    public final void A09() {
        String strA04 = RT.A04(this.A06.A0B());
        if (strA04 != null) {
            InterfaceC0514Ia interfaceC0514Ia = this.A01;
            if (A0A[4].length() == 13) {
                throw new RuntimeException();
            }
            A0A[3] = "qc6G14080U";
            String encodedFrameData = this.A07;
            interfaceC0514Ia.A9U(encodedFrameData, A07(strA04));
        }
    }

    public final void A0A() {
        RF rf = new RF(this);
        if (this.A02.A0l()) {
            LF.A00(rf);
        } else {
            this.A02.getStateHandler().post(rf);
        }
    }
}
