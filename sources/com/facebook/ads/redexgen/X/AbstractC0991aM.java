package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0991aM extends AbstractC00900f {
    public static String A03;
    public static String A04;
    public static String A05;
    public static byte[] A06;
    public static String[] A07 = {Component.CHIP_TYPE_ACTION, "OJ2IOsbUnCKybSqk53zM3JXcifahO", "e4RldewFXKwYCBzcZ5CwWZ5XjhlRHNiJ", "729G42gqUNiz5ZAUAxRhvFZ2YWMhTd0L", "J1Ql0tv9onNfDvsMKNTgjNyaDa6Pnzub", "9fBm", "mbPUpspz4Nj5AFGqwEe2w9x9WWs", "2uSYGuFAJgr"};
    public final boolean A00;

    @Nullable
    public final C00960m A01;
    public final boolean A02;

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 30);
            if (A07[3].charAt(0) != '7') {
                throw new RuntimeException();
            }
            A07[5] = "PWjD";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A06 = new byte[]{Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, 11, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, 11, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, 11, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ32, 24, 27, 25, 17, Ev3Constants.Opcode.AND16, 14, 19, 23, 31, Ev3Constants.Opcode.RL32, 39, 35, Ev3Constants.Opcode.MOVE16_8, 39, 29, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.INIT_BYTES, 39, 11, 17, 16, 7, 11, 9, 1, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16};
    }

    public abstract void A0D();

    static {
        A0B();
        A03 = A0A(64, 7, 72);
        A04 = A0A(85, 24, 50);
        A05 = A0A(109, 16, 34);
    }

    public AbstractC0991aM(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, @Nullable C00960m c00960m, boolean z) {
        this(c0896Xc, interfaceC0514Ia, str, c00960m, z, false);
    }

    public AbstractC0991aM(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, @Nullable C00960m c00960m, boolean z, boolean z2) {
        super(c0896Xc, interfaceC0514Ia, str);
        this.A01 = c00960m;
        this.A02 = z;
        this.A00 = z2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    public final void A0C() {
        C00960m c00960m = this.A01;
        if (c00960m != null) {
            c00960m.A07(super.A02);
        }
        A0D();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0E(java.util.Map<java.lang.String, java.lang.String> r8, @androidx.annotation.Nullable com.facebook.ads.redexgen.X.EnumC00890e r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AbstractC0991aM.A0E(java.util.Map, com.facebook.ads.redexgen.X.0e):void");
    }

    public final boolean A0F(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter(A0A(71, 14, 39));
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            String universalLink = A0A(12, 26, 59);
            Intent launchIntent = new Intent(universalLink, KT.A00(queryParameter));
            launchIntent.addFlags(Declaration.IS_DYNAMIC);
            if (Build.VERSION.SDK_INT >= 30) {
                launchIntent.addFlags(1024);
            }
            boolean redirectedToApp = KG.A0B(super.A00, launchIntent);
            return redirectedToApp;
        } catch (KE unused) {
            return false;
        }
    }
}
