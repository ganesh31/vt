package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;

@TargetApi(14)
/* loaded from: assets/audience_network.dex */
public final class JG extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC0707Pr, Q5, InterfaceC0709Pt {
    public static byte[] A0N;
    public static String[] A0O = {"5i34yksohRV8hSvEB2dTOBGqhO", "V2RNkeamXobpzSRVkM4sjlG", "1HR", "8SLqGCa2wxiVkGjIaPVK9LXerY", "SSmTkZgpl4jZsKBndOsNgmbhAq5FKejN", "hgMiihLf1lx1lIiVFZ8jC", "euSTtDnbG06q2RqThlQcyR1Es6oMHQDw", "iHXqYQoKvaPWKvo"};
    public static final String A0P;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;

    @Nullable
    public Surface A07;
    public View A08;

    @Nullable
    public MediaController A09;
    public C0896Xc A0A;
    public PK A0B;

    @Nullable
    public C0710Pu A0C;
    public Q7 A0D;
    public Q7 A0E;

    @Nullable
    public Q8 A0F;

    @Nullable
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0N = new byte[]{Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, 43, 127, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.INFO, 43, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, 43, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 43, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.NOTE_TO_FREQ, 43, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, 43, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 43, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT32, 127, 43, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.AND16, 43, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT8, 43, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, 43, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, 30, 19, 18, 24, Ev3Constants.Opcode.CP_LTEQF, 4, 3, 22, 3, 18, Ev3Constants.Opcode.CP_LTEQF, 20, 31, 22, 25, 16, 18, 19, Ev3Constants.Opcode.CP_LTEQF, 3, 24, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF};
        String[] strArr = A0O;
        if (strArr[4].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "4Rjqxy3w03hT2rk3wOaPN94qCv";
        strArr2[0] = "J56YrdEaTg6GnpCj3tljjm9xxp";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (IK.A1R(this.A0A) && this.A0D != Q7.A08) {
            long currentPosition = getCurrentPosition();
            long currentPosition2 = getCurrentPosition();
            long jCurrentTimeMillis = System.currentTimeMillis();
            float volume = getVolume();
            Q8 q8 = this.A0F;
            if (q8 != null) {
                q8.AB3(currentPosition, currentPosition2, jCurrentTimeMillis, volume);
            }
        }
    }

    static {
        A07();
        A0P = JG.class.getSimpleName();
    }

    public JG(C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c0896Xc;
    }

    public JG(C0896Xc c0896Xc, AttributeSet attributeSet) {
        super(c0896Xc, attributeSet);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c0896Xc;
    }

