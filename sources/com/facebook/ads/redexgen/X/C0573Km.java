package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0573Km implements InvocationHandler {
    public static byte[] A03;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C7N A01;
    public final /* synthetic */ LinkedBlockingQueue A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{16, 14, 23, 14, 27, 18, 12, 21, 19, Ev3Constants.Opcode.OR32, 1, 30, 26, 23, Ev3Constants.Opcode.OR32, -4, 15, 27, 19, 29, 27, Ev3Constants.Opcode.XOR32, 10, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 27, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.XOR8, 39, -4, Ev3Constants.Opcode.OR16, 30, 28, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 11, 30, 26, 29, Ev3Constants.Opcode.MOVE8_32};
    }

    public C0573Km(int i, LinkedBlockingQueue linkedBlockingQueue, C7N c7n) {
        this.A00 = i;
        this.A02 = linkedBlockingQueue;
        this.A01 = c7n;
    }

    @Override // java.lang.reflect.InvocationHandler
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            if (method.getName().equals(A00(34, 16, 122)) && objArr.length == 1 && (objArr[0] instanceof List)) {
                for (Object c : (List) objArr[0]) {
                    String str = (String) c.getClass().getMethod(A00(7, 12, 111), new Class[0]).invoke(c, new Object[0]);
                    int iIntValue = ((Integer) c.getClass().getMethod(A00(19, 7, 119), new Class[0]).invoke(c, new Object[0])).intValue();
                    if (str == null && iIntValue == this.A00) {
                        byte[] value = (byte[]) c.getClass().getMethod(A00(26, 8, 15), new Class[0]).invoke(c, new Object[0]);
                        this.A02.put(value);
                        return null;
                    }
                }
                this.A02.put(null);
            }
        } catch (Throwable t) {
            this.A01.A07().A9C(A00(0, 7, 106), C02717s.A1G, new C02727t(t));
        }
        return null;
    }
}
