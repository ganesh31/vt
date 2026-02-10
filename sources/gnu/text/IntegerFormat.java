package gnu.text;

import java.io.IOException;
import java.io.Writer;
import java.math.BigInteger;
import java.text.FieldPosition;

/* loaded from: classes.dex */
public class IntegerFormat extends ReportFormat {
    public static final int MIN_DIGITS = 64;
    public static final int PAD_RIGHT = 16;
    public static final int SHOW_BASE = 8;
    public static final int SHOW_GROUPS = 1;
    public static final int SHOW_PLUS = 2;
    public static final int SHOW_SPACE = 4;
    public static final int UPPERCASE = 32;
    public int base = 10;
    public int minWidth = 1;
    public int padChar = 32;
    public int commaChar = 44;
    public int commaInterval = 3;
    public int flags = 0;

    @Override // gnu.text.ReportFormat
    public int format(Object[] objArr, int i, Writer writer, FieldPosition fieldPosition) throws IOException {
        return format((Object) objArr, i, writer, fieldPosition);
    }

    @Override // gnu.text.ReportFormat
    public int format(Object obj, int i, Writer writer, FieldPosition fieldPosition) throws IOException {
        int i2;
        int i3;
        int i4;
        Object obj2 = obj;
        int i5 = i;
        Object[] objArr = obj2 instanceof Object[] ? obj2 : null;
        int param = getParam(this.minWidth, 1, objArr, i5);
        if (this.minWidth == -1610612736) {
            i5++;
        }
        char param2 = getParam(this.padChar, ' ', objArr, i5);
        if (this.padChar == -1610612736) {
            i5++;
        }
        char param3 = getParam(this.commaChar, ',', objArr, i5);
        if (this.commaChar == -1610612736) {
            i5++;
        }
        int param4 = getParam(this.commaInterval, 3, objArr, i5);
        if (this.commaInterval == -1610612736) {
            i5++;
        }
        boolean z = (this.flags & 1) != 0;
        boolean z2 = (this.flags & 16) != 0;
        boolean z3 = param2 == '0';
        if (objArr != null) {
            if (i5 >= objArr.length) {
                writer.write("#<missing format argument>");
                return i5;
            }
            obj2 = objArr[i5];
        }
        String strConvertToIntegerString = convertToIntegerString(obj2, this.base);
        if (strConvertToIntegerString != null) {
            char cCharAt = strConvertToIntegerString.charAt(0);
            boolean z4 = cCharAt == '-';
            int length = strConvertToIntegerString.length();
            int i6 = z4 ? length - 1 : length;
            int i7 = i6 + (z ? (i6 - 1) / param4 : 0);
            if (z4 || (this.flags & 6) != 0) {
                i7++;
            }
            if ((this.flags & 8) != 0) {
                int i8 = this.base;
                if (i8 == 16) {
                    i7 += 2;
                } else if (i8 == 8 && cCharAt != '0') {
                    i7++;
                }
            }
            if ((this.flags & 64) == 0) {
                i2 = i7;
            } else if (length == 1 && cCharAt == '0' && param == 0) {
                i2 = i6;
                length = 0;
            } else {
                i2 = i6;
            }
            if (!z2 && !z3) {
                while (param > i2) {
                    writer.write(param2);
                    param--;
                }
            }
            if (z4) {
                writer.write(45);
                length--;
                i3 = 32;
                i4 = 1;
            } else {
                int i9 = this.flags;
                if ((i9 & 2) != 0) {
                    writer.write(43);
                } else {
                    if ((i9 & 4) != 0) {
                        i3 = 32;
                        writer.write(32);
                    }
                    i4 = 0;
                }
                i3 = 32;
                i4 = 0;
            }
            boolean z5 = this.base > 10 && (this.flags & i3) != 0;
            if ((this.flags & 8) != 0) {
                int i10 = this.base;
                if (i10 == 16) {
                    writer.write(48);
                    writer.write(z5 ? 88 : 120);
                } else if (i10 == 8 && cCharAt != '0') {
                    writer.write(48);
                }
            }
            if (z3) {
                while (param > i2) {
                    writer.write(param2);
                    param--;
                }
            }
            while (true) {
                int i11 = i4;
                if (length == 0) {
                    break;
                }
                i4 = i11 + 1;
                char cCharAt2 = strConvertToIntegerString.charAt(i11);
                if (z5) {
                    cCharAt2 = Character.toUpperCase(cCharAt2);
                }
                writer.write(cCharAt2);
                length--;
                if (z && length > 0 && length % param4 == 0) {
                    writer.write(param3);
                }
            }
            if (z2) {
                while (param > i2) {
                    writer.write(param2);
                    param--;
                }
            }
        } else {
            print(writer, obj2.toString());
        }
        return i5 + 1;
    }

    public String convertToIntegerString(Object obj, int i) {
        if (!(obj instanceof Number)) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).toString(i);
        }
        return Long.toString(((Number) obj).longValue(), i);
    }
}
