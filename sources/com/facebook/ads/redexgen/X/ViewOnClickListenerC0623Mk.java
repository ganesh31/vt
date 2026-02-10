package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Mk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0623Mk implements View.OnClickListener {
    public static byte[] A02;
    public final /* synthetic */ C0896Xc A00;
    public final /* synthetic */ C0625Mm A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, -97, -57, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, 20, Ev3Constants.Opcode.OR16, 18, 20, 22, 39, 28, Ev3Constants.Opcode.XOR16, 28, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, -57, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE8, -57, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READ, -71, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, -70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.A01.A06) && !A00(0, 11, 35).equals(this.A01.A06)) {
                Intent intent = new Intent(A00(22, 26, 33), KT.A00(this.A01.A06));
                intent.addFlags(Declaration.IS_DYNAMIC);
                this.A00.A0E().A8N();
                try {
                    KG.A0B(this.A00, intent);
                } catch (KE e) {
                    Throwable cause = e.getCause();
                    Throwable cause2 = e;
                    if (cause != null) {
                        cause2 = e.getCause();
                    }
                    this.A00.A07().A9C(A00(11, 11, 113), C02717s.A00, new C02727t(cause2));
                }
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    public ViewOnClickListenerC0623Mk(C0625Mm c0625Mm, C0896Xc c0896Xc) {
        this.A01 = c0625Mm;
        this.A00 = c0896Xc;
    }
}
