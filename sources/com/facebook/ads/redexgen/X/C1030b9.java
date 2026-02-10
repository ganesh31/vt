package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.b9, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1030b9<ModelType, StateType> {
    public static byte[] A06;
    public static String[] A07 = {"K3IBH5IY5D9A1s0otTNJJ1EDvo1qLs", "HR7iyfZ1MOS5huP42RSdRpCkeBunQMOf", "", "bEqFTGguyIKgMYqaAFudqvCpFKGvMgpm", "3wGEEC73gwsSkVWXWqLxZk", "wIAJ3aMEmj6qTKsV0aDgjtipvoJzkW0C", "SCvpsyQDnQo4JnEbtI83SB", "GSqpB1BwT3x"};
    public static final C1030b9 A08;
    public boolean A00;
    public final C1030b9 A01;
    public final ModelType A02;
    public final StateType A03;
    public final String A04;
    public final List<InterfaceC1033bC<ModelType, StateType>> A05;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16};
    }

    static {
        A02();
        A08 = new C1030b9(null, null, A01(0, 5, 123), Collections.emptyList(), A08);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bA != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1030b9(C1031bA<ModelType, StateType> c1031bA) {
        List listEmptyList;
        Object obj = c1031bA.A02;
        Object obj2 = c1031bA.A03;
        String str = c1031bA.A04;
        if (c1031bA.A01 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = c1031bA.A01;
        }
        this(obj, obj2, str, listEmptyList, c1031bA.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public C1030b9(ModelType model, StateType state, String str, List<InterfaceC1033bC<ModelType, StateType>> list, C1030b9 c1030b9) {
        this.A02 = model;
        this.A03 = state;
        this.A04 = str;
        this.A01 = c1030b9;
        this.A00 = false;
        this.A05 = list;
    }

    public static <ModelType, StateType> C1031bA<ModelType, StateType> A00(ModelType model, StateType state, String str) {
        return new C1031bA<>(model, state, str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bC != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final void A03(InterfaceC1019ay interfaceC1019ay) {
        Iterator<InterfaceC1033bC<ModelType, StateType>> it = this.A05.iterator();
        while (it.hasNext()) {
            it.next().A5L(this, interfaceC1019ay);
        }
        EnumC1020az enumC1020azA81 = interfaceC1019ay.A81(this);
        String[] strArr = A07;
        if (strArr[1].charAt(23) == strArr[3].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "xMDdEaQw2xH";
        strArr2[2] = "";
        if (enumC1020azA81 == EnumC1020az.A02) {
            this.A00 = true;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public final boolean A04() {
        return this.A00;
    }
}
