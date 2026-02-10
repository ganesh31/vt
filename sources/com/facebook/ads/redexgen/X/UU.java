package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class UU implements GX {
    public static byte[] A0L;
    public static String[] A0M = {"BZiYu5nwNf87X3b9kN", "UgTeeMN2jxyMd9Kylf", "PJ", "CPqLt3pCFfCSwfi", "XN4Dvc1", "tWEaaCCiJhgiXtacO5se5vgeqa", "S002dfR", "J7ycXdK5d"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public GX A07;
    public H1 A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final GX A0D;
    public final GX A0E;
    public final GX A0F;
    public final InterfaceC0487Gx A0G;

    @Nullable
    public final InterfaceC0489Gz A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0L = new byte[]{Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_GTEQ8, -106, -104, -99, -102, -103, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, -102, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.TIMER_READ, -102, -106, -103};
    }

    static {
        A06();
    }

    public UU(InterfaceC0487Gx interfaceC0487Gx, GX gx, GX gx2, @Nullable GV gv, int i, @Nullable InterfaceC0489Gz interfaceC0489Gz) {
        this.A0G = interfaceC0487Gx;
        this.A0D = gx2;
        this.A0I = (i & 1) != 0;
        this.A0K = (i & 2) != 0;
        this.A0J = (i & 4) != 0;
        this.A0F = gx;
        if (gv != null) {
            this.A0E = new UX(gx, gv);
        } else {
            this.A0E = null;
        }
        this.A0H = interfaceC0489Gz;
    }

    private int A00(C0467Gb c0467Gb) {
        if (this.A0K) {
            boolean z = this.A0C;
            String[] strArr = A0M;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[3] = "r97zDVaaptRGknr";
            strArr2[6] = "AimjfMN";
            if (z) {
                if (A0M[7].length() != 14) {
                    A0M[7] = "lgdHkpCnxjAeRqVRog4eGXXV3TVVS";
                    return 0;
                }
                A0M[4] = "GvTYan8nqvP";
                return 0;
            }
        }
        if (this.A0J && c0467Gb.A02 == -1) {
            return 1;
        }
        return -1;
    }

    public static Uri A01(InterfaceC0487Gx interfaceC0487Gx, String str, Uri uri) {
        H7 contentMetadata = interfaceC0487Gx.A6F(str);
        Uri uriA01 = H8.A01(contentMetadata);
        return uriA01 == null ? uri : uriA01;
    }

    private void A03() throws IOException {
        GX gx = this.A07;
        if (gx == null) {
            return;
        }
        try {
            gx.close();
            this.A07 = null;
            this.A0A = false;
            H1 h1 = this.A08;
            if (A0M[5].length() != 26) {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "f78PdfdQFRIsoy9";
            strArr[6] = "Xl8bArW";
            if (h1 != null) {
                this.A0G.AE8(h1);
                this.A08 = null;
            }
        } catch (Throwable th) {
            this.A07 = null;
            this.A0A = false;
            H1 h12 = this.A08;
            if (h12 != null) {
                this.A0G.AE8(h12);
                this.A08 = null;
            }
            throw th;
        }
    }

    private void A04() {
        if (this.A0H != null && this.A04 > 0) {
            this.A0G.A5y();
            throw new NullPointerException(A02(0, 17, 18));
        }
    }

    private void A05() throws IOException {
        this.A01 = 0L;
        if (A0C()) {
            this.A0G.AEs(this.A09, this.A03);
        }
    }

    private void A07(IOException iOException) {
        if (A0A() || (iOException instanceof C0485Gv)) {
            this.A0C = true;
        }
    }

    private void A08(boolean z) throws IOException {
        H1 h1AFP;
        long jMin;
        C0467Gb c0467Gb;
        GX nextDataSource;
        long j;
        if (this.A0B) {
            h1AFP = null;
        } else if (this.A0I) {
            try {
                h1AFP = this.A0G.AFP(this.A09, this.A03);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            h1AFP = this.A0G.AFQ(this.A09, this.A03);
        }
        if (h1AFP == null) {
            nextDataSource = this.A0F;
            c0467Gb = new C0467Gb(this.A06, this.A03, this.A01, this.A09, this.A00);
        } else if (h1AFP.A05) {
            Uri uriFromFile = Uri.fromFile(h1AFP.A03);
            long filePosition = this.A03 - h1AFP.A02;
            long length = h1AFP.A01 - filePosition;
            long j2 = this.A01;
            if (j2 != -1) {
                length = Math.min(length, j2);
            }
            c0467Gb = new C0467Gb(uriFromFile, this.A03, filePosition, length, this.A09, this.A00);
            nextDataSource = this.A0D;
        } else {
            if (h1AFP.A02()) {
                jMin = this.A01;
            } else {
                jMin = h1AFP.A01;
                long length2 = this.A01;
                if (length2 != -1) {
                    jMin = Math.min(jMin, length2);
                }
            }
            c0467Gb = new C0467Gb(this.A06, this.A03, jMin, this.A09, this.A00);
            if (this.A0E != null) {
                nextDataSource = this.A0E;
            } else {
                nextDataSource = this.A0F;
                this.A0G.AE8(h1AFP);
                h1AFP = null;
            }
        }
        if (!this.A0B && nextDataSource == this.A0F) {
            j = this.A03 + 102400;
        } else {
            j = Long.MAX_VALUE;
        }
        this.A02 = j;
        if (z) {
            HD.A04(A09());
            if (nextDataSource == this.A0F) {
                return;
            }
            try {
                A03();
            } catch (Throwable th) {
                if (h1AFP.A01()) {
                    this.A0G.AE8(h1AFP);
                }
                throw th;
            }
        }
        if (h1AFP != null && h1AFP.A01()) {
            this.A08 = h1AFP;
        }
        this.A07 = nextDataSource;
        this.A0A = c0467Gb.A02 == -1;
        long jADF = nextDataSource.ADF(c0467Gb);
        H9 h9 = new H9();
        if (this.A0A) {
            if (A0M[2].length() != 2) {
                throw new RuntimeException();
            }
            A0M[7] = "GQ8HbidAJ3";
            if (jADF != -1) {
                this.A01 = jADF;
                H8.A05(h9, this.A03 + this.A01);
            }
        }
        if (A0B()) {
            this.A05 = this.A07.A7w();
            if (true ^ this.A06.equals(this.A05)) {
                Uri uri = this.A05;
                if (A0M[5].length() != 26) {
                    H8.A06(h9, uri);
                } else {
                    A0M[4] = "mDcPGOd9V6d2O";
                    H8.A06(h9, uri);
                }
            } else {
                H8.A04(h9);
            }
        }
        if (A0C()) {
            this.A0G.A3Q(this.A09, h9);
        }
    }

    private boolean A09() {
        return this.A07 == this.A0F;
    }

    private boolean A0A() {
        return this.A07 == this.A0D;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        return this.A07 == this.A0E;
    }

    public static boolean A0D(IOException iOException) {
        for (IOException cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof GY) && ((GY) cause).A00 == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0467Gb c0467Gb) throws IOException {
        try {
            this.A09 = H3.A02(c0467Gb);
            this.A06 = c0467Gb.A04;
            this.A05 = A01(this.A0G, this.A09, this.A06);
            this.A00 = c0467Gb.A00;
            this.A03 = c0467Gb.A03;
            this.A0B = A00(c0467Gb) != -1;
            boolean z = this.A0B;
            long j = c0467Gb.A02;
            if (A0M[5].length() != 26) {
                throw new RuntimeException();
            }
            A0M[7] = "dSesbL2WrDww4Bz10U5v5xJMfaPPoRtG";
            if (j != -1 || this.A0B) {
                this.A01 = c0467Gb.A02;
            } else {
                this.A01 = this.A0G.A6E(this.A09);
                if (this.A01 != -1) {
                    this.A01 -= c0467Gb.A03;
                    if (this.A01 <= 0) {
                        throw new GY(0);
                    }
                }
            }
            A08(false);
            return this.A01;
        } catch (IOException e) {
            A07(e);
            throw e;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        try {
            A03();
        } catch (IOException e) {
            A07(e);
            throw e;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.A01 == 0) {
            return -1;
        }
        try {
            if (this.A03 >= this.A02) {
                A08(true);
            }
            int i3 = this.A07.read(bArr, i, i2);
            if (i3 != -1) {
                if (A0A()) {
                    this.A04 += i3;
                }
                this.A03 += i3;
                if (this.A01 != -1) {
                    this.A01 -= i3;
                }
            } else if (this.A0A) {
                A05();
            } else if (this.A01 > 0 || this.A01 == -1) {
                A03();
                A08(false);
                return read(bArr, i, i2);
            }
            return i3;
        } catch (IOException e) {
            if (this.A0A && A0D(e)) {
                A05();
                return -1;
            }
            A07(e);
            throw e;
        }
    }
}
