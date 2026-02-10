package com.facebook.ads.redexgen.X;

import com.facebook.ads.MediaViewListener;

/* loaded from: assets/audience_network.dex */
public class Y7 implements InterfaceC0605Ls {
    public final /* synthetic */ MediaViewListener A00;
    public final /* synthetic */ Y6 A01;

    public Y7(Y6 y6, MediaViewListener mediaViewListener) {
        this.A01 = y6;
        this.A00 = mediaViewListener;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void AAY() {
        this.A00.onComplete(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void AAt() {
        this.A00.onEnterFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void AAz() {
        this.A00.onExitFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void AB5() {
        this.A00.onFullscreenBackground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void AB7() {
        this.A00.onFullscreenForeground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void ABy() {
        this.A00.onPlay(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void ADC() {
        this.A00.onVolumeChange(this.A01.A03, this.A01.A05.getVolume());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0605Ls
    public final void onPause() {
        this.A00.onPause(this.A01.A03);
    }
}
