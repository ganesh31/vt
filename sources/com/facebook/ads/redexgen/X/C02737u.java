package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02737u {
    public static AtomicInteger A00;
    public static byte[] A01;
    public static String[] A02 = {"TEIgz1GSUxi0w6HxI", "WqDufwBE7AlvD41n6qdN4YbCXU2LtDad", "95AkSvnB6didgYS0", "q9Pm9O4XheyxpjJIaV85netzFUNpUTJ1", "laKi0sQOm1cRNFPmXQKezZzTFfBBOlTJ", "R9By8R7rHrFXxi8d0eZrOpOQKJFwFXXr", "DNKj97yZe49oXEmfRz7aINNiwqbkjDQZ", "HsAQREGxpVIGFVt11mTJ2r8ajNtMZb1h"};
    public static final Object A03;
    public static final String A04;
    public static final Map<String, Integer> A05;
    public static final Set<String> A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C02757w A01(String str, C7N c7n, Map<String, String> map) {
        C02757w c02757w = null;
        try {
            c02757w = new C02757w(c7n.A08().A01(), c7n.A08().A02(), new C02607g(str, map, true).A02());
            A0C(c02757w, c7n);
            return c02757w;
        } catch (Exception unused) {
            return c02757w;
        }
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static JSONArray A04(C7N c7n, int i) {
        InterfaceC02707r interfaceC02707rA07;
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            try {
                try {
                    if (new File(c7n.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n)).exists()) {
                        fileInputStreamOpenFileInput = c7n.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n));
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null || i == 0) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(line);
                            if (!jSONObject.has(A02(260, 7, 27))) {
                                jSONObject.put(A02(260, 7, 27), String.valueOf(0));
                            }
                            String string = jSONObject.getString(A02(343, 2, 126));
                            if (!A06.contains(string)) {
                                int i2 = jSONObject.getInt(A02(260, 7, 27));
                                if (A05.containsKey(string)) {
                                    jSONObject.put(A02(260, 7, 27), String.valueOf(A05.get(string)));
                                } else {
                                    A0E(string, i2);
                                }
                                jSONArray.put(jSONObject);
                                if (i > 0) {
                                    i--;
                                }
                            }
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                            e = e;
                            interfaceC02707rA07 = c7n.A07();
                            interfaceC02707rA07.A3S(e);
                            return jSONArray;
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                } catch (IOException | JSONException e2) {
                    c7n.A07().A3S(e2);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            e = e3;
                            interfaceC02707rA07 = c7n.A07();
                            interfaceC02707rA07.A3S(e);
                            return jSONArray;
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                }
            } finally {
                if (bufferedReader != null) {
                    try {
                    } catch (IOException e4) {
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void A06() {
        A01 = new byte[]{7, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVE16_F, 1, 28, 3, Ev3Constants.Opcode.MOVE8_8, 28, 6, 29, 7, 22, 1, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVEF_F, 29, 18, Ev3Constants.Opcode.CP_GTEQF, 8, Ev3Constants.Opcode.SELECT8, 24, 25, 16, 25, 8, 25, Ev3Constants.Opcode.SELECT8, 24, 25, 30, 9, 27, Ev3Constants.Opcode.SELECT8, 25, 10, 25, 18, 8, 15, Ev3Constants.Opcode.SELECT8, 26, 21, 16, 25, Ev3Constants.Opcode.CP_NEQ32, 14, Ev3Constants.Opcode.RL8, 35, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ16, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.XOR32, 25, 10, 1, 27, Ev3Constants.Opcode.RL8, 0, 26, 1, 27, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, 26, 11, 6, 10, 1, 12, 10, Ev3Constants.Opcode.OR16, 10, 27, 24, 0, 29, 4, 31, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LT16, 9, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, 28, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, 18, Ev3Constants.Opcode.XOR8, 16, 18, 11, 11, 18, 21, 28, Ev3Constants.Opcode.CP_GTEQF, 24, 20, 9, 9, 14, 11, 15, 30, 31, Ev3Constants.Opcode.CP_GTEQF, 31, 30, 25, 14, 28, Ev3Constants.Opcode.CP_GTEQF, 30, 13, 30, 21, 15, Ev3Constants.Opcode.CP_GTEQF, 23, 18, 21, 30, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 22, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, 22, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQF, 22, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, 22, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, 24, 22, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 22, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, 22, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, 24, Ev3Constants.Opcode.MOVE32_32, 17, 0, 8, 21, 6, 19, 19, 2, 10, 23, 19, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR8, 35, 32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, 29, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, 29, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, 29, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, 29, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, 19, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, 32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0G(C7N c7n) {
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            int i = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    if (new File(c7n.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n)).exists()) {
                        fileInputStreamOpenFileInput = c7n.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n));
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(line);
                            String string = jSONObject.getString(A02(343, 2, 126));
                            if (!A06.contains(string)) {
                                if (A05.containsKey(string)) {
                                    Integer num = A05.get(string);
                                    Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                                    int iA02 = IM.A02(c7n);
                                    if (iA02 <= -1 || numValueOf.intValue() <= iA02 - 1) {
                                        jSONObject.put(A02(260, 7, 27), String.valueOf(numValueOf));
                                        jSONArray.put(jSONObject);
                                    } else {
                                        A0D(string);
                                        i++;
                                    }
                                } else {
                                    jSONArray.put(jSONObject);
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            sb.append(jSONArray.getJSONObject(i2).toString());
                            sb.append('\n');
                        }
                        fileOutputStreamOpenFileOutput = c7n.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n), 0);
                        fileOutputStreamOpenFileOutput.write(sb.toString().getBytes());
                    }
                    A09(c7n, A00(c7n));
                    if (i > 0) {
                        c7n.A07().A9C(A02(271, 10, 103), C02717s.A2V, new C02727t(A02(138, 15, 64), A02(367, 16, 102) + i));
                    }
                    return true;
                } finally {
                    if (0 != 0) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                            c7n.A07().A3S(e);
                            A06.clear();
                            A05.clear();
                        }
                    }
                    if (0 != 0) {
                        inputStreamReader.close();
                    }
                    if (0 != 0) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (0 != 0) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    A06.clear();
                    A05.clear();
                }
            } catch (IOException | JSONException e2) {
                c7n.A07().A3S(e2);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        c7n.A07().A3S(e3);
                        A06.clear();
                        A05.clear();
                        return false;
                    }
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
                A06.clear();
                A05.clear();
                return false;
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f3 A[Catch: IOException -> 0x0201, all -> 0x024b, TryCatch #5 {IOException -> 0x0201, blocks: (B:94:0x01e4, B:96:0x01e9, B:98:0x01ee, B:100:0x01f3, B:102:0x01f8, B:104:0x01fd), top: B:141:0x01e4, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8 A[Catch: IOException -> 0x0201, all -> 0x024b, TryCatch #5 {IOException -> 0x0201, blocks: (B:94:0x01e4, B:96:0x01e9, B:98:0x01ee, B:100:0x01f3, B:102:0x01f8, B:104:0x01fd), top: B:141:0x01e4, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fd A[Catch: IOException -> 0x0201, all -> 0x024b, TRY_LEAVE, TryCatch #5 {IOException -> 0x0201, blocks: (B:94:0x01e4, B:96:0x01e9, B:98:0x01ee, B:100:0x01f3, B:102:0x01f8, B:104:0x01fd), top: B:141:0x01e4, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0220 A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0225 A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022a A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x022f A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0234 A[Catch: IOException -> 0x0238, all -> 0x024b, TRY_LEAVE, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x005b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e9 A[Catch: IOException -> 0x0201, all -> 0x024b, TryCatch #5 {IOException -> 0x0201, blocks: (B:94:0x01e4, B:96:0x01e9, B:98:0x01ee, B:100:0x01f3, B:102:0x01f8, B:104:0x01fd), top: B:141:0x01e4, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ee A[Catch: IOException -> 0x0201, all -> 0x024b, TryCatch #5 {IOException -> 0x0201, blocks: (B:94:0x01e4, B:96:0x01e9, B:98:0x01ee, B:100:0x01f3, B:102:0x01f8, B:104:0x01fd), top: B:141:0x01e4, outer: #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0H(com.facebook.ads.redexgen.X.C7N r17) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C02737u.A0H(com.facebook.ads.redexgen.X.7N):boolean");
    }

    static {
        A06();
        A04 = C02737u.class.getName();
        A03 = new Object();
        A06 = Collections.synchronizedSet(new HashSet());
        A05 = Collections.synchronizedMap(new HashMap());
        A00 = new AtomicInteger();
    }

    public static int A00(Context context) {
        return context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) - A06.size();
    }

    public static JSONArray A03(C7N c7n) {
        return A04(c7n, -1);
    }

    public static JSONObject A05(C02757w c02757w) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(A02(343, 2, 126), UUID.randomUUID().toString());
        jSONObject.put(A02(ErrorMessages.ERROR_NXT_INVALID_FILE_NAME, 4, 93), c02757w.A03());
        jSONObject.put(A02(402, 4, WorkQueueKt.MASK), LC.A02(c02757w.A01()));
        jSONObject.put(A02(355, 12, 71), LC.A02(c02757w.A00()));
        jSONObject.put(A02(345, 10, 113), c02757w.A02());
        jSONObject.put(A02(267, 4, 64), c02757w.A04() != null ? new JSONObject(c02757w.A04()) : new JSONObject());
        jSONObject.put(A02(260, 7, 27), String.valueOf(0));
        return jSONObject;
    }

    public static void A07(Context context) {
        synchronized (A03) {
            File debugFile = new File(context.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), context));
            if (debugFile.exists()) {
                debugFile.delete();
            }
            A09(context, 0);
            A06.clear();
            A05.clear();
        }
    }

    public static void A08(Context context) {
        A09(context, context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) + 1);
    }

    public static void A09(Context context, int i) {
        int i2 = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (i >= 0) {
            i2 = i;
        }
        editorEdit.putInt(A02(75, 10, 19), i2).apply();
    }

    public static void A0A(C7N c7n, String str) {
        File file = new File(c7n.getFilesDir(), str);
        if (file.exists() && !file.delete()) {
            c7n.A07().A3S(new RuntimeException(A02(47, 18, 49)));
        }
    }

    public static void A0B(C0895Xb c0895Xb, String str) {
        Integer num = A05.get(str);
        if (num == null) {
            if (c0895Xb.A04().A8f()) {
                Log.e(A04, A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 66, 74));
            }
            num = 0;
        } else {
            A05.remove(str);
        }
        Map<String, Integer> map = A05;
        Integer attempt = Integer.valueOf(num.intValue() + 1);
        map.put(str, attempt);
    }

    public static void A0C(C02757w c02757w, C7N c7n) {
        if (c02757w != null && c7n != null) {
            synchronized (A03) {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n);
                    File file = new File(c7n.getFilesDir(), processSpecificName);
                    if (file.exists()) {
                        int iA07 = IM.A07(c7n);
                        long length = file.length();
                        if (iA07 > 0 && length > iA07) {
                            boolean zDelete = file.delete();
                            A09(c7n, 0);
                            A06.clear();
                            A05.clear();
                            if (zDelete) {
                                Map<String, String> mapA4W = c7n.A03().A4W();
                                mapA4W.put(A02(383, 7, 62), A02(271, 10, 103));
                                mapA4W.put(A02(390, 12, 68), String.valueOf(ErrorMessages.ERROR_ILLEGAL_DATE));
                                A01(A02(102, 36, 51) + length + A02(1, 15, 15) + A00.getAndIncrement(), c7n, mapA4W);
                                return;
                            }
                            Log.e(A02(85, 17, 19), A02(16, 31, 0));
                        }
                    }
                    JSONObject jSONObjectA05 = A05(c02757w);
                    FileOutputStream outputStream = c7n.openFileOutput(processSpecificName, 32768);
                    outputStream.write((jSONObjectA05.toString() + A02(0, 1, 113)).getBytes());
                    outputStream.close();
                    A08(c7n);
                } catch (Exception e) {
                    c7n.A07().A3S(e);
                }
            }
        }
    }

    public static void A0D(String str) {
        A05.remove(str);
        A06.add(str);
    }

    public static void A0E(String str, int i) {
        if (!A06.contains(str)) {
            boolean zContainsKey = A05.containsKey(str);
            if (A02[7].charAt(23) == 'F') {
                throw new RuntimeException();
            }
            A02[6] = "rEqe91lv7lznGuMpeMm8YlOivWfc8wjs";
            if (zContainsKey) {
                A05.remove(str);
            }
            A05.put(str, Integer.valueOf(i));
            return;
        }
        throw new RuntimeException(A02(290, 53, 65));
    }

    public static boolean A0F(C7N c7n) {
        if (IM.A0O(c7n)) {
            return A0H(c7n);
        }
        boolean zA0G = A0G(c7n);
        String[] strArr = A02;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "3ABJ1YchwKShiC4YrWnTlA0erUDCQvCN";
        strArr2[1] = "wuaZskSkctYpKQ1vHIoiu3NDqUJM9HRQ";
        return zA0G;
    }

    public static boolean A0I(String str) {
        return A06.contains(str) || A05.containsKey(str);
    }
}
