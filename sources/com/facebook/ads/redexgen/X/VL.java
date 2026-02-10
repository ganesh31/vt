package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.PrivateCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceInsertCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceNullCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceScheduleCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;

/* loaded from: assets/audience_network.dex */
public final class VL implements D9 {

    @Nullable
    public C0504Ho A00;
    public final C0492Hc A02 = new C0492Hc();
    public final C0491Hb A01 = new C0491Hb();

    @Override // com.facebook.ads.redexgen.X.D9
    public final Metadata A4k(C0390Cx c0390Cx) throws DA {
        if (this.A00 == null || c0390Cx.A00 != this.A00.A05()) {
            this.A00 = new C0504Ho(((C0874Wg) c0390Cx).A00);
            this.A00.A06(((C0874Wg) c0390Cx).A00 - c0390Cx.A00);
        }
        ByteBuffer buffer = c0390Cx.A01;
        byte[] bArrArray = buffer.array();
        int iLimit = buffer.limit();
        this.A02.A0b(bArrArray, iLimit);
        this.A01.A0C(bArrArray, iLimit);
        this.A01.A08(39);
        long ptsAdjustment = this.A01.A04(32);
        long jA04 = (this.A01.A04(1) << 32) | ptsAdjustment;
        this.A01.A08(20);
        int spliceCommandType = this.A01.A04(12);
        int iA04 = this.A01.A04(8);
        Metadata.Entry spliceNullCommand = null;
        this.A02.A0Z(14);
        if (iA04 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iA04 == 255) {
            spliceNullCommand = PrivateCommand.A00(this.A02, spliceCommandType, jA04);
        } else if (iA04 == 4) {
            spliceNullCommand = SpliceScheduleCommand.A00(this.A02);
        } else if (iA04 == 5) {
            spliceNullCommand = SpliceInsertCommand.A00(this.A02, jA04, this.A00);
        } else if (iA04 == 6) {
            spliceNullCommand = TimeSignalCommand.A01(this.A02, jA04, this.A00);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
