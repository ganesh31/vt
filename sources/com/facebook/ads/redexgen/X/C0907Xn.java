package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Xn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0907Xn implements InterfaceC02275q {
    public static byte[] A03;
    public static String[] A04 = {"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
    public final InterfaceC0721Qf A01;
    public Set<InterfaceC02305t> A00 = new HashSet();
    public final List<InterfaceC02295s> A02 = new ArrayList();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, 11, Ev3Constants.Opcode.COM_WRITEDATA, -72, -67, 11, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public synchronized void A03() {
        if (!this.A01.A8r()) {
            BuildConfigApi.isDebug();
            return;
        }
        Set<InterfaceC02305t> setA01 = A01(this.A01.A6P());
        if (!this.A00.equals(setA01) && setA01 != null) {
            this.A00 = setA01;
            Iterator<InterfaceC02295s> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A3T();
            }
        }
        if (BuildConfigApi.isDebug()) {
            for (InterfaceC02305t interfaceC02305t : this.A00) {
                String.format(Locale.US, A00(0, 8, 45), interfaceC02305t.A7v(), interfaceC02305t.getUrl());
            }
        }
    }

    static {
        A02();
    }

    public C0907Xn(InterfaceC0466Ga interfaceC0466Ga) {
        this.A01 = interfaceC0466Ga.A4R(EnumC0722Qg.A0B);
        this.A01.A3G(new C0908Xo(this));
        A03();
    }

    @Nullable
    public static Set<InterfaceC02305t> A01(JSONObject jSONObject) {
        C0906Xm c0906XmA00;
        HashSet hashSet = new HashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(8, 6, 93));
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null || (c0906XmA00 = C0906Xm.A00(jSONObjectOptJSONObject)) == null) {
                return null;
            }
            hashSet.add(c0906XmA00);
            if (A04[1].length() == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
            strArr[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        }
        return hashSet;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02275q
    public final void A3E(InterfaceC02295s interfaceC02295s) {
        this.A02.add(interfaceC02295s);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02275q
    public final synchronized Set<InterfaceC02305t> A5l() {
        return new HashSet(this.A00);
    }
}
