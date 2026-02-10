package gnu.xquery.util;

import gnu.kawa.functions.Arithmetic;
import gnu.kawa.functions.NumberCompare;
import gnu.kawa.xml.KNode;
import gnu.kawa.xml.UntypedAtomic;
import gnu.kawa.xml.XDataType;
import gnu.lists.Sequence;
import gnu.lists.TreeList;
import gnu.mapping.Values;
import gnu.xml.TextUtils;

/* loaded from: classes.dex */
public class MinMax {
    public static Object min(Object obj, NamedCollator namedCollator) {
        return minMax(obj, false, namedCollator);
    }

    public static Object max(Object obj, NamedCollator namedCollator) {
        return minMax(obj, true, namedCollator);
    }

    public static Object minMax(Object obj, boolean z, NamedCollator namedCollator) {
        if (obj instanceof Values) {
            TreeList treeList = (TreeList) obj;
            int i = z ? 16 : 4;
            Object posNext = treeList.getPosNext(0);
            if (posNext == Sequence.eofValue) {
                return Values.empty;
            }
            Object objConvert = convert(posNext);
            int iNextPos = 0;
            while (true) {
                iNextPos = treeList.nextPos(iNextPos);
                Object posNext2 = treeList.getPosNext(iNextPos);
                if (posNext2 == Sequence.eofValue) {
                    return objConvert;
                }
                Object objConvert2 = convert(posNext2);
                if ((objConvert instanceof Number) || (objConvert2 instanceof Number)) {
                    int iClassifyValue = Arithmetic.classifyValue(objConvert);
                    int iClassifyValue2 = Arithmetic.classifyValue(objConvert2);
                    int iCompare = NumberCompare.compare(objConvert, iClassifyValue, objConvert2, iClassifyValue2, false);
                    if (iCompare == -3) {
                        throw new IllegalArgumentException("values cannot be compared");
                    }
                    int i2 = iClassifyValue < iClassifyValue2 ? iClassifyValue2 : iClassifyValue;
                    if (iCompare == -2) {
                        objConvert = NumberValue.NaN;
                    } else if (!NumberCompare.checkCompareCode(iCompare, i)) {
                        z = i2 != iClassifyValue2;
                        objConvert = objConvert2;
                    } else if (i2 == iClassifyValue) {
                        z = false;
                    }
                    if (z) {
                        objConvert = Arithmetic.convert(objConvert, i2);
                    }
                } else if (!Compare.atomicCompare(i, objConvert, objConvert2, namedCollator)) {
                    objConvert = objConvert2;
                }
            }
        } else {
            Object objConvert3 = convert(obj);
            Compare.atomicCompare(16, objConvert3, objConvert3, namedCollator);
            return objConvert3;
        }
    }

    static Object convert(Object obj) {
        Object objAtomicValue = KNode.atomicValue(obj);
        return objAtomicValue instanceof UntypedAtomic ? (Double) XDataType.doubleType.valueOf(TextUtils.stringValue(objAtomicValue)) : objAtomicValue;
    }
}
