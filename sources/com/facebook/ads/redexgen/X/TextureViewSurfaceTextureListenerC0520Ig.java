package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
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
import java.io.IOException;
import java.util.Arrays;

@TargetApi(14)
/* renamed from: com.facebook.ads.redexgen.X.Ig, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class TextureViewSurfaceTextureListenerC0520Ig extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener, Q5 {
    public static byte[] A0N;
    public static String[] A0O = {"w6W1Pn4pGSy1veXw7fNic4Q20vJelJ2", "acNB2lhq8cVPZLtYghlcj8euurSBcqdx", "I2BPPFoGG3lXsTKKPy2FKKasdsM", "uMMu8699SI696vicAGdUyhB1Kjcnsg5D", "S7aPtd9QGtmzyQ9VrNW20IwmaDF5p1Ml", "zS648UlhjTBJXulz7NmFsyAIwaw2iCpI", "ZyXsHo9oibpczWLkt42IpHWLTZevRgPI", "euMEykkwaXnS"};
    public static final String A0P;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    @Nullable
    public MediaPlayer A06;
    public Uri A07;
    public Surface A08;
    public View A09;

    @Nullable
    public MediaController A0A;
    public PK A0B;
    public Q7 A0C;
    public Q7 A0D;

    @Nullable
    public Q8 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final long A0K;
    public final MediaController.MediaPlayerControl A0L;
    public final C0896Xc A0M;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0N = new byte[]{Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, 30, 3, 15, 9, 26, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, 10, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, 10, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTF, 10, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, 10, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_TRUE, 10, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, 16, 10, Ev3Constants.Opcode.RL16, 1, 27, 2, 10, 0, Ev3Constants.Opcode.CP_GT16, 26, Ev3Constants.Opcode.CP_EQ32, 28, 11, 26, 28, 7, 11, 24, 11, Ev3Constants.Opcode.CP_EQ32, 24, 7, 10, 11, 1, Ev3Constants.Opcode.CP_EQ32, 7, 0, 8, 1, 28, 3, 15, 26, 7, 1, 0, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE32_F, 15, 39, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVEF_8, 32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, 32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, 10, Ev3Constants.Opcode.XOR16, 43, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 12, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT8, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT8, 6, 39, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE32_F, 39, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, 26, 26, 18, 25, 16, Ev3Constants.Opcode.CP_LTEQ16, 20, 25, 2, 20, 12, 6, Ev3Constants.Opcode.CP_LTEQ16, 1, 29, 7, 26, 2, Ev3Constants.Opcode.CP_LTEQ16, 20, 27, Ev3Constants.Opcode.CP_LTEQ16, 16, 13, 22, 16, 5, 1, 28, 26, 27, Ev3Constants.Opcode.CP_LTEQ16, 2, 28, 1, 29, Ev3Constants.Opcode.CP_LTEQ16, 6, 16, 1, Ev3Constants.Opcode.MOVE8_F, 26, 7, 16, 18, 7, 26, 0, 27, 17, Ev3Constants.Opcode.CP_LTEQ16, 26, 27, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE32_F, 26, 0, 18, 20, 1, Ev3Constants.Opcode.CP_LTEQ16, 20, 23, 26, 3, 16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ16, 6, 26, Ev3Constants.Opcode.CP_LTEQ16, 2, 16, Ev3Constants.Opcode.CP_LTEQ16, 6, 28, 25, 16, 27, 1, 25, 12, Ev3Constants.Opcode.CP_LTEQ16, 28, 18, 27, 26, 7, 16, Ev3Constants.Opcode.CP_LTEQ16, 28, 1, Ev3Constants.Opcode.CP_GTEQF, 2, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQF, 35, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, 21, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.NOTE_TO_FREQ, 32, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, 2, 16, 16, 6, 23, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, 1, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, 1, 3, 25, 3, 1};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (IK.A1R(this.A0M) && this.A06 != null) {
            boolean zA06 = A06();
            if (A0O[1].charAt(7) != 'q') {
                throw new RuntimeException();
            }
            A0O[5] = "zsAx7U2aKSd2GPuux6v5Um4uWviEPJCj";
            if (zA06) {
                long currentPosition = getCurrentPosition();
                long currentPosition2 = getCurrentPosition();
                long jCurrentTimeMillis = System.currentTimeMillis();
                float volume = getVolume();
                Q8 q8 = this.A0E;
                if (q8 != null) {
                    q8.AB3(currentPosition, currentPosition2, jCurrentTimeMillis, volume);
                }
            }
        }
    }

    static {
        A04();
        A0P = TextureViewSurfaceTextureListenerC0520Ig.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC0520Ig(C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c0896Xc;
    }

    public TextureViewSurfaceTextureListenerC0520Ig(C0896Xc c0896Xc, AttributeSet attributeSet) {
        super(c0896Xc, attributeSet);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c0896Xc;
    }

    public TextureViewSurfaceTextureListenerC0520Ig(C0896Xc c0896Xc, AttributeSet attributeSet, int i) {
        super(c0896Xc, attributeSet, i);
        this.A0C = Q7.A04;
        this.A0D = Q7.A04;
        this.A0I = false;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 1.0f;
        this.A0H = false;
        this.A01 = 3;
        this.A0F = false;
        this.A0J = false;
        this.A02 = 0;
        this.A0G = false;
        this.A0B = PK.A03;
        this.A0L = new Q2(this);
        this.A0M = c0896Xc;
    }

    private boolean A05() {
        return (this.A0C == Q7.A08 || this.A0C == Q7.A07) ? false : true;
    }

    private boolean A06() {
        return this.A0C == Q7.A07 || this.A0C == Q7.A0A || this.A0C == Q7.A05 || this.A0C == Q7.A06;
    }

    private boolean A07() {
        return (this.A0C == Q7.A08 || this.A0C == Q7.A07) ? false : true;
    }

    private boolean A08() {
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            mediaPlayer.reset();
            return true;
        } catch (IllegalStateException e) {
            this.A0M.A07().A9C(A03(361, 6, 114), C02717s.A2G, new C02727t(e));
            return false;
        }
    }

    private boolean A09(@Nullable Surface surface) {
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            mediaPlayer.setSurface(surface);
            return true;
        } catch (IllegalStateException e) {
            this.A0M.A07().A9C(A03(361, 6, 114), C02717s.A2H, new C02727t(e));
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void A87() throws IllegalStateException {
        if (!this.A0F) {
            ADO(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    @SuppressLint({"NewApi"})
    public final boolean A8I() throws IllegalStateException {
        if (this.A06 == null || Build.VERSION.SDK_INT < 16) {
            return false;
        }
        try {
            for (MediaPlayer.TrackInfo trackInfo : this.A06.getTrackInfo()) {
                int trackType = trackInfo.getTrackType();
                String[] strArr = A0O;
                if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
                    throw new RuntimeException();
                }
                A0O[5] = "iSqF26gJBktCMb0RObgKl91oEThpz7Z0";
                if (trackType == 2) {
                    return true;
                }
            }
            return false;
        } catch (RuntimeException e) {
            Log.e(A0P, A03(65, 35, 28), e);
            return true;
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8J() {
        return this.A0J;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final boolean A8q() {
        return this.A0I;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void ADO(boolean z, int i) throws IllegalStateException {
        this.A0M.A0E().A2s(i);
        this.A0D = Q7.A05;
        if (this.A06 != null) {
            if (!A05()) {
                return;
            }
            this.A0I = z;
            this.A06.pause();
            if (this.A0C != Q7.A06) {
                setVideoState(Q7.A05);
                return;
            }
            return;
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFH(int i) throws IllegalStateException {
        this.A0M.A0E().A9p(i);
        setVideoState(Q7.A09);
        AFT(5);
        this.A03 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    @Override // com.facebook.ads.redexgen.X.Q5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AFM(com.facebook.ads.redexgen.X.PK r6, int r7) throws java.lang.IllegalStateException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.Xc r0 = r5.A0M
            com.facebook.ads.redexgen.X.0R r0 = r0.A0E()
            r0.A33(r7)
            r3 = 0
            r5.A0I = r3
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A0A
            r5.A0D = r0
            r5.A0B = r6
            com.facebook.ads.redexgen.X.Q7 r1 = r5.A0C
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A0A
            if (r1 == r0) goto L43
            com.facebook.ads.redexgen.X.Q7 r1 = r5.A0C
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A07
            if (r1 == r0) goto L43
            com.facebook.ads.redexgen.X.Q7 r4 = r5.A0C
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.A0O
            r0 = 7
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 4
            if (r1 == r0) goto L96
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.A0O
            java.lang.String r1 = "NTKGPTGyq7PSuZ6pDxSrkOD3BAS3oRMw"
            r0 = 4
            r2[r0] = r1
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A04
            if (r4 == r0) goto L43
            com.facebook.ads.redexgen.X.Q7 r1 = r5.A0C
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A05
            if (r1 == r0) goto L43
            com.facebook.ads.redexgen.X.Q7 r1 = r5.A0C
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A06
            if (r1 != r0) goto L4c
        L43:
            android.media.MediaPlayer r1 = r5.A06
            if (r1 != 0) goto L7a
            android.net.Uri r0 = r5.A07
            r5.setup(r0)
        L4c:
            boolean r0 = r5.isAvailable()
            if (r0 == 0) goto L6e
            android.graphics.SurfaceTexture r4 = r5.getSurfaceTexture()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.A0O
            r0 = 1
            r1 = r1[r0]
            r0 = 7
            char r1 = r1.charAt(r0)
            r0 = 113(0x71, float:1.58E-43)
            if (r1 == r0) goto L6f
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.A0O
            java.lang.String r1 = "Wn6W9Nu3dNfA4pP49CdphRQGwehyl3Rd"
            r0 = 4
            r2[r0] = r1
            r5.onSurfaceTextureAvailable(r4, r3, r3)
        L6e:
            return
        L6f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.A0O
            java.lang.String r1 = "pXleF17jKjib"
            r0 = 7
            r2[r0] = r1
            r5.onSurfaceTextureAvailable(r4, r3, r3)
            goto L6e
        L7a:
            int r0 = r5.A03
            if (r0 <= 0) goto L81
            r1.seekTo(r0)
        L81:
            android.media.MediaPlayer r0 = r5.A06
            r0.start()
            com.facebook.ads.redexgen.X.Q7 r1 = r5.A0C
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A07
            if (r1 != r0) goto L90
            boolean r0 = r5.A0J
            if (r0 == 0) goto L4c
        L90:
            com.facebook.ads.redexgen.X.Q7 r0 = com.facebook.ads.redexgen.X.Q7.A0A
            r5.setVideoState(r0)
            goto L4c
        L96:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.AFM(com.facebook.ads.redexgen.X.PK, int):void");
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void AFT(int i) throws IllegalStateException {
        this.A0M.A0E().A35(i);
        this.A0D = Q7.A04;
        MediaPlayer mediaPlayer = this.A06;
        if (mediaPlayer != null) {
            int currentPosition = mediaPlayer.getCurrentPosition();
            if (currentPosition > 0) {
                this.A03 = currentPosition;
            }
            this.A06.stop();
            if (A0O[4].charAt(14) == '3') {
                throw new RuntimeException();
            }
            A0O[5] = "KulxFUFqA4xnUTvaQLfyg7cstmOjzycv";
            A08();
            this.A06.release();
            this.A06 = null;
            MediaController mediaController = this.A0A;
            if (mediaController != null) {
                mediaController.hide();
                this.A0A.setEnabled(false);
            }
        }
        setVideoState(Q7.A04);
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void destroy() {
        if (this.A06 != null) {
            A09(null);
            this.A06.setOnBufferingUpdateListener(null);
            this.A06.setOnCompletionListener(null);
            this.A06.setOnErrorListener(null);
            this.A06.setOnInfoListener(null);
            this.A06.setOnPreparedListener(null);
            this.A06.setOnVideoSizeChangedListener(null);
            this.A06.setOnSeekCompleteListener(null);
            A08();
            this.A06 = null;
            setVideoState(Q7.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getCurrentPosition() {
        if (this.A06 == null || !A06()) {
            return 0;
        }
        return this.A06.getCurrentPosition();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getDuration() {
        if (this.A06 == null) {
            return 0;
        }
        boolean zA06 = A06();
        String[] strArr = A0O;
        if (strArr[3].charAt(29) != strArr[6].charAt(29)) {
            throw new RuntimeException();
        }
        A0O[1] = "tqb6wmVqQGZxPylUtz2fkCIx7Bf2WilJ";
        if (!zA06) {
            return 0;
        }
        return this.A06.getDuration();
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public long getInitialBufferTime() {
        return this.A0K;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public PK getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public Q7 getState() {
        return this.A0C;
    }

    public Q7 getTargetState() {
        return this.A0D;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoHeight() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public int getVideoWidth() {
        return this.A05;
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
    public final void onAttachedToWindow() throws IllegalStateException {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(5);
            AFT(8);
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
        MediaPlayer mediaPlayer2 = this.A06;
        if (mediaPlayer2 != null) {
            mediaPlayer2.pause();
        }
        setVideoState(Q7.A06);
        seekTo(0);
        this.A03 = 0;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.A0M.A0E().A9o(A03(367, 11, 81) + i + A03(0, 14, 9) + i2 + A03(14, 2, 105));
        if (this.A01 > 0 && getState() == Q7.A0A) {
            this.A01--;
            AFT(6);
            AFM(this.A0B, 10);
        } else {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(1);
            AFT(7);
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 3) {
            this.A0J = true;
            if (this.A0D == Q7.A0A) {
                setVideoState(Q7.A0A);
            }
            return true;
        }
        if (i != 701) {
            if (i == 702 && A07()) {
                setVideoState(Q7.A0A);
            }
        } else {
            Q7 q7 = Q7.A02;
            if (A0O[4].charAt(14) != '3') {
                String[] strArr = A0O;
                strArr[3] = "iL0L5EQxu2M5tvy2sZDjl5tOkB9wsg4Q";
                strArr[6] = "qEr4cYtmjtQdjlZthk5xBRgssZbq5gW6";
                setVideoState(q7);
            } else {
                setVideoState(q7);
            }
        }
        String[] strArr2 = A0O;
        if (strArr2[3].charAt(29) != strArr2[6].charAt(29)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A0O;
        strArr3[3] = "BctcOQJYgBcKf8RdBMRoW9O8jkER1gO3";
        strArr3[6] = "NFF5b4NOHp1wMQpQtAU8ibXMpYWuxgZg";
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        setVideoState(Q7.A07);
        if (this.A0H && !this.A0G) {
            Activity activityA0D = this.A0M.A0D();
            if (activityA0D != null) {
                this.A0A = new MediaController(activityA0D);
                MediaController mediaController = this.A0A;
                View view = this.A09;
                if (view == null) {
                    view = this;
                }
                mediaController.setAnchorView(view);
                MediaController mediaController2 = this.A0A;
                MediaController.MediaPlayerControl mediaPlayerControl = this.A0L;
                if (A0O[1].charAt(7) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0O;
                strArr[3] = "fPjFRSSzuUrY85KdwEQXHAUI7gq3zgJX";
                strArr[6] = "QlnNj2Zi0n3XZkktRetea07zoE6PUgNL";
                mediaController2.setMediaPlayer(mediaPlayerControl);
                this.A0A.setEnabled(true);
            } else {
                this.A0A = null;
            }
        }
        setRequestedVolume(this.A00);
        this.A05 = mediaPlayer.getVideoWidth();
        this.A04 = mediaPlayer.getVideoHeight();
        int i = this.A03;
        if (i > 0) {
            if (i >= this.A06.getDuration()) {
                this.A03 = 0;
            }
            this.A06.seekTo(this.A03);
            this.A03 = 0;
        }
        Q7 q7 = this.A0D;
        Q7 q72 = Q7.A0A;
        String[] strArr2 = A0O;
        if (strArr2[2].length() == strArr2[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr3 = A0O;
        strArr3[3] = "i4HMjCzdRtS7Zf5jyUfqsJgJBFC3Hgk3";
        strArr3[6] = "nPyigXhxANl12gOwrMulZJ84NGYQcgH1";
        if (q7 == q72) {
            AFM(this.A0B, 8);
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        Q8 q8 = this.A0E;
        if (q8 == null) {
            return;
        }
        q8.ACV(this.A02, this.A03);
        this.A03 = 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.A08 == null) {
            this.A08 = new Surface(surfaceTexture);
        }
        if (!A09(this.A08)) {
            setVideoState(Q7.A03);
            this.A0M.A0E().A2w(4);
            destroy();
        } else if (this.A0C == Q7.A05 && !this.A0I) {
            AFM(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws IllegalStateException {
        A09(null);
        Surface surface = this.A08;
        if (surface != null) {
            surface.release();
            this.A08 = null;
        }
        if (this.A0C != Q7.A05) {
            ADO(false, 5);
        }
        if (A0O[1].charAt(7) != 'q') {
            throw new RuntimeException();
        }
        A0O[5] = "wJEag4Up5dB02EoPbWjrYUJlPYnnpJPt";
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        this.A05 = mediaPlayer.getVideoWidth();
        this.A04 = mediaPlayer.getVideoHeight();
        if (this.A05 != 0 && this.A04 != 0) {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.onWindowFocusChanged(z);
        if (this.A06 == null) {
            return;
        }
        MediaController mediaController = this.A0A;
        if (mediaController != null && mediaController.isShowing()) {
            return;
        }
        if (!z) {
            if (this.A0C != Q7.A05) {
                A87();
            }
        } else {
            if (this.A0C != Q7.A05 || this.A0I) {
                return;
            }
            AFM(this.A0B, 9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public final void seekTo(int i) throws IllegalStateException {
        if (this.A06 != null && A06()) {
            if (i < getDuration() && i > 0) {
                this.A02 = getCurrentPosition();
                this.A03 = i;
                this.A06.seekTo(i);
                return;
            }
            return;
        }
        this.A03 = i;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0P, A03(122, 102, 58));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setBackgroundPlaybackEnabled(boolean z) {
        this.A0F = z;
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setControlsAnchorView(View view) {
        this.A09 = view;
        view.setOnTouchListener(new Q4(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.w(A0P, A03(224, 94, 7));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setFullScreen(boolean z) {
        this.A0H = z;
        if (this.A0H && !this.A0G) {
            setOnTouchListener(new Q3(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setRequestedVolume(float f) {
        this.A00 = f;
        if (this.A06 != null && this.A0C != Q7.A08 && this.A0C != Q7.A04) {
            this.A06.setVolume(f, f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoMPD(@Nullable String str) {
    }

    private void setVideoState(Q7 q7) {
        if (q7 != this.A0C) {
            if (this.A0M.A04().A8f()) {
                String str = A03(333, 23, 49) + q7;
            }
            this.A0C = q7;
            Q8 q8 = this.A0E;
            if (q8 != null) {
                q8.ADB(q7);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.Q5
    public void setVideoStateChangeListener(@Nullable Q8 q8) {
        this.A0E = q8;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.Q5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setup(android.net.Uri r16) throws java.lang.IllegalStateException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.TextureViewSurfaceTextureListenerC0520Ig.setup(android.net.Uri):void");
    }
}
