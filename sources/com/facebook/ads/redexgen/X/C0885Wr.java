package com.facebook.ads.redexgen.X;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.facebook.ads.redexgen.X.Wr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0885Wr implements InterfaceC03079d, DC, AM, IG, InterfaceC0423Eh, GR, B3 {
    public static String[] A05 = {"3ui7943oJKQ0earBMheCpqpPzXrDt0u1", "Y87VavrouiKi9z", "P6cMiRGLac5hfjC0tRGIGRLUUUjxE7XX", "Gp12Iojej9PCs1Iei8EmhswJ2d7MPPra", "iPLJe15l61uvnh9YTjVALhylcUuC36cq", "JkCpp1uc3ZLfv8H0X3nexU5u26UQU15j", "bG94g9DZx4SnKjROolD8g6Osz0P9GRGH", "l5hRkIxgm3MuCDpPoC4K2VrrhVSesDup"};
    public InterfaceC03129i A00;
    public final HG A03;
    public final CopyOnWriteArraySet<InterfaceC03289z> A04 = new CopyOnWriteArraySet<>();
    public final C03259w A02 = new C03259w();
    public final C03229t A01 = new C03229t();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.ads.redexgen.X.9y] */
    private final C03279y A04(final int i, @Nullable final ER er) {
        HD.A01(this.A00);
        final long jA5B = this.A03.A5B();
        final AbstractC03239u abstractC03239uA6N = this.A00.A6N();
        final long jA6G = i == this.A00.A6O() ? (er == null || !er.A01()) ? this.A00.A6G() : (this.A00.A6I() == er.A00 && this.A00.A6J() == er.A01) ? this.A00.A6L() : 0L : (i >= abstractC03239uA6N.A01() || (er != null && er.A01())) ? 0L : abstractC03239uA6N.A0B(i, this.A01).A00();
        final long jA5v = this.A00.A5v() - this.A00.A6G();
        final long jA6L = this.A00.A6L();
        return new Object(jA5B, abstractC03239uA6N, i, er, jA6G, jA6L, jA5v) { // from class: com.facebook.ads.redexgen.X.9y
            public final int A00;
            public final long A01;
            public final long A02;
            public final long A03;
            public final long A04;
            public final AbstractC03239u A05;

            @Nullable
            public final ER A06;

            {
                this.A03 = jA5B;
                this.A05 = abstractC03239uA6N;
                this.A00 = i;
                this.A06 = er;
                this.A02 = jA6G;
                this.A01 = jA6L;
                this.A04 = jA5v;
            }
        };
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.GR
    public final void AAN(int i, long j, long j2) {
        A01();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public C0885Wr(@Nullable InterfaceC03129i interfaceC03129i, HG hg) {
        this.A00 = interfaceC03129i;
        this.A03 = (HG) HD.A01(hg);
    }

    private C03279y A00() {
        return A05(this.A02.A03());
    }

    private C03279y A01() {
        return A05(this.A02.A04());
    }

    private C03279y A02() {
        return A05(this.A02.A05());
    }

    private C03279y A03() {
        return A05(this.A02.A06());
    }

    private C03279y A05(@Nullable C03269x c03269x) {
        if (c03269x == null) {
            Object objA01 = HD.A01(this.A00);
            String[] strArr = A05;
            if (strArr[5].charAt(24) != strArr[3].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "It2FvVQ6GuD0QkNXfVFrE8OCooaDSMpJ";
            strArr2[2] = "a2HOGJm5UwCLA4g7R7QNf278R1ClTDAB";
            int iA6O = ((InterfaceC03129i) objA01).A6O();
            return A04(iA6O, this.A02.A07(iA6O));
        }
        return A04(c03269x.A00, c03269x.A01);
    }

    public final void A06() {
        if (!this.A02.A0F()) {
            C03279y c03279yA02 = A02();
            C03259w c03259w = this.A02;
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "qsPEDs7YPcMFbl4XVvGjNAFSUVJ30e5d";
            strArr[2] = "wNEtz3pAWSMGqURdz3XYnwNQJEjBbTAW";
            c03259w.A09();
            Iterator<InterfaceC03289z> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(c03279yA02);
            }
        }
    }

    public final void A07() {
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList<>(this.A02.A05);
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> it = activeMediaPeriods.iterator();
        while (it.hasNext()) {
            C03269x c03269x = (C03269x) it.next();
            ABi(c03269x.A00, c03269x.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAG(String str, long j, long j2) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(c03279yA03, 1, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAH(C0344Ap c0344Ap) {
        C03279y c03279yA00 = A00();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c03279yA00, 1, c0344Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAI(C0344Ap c0344Ap) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c03279yA02, 1, c0344Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAJ(Format format) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c03279yA03, 1, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAK(int i) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(c03279yA03, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAL(int i, long j, long j2) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(c03279yA03, i, j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void AAm(int i, @Nullable ER er, C0422Eg c0422Eg) {
        C03279y c03279yA04 = A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            A05[7] = "A4QXCUmAUOBVX64TvaZ46B5z8oAUnNZh";
            if (zHasNext) {
                it.next().onDownstreamFormatChanged(c03279yA04, c0422Eg);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAn() {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(c03279yA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAo() {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "H8nHlV26gM4XBGJAm7WOVvtwu96ZUK2X";
            strArr[2] = "PAYN32B5Yp2dRtm6BiBsWpdjvopWw5ut";
            if (zHasNext) {
                it.next().onDrmKeysRemoved(c03279yA03);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAp() {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(c03279yA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B3
    public final void AAq(Exception exc) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(c03279yA03, exc);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AAr(int i, long j) {
        C03279y c03279yA00 = A00();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(c03279yA00, i, j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABR(int i, @Nullable ER er, C0421Ef c0421Ef, C0422Eg c0422Eg) {
        A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABT(int i, @Nullable ER er, C0421Ef c0421Ef, C0422Eg c0422Eg) {
        A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "U0y5Da5mII5YR5LLA1Yw3vUoz2XQzjRa";
            strArr[6] = "AsACfu1w80VTJMOzwO3g8Y2nz7gc0iIE";
            if (!zHasNext) {
                return;
            } else {
                it.next();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABW(int i, @Nullable ER er, C0421Ef c0421Ef, C0422Eg c0422Eg, IOException iOException, boolean z) {
        C03279y c03279yA04 = A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(c03279yA04, c0421Ef, c0422Eg, iOException, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABY(int i, @Nullable ER er, C0421Ef c0421Ef, C0422Eg c0422Eg) {
        A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void ABa(boolean z) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(c03279yA02, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABh(int i, ER er) {
        this.A02.A0B(i, er);
        C03279y c03279yA04 = A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(c03279yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ABi(int i, ER er) {
        this.A02.A0C(i, er);
        C03279y c03279yA04 = A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodReleased(c03279yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.DC
    public final void ABl(Metadata metadata) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(c03279yA02, metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void AC1(C03049a c03049a) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            InterfaceC03289z next = it.next();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[5] = "tyr0dpEvlbVKV2bQNXg9NMaK2xy6BoSW";
            strArr[3] = "0QT1knH3BDrt7WSXrhNoOdrd2qYVbD8e";
            next.onPlaybackParametersChanged(c03279yA02, c03049a);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void AC3(C9F c9f) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(c03279yA02, c9f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void AC5(boolean z, int i) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[0].charAt(24) != strArr[6].charAt(24)) {
                throw new RuntimeException();
            }
            A05[1] = "LXJ0q";
            if (!zHasNext) {
                return;
            }
            InterfaceC03289z next = it.next();
            String[] strArr2 = A05;
            if (strArr2[4].charAt(29) != strArr2[2].charAt(29)) {
                String[] strArr3 = A05;
                strArr3[5] = "X7wD26nry5cKRUDoaHEW6GIg2BkBQsxF";
                strArr3[3] = "mBKm4QAdZAalWFRu5fZgU4pH2nbenvRU";
                next.onPlayerStateChanged(c03279yA02, z, i);
            } else {
                String[] strArr4 = A05;
                strArr4[5] = "Z6EwV7KsnuzYN7ajnraaFM2k28xO4kcl";
                strArr4[3] = "L2gfOX15V0Xhx6fkmzEhPGDX2RpQhPed";
                next.onPlayerStateChanged(c03279yA02, z, i);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void AC7(int i) {
        this.A02.A0A(i);
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(c03279yA02, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0423Eh
    public final void ACH(int i, ER er) {
        this.A02.A0D(i, er);
        C03279y c03279yA04 = A04(i, er);
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(c03279yA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACL(Surface surface) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(c03279yA03, surface);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void ACW() {
        if (this.A02.A0F()) {
            this.A02.A08();
            C03279y c03279yA02 = A02();
            Iterator<InterfaceC03289z> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(c03279yA02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void ACl(AbstractC03239u abstractC03239u, @Nullable Object obj, int i) {
        this.A02.A0E(abstractC03239u);
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(c03279yA02, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03079d
    public final void ACn(TrackGroupArray trackGroupArray, GK gk) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(c03279yA02, trackGroupArray, gk);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACw(String str, long j, long j2) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(c03279yA03, 2, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACx(C0344Ap c0344Ap) {
        C03279y c03279yA00 = A00();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c03279yA00, 2, c0344Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACy(C0344Ap c0344Ap) {
        C03279y c03279yA02 = A02();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c03279yA02, 2, c0344Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD3(Format format) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c03279yA03, 2, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD9(int i, int i2, int i3, float f) {
        C03279y c03279yA03 = A03();
        Iterator<InterfaceC03289z> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(c03279yA03, i, i2, i3, f);
        }
    }
}
