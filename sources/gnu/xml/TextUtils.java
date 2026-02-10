package gnu.xml;

import gnu.kawa.xml.KNode;
import gnu.lists.Consumer;
import gnu.lists.TreeList;
import gnu.mapping.Values;
import gnu.math.DFloNum;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public class TextUtils {
    public static String asString(Object obj) {
        if (obj == Values.empty || obj == null) {
            return "";
        }
        if (obj instanceof Values) {
            throw new ClassCastException();
        }
        StringBuffer stringBuffer = new StringBuffer(100);
        stringValue(obj, stringBuffer);
        return stringBuffer.toString();
    }

    public static String stringValue(Object obj) {
        StringBuffer stringBuffer = new StringBuffer(100);
        if (obj instanceof Values) {
            TreeList treeList = (TreeList) obj;
            int iNextPos = 0;
            while (true) {
                int nextKind = treeList.getNextKind(iNextPos);
                if (nextKind == 0) {
                    break;
                }
                if (nextKind == 32) {
                    stringValue(treeList.getPosNext(iNextPos), stringBuffer);
                } else {
                    treeList.stringValue(treeList.posToDataIndex(iNextPos), stringBuffer);
                }
                iNextPos = treeList.nextPos(iNextPos);
            }
        } else {
            stringValue(obj, stringBuffer);
        }
        return stringBuffer.toString();
    }

    public static void stringValue(Object obj, StringBuffer stringBuffer) {
        if (obj instanceof KNode) {
            KNode kNode = (KNode) obj;
            NodeTree nodeTree = (NodeTree) kNode.sequence;
            nodeTree.stringValue(nodeTree.posToDataIndex(kNode.ipos), stringBuffer);
            return;
        }
        if (obj instanceof BigDecimal) {
            obj = XMLPrinter.formatDecimal((BigDecimal) obj);
        } else if ((obj instanceof Double) || (obj instanceof DFloNum)) {
            obj = XMLPrinter.formatDouble(((Number) obj).doubleValue());
        } else if (obj instanceof Float) {
            obj = XMLPrinter.formatFloat(((Number) obj).floatValue());
        }
        if (obj == null || obj == Values.empty) {
            return;
        }
        stringBuffer.append(obj);
    }

    public static void textValue(Object obj, Consumer consumer) {
        String string;
        if (obj != null) {
            boolean z = obj instanceof Values;
            if (z && ((Values) obj).isEmpty()) {
                return;
            }
            if (obj instanceof String) {
                string = (String) obj;
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                if (z) {
                    Object[] values = ((Values) obj).getValues();
                    for (int i = 0; i < values.length; i++) {
                        if (i > 0) {
                            stringBuffer.append(' ');
                        }
                        stringValue(values[i], stringBuffer);
                    }
                } else {
                    stringValue(obj, stringBuffer);
                }
                string = stringBuffer.toString();
            }
            consumer.write(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0075 A[PHI: r4
      0x0075: PHI (r4v2 ??) = (r4v1 ??), (r4v6 ??) binds: [B:32:0x0053, B:47:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String replaceWhitespace(java.lang.String r12, boolean r13) {
        /*
            int r0 = r12.length()
            r1 = 0
            r2 = 0
            r4 = r13
            r3 = 0
        L8:
            if (r3 >= r0) goto L7c
            int r5 = r3 + 1
            char r3 = r12.charAt(r3)
            r6 = 32
            r7 = 2
            r8 = 1
            if (r3 != r6) goto L18
            r9 = 1
            goto L28
        L18:
            r9 = 9
            if (r3 == r9) goto L27
            r9 = 13
            if (r3 == r9) goto L27
            r9 = 10
            if (r3 != r9) goto L25
            goto L27
        L25:
            r9 = 0
            goto L28
        L27:
            r9 = 2
        L28:
            if (r2 != 0) goto L53
            if (r9 == r7) goto L38
            if (r9 != r8) goto L32
            if (r4 <= 0) goto L32
            if (r13 != 0) goto L38
        L32:
            if (r9 != r8) goto L53
            if (r5 != r0) goto L53
            if (r13 == 0) goto L53
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            if (r4 <= 0) goto L42
            int r3 = r5 + (-2)
            goto L44
        L42:
            int r3 = r5 + (-1)
        L44:
            r10 = 0
        L45:
            if (r10 >= r3) goto L51
            char r11 = r12.charAt(r10)
            r2.append(r11)
            int r10 = r10 + 1
            goto L45
        L51:
            r3 = 32
        L53:
            if (r13 == 0) goto L75
            if (r4 <= 0) goto L66
            if (r9 != 0) goto L66
            if (r2 == 0) goto L64
            int r4 = r2.length()
            if (r4 <= 0) goto L64
            r2.append(r6)
        L64:
            r4 = 0
            goto L72
        L66:
            if (r9 == r7) goto L71
            if (r9 != r8) goto L6d
            if (r4 <= 0) goto L6d
            goto L71
        L6d:
            if (r9 <= 0) goto L64
            r4 = 1
            goto L72
        L71:
            r4 = 2
        L72:
            if (r4 <= 0) goto L75
            goto L7a
        L75:
            if (r2 == 0) goto L7a
            r2.append(r3)
        L7a:
            r3 = r5
            goto L8
        L7c:
            if (r2 == 0) goto L82
            java.lang.String r12 = r2.toString()
        L82:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xml.TextUtils.replaceWhitespace(java.lang.String, boolean):java.lang.String");
    }
}
