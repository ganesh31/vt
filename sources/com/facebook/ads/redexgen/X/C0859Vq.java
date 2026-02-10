package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Vq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0859Vq implements InterfaceC0383Co {
    public static byte[] A02;
    public static String[] A03 = {"W3zpeZwD9Fi1kBaR", "uMdULlbYt84VxY86rM0TiEJbhaqKcXZ1", "Usin4k2UYlEJmIUoIPMyl4MixoDpG9ii", "hBZpg4XSGRsBFeFqV0aqL6EoVOREEldE", "UimonN4w5kzXtUMO8SJw69s6gFNeuD2Z", "uuKAqm4Yer5CcRyJ", "zRTcmdaM3Tn4RRVoPrSr5tVrwuK6PMWw", "taTU185R1PVUiY2ntZzDAqagtcVNoAEE"};
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C0380Ck A00(C0382Cn c0382Cn) {
        String strA01;
        int i;
        if (A03(32)) {
            return new C0380Ck(this.A01);
        }
        C0492Hc c0492Hc = new C0492Hc(c0382Cn.A03);
        List<Format> arrayList = this.A01;
        while (c0492Hc.A04() > 0) {
            int iA0E = c0492Hc.A0E();
            int iA06 = c0492Hc.A06() + c0492Hc.A0E();
            if (iA0E == 134) {
                arrayList = new ArrayList<>();
                int iA0E2 = c0492Hc.A0E() & 31;
                for (int i2 = 0; i2 < iA0E2; i2++) {
                    String strA0S = c0492Hc.A0S(3);
                    int iA0E3 = c0492Hc.A0E();
                    if ((iA0E3 & 128) != 0) {
                        strA01 = A01(19, 19, 101);
                        i = iA0E3 & 63;
                    } else {
                        strA01 = A01(0, 19, 66);
                        i = 1;
                    }
                    arrayList.add(Format.A08(null, strA01, null, -1, 0, strA0S, i, null));
                    c0492Hc.A0Z(2);
                }
            }
            c0492Hc.A0Y(iA06);
        }
        return new C0380Ck(arrayList);
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, Ev3Constants.Opcode.SELECT32, 18, 20, 16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32};
    }

    static {
        A02();
    }

    public C0859Vq() {
        this(0);
    }

    public C0859Vq(int i) {
        this(i, Collections.emptyList());
    }

    public C0859Vq(int i, List<Format> list) {
        this.A00 = i;
        if (!A03(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.A00(null, A01(0, 19, 66), 0, null));
        }
        this.A01 = list;
    }

    private boolean A03(int i) {
        return (this.A00 & i) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0383Co
    public final SparseArray<InterfaceC0385Cq> A4N() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0383Co
    public final InterfaceC0385Cq A4S(int i, C0382Cn c0382Cn) {
        if (i == 2) {
            return new C0852Vh(new Vn());
        }
        if (i == 3 || i == 4) {
            return new C0852Vh(new C0853Vi(c0382Cn.A01));
        }
        String[] strArr = A03;
        if (strArr[2].charAt(15) != strArr[6].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[5] = "TL6v0qMnHqmUaQQZ";
        strArr2[0] = "IE89AbLzdx0BMakH";
        if (i == 15) {
            if (A03(2)) {
                return null;
            }
            return new C0852Vh(new Vr(false, c0382Cn.A01));
        }
        if (i == 17) {
            boolean zA03 = A03(2);
            String[] strArr3 = A03;
            if (strArr3[2].charAt(15) != strArr3[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A03;
            strArr4[4] = "tl06ExzVOLl6J3Z38u8ReTh5ugUipxJi";
            strArr4[3] = "IvBaWal7DLbI52VVdF6IQtL5C2liERzj";
            if (zA03) {
                return null;
            }
            return new C0852Vh(new C0854Vj(c0382Cn.A01));
        }
        if (i == 21) {
            return new C0852Vh(new C0855Vk());
        }
        if (i == 27) {
            boolean zA032 = A03(4);
            String[] strArr5 = A03;
            if (strArr5[2].charAt(15) == strArr5[6].charAt(15)) {
                String[] strArr6 = A03;
                strArr6[4] = "sJk0cAFVF7ae3oKLvDzM4nnwAUecmkeL";
                strArr6[3] = "UpVExoenxBXELPfMIXM6arARQ5XbDmde";
                if (zA032) {
                    return null;
                }
            } else if (zA032) {
                return null;
            }
            return new C0852Vh(new Vm(A00(c0382Cn), A03(1), A03(8)));
        }
        if (i == 36) {
            return new C0852Vh(new C0856Vl(A00(c0382Cn)));
        }
        if (i != 89) {
            if (i != 138) {
                if (i != 129) {
                    if (i != 130) {
                        if (i == 134) {
                            boolean zA033 = A03(16);
                            String[] strArr7 = A03;
                            if (strArr7[4].charAt(2) != strArr7[3].charAt(2)) {
                                String[] strArr8 = A03;
                                strArr8[7] = "gZ9W35a8if0wBYwl14wyCBdNL5YYRzZs";
                                strArr8[1] = "c3HcoanD4hgKlYwrimr1mcCeCJ4aqmfb";
                                if (zA033) {
                                    return null;
                                }
                            } else if (zA033) {
                                return null;
                            }
                            return new C0849Ve(new C0848Vd());
                        }
                        if (i != 135) {
                            return null;
                        }
                    }
                }
                return new C0852Vh(new C0862Vu(c0382Cn.A01));
            }
            return new C0852Vh(new C0858Vp(c0382Cn.A01));
        }
        return new C0852Vh(new C0857Vo(c0382Cn.A02));
    }
}
