package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.facebook.ads.redexgen.X.Dt, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0409Dt {
    public static byte[] A0F;
    public static String[] A0G = {"68X6mTnOwXdfZzYVO84LiBNlITu89iQX", "mcCM", "SB1U", "GkXNtRrGsWIfNkCQn88aLdXmD8Z6vhvm", "Qey5CsRmzWj382X", "n9", "Qz1jsOzCfP5BXHleCyslZPCOD1Jlt2Hf", "OEfF4KTHhKUz1ci9ksApPyeCZN0rEDYT"};
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final Handler A06;
    public final Handler A07;
    public final HandlerThread A08;
    public final DZ A09;
    public final C0414Dy A0A;
    public final ArrayList<RunnableC0406Dq> A0B;
    public final ArrayList<RunnableC0406Dq> A0C;
    public final CopyOnWriteArraySet<InterfaceC0402Dm> A0D;
    public final DownloadAction.Deserializer[] A0E;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0F = new byte[]{6, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, 6, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ32, 6, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_32, 127, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, 31, 13, 21, Ev3Constants.Opcode.SELECT32, 23, 13, Ev3Constants.Opcode.SELECT32, 31, 26, 26, 27, 26, 9, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16};
    }

    static {
        A0C();
    }

    public C0409Dt(C0414Dy c0414Dy, int i, int i2, File file, DownloadAction.Deserializer... deserializerArr) {
        HD.A05(deserializerArr.length > 0, A05(16, 38, 36));
        this.A0A = c0414Dy;
        this.A04 = i;
        this.A05 = i2;
        this.A09 = new DZ(file);
        this.A0E = deserializerArr;
        this.A01 = true;
        this.A0C = new ArrayList<>();
        this.A0B = new ArrayList<>();
        Looper looperMyLooper = Looper.myLooper();
        this.A07 = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        this.A08 = new HandlerThread(A05(54, 24, 51));
        this.A08.start();
        this.A06 = new Handler(this.A08.getLooper());
        this.A0D = new CopyOnWriteArraySet<>();
        A08();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RunnableC0406Dq A02(DownloadAction downloadAction) {
        int i = this.A00;
        this.A00 = i + 1;
        RunnableC0406Dq runnableC0406Dq = new RunnableC0406Dq(i, this, downloadAction, this.A05, null);
        this.A0C.add(runnableC0406Dq);
        A0J(A05(78, 13, 91), runnableC0406Dq);
        return runnableC0406Dq;
    }

    private void A08() {
        this.A06.post(new RunnableC0400Dk(this));
    }

    private void A09() {
        if (!A0R()) {
            return;
        }
        Iterator<InterfaceC0402Dm> it = this.A0D.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0G[3].charAt(7) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[5] = "Uj";
            strArr[4] = "M47RheKcpZxFkBs";
            if (zHasNext) {
                it.next().AB9(this);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        DownloadAction downloadAction;
        boolean canStartTask;
        if (!this.A02 || this.A03) {
            return;
        }
        boolean skipDownloadActions = this.A01 || this.A0B.size() == this.A04;
        for (int i = 0; i < this.A0C.size(); i++) {
            RunnableC0406Dq runnableC0406Dq = this.A0C.get(i);
            boolean zA0E = runnableC0406Dq.A0E();
            if (A0G[0].charAt(7) == 'Z') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[5] = "ZZ";
            strArr[4] = "k3SOhcJE6F5rWIN";
            if (zA0E && ((canStartTask = (downloadAction = runnableC0406Dq.A04).A03) || !skipDownloadActions)) {
                boolean z = true;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        break;
                    }
                    RunnableC0406Dq runnableC0406Dq2 = this.A0C.get(i2);
                    if (runnableC0406Dq2.A04.A09(downloadAction)) {
                        if (!canStartTask) {
                            if (runnableC0406Dq2.A04.A03) {
                                z = false;
                                skipDownloadActions = true;
                                break;
                            }
                        } else {
                            z = false;
                            String str = runnableC0406Dq + A05(0, 14, 3) + runnableC0406Dq2;
                            runnableC0406Dq2.A08();
                        }
                    }
                    i2++;
                }
                if (z) {
                    runnableC0406Dq.A0A();
                    if (!canStartTask) {
                        this.A0B.add(runnableC0406Dq);
                        skipDownloadActions = this.A0B.size() == this.A04;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        if (this.A03) {
            return;
        }
        DownloadAction[] downloadActionArr = new DownloadAction[this.A0C.size()];
        for (int i = 0; i < this.A0C.size(); i++) {
            downloadActionArr[i] = this.A0C.get(i).A04;
        }
        this.A06.post(new RunnableC0401Dl(this, downloadActionArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(RunnableC0406Dq runnableC0406Dq) {
        A0J(A05(91, 21, 120), runnableC0406Dq);
        C0408Ds c0408DsA0K = runnableC0406Dq.A0K();
        Iterator<InterfaceC0402Dm> it = this.A0D.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0G[0].charAt(7) == 'Z') {
                throw new RuntimeException();
            }
            A0G[0] = "TUrgn6We5nsrVkZlQG2KUeV0nEHaGaai";
            if (zHasNext) {
                it.next().ACk(this, c0408DsA0K);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(RunnableC0406Dq runnableC0406Dq) {
        if (this.A03) {
            return;
        }
        boolean z = !runnableC0406Dq.A0L();
        if (z) {
            this.A0B.remove(runnableC0406Dq);
        }
        A0D(runnableC0406Dq);
        if (A0G[3].charAt(7) == 'd') {
            throw new RuntimeException();
        }
        A0G[6] = "xCRZPuTuqF5VhljpIGNZbvIN3H6gjFvE";
        boolean stopped = runnableC0406Dq.A0M();
        if (stopped) {
            this.A0C.remove(runnableC0406Dq);
            A0B();
        }
        if (z) {
            A0A();
            A09();
        }
    }

    public static void A0J(String str, RunnableC0406Dq runnableC0406Dq) {
        String str2 = str + A05(14, 2, 33) + runnableC0406Dq;
    }

    public final int A0O(DownloadAction downloadAction) {
        HD.A04(!this.A03);
        RunnableC0406Dq runnableC0406DqA02 = A02(downloadAction);
        if (this.A02) {
            A0B();
            A0A();
            if (runnableC0406DqA02.A06 == 0) {
                A0D(runnableC0406DqA02);
            }
        }
        return runnableC0406DqA02.A02;
    }

    public final void A0P() {
        HD.A04(!this.A03);
        if (this.A01) {
            this.A01 = false;
            A0A();
        }
    }

    public final void A0Q(InterfaceC0402Dm interfaceC0402Dm) {
        this.A0D.add(interfaceC0402Dm);
    }

    /* JADX WARN: Incorrect condition in loop: B:7:0x0014 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A0R() {
        /*
            r4 = this;
            boolean r0 = r4.A03
            r3 = 1
            r0 = r0 ^ r3
            com.facebook.ads.redexgen.X.HD.A04(r0)
            boolean r0 = r4.A02
            r2 = 0
            if (r0 != 0) goto Ld
            return r2
        Ld:
            r1 = 0
        Le:
            java.util.ArrayList<com.facebook.ads.redexgen.X.Dq> r0 = r4.A0C
            int r0 = r0.size()
            if (r1 >= r0) goto L28
            java.util.ArrayList<com.facebook.ads.redexgen.X.Dq> r0 = r4.A0C
            java.lang.Object r0 = r0.get(r1)
            com.facebook.ads.redexgen.X.Dq r0 = (com.facebook.ads.redexgen.X.RunnableC0406Dq) r0
            boolean r0 = r0.A0L()
            if (r0 == 0) goto L25
            return r2
        L25:
            int r1 = r1 + 1
            goto Le
        L28:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0409Dt.A0R():boolean");
    }

    public final C0408Ds[] A0S() {
        HD.A04(!this.A03);
        C0408Ds[] c0408DsArr = new C0408Ds[this.A0C.size()];
        for (int i = 0; i < c0408DsArr.length; i++) {
            c0408DsArr[i] = this.A0C.get(i).A0K();
        }
        return c0408DsArr;
    }
}
