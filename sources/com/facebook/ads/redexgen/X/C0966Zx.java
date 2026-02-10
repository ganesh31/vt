package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Zx, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0966Zx extends AbstractC00990p {
    public static byte[] A0E;
    public static String[] A0F = {"AssHqLhhTyxVt8qn53NKh99glOkg76Zu", "x1ztYNG5B8Yh1fFD9IH28HNLftAJV3DA", "znnjTlsCkULP275jnLAB9UeCHu0mwbQ7", "ZnygQwUKP9vcdRc0ZykdXWpZHZyK4mhg", "TpC7jOiqrQiocH3FafzZC3NFqv5kOY4I", "3gx5dg94KuTf2YQxiOsayTUTecU9lJlq", "0JsvRjae8Zudzo37ubyWjxcMew8uJTBn", "UifaSDkpcUGfPYHJ0LY2wgaMbKOuGMMh"};
    public View A00;

    @Nullable
    public View A01;
    public EnumC01090z A02;
    public AnonymousClass10 A03;
    public J1 A04;

    @Nullable
    public String A05;
    public List<View> A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C0976a7 A0D;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0E = new byte[]{-57, -16, -20, -21, -99, -30, -11, -32, -30, -19, -15, -26, -20, -21, -30, -11, -12, -12, -17, -18, -27, -18, -29, -11, -11, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_REMOVE, -23, -27, -29, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -33, -27, -28, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -28, -27, -21, -29, -30, -25, -33, -12, -25, -29, -11, -97, -110, -98, -103, Ev3Constants.Opcode.OUTPUT_READY, -99, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_SET, -57, Ev3Constants.Opcode.MAILBOX_OPEN, -57, Ev3Constants.Opcode.MAILBOX_OPEN, -23, Ev3Constants.Opcode.MAILBOX_CLOSE, -14, -28, -15, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_REMOVE, -31, -26, -31, -18, -19, -20, -11, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -99, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -10, -4, -15, -18, -15, -24, -26, -24, -19, -96, Ev3Constants.Opcode.OUTPUT_RESET, -107, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.COM_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -104, -107, Ev3Constants.Opcode.TIMER_READ_US, -99, -107, -108, -103, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, -2, -17, 2, -2, Ev3Constants.Opcode.RANDOM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP2, 127, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, -34, Ev3Constants.Opcode.COM_TEST, -103, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP0, -102, Ev3Constants.Opcode.RANDOM, -127, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.TIMER_READ_US, 127, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -96, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT16, -100, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT16, -100, -75, -2, -5, -67, Ev3Constants.Opcode.OUTPUT_READ, -25, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, -4, -67, Ev3Constants.Opcode.OUTPUT_READ, -25, 0};
    }

    static {
        A05();
    }

    public C0966Zx(C0896Xc c0896Xc, AbstractC01000q abstractC01000q, QA qa, C0976a7 c0976a7) {
        super(c0896Xc, abstractC01000q, qa);
        this.A02 = EnumC01090z.A03;
        this.A03 = null;
        this.A0D = c0976a7;
    }

    private String A02(View view) {
        try {
            JSONObject json = A04(view);
            return json.toString();
        } catch (JSONException unused) {
            return A01(0, 14, 110);
        }
    }

    private String A03(View view) {
        int width = view.getWidth();
        String strA01 = A01(0, 0, 124);
        if (width <= 0 || view.getHeight() <= 0) {
            return strA01;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setDensity(view.getResources().getDisplayMetrics().densityDpi);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, this.A0D.A0A(), byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (Exception unused) {
            return strA01;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject A04(android.view.View r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0966Zx.A04(android.view.View):org.json.JSONObject");
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00990p
    public final void A06(Map<String, String> map) {
        if (this.A0D == null) {
            return;
        }
        J1 j1 = this.A04;
        if (j1 != null) {
            map.put(A01(97, 3, 121), String.valueOf(j1.A04()));
        }
        if (this.A07) {
            map.put(A01(83, 3, 95), Boolean.TRUE.toString());
        }
        if (this.A0B) {
            map.put(A01(89, 3, 112), Boolean.TRUE.toString());
        }
        if (this.A08) {
            map.put(A01(92, 5, 45), Boolean.TRUE.toString());
        }
        if (this.A00 != null && this.A0D.A0V()) {
            map.put(A01(151, 4, 20), A02(this.A00));
        }
        if (this.A00 != null && this.A0D.A0W()) {
            map.put(A01(124, 8, 88), A03(this.A00));
        }
        if (this.A0A) {
            map.put(A01(86, 3, 105), Boolean.TRUE.toString());
        }
        EnumC01090z enumC01090z = this.A02;
        if (enumC01090z != null) {
            map.put(A01(106, 14, 33), enumC01090z.toString());
        }
        if (this.A09) {
            map.put(A01(140, 4, 80), Boolean.TRUE.toString());
        }
        View view = this.A01;
        if (A0F[0].charAt(27) == 'G') {
            throw new RuntimeException();
        }
        A0F[0] = "P6MGDEoKncCrYirOOQ1jmq4l0Ss52l96";
        if (view != null) {
            map.put(A01(69, 4, 45), String.valueOf((int) (view.getWidth() / Kk.A02)));
            map.put(A01(65, 4, 34), String.valueOf((int) (this.A01.getHeight() / Kk.A02)));
        }
        AnonymousClass10 anonymousClass10 = this.A03;
        if (anonymousClass10 != null) {
            map.put(A01(73, 5, 87), anonymousClass10.toString());
        }
        String str = this.A05;
        if (str != null) {
            map.put(A01(34, 11, 98), str);
        }
        if (this.A0C) {
            map.put(A01(78, 5, 108), Boolean.TRUE.toString());
        }
        this.A0D.A0O(map);
    }

    public final void A07(@Nullable View view) {
        this.A01 = view;
    }

    public final void A08(View view) {
        this.A00 = view;
    }

    public final void A09(EnumC01090z enumC01090z) {
        this.A02 = enumC01090z;
    }

    public final void A0A(AnonymousClass10 anonymousClass10) {
        this.A03 = anonymousClass10;
    }

    public final void A0B(J1 j1) {
        this.A04 = j1;
    }

    public final void A0C(@Nullable String str) {
        this.A05 = str;
    }

    public final void A0D(List<View> clickableViews) {
        this.A06 = clickableViews;
    }

    public final void A0E(boolean z) {
        this.A07 = z;
    }

    public final void A0F(boolean z) {
        this.A08 = z;
    }

    public final void A0G(boolean z) {
        this.A09 = z;
    }

    public final void A0H(boolean z) {
        this.A0A = z;
    }

    public final void A0I(boolean z) {
        this.A0B = z;
    }

    public final void A0J(boolean z) {
        this.A0C = z;
    }
}
