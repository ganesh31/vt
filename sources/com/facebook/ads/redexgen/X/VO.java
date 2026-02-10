package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.BinaryFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterTocFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.GeobFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.PrivFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.UrlLinkFrame;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public final class VO implements D9 {
    public static byte[] A01;
    public static String[] A02 = {"mDpfQ0Mg1qMGU0sRUyB4w0yHI9AflFxL", "HrWFAZbBmLlJHBGWXoy88PVYdiXTIEfW", "ZQEIpFlmPj9dChjEJf3cuXBCToBvQGIn", "RQPpjxLwn1F2LqLyPS6YhTLdMSPVP9VK", "XPMzSAYF2Koz19PEH34p5", "swwfqTWHhic8XQtgs9vSQ", "6JbQXNgGm6Rlu9UTMBxnLLi5Rd7F6qFb", "jePmV9Iz"};
    public static final int A03;
    public static final DL A04;

    @Nullable
    public final DL A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static ChapterFrame A06(C0492Hc c0492Hc, int i, int i2, boolean z, int i3, @Nullable DL dl) throws UnsupportedEncodingException {
        int iA06 = c0492Hc.A06();
        int iA02 = A02(c0492Hc.A00, iA06);
        String str = new String(c0492Hc.A00, iA06, iA02 - iA06, A0I(169, 10, 32));
        c0492Hc.A0Y(iA02 + 1);
        int iA08 = c0492Hc.A08();
        int iA082 = c0492Hc.A08();
        long jA0M = c0492Hc.A0M();
        if (jA0M == 4294967295L) {
            jA0M = -1;
        }
        long jA0M2 = c0492Hc.A0M();
        if (jA0M2 == 4294967295L) {
            jA0M2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        int i4 = iA06 + i;
        while (c0492Hc.A06() < i4) {
            Id3Frame id3FrameA0B = A0B(i2, c0492Hc, z, i3, dl);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, iA08, iA082, jA0M, jA0M2, id3FrameArr);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static GeobFrame A09(C0492Hc c0492Hc, int i) throws UnsupportedEncodingException {
        int iA0E = c0492Hc.A0E();
        String strA0H = A0H(iA0E);
        byte[] bArr = new byte[i - 1];
        c0492Hc.A0c(bArr, 0, i - 1);
        int iA02 = A02(bArr, 0);
        String str = new String(bArr, 0, iA02, A0I(169, 10, 32));
        int i2 = iA02 + 1;
        int iA03 = A03(bArr, i2, iA0E);
        String strA0K = A0K(bArr, i2, iA03, strA0H);
        int iA00 = A00(iA0E) + iA03;
        int iA032 = A03(bArr, iA00, iA0E);
        return new GeobFrame(str, strA0K, A0K(bArr, iA00, iA032, strA0H), A0N(bArr, A00(iA0E) + iA032, bArr.length));
    }

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0L() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_EQ32, 8, Ev3Constants.Opcode.CP_EQ32, 8, Ev3Constants.Opcode.CP_EQ32, 8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, 19, 7, 20, 24, 16, Ev3Constants.Opcode.AND32, 28, 15, 16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, 22, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, 17, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, 17, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ8, 17, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, 2, 17, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, 17, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ16, 17, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, 12, 4, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE8_16, 43, Ev3Constants.Opcode.MOVE32_8, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, 39, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.INIT_BYTES, 35, 43, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, 15, 26, 26, 23, 27, 15, 19, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 18, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, 1, 18, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, 18, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, 18, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, 15, 0, 18, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ32, 18, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 18, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, 18, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, 7, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, 20, 7, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, 7, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, 7, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, 7, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 26, 28, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL8, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.JR_EQF, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, 31, 30, 12, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT8, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, 43, Ev3Constants.Opcode.MOVE8_16, 19, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LT32, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, 0, 21, 17, 29, 27, 25, Ev3Constants.Opcode.CP_NEQF, 22, 12, 25, 27, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 23, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF};
    }

    static {
        A0L();
        A04 = new VP();
        A03 = C0508Hs.A08(A0I(166, 3, 12));
    }

    public VO() {
        this(null);
    }

    public VO(@Nullable DL dl) {
        this.A00 = dl;
    }

    public static int A00(int i) {
        if (i == 0 || i == 3) {
            return 1;
        }
        return 2;
    }

    public static int A01(C0492Hc c0492Hc, int i) {
        byte[] bArr = c0492Hc.A00;
        for (int iA06 = c0492Hc.A06(); iA06 + 1 < i; iA06++) {
            int i2 = bArr[iA06];
            if ((i2 & 255) == 255 && bArr[iA06 + 1] == 0) {
                int i3 = iA06 + 2;
                int i4 = iA06 + 1;
                int i5 = (i - iA06) - 2;
                String[] strArr = A02;
                String str = strArr[0];
                String str2 = strArr[6];
                int i6 = str.charAt(4);
                if (i6 == str2.charAt(4)) {
                    throw new RuntimeException();
                }
                A02[1] = "GmDFLtMXmPbGQOJzrAUGcq8JFdShu0kr";
                System.arraycopy(bArr, i3, bArr, i4, i5);
                i--;
            }
        }
        return i;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0001 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A02(byte[] r1, int r2) {
        /*
        L0:
            int r0 = r1.length
            if (r2 >= r0) goto Lb
            r0 = r1[r2]
            if (r0 != 0) goto L8
            return r2
        L8:
            int r2 = r2 + 1
            goto L0
        Lb:
            int r0 = r1.length
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VO.A02(byte[], int):int");
    }

    /* JADX WARN: Incorrect condition in loop: B:8:0x000d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A03(byte[] r2, int r3, int r4) {
        /*
            int r1 = A02(r2, r3)
            if (r4 == 0) goto L9
            r0 = 3
            if (r4 != r0) goto La
        L9:
            return r1
        La:
            int r0 = r2.length
            int r0 = r0 + (-1)
            if (r1 >= r0) goto L21
            int r0 = r1 % 2
            if (r0 != 0) goto L1a
            int r0 = r1 + 1
            r0 = r2[r0]
            if (r0 != 0) goto L1a
            return r1
        L1a:
            int r0 = r1 + 1
            int r1 = A02(r2, r0)
            goto La
        L21:
            int r0 = r2.length
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VO.A03(byte[], int, int):int");
    }

    public static ApicFrame A04(C0492Hc c0492Hc, int i, int i2) throws UnsupportedEncodingException {
        int iA02;
        String strA0M;
        int descriptionEndIndex = c0492Hc.A0E();
        String strA0H = A0H(descriptionEndIndex);
        int encoding = i - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i - 1;
        c0492Hc.A0c(bArr, 0, encoding2);
        String description = A0I(458, 6, 45);
        String strA0I = A0I(169, 10, 32);
        if (i2 == 2) {
            iA02 = 2;
            strA0M = description + C0508Hs.A0M(new String(bArr, 0, 3, strA0I));
            if (A0I(474, 9, 58).equals(strA0M)) {
                strA0M = A0I(464, 10, 126);
            }
        } else {
            iA02 = A02(bArr, 0);
            strA0M = C0508Hs.A0M(new String(bArr, 0, iA02, strA0I));
            if (strA0M.indexOf(47) == -1) {
                strA0M = description + strA0M;
            }
        }
        int encoding3 = iA02 + 1;
        int i3 = bArr[encoding3] & 255;
        int i4 = iA02 + 2;
        int pictureType = A03(bArr, i4, descriptionEndIndex);
        int encoding4 = pictureType - i4;
        String mimeType = new String(bArr, i4, encoding4, strA0H);
        int iA00 = A00(descriptionEndIndex) + pictureType;
        int encoding5 = bArr.length;
        return new ApicFrame(strA0M, mimeType, i3, A0N(bArr, iA00, encoding5));
    }

    public static BinaryFrame A05(C0492Hc c0492Hc, int i, String str) {
        byte[] bArr = new byte[i];
        c0492Hc.A0c(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    public static ChapterTocFrame A07(C0492Hc c0492Hc, int i, int i2, boolean z, int framePosition, @Nullable DL dl) throws UnsupportedEncodingException {
        int iA06 = c0492Hc.A06();
        int iA02 = A02(c0492Hc.A00, iA06);
        String strA0I = A0I(169, 10, 32);
        String str = new String(c0492Hc.A00, iA06, iA02 - iA06, strA0I);
        c0492Hc.A0Y(iA02 + 1);
        int framePosition2 = c0492Hc.A0E();
        boolean z2 = (framePosition2 & 2) != 0;
        boolean z3 = (framePosition2 & 1) != 0;
        int iA0E = c0492Hc.A0E();
        String[] strArr = new String[iA0E];
        for (int i3 = 0; i3 < iA0E; i3++) {
            int startIndex = c0492Hc.A06();
            int i4 = A02(c0492Hc.A00, startIndex);
            int framePosition3 = i4 - startIndex;
            strArr[i3] = new String(c0492Hc.A00, startIndex, framePosition3, strA0I);
            c0492Hc.A0Y(i4 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iA06 + i;
        while (c0492Hc.A06() < i5) {
            String[] strArr2 = A02;
            String str2 = strArr2[4];
            String str3 = strArr2[5];
            int framePosition4 = str2.length();
            if (framePosition4 != str3.length()) {
                throw new RuntimeException();
            }
            String[] strArr3 = A02;
            strArr3[4] = "YQsr0udxa6AlS4ZOrNFlw";
            strArr3[5] = "dBU8ocTiI6WLc8wZTOIXb";
            Id3Frame id3FrameA0B = A0B(i2, c0492Hc, z, framePosition, dl);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    public static CommentFrame A08(C0492Hc c0492Hc, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int textStartIndex = c0492Hc.A0E();
        String strA0H = A0H(textStartIndex);
        byte[] bArr = new byte[3];
        c0492Hc.A0c(bArr, 0, 3);
        String description = new String(bArr, 0, 3);
        int encoding = i - 4;
        byte[] data = new byte[encoding];
        int encoding2 = i - 4;
        c0492Hc.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, textStartIndex);
        String language = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(textStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, textStartIndex);
        String charset = A0K(data, iA00, encoding4, strA0H);
        return new CommentFrame(description, language, charset);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.DM A0A(com.facebook.ads.redexgen.X.C0492Hc r9) {
        /*
            int r3 = r9.A04()
            r8 = 0
            r2 = 179(0xb3, float:2.51E-43)
            r1 = 10
            r0 = 19
            java.lang.String r7 = A0I(r2, r1, r0)
            r0 = 10
            if (r3 >= r0) goto L21
            r2 = 26
            r1 = 31
            r0 = 29
            java.lang.String r0 = A0I(r2, r1, r0)
            android.util.Log.w(r7, r0)
            return r8
        L21:
            int r4 = r9.A0G()
            int r0 = com.facebook.ads.redexgen.X.VO.A03
            if (r4 == r0) goto L46
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 376(0x178, float:5.27E-43)
            r1 = 48
            r0 = 19
            java.lang.String r0 = A0I(r2, r1, r0)
            r3.append(r0)
            r3.append(r4)
            java.lang.String r0 = r3.toString()
            android.util.Log.w(r7, r0)
            return r8
        L46:
            int r4 = r9.A0E()
            r3 = 1
            r9.A0Z(r3)
            int r6 = r9.A0E()
            int r2 = r9.A0D()
            r0 = 2
            r5 = 4
            if (r4 != r0) goto L71
            r0 = r6 & 64
            if (r0 == 0) goto L6f
            r0 = 1
        L5f:
            if (r0 == 0) goto L85
            r2 = 189(0xbd, float:2.65E-43)
            r1 = 68
            r0 = 48
            java.lang.String r0 = A0I(r2, r1, r0)
            android.util.Log.w(r7, r0)
            return r8
        L6f:
            r0 = 0
            goto L5f
        L71:
            r0 = 3
            if (r4 != r0) goto L95
            r0 = r6 & 64
            if (r0 == 0) goto L93
            r0 = 1
        L79:
            if (r0 == 0) goto L85
            int r0 = r9.A08()
            r9.A0Z(r0)
            int r0 = r0 + 4
            int r2 = r2 - r0
        L85:
            if (r4 >= r5) goto L91
            r0 = r6 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L91
        L8b:
            com.facebook.ads.redexgen.X.DM r0 = new com.facebook.ads.redexgen.X.DM
            r0.<init>(r4, r3, r2)
            return r0
        L91:
            r3 = 0
            goto L8b
        L93:
            r0 = 0
            goto L79
        L95:
            if (r4 != r5) goto Lb6
            r0 = r6 & 64
            if (r0 == 0) goto Lb4
            r0 = 1
        L9c:
            if (r0 == 0) goto La8
            int r1 = r9.A0D()
            int r0 = r1 + (-4)
            r9.A0Z(r0)
            int r2 = r2 - r1
        La8:
            r0 = r6 & 16
            if (r0 == 0) goto Lb2
            r0 = 1
        Lad:
            if (r0 == 0) goto L85
            int r2 = r2 + (-10)
            goto L85
        Lb2:
            r0 = 0
            goto Lad
        Lb4:
            r0 = 0
            goto L9c
        Lb6:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 257(0x101, float:3.6E-43)
            r1 = 46
            r0 = 37
            java.lang.String r0 = A0I(r2, r1, r0)
            r3.append(r0)
            r3.append(r4)
            java.lang.String r0 = r3.toString()
            android.util.Log.w(r7, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VO.A0A(com.facebook.ads.redexgen.X.Hc):com.facebook.ads.redexgen.X.DM");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027c A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0286 A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }, TRY_LEAVE] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0180 A[Catch: UnsupportedEncodingException -> 0x02ba, all -> 0x02cb, Merged into TryCatch #1 {all -> 0x02cb, UnsupportedEncodingException -> 0x02ba, blocks: (B:97:0x0178, B:172:0x0286, B:175:0x02ba, B:99:0x0180, B:106:0x0196, B:109:0x01a0, B:117:0x01ba, B:126:0x01d2, B:138:0x01ed, B:152:0x0228, B:164:0x025a, B:169:0x026f, B:170:0x027c), top: B:181:0x016e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame A0B(int r23, com.facebook.ads.redexgen.X.C0492Hc r24, boolean r25, int r26, @androidx.annotation.Nullable com.facebook.ads.redexgen.X.DL r27) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VO.A0B(int, com.facebook.ads.redexgen.X.Hc, boolean, int, com.facebook.ads.redexgen.X.DL):com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame");
    }

    public static PrivFrame A0C(C0492Hc c0492Hc, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        c0492Hc.A0c(bArr, 0, i);
        int iA02 = A02(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iA02, A0I(169, 10, 32)), A0N(bArr, iA02 + 1, bArr.length));
    }

    public static TextInformationFrame A0D(C0492Hc c0492Hc, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int valueStartIndex = c0492Hc.A0E();
        String strA0H = A0H(valueStartIndex);
        int encoding = i - 1;
        byte[] data = new byte[encoding];
        int encoding2 = i - 1;
        c0492Hc.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, valueStartIndex);
        String description = new String(data, 0, encoding3, strA0H);
        int iA00 = A00(valueStartIndex) + encoding3;
        int encoding4 = A03(data, iA00, valueStartIndex);
        String strA0K = A0K(data, iA00, encoding4, strA0H);
        String charset = A0I(353, 4, 104);
        return new TextInformationFrame(charset, description, strA0K);
    }

    public static TextInformationFrame A0E(C0492Hc c0492Hc, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int encoding = c0492Hc.A0E();
        String strA0H = A0H(encoding);
        byte[] data = new byte[i - 1];
        c0492Hc.A0c(data, 0, i - 1);
        return new TextInformationFrame(str, null, new String(data, 0, A03(data, 0, encoding), strA0H));
    }

    public static UrlLinkFrame A0F(C0492Hc c0492Hc, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int descriptionEndIndex = c0492Hc.A0E();
        String strA0H = A0H(descriptionEndIndex);
        int encoding = i - 1;
        byte[] bArr = new byte[encoding];
        int encoding2 = i - 1;
        c0492Hc.A0c(bArr, 0, encoding2);
        int encoding3 = A03(bArr, 0, descriptionEndIndex);
        String str = new String(bArr, 0, encoding3, strA0H);
        int iA00 = A00(descriptionEndIndex) + encoding3;
        String strA0K = A0K(bArr, iA00, A02(bArr, iA00), A0I(169, 10, 32));
        String charset = A0I(454, 4, 52);
        return new UrlLinkFrame(charset, str, strA0K);
    }

    public static UrlLinkFrame A0G(C0492Hc c0492Hc, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        c0492Hc.A0c(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, A02(bArr, 0), A0I(169, 10, 32)));
    }

    public static String A0H(int i) {
        String strA0I = A0I(169, 10, 32);
        if (i == 0) {
            return strA0I;
        }
        String[] strArr = A02;
        if (strArr[0].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "UCWBICnCAN9SKv4K838ju49qC0q78ZKM";
        strArr2[6] = "3COoRrioJ7cuwfF8fyFL8X2a6WS2sOUX";
        if (i == 1) {
            return A0I(357, 6, 72);
        }
        if (i == 2) {
            return A0I(363, 8, 105);
        }
        if (i != 3) {
            return strA0I;
        }
        return A0I(371, 5, 97);
    }

    public static String A0J(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, A0I(0, 6, 105), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, A0I(6, 8, 11), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static String A0K(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, str);
        }
        String[] strArr = A02;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "r4Qi0WBzOYfLLA4UC9s9DAK76ksjAQPp";
        strArr2[6] = "c5jPrSHyFK7RFs6Pjjym9ojkSMFCl1O5";
        return A0I(0, 0, 121);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0M(com.facebook.ads.redexgen.X.C0492Hc r16, int r17, int r18, boolean r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VO.A0M(com.facebook.ads.redexgen.X.Hc, int, int, boolean):boolean");
    }

    public static byte[] A0N(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public final Metadata A0O(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        C0492Hc c0492Hc = new C0492Hc(bArr, i);
        DM dmA0A = A0A(c0492Hc);
        if (dmA0A == null) {
            return null;
        }
        int startPosition = c0492Hc.A06();
        int frameHeaderSize = dmA0A.A01 == 2 ? 6 : 10;
        int iA01 = dmA0A.A00;
        if (dmA0A.A02) {
            iA01 = A01(c0492Hc, dmA0A.A00);
        }
        c0492Hc.A0X(startPosition + iA01);
        boolean z = false;
        if (!A0M(c0492Hc, dmA0A.A01, frameHeaderSize, false)) {
            if (dmA0A.A01 == 4 && A0M(c0492Hc, 4, frameHeaderSize, true)) {
                z = true;
            } else {
                Log.w(A0I(179, 10, 19), A0I(84, 45, 51) + dmA0A.A01);
                return null;
            }
        }
        while (c0492Hc.A04() >= frameHeaderSize) {
            Id3Frame id3FrameA0B = A0B(dmA0A.A01, c0492Hc, z, frameHeaderSize, this.A00);
            if (id3FrameA0B != null) {
                arrayList.add(id3FrameA0B);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // com.facebook.ads.redexgen.X.D9
    public final Metadata A4k(C0390Cx c0390Cx) {
        ByteBuffer buffer = c0390Cx.A01;
        return A0O(buffer.array(), buffer.limit());
    }
}
