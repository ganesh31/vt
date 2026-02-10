package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.extractor.ts.TsPayloadReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0845Va implements InterfaceC0379Cj {
    public static String[] A05 = {"ZoOhGYHP8SNfCMTpI8hB8esJvCxQNk4a", "iCY0vtQk2BMTn8YKksXnllwhxYcEMWPa", "FRJmrfeKqiG8dvU06WzW6", "wyGcQq4l", "", "l2", "ODNaIWitniiqKmZchEPotBtPtmPon6SS", "r1S7VBlY5d2QYAsiLWImTDUS2fBhu4wR"};
    public final int A00;
    public final /* synthetic */ VZ A04;
    public final C0491Hb A03 = new C0491Hb(new byte[5]);
    public final SparseArray<InterfaceC0385Cq> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A4B(C0492Hc c0492Hc) {
        C0504Ho c0504Ho;
        InterfaceC0385Cq interfaceC0385CqA4S;
        if (c0492Hc.A0E() != 2) {
            return;
        }
        if (this.A04.A05 == 1 || this.A04.A05 == 2 || this.A04.A01 == 1) {
            c0504Ho = (C0504Ho) this.A04.A0B.get(0);
        } else {
            c0504Ho = new C0504Ho(((C0504Ho) this.A04.A0B.get(0)).A03());
            this.A04.A0B.add(c0504Ho);
        }
        c0492Hc.A0Z(2);
        int iA0I = c0492Hc.A0I();
        int i = 5;
        c0492Hc.A0Z(5);
        c0492Hc.A0a(this.A03, 2);
        int i2 = 4;
        this.A03.A08(4);
        int i3 = 12;
        c0492Hc.A0Z(this.A03.A04(12));
        int i4 = 21;
        if (this.A04.A05 == 2 && this.A04.A03 == null) {
            C0382Cn c0382Cn = new C0382Cn(21, null, null, new byte[0]);
            VZ vz = this.A04;
            vz.A03 = vz.A09.A4S(21, c0382Cn);
            this.A04.A03.A8X(c0504Ho, this.A04.A02, new C0384Cp(iA0I, 21, 8192));
        }
        this.A01.clear();
        this.A02.clear();
        int iA04 = c0492Hc.A04();
        while (true) {
            if (iA04 <= 0) {
                int size = this.A02.size();
                for (int i5 = 0; i5 < size; i5++) {
                    int iKeyAt = this.A02.keyAt(i5);
                    this.A04.A07.put(iKeyAt, true);
                    InterfaceC0385Cq interfaceC0385CqValueAt = this.A01.valueAt(i5);
                    if (interfaceC0385CqValueAt != null) {
                        VZ vz2 = this.A04;
                        String[] strArr = A05;
                        if (strArr[5].length() != strArr[4].length()) {
                            A05[0] = "prZScD3eoAfWT6wNb9RUJeZXyBQ1ma5M";
                            if (interfaceC0385CqValueAt != vz2.A03) {
                                interfaceC0385CqValueAt.A8X(c0504Ho, this.A04.A02, new C0384Cp(iA0I, iKeyAt, 8192));
                            }
                            this.A04.A06.put(this.A02.valueAt(i5), interfaceC0385CqValueAt);
                        }
                    }
                }
                if (this.A04.A05 == 2) {
                    if (this.A04.A04) {
                        return;
                    }
                    this.A04.A02.A5G();
                    this.A04.A01 = 0;
                    this.A04.A04 = true;
                    return;
                }
                this.A04.A06.remove(this.A00);
                VZ vz3 = this.A04;
                vz3.A01 = vz3.A05 != 1 ? this.A04.A01 - 1 : 0;
                if (this.A04.A01 == 0) {
                    this.A04.A02.A5G();
                    this.A04.A04 = true;
                    return;
                }
                return;
            }
            c0492Hc.A0a(this.A03, i);
            int iA042 = this.A03.A04(8);
            this.A03.A08(3);
            int iA043 = this.A03.A04(13);
            this.A03.A08(i2);
            int iA044 = this.A03.A04(i3);
            C0382Cn c0382CnA00 = A00(c0492Hc, iA044);
            if (iA042 == 6) {
                iA042 = c0382CnA00.A00;
            }
            iA04 -= iA044 + 5;
            int i6 = this.A04.A05 == 2 ? iA042 : iA043;
            if (!this.A04.A07.get(i6)) {
                if (this.A04.A05 == 2 && iA042 == i4) {
                    VZ vz4 = this.A04;
                    String[] strArr2 = A05;
                    if (strArr2[2].length() == strArr2[3].length()) {
                        break;
                    }
                    A05[0] = "McoDKrxcl9g055s4tJZatQwjzcY0TxoH";
                    interfaceC0385CqA4S = vz4.A03;
                } else {
                    interfaceC0385CqA4S = this.A04.A09.A4S(iA042, c0382CnA00);
                }
                if (this.A04.A05 != 2 || iA043 < this.A02.get(i6, 8192)) {
                    this.A02.put(i6, iA043);
                    this.A01.put(i6, interfaceC0385CqA4S);
                }
            }
            i = 5;
            i2 = 4;
            i3 = 12;
            i4 = 21;
        }
        throw new RuntimeException();
    }

    public C0845Va(VZ vz, int i) {
        this.A04 = vz;
        this.A00 = i;
    }

    private C0382Cn A00(C0492Hc c0492Hc, int i) {
        int iA06 = c0492Hc.A06();
        int i2 = iA06 + i;
        int descriptorLength = -1;
        String strTrim = null;
        List<TsPayloadReader.DvbSubtitleInfo> dvbSubtitleInfos = null;
        while (c0492Hc.A06() < i2) {
            int descriptorsStartPosition = c0492Hc.A0E();
            int iA062 = c0492Hc.A06() + c0492Hc.A0E();
            if (descriptorsStartPosition == 5) {
                long jA0M = c0492Hc.A0M();
                if (jA0M != VZ.A0F) {
                    long j = VZ.A0G;
                    if (A05[0].charAt(13) == 108) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A05;
                    strArr[5] = "OX";
                    strArr[4] = "";
                    if (jA0M == j) {
                        descriptorLength = 135;
                    } else if (jA0M == VZ.A0H) {
                        descriptorLength = 36;
                    }
                } else {
                    descriptorLength = 129;
                }
            } else if (descriptorsStartPosition == 106) {
                descriptorLength = 129;
            } else if (descriptorsStartPosition == 122) {
                descriptorLength = 135;
            } else if (descriptorsStartPosition == 123) {
                descriptorLength = 138;
            } else if (descriptorsStartPosition == 10) {
                strTrim = c0492Hc.A0S(3).trim();
            } else if (descriptorsStartPosition == 89) {
                descriptorLength = 89;
                dvbSubtitleInfos = new ArrayList<>();
                while (c0492Hc.A06() < iA062) {
                    String language = c0492Hc.A0S(3).trim();
                    int streamType = c0492Hc.A0E();
                    byte[] bArr = new byte[4];
                    c0492Hc.A0c(bArr, 0, 4);
                    dvbSubtitleInfos.add(new C0381Cm(language, streamType, bArr));
                }
            }
            c0492Hc.A0Z(iA062 - c0492Hc.A06());
        }
        c0492Hc.A0Y(i2);
        return new C0382Cn(descriptorLength, strTrim, dvbSubtitleInfos, Arrays.copyOfRange(c0492Hc.A00, iA06, i2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A8X(C0504Ho c0504Ho, BX bx, C0384Cp c0384Cp) {
    }
}
