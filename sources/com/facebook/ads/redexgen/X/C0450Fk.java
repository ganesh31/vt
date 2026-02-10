package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.Fk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0450Fk {
    public static byte[] A07;
    public static String[] A08 = {"qcU5l5rVDanZ0IBZnB67EILhI18GgdFe", "32XpuNghlFeF4zyqPL948gmCUNCGk", "bftD5DkqR73p2Uf2yBhEF5T9UOvyv9s", Component.CHIP_TYPE_CHOICE, "qryxRa4yOsFNWhLtu25s3YxhDLRy", "", "tLr9RBWs5E21", "UeFN6nMF8sjHvHxScJIKm37Ehl9oCVg2"};
    public static final byte[] A09;
    public static final byte[] A0A;
    public static final byte[] A0B;
    public Bitmap A00;
    public final Canvas A01;
    public final Paint A02 = new Paint();
    public final Paint A03;
    public final C0442Fc A04;
    public final C0443Fd A05;
    public final C0449Fj A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0442Fc A04(C0491Hb c0491Hb, int i) {
        int iA04;
        int iA042;
        int iA043;
        int iA044;
        int i2 = 8;
        int iA045 = c0491Hb.A04(8);
        c0491Hb.A08(8);
        int i3 = i - 2;
        int[] iArrA0F = A0F();
        int[] iArrA0G = A0G();
        int[] iArrA0H = A0H();
        while (i3 > 0) {
            int iA046 = c0491Hb.A04(i2);
            int iA047 = c0491Hb.A04(i2);
            int i4 = i3 - 2;
            int[] iArr = (iA047 & 128) != 0 ? iArrA0F : (iA047 & 64) != 0 ? iArrA0G : iArrA0H;
            if ((iA047 & 1) != 0) {
                iA04 = c0491Hb.A04(i2);
                iA042 = c0491Hb.A04(i2);
                iA043 = c0491Hb.A04(i2);
                iA044 = c0491Hb.A04(i2);
                i3 = i4 - 4;
            } else {
                iA04 = c0491Hb.A04(6) << 2;
                iA042 = c0491Hb.A04(4) << 4;
                iA043 = c0491Hb.A04(4) << 4;
                iA044 = c0491Hb.A04(2) << 6;
                i3 = i4 - 2;
            }
            if (iA04 == 0) {
                iA042 = 0;
                iA043 = 0;
                iA044 = 255;
            }
            iArr[iA046] = A00((byte) (255 - (iA044 & 255)), C0508Hs.A06((int) (iA04 + ((iA042 - 128) * 1.402d)), 0, 255), C0508Hs.A06((int) ((iA04 - ((iA043 - 128) * 0.34414d)) - ((iA042 - 128) * 0.71414d)), 0, 255), C0508Hs.A06((int) (iA04 + ((iA043 - 128) * 1.772d)), 0, 255));
            i2 = 8;
        }
        return new C0442Fc(iA045, iArrA0F, iArrA0G, iArrA0H);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0443Fd A05(C0491Hb c0491Hb) {
        int iA04;
        int iA042;
        int iA043;
        int iA044;
        c0491Hb.A08(4);
        boolean zA0F = c0491Hb.A0F();
        c0491Hb.A08(3);
        int iA045 = c0491Hb.A04(16);
        int iA046 = c0491Hb.A04(16);
        if (zA0F) {
            iA04 = c0491Hb.A04(16);
            iA043 = c0491Hb.A04(16);
            iA042 = c0491Hb.A04(16);
            iA044 = c0491Hb.A04(16);
        } else {
            iA04 = 0;
            iA042 = 0;
            iA043 = iA045;
            iA044 = iA046;
        }
        return new C0443Fd(iA045, iA046, iA04, iA043, iA042, iA044);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 27 out of bounds for length 27
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0447Fh A08(C0491Hb c0491Hb, int i) {
        int i2 = 8;
        int iA04 = c0491Hb.A04(8);
        c0491Hb.A08(4);
        boolean zA0F = c0491Hb.A0F();
        c0491Hb.A08(3);
        int iA042 = c0491Hb.A04(16);
        int iA043 = c0491Hb.A04(16);
        int iA044 = c0491Hb.A04(3);
        int iA045 = c0491Hb.A04(3);
        c0491Hb.A08(2);
        int iA046 = c0491Hb.A04(8);
        int iA047 = c0491Hb.A04(8);
        int iA048 = c0491Hb.A04(4);
        int iA049 = c0491Hb.A04(2);
        c0491Hb.A08(2);
        int i3 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int iA0410 = c0491Hb.A04(16);
            int iA0411 = c0491Hb.A04(2);
            int iA0412 = c0491Hb.A04(2);
            int iA0413 = c0491Hb.A04(12);
            c0491Hb.A08(4);
            int iA0414 = c0491Hb.A04(12);
            i3 -= 6;
            int iA0415 = 0;
            int iA0416 = 0;
            if (iA0411 == 1 || iA0411 == 2) {
                iA0415 = c0491Hb.A04(i2);
                iA0416 = c0491Hb.A04(i2);
                i3 -= 2;
            }
            sparseArray.put(iA0410, new C0448Fi(iA0411, iA0412, iA0413, iA0414, iA0415, iA0416));
            i2 = 8;
        }
        return new C0447Fh(iA04, zA0F, iA042, iA043, iA044, iA045, iA046, iA047, iA048, iA049, sparseArray);
    }

    public static String A09(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{18, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 28 out of bounds for length 28
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final List<FQ> A0I(byte[] bArr, int i) {
        C0491Hb c0491Hb = new C0491Hb(bArr, i);
        while (c0491Hb.A01() >= 48 && c0491Hb.A04(8) == 15) {
            A0C(c0491Hb, this.A06);
        }
        if (this.A06.A01 == null) {
            return Collections.emptyList();
        }
        C0443Fd c0443Fd = this.A06.A00 != null ? this.A06.A00 : this.A05;
        if (this.A00 == null || c0443Fd.A05 + 1 != this.A00.getWidth() || c0443Fd.A00 + 1 != this.A00.getHeight()) {
            this.A00 = Bitmap.createBitmap(c0443Fd.A05 + 1, c0443Fd.A00 + 1, Bitmap.Config.ARGB_8888);
            this.A01.setBitmap(this.A00);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C0446Fg> sparseArray = this.A06.A01.A03;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            C0446Fg c0446FgValueAt = sparseArray.valueAt(i2);
            C0447Fh c0447Fh = this.A06.A08.get(sparseArray.keyAt(i2));
            int i3 = c0446FgValueAt.A00 + c0443Fd.A02;
            int i4 = c0446FgValueAt.A01 + c0443Fd.A04;
            this.A01.clipRect(i3, i4, Math.min(c0447Fh.A08 + i3, c0443Fd.A01), Math.min(c0447Fh.A02 + i4, c0443Fd.A03), Region.Op.REPLACE);
            C0442Fc c0442Fc = this.A06.A06.get(c0447Fh.A00);
            if (c0442Fc == null && (c0442Fc = this.A06.A04.get(c0447Fh.A00)) == null) {
                c0442Fc = this.A04;
            }
            SparseArray<C0448Fi> sparseArray2 = c0447Fh.A09;
            for (int i5 = 0; i5 < sparseArray2.size(); i5++) {
                int iKeyAt = sparseArray2.keyAt(i5);
                C0448Fi c0448FiValueAt = sparseArray2.valueAt(i5);
                C0444Fe c0444Fe = this.A06.A07.get(iKeyAt);
                String[] strArr = A08;
                if (strArr[0].charAt(24) == strArr[7].charAt(24)) {
                    throw new RuntimeException();
                }
                A08[1] = "0wDldquZfVkccfOmGfzJ1HL0d6oT0";
                if (c0444Fe == null) {
                    c0444Fe = this.A06.A05.get(iKeyAt);
                }
                if (c0444Fe != null) {
                    A0B(c0444Fe, c0442Fc, c0447Fh.A01, i3 + c0448FiValueAt.A02, i4 + c0448FiValueAt.A05, c0444Fe.A01 ? null : this.A02, this.A01);
                }
            }
            if (c0447Fh.A0A) {
                this.A03.setColor(c0447Fh.A01 == 3 ? c0442Fc.A03[c0447Fh.A07] : c0447Fh.A01 == 2 ? c0442Fc.A02[c0447Fh.A06] : c0442Fc.A01[c0447Fh.A05]);
                this.A01.drawRect(i3, i4, c0447Fh.A08 + i3, c0447Fh.A02 + i4, this.A03);
            }
            arrayList.add(new FQ(Bitmap.createBitmap(this.A00, i3, i4, c0447Fh.A08, c0447Fh.A02), i3 / c0443Fd.A05, 0, i4 / c0443Fd.A00, 0, c0447Fh.A08 / c0443Fd.A05, c0447Fh.A02 / c0443Fd.A00));
            this.A01.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    static {
        A0A();
        A09 = new byte[]{0, 7, 8, 15};
        A0A = new byte[]{0, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.BP0, -1};
        A0B = new byte[]{0, 17, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.BP0, -103, Ev3Constants.Opcode.OUTPUT_READY, -69, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_CLOSE, -18, -1};
    }

    public C0450Fk(int i, int i2) {
        this.A02.setStyle(Paint.Style.FILL_AND_STROKE);
        this.A02.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.A02.setPathEffect(null);
        this.A03 = new Paint();
        this.A03.setStyle(Paint.Style.FILL);
        this.A03.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.A03.setPathEffect(null);
        this.A01 = new Canvas();
        this.A05 = new C0443Fd(719, 575, 0, 719, 0, 575);
        this.A04 = new C0442Fc(0, A0F(), A0G(), A0H());
        this.A06 = new C0449Fj(i, i2);
    }

    public static int A00(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static int A01(C0491Hb c0491Hb, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        int i3 = i;
        boolean z = false;
        do {
            int clutIndex = 0;
            int iA04 = c0491Hb.A04(2);
            if (iA04 != 0) {
                clutIndex = 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "cKDkKJCaTP5Z";
            } else if (c0491Hb.A0F()) {
                clutIndex = c0491Hb.A04(3) + 3;
                iA04 = c0491Hb.A04(2);
                if (A08[1].length() == 29) {
                    A08[1] = "Xe5wyvwrL1rxQiCfD8ENREY9AaRUH";
                }
            } else if (c0491Hb.A0F()) {
                clutIndex = 1;
                iA04 = 0;
            } else {
                int iA042 = c0491Hb.A04(2);
                if (iA042 == 0) {
                    z = true;
                    iA04 = 0;
                } else if (iA042 != 1) {
                    if (iA042 == 2) {
                        clutIndex = c0491Hb.A04(4) + 12;
                        iA04 = c0491Hb.A04(2);
                    } else if (iA042 != 3) {
                        iA04 = 0;
                    } else {
                        clutIndex = c0491Hb.A04(8) + 29;
                        iA04 = c0491Hb.A04(2);
                    }
                } else {
                    clutIndex = 2;
                    iA04 = 0;
                }
            }
            if (clutIndex != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                canvas.drawRect(i3, i2, i3 + clutIndex, i2 + 1, paint);
            }
            i3 += clutIndex;
        } while (!z);
        return i3;
    }

    public static int A02(C0491Hb c0491Hb, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        int i3 = i;
        boolean z = false;
        do {
            int peek = 0;
            int iA04 = c0491Hb.A04(4);
            if (iA04 != 0) {
                peek = 1;
            } else if (!c0491Hb.A0F()) {
                int iA042 = c0491Hb.A04(3);
                if (iA042 != 0) {
                    peek = iA042 + 2;
                    iA04 = 0;
                } else {
                    z = true;
                    iA04 = 0;
                }
            } else if (!c0491Hb.A0F()) {
                peek = c0491Hb.A04(2) + 4;
                iA04 = c0491Hb.A04(4);
            } else {
                int iA043 = c0491Hb.A04(2);
                if (iA043 == 0) {
                    peek = 1;
                    iA04 = 0;
                } else if (iA043 == 1) {
                    peek = 2;
                    iA04 = 0;
                } else if (iA043 == 2) {
                    peek = c0491Hb.A04(4) + 9;
                    iA04 = c0491Hb.A04(4);
                } else if (iA043 != 3) {
                    iA04 = 0;
                } else {
                    peek = c0491Hb.A04(8) + 25;
                    iA04 = c0491Hb.A04(4);
                }
            }
            if (peek != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                float f = i3;
                float f2 = i2;
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "PxagUxU0Gd3Wd2jZQY5J7se2mW8fT";
                canvas.drawRect(f, f2, i3 + peek, i2 + 1, paint);
            }
            i3 += peek;
        } while (!z);
        return i3;
    }

    public static int A03(C0491Hb c0491Hb, int[] iArr, @Nullable byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        int clutIndex;
        int i3 = i;
        boolean z = false;
        do {
            int iA04 = c0491Hb.A04(8);
            if (iA04 != 0) {
                clutIndex = 1;
            } else if (!c0491Hb.A0F()) {
                clutIndex = c0491Hb.A04(7);
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "SuejjuLnG0h9t9VMaryqiTg33Oi2Z";
                if (clutIndex != 0) {
                    iA04 = 0;
                } else {
                    z = true;
                    clutIndex = 0;
                    iA04 = 0;
                }
            } else {
                clutIndex = c0491Hb.A04(7);
                iA04 = c0491Hb.A04(8);
            }
            if (clutIndex != 0 && paint != null) {
                if (bArr != null) {
                    iA04 = bArr[iA04];
                }
                paint.setColor(iArr[iA04]);
                canvas.drawRect(i3, i2, i3 + clutIndex, i2 + 1, paint);
            }
            i3 += clutIndex;
        } while (!z);
        return i3;
    }

    public static C0444Fe A06(C0491Hb c0491Hb) {
        int iA04 = c0491Hb.A04(16);
        c0491Hb.A08(4);
        int objectId = c0491Hb.A04(2);
        boolean zA0F = c0491Hb.A0F();
        c0491Hb.A08(1);
        byte[] bArr = null;
        byte[] bArr2 = null;
        if (objectId == 1) {
            int numberOfCodes = c0491Hb.A04(8);
            c0491Hb.A08(numberOfCodes * 16);
        } else if (objectId == 0) {
            int objectCodingMethod = c0491Hb.A04(16);
            int objectId2 = c0491Hb.A04(16);
            if (objectCodingMethod > 0) {
                bArr = new byte[objectCodingMethod];
                c0491Hb.A0E(bArr, 0, objectCodingMethod);
            }
            if (objectId2 > 0) {
                bArr2 = new byte[objectId2];
                c0491Hb.A0E(bArr2, 0, objectId2);
            } else {
                bArr2 = bArr;
            }
        }
        return new C0444Fe(iA04, zA0F, bArr, bArr2);
    }

    public static C0445Ff A07(C0491Hb c0491Hb, int i) {
        int iA04 = c0491Hb.A04(8);
        int iA042 = c0491Hb.A04(4);
        int iA043 = c0491Hb.A04(2);
        c0491Hb.A08(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int remainingLength = c0491Hb.A04(8);
            c0491Hb.A08(8);
            int version = c0491Hb.A04(16);
            int timeoutSecs = c0491Hb.A04(16);
            i2 -= 6;
            sparseArray.put(remainingLength, new C0446Fg(version, timeoutSecs));
        }
        return new C0445Ff(iA04, iA042, iA043, sparseArray);
    }

    public static void A0B(C0444Fe c0444Fe, C0442Fc c0442Fc, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = c0442Fc.A03;
        } else {
            if (A08[2].length() == 20) {
                throw new RuntimeException();
            }
            A08[1] = "74G7JuTvJBV0INH1XI3DUfK6d2EWZ";
            if (i == 2) {
                iArr = c0442Fc.A02;
            } else {
                iArr = c0442Fc.A01;
            }
        }
        A0D(c0444Fe.A03, iArr, i, i2, i3, paint, canvas);
        A0D(c0444Fe.A02, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0C(com.facebook.ads.redexgen.X.C0491Hb r6, com.facebook.ads.redexgen.X.C0449Fj r7) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0450Fk.A0C(com.facebook.ads.redexgen.X.Hb, com.facebook.ads.redexgen.X.Fj):void");
    }

    public static void A0D(byte[] bArr, int[] iArr, int line, int dataType, int i, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i2 = i;
        C0491Hb c0491Hb = new C0491Hb(bArr);
        byte[] clutMapTable2To4 = null;
        byte[] bArrA0E = null;
        int iA03 = dataType;
        while (c0491Hb.A01() != 0) {
            int iA04 = c0491Hb.A04(8);
            if (iA04 != 240) {
                switch (iA04) {
                    case 16:
                        if (line == 3) {
                            bArr3 = bArrA0E == null ? A0A : bArrA0E;
                        } else if (line == 2) {
                            bArr3 = clutMapTable2To4 == null ? A09 : clutMapTable2To4;
                        } else {
                            bArr3 = null;
                        }
                        if (A08[1].length() == 29) {
                            A08[1] = "xwfPuAvCy0meNXm9qprXKFgJpDmZE";
                            iA03 = A01(c0491Hb, iArr, bArr3, iA03, i2, paint, canvas);
                            c0491Hb.A05();
                            break;
                        } else {
                            throw new RuntimeException();
                        }
                    case 17:
                        if (line == 3) {
                            bArr2 = 0 == 0 ? A0B : null;
                        } else {
                            bArr2 = null;
                        }
                        iA03 = A02(c0491Hb, iArr, bArr2, iA03, i2, paint, canvas);
                        c0491Hb.A05();
                        break;
                    case 18:
                        iA03 = A03(c0491Hb, iArr, null, iA03, i2, paint, canvas);
                        break;
                    default:
                        switch (iA04) {
                            case 32:
                                clutMapTable2To4 = A0E(4, 4, c0491Hb);
                                break;
                            case 33:
                                bArrA0E = A0E(4, 8, c0491Hb);
                                break;
                            case 34:
                                bArrA0E = A0E(16, 8, c0491Hb);
                                break;
                        }
                }
            } else {
                iA03 = dataType;
                String[] strArr = A08;
                if (strArr[0].charAt(24) != strArr[7].charAt(24)) {
                    String[] strArr2 = A08;
                    strArr2[3] = "Q";
                    strArr2[4] = "dDxqS2bkmSWw219FL9FrVELNlGxj";
                    i2 += 2;
                } else {
                    i2 += 2;
                }
            }
        }
    }

    public static byte[] A0E(int i, int i2, C0491Hb c0491Hb) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) c0491Hb.A04(i2);
        }
        return bArr;
    }

    public static int[] A0F() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] A0G() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < iArr.length; i++) {
            if (i < 8) {
                int i2 = i & 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "OBOqbcJ5TVgi";
                int i3 = i2 != 0 ? 255 : 0;
                iArr[i] = A00(255, i3, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i4 = i & 1;
                int i5 = WorkQueueKt.MASK;
                int i6 = i4 != 0 ? WorkQueueKt.MASK : 0;
                int i7 = (i & 2) != 0 ? WorkQueueKt.MASK : 0;
                if ((i & 4) == 0) {
                    i5 = 0;
                }
                iArr[i] = A00(255, i6, i7, i5);
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] A0H() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0450Fk.A0H():int[]");
    }

    public final void A0J() {
        this.A06.A00();
    }
}
