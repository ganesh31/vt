package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.facebook.ads.redexgen.X.C0508Hs;
import com.facebook.ads.redexgen.X.DJ;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CommentFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04 = {"ZVxUvK3AVi8zNScJhnmsLSS8hdN9xGDP", "Sae5o8laqnaebHn0b5geSb", "di4VUyGUb0d2J3QUghf3nDKNpnAqdf", "nECZWQbQBeThiHkpci6eDFW5ke8cOEa4", "rLBxaDDsQGVx7mkozrVDErjzNKQrb0tz", "A0mDb7f35yqHYU5MpyZzu", "exPti4GjcfqcVzI7iQU1DQBToqhmep4Y", "Dp89LAvAt"};
    public static final Parcelable.Creator<CommentFrame> CREATOR;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {6, 10, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, 23, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_8};
        String[] strArr = A04;
        if (strArr[0].charAt(13) == strArr[3].charAt(13)) {
            throw new RuntimeException();
        }
        A04[5] = "50zzeDfdVqwFNgLXNKNlO";
        A03 = bArr;
    }

    static {
        A01();
        CREATOR = new DJ();
    }

    public CommentFrame(Parcel parcel) {
        super(A00(25, 4, 68));
        this.A01 = parcel.readString();
        this.A00 = parcel.readString();
        this.A02 = parcel.readString();
    }

    public CommentFrame(String str, String str2, String str3) {
        super(A00(25, 4, 68));
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        if (C0508Hs.A0g(this.A00, commentFrame.A00) && C0508Hs.A0g(this.A01, commentFrame.A01)) {
            boolean zA0g = C0508Hs.A0g(this.A02, commentFrame.A02);
            if (A04[2].length() != 30) {
                throw new RuntimeException();
            }
            A04[4] = "6AjxNG6cPhdOIPoSxR67Sn9BDbBmgEKA";
            if (zA0g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 17 * 31;
        String str = this.A01;
        int result = str != null ? str.hashCode() : 0;
        int result2 = (i + result) * 31;
        String str2 = this.A00;
        int result3 = (result2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.A02;
        return result3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return super.A00 + A00(14, 11, 59) + this.A01 + A00(0, 14, 23) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(super.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
