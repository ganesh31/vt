package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class VQ implements D9 {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.D9
    public final Metadata A4k(C0390Cx c0390Cx) {
        ByteBuffer byteBuffer = c0390Cx.A01;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C0492Hc c0492Hc = new C0492Hc(bArrArray, iLimit);
        String strA0Q = c0492Hc.A0Q();
        String strA0Q2 = c0492Hc.A0Q();
        long jA0M = c0492Hc.A0M();
        return new Metadata(new EventMessage(strA0Q, strA0Q2, C0508Hs.A0F(c0492Hc.A0M(), 1000L, jA0M), c0492Hc.A0M(), Arrays.copyOfRange(bArrArray, c0492Hc.A06(), iLimit), C0508Hs.A0F(c0492Hc.A0M(), 1000000L, jA0M)));
    }
}
