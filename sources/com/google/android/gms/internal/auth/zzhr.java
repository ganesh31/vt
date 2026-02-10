package com.google.android.gms.internal.auth;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.6 */
/* loaded from: classes2.dex */
public final class zzhr extends zzeu implements zzfx {
    private static final zzhr zzb;
    private zzey zzd = zzeu.zzf();

    static {
        zzhr zzhrVar = new zzhr();
        zzb = zzhrVar;
        zzeu.zzk(zzhr.class, zzhrVar);
    }

    private zzhr() {
    }

    public static zzhr zzp(byte[] bArr) throws zzfa {
        return (zzhr) zzeu.zzd(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.auth.zzeu
    protected final Object zzn(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzh(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzhr();
        }
        zzhp zzhpVar = null;
        if (i2 == 4) {
            return new zzhq(zzhpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzq() {
        return this.zzd;
    }
}
