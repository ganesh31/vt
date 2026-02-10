package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.PointerIconCompat;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import gnu.expr.Declaration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: assets/audience_network.dex */
public final class D4 {
    public static int A00;
    public static byte[] A01;
    public static String[] A02 = {"BAY", "ymxL57jYYv0jjQRcHQbZ4WAbO", "V4mYndI5uaXc7arEQ3TceizUtwuJpZsP", "bZ", "bvLsrur7DOWvoKolroRaEPylJxsC8CBw", "pPHP1LRPBsm50pfT1", "f9saOCuwOfCGSEN51CDIZYerwD3UjJFW", "NB4ZEOXNx"};
    public static final SparseIntArray A03;
    public static final SparseIntArray A04;
    public static final C0388Ct A05;
    public static final HashMap<D1, List<C0388Ct>> A06;
    public static final Map<String, Integer> A07;
    public static final Pattern A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A00() throws D2 {
        if (A00 == -1) {
            int iMax = 0;
            C0388Ct c0388CtA06 = A06(A07(PointerIconCompat.TYPE_CELL, 9, 38), false);
            if (c0388CtA06 != null) {
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : c0388CtA06.A0J()) {
                    iMax = Math.max(A01(codecProfileLevel.level), iMax);
                }
                iMax = Math.max(iMax, C0508Hs.A02 >= 21 ? 345600 : 172800);
            }
            A00 = iMax;
        }
        return A00;
    }

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 21
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6 A[Catch: Exception -> 0x0147, TRY_ENTER, TryCatch #1 {Exception -> 0x0147, blocks: (B:6:0x0022, B:8:0x002a, B:11:0x0036, B:39:0x00c6, B:42:0x00d6, B:44:0x00dc, B:48:0x010d, B:49:0x0143, B:45:0x0104, B:46:0x0108), top: B:58:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.facebook.ads.redexgen.X.C0388Ct> A08(com.facebook.ads.redexgen.X.D1 r18, com.facebook.ads.redexgen.X.D3 r19, java.lang.String r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A08(com.facebook.ads.redexgen.X.D1, com.facebook.ads.redexgen.X.D3, java.lang.String):java.util.ArrayList");
    }

    public static void A0A() {
        if (A02[4].charAt(9) != 'O') {
            throw new RuntimeException();
        }
        A02[1] = "WfhNiOeVQzQSnYcncz46tqnXb";
        A01 = new byte[]{-57, Ev3Constants.Opcode.WRITEF, 3, 11, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, 3, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, 3, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT8, 3, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ32, 12, -9, Ev3Constants.Opcode.OUTPUT_POWER, -106, -73, -23, -23, -21, -29, -33, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -106, -101, -32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, -30, -33, Ev3Constants.Opcode.COM_WRITEDATA, -1, -28, 30, 26, 30, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL16, 13, 13, 15, 16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, -29, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_SET, 10, -8, -4, -9, -4, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.MEMORY_USAGE, -31, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_GET, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_START, -65, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -13, -26, -26, -32, -26, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, -27, -29, -17, -28, -27, -14, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_WRITE, -32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, -34, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, -11, -13, -1, -12, -11, 2, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, 27, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.MAILBOX_READY, -30, -23, -17, 8, 11, -5, 2, 12, Ev3Constants.Opcode.MAILBOX_CLOSE, -2, -4, 8, -3, -2, 11, -68, Ev3Constants.Opcode.COM_WRITEFILE, -33, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, -106, -22, -27, -106, -25, -21, Ev3Constants.Opcode.MAILBOX_TEST, -24, -17, -106, Ev3Constants.Opcode.MAILBOX_WRITE, -27, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, -106, -67, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.MOVE8_16, 26, 27, 28, 25, 2, 6, 1, Ev3Constants.Opcode.MOVE8_8, 25, 29, 27, -31, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, 18, -5, 2, 0, -3, -24, -27, -5, -23, -29, Ev3Constants.Opcode.RL8, 26, 23, -75, Ev3Constants.Opcode.OUTPUT_START, -99, 18, 3, -3, 19, 24, -20, 10, 17, 18, 21, 12, 17, 10, Ev3Constants.Opcode.ARRAY_READ, 16, 4, 15, 9, 18, 21, 16, 8, 7, Ev3Constants.Opcode.ARRAY_READ, -28, -7, -26, Ev3Constants.Opcode.ARRAY_READ, 6, 18, 7, 8, 6, Ev3Constants.Opcode.ARRAY_READ, 22, 23, 21, 12, 17, 10, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.ARRAY_READ, -18, 12, 19, 20, 23, 14, 19, 12, Ev3Constants.Opcode.MEMORY_USAGE, 18, 6, 17, 11, 20, 23, 18, 10, 9, Ev3Constants.Opcode.MEMORY_USAGE, -19, -22, -5, -24, Ev3Constants.Opcode.MEMORY_USAGE, 8, 20, 9, 10, 8, Ev3Constants.Opcode.MEMORY_USAGE, 24, 25, 23, 14, 19, 12, -33, Ev3Constants.Opcode.MEMORY_USAGE, 8, -19, -18, -20, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, -17, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, 6, -21, -17, -19, 3, -24, -20, -19, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, -5, -32, -25, -30, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -70, -72, 5, -20, -23, -20, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_REMOVE, 8, -6, -28, -34, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, 28, 9, 0, -1, -20, -26, 32, 35, 6, 23, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LT16, 10, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 30, 0, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, 32, 9, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MAILBOX_CLOSE, -2, 13, 6, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, 43, -28, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MAILBOX_CLOSE, 35, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, -9, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, -8, -9, -4, -12, Ev3Constants.Opcode.COM_REMOVE, 2, -9, -8, -10, -24, 7, -4, -1, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_CLOSE, -16, -19, -21, -104, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, 14, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, 20, 6, 4, 15, -27, -4, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, -27, -8, -8, -6, -27, -5, 28, 26, Ev3Constants.Opcode.AND32, 27, 28, Ev3Constants.Opcode.XOR16, 1, -1, 10, -32, -9, Ev3Constants.Opcode.XOR32, 43, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND16, -32, -13, 8, -11, -32, -10, 23, 21, Ev3Constants.Opcode.OR16, 22, 23, Ev3Constants.Opcode.AND8, 12, 10, 21, -21, 2, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, -21, -2, 19, 0, -21, 1, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, -21, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.COM_READY, -65, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_TEST, -65, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.READ32, -65, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_TEST, -68, -68, -66, 8, 6, 17, -25, 6, 13, 4, -25, -6, 14, -3, 2, 8, -25, -3, -2, -4, 8, -3, -2, 11, -25, -3, 12, 9, -6, -4, -20, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, 10, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_8, 39, 10, 29, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.AND16, 43, 10, 32, Ev3Constants.Opcode.OR16, 31, 43, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, 10, Ev3Constants.Opcode.RL32, 29, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_OPEN, -29, -71, -34, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, -71, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, -66, -71, Ev3Constants.Opcode.WRITEF, -16, -18, -6, -17, -16, -3, -15, -17, -6, Ev3Constants.Opcode.COM_READY, -11, -25, -27, Ev3Constants.Opcode.COM_READY, 3, 3, 5, Ev3Constants.Opcode.COM_READY, 6, 7, 5, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.FILENAME, -72, -74, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -23, -29, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, -7, -9, 2, Ev3Constants.Opcode.MAILBOX_OPEN, 17, 25, 25, 17, 22, 15, Ev3Constants.Opcode.MAILBOX_OPEN, 28, 11, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_OPEN, 14, 15, 13, 25, 14, 15, 28, 11, 9, 20, -22, Ev3Constants.Opcode.RL16, 31, 43, Ev3Constants.Opcode.XOR16, -22, 29, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.AND16, 43, -22, 32, Ev3Constants.Opcode.OR16, 31, 43, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, -22, 29, 29, 31, 14, 12, 23, -19, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, -19, 32, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, -19, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, -19, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, -14, 24, 22, Ev3Constants.Opcode.OR16, -9, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_32, -9, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, -9, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, -9, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, 1, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.INIT_BYTES, 25, 28, 32, Ev3Constants.Opcode.MOVE8_F, -32, Ev3Constants.Opcode.COM_READY, -70, -67, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, 17, 15, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, 18, 21, 23, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTF, 0, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, 0, -23, 2, -1, 2, 3, 11, 2, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.COM_TEST, -22, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, 0, -7, 10, -7, 0, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, -9, 24, Ev3Constants.Opcode.RL16, 26, -9, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVEF_8, 17, -9, 12, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.COM_WRITEFILE, -1, -4, 13, -6, Ev3Constants.Opcode.COM_WRITEFILE, 35, 28, Ev3Constants.Opcode.RL16, 28, 35, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.AND16, 30, -15, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTF, -3, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, 32, -3, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, -3, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, 23, -3, -7, 10, 2, 16, 14, 10, 30, -16, -34, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.ARRAY_APPEND, -65, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_READY, -28, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MOVEF_32, 20, 13, 25, Ev3Constants.Opcode.RL16, 28, Ev3Constants.Opcode.OR16, 39, -25, 29, 25, 27, -21, 0, 20, 3, 8, 14, Ev3Constants.Opcode.WRITE32, 4, 0, 2, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE8, 9, 14, 2, -25, -4, -23, -73, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, 19, Ev3Constants.Opcode.CP_GT16, 23, 4, 12, 24, 21, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, -18, -21, -4, -73, -9, 5, -14, Ev3Constants.Opcode.FILE, 17, 13, 19, 27, 12, -8, -20, -3, -12, -7, -16, -9, -1, -16, -20, -1, -1, 12, 14, 11, 16, 11, 17, -20, Ev3Constants.Opcode.MAILBOX_READ, -26, -20, -18, -25, -32, -29, Ev3Constants.Opcode.COM_READDATA, -34, -28, -33, -29, -6, -20, -7, 
        -7, -24, -11, -10, -3, -71, 9, -4, -9, -8, 2, Ev3Constants.Opcode.ARRAY_WRITE, -12, 9, -10, 43, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, 26, Ev3Constants.Opcode.XOR32, 29, 32, 32, 25, 23, -26, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, 43, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, 2, -19, -10, -12, -4, -19, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, 2, -19, -6, -9, -12, -4, -19};
    }

    static {
        A0A();
        A05 = C0388Ct.A01(A07(657, 22, 61));
        A08 = Pattern.compile(A07(899, 10, 19));
        A06 = new HashMap<>();
        A00 = -1;
        A04 = new SparseIntArray();
        A04.put(66, 1);
        A04.put(77, 2);
        A04.put(88, 4);
        A04.put(100, 8);
        A03 = new SparseIntArray();
        A03.put(10, 1);
        A03.put(11, 4);
        A03.put(12, 8);
        A03.put(13, 16);
        A03.put(20, 32);
        A03.put(21, 64);
        A03.put(22, 128);
        A03.put(30, 256);
        A03.put(31, 512);
        A03.put(32, 1024);
        A03.put(40, 2048);
        A03.put(41, 4096);
        A03.put(42, 8192);
        A03.put(50, 16384);
        A03.put(51, 32768);
        A03.put(52, 65536);
        A07 = new HashMap();
        A07.put(A07(345, 3, 76), 1);
        A07.put(A07(352, 3, 65), 4);
        A07.put(A07(355, 3, 9), 16);
        A07.put(A07(358, 3, 99), 64);
        A07.put(A07(361, 3, 70), 256);
        A07.put(A07(313, 4, 79), 1024);
        A07.put(A07(TypedValues.AttributesType.TYPE_EASING, 4, 36), 4096);
        A07.put(A07(321, 4, 54), 16384);
        A07.put(A07(325, 4, 77), 65536);
        A07.put(A07(329, 4, 74), 262144);
        A07.put(A07(333, 4, 10), 1048576);
        A07.put(A07(337, 4, 66), 4194304);
        A07.put(A07(341, 4, 21), 16777216);
        A07.put(A07(221, 3, 72), 2);
        A07.put(A07(224, 3, 70), 8);
        A07.put(A07(227, 3, 119), 32);
        A07.put(A07(230, 3, 0), 128);
        A07.put(A07(233, 3, 93), 512);
        A07.put(A07(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 4, 8), 2048);
        A07.put(A07(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, 4, 124), 8192);
        A07.put(A07(197, 4, 100), 32768);
        A07.put(A07(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, 4, 123), 131072);
        A07.put(A07(205, 4, 44), 524288);
        A07.put(A07(209, 4, 11), 2097152);
        A07.put(A07(YaVersion.YOUNG_ANDROID_VERSION, 4, 15), 8388608);
        A07.put(A07(217, 4, 93), Integer.valueOf(Declaration.PROTECTED_ACCESS));
    }

    public static int A01(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
                break;
            case 16:
                break;
            case 32:
                break;
            case 64:
                break;
            case 128:
                break;
            case 256:
                break;
            case 512:
                break;
            case 1024:
                break;
            case 2048:
                break;
            case 4096:
                break;
            case 8192:
                break;
            case 16384:
                break;
            case 32768:
                break;
            case 65536:
                break;
        }
        return 101376;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> A02(java.lang.String r10) {
        /*
            r9 = 0
            if (r10 != 0) goto L4
            return r9
        L4:
            r2 = 897(0x381, float:1.257E-42)
            r1 = 2
            r0 = 85
            java.lang.String r0 = A07(r2, r1, r0)
            java.lang.String[] r6 = r10.split(r0)
            r8 = 0
            r7 = r6[r8]
            int r0 = r7.hashCode()
            r5 = 3
            r4 = 2
            r3 = 1
            switch(r0) {
                case 3006243: goto L28;
                case 3006244: goto L39;
                case 3199032: goto L4a;
                case 3214780: goto L5a;
                default: goto L1e;
            }
        L1e:
            r8 = -1
        L1f:
            if (r8 == 0) goto L70
            if (r8 == r3) goto L70
            if (r8 == r4) goto L6b
            if (r8 == r5) goto L6b
            return r9
        L28:
            r2 = 936(0x3a8, float:1.312E-42)
            r1 = 4
            r0 = 25
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L1e
            r8 = 2
            goto L1f
        L39:
            r2 = 940(0x3ac, float:1.317E-42)
            r1 = 4
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L1e
            r8 = 3
            goto L1f
        L4a:
            r2 = 953(0x3b9, float:1.335E-42)
            r1 = 4
            r0 = 25
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L1e
            goto L1f
        L5a:
            r2 = 957(0x3bd, float:1.341E-42)
            r1 = 4
            r0 = 34
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L1e
            r8 = 1
            goto L1f
        L6b:
            android.util.Pair r0 = A03(r10, r6)
            return r0
        L70:
            android.util.Pair r0 = A04(r10, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A02(java.lang.String):android.util.Pair");
    }

    public static Pair<Integer, Integer> A03(String str, String[] strArr) {
        Integer numValueOf;
        Integer numValueOf2;
        int length = strArr.length;
        String strA07 = A07(238, 37, 54);
        String strA072 = A07(TypedValues.CycleType.TYPE_WAVE_PHASE, 14, 38);
        if (length < 2) {
            Log.w(strA072, strA07 + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else if (strArr.length >= 3) {
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1]));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[2]));
            } else {
                Log.w(strA072, strA07 + str);
                return null;
            }
            int profile = A04.get(numValueOf.intValue(), -1);
            if (profile == -1) {
                Log.w(strA072, A07(814, 21, 106) + numValueOf);
                return null;
            }
            int i = A03.get(numValueOf2.intValue(), -1);
            if (i == -1) {
                Log.w(strA072, A07(795, 19, 39) + numValueOf2);
                return null;
            }
            Integer numValueOf3 = Integer.valueOf(profile);
            Integer levelInteger = Integer.valueOf(i);
            return new Pair<>(numValueOf3, levelInteger);
        } catch (NumberFormatException unused) {
            Log.w(strA072, strA07 + str);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
    
        android.util.Log.w(r4, A07(835, 27, 74) + r3.group(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c7, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d1, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ee, code lost:
    
        return new android.util.Pair<>(java.lang.Integer.valueOf(r7), r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> A04(java.lang.String r9, java.lang.String[] r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A04(java.lang.String, java.lang.String[]):android.util.Pair");
    }

    public static C0388Ct A05() {
        return A05;
    }

    @Nullable
    public static C0388Ct A06(String str, boolean z) throws D2 {
        List<C0388Ct> listA09 = A09(str, z);
        if (listA09.isEmpty()) {
            return null;
        }
        return listA09.get(0);
    }

    public static synchronized List<C0388Ct> A09(String str, boolean z) throws D2 {
        D1 d1 = new D1(str, z);
        List<C0388Ct> list = A06.get(d1);
        if (list != null) {
            return list;
        }
        D3 vt = C0508Hs.A02 >= 21 ? new VT(z) : new VU();
        ArrayList<C0388Ct> arrayListA08 = A08(d1, vt, str);
        if (z && arrayListA08.isEmpty() && 21 <= C0508Hs.A02 && C0508Hs.A02 <= 23) {
            vt = new VU();
            arrayListA08 = A08(d1, vt, str);
            if (!arrayListA08.isEmpty()) {
                Log.w(A07(TypedValues.CycleType.TYPE_WAVE_PHASE, 14, 38), A07(374, 51, 80) + str + A07(34, 12, 9) + arrayListA08.get(0).A02);
            }
        }
        if (A07(922, 14, 50).equals(str)) {
            arrayListA08.addAll(A08(new D1(A07(912, 10, 75), d1.A01), vt, str));
        }
        A0B(arrayListA08);
        List<C0388Ct> listUnmodifiableList = Collections.unmodifiableList(arrayListA08);
        A06.put(d1, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static void A0B(List<C0388Ct> list) {
        if (C0508Hs.A02 < 26 && list.size() > 1) {
            if (A07(583, 25, 111).equals(list.get(0).A02)) {
                for (int i = 1; i < list.size(); i++) {
                    C0388Ct c0388Ct = list.get(i);
                    if (A07(657, 22, 61).equals(c0388Ct.A02)) {
                        list.remove(i);
                        list.add(0, c0388Ct);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02c1, code lost:
    
        if (A07(85, 5, 49).equals(com.facebook.ads.redexgen.X.C0508Hs.A03) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03d6, code lost:
    
        if (A07(769, 5, 113).equals(com.facebook.ads.redexgen.X.C0508Hs.A03) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a5, code lost:
    
        if (A07(364, 10, 102).equals(r8) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0157, code lost:
    
        if (com.facebook.ads.redexgen.X.C0508Hs.A03.startsWith(A07(236, 2, 94)) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x023a, code lost:
    
        if (A07(774, 6, 120).equals(com.facebook.ads.redexgen.X.C0508Hs.A03) != false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0C(android.media.MediaCodecInfo r7, java.lang.String r8, boolean r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A0C(android.media.MediaCodecInfo, java.lang.String, boolean, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0D(java.lang.String r4) {
        /*
            int r1 = com.facebook.ads.redexgen.X.C0508Hs.A02
            r0 = 22
            if (r1 > r0) goto L4c
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0508Hs.A06
            r2 = 447(0x1bf, float:6.26E-43)
            r1 = 10
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L2a
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0508Hs.A06
            r2 = 439(0x1b7, float:6.15E-43)
            r1 = 8
            r0 = 11
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L4c
        L2a:
            r2 = 479(0x1df, float:6.71E-43)
            r1 = 22
            r0 = 69
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L4a
            r2 = 501(0x1f5, float:7.02E-43)
            r1 = 29
            r0 = 80
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L4c
        L4a:
            r0 = 1
        L4b:
            return r0
        L4c:
            r0 = 0
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A0D(java.lang.String):boolean");
    }
}
