package com.google.android.gms.internal.firebase_auth;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzi' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public class zzlm {
    public static final zzlm zza = new zzlm("DOUBLE", 0, zzlt.DOUBLE, 1);
    public static final zzlm zzb = new zzlm("FLOAT", 1, zzlt.FLOAT, 5);
    public static final zzlm zzc = new zzlm("INT64", 2, zzlt.LONG, 0);
    public static final zzlm zzd = new zzlm("UINT64", 3, zzlt.LONG, 0);
    public static final zzlm zze = new zzlm("INT32", 4, zzlt.INT, 0);
    public static final zzlm zzf = new zzlm("FIXED64", 5, zzlt.LONG, 1);
    public static final zzlm zzg = new zzlm("FIXED32", 6, zzlt.INT, 5);
    public static final zzlm zzh = new zzlm("BOOL", 7, zzlt.BOOLEAN, 0);
    public static final zzlm zzi;
    public static final zzlm zzj;
    public static final zzlm zzk;
    public static final zzlm zzl;
    public static final zzlm zzm;
    public static final zzlm zzn;
    public static final zzlm zzo;
    public static final zzlm zzp;
    public static final zzlm zzq;
    public static final zzlm zzr;
    private static final /* synthetic */ zzlm[] zzu;
    private final zzlt zzs;
    private final int zzt;

    public static zzlm[] values() {
        return (zzlm[]) zzu.clone();
    }

    private zzlm(String str, int i, zzlt zzltVar, int i2) {
        this.zzs = zzltVar;
        this.zzt = i2;
    }

    public final zzlt zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzlm(String str, int i, zzlt zzltVar, int i2, zzln zzlnVar) {
        this(str, i, zzltVar, i2);
    }

    static {
        final int i = 2;
        final int i2 = 3;
        final zzlt zzltVar = zzlt.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzi = new zzlm(str, i3, zzltVar, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlp
            {
                int i4 = 8;
                int i5 = 2;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar2 = zzlt.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzj = new zzlm(str2, i4, zzltVar2, i2) { // from class: com.google.android.gms.internal.firebase_auth.zzlo
            {
                int i5 = 9;
                int i6 = 3;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar3 = zzlt.MESSAGE;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        zzk = new zzlm(str3, i5, zzltVar3, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlr
            {
                int i6 = 10;
                int i7 = 2;
                zzln zzlnVar = null;
            }
        };
        final zzlt zzltVar4 = zzlt.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzl = new zzlm(str4, i6, zzltVar4, i) { // from class: com.google.android.gms.internal.firebase_auth.zzlq
            {
                int i7 = 11;
                int i8 = 2;
                zzln zzlnVar = null;
            }
        };
        zzm = new zzlm("UINT32", 12, zzlt.INT, 0);
        zzn = new zzlm("ENUM", 13, zzlt.ENUM, 0);
        zzo = new zzlm("SFIXED32", 14, zzlt.INT, 5);
        zzp = new zzlm("SFIXED64", 15, zzlt.LONG, 1);
        zzq = new zzlm("SINT32", 16, zzlt.INT, 0);
        zzlm zzlmVar = new zzlm("SINT64", 17, zzlt.LONG, 0);
        zzr = zzlmVar;
        zzu = new zzlm[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk, zzl, zzm, zzn, zzo, zzp, zzq, zzlmVar};
    }
}
