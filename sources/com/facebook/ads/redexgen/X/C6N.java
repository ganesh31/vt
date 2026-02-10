package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.6N, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6N {
    public static byte[] A02;
    public static String[] A03 = {"xEW9LSpkxtcMkiVkCjWXuTu5CJHPJiyq", "tTP", "A", "dhAFlm3SiPB0s9864OvgcmZEVzRtwwmX", "mnE9bSEHBlleLkXo6La2W5bpkmZqSUyN", "0jwmHWkFqK", "xBcWrb6s57BN1yke0uYkFqIHC7aAgPEb", "dL0KwaEpZdlIbw3ka3MpOkzONR5qkJY2"};
    public static final String A04;
    public static volatile C6N A05;
    public final C0895Xb A00;
    public final Map<String, C6K> A01 = Collections.synchronizedMap(new HashMap());

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A02 = new byte[]{Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE32_F, 26, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GTEQ8, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, 32, Ev3Constants.Opcode.JR_GTEQ8, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_GTEQ8, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, 4, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, 10, 4, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ8, 4, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, 4, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, 10, Ev3Constants.Opcode.MOVE32_16, 30, 22, 19, 26, 27, Ev3Constants.Opcode.SELECTF, 11, 16, Ev3Constants.Opcode.SELECTF, 28, 16, 15, 6, Ev3Constants.Opcode.SELECTF, 19, 16, 28, 30, 19, Ev3Constants.Opcode.SELECTF, 22, 18, 30, 24, 26, Ev3Constants.Opcode.SELECTF, 22, 17, 11, 16, Ev3Constants.Opcode.SELECTF, 28, 30, 28, 23, 26, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, 10, 13, 19, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_16, 14, 1, 2, 12, 5, Ev3Constants.Opcode.JR, 20, 15, Ev3Constants.Opcode.JR, 23, 18, 9, 20, 5, Ev3Constants.Opcode.JR, 2, 9, 20, 13, 1, 16, Ev3Constants.Opcode.JR, 20, 15, Ev3Constants.Opcode.JR, 6, 9, 12, 5, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT8, 21, 18, 12, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTF, 24, 13, 13, 13, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, 13, 27, 31, 19, 21, 23, 0, 3, 13, 8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32};
    }

    static {
        A09();
        A04 = C6N.class.getSimpleName();
    }

    public C6N(C0895Xb c0895Xb) {
        this.A00 = c0895Xb;
    }

    private int A00(String str, @Nullable Bitmap bitmap) throws IOException {
        String strA08 = A08(0, 2, 17);
        if (bitmap == null) {
            A0B(null);
            return 0;
        }
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        try {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    int size = byteArrayOutputStream.size();
                    if (size >= IK.A0E(this.A00)) {
                        A0B(new Throwable(A08(35, 42, 1) + size));
                        A0A(byteArrayOutputStream);
                        A0A(null);
                        return 0;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byteArrayOutputStream.writeTo(fileOutputStream);
                    fileOutputStream.flush();
                    A0A(byteArrayOutputStream);
                    A0A(fileOutputStream);
                    return size;
                } catch (FileNotFoundException fnfe) {
                    Log.e(A04, A08(6, 29, 95) + file.getPath() + strA08, fnfe);
                    A0B(fnfe);
                    A0A(null);
                    A0A(null);
                    return 0;
                }
            } catch (IOException ioe) {
                A0B(ioe);
                Log.e(A04, A08(148, 36, 57) + str + strA08, ioe);
                A0A(null);
                A0A(null);
                return 0;
            } catch (OutOfMemoryError e) {
                A0B(e);
                Log.e(A04, A08(184, 39, 92), e);
                A0A(null);
                A0A(null);
                if (A03[2].length() == 5) {
                    throw new RuntimeException();
                }
                A03[5] = "QxsbBUkJdqjFKv7NMRisOUwCFhjpKYpW";
                return 0;
            }
        } catch (Throwable th) {
            A0A(null);
            A0A(null);
            throw th;
        }
    }

    @Nullable
    private final Bitmap A01(C7N c7n, C6K c6k, int i, int i2, String str) throws IOException {
        if (C6P.A06(c7n) && A08(266, 4, 53).equals(str)) {
            Map<String, C6K> map = this.A01;
            if (A03[4].charAt(4) != 'b') {
                throw new RuntimeException();
            }
            A03[1] = "FHlvPh";
            map.put(c6k.A07, c6k);
        }
        String str2 = c6k.A07;
        C6O c6o = new C6O(c6k.A05, c6k.A06, A08(261, 5, 43), str, str2);
        File fileA07 = A07(this.A00);
        StringBuilder sb = new StringBuilder();
        sb.append(str2.hashCode());
        String url = A08(2, 4, 85);
        sb.append(url);
        String url2 = sb.toString();
        File file = new File(fileA07, url2);
        if (!file.exists()) {
            C6P.A04(c7n, c6o, false);
            String url3 = A08(232, 7, 0);
            if (str2.startsWith(url3)) {
                String url4 = A08(239, 22, 123);
                if (!str2.startsWith(url4)) {
                    return A04(str2, i2, i);
                }
            }
            return A02(c7n, c6k, str);
        }
        C6P.A04(c7n, c6o, true);
        try {
            if (A0C(i2, i)) {
                return C6R.A02(file.getCanonicalPath(), i2, i, this.A00);
            }
            String url5 = file.getCanonicalPath();
            return BitmapFactory.decodeFile(url5);
        } catch (IOException e) {
            A0B(e);
            return null;
        }
    }

    @Nullable
    private Bitmap A02(C7N c7n, C6K c6k, String url) throws Throwable {
        String path;
        Bitmap bitmapA01;
        String str = c6k.A07;
        int i = c6k.A03;
        int i2 = c6k.A04;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IOException e = null;
        String strA08 = A08(223, 9, 70);
        boolean zStartsWith = str.startsWith(strA08);
        String strA082 = A08(239, 22, 123);
        if (zStartsWith || str.startsWith(strA082)) {
            if (str.startsWith(strA08)) {
                path = str.substring(strA08.length());
            } else {
                path = str.substring(strA082.length());
            }
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = this.A00.getAssets().open(path);
                    if (A0C(i, i2)) {
                        try {
                            bitmapA01 = C6R.A01(inputStreamOpen, i, i2);
                        } catch (IOException e2) {
                            e = e2;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (OutOfMemoryError e3) {
                            e = e3;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (Throwable th) {
                            e = th;
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            throw e;
                        }
                    } else {
                        bitmapA01 = BitmapFactory.decodeStream(inputStreamOpen);
                    }
                    if (inputStreamOpen != null) {
                        A0A(inputStreamOpen);
                    }
                } catch (Throwable th2) {
                    e = th2;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (OutOfMemoryError e5) {
                e = e5;
            } catch (Throwable th3) {
                e = th3;
            }
        } else {
            boolean zA0C = A0C(i, i2);
            if (A03[2].length() == 5) {
                Throwable storedThrowable = new RuntimeException();
                throw storedThrowable;
            }
            A03[3] = "EtuvklQgZLPMp8CYh3QQVMKsyyqrprqR";
            if (zA0C) {
                try {
                    bitmapA01 = A05(str, i, i2);
                } catch (IOException e6) {
                    e = e6;
                    A0B(e);
                    bitmapA01 = A03(str);
                }
            } else {
                bitmapA01 = A03(str);
            }
        }
        String string = e != null ? e.toString() : null;
        if (bitmapA01 == null) {
            C6P.A03(c7n, c6k, url, C6P.A03, string, null, null);
            return null;
        }
        long jA00 = A00(str, bitmapA01);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jA00 <= 0) {
            C6P.A03(c7n, c6k, url, C6P.A01, string, null, null);
            if (IK.A0t(c7n)) {
                return null;
            }
            return bitmapA01;
        }
        C6P.A03(c7n, c6k, url, C6P.A02, string, Long.valueOf(jA00), Long.valueOf(jCurrentTimeMillis2));
        return bitmapA01;
    }

    @Nullable
    private Bitmap A03(String str) {
        byte[] bytes;
        QF qfADS = QY.A00(this.A00).ADS(str, new QU());
        if (qfADS != null && (bytes = qfADS.A5r()) != null) {
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        }
        return null;
    }

    @Nullable
    private Bitmap A04(String str, int i, int i2) {
        Bitmap bitmapA02;
        int iA00;
        try {
            boolean zA0C = A0C(i, i2);
            String strA08 = A08(232, 7, 0);
            if (!zA0C) {
                bitmapA02 = BitmapFactory.decodeStream(new FileInputStream(str.substring(strA08.length())), null, null);
            } else {
                bitmapA02 = C6R.A02(str.substring(strA08.length()), i, i2, this.A00);
            }
            iA00 = A00(str, bitmapA02);
        } catch (IOException e) {
            Log.e(A04, A08(105, 43, 38) + str + A08(0, 2, 17), e);
        }
        if (IK.A0t(this.A00) && iA00 <= 0) {
            return null;
        }
        return bitmapA02;
    }

    @Nullable
    private Bitmap A05(String str, int i, int i2) throws IOException {
        URL urlObj = new URL(str);
        HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
        connection.setDoInput(true);
        connection.connect();
        InputStream inputStream = connection.getInputStream();
        Bitmap bitmapA01 = C6R.A01(inputStream, i, i2);
        A0A(inputStream);
        return bitmapA01;
    }

    public static C6N A06(C0895Xb c0895Xb) {
        if (A05 == null) {
            synchronized (C6N.class) {
                if (A05 == null) {
                    A05 = new C6N(c0895Xb);
                }
            }
        }
        return A05;
    }

    public static File A07(C7N c7n) {
        return c7n.getCacheDir();
    }

    public static void A0A(@Nullable Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private void A0B(@Nullable Throwable th) {
        String strA08 = A08(261, 5, 43);
        if (th != null) {
            this.A00.A07().A9C(strA08, C02717s.A1e, new C02727t(th));
        } else {
            this.A00.A07().A9C(strA08, C02717s.A1e, new C02727t(A08(77, 28, 125)));
        }
    }

    private boolean A0C(int i, int i2) {
        return i > 0 && i2 > 0 && IK.A15(this.A00);
    }

    @Nullable
    public final Bitmap A0D(C6K c6k) {
        return A01(this.A00, c6k, c6k.A04, c6k.A03, c6k.A01);
    }

    @Nullable
    public final Bitmap A0E(C7N c7n, String str, int i, int i2, String str2) {
        C6K c6k = this.A01.get(str);
        return (!C6P.A06(c7n) || c6k == null) ? A01(c7n, new C6K(str, i, i2, A08(270, 7, 97), A08(270, 7, 97)), i2, i, str2) : A01(c7n, c6k, i2, i, str2);
    }

    @Nullable
    public final File A0F(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final String A0G(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 85));
        return file.exists() ? file.getPath() : str;
    }
}
