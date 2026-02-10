package gnu.kawa.xml;

import androidx.core.internal.view.SupportMenu;
import gnu.bytecode.ClassType;
import gnu.kawa.functions.Arithmetic;
import gnu.math.IntNum;
import gnu.math.RealNum;
import java.math.BigDecimal;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes.dex */
public class XIntegerType extends XDataType {
    boolean isUnsignedType;
    public final IntNum maxValue;
    public final IntNum minValue;
    static ClassType typeIntNum = ClassType.make("gnu.math.IntNum");
    public static final XIntegerType integerType = new XIntegerType("integer", decimalType, 5, (IntNum) null, (IntNum) null);
    public static final XIntegerType longType = new XIntegerType("long", (XDataType) integerType, 8, IntNum.make(Long.MIN_VALUE), IntNum.make(Long.MAX_VALUE));
    public static final XIntegerType intType = new XIntegerType("int", (XDataType) longType, 9, IntNum.make(Integer.MIN_VALUE), IntNum.make(Integer.MAX_VALUE));
    public static final XIntegerType shortType = new XIntegerType("short", (XDataType) intType, 10, IntNum.make(-32768), IntNum.make(32767));
    public static final XIntegerType byteType = new XIntegerType("byte", (XDataType) shortType, 11, IntNum.make(-128), IntNum.make(WorkQueueKt.MASK));
    public static final XIntegerType nonPositiveIntegerType = new XIntegerType("nonPositiveInteger", (XDataType) integerType, 6, (IntNum) null, IntNum.zero());
    public static final XIntegerType negativeIntegerType = new XIntegerType("negativeInteger", (XDataType) nonPositiveIntegerType, 7, (IntNum) null, IntNum.minusOne());
    public static final XIntegerType nonNegativeIntegerType = new XIntegerType("nonNegativeInteger", (XDataType) integerType, 12, IntNum.zero(), (IntNum) null);
    public static final XIntegerType unsignedLongType = new XIntegerType("unsignedLong", (XDataType) nonNegativeIntegerType, 13, IntNum.zero(), IntNum.valueOf("18446744073709551615"));
    public static final XIntegerType unsignedIntType = new XIntegerType("unsignedInt", (XDataType) unsignedLongType, 14, IntNum.zero(), IntNum.make(4294967295L));
    public static final XIntegerType unsignedShortType = new XIntegerType("unsignedShort", (XDataType) unsignedIntType, 15, IntNum.zero(), IntNum.make(SupportMenu.USER_MASK));
    public static final XIntegerType unsignedByteType = new XIntegerType("unsignedByte", (XDataType) unsignedShortType, 16, IntNum.zero(), IntNum.make(255));
    public static final XIntegerType positiveIntegerType = new XIntegerType("positiveInteger", (XDataType) nonNegativeIntegerType, 17, IntNum.one(), (IntNum) null);

    public boolean isUnsignedType() {
        return this.isUnsignedType;
    }

    public XIntegerType(String str, XDataType xDataType, int i, IntNum intNum, IntNum intNum2) {
        this((Object) str, xDataType, i, intNum, intNum2);
        this.isUnsignedType = str.startsWith("unsigned");
    }

    public XIntegerType(Object obj, XDataType xDataType, int i, IntNum intNum, IntNum intNum2) {
        super(obj, typeIntNum, i);
        this.minValue = intNum;
        this.maxValue = intNum2;
        this.baseType = xDataType;
    }

    @Override // gnu.kawa.xml.XDataType, gnu.bytecode.Type
    public boolean isInstance(Object obj) {
        if (!(obj instanceof IntNum)) {
            return false;
        }
        XDataType integerType2 = integerType;
        if (this == integerType2) {
            return true;
        }
        if (obj instanceof XInteger) {
            integerType2 = ((XInteger) obj).getIntegerType();
        }
        while (integerType2 != null) {
            if (integerType2 == this) {
                return true;
            }
            integerType2 = integerType2.baseType;
        }
        return false;
    }

    @Override // gnu.kawa.xml.XDataType, gnu.bytecode.Type
    public Object coerceFromObject(Object obj) {
        return valueOf((IntNum) obj);
    }

    public IntNum valueOf(IntNum intNum) {
        IntNum intNum2;
        if (this == integerType) {
            return intNum;
        }
        IntNum intNum3 = this.minValue;
        if ((intNum3 != null && IntNum.compare(intNum, intNum3) < 0) || ((intNum2 = this.maxValue) != null && IntNum.compare(intNum, intNum2) > 0)) {
            throw new ClassCastException("cannot cast " + intNum + " to " + this.name);
        }
        return new XInteger(intNum, this);
    }

    @Override // gnu.kawa.xml.XDataType
    public Object cast(Object obj) {
        if (obj instanceof Boolean) {
            return valueOf(((Boolean) obj).booleanValue() ? IntNum.one() : IntNum.zero());
        }
        if (obj instanceof IntNum) {
            return valueOf((IntNum) obj);
        }
        if (obj instanceof BigDecimal) {
            return valueOf(Arithmetic.asIntNum((BigDecimal) obj));
        }
        if (obj instanceof RealNum) {
            return valueOf(((RealNum) obj).toExactInt(3));
        }
        if (obj instanceof Number) {
            return valueOf(RealNum.toExactInt(((Number) obj).doubleValue(), 3));
        }
        return super.cast(obj);
    }

    @Override // gnu.kawa.xml.XDataType
    public Object valueOf(String str) {
        return valueOf(IntNum.valueOf(str.trim(), 10));
    }

    public IntNum valueOf(String str, int i) {
        return valueOf(IntNum.valueOf(str.trim(), i));
    }
}
