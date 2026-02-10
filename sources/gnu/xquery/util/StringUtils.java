package gnu.xquery.util;

import gnu.bytecode.Access;
import gnu.kawa.xml.KNode;
import gnu.kawa.xml.UntypedAtomic;
import gnu.kawa.xml.XIntegerType;
import gnu.lists.Consumer;
import gnu.mapping.CallContext;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import gnu.text.Path;
import gnu.text.URIPath;
import gnu.xml.TextUtils;
import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes.dex */
public class StringUtils {
    private static String ERROR_VALUE = "<error>";

    static String coerceToString(Object obj, String str, int i, String str2) {
        if (obj instanceof KNode) {
            obj = KNode.atomicValue(obj);
        }
        if ((obj == Values.empty || obj == null) && str2 != ERROR_VALUE) {
            return str2;
        }
        if ((obj instanceof UntypedAtomic) || (obj instanceof CharSequence) || (obj instanceof URI) || (obj instanceof Path)) {
            return obj.toString();
        }
        throw new WrongType(str, i, obj, str2 == ERROR_VALUE ? "xs:string" : "xs:string?");
    }

    public static Object lowerCase(Object obj) {
        return coerceToString(obj, "lower-case", 1, "").toLowerCase();
    }

    public static Object upperCase(Object obj) {
        return coerceToString(obj, "upper-case", 1, "").toUpperCase();
    }

    static double asDouble(Object obj) {
        if (!(obj instanceof Number)) {
            obj = NumberValue.numberValue(obj);
        }
        return ((Number) obj).doubleValue();
    }

    public static Object substring(Object obj, Object obj2) {
        double dAsDouble = asDouble(obj2);
        if (Double.isNaN(dAsDouble)) {
            return "";
        }
        int i = (int) (dAsDouble - 0.5d);
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        String strCoerceToString = coerceToString(obj, "substring", 1, "");
        int length = strCoerceToString.length();
        while (true) {
            i--;
            if (i < 0) {
                return strCoerceToString.substring(i2);
            }
            if (i2 >= length) {
                return "";
            }
            int i3 = i2 + 1;
            char cCharAt = strCoerceToString.charAt(i2);
            if (cCharAt >= 55296 && cCharAt < 56320 && i3 < length) {
                i3++;
            }
            i2 = i3;
        }
    }

    public static Object substring(Object obj, Object obj2, Object obj3) {
        String strCoerceToString = coerceToString(obj, "substring", 1, "");
        int length = strCoerceToString.length();
        double dFloor = Math.floor(asDouble(obj2) - 0.5d);
        double dFloor2 = Math.floor(asDouble(obj3) + 0.5d) + dFloor;
        if (dFloor <= 0.0d) {
            dFloor = 0.0d;
        }
        double d = length;
        if (dFloor2 > d) {
            dFloor2 = d;
        }
        if (dFloor2 <= dFloor) {
            return "";
        }
        int i = (int) dFloor;
        int i2 = ((int) dFloor2) - i;
        int i3 = 0;
        while (true) {
            i--;
            if (i < 0) {
                int i4 = i3;
                while (true) {
                    i2--;
                    if (i2 < 0) {
                        return strCoerceToString.substring(i3, i4);
                    }
                    if (i4 >= length) {
                        return "";
                    }
                    int i5 = i4 + 1;
                    char cCharAt = strCoerceToString.charAt(i4);
                    if (cCharAt >= 55296 && cCharAt < 56320 && i5 < length) {
                        i5++;
                    }
                    i4 = i5;
                }
            } else {
                if (i3 >= length) {
                    return "";
                }
                int i6 = i3 + 1;
                char cCharAt2 = strCoerceToString.charAt(i3);
                if (cCharAt2 >= 55296 && cCharAt2 < 56320 && i6 < length) {
                    i6++;
                }
                i3 = i6;
            }
        }
    }

