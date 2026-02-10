package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: assets/audience_network.dex */
public final class KG {
    public static byte[] A00;
    public static String[] A01 = {"R2O7PMYP6nkOeNui3I4WlXx4fu7rpRKA", "y", "n9RLgUbY6qPVyxnn4C2MCNq6tOX6tKMu", "KtI8XvYnNiAs4lVQz", "VIjGruAAxxfbDEfj8", "jnPluIPOifq7BY1vqnqKLiUetY3DHsfM", "J5aiTqmsNT2689NKU", "zCaDldCe0EtEl2h3W"};
    public static final Package A02;
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public static final Set<C0896Xc> A06;
    public static final AtomicReference<KP> A07;
    public static final AtomicReference<KR> A08;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{-68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, -27, -19, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, -19, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, -19, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, -19, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_GET, -25, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READ_US, -105, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP2, -127, 127, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.UI_DRAW, -105, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.OUTPUT_RESET, -75, -72, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_GET, -57, -75, Ev3Constants.Opcode.READ32, -71, -72, Ev3Constants.Opcode.COM_GET, -57, Ev3Constants.Opcode.READ8, -75, Ev3Constants.Opcode.READ8, -71, Ev3Constants.Opcode.COM_GET, -72, -75, Ev3Constants.Opcode.READ8, -75, -33, -19, 2, -15, -16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -1, 0, -19, 0, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -18, 1, -6, -16, -8, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -11, -1, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -15, -7, -4, 0, 5, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -57, Ev3Constants.Opcode.FILENAME, -69, -66, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -69, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -71, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY, -68, -72, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0A(Intent intent, Set<String> set) {
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        String string = data.toString();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (string.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    static {
        A07();
        A02 = KG.class.getPackage();
        A04 = A02 + A06(40, 22, 98);
        A03 = A02 + A06(0, 19, 124);
        A05 = A02 + A06(19, 21, 38);
        A06 = Collections.newSetFromMap(new WeakHashMap());
        A07 = new AtomicReference<>();
        A08 = new AtomicReference<>();
    }

    public static Intent A00(Intent intent) {
        Intent intentCloneFilter = intent.cloneFilter();
        intentCloneFilter.setFlags(intent.getFlags());
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(intent.getExtras());
        intentCloneFilter.putExtra(A05, parcelObtain.marshall());
        parcelObtain.recycle();
        return intentCloneFilter;
    }

    public static Intent A01(Intent intent, ClassLoader classLoader) {
        Intent intentCloneFilter = intent.cloneFilter();
        intentCloneFilter.setFlags(intent.getFlags());
        Bundle audienceNetworkActivityBundle = new Bundle();
        Parcel parcelObtain = Parcel.obtain();
        byte[] byteArrayExtra = intent.getByteArrayExtra(A05);
        if (byteArrayExtra != null) {
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            audienceNetworkActivityBundle = parcelObtain.readBundle(classLoader);
            parcelObtain.recycle();
        }
        intentCloneFilter.putExtras(audienceNetworkActivityBundle);
        return intentCloneFilter;
    }

    public static Bundle A02(Bundle bundle, ClassLoader classLoader) {
        Parcel parcelObtain = Parcel.obtain();
        byte[] byteArray = bundle.getByteArray(A04);
        if (byteArray != null) {
            parcelObtain.unmarshall(byteArray, 0, byteArray.length);
            parcelObtain.setDataPosition(0);
            Bundle bundle2 = parcelObtain.readBundle(classLoader);
            parcelObtain.recycle();
            String[] strArr = A01;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "08vXapB5qdF8q1e2g";
            strArr2[3] = "bPV7EQI3jYdBWJzP2";
            return bundle2;
        }
        throw new IllegalStateException(A06(62, 28, 122));
    }

    @Nullable
    public static C0896Xc A03(Intent intent) {
        String stringExtra = intent.getStringExtra(A03);
        if (stringExtra != null) {
            for (C0896Xc c0896Xc : A06) {
                String adId = c0896Xc.A0E().getId();
                if (stringExtra.equals(adId)) {
                    return c0896Xc;
                }
            }
            return null;
        }
        return null;
    }

    public static AdActivityIntent A04(C0896Xc c0896Xc) {
        AdActivityIntent adActivityIntent = new AdActivityIntent(c0896Xc.getApplicationContext(), A05());
        adActivityIntent.putExtra(A03, c0896Xc.A0E().getId());
        A06.add(c0896Xc);
        return adActivityIntent;
    }

    public static Class A05() {
        if (A01[1].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[4] = "4NnM5dRGBMW0KGxzs";
        strArr[3] = "N6FCbEqQMIqNBYuck";
        return AudienceNetworkActivity.class;
    }

    public static void A08(Bundle bundle, Bundle bundle2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle2);
        bundle.putByteArray(A04, parcelObtain.marshall());
        parcelObtain.recycle();
    }

    public static void A09(C0896Xc c0896Xc, AdActivityIntent adActivityIntent) throws KE {
        Context launchContext;
        Context applicationContext = c0896Xc.getApplicationContext();
        if (IK.A1u(c0896Xc) && (launchContext = c0896Xc.A0D()) != null) {
            applicationContext = launchContext;
            if ((adActivityIntent.getFlags() & Declaration.IS_DYNAMIC) == 268435456) {
                adActivityIntent.setFlags(adActivityIntent.getFlags() ^ Declaration.IS_DYNAMIC);
            }
        }
        try {
            applicationContext.startActivity(A00(adActivityIntent));
        } catch (ActivityNotFoundException e) {
            throw new KE(e);
        }
    }

    public static boolean A0B(C0896Xc c0896Xc, Intent intent) throws KE {
        KP externalActivityLauncher = A07.get();
        return A0D(c0896Xc, intent, externalActivityLauncher);
    }

    public static boolean A0C(C0896Xc c0896Xc, Intent intent) throws KE {
        KP kp = A07.get();
        if (kp == null || c0896Xc.A0D() == null) {
            return false;
        }
        String strA0B = c0896Xc.A0B();
        try {
            Activity activityA0D = c0896Xc.A0D();
            if (strA0B == null) {
                strA0B = A06(0, 0, 81);
            }
            return kp.startActivityForResult(intent, 0, activityA0D, strA0B);
        } catch (ActivityNotFoundException e) {
            throw new KE(e);
        } catch (Exception e2) {
            c0896Xc.A07().A9C(A06(90, 8, 64), C02717s.A07, new C02727t(e2));
            return false;
        }
    }

    @VisibleForTesting
    public static boolean A0D(C0896Xc c0896Xc, Intent intent, @Nullable KP kp) throws KE {
        if (A0A(intent, IK.A0X(c0896Xc))) {
            return false;
        }
        Context context = c0896Xc;
        String[] strArr = A01;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A01[1] = "W";
        Context startContext = c0896Xc.A0D();
        if (startContext != null) {
            context = startContext;
        } else {
            intent.addFlags(Declaration.IS_DYNAMIC);
        }
        if (kp != null && !A0A(intent, IK.A0Z(c0896Xc))) {
            String strA0B = c0896Xc.A0B();
            if (strA0B == null) {
                try {
                    strA0B = A06(0, 0, 81);
                } catch (ActivityNotFoundException e) {
                    throw new KE(e);
                } catch (Exception e2) {
                    c0896Xc.A07().A9C(A06(90, 8, 64), C02717s.A08, new C02727t(e2));
                    return false;
                }
            }
            return kp.startActivity(context, intent, strA0B);
        }
        try {
            context.startActivity(intent);
            String[] strArr2 = A01;
            if (strArr2[6].length() != strArr2[7].length()) {
                return true;
            }
            String[] strArr3 = A01;
            strArr3[2] = "WDCv4eIjUMWn9vBjM5X6LVautGW56wKG";
            strArr3[0] = "ucZAZ4xNymzGZ0fLzzKXI63vhQI9uDah";
            return true;
        } catch (ActivityNotFoundException e3) {
            throw new KE(e3);
        }
    }

    public static boolean A0E(C0896Xc c0896Xc, Uri uri, String str) throws ActivityNotFoundException {
        KR onsiteUriHandler = A08.get();
        return A0F(c0896Xc, uri, str, onsiteUriHandler);
    }

    @VisibleForTesting
    public static boolean A0F(C0896Xc c0896Xc, Uri uri, String str, @Nullable KR kr) throws ActivityNotFoundException {
        if (kr == null || c0896Xc.A0D() == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString(A06(98, 15, 59), str);
        return kr.handleUriForResult(c0896Xc, uri.toString(), bundle, null, 0, c0896Xc.A0D());
    }
}
