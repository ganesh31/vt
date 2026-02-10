package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class X1 implements IY {
    public static byte[] A02;
    public static String[] A03 = {"T62Ry0cHQcXSDxKL7NhTV4RGJa1EK", "DJGQMadZkB17LVbr", "iOkG4K13Hjl0NUqXuJlVUejicjlk1nzW", "33srKXABt3KwFUuhEJwkq3ZAZBzDwUgt", "PLu8UfSRSTd2rcgSm6FUEhoaf9WcktnC", "1tfjOobuNxYUsDgE6aIuCnswgchDbiIE", "3cN0JgpVgSdwOhRQcWnO1AlK5DQJr2L6", "ilEunU5aQdATmqkKFrVV7R1hAU4VbdID"};
    public static final String A04;
    public C0895Xb A00;
    public X2 A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.CP_LTEQ32, 16, 25, 4, Ev3Constants.Opcode.CP_LTEQ32, 19, 0, 19, 24, 2, Ev3Constants.Opcode.MOVEF_F, 18, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NEQF, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, 32, 32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.STRINGS, 32, Ev3Constants.Opcode.OR32, 3, 10, 3, 18, 3, 2, Ev3Constants.Opcode.CP_LT32, 3, 16, 3, 8, 18, 21, Ev3Constants.Opcode.CP_LT32, 3, 30, 5, 3, 3, 2, 3, 2, Ev3Constants.Opcode.CP_LT32, 20, 3, 18, 20, 31, Ev3Constants.Opcode.CP_LT32, 10, 15, 11, 15, 18, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.AND16, 9, 19, 8, 18, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, 39, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT8, 39, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, 39, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT16, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, 39, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MEMORY_WRITE, 39, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, 39, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, 39, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, 22, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, 22, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, 22, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, 22, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, 22, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, 22, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, 22, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, 22, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, 22, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, 22, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, 22, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, 24, 7, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, 39, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_32, 32, 29, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_LTEQ8, 17, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, 35, 32, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, 43, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, 43, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 43, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.CP_LT8, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, 13, 30, 13, 6, 28, 27, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MOVEF_8, 39, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND16, 43, 32, 17, 39, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_32, 39};
    }

    static {
        A01();
        A04 = X1.class.getSimpleName();
    }

    public X1(C0895Xb c0895Xb, X2 x2) {
        this.A00 = c0895Xb;
        this.A01 = x2;
    }

    private void A02(Set<String> eventsToRetry, Set<String> eventsToDelete) throws JSONException {
        int iA0B = this.A01.A0B(IM.A0G(this.A00), eventsToRetry, eventsToDelete);
        if (iA0B > 0) {
            this.A00.A07().A9C(A00(ErrorMessages.ERROR_NXT_INVALID_PROGRAM_NAME, 15, 79), C02717s.A10, new C02727t(A00(28, 44, 46) + iA0B));
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    @Nullable
    public final JSONObject A4K() throws JSONException {
        int iA0F = IM.A0F(this.A00);
        List<JSONObject> listA0C = this.A01.A0C(iA0F);
        JSONObject jSONObject = new JSONObject();
        Iterator<JSONObject> it = listA0C.iterator();
        while (true) {
            if (it.hasNext()) {
                JSONObject event = it.next();
                try {
                    String strOptString = event.optString(A00(420, 5, 0));
                    String string = UUID.randomUUID().toString();
                    jSONObject.put(string, strOptString);
                    event.put(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 8, 6), string);
                } catch (JSONException e) {
                    C7S c7sA04 = this.A00.A04();
                    if (A03[2].charAt(22) != 'j') {
                        break;
                    }
                    A03[7] = "eMFgGe3BwzjIEwfr0eq56CqWHHfmSWyD";
                    if (c7sA04.A8f()) {
                        Log.e(A04, A00(134, 72, 126), e);
                    }
                }
            } else {
                JSONArray jSONArray = new JSONArray((Collection) listA0C);
                if (IM.A0P(this.A00)) {
                    int iA08 = IM.A08(this.A00);
                    JSONArray eventsJson = C02737u.A04(this.A00, iA08);
                    if (A03[7].charAt(31) == 'D') {
                        String[] strArr = A03;
                        strArr[3] = "31pn7rS79XEbH8v4aDva0zyRbLn9ex8z";
                        strArr[6] = "3BqVDGT4msLu1Rtl2iVh8DraLvTqVCKW";
                        if (eventsJson != null) {
                            int eventLimit = eventsJson.length();
                            if (eventLimit > 0) {
                                jSONArray = UA.A02(this.A00, eventsJson, jSONArray, iA0F + iA08);
                            }
                        }
                    }
                }
                JSONObject jSONObject2 = null;
                try {
                    int eventLimit2 = jSONArray.length();
                    if (eventLimit2 > 0) {
                        jSONObject2 = new JSONObject();
                        int eventLimit3 = jSONObject.length();
                        if (eventLimit3 > 0) {
                            jSONObject2.put(A00(433, 6, 28), jSONObject);
                        }
                        jSONObject2.put(A00(357, 6, 32), jSONArray);
                    }
                    return jSONObject2;
                } catch (JSONException unused) {
                    return null;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean A8p() {
        return this.A01.A0A() > 0;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAA() {
        C02737u.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAh(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        HashSet hashSet = new HashSet(length);
        for (int i = 0; i < length; i++) {
            try {
                JSONObject eventJson = jSONArray.getJSONObject(i);
                String string = eventJson.getString(A00(403, 2, 85));
                if (C02737u.A0I(string)) {
                    C02737u.A0B(this.A00, string);
                } else {
                    hashSet.add(string);
                }
            } catch (JSONException e) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(72, 62, 79), e);
                }
            }
        }
        A02(hashSet, new HashSet());
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean AAj(JSONArray jSONArray) throws JSONException {
        String strA00 = A00(27, 1, 70);
        boolean z = true;
        boolean zA0P = IM.A0P(this.A00);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString(A00(403, 2, 85));
                if (A00(363, 26, 22).equals(string)) {
                    IK.A0P(this.A00).A2L(jSONObject.getString(A00(389, 14, 113)));
                    this.A00.A03().A9i();
                } else {
                    int i2 = jSONObject.getInt(A00(353, 4, 94));
                    if (i2 == 1) {
                        if (this.A00.A04().A8f()) {
                            String str = A00(206, 25, 28) + string + A00(13, 14, 27);
                        }
                        if (zA0P) {
                            C02737u.A0D(string);
                        }
                        hashSet.add(string);
                    } else {
                        String strA002 = A00(0, 13, 62);
                        if (i2 >= 1000 && i2 < 2000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(272, 37, 67) + i2 + strA002 + string + strA00);
                            }
                            if (C02737u.A0I(string)) {
                                C02737u.A0B(this.A00, string);
                            } else {
                                hashSet2.add(string);
                            }
                            z = false;
                        } else if (i2 >= 2000 && i2 < 3000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(231, 41, 10) + i2 + strA002 + string + strA00);
                            }
                            hashSet.add(string);
                            if (zA0P) {
                                C02737u.A0D(string);
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(309, 44, 89) + i + strA00, e);
                }
                z = false;
            }
        }
        A02(hashSet2, hashSet);
        return z;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void ACG() {
        this.A01.A43();
        C02737u.A07(this.A00);
    }
}
