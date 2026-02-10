package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.bytecode.ClassType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class IK {
    public static IK A01;
    public static byte[] A02;
    public static String[] A03 = {"lby1W0wNbQrJZLPqMH4DTOw3yxUdqdf", "kgmV30Pytio8Y45c0SmevPSfJ", "GuqAlZnTPhAyqf6xpABukX78gW1eK", "0NViSQPmvGXLcgxETt4LuQqf8msO5qX", "Lug9XUXTwCkms8e17b8k", "9KOEFfUvG6glq1MfonBkT6Lvp1EWxJyS", "tUrZTe4M4NOwFWRIXhIm4QJOvCAxV", "2InOXM9Ds0dFubkAVSo31GYyY3vE8A8q"};
    public static final String[] A04;
    public static final String[] A05;
    public final SharedPreferences A00;

    public static String A0Q(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[5].charAt(10) != 'g') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[3] = "rwxiKY1yX8M1uCycGOqUPfCL86zZ3gS";
            strArr[0] = "P38LhqS18Cw18aUWRDVsuYtPAT7MPJu";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 46);
            i4++;
        }
    }

    public static void A0b() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ8, 3, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND16, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, 19, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECTF, 19, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, 19, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, 19, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, 19, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, 19, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, 29, 6, 17, 25, 8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, 0, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, 43, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.STRINGS, 12, 10, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, 127, Ev3Constants.Opcode.OR32, 32, 32, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, 28, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_8, 28, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, 28, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, 28, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 28, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, 25, 27, 27, 17, 28, 29, 22, 12, 25, 20, 39, 27, 20, 17, 27, 19, 11, 39, 27, 23, 22, 30, 17, 31, Ev3Constants.Opcode.CP_LTEQ32, 12, 15, 23, 39, 11, 12, 29, 8, 39, 27, 23, 22, 30, 17, 10, 21, 39, 26, 13, 12, 12, 23, 22, 39, 12, 29, 0, 12, 3, 1, 1, 11, 6, 7, 12, 22, 3, 14, Ev3Constants.Opcode.MOVEF_16, 1, 14, 11, 1, 9, 17, Ev3Constants.Opcode.MOVEF_16, 1, 13, 12, 4, 11, 5, Ev3Constants.Opcode.CP_EQ8, 22, 21, 13, Ev3Constants.Opcode.MOVEF_16, 17, 22, 7, 18, Ev3Constants.Opcode.MOVEF_16, 1, 13, 12, 4, 11, 16, 15, 3, 22, 11, 13, 12, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, 11, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, 30, 28, 28, 22, 27, 26, 17, 11, 30, 19, 32, 28, 19, 22, 28, 20, 12, 32, 28, 16, 17, 25, 22, 24, Ev3Constants.Opcode.CP_NEQ16, 11, 8, 16, 32, 12, 11, 26, 15, 32, 28, 16, 17, 25, 22, 13, 18, 30, 11, 22, 16, 17, 32, 11, 22, 11, 19, 26, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.SYSTEM, 23, 18, 24, 1, Ev3Constants.Opcode.XOR16, 23, 21, 21, 19, 6, 2, 23, 20, 26, 19, Ev3Constants.Opcode.XOR16, 5, 2, 23, 21, 29, 2, 4, 23, 21, 19, Ev3Constants.Opcode.XOR16, 26, 19, 24, 17, 2, 30, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR16, 1, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, 1, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, 1, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, 127, 31, 26, 16, 9, Ev3Constants.Opcode.OR16, 31, 16, 26, 12, 17, 23, 26, Ev3Constants.Opcode.OR16, 31, 16, 12, Ev3Constants.Opcode.OR16, 26, 27, 10, 27, 29, 10, 17, 12, Ev3Constants.Opcode.OR16, 27, 16, 31, 28, 18, 27, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, 16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, 43, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.AND32, 43, 16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_16, 16, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, 32, Ev3Constants.Opcode.MOVEF_16, 16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, 16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, 0, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, 0, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, 0, Ev3Constants.Opcode.MOVE32_32, 39, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, 0, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, 43, Ev3Constants.Opcode.RL8, 0, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, 39, 0, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, 127, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, 31, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, 31, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, 35, 43, 31, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND16, 31, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, 31, 39, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, 31, 35, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 5, 0, 10, 19, Ev3Constants.Opcode.MOVE32_F, 5, 10, 0, 22, 11, 13, 0, Ev3Constants.Opcode.MOVE32_F, 6, 29, 20, 5, 23, 23, Ev3Constants.Opcode.MOVE32_F, 20, 5, 7, 15, 5, 3, 1, Ev3Constants.Opcode.MOVE32_F, 0, 1, 16, 1, 7, 16, 13, 11, 10, Ev3Constants.Opcode.MOVE32_F, 2, 11, 22, Ev3Constants.Opcode.MOVE32_F, 0, 1, 1, 20, 8, 13, 10, 15, 23, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, 127, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, 127, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQF, 28, 25, 19, 10, Ev3Constants.Opcode.OR32, 28, 19, 25, 15, 18, 20, 25, Ev3Constants.Opcode.OR32, 30, 28, 30, 21, 24, Ev3Constants.Opcode.OR32, 16, 18, 25, 8, 17, 24, Ev3Constants.Opcode.OR32, 15, 24, 9, 15, 4, Ev3Constants.Opcode.OR32, 17, 20, 16, 20, 9, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, 
        Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR16, 9, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, 9, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_F, 9, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, 32, Ev3Constants.Opcode.MOVE8_F, 9, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ8, 12, 9, 3, 26, Ev3Constants.Opcode.MOVE8_32, 12, 3, 9, 31, 2, 4, 9, Ev3Constants.Opcode.MOVE8_32, 11, 12, 4, 1, Ev3Constants.Opcode.MOVE8_32, 12, 9, Ev3Constants.Opcode.MOVE8_32, 1, 2, 12, 9, Ev3Constants.Opcode.MOVE8_32, 2, 3, Ev3Constants.Opcode.MOVE8_32, 9, 4, 30, 6, Ev3Constants.Opcode.MOVE8_32, 8, 31, 31, 2, 31, 30, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LT32, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 10, 15, 5, 28, Ev3Constants.Opcode.MOVE16_8, 10, 5, 15, 25, 4, 2, 15, Ev3Constants.Opcode.MOVE16_8, 3, 2, 15, 14, Ev3Constants.Opcode.MOVE16_8, 29, 2, 15, 14, 4, 27, 25, 4, 12, 25, 14, 24, 24, Ev3Constants.Opcode.MOVE16_8, 10, 5, 2, 6, 10, 31, 2, 4, 5, 21, 16, 26, 3, 43, 21, 26, 16, 6, 27, 29, 16, 43, 29, 25, 21, 19, 17, 43, 23, 21, 23, 28, 17, 43, 7, 0, 27, 6, 17, 43, 22, 13, 0, 17, 43, 23, 27, 1, 26, 0, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTEQ8, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SYSTEM, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_16, 21, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.RL32, 21, 39, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, 21, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, 20, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, 6, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, 6, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE8_32, 6, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, 6, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, 6, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 6, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR32, 10, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_16, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, 10, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVEF_32, 10, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, 32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR16, 10, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.OR16, 10, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, 14, 11, 1, 24, Ev3Constants.Opcode.MOVE8_8, 14, 1, 11, 29, 0, 6, 11, Ev3Constants.Opcode.MOVE8_8, 0, 27, 28, 3, Ev3Constants.Opcode.MOVE8_8, 10, 1, 14, 13, 3, 10, 11, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, 4, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, 4, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, 4, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, 4, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, 4, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, 4, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, 4, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, 29, 35, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, 29, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE8_16, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, 29, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, 29, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, 39, 35, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, 29, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_F, 19, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 19, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.MOVE32_16, 32, Ev3Constants.Opcode.XOR8, 19, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, 19, 32, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, 7, 2, 8, 17, Ev3Constants.Opcode.MOVE32_16, 7, 8, 2, 20, 9, 15, 2, Ev3Constants.Opcode.MOVE32_16, 21, 14, 9, 19, 10, 2, Ev3Constants.Opcode.MOVE32_16, 
        15, 8, 15, 18, Ev3Constants.Opcode.MOVE32_16, 19, 8, 21, 13, 15, 22, 22, 7, 4, 10, 3, Ev3Constants.Opcode.MOVE32_16, 21, 3, 5, 9, 8, 2, 21, Ev3Constants.Opcode.MOVE32_16, 5, 9, 11, 22, 10, 3, 18, 3, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_F, 23, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, 23, Ev3Constants.Opcode.MOVE32_F, 32, 39, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL8, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND32, 43, 32, 23, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, 23, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, 23, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 23, 39, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT32, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ32, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, 127, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQ8, 21, 16, 26, 3, 43, 21, 26, 16, 6, 27, 29, 16, 43, 1, 7, 17, 43, 23, 21, 23, 28, 17, 43, 25, 27, 16, 1, 24, 17, 43, 18, 27, 6, 43, 29, 25, 21, 19, 17, 7, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND16, 13, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_32, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, 13, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, 13, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, 13, 39, 32, Ev3Constants.Opcode.MOVEF_32, 13, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, 29, 35, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, 39, Ev3Constants.Opcode.MOVE16_32, 29, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, 29, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.AND8, 43, 39, Ev3Constants.Opcode.AND32, 26, 31, 21, 12, Ev3Constants.Opcode.AND8, 25, 26, 21, 21, 30, 9, Ev3Constants.Opcode.AND8, 21, 20, 15, 18, 29, 2, Ev3Constants.Opcode.AND8, 26, 31, Ev3Constants.Opcode.AND8, 23, 20, 26, 31, 30, 31, Ev3Constants.Opcode.AND8, 20, 21, Ev3Constants.Opcode.AND8, 26, 8, 8, 30, 15, 8, Ev3Constants.Opcode.AND8, 23, 20, 26, 31, 30, 31, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR32, 10, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, 10, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, 27, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_F, 27, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, 39, 43, Ev3Constants.Opcode.XOR32, 32, 27, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, 27, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, 4, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, 4, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, 4, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, 4, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, 4, 43, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.MOVE32_16, 17, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, 17, Ev3Constants.Opcode.OR32, 43, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, 17, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, 17, Ev3Constants.Opcode.MOVEF_16, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.XOR32, 17, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, 32, 32, 43, Ev3Constants.Opcode.OR32, 17, 39, 35, Ev3Constants.Opcode.MOVEF_32, 10, 15, 5, 28, Ev3Constants.Opcode.MOVE16_8, 14, 5, 10, 9, 7, 14, Ev3Constants.Opcode.MOVE16_8, 10, 30, 31, 4, Ev3Constants.Opcode.MOVE16_8, 15, 14, 24, 31, 25, 4, 18, Ev3Constants.Opcode.MOVE16_8, 7, 14, 10, 0, 24, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQF, 127, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT16, 127, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, 127, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, 127, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT32, 24, 29, 23, 14, Ev3Constants.Opcode.AND32, 28, 23, 24, 27, 21, 28, Ev3Constants.Opcode.AND32, 28, 1, 22, 9, 21, 24, 0, 28, 11, Ev3Constants.Opcode.AND32, 26, 24, 26, 17, 28, 13, 8, 2, 27, Ev3Constants.Opcode.MOVE8_F, 9, 2, 13, 14, 0, 9, Ev3Constants.Opcode.MOVE8_F, 9, 20, 3, 28, 0, 13, 21, 9, 30, Ev3Constants.Opcode.MOVE8_F, 15, 13, 15, 4, 9, Ev3Constants.Opcode.MOVE8_F, 10, 3, 30, Ev3Constants.Opcode.MOVE8_F, 8, 31, 0, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQ32, 30, 27, 30, 20, 13, Ev3Constants.Opcode.AND16, 31, 20, 27, 24, 22, 31, Ev3Constants.Opcode.AND16, 28, 15, 20, 20, 31, 22, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, 15, 10, 0, 25, Ev3Constants.Opcode.MOVE8_16, 11, 0, 15, 12, 2, 11, Ev3Constants.Opcode.MOVE8_16, 28, 15, 9, 11, Ev3Constants.Opcode.MOVE8_16, 29, 6, 15, 5, 11, 20, 17, 27, 2, Ev3Constants.Opcode.XOR32, 16, 27, 20, 23, 25, 16, Ev3Constants.Opcode.XOR32, 6, 12, 27, 22, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ16, 127, Ev3Constants.Opcode.JR_LTEQ8, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_16, 21, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, 21, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, 35, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, 21, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, 21, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, 43, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, 21, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, 6, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, 6, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, 6, 
        Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, 6, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, 6, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.CP_NEQF, 127, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, 10, 15, 5, 28, Ev3Constants.Opcode.MOVE16_8, 2, 5, 31, Ev3Constants.Opcode.MOVE16_8, 2, 6, 10, 12, 14, Ev3Constants.Opcode.MOVE16_8, 10, 24, Ev3Constants.Opcode.MOVE16_8, 8, 31, 10, Ev3Constants.Opcode.MOVE16_8, 14, 5, 10, 9, 7, 14, 15, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, 0, 5, 15, 22, Ev3Constants.Opcode.MOVEF_32, 8, 15, 21, Ev3Constants.Opcode.MOVEF_32, 19, 23, Ev3Constants.Opcode.MOVEF_32, 23, 8, 5, 4, 14, Ev3Constants.Opcode.MOVEF_32, 0, 18, Ev3Constants.Opcode.MOVEF_32, 2, 21, 0, Ev3Constants.Opcode.MOVEF_32, 4, 15, 0, 3, 13, 4, 5, 23, 18, 24, 1, Ev3Constants.Opcode.XOR16, 31, 24, 2, 19, 4, 5, 2, 31, 2, 31, 23, 26, Ev3Constants.Opcode.XOR16, 24, 19, 1, Ev3Constants.Opcode.XOR16, 31, 27, 23, 17, 19, Ev3Constants.Opcode.XOR16, 18, 19, 5, 31, 17, 24, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR32, 10, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, 10, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND32, 10, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_32, 43, 3, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, 3, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_F, 3, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, 3, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, 4, Ev3Constants.Opcode.MOVE16_8, 43, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_16, 4, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_16, 4, Ev3Constants.Opcode.MOVE32_32, 43, 43, 4, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, 28, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 28, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 28, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, 28, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 28, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, 28, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, 25, 28, 22, 15, 39, 8, 20, 25, 1, 25, 26, 20, 29, 11, 39, 20, 23, 31, 31, 17, 22, 31, 39, 29, 22, 25, 26, 20, 29, 28, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, 35, Ev3Constants.Opcode.MOVE32_32, 18, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, 18, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_32, 18, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_32, 30, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, 32, Ev3Constants.Opcode.AND16, 30, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.RL16, 30, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR32, 30, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ16, 127, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, 28, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, 28, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 28, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, 28, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.XOR8, 10, 15, 5, 28, Ev3Constants.Opcode.MOVE16_8, 27, 30, 25, 12, 14, Ev3Constants.Opcode.MOVE16_8, 4, 5, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.MOVE16_8, 25, 14, 24, 27, 4, 5, 24, 14, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, 16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, 16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, 16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, 16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, 16, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, 1, 4, 14, 23, Ev3Constants.Opcode.MOVEF_F, 18, 22, Ev3Constants.Opcode.MOVEF_F, 2, 21, 6, 6, 5, 18, Ev3Constants.Opcode.MOVEF_F, 3, 8, 5, 3, 11, Ev3Constants.Opcode.MOVEF_F, 5, 14, 1, 2, 12, 5, 4, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR32, 10, 39, 35, 10, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, 10, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, 10, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 12, 9, 3, 26, Ev3Constants.Opcode.MOVE8_32, 30, 8, 25, Ev3Constants.Opcode.MOVE8_32, 25, 8, 21, 25, Ev3Constants.Opcode.MOVE8_32, 14, 2, 1, 2, 31, Ev3Constants.Opcode.MOVE8_32, 9, 20, 3, 12, 0, 4, 14, 12, 1, 1, 20, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR16, 9, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, 9, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, 9, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, 9, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_16, 9, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 9, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQF, 3, 6, 12, 21, Ev3Constants.Opcode.MOVEF_16, 17, 10, 13, 23, 
        14, 6, Ev3Constants.Opcode.MOVEF_16, 11, 12, 1, 16, 7, 15, 7, 12, 22, Ev3Constants.Opcode.MOVEF_16, 16, 7, 22, 16, 27, Ev3Constants.Opcode.MOVEF_16, 1, 13, 23, 12, 22, 7, 16, Ev3Constants.Opcode.MOVEF_16, 13, 12, Ev3Constants.Opcode.MOVEF_16, 7, 15, 18, 22, 27, Ev3Constants.Opcode.MOVEF_16, 16, 7, 17, 18, 13, 12, 17, 7, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_F, 31, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND8, 31, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, 31, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, 31, 35, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, 31, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT16, 7, 2, 8, 17, Ev3Constants.Opcode.MOVE32_16, 21, 14, 9, 19, 10, 2, Ev3Constants.Opcode.MOVE32_16, 22, 20, 3, 5, 9, 11, 22, 19, 18, 3, Ev3Constants.Opcode.MOVE32_16, 4, 15, 2, 2, 3, 20, Ev3Constants.Opcode.MOVE32_16, 18, 9, 13, 3, 8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_LT16, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.MEMORY_WRITE, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16, 29, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, 29, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.MOVE8_8, 29, 35, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LTEQ8, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ8, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, 32, 8, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, 35, Ev3Constants.Opcode.MOVE8_32, 8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_32, 8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.AND8, 8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, 8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, 12, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.MOVE16_32, 12, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, 12, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 12, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 12, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, 35, 11, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.MOVE8_16, 11, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, 11, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, 11, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, 11, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, 11, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.MEMORY_WRITE, 30, 27, 17, 8, 32, 10, 12, 26, 32, 12, 26, 28, 10, 13, 26, 32, 10, 13, 22, 32, 15, 30, 13, 12, 26, 13, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, 28, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 39, 28, 32, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, 28, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 39, 31, 11, 10, 17, 12, 17, 10, 31, 10, 27, Ev3Constants.Opcode.OR16, 26, 23, 13, 31, 28, 18, 27, 26, 25, 13, 12, 23, 10, 23, 12, 25, 12, 29, 39, 29, 22, 25, 26, 20, 29, 28, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, 20, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, 20, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, 20, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, 24, 15, 25, 30, 24, 3, 9, 30, 15, 14, Ev3Constants.Opcode.MOVE16_16, 14, 11, 30, 11, Ev3Constants.Opcode.MOVE16_16, 26, 24, 5, 9, 15, 25, 25, 3, 4, 13, Ev3Constants.Opcode.MOVE16_16, 9, 5, 7, 8, 3, 4, 11, 30, 3, 5, 4, 25, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE};
    }

    static {
        A0b();
        A04 = new String[0];
        A05 = new String[]{A0Q(86, 5, 14), A0Q(65, 9, 115), A0Q(74, 12, 88)};
    }

    public IK(Context context) {
        this.A00 = context.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A0Q(4750, 31, 38), context), 0);
    }

    public static float A00(Context context) {
        return A0P(context).A01(A0Q(2486, 39, 117), 0.98f);
    }

    private final float A01(String str, float f) throws NumberFormatException {
        String string = this.A00.getString(str, String.valueOf(f));
        if (string != null) {
            try {
                String value = A0Q(4818, 4, 50);
                if (string.equals(value)) {
                    return f;
                }
                f = Float.parseFloat(string);
                return f;
            } catch (NumberFormatException unused) {
                return f;
            }
        }
        return f;
    }

    public static int A02(Context context) {
        return A0P(context).A2I(A0Q(ErrorMessages.ERROR_NXT_CANNOT_DETECT_COLOR, 33, 88), 100);
    }

    public static int A03(Context context) {
        return A0P(context).A2I(A0Q(2346, 33, 13), 0);
    }

    public static int A04(Context context) {
        return A0P(context).A2I(A0Q(2459, 27, 24), -1);
    }

    public static int A05(Context context) {
        return A0P(context).A2I(A0Q(799, 37, 83), 3);
    }

    public static int A06(Context context) {
        return A0P(context).A2I(A0Q(4732, 18, 4), 0);
    }

    public static int A07(Context context) {
        return A0P(context).A2I(A0Q(545, 36, 97), 3000);
    }

    public static int A08(Context context) {
        return A0P(context).A2I(A0Q(1498, 50, 51), 30000);
    }

    public static int A09(Context context) {
        return A0P(context).A2I(A0Q(1592, 40, 25), 3);
    }

    public static int A0A(Context context) {
        return A0P(context).A2I(A0Q(1548, 44, 119), 8000);
    }

    public static int A0B(Context context) {
        return A0P(context).A2I(A0Q(1632, 48, 20), 100);
    }

    public static int A0C(Context context) {
        return A0P(context).A2I(A0Q(1680, 39, 123), 60000);
    }

    public static int A0D(Context context) {
        return A0P(context).A2I(A0Q(3222, 38, 60), 225);
    }

    public static int A0E(Context context) {
        return A0P(context).A2I(A0Q(1267, 41, 90), ClassType.JDK_1_4_VERSION);
    }

    public static int A0F(Context context) {
        return A0P(context).A2I(A0Q(4781, 37, 101), -1);
    }

    public static int A0G(Context context) {
        return A0P(context).A2I(A0Q(3391, 32, 54), 2000);
    }

    public static int A0H(Context context) {
        return A0P(context).A2I(A0Q(371, 46, 43), -1);
    }

    public static int A0I(Context context) {
        return A0P(context).A2I(A0Q(4861, 23, 45), 0);
    }

    public static int A0J(Context context) {
        return A0P(context).A2I(A0Q(4295, 35, 37), 3000);
    }

    public static int A0K(Context context) {
        return A0P(context).A2I(A0Q(4330, 39, 10), 3000);
    }

    public static int A0L(Context context) {
        return A0P(context).A2I(A0Q(1413, 46, 54), 0);
    }

    public static long A0M(Context context) {
        return A0P(context).A2J(A0Q(765, 34, 60), 67108864L);
    }

    public static long A0N(Context context) {
        return A0P(context).A2J(A0Q(920, 45, 8), 1048576L);
    }

    public static long A0O(Context context) {
        return A0P(context).A2J(A0Q(1073, 38, 31), 33554432L);
    }

    public static synchronized IK A0P(Context context) {
        if (A01 == null) {
            A01 = new IK(context);
        }
        return A01;
    }

    public static String A0R(Context context) {
        return A0P(context).A2K(A0Q(3194, 28, 30), A0Q(4912, 3, 27));
    }

    public static String A0S(Context context) {
        return A0P(context).A2K(A0Q(4270, 25, 47), A0Q(4912, 3, 27));
    }

    public static String A0T(Context context) {
        return A0P(context).A2K(A0Q(117, 52, 109), A0Q(1, 6, 36));
    }

    public static String A0U(Context context) {
        return A0P(context).A2K(A0Q(268, 51, 11), A0Q(24, 41, 29));
    }

    public static String A0V(Context context) {
        return A0P(context).A2K(A0Q(169, 53, 86), A0Q(7, 8, 63));
    }

    public static String A0W(Context context) {
        return A0P(context).A2K(A0Q(319, 52, 81), A0Q(15, 9, 110));
    }

    public static Set<String> A0X(Context context) {
        return A0P(context).A0a(A0Q(624, 44, 63), A04);
    }

    public static Set<String> A0Y(Context context) {
        return A0P(context).A0a(A0Q(4822, 39, 68), A05);
    }

    public static Set<String> A0Z(Context context) {
        return A0P(context).A0a(A0Q(2230, 44, 124), A04);
    }

    private Set<String> A0a(String str, String[] strArr) {
        JSONArray jSONArray;
        String jsonArrayString = A2K(str, null);
        try {
            if (jsonArrayString != null) {
                jSONArray = new JSONArray(jsonArrayString);
            } else {
                jSONArray = new JSONArray((Collection) Arrays.asList(strArr));
            }
            int length = jSONArray.length();
            LinkedHashSet linkedHashSet = new LinkedHashSet(length);
            for (int i = 0; i < length; i++) {
                linkedHashSet.add(jSONArray.getString(i));
            }
            return linkedHashSet;
        } catch (JSONException unused) {
            return new LinkedHashSet();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static void A0c(Context context) {
        A0P(context).A00.edit().clear().commit();
    }

    private void A0d(@Nullable String str, @Nullable String str2) throws JSONException {
        if (str == null || str.isEmpty() || str.equals(A0Q(91, 2, 121))) {
            return;
        }
        JSONObject json = new JSONObject(str);
        A0e(json, str2);
    }

    private void A0e(JSONObject jSONObject, @Nullable String str) throws JSONException {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.equals(A0Q(93, 24, 54))) {
                A0d(jSONObject.getString(next), next);
            } else {
                String str2 = next;
                if (str != null) {
                    str2 = str + A0Q(0, 1, 108) + str2;
                }
                editorEdit.putString(str2, jSONObject.getString(next));
            }
        }
        editorEdit.apply();
    }

    public static boolean A0f(Context context) {
        return A0P(context).A2K(A0Q(4884, 28, 19), A0Q(4695, 19, 80)).equals(A0Q(4714, 18, 86));
    }

    public static boolean A0g(Context context) {
        return A0P(context).A2N(A0Q(475, 38, 54), false);
    }

    public static boolean A0h(Context context) {
        return A0P(context).A2N(A0Q(3714, 37, 97), false);
    }

    public static boolean A0i(Context context) {
        return A0P(context).A2N(A0Q(581, 43, 113), true);
    }

    public static boolean A0j(Context context) {
        return A0P(context).A2N(A0Q(2593, 29, 14), true);
    }

    public static boolean A0k(Context context) {
        return A0P(context).A2N(A0Q(3522, 27, 99), false);
    }

    public static boolean A0l(Context context) {
        return A0P(context).A2N(A0Q(876, 44, 46), true);
    }

    public static boolean A0m(Context context) {
        return A0P(context).A2N(A0Q(2434, 25, 22), true);
    }

    public static boolean A0n(Context context) {
        return A0P(context).A2N(A0Q(3423, 44, 109), true);
    }

    public static boolean A0o(Context context) {
        return A0P(context).A2N(A0Q(1003, 37, 50), true);
    }

    public static boolean A0p(Context context) {
        return A0P(context).A2N(A0Q(2563, 30, 69), false);
    }

    public static boolean A0q(Context context) {
        return A0P(context).A2N(A0Q(3080, 33, 43), false);
    }

    public static boolean A0r(Context context) {
        return A0P(context).A2N(A0Q(1040, 33, 120), true);
    }

    public static boolean A0s(Context context) {
        return A0P(context).A2N(A0Q(2897, 28, 54), false);
    }

    public static boolean A0t(Context context) {
        return A0P(context).A2N(A0Q(ErrorMessages.ERROR_WEB_REQUEST_HEADER_NOT_TWO_ELEMENTS, 40, 67), true);
    }

    public static boolean A0u(Context context) {
        return A0P(context).A2N(A0Q(1151, 35, 55), false);
    }

    public static boolean A0v(Context context) {
        return A0P(context).A2N(A0Q(2733, 18, 84), false);
    }

    public static boolean A0w(Context context) {
        return A0P(context).A2N(A0Q(2984, 35, 119), true);
    }

    public static boolean A0x(Context context) {
        return A0P(context).A2N(A0Q(513, 32, 80), false);
    }

    public static boolean A0y(Context context) {
        return A0P(context).A2N(A0Q(450, 25, 112), false);
    }

    public static boolean A0z(Context context) {
        return A0P(context).A2N(A0Q(2925, 25, 52), false);
    }

    public static boolean A10(Context context) {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        IK ikA0P = A0P(context);
        String strA0Q = A0Q(2622, 25, 17);
        if (A03[5].charAt(10) != 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "eVi9wsoxiKuO8fS3Ni664QsxmOwf4Hz";
        strArr[0] = "nOcXZ0DMfofG3U9htYbEeRQSfAelmGW";
        return ikA0P.A2N(strA0Q, false);
    }

    public static boolean A11(Context context) {
        return A0P(context).A2N(A0Q(2873, 24, 58), false);
    }

    public static boolean A12(Context context) {
        return A0P(context).A2N(A0Q(3334, 34, 44), false);
    }

    public static boolean A13(Context context) {
        return A0P(context).A2N(A0Q(3051, 29, 69), false);
    }

    public static boolean A14(Context context) {
        return A0P(context).A2N(A0Q(3113, 32, 79), false);
    }

    public static boolean A15(Context context) {
        return A0P(context).A2N(A0Q(1339, 23, 100), false);
    }

    public static boolean A16(Context context) {
        return A0P(context).A2N(A0Q(3293, 41, 8), false);
    }

    public static boolean A17(Context context) {
        return A0P(context).A2N(A0Q(2835, 22, 64), false);
    }

    public static boolean A18(Context context) {
        return A0P(context).A2N(A0Q(3751, 28, 78), true);
    }

    public static boolean A19(Context context) {
        return A0P(context).A2N(A0Q(3779, 31, 123), true);
    }

    public static boolean A1A(Context context) {
        return A0P(context).A2N(A0Q(4215, 32, 52), false);
    }

    public static boolean A1B(Context context) {
        return A0P(context).A2N(A0Q(222, 46, 76), false);
    }

    public static boolean A1C(Context context) {
        return A0P(context).A2N(A0Q(3260, 33, 114), false);
    }

    public static boolean A1D(Context context) {
        return A0P(context).A2N(A0Q(3179, 15, 123), false);
    }

    public static boolean A1E(Context context) {
        return A0P(context).A2N(A0Q(2525, 38, 96), false);
    }

    public static boolean A1F(Context context) {
        return A0P(context).A2N(A0Q(2797, 19, 0), true);
    }

    public static boolean A1G(Context context) {
        return A0P(context).A2N(A0Q(ErrorMessages.ERROR_ILLEGAL_HOUR, 45, 85), false);
    }

    public static boolean A1H(Context context) {
        return A0P(context).A2N(A0Q(1719, 25, 65), true);
    }

    public static boolean A1I(Context context) {
        return A0P(context).A2N(A0Q(3549, 41, 111), true);
    }

    public static boolean A1J(Context context) {
        return A0P(context).A2N(A0Q(2816, 19, 47), true);
    }

    public static boolean A1K(Context context) {
        return A0P(context).A2N(A0Q(3590, 35, 50), true);
    }

    public static boolean A1L(Context context) {
        return A0P(context).A2N(A0Q(3625, 31, 11), true);
    }

    public static boolean A1M(Context context) {
        return A0P(context).A2N(A0Q(3656, 32, 109), true);
    }

    public static boolean A1N(Context context) {
        return A0P(context).A2N(A0Q(1744, 45, 34), true);
    }

    public static boolean A1O(Context context) {
        return A0P(context).A2N(A0Q(1789, 57, 117), false);
    }

    public static boolean A1P(Context context) {
        return A0P(context).A2N(A0Q(1846, 59, 108), true);
    }

    public static boolean A1Q(Context context) {
        return A0P(context).A2N(A0Q(3019, 32, 34), false);
    }

    public static boolean A1R(Context context) {
        return A0P(context).A2N(A0Q(4662, 33, 109), false);
    }

    public static boolean A1S(Context context) {
        return A0P(context).A2N(A0Q(3810, 38, 3), true);
    }

    public static boolean A1T(Context context) {
        return A0P(context).A2N(A0Q(3879, 38, 0), true);
    }

    public static boolean A1U(Context context) {
        return A0P(context).A2N(A0Q(3368, 23, 117), true);
    }

    public static boolean A1V(Context context) {
        return A0P(context).A2N(A0Q(2379, 21, 123), false);
    }

    public static boolean A1W(Context context) {
        return A0P(context).A2N(A0Q(1905, 44, 20), true);
    }

    public static boolean A1X(Context context) {
        return Build.VERSION.SDK_INT >= 16 && A0P(context).A2N(A0Q(668, 46, 110), false);
    }

    public static boolean A1Y(Context context) {
        return A0P(context).A2N(A0Q(714, 51, 74), true);
    }

    public static boolean A1Z(Context context) {
        return A0P(context).A2N(A0Q(3917, 43, 120), true);
    }

    public static boolean A1a(Context context) {
        return A0P(context).A2N(A0Q(965, 38, 49), false);
    }

    public static boolean A1b(Context context) {
        return A0P(context).A2N(A0Q(3467, 30, 86), true);
    }

    public static boolean A1c(Context context) {
        return A0P(context).A2N(A0Q(2274, 27, 108), false);
    }

    public static boolean A1d(Context context) {
        return A0P(context).A2N(A0Q(1362, 51, 8), false);
    }

    public static boolean A1e(Context context) {
        return A0P(context).A2N(A0Q(1186, 40, 37), true);
    }

    public static boolean A1f(Context context) {
        return A0P(context).A2N(A0Q(1949, 31, 98), false);
    }

    public static boolean A1g(Context context) {
        return A0P(context).A2N(A0Q(1226, 41, 69), false);
    }

    public static boolean A1h(Context context) {
        return A0P(context).A2N(A0Q(3960, 31, 49), false);
    }

    public static boolean A1i(Context context) {
        return A0P(context).A2N(A0Q(3991, 53, 76), false);
    }

    public static boolean A1j(Context context) {
        return A0P(context).A2N(A0Q(4044, 38, 54), true);
    }

    public static boolean A1k(Context context) {
        return A0P(context).A2N(A0Q(4082, 33, 110), false);
    }

    public static boolean A1l(Context context) {
        return A0P(context).A2N(A0Q(1980, 53, 72), false);
    }

    public static boolean A1m(Context context) {
        return A0P(context).A2N(A0Q(2950, 34, 100), false);
    }

    public static boolean A1n(Context context) {
        return A0P(context).A2N(A0Q(2033, 48, 102), false);
    }

    public static boolean A1o(Context context) {
        return A0P(context).A2N(A0Q(4115, 25, 39), false);
    }

    public static boolean A1p(Context context) {
        return A0P(context).A2N(A0Q(2400, 34, 106), false);
    }

    public static boolean A1q(Context context) {
        return A0P(context).A2N(A0Q(4140, 35, 72), false);
    }

    public static boolean A1r(Context context) {
        return A0P(context).A2N(A0Q(3688, 26, 69), false);
    }

    public static boolean A1s(Context context) {
        return A0P(context).A2N(A0Q(2081, 51, 61), true);
    }

    public static boolean A1t(Context context) {
        return A0P(context).A2N(A0Q(3848, 31, 67), false);
    }

    public static boolean A1u(Context context) {
        return A0P(context).A2N(A0Q(1308, 31, 37), false);
    }

    public static boolean A1v(Context context) {
        return A0P(context).A2N(A0Q(4247, 23, 108), true);
    }

    public static boolean A1w(Context context) {
        return A0P(context).A2N(A0Q(4369, 27, 28), false);
    }

    public static boolean A1x(Context context) {
        return A0P(context).A2N(A0Q(4475, 36, 121), false);
    }

    public static boolean A1y(Context context) {
        return A0P(context).A2N(A0Q(2751, 46, 43), true);
    }

    public static boolean A1z(Context context) {
        return A0P(context).A2N(A0Q(3145, 34, 88), false);
    }

    public static boolean A20(Context context) {
        return A0P(context).A2N(A0Q(4611, 25, 62), false);
    }

    public static boolean A21(Context context) {
        return A0P(context).A2N(A0Q(4444, 31, 50), false);
    }

    public static boolean A22(Context context) {
        return A0P(context).A2N(A0Q(4175, 40, 45), true);
    }

    public static boolean A23(Context context) {
        return A0P(context).A2N(A0Q(2857, 16, 91), true);
    }

    public static boolean A24(Context context) {
        return A0P(context).A2N(A0Q(4396, 48, 60), false);
    }

    public static boolean A25(Context context) {
        return A0P(context).A2N(A0Q(4511, 23, 7), true);
    }

    public static boolean A26(Context context) {
        return A0P(context).A2N(A0Q(2132, 18, 53), false);
    }

    public static boolean A27(Context context) {
        return A0P(context).A2N(A0Q(2150, 40, 90), false);
    }

    public static boolean A28(Context context) {
        return A0P(context).A2N(A0Q(4534, 36, 125), false);
    }

    public static boolean A29(Context context) {
        return A0P(context).A2N(A0Q(4570, 41, 122), true);
    }

    public static boolean A2A(Context context) {
        return A0P(context).A2N(A0Q(836, 40, 10), false);
    }

    public static boolean A2B(Context context) {
        return A0P(context).A2N(A0Q(1459, 39, 40), false);
    }

    public static boolean A2C(Context context) {
        return A0P(context).A2N(A0Q(3497, 25, 17), false);
    }

    public static boolean A2D(Context context) {
        return A0P(context).A2N(A0Q(4636, 26, 81), true);
    }

    public static boolean A2E(Context context) {
        return A0P(context).A2N(A0Q(2190, 40, 20), true);
    }

    public static boolean A2F(Context context, boolean z) {
        return A2H(context, z) && A0P(context).A2N(A0Q(2647, 27, 87), false);
    }

    public static boolean A2G(Context context, boolean z) {
        return Build.VERSION.SDK_INT >= 21 && A2F(context, z) && A0P(context).A2N(A0Q(2674, 35, 66), true);
    }

    public static boolean A2H(Context context, boolean z) {
        return z && Build.VERSION.SDK_INT >= 19 && A0P(context).A2N(A0Q(2709, 24, 2), false);
    }

    public final int A2I(String str, int i) throws NumberFormatException {
        String string = this.A00.getString(str, String.valueOf(i));
        if (string != null) {
            try {
                String value = A0Q(4818, 4, 50);
                if (string.equals(value)) {
                    return i;
                }
                i = Integer.parseInt(string);
                return i;
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        return i;
    }

    public final long A2J(String str, long j) throws NumberFormatException {
        String string = this.A00.getString(str, String.valueOf(j));
        if (string != null) {
            try {
                String value = A0Q(4818, 4, 50);
                if (string.equals(value)) {
                    return j;
                }
                j = Long.parseLong(string);
                return j;
            } catch (NumberFormatException unused) {
                return j;
            }
        }
        return j;
    }

    public final String A2K(String str, String str2) {
        String string = this.A00.getString(str, str2);
        if (string == null) {
            return str2;
        }
        String value = A0Q(4818, 4, 50);
        return string.equals(value) ? str2 : string;
    }

    public final void A2L(@Nullable String str) throws JSONException {
        A0d(str, null);
    }

    public final void A2M(@Nullable JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        A0e(jSONObject, null);
    }

    public final boolean A2N(String str, boolean z) {
        String string = this.A00.getString(str, String.valueOf(z));
        if (string != null) {
            String value = A0Q(4818, 4, 50);
            boolean zEquals = string.equals(value);
            if (A03[5].charAt(10) != 'g') {
                throw new RuntimeException();
            }
            A03[7] = "2ZyfpebDvRtNljKwQKDVcWpHPVLB6mST";
            return zEquals ? z : Boolean.parseBoolean(string);
        }
        return z;
    }
}
