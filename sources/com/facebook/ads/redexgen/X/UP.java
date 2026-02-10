package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: assets/audience_network.dex */
public final class UP extends H1 {
    public static byte[] A00;
    public static final Pattern A01;
    public static final Pattern A02;
    public static final Pattern A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Nullable
    public static UP A00(File file, H5 h5) throws NumberFormatException {
        String name = file.getName();
        if (!name.endsWith(A06(1, 7, 12))) {
            file = A05(file, h5);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = A03.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String strA0C = h5.A0C(Integer.parseInt(matcher.group(1)));
        if (strA0C == null) {
            return null;
        }
        return new UP(strA0C, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_DRAW, -96, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, -98, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, -98, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, -98, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, -98, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, -98, Ev3Constants.Opcode.JR_NEQ8, -72, Ev3Constants.Opcode.JR_NEQF, -98, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_NEQF, -69, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_READY, -67, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_GT16, -107, Ev3Constants.Opcode.SELECTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GT32, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_LT16, -100, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.CP_GTEQF};
    }

    static {
        A07();
        A01 = Pattern.compile(A06(8, 29, 57), 32);
        A02 = Pattern.compile(A06(37, 29, 60), 32);
        A03 = Pattern.compile(A06(66, 30, 46), 32);
    }

    public UP(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    public static UP A01(String str, long j) {
        return new UP(str, j, -1L, -9223372036854775807L, null);
    }

    public static UP A02(String str, long j) {
        return new UP(str, j, -1L, -9223372036854775807L, null);
    }

    public static UP A03(String str, long j, long j2) {
        return new UP(str, j, j2, -9223372036854775807L, null);
    }

    public static File A04(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        String strA06 = A06(0, 1, 9);
        sb.append(strA06);
        sb.append(j);
        sb.append(strA06);
        sb.append(j2);
        sb.append(A06(1, 7, 12));
        return new File(file, sb.toString());
    }

    @Nullable
    public static File A05(File file, H5 h5) throws NumberFormatException {
        String filename;
        String name = file.getName();
        Matcher matcher = A02.matcher(name);
        if (matcher.matches()) {
            String filename2 = matcher.group(1);
            filename = C0508Hs.A0O(filename2);
            if (filename == null) {
                return null;
            }
        } else {
            matcher = A01.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            filename = matcher.group(1);
        }
        File parentFile = file.getParentFile();
        int iA08 = h5.A08(filename);
        String filename3 = matcher.group(2);
        long j = Long.parseLong(filename3);
        String filename4 = matcher.group(3);
        File fileA04 = A04(parentFile, iA08, j, Long.parseLong(filename4));
        if (file.renameTo(fileA04)) {
            return fileA04;
        }
        return null;
    }

    public final UP A08(int i) {
        HD.A04(this.A05);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new UP(this.A04, this.A02, this.A01, jCurrentTimeMillis, A04(this.A03.getParentFile(), i, this.A02, jCurrentTimeMillis));
    }
}
