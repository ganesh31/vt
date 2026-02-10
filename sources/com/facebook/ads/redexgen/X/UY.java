package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class UY implements GX {
    public static byte[] A07;
    public static String[] A08 = {"CpiOlZ", "ukFexlYSIMwQqH0UvFPWGqG0YthdqpHq", "2yw2Gs2GC2jxZI0Hgcr1UjVZgWf7BNvx", "7SwPVGS0jIrCQlvIcpAA6U9bhm4jPR5r", "7pQ8HXcSNS6Xqd33VYljkiTEbCcLAkDq", "kKrkJSZnynA87WgMdnYScFfJH7qszUrQ", "lo5", "kH5jcAc5XMYXCXQVRoC"};
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public InputStream A03;
    public boolean A04;
    public final Resources A05;

    @Nullable
    public final InterfaceC0483Gt<? super UY> A06;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{-9, 10, 24, 20, 26, 23, 8, 10, Ev3Constants.Opcode.MEMORY_USAGE, 14, 9, 10, 19, 25, 14, 11, 14, 10, 23, Ev3Constants.Opcode.MEMORY_USAGE, 18, 26, 24, 25, Ev3Constants.Opcode.MEMORY_USAGE, 7, 10, Ev3Constants.Opcode.MEMORY_USAGE, 6, 19, Ev3Constants.Opcode.MEMORY_USAGE, 14, 19, 25, 10, 12, 10, 23, Ev3Constants.Opcode.COM_GET, 5, 2, -7, Ev3Constants.Opcode.COM_READY, 29, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.AND16, 35, 21, Ev3Constants.Opcode.COM_READY, 35, 19, 24, 21, 29, 21, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OR32, 17, 39, Ev3Constants.Opcode.OR32, 21, 35, 31, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, 19, 21, Ev3Constants.Opcode.AND8, 19, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.AND8, 21, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0467Gb c0467Gb) throws IOException {
        try {
            this.A02 = c0467Gb.A04;
            if (!TextUtils.equals(A00(70, 11, 107), this.A02.getScheme())) {
                throw new C0482Gs(A00(39, 31, 105));
            }
            try {
                this.A01 = this.A05.openRawResourceFd(Integer.parseInt(this.A02.getLastPathSegment()));
                this.A03 = new FileInputStream(this.A01.getFileDescriptor());
                this.A03.skip(this.A01.getStartOffset());
                if (this.A03.skip(c0467Gb.A03) < c0467Gb.A03) {
                    throw new EOFException();
                }
                if (c0467Gb.A02 != -1) {
                    this.A00 = c0467Gb.A02;
                } else {
                    long length = this.A01.getLength();
                    this.A00 = length != -1 ? length - c0467Gb.A03 : -1L;
                }
                this.A04 = true;
                InterfaceC0483Gt<? super UY> interfaceC0483Gt = this.A06;
                if (interfaceC0483Gt != null) {
                    interfaceC0483Gt.ACq(this, c0467Gb);
                }
                return this.A00;
            } catch (NumberFormatException unused) {
                throw new C0482Gs(A00(0, 39, 94));
            }
        } catch (IOException e) {
            throw new C0482Gs(e);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.RawResourceDataSource> */
    public UY(Context context, @Nullable InterfaceC0483Gt<? super UY> interfaceC0483Gt) {
        this.A05 = context.getResources();
        this.A06 = interfaceC0483Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws C0482Gs {
        this.A02 = null;
        try {
            try {
                if (this.A03 != null) {
                    this.A03.close();
                }
                this.A03 = null;
            } catch (Throwable th) {
                this.A03 = null;
                try {
                    try {
                        if (this.A01 != null) {
                            this.A01.close();
                        }
                        this.A01 = null;
                        if (this.A04) {
                            this.A04 = false;
                            InterfaceC0483Gt<? super UY> interfaceC0483Gt = this.A06;
                            if (interfaceC0483Gt != null) {
                                interfaceC0483Gt.ACp(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new C0482Gs(e);
                    }
                } catch (Throwable th2) {
                    this.A01 = null;
                    if (this.A04) {
                        this.A04 = false;
                        if (A08[2].charAt(29) == 'a') {
                            throw new RuntimeException();
                        }
                        A08[2] = "1dLzNM8YJghYPUE3el087nYOwU1DEDce";
                        InterfaceC0483Gt<? super UY> interfaceC0483Gt2 = this.A06;
                        if (interfaceC0483Gt2 != null) {
                            interfaceC0483Gt2.ACp(this);
                        }
                    }
                    throw th2;
                }
            }
            try {
                try {
                    if (this.A01 != null) {
                        this.A01.close();
                    }
                } catch (IOException e2) {
                    throw new C0482Gs(e2);
                }
            } finally {
                this.A01 = null;
                if (this.A04) {
                    this.A04 = false;
                    InterfaceC0483Gt<? super UY> interfaceC0483Gt3 = this.A06;
                    if (interfaceC0483Gt3 != null) {
                        interfaceC0483Gt3.ACp(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new C0482Gs(e3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A00;
        if (A08[3].charAt(24) == 'w') {
            throw new RuntimeException();
        }
        A08[0] = "oumASG";
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C0482Gs(e);
            }
        }
        int i3 = this.A03.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.A00 == -1) {
                return -1;
            }
            throw new C0482Gs(new EOFException());
        }
        long j2 = this.A00;
        if (j2 != -1) {
            this.A00 = j2 - i3;
        }
        InterfaceC0483Gt<? super UY> interfaceC0483Gt = this.A06;
        if (interfaceC0483Gt != null) {
            interfaceC0483Gt.AAS(this, i3);
        }
        return i3;
    }
}