    public static Object stringLength(Object obj) {
        String strCoerceToString = coerceToString(obj, "string-length", 1, "");
        int length = strCoerceToString.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = strCoerceToString.charAt(i);
            if (cCharAt >= 55296 && cCharAt < 56320 && i3 < length) {
                i3++;
            }
            i = i3;
            i2++;
        }
        return IntNum.make(i2);
    }

    public static Object substringBefore(Object obj, Object obj2) {
        int iIndexOf;
        String strCoerceToString = coerceToString(obj, "substring-before", 1, "");
        String strCoerceToString2 = coerceToString(obj2, "substring-before", 2, "");
        return (strCoerceToString2.length() != 0 && (iIndexOf = strCoerceToString.indexOf(strCoerceToString2)) >= 0) ? strCoerceToString.substring(0, iIndexOf) : "";
    }

    public static Object substringAfter(Object obj, Object obj2) {
        String strCoerceToString = coerceToString(obj, "substring-after", 1, "");
        String strCoerceToString2 = coerceToString(obj2, "substring-after", 2, "");
        int length = strCoerceToString2.length();
        if (length == 0) {
            return strCoerceToString;
        }
        int iIndexOf = strCoerceToString.indexOf(strCoerceToString2);
        return iIndexOf >= 0 ? strCoerceToString.substring(iIndexOf + length) : "";
    }

    public static Object translate(Object obj, Object obj2, Object obj3) {
        char cCharAt;
        char cCharAt2;
        String strCoerceToString = coerceToString(obj, "translate", 1, "");
        Object objAtomicValue = KNode.atomicValue(obj2);
        if (!(objAtomicValue instanceof UntypedAtomic) && !(objAtomicValue instanceof String)) {
            throw new WrongType("translate", 2, obj, "xs:string");
        }
        String string = objAtomicValue.toString();
        int length = string.length();
        Object objAtomicValue2 = KNode.atomicValue(obj3);
        if (!(objAtomicValue2 instanceof UntypedAtomic) && !(objAtomicValue2 instanceof String)) {
            throw new WrongType("translate", 3, obj, "xs:string");
        }
        String string2 = objAtomicValue2.toString();
        if (length == 0) {
            return strCoerceToString;
        }
        int length2 = strCoerceToString.length();
        StringBuffer stringBuffer = new StringBuffer(length2);
        int length3 = string2.length();
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            char cCharAt3 = strCoerceToString.charAt(i);
            if (cCharAt3 < 55296 || cCharAt3 >= 56320 || i2 >= length2) {
                cCharAt = 0;
            } else {
                cCharAt = strCoerceToString.charAt(i2);
                i2++;
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                int i5 = i3 + 1;
                char cCharAt4 = string.charAt(i3);
                if (cCharAt4 < 55296 || cCharAt4 >= 56320 || i5 >= length) {
                    cCharAt2 = 0;
                } else {
                    cCharAt2 = string.charAt(i5);
                    i5++;
                }
                if (cCharAt4 == cCharAt3 && cCharAt2 == cCharAt) {
                    int i6 = 0;
                    while (i6 < length3) {
                        int i7 = i6 + 1;
                        char cCharAt5 = string2.charAt(i6);
                        if (cCharAt5 < 55296 || cCharAt5 >= 56320 || i7 >= length3) {
                            cCharAt = 0;
                        } else {
                            cCharAt = string2.charAt(i7);
                            i7++;
                        }
                        if (i4 == 0) {
                            cCharAt3 = cCharAt5;
                        } else {
                            i4--;
                            i6 = i7;
                        }
                    }
                } else {
                    i4++;
                    i3 = i5;
                }
            }
            stringBuffer.append(cCharAt3);
            if (cCharAt != 0) {
                stringBuffer.append(cCharAt);
            }
            i = i2;
        }
        return stringBuffer.toString();
    }

    public static Object stringPad(Object obj, Object obj2) {
        int iIntValue = ((Number) NumberValue.numberValue(obj2)).intValue();
        if (iIntValue <= 0) {
            if (iIntValue == 0) {
                return "";
            }
            throw new IndexOutOfBoundsException("Invalid string-pad count");
        }
        String strCoerceToString = coerceToString(obj, "string-pad", 1, "");
        StringBuffer stringBuffer = new StringBuffer(strCoerceToString.length() * iIntValue);
        for (int i = 0; i < iIntValue; i++) {
            stringBuffer.append(strCoerceToString);
        }
        return stringBuffer.toString();
    }

    public static Object contains(Object obj, Object obj2) {
        return coerceToString(obj, "contains", 1, "").indexOf(coerceToString(obj2, "contains", 2, "")) < 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Object startsWith(Object obj, Object obj2) {
        return coerceToString(obj, "starts-with", 1, "").startsWith(coerceToString(obj2, "starts-with", 2, "")) ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object endsWith(Object obj, Object obj2) {
        return coerceToString(obj, "ends-with", 1, "").endsWith(coerceToString(obj2, "ends-with", 2, "")) ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object stringJoin(Object obj, Object obj2) {
        StringBuffer stringBuffer = new StringBuffer();
        String strCoerceToString = coerceToString(obj2, "string-join", 2, ERROR_VALUE);
        int length = strCoerceToString.length();
        int i = 0;
        boolean z = false;
        while (true) {
            int iNextIndex = Values.nextIndex(obj, i);
            if (iNextIndex >= 0) {
                Object objNextValue = Values.nextValue(obj, i);
                if (objNextValue != Values.empty) {
                    if (z && length > 0) {
                        stringBuffer.append(strCoerceToString);
                    }
                    stringBuffer.append(TextUtils.stringValue(objNextValue));
                    z = true;
                    i = iNextIndex;
                }
            } else {
                return stringBuffer.toString();
            }
        }
    }

    public static String concat$V(Object obj, Object obj2, Object[] objArr) {
        String strStringValue = TextUtils.stringValue(SequenceUtils.coerceToZeroOrOne(obj, "concat", 1));
        String strStringValue2 = TextUtils.stringValue(SequenceUtils.coerceToZeroOrOne(obj2, "concat", 2));
        StringBuilder sb = new StringBuilder(strStringValue);
        sb.append(strStringValue2);
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(TextUtils.stringValue(SequenceUtils.coerceToZeroOrOne(objArr[i], "concat", i + 2)));
        }
        return sb.toString();
    }

    public static Object compare(Object obj, Object obj2, NamedCollator namedCollator) {
        if (obj == Values.empty || obj == null || obj2 == Values.empty || obj2 == null) {
            return Values.empty;
        }
        if (namedCollator == null) {
            namedCollator = NamedCollator.codepointCollation;
        }
        int iCompare = namedCollator.compare(obj.toString(), obj2.toString());
        if (iCompare < 0) {
            return IntNum.minusOne();
        }
        return iCompare > 0 ? IntNum.one() : IntNum.zero();
    }

    public static void stringToCodepoints$X(Object obj, CallContext callContext) {
        String strCoerceToString = coerceToString(obj, "string-to-codepoints", 1, "");
        int length = strCoerceToString.length();
        Consumer consumer = callContext.consumer;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int iCharAt = strCoerceToString.charAt(i);
            if (iCharAt >= 55296 && iCharAt < 56320 && i2 < length) {
                iCharAt = ((iCharAt - 55296) * 1024) + (strCoerceToString.charAt(i2) - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
                i2++;
            }
            consumer.writeInt(iCharAt);
            i = i2;
        }
    }

    private static void appendCodepoint(Object obj, StringBuffer stringBuffer) {
        int iIntValue = ((IntNum) XIntegerType.integerType.cast(obj)).intValue();
        if (iIntValue <= 0 || (iIntValue > 55295 && (iIntValue < 57344 || ((iIntValue > 65533 && iIntValue < 65536) || iIntValue > 1114111)))) {
            throw new IllegalArgumentException("codepoints-to-string: " + iIntValue + " is not a valid XML character [FOCH0001]");
        }
        if (iIntValue >= 65536) {
            stringBuffer.append((char) (((iIntValue - 65536) >> 10) + 55296));
            iIntValue = (iIntValue & 1023) + 56320;
        }
        stringBuffer.append((char) iIntValue);
    }

    public static String codepointsToString(Object obj) {
        if (obj == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof Values) {
            Values values = (Values) obj;
            int iStartPos = values.startPos();
            while (true) {
                iStartPos = values.nextPos(iStartPos);
                if (iStartPos == 0) {
                    break;
                }
                appendCodepoint(values.getPosPrevious(iStartPos), stringBuffer);
            }
        } else {
            appendCodepoint(obj, stringBuffer);
        }
        return stringBuffer.toString();
    }

    public static String encodeForUri(Object obj) {
        return URIPath.encodeForUri(coerceToString(obj, "encode-for-uri", 1, ""), 'U');
    }

    public static String iriToUri(Object obj) {
        return URIPath.encodeForUri(coerceToString(obj, "iri-to-uru", 1, ""), Access.INNERCLASS_CONTEXT);
    }

    public static String escapeHtmlUri(Object obj) {
        return URIPath.encodeForUri(coerceToString(obj, "escape-html-uri", 1, ""), 'H');
    }

    public static String normalizeSpace(Object obj) {
        String strCoerceToString = coerceToString(obj, "normalize-space", 1, "");
        int length = strCoerceToString.length();
        StringBuffer stringBuffer = null;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strCoerceToString.charAt(i2);
            if (Character.isWhitespace(cCharAt)) {
                if (stringBuffer == null && i == 0 && i2 > 0) {
                    stringBuffer = new StringBuffer(strCoerceToString.substring(0, i2));
                }
                i++;
            } else {
                if (i > 0) {
                    if (stringBuffer != null) {
                        stringBuffer.append(' ');
                    } else if (i > 1 || i2 == 1 || strCoerceToString.charAt(i2 - 1) != ' ') {
                        stringBuffer = new StringBuffer();
                    }
                    i = 0;
                }
                if (stringBuffer != null) {
                    stringBuffer.append(cCharAt);
                }
            }
        }
        if (stringBuffer != null) {
            return stringBuffer.toString();
        }
        return i > 0 ? "" : strCoerceToString;
    }

    public static Pattern makePattern(String str, String str2) {
        int length = str2.length();
        int i = 0;
        int i2 = 0;
        while (true) {
            length--;
            if (length >= 0) {
                char cCharAt = str2.charAt(length);
                if (cCharAt == 'i') {
                    i2 |= 66;
                } else if (cCharAt == 'm') {
                    i2 |= 8;
                } else if (cCharAt == 's') {
                    i2 |= 32;
                } else if (cCharAt == 'x') {
                    StringBuffer stringBuffer = new StringBuffer();
                    int length2 = str.length();
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < length2) {
                        int i5 = i3 + 1;
                        char cCharAt2 = str.charAt(i3);
                        if (cCharAt2 == '\\' && i5 < length2) {
                            stringBuffer.append(cCharAt2);
                            int i6 = i5 + 1;
                            char cCharAt3 = str.charAt(i5);
                            i5 = i6;
                            cCharAt2 = cCharAt3;
                        } else if (cCharAt2 == '[') {
                            i4++;
                        } else if (cCharAt2 == ']') {
                            i4--;
                        } else {
                            if (i4 != 0 || !Character.isWhitespace(cCharAt2)) {
                            }
                            i3 = i5;
                        }
                        stringBuffer.append(cCharAt2);
                        i3 = i5;
                    }
                    str = stringBuffer.toString();
                } else {
                    throw new IllegalArgumentException("unknown 'replace' flag");
                }
            } else {
                if (str.indexOf("{Is") >= 0) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    int length3 = str.length();
                    while (i < length3) {
                        int i7 = i + 1;
                        char cCharAt4 = str.charAt(i);
                        if (cCharAt4 == '\\' && i7 + 4 < length3) {
                            stringBuffer2.append(cCharAt4);
                            i = i7 + 1;
                            char cCharAt5 = str.charAt(i7);
                            stringBuffer2.append(cCharAt5);
                            if (cCharAt5 == 'p' || cCharAt5 == 'P') {
                                if (str.charAt(i) == '{' && str.charAt(i + 1) == 'I' && str.charAt(i + 2) == 's') {
                                    stringBuffer2.append('{');
                                    stringBuffer2.append(Access.INNERCLASS_CONTEXT);
                                    stringBuffer2.append('n');
                                    i += 3;
                                }
                            }
                        } else {
                            stringBuffer2.append(cCharAt4);
                            i = i7;
                        }
                    }
                    str = stringBuffer2.toString();
                }
                return Pattern.compile(str, i2);
            }
        }
    }

    public static boolean matches(Object obj, String str) {
        return matches(obj, str, "");
    }

    public static boolean matches(Object obj, String str, String str2) {
        return makePattern(str, str2).matcher(coerceToString(obj, "matches", 1, "")).find();
    }

    public static String replace(Object obj, String str, String str2) {
        return replace(obj, str, str2, "");
    }

    public static String replace(Object obj, String str, String str2, String str3) {
        String strCoerceToString = coerceToString(obj, "replace", 1, "");
        int length = str2.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str2.charAt(i);
            if (cCharAt == '\\') {
                if (i2 < cCharAt) {
                    i = i2 + 1;
                    char cCharAt2 = str2.charAt(i2);
                    if (cCharAt2 == '\\' || cCharAt2 == '$') {
                    }
                }
                throw new IllegalArgumentException("invalid replacement string [FORX0004]");
            }
            i = i2;
        }
        return makePattern(str, str3).matcher(strCoerceToString).replaceAll(str2);
    }

    public static void tokenize$X(Object obj, String str, String str2, CallContext callContext) {
        String strCoerceToString = coerceToString(obj, "tokenize", 1, "");
        Consumer consumer = callContext.consumer;
        Matcher matcher = makePattern(str, str2).matcher(strCoerceToString);
        if (strCoerceToString.length() == 0) {
            return;
        }
        int iEnd = 0;
        while (matcher.find()) {
            int iStart = matcher.start();
            consumer.writeObject(strCoerceToString.substring(iEnd, iStart));
            iEnd = matcher.end();
            if (iEnd == iStart) {
                throw new IllegalArgumentException("pattern matches empty string");
            }
        }
        consumer.writeObject(strCoerceToString.substring(iEnd));
    }

    public static Object codepointEqual(Object obj, Object obj2) {
        String strCoerceToString = coerceToString(obj, "codepoint-equal", 1, null);
        String strCoerceToString2 = coerceToString(obj2, "codepoint-equal", 2, null);
        if (strCoerceToString == null || strCoerceToString2 == null) {
            return Values.empty;
        }
        return strCoerceToString.equals(strCoerceToString2) ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object normalizeUnicode(Object obj) {
        return normalizeUnicode(obj, "NFC");
    }

    public static Object normalizeUnicode(Object obj, String str) {
        String strCoerceToString = coerceToString(obj, "normalize-unicode", 1, "");
        if ("".equals(str.trim().toUpperCase())) {
            return strCoerceToString;
        }
        throw new UnsupportedOperationException("normalize-unicode: unicode string normalization not available");
    }
}
