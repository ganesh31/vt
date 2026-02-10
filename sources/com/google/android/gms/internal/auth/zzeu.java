package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.6 */
/* loaded from: classes2.dex */
public abstract class zzeu<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdp<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzgz zzc = zzgz.zza();

    static zzeu zzb(Class cls) throws ClassNotFoundException {
        zzeu zzeuVar = (zzeu) zzb.get(cls);
        if (zzeuVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzeuVar = (zzeu) zzb.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzeuVar == null) {
            zzeuVar = (zzeu) ((zzeu) zzhi.zze(cls)).zzn(6, null, null);
            if (zzeuVar == null) {
                throw new IllegalStateException();
            }
            zzb.put(cls, zzeuVar);
        }
        return zzeuVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r1 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected static com.google.android.gms.internal.auth.zzeu zzd(com.google.android.gms.internal.auth.zzeu r3, byte[] r4) throws com.google.android.gms.internal.auth.zzfa {
        /*
            int r0 = r4.length
            com.google.android.gms.internal.auth.zzek r1 = com.google.android.gms.internal.auth.zzek.zza
            r2 = 0
            com.google.android.gms.internal.auth.zzeu r3 = zzo(r3, r4, r2, r0, r1)
            if (r3 == 0) goto L46
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r4 = 1
            r0 = 0
            java.lang.Object r1 = r3.zzn(r4, r0, r0)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r4) goto L1b
            goto L46
        L1b:
            if (r1 == 0) goto L39
            java.lang.Class r1 = r3.getClass()
            com.google.android.gms.internal.auth.zzge r2 = com.google.android.gms.internal.auth.zzge.zza()
            com.google.android.gms.internal.auth.zzgh r1 = r2.zzb(r1)
            boolean r1 = r1.zzi(r3)
            if (r4 == r1) goto L31
            r4 = r0
            goto L32
        L31:
            r4 = r3
        L32:
            r2 = 2
            r3.zzn(r2, r4, r0)
            if (r1 == 0) goto L39
            goto L46
        L39:
            com.google.android.gms.internal.auth.zzgx r4 = new com.google.android.gms.internal.auth.zzgx
            r4.<init>(r3)
            com.google.android.gms.internal.auth.zzfa r4 = r4.zza()
            r4.zze(r3)
            throw r4
        L46:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzeu.zzd(com.google.android.gms.internal.auth.zzeu, byte[]):com.google.android.gms.internal.auth.zzeu");
    }

    protected static zzey zzf() {
        return zzgf.zze();
    }

    static Object zzg(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zzh(zzfw zzfwVar, String str, Object[] objArr) {
        return new zzgg(zzfwVar, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", objArr);
    }

    protected static void zzk(Class cls, zzeu zzeuVar) {
        zzeuVar.zzj();
        zzb.put(cls, zzeuVar);
    }

    private static zzeu zzo(zzeu zzeuVar, byte[] bArr, int i, int i2, zzek zzekVar) throws zzfa {
        zzeu zzeuVarZzc = zzeuVar.zzc();
        try {
            zzgh zzghVarZzb = zzge.zza().zzb(zzeuVarZzc.getClass());
            zzghVarZzb.zzg(zzeuVarZzc, bArr, 0, i2, new zzds(zzekVar));
            zzghVarZzb.zze(zzeuVarZzc);
            return zzeuVarZzc;
        } catch (zzfa e) {
            e.zze(zzeuVarZzc);
            throw e;
        } catch (zzgx e2) {
            zzfa zzfaVarZza = e2.zza();
            zzfaVarZza.zze(zzeuVarZzc);
            throw zzfaVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzfa) {
                throw ((zzfa) e3.getCause());
            }
            zzfa zzfaVar = new zzfa(e3);
            zzfaVar.zze(zzeuVarZzc);
            throw zzfaVar;
        } catch (IndexOutOfBoundsException unused) {
            zzfa zzfaVarZzf = zzfa.zzf();
            zzfaVarZzf.zze(zzeuVarZzc);
            throw zzfaVarZzf;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzge.zza().zzb(getClass()).zzh(this, (zzeu) obj);
    }

    public final int hashCode() {
        if (zzm()) {
            return zza();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZza = zza();
        this.zza = iZza;
        return iZza;
    }

    public final String toString() {
        return zzfy.zza(this, super.toString());
    }

    final int zza() {
        return zzge.zza().zzb(getClass()).zza(this);
    }

    final zzeu zzc() {
        return (zzeu) zzn(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* synthetic */ zzfw zze() {
        return (zzeu) zzn(6, null, null);
    }

    protected final void zzi() {
        zzge.zza().zzb(getClass()).zze(this);
        zzj();
    }

    final void zzj() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzl(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final boolean zzm() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    protected abstract Object zzn(int i, Object obj, Object obj2);
}