    public JG(C0896Xc c0896Xc, AttributeSet attributeSet, int i) {
        super(c0896Xc, attributeSet, i);
        this.A0D = Q7.A04;
        this.A0E = Q7.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = PK.A03;
        this.A0K = false;
        this.A0A = c0896Xc;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A04() {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.Xc r1 = r5.A0A
            com.facebook.ads.redexgen.X.Pu r0 = new com.facebook.ads.redexgen.X.Pu
            r0.<init>(r1)
            r5.A0C = r0
            com.facebook.ads.redexgen.X.Pu r0 = r5.A0C
            r0.A0H(r5)
            com.facebook.ads.redexgen.X.Pu r0 = r5.A0C
            r0.A0G(r5)
            com.facebook.ads.redexgen.X.Pu r0 = r5.A0C
            r3 = 0
            r0.A0I(r3)
            boolean r0 = r5.A0J
            if (r0 == 0) goto L69
            boolean r0 = r5.A0I
            if (r0 != 0) goto L69
            com.facebook.ads.redexgen.X.Xc r0 = r5.A0A
            android.app.Activity r4 = r0.A0D()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.JG.A0O
            r0 = 5
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 21
            if (r1 == r0) goto L3a
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L3a:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.JG.A0O
            java.lang.String r1 = "kOzpobq3cn2ENPvO1dz11rE9gYrdsM2t"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "XeC6T5eSgweGxN3AGx0qK1AhpVQau6BW"
            r0 = 6
            r2[r0] = r1
            if (r4 == 0) goto Lc0
            android.widget.MediaController r0 = new android.widget.MediaController
            r0.<init>(r4)
            r5.A09 = r0
            android.widget.MediaController r1 = r5.A09
            android.view.View r0 = r5.A08
            if (r0 != 0) goto L56
            r0 = r5
        L56:
            r1.setAnchorView(r0)
            android.widget.MediaController r1 = r5.A09
            com.facebook.ads.redexgen.X.Pz r0 = new com.facebook.ads.redexgen.X.Pz
            r0.<init>(r5)
            r1.setMediaPlayer(r0)
            android.widget.MediaController r1 = r5.A09
            r0 = 1
            r1.setEnabled(r0)
        L69:
            java.lang.String r4 = r5.A0G
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.JG.A0O
            r0 = 4
            r1 = r2[r0]
            r0 = 6
            r2 = r2[r0]
            r0 = 4
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto Lb1
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.JG.A0O
            java.lang.String r1 = "7OzxCvlMe7OewOex"
            r0 = 1
            r2[r0] = r1
            if (r4 == 0) goto L91
        L87:
            int r0 = r4.length()
            if (r0 == 0) goto L91
            boolean r0 = r5.A0K
            if (r0 == 0) goto L9e
        L91:
            com.facebook.ads.redexgen.X.Pu r2 = r5.A0C
            com.facebook.ads.redexgen.X.Xc r0 = r5.A0A
            com.facebook.ads.redexgen.X.Xb r1 = r0.A01()
            android.net.Uri r0 = r5.A06
            r2.A0F(r1, r0)
        L9e:
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A08
            r5.setVideoState(r0)
            boolean r0 = r5.isAvailable()
            if (r0 == 0) goto Lb0
            android.graphics.SurfaceTexture r0 = r5.getSurfaceTexture()
            r5.onSurfaceTextureAvailable(r0, r3, r3)
        Lb0:
            return
        Lb1:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.JG.A0O
            java.lang.String r1 = "NXAVCVHzJxAz58YH1UEgH4PHy83Kp8aQ"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "f1ODdwAOeVqSGvJpvEMDUKedn4FgojKu"
            r0 = 6
            r2[r0] = r1
            if (r4 == 0) goto L91
            goto L87
        Lc0:
            r0 = 0
            r5.A09 = r0
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.JG.A04():void");
    }

    private void A05() {
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu == null) {
            return;
        }
        C0708Ps c0708PsA08 = c0710Pu.A08();
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "yniwio37QFCiL85s5GWvJngxgc";
        strArr2[0] = "95HbvmBBNGyB2bovEph22CE4vZ";
        if (c0708PsA08 != null) {
            A08(c0708PsA08.A01, c0708PsA08.A00);
        }
    }

