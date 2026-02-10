package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.kawa.functions.LispEscapeFormat;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.ads.redexgen.X.Hs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0508Hs {
    public static byte[] A00;
    public static String[] A01 = {"JF8j3t1HwJT5EX7h2jp0j9eMtppSOce9", "bVB", "ltH01aD2TBhyeSmW2ET0a07tTk5QkmFr", "AMMPHbHSbjritPLyUoLBmXYgXqsBcTWc", "Cd17kVbH8oozZtTedkioqyMXzNiJv0jO", "AlRpG3C8qavF3k0fHF7MzZY1YCESWA0o", "tU2sByQXaXHMLRkvLgWzE699OjFwn00c", "PTr"};
    public static final int A02;
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public static final String A06;
    public static final Pattern A07;
    public static final Pattern A08;
    public static final Pattern A09;
    public static final int[] A0A;

    public static String A0J(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0U() {
        A00 = new byte[]{-110, -102, -66, Ev3Constants.Opcode.MAILBOX_TEST, -32, -25, -22, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -32, Ev3Constants.Opcode.COM_REMOVE, -28, -31, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, -110, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -106, Ev3Constants.Opcode.UI_WRITE, -101, -74, Ev3Constants.Opcode.UI_WRITE, -69, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RANDOM, -68, -17, -26, -57, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -16, Ev3Constants.Opcode.MAILBOX_READY, -23, Ev3Constants.Opcode.ARRAY_READ, -32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -74, -75, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.RANDOM, -103, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, -96, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, -99, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, -108, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, -104, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, -99, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POSITION, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEDATA};
    }

    static {
        int i;
        A0U();
        if (Build.VERSION.SDK_INT == 25 && Build.VERSION.CODENAME.charAt(0) == 'O') {
            i = 26;
        } else {
            i = Build.VERSION.SDK_INT;
        }
        A02 = i;
        A03 = Build.DEVICE;
        A05 = Build.MANUFACTURER;
        A06 = Build.MODEL;
        StringBuilder sb = new StringBuilder();
        sb.append(A03);
        String strA0J = A0J(130, 2, 19);
        sb.append(strA0J);
        sb.append(A06);
        sb.append(strA0J);
        sb.append(A05);
        sb.append(strA0J);
        sb.append(A02);
        A04 = sb.toString();
        A08 = Pattern.compile(A0J(33, 95, 17));
        A09 = Pattern.compile(A0J(157, 84, 77));
        A07 = Pattern.compile(A0J(16, 17, 82));
        A0A = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
    }

    public static float A00(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static int A01(int i) {
        if (i == 0) {
            return 16777216;
        }
        if (i == 1) {
            return 3538944;
        }
        if (i == 2) {
            return 13107200;
        }
        if (i == 3 || i == 4) {
            return 131072;
        }
        throw new IllegalStateException();
    }

    public static int A02(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i == 24) {
            return Integer.MIN_VALUE;
        }
        if (i != 32) {
            return 0;
        }
        return 1073741824;
    }

    public static int A03(int i) {
        switch (i) {
        }
        return 3;
    }

    public static int A04(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    public static int A05(int i, int i2) {
        if (i != Integer.MIN_VALUE) {
            if (i != 1073741824) {
                if (i == 2) {
                    return i2 * 2;
                }
                if (i == 3) {
                    return i2;
                }
                if (i != 4) {
                    throw new IllegalArgumentException();
                }
            }
            return i2 * 4;
        }
        return i2 * 3;
    }

    public static int A06(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    public static int A07(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static int A08(String str) {
        int length = str.length();
        HD.A03(length <= 4);
        int i = 0;
        String[] strArr = A01;
        String str2 = strArr[0];
        String str3 = strArr[2];
        int iCharAt = str2.charAt(23);
        int length2 = str3.charAt(23);
        if (iCharAt == length2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[5] = "RAd5UdX59OQjNDT3JxhhOApVs8jjNxSn";
        strArr2[6] = "KQUp7Xf1mOR3tMOGflwFtA5yHXTPdbTM";
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i << 8;
            char cCharAt = str.charAt(i2);
            String[] strArr3 = A01;
            String str4 = strArr3[7];
            String str5 = strArr3[1];
            int result = str4.length();
            int length3 = str5.length();
            if (result != length3) {
                throw new RuntimeException();
            }
            String[] strArr4 = A01;
            strArr4[4] = "RubBwm4biJuQNNR1z7eA1TQZZC1gzQpZ";
            strArr4[3] = "Oqa0pFNkPWKQn3TTOi550MgIWhVzCj9Y";
            i = i3 | cCharAt;
        }
        return i;
    }

    public static int A09(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            int[] iArr = A0A;
            int i4 = bArr[i];
            i3 = (i3 << 8) ^ iArr[((i3 >>> 24) ^ (i4 & 255)) & 255];
            i++;
        }
        return i3;
    }

    public static int A0A(long[] jArr, long j, boolean z, boolean z2) {
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        } else {
            do {
                iBinarySearch++;
                int index = jArr.length;
                if (iBinarySearch >= index) {
                    break;
                }
            } while (jArr[iBinarySearch] == j);
            if (z) {
                iBinarySearch--;
            }
        }
        if (!z2) {
            return iBinarySearch;
        }
        int index2 = jArr.length;
        return Math.min(index2 - 1, iBinarySearch);
    }

    public static int A0B(long[] jArr, long j, boolean z, boolean z2) {
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            int index = iBinarySearch + 2;
            iBinarySearch = -index;
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (jArr[iBinarySearch] == j);
            if (z) {
                iBinarySearch++;
            }
        }
        return z2 ? Math.max(0, iBinarySearch) : iBinarySearch;
    }

    public static long A0C(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        double d = j * f;
        String[] strArr = A01;
        if (strArr[5].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[5] = "1ZOMuTiEMhtbRIz5bKadqRaXKsoHHbRP";
        strArr2[6] = "QnTjrxDrjRZtyDORwGSzxuPKKeihXfTh";
        return Math.round(d);
    }

    public static long A0D(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        return Math.round(j / f);
    }

    public static long A0E(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    public static long A0F(long j, long j2, long j3) {
        if (j3 >= j2 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long j4 = j * (j2 / j3);
            String[] strArr = A01;
            if (strArr[0].charAt(23) == strArr[2].charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "59M0YOVKrDavuRzBNhchXtbiUTOLY6ct";
            strArr2[3] = "nv0qDcEpgEd8nCO6bp9kjANCF9utEQKg";
            return j4;
        }
        return (long) (j * (j2 / j3));
    }

    public static long A0G(long j, long j2, long j3) {
        long j4 = j + j2;
        if (((j ^ j4) & (j2 ^ j4)) < 0) {
            return j3;
        }
        return j4;
    }

    public static long A0H(long j, long j2, long j3) {
        long j4 = j - j2;
        if (((j ^ j2) & (j ^ j4)) < 0) {
            return j3;
        }
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long A0I(long r11, com.facebook.ads.redexgen.X.C03209q r13, long r14, long r16) {
        /*
            com.facebook.ads.redexgen.X.9q r0 = com.facebook.ads.redexgen.X.C03209q.A04
            r1 = r13
            boolean r0 = r0.equals(r1)
            r8 = r11
            if (r0 == 0) goto Lb
            return r8
        Lb:
            long r10 = r1.A01
            r12 = -9223372036854775808
            long r6 = A0H(r8, r10, r12)
            long r10 = r1.A00
            r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r1 = A0G(r8, r10, r12)
            r5 = 1
            int r0 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r0 > 0) goto L46
            int r0 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r0 > 0) goto L46
            r4 = 1
        L28:
            int r0 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r0 > 0) goto L57
            int r3 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0508Hs.A01
            r0 = 7
            r1 = r2[r0]
            r0 = 1
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L48
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L46:
            r4 = 0
            goto L28
        L48:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0508Hs.A01
            java.lang.String r1 = "rOtRm6QuRPH8qi2SZzi47vWl29tMYhIG"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "R6btjf1RMRc5keSJHvpqh3VTGKeww4Yd"
            r0 = 3
            r2[r0] = r1
            if (r3 > 0) goto L57
            goto L58
        L57:
            r5 = 0
        L58:
            if (r4 == 0) goto L6e
            if (r5 == 0) goto L6e
            long r0 = r14 - r8
            long r3 = java.lang.Math.abs(r0)
            long r0 = r16 - r8
            long r1 = java.lang.Math.abs(r0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L6d
            return r14
        L6d:
            return r16
        L6e:
            if (r4 == 0) goto L71
            return r14
        L71:
            if (r5 == 0) goto L74
            return r16
        L74:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0508Hs.A0I(long, com.facebook.ads.redexgen.X.9q, long, long):long");
    }

    public static String A0K(Context context, String str) {
        String strA0J;
        try {
            strA0J = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            strA0J = A0J(133, 1, 76);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String versionName = A0J(132, 1, 12);
        sb.append(versionName);
        sb.append(strA0J);
        String versionName2 = A0J(0, 16, 111);
        sb.append(versionName2);
        String versionName3 = Build.VERSION.RELEASE;
        sb.append(versionName3);
        String versionName4 = A0J(128, 2, 68);
        sb.append(versionName4);
        String versionName5 = A0J(134, 18, 116);
        sb.append(versionName5);
        String versionName6 = sb.toString();
        return versionName6;
    }

    @Nullable
    public static String A0L(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return A0M(str);
        }
    }

    public static String A0M(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.US);
    }

    public static String A0N(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(Locale.US);
    }

    public static String A0O(String str) throws NumberFormatException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int percentCharacterCount = str.charAt(i2);
            if (percentCharacterCount == 37) {
                i++;
            }
        }
        if (i == 0) {
            return str;
        }
        int length2 = i * 2;
        int startOfNotEscaped = length - length2;
        StringBuilder sb = new StringBuilder(startOfNotEscaped);
        Matcher matcher = A07.matcher(str);
        int expectedLength = 0;
        while (i > 0 && matcher.find()) {
            int length3 = Integer.parseInt(matcher.group(1), 16);
            char c = (char) length3;
            int length4 = matcher.start();
            sb.append((CharSequence) str, expectedLength, length4);
            sb.append(c);
            expectedLength = matcher.end();
            i--;
        }
        if (expectedLength < length) {
            sb.append((CharSequence) str, expectedLength, length);
        }
        int length5 = sb.length();
        if (length5 != startOfNotEscaped) {
            return null;
        }
        return sb.toString();
    }

    public static String A0P(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String A0Q(byte[] bArr) {
        return new String(bArr, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0R(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0S(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            sb.append(objArr[i].getClass().getSimpleName());
            if (i < objArr.length - 1) {
                sb.append(A0J(130, 2, 19));
            }
        }
        return sb.toString();
    }

    public static ExecutorService A0T(String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC0507Hr(str));
    }

    public static void A0V(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    public static void A0W(GX gx) {
        if (gx != null) {
            try {
                gx.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void A0X(@Nullable Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void A0Y(Throwable th) throws Throwable {
        A0Z(th);
    }

    public static <T extends Throwable> void A0Z(Throwable th) throws Throwable {
        throw th;
    }

    public static void A0a(long[] jArr, long j, long j2) {
        if (j2 >= j) {
            long j3 = j2 % j;
            String[] strArr = A01;
            if (strArr[7].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "aDtdh5JcBBaWJ0l36IU12unkzAom61WH";
            strArr2[3] = "TKBn8eeBX9HT0995eIbPxApcyozCTpSm";
            if (j3 == 0) {
                long j4 = j2 / j;
                for (int i = 0; i < jArr.length; i++) {
                    long divisionFactor = jArr[i];
                    jArr[i] = divisionFactor / j4;
                }
                return;
            }
        }
        if (j2 < j && j % j2 == 0) {
            long j5 = j / j2;
            for (int i2 = 0; i2 < jArr.length; i2++) {
                long multiplicationFactor = jArr[i2];
                jArr[i2] = multiplicationFactor * j5;
            }
            return;
        }
        double d = j / j2;
        int i3 = 0;
        while (true) {
            int length = jArr.length;
            String[] strArr3 = A01;
            if (strArr3[7].length() != strArr3[1].length()) {
                String[] strArr4 = A01;
                strArr4[5] = "z2P3U6eAjWkNd94QbMv3FZH2cw2CwROX";
                strArr4[6] = "fla9XWK4U9FolyznFRaDI9c5wGrhI32q";
                if (i3 >= length) {
                    return;
                }
            } else {
                String[] strArr5 = A01;
                strArr5[7] = "FjF";
                strArr5[1] = "mVF";
                if (i3 >= length) {
                    return;
                }
            }
            double multiplicationFactor2 = (long) (jArr[i3] * d);
            jArr[i3] = multiplicationFactor2;
            i3++;
        }
    }

    public static boolean A0b(int i) {
        return i == Integer.MIN_VALUE || i == 1073741824;
    }

    public static boolean A0c(int i) {
        return i == 3 || i == 2 || i == Integer.MIN_VALUE || i == 1073741824 || i == 4;
    }

    public static boolean A0d(int i) {
        return i == 10 || i == 13;
    }

    public static boolean A0e(Uri uri) {
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme)) {
            String scheme2 = A0J(LispEscapeFormat.ESCAPE_NORMAL, 4, 106);
            if (!scheme2.equals(scheme)) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0f(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A0g(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static byte[] A0h(String str) {
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            int i3 = Character.digit(str.charAt(i2), 16) << 4;
            bArr[i] = (byte) (i3 + Character.digit(str.charAt(i2 + 1), 16));
        }
        return bArr;
    }

    public static byte[] A0i(String str) {
        return str.getBytes(Charset.forName(A0J(152, 5, 94)));
    }

    public static int[] A0j(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        String[] strArr = A01;
        String str = strArr[5];
        String str2 = strArr[6];
        int iCharAt = str.charAt(4);
        int length = str2.charAt(4);
        if (iCharAt == length) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[4] = "qkJvasGIgi3zbdcmDWONWoV42QfeFSN8";
        strArr2[3] = "LbB8o9ruE6ZWqRf815tKqiwznPIX7mJm";
        for (int i = 0; i < size; i++) {
            int length2 = list.get(i).intValue();
            iArr[i] = length2;
        }
        return iArr;
    }

    public static <T> T[] A0k(T[] tArr, int i) {
        HD.A03(i <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i);
    }

    public static String[] A0l(String str, String str2) {
        return str.split(str2, -1);
    }

    public static String[] A0m(String str, String str2) {
        return str.split(str2, 2);
    }
}
