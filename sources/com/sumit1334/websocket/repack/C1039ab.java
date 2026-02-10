package com.sumit1334.websocket.repack;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Array;
import java.net.IDN;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: com.sumit1334.websocket.repack.ab, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1039ab {
    public static final byte[] a;
    public static final String[] b = new String[0];
    public static final U c;
    public static final Charset d;
    public static final TimeZone e;
    private static final Pattern f;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        c = U.a(bArr);
        byte[] bArr2 = a;
        a(0L, 0L);
        new R(bArr2);
        cc.b("efbbbf");
        cc.b("feff");
        cc.b("fffe");
        cc.b("0000ffff");
        cc.b("ffff0000");
        d = Charset.forName("UTF-8");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("UTF-32BE");
        Charset.forName("UTF-32LE");
        e = TimeZone.getTimeZone("GMT");
        f = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static int a(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int a(String str, int i, int i2, char c2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int a(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (a(objArr[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    public static String a(D d2, boolean z) {
        String str;
        if (d2.b.contains(":")) {
            str = "[" + d2.b + "]";
        } else {
            str = d2.b;
        }
        if (!z && d2.c == D.a(d2.a)) {
            return str;
        }
        return str + ":" + d2.c;
    }

    public static String a(String str) {
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            boolean z = false;
            for (int i = 0; i < lowerCase.length(); i++) {
                char cCharAt = lowerCase.charAt(i);
                if (cCharAt > 31 && cCharAt < 127 && " #%/:?@[\\]".indexOf(cCharAt) == -1) {
                }
                z = true;
            }
            if (z) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static List a(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static List a(Object... objArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static ThreadFactory a(String str, boolean z) {
        return new ThreadFactoryC1040ac(str, z);
    }

    public static void a(long j, long j2) {
        if ((j2 | 0) < 0 || 0 > j || j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!a(e2)) {
                    throw e2;
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(cr crVar, int i, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jC_ = crVar.a().b_() ? crVar.a().c_() - jNanoTime : Long.MAX_VALUE;
        crVar.a().a(Math.min(jC_, timeUnit.toNanos(i)) + jNanoTime);
        try {
            cb cbVar = new cb();
            while (crVar.a_(cbVar, 8192L) != -1) {
                cbVar.q();
            }
            cs csVarA = crVar.a();
            if (jC_ == Long.MAX_VALUE) {
                csVarA.e_();
                return true;
            }
            csVarA.a(jNanoTime + jC_);
            return true;
        } catch (InterruptedIOException unused) {
            cs csVarA2 = crVar.a();
            if (jC_ == Long.MAX_VALUE) {
                csVarA2.e_();
                return false;
            }
            csVarA2.a(jNanoTime + jC_);
            return false;
        } catch (Throwable th) {
            cs csVarA3 = crVar.a();
            if (jC_ == Long.MAX_VALUE) {
                csVarA3.e_();
            } else {
                csVarA3.a(jNanoTime + jC_);
            }
            throw th;
        }
    }

    public static boolean a(cr crVar, TimeUnit timeUnit) {
        try {
            return a(crVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object[] a(Class cls, Object[] objArr, Object[] objArr2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            int length = objArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    Object obj2 = objArr2[i];
                    if (obj.equals(obj2)) {
                        arrayList.add(obj2);
                        break;
                    }
                    i++;
                }
            }
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, arrayList.size()));
    }

    public static String[] a(String[] strArr, String str) {
        int length = strArr.length + 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length - 1] = str;
        return strArr2;
    }

    public static int b(String str, int i, int i2) {
        while (true) {
            i2--;
            if (i2 < i) {
                return i;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2 + 1;
            }
        }
    }

    public static boolean b(String str) {
        return f.matcher(str).matches();
    }

    public static String c(String str, int i, int i2) {
        int iA = a(str, i, i2);
        return str.substring(iA, b(str, iA, i2));
    }
}
