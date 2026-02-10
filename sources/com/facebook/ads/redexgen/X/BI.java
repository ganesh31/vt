package com.facebook.ads.redexgen.X;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* loaded from: assets/audience_network.dex */
public abstract class BI implements V6 {
    public static String[] A06 = {"KcRMvDVLZNgc0ooVkhN4ahdKcengok4t", "7pRgSHJJ", "GNHbGuKbKosn0JAz4xkib8iBcGb5WNz5", "hJNyShuwv1tZ2cTKHVoLW9isLSOVhBhj", "H7WHQ", "6cZmXLfi2DPGYj7ZmxIdQ5A", "b2Hmg2LD", "cSsJl4a3bVOvbO76ENMD9MAL1lcw3B"};
    public long A00;
    public long A01;
    public AnonymousClass36 A02;
    public final ArrayDeque<AnonymousClass36> A03 = new ArrayDeque<>();
    public final ArrayDeque<BJ> A04;
    public final PriorityQueue<AnonymousClass36> A05;

    public abstract FR A0L();

    public abstract void A0P(BK bk);

    public abstract boolean A0R();

    public BI() {
        int i = 0;
        while (true) {
            if (i >= 10) {
                break;
            }
            this.A03.add(new AnonymousClass36());
            i++;
        }
        this.A04 = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.A04.add(new AnonymousClass35(this));
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0K(AnonymousClass36 anonymousClass36) {
        anonymousClass36.A07();
        this.A03.add(anonymousClass36);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0343Ao
    /* renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public BK A4n() throws FS {
        HD.A04(this.A02 == null);
        boolean zIsEmpty = this.A03.isEmpty();
        if (A06[4].length() != 5) {
            throw new RuntimeException();
        }
        A06[4] = "MSCQz";
        if (zIsEmpty) {
            return null;
        }
        this.A02 = this.A03.pollFirst();
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0343Ao
    /* renamed from: A0N, reason: merged with bridge method [inline-methods] */
    public BJ A4o() throws FS {
        if (this.A04.isEmpty()) {
            return null;
        }
        while (!this.A05.isEmpty() && ((C0874Wg) this.A05.peek()).A00 <= this.A00) {
            AnonymousClass36 anonymousClass36Poll = this.A05.poll();
            if (anonymousClass36Poll.A04()) {
                BJ bjPollFirst = this.A04.pollFirst();
                bjPollFirst.A00(4);
                A0K(anonymousClass36Poll);
                String[] strArr = A06;
                if (strArr[1].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "Z7l20gfPvvtRCAhrDUNIN8ivECfXDju3";
                strArr2[3] = "MHWMj6Fd4O5yELPFkyyjrniha9DdnabU";
                return bjPollFirst;
            }
            A0P(anonymousClass36Poll);
            if (A0R()) {
                FR frA0L = A0L();
                if (!anonymousClass36Poll.A03()) {
                    BJ bjPollFirst2 = this.A04.pollFirst();
                    bjPollFirst2.A09(((C0874Wg) anonymousClass36Poll).A00, frA0L, Long.MAX_VALUE);
                    A0K(anonymousClass36Poll);
                    return bjPollFirst2;
                }
            }
            A0K(anonymousClass36Poll);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0343Ao
    /* renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public void ADo(BK bk) throws FS {
        HD.A03(bk == this.A02);
        if (A06[0].charAt(9) != 'N') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[7] = "h6rCbn8hi0Qg5CvGAi8vHFDPjl0uqV";
        strArr[5] = "6Me2Lvii1P8K0tFjrCRJacm";
        if (bk.A03()) {
            A0K(this.A02);
        } else {
            AnonymousClass36 anonymousClass36 = this.A02;
            long j = this.A01;
            this.A01 = 1 + j;
            anonymousClass36.A00 = j;
            this.A05.add(this.A02);
        }
        this.A02 = null;
    }

    public final void A0Q(BJ bj) {
        bj.A07();
        this.A04.add(bj);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0343Ao
    public void AE4() {
    }

    @Override // com.facebook.ads.redexgen.X.V6
    public void AF5(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0343Ao
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0K(this.A05.poll());
        }
        AnonymousClass36 anonymousClass36 = this.A02;
        if (anonymousClass36 != null) {
            A0K(anonymousClass36);
            this.A02 = null;
        }
    }
}