    private void A06() {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
        }
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu != null) {
            c0710Pu.A09();
            if (A0O[5].length() != 21) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[3] = "he0jjWxzFB8qDestWT3k7cDZmQ";
            strArr[0] = "YQusGxI3ZRGEiRLtvLIlZ3cCdg";
            this.A0C = null;
        }
        this.A09 = null;
        this.A0M = false;
        setVideoState(Q7.A04);
    }

    private void A08(int i, int i2) {
        if (i != this.A03 || i2 != this.A02) {
            this.A03 = i;
            this.A02 = i2;
            if (this.A03 != 0 && this.A02 != 0) {
                requestLayout();
            }
        }
    }

    public static boolean A09() {
        return C0710Pu.A03();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void A87() {
        if (!this.A0H) {
            ADO(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8I() {
        C0710Pu c0710Pu = this.A0C;
        return c0710Pu != null && c0710Pu.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8J() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8q() {
        return this.A0L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0707Pr
    public final void AC4(String str, Exception exc) {
        this.A0A.A0E().A9o(str);
        this.A0A.A0E().A2w(1);
        setVideoState(Q7.A03);
        this.A0A.A07().A9C(A03(219, 7, 124), C02717s.A1N, new C02727t(exc));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0707Pr
    public final void AC5(boolean z, int i) {
        if (this.A0C == null) {
            return;
        }
        if (i == 1) {
            setVideoState(Q7.A04);
            return;
        }
        if (i == 2) {
            A05();
            int i2 = this.A01;
            if (A0O[1].length() == 30) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[2] = "9yr";
            strArr[7] = "mKFyaVoRgsxwFz3";
            if (i2 < 0) {
                return;
            }
            int i3 = this.A01;
            this.A01 = -1;
            Q8 q8 = this.A0F;
            if (q8 == null) {
                return;
            }
            int currentPosition = getCurrentPosition();
            String[] strArr2 = A0O;
            String str = strArr2[3];
            String str2 = strArr2[0];
            int length = str.length();
            int seekFrom = str2.length();
            if (length != seekFrom) {
                q8.ACV(i3, currentPosition);
                return;
            } else {
                A0O[5] = "bt2gfLOq6VYcjgDmYUS3R";
                q8.ACV(i3, currentPosition);
                return;
            }
        }
        if (i == 3) {
            A05();
            this.A04 = System.currentTimeMillis();
            setRequestedVolume(this.A00);
            long j = this.A05;
            if (j > 0 && j < this.A0C.A07()) {
                this.A0C.A0D(this.A05);
                this.A05 = 0L;
            }
            if (this.A0C.A06() != 0 && !z && this.A0M) {
                setVideoState(Q7.A05);
                return;
            }
            if (z || this.A0D == Q7.A06) {
                return;
            }
            setVideoState(Q7.A07);
            Q7 q7 = this.A0E;
            String[] strArr3 = A0O;
            if (strArr3[4].charAt(4) != strArr3[6].charAt(4)) {
                String[] strArr4 = A0O;
                strArr4[3] = "QOwsd8cFgtBxhwq2W5mYjt9JcX";
                strArr4[0] = "NiYGjjh9hUScPgNoOA1xOqSddN";
                if (q7 != Q7.A0A) {
                    return;
                }
            } else if (q7 != Q7.A0A) {
                return;
            }
            AFM(this.A0B, 8);
            Q7 q72 = Q7.A04;
            String[] strArr5 = A0O;
            if (strArr5[3].length() == strArr5[0].length()) {
                A0O[5] = "yetXNvPdXumqVjXfCpilY";
                this.A0E = q72;
                return;
            }
        } else {
            if (i != 4) {
                return;
            }
            if (z) {
                setVideoState(Q7.A06);
            }
            C0710Pu c0710Pu = this.A0C;
            if (A0O[5].length() == 21) {
                A0O[5] = "KLjUXng8f5n9djrrPXv2F";
                if (c0710Pu != null) {
                    c0710Pu.A0I(false);
                    if (!z) {
                        this.A0C.A0A();
                    }
                }
                this.A0M = false;
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0709Pt
    public final void AD9(int i, int i2, int i3, float f) {
        A08(i, i2);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void ADO(boolean z, int i) {
        this.A0A.A0E().A2s(i);
        this.A0E = Q7.A05;
        this.A0L = z;
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu != null) {
            c0710Pu.A0I(false);
        } else {
            setVideoState(Q7.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFH(int i) {
        this.A0A.A0E().A9p(i);
        setVideoState(Q7.A09);
        AFT(5);
        this.A05 = 0L;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFM(PK pk, int i) {
        this.A0A.A0E().A33(i);
        this.A0L = false;
        this.A0E = Q7.A0A;
        this.A0B = pk;
        if (this.A0C == null) {
            setup(this.A06);
        } else {
            if (this.A0D != Q7.A07 && this.A0D != Q7.A05 && this.A0D != Q7.A06) {
                return;
            }
            this.A0C.A0I(true);
            setVideoState(Q7.A0A);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFT(int i) {
        this.A0A.A0E().A35(i);
        this.A0E = Q7.A04;
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu != null) {
            c0710Pu.A0B();
            this.A0C.A09();
            this.A0C = null;
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getCurrentPosition() {
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu != null) {
            return (int) c0710Pu.A06();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getDuration() {
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu == null) {
            return 0;
        }
        return (int) c0710Pu.A07();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public PK getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public Q7 getState() {
        return this.A0D;
    }

    public Q7 getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (IK.A22(getContext()) && !isHardwareAccelerated()) {
            setVideoState(Q7.A03);
            AFT(8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
        }
        this.A07 = new Surface(surfaceTexture);
        C0710Pu c0710Pu = this.A0C;
        if (c0710Pu == null) {
            return;
        }
        c0710Pu.A0E(this.A07);
        if (this.A0D == Q7.A05 && !this.A0L) {
            AFM(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
            C0710Pu c0710Pu = this.A0C;
            if (c0710Pu != null) {
                c0710Pu.A0E(null);
            }
        }
        if (this.A0D == Q7.A05) {
            return true;
        }
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[5] = "TScQzo9LVHiM3saFvXTgi";
        ADO(false, 5);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.A0C == null) {
            return;
        }
        MediaController mediaController = this.A09;
        if (mediaController != null && mediaController.isShowing()) {
            return;
        }
        if (!z) {
            if (this.A0D != Q7.A05) {
                A87();
            }
        } else {
            if (this.A0D != Q7.A05 || this.A0L) {
                return;
            }
            AFM(this.A0B, 9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void seekTo(int i) {
        if (this.A0C != null) {
            this.A01 = getCurrentPosition();
            this.A0C.A0D(i);
            return;
        }
        long j = i;
        String[] strArr = A0O;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0O[5] = "kfjJwAtkK1UY2s6fcoM3d";
        this.A05 = j;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[1] = "HF5JdwiOlRNKOfaOH";
        if (!zIsDebugBuild) {
            return;
        }
        Log.w(A0P, A03(0, 102, 85));
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setBackgroundPlaybackEnabled(boolean z) {
        this.A0H = z;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setControlsAnchorView(View view) {
        this.A08 = view;
        view.setOnTouchListener(new Q1(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
            return;
        }
        if (!AdInternalSettings.isDebugBuild()) {
            return;
        }
        String str = A0P;
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[4] = "adR4uJi1AjYNmamYU7fKdN8LPQzpuqJY";
        strArr2[6] = "LCKmfGi2Ka9VnYBnqFwdGZK0MZJmec2m";
        Log.w(str, A03(102, 94, 79));
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setFullScreen(boolean z) {
        this.A0J = z;
        if (z && !this.A0I) {
            setOnTouchListener(new Q0(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setRequestedVolume(float f) {
        this.A00 = f;
        if (this.A0C != null && this.A0D != Q7.A08 && this.A0D != Q7.A04) {
            this.A0C.A0C(f);
        }
    }

    public void setTestMode(boolean z) {
        this.A0K = z;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoMPD(@Nullable String str) {
        this.A0G = str;
    }

    private void setVideoState(Q7 q7) {
        if (q7 != this.A0D) {
            if (this.A0A.A04().A8f()) {
                String str = A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, 23, 51) + q7;
            }
            this.A0D = q7;
            if (this.A0D == Q7.A0A) {
                this.A0M = true;
            }
            Q8 q8 = this.A0F;
            if (q8 != null) {
                q8.ADB(q7);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoStateChangeListener(@Nullable Q8 q8) {
        this.A0F = q8;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setup(Uri uri) {
        this.A0A.A0E().A2v();
        if (this.A0C != null) {
            A06();
        }
        this.A06 = uri;
        setSurfaceTextureListener(this);
        A04();
    }
}
