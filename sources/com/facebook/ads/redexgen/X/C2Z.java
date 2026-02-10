package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.2Z, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2Z {
    public static C2Z A05;
    public static byte[] A06;
    public static final Object A07;
    public final Context A00;
    public final Handler A01;
    public final HashMap<BroadcastReceiver, ArrayList<C2Y>> A04 = new HashMap<>();
    public final HashMap<String, ArrayList<C2Y>> A03 = new HashMap<>();
    public final ArrayList<C2X> A02 = new ArrayList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, -32, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, -32, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE16, -32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -27, Ev3Constants.Opcode.COM_REMOVE, -29, Ev3Constants.Opcode.COM_READ, -34, Ev3Constants.Opcode.COM_WRITEDATA, -27, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, -110, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, -34, Ev3Constants.Opcode.COM_WRITEDATA, -27, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -23, -102, -23, -32, -102, -29, -24, -18, -33, -24, -18, -102, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.TIMER_READ, 27, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, 17, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.WRITE16, -31, -12, -29, -24, -23, -18, -25, -96, -31, -25, -31, -23, -18, -13, -12, -96, -26, -23, -20, -12, -27, -14, -96, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_SET, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MEMORY_WRITE, -19, -17, 0, -11, -5, -6, -3, -5, 14, -1, 1, 9, 12, 19, 9, 6, 25, 6, 29, Ev3Constants.Opcode.OR32, 25, 14, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.READ8, -69, -73, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND};
    }

    static {
        A03();
        A07 = new Object();
    }

    public C2Z(Context context) {
        this.A00 = context;
        final Looper mainLooper = context.getMainLooper();
        this.A01 = new Handler(mainLooper) { // from class: com.facebook.ads.redexgen.X.2W
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    this.A00.A02();
                }
            }
        };
    }

    public static C2Z A00(Context context) {
        C2Z c2z;
        synchronized (A07) {
            if (A05 == null) {
                A05 = new C2Z(context.getApplicationContext());
            }
            c2z = A05;
        }
        return c2z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Incorrect condition in loop: B:12:0x001c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A02() {
        /*
            r8 = this;
        L0:
            java.util.HashMap<android.content.BroadcastReceiver, java.util.ArrayList<com.facebook.ads.redexgen.X.2Y>> r1 = r8.A04
            monitor-enter(r1)
            java.util.ArrayList<com.facebook.ads.redexgen.X.2X> r0 = r8.A02     // Catch: java.lang.Throwable -> L45
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L45
            if (r0 > 0) goto Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L45
            goto L44
        Ld:
            com.facebook.ads.redexgen.X.2X[] r7 = new com.facebook.ads.redexgen.X.C2X[r0]     // Catch: java.lang.Throwable -> L45
            java.util.ArrayList<com.facebook.ads.redexgen.X.2X> r0 = r8.A02     // Catch: java.lang.Throwable -> L45
            r0.toArray(r7)     // Catch: java.lang.Throwable -> L45
            java.util.ArrayList<com.facebook.ads.redexgen.X.2X> r0 = r8.A02     // Catch: java.lang.Throwable -> L45
            r0.clear()     // Catch: java.lang.Throwable -> L45
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L45
            r6 = 0
        L1b:
            int r0 = r7.length
            if (r6 >= r0) goto L0
            r5 = r7[r6]
            java.util.ArrayList<com.facebook.ads.redexgen.X.2Y> r0 = r5.A01
            int r4 = r0.size()
            r3 = 0
        L27:
            if (r3 >= r4) goto L41
            java.util.ArrayList<com.facebook.ads.redexgen.X.2Y> r0 = r5.A01
            java.lang.Object r1 = r0.get(r3)
            com.facebook.ads.redexgen.X.2Y r1 = (com.facebook.ads.redexgen.X.C2Y) r1
            boolean r0 = r1.A01
            if (r0 != 0) goto L3e
            android.content.BroadcastReceiver r2 = r1.A02
            android.content.Context r1 = r8.A00
            android.content.Intent r0 = r5.A00
            r2.onReceive(r1, r0)
        L3e:
            int r3 = r3 + 1
            goto L27
        L41:
            int r6 = r6 + 1
            goto L1b
        L44:
            return
        L45:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C2Z.A02():void");
    }

    public final void A05(BroadcastReceiver broadcastReceiver) {
        synchronized (this.A04) {
            ArrayList<C2Y> arrayListRemove = this.A04.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                C2Y c2y = arrayListRemove.get(size);
                c2y.A01 = true;
                for (int j = 0; j < c2y.A03.countActions(); j++) {
                    String action = c2y.A03.getAction(j);
                    ArrayList<C2Y> arrayList = this.A03.get(action);
                    if (arrayList != null) {
                        int i = arrayList.size();
                        for (int i2 = i - 1; i2 >= 0; i2--) {
                            C2Y c2y2 = arrayList.get(i2);
                            if (c2y2.A02 == broadcastReceiver) {
                                c2y2.A01 = true;
                                arrayList.remove(i2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.A03.remove(action);
                        }
                    }
                }
            }
        }
    }

    public final void A06(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.A04) {
            C2Y c2y = new C2Y(intentFilter, broadcastReceiver);
            ArrayList<C2Y> arrayList = this.A04.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.A04.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c2y);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList<C2Y> arrayList2 = this.A03.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.A03.put(action, arrayList2);
                }
                arrayList2.add(c2y);
            }
        }
    }

    public final boolean A07(Intent intent) {
        String str;
        String scheme;
        synchronized (this.A04) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String scheme2 = intent.getScheme();
            Set<String> categories = intent.getCategories();
            int i = 0;
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                StringBuilder sb = new StringBuilder();
                String type = A01(128, 15, 14);
                sb.append(type);
                sb.append(strResolveTypeIfNeeded);
                String type2 = A01(62, 8, 14);
                sb.append(type2);
                sb.append(scheme2);
                String type3 = A01(51, 11, 42);
                sb.append(type3);
                sb.append(intent);
                sb.toString();
            }
            HashMap<String, ArrayList<C2Y>> map = this.A03;
            String type4 = intent.getAction();
            ArrayList<C2Y> arrayList = map.get(type4);
            if (arrayList != null) {
                if (z) {
                    StringBuilder sb2 = new StringBuilder();
                    String type5 = A01(70, 13, 23);
                    sb2.append(type5);
                    sb2.append(arrayList);
                    sb2.toString();
                }
                ArrayList arrayList2 = null;
                while (i < arrayList.size()) {
                    C2Y c2y = arrayList.get(i);
                    if (z) {
                        StringBuilder sb3 = new StringBuilder();
                        String type6 = A01(104, 24, 48);
                        sb3.append(type6);
                        sb3.append(c2y.A03);
                        sb3.toString();
                    }
                    if (!c2y.A00) {
                        str = strResolveTypeIfNeeded;
                        String type7 = strResolveTypeIfNeeded;
                        int iMatch = c2y.A03.match(action, type7, scheme2, data, categories, A01(83, 21, WorkQueueKt.MASK));
                        if (iMatch >= 0) {
                            if (z) {
                                String str2 = A01(24, 27, 33) + Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c2y);
                            c2y.A00 = true;
                        } else if (z) {
                            if (iMatch == -4) {
                                scheme = A01(149, 8, 74);
                            } else if (iMatch == -3) {
                                scheme = A01(143, 6, 60);
                            } else if (iMatch == -2) {
                                scheme = A01(157, 4, 85);
                            } else if (iMatch != -1) {
                                scheme = A01(165, 14, 6);
                            } else {
                                scheme = A01(161, 4, 89);
                            }
                            String str3 = A01(0, 24, 28) + scheme;
                        }
                    } else if (z) {
                        str = strResolveTypeIfNeeded;
                    } else {
                        str = strResolveTypeIfNeeded;
                    }
                    i++;
                    strResolveTypeIfNeeded = str;
                }
                if (arrayList2 != null) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        ((C2Y) arrayList2.get(i2)).A00 = false;
                    }
                    this.A02.add(new C2X(intent, arrayList2));
                    if (!this.A01.hasMessages(1)) {
                        this.A01.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
