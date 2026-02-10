package gnu.kawa.reflect;

import gnu.bytecode.ClassType;
import gnu.bytecode.ObjectType;
import gnu.bytecode.Type;
import gnu.expr.ClassExp;
import gnu.expr.Expression;
import gnu.expr.InlineCalls;
import gnu.expr.Keyword;
import gnu.expr.PrimProcedure;
import gnu.mapping.MethodProc;

/* loaded from: classes.dex */
public class CompileInvoke {
    /* JADX WARN: Code restructure failed: missing block: B:119:0x022b, code lost:
    
        if (gnu.kawa.reflect.ClassMethods.selectApplicable(gnu.kawa.reflect.ClassMethods.getMethods(r11, "add", 'V', null, r3.language), 2) > 0) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03dc A[LOOP:2: B:195:0x039f->B:219:0x03dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cf  */
    /* JADX WARN: Type inference failed for: r2v17, types: [gnu.bytecode.Type] */
    /* JADX WARN: Type inference failed for: r2v18, types: [gnu.bytecode.Type] */
    /* JADX WARN: Type inference failed for: r31v0, types: [gnu.expr.InlineCalls] */
    /* JADX WARN: Type inference failed for: r6v21, types: [gnu.expr.LetExp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.expr.Expression validateApplyInvoke(gnu.expr.ApplyExp r30, gnu.expr.InlineCalls r31, gnu.bytecode.Type r32, gnu.mapping.Procedure r33) {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.reflect.CompileInvoke.validateApplyInvoke(gnu.expr.ApplyExp, gnu.expr.InlineCalls, gnu.bytecode.Type, gnu.mapping.Procedure):gnu.expr.Expression");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    static Object[] checkKeywords(ObjectType objectType, Expression[] expressionArr, int i, ClassType classType) {
        int length = expressionArr.length;
        int i2 = 0;
        while (true) {
            int i3 = (i2 * 2) + i;
            if (i3 + 1 >= length || !(expressionArr[i3].valueIfConstant() instanceof Keyword)) {
                break;
            }
            i2++;
        }
        ?? r0 = new Object[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            ?? name = ((Keyword) expressionArr[(i4 * 2) + i].valueIfConstant()).getName();
            Object objLookupMember = SlotSet.lookupMember(objectType, name, classType);
            Object method = objLookupMember;
            if (objLookupMember == null) {
                method = objectType.getMethod(ClassExp.slotToMethodName("add", name), SlotSet.type1Array);
            }
            if (method != null) {
                name = method;
            }
            r0[i4] = name;
        }
        return r0;
    }

    private static String getMethodName(Expression[] expressionArr, char c) {
        if (c == 'N') {
            return "<init>";
        }
        int i = c == 'P' ? 2 : 1;
        if (expressionArr.length >= i + 1) {
            return ClassMethods.checkName(expressionArr[i], false);
        }
        return null;
    }

    private static void append(PrimProcedure[] primProcedureArr, int i, StringBuffer stringBuffer) {
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("\n  candidate: ");
            stringBuffer.append(primProcedureArr[i2]);
        }
    }

    protected static PrimProcedure[] getMethods(ObjectType objectType, String str, ClassType classType, Invoke invoke) {
        char c = invoke.kind;
        char c2 = 'V';
        if (c == 'P') {
            c2 = 'P';
        } else if (c != '*' && c != 'V') {
            c2 = 0;
        }
        return ClassMethods.getMethods(objectType, str, c2, classType, invoke.language);
    }

    static int hasKeywordArgument(int i, Expression[] expressionArr) {
        while (i < expressionArr.length) {
            if (expressionArr[i].valueIfConstant() instanceof Keyword) {
                return i;
            }
            i++;
        }
        return expressionArr.length;
    }

    private static long selectApplicable(PrimProcedure[] primProcedureArr, ObjectType objectType, Expression[] expressionArr, int i, int i2, int i3) {
        Type type;
        Type[] typeArr = new Type[i];
        int i4 = 0;
        if (i3 >= 0) {
            typeArr[0] = objectType;
            i4 = 1;
        }
        while (i2 < expressionArr.length && i4 < i) {
            Expression expression = expressionArr[i2];
            if (InlineCalls.checkIntValue(expression) != null) {
                type = Type.intType;
            } else if (InlineCalls.checkLongValue(expression) != null) {
                type = Type.longType;
            } else {
                type = expression.getType();
            }
            typeArr[i4] = type;
            i2++;
            i4++;
        }
        return ClassMethods.selectApplicable(primProcedureArr, typeArr);
    }

    public static synchronized PrimProcedure getStaticMethod(ClassType classType, String str, Expression[] expressionArr) {
        PrimProcedure primProcedure;
        primProcedure = null;
        PrimProcedure[] methods = getMethods(classType, str, null, Invoke.invokeStatic);
        long jSelectApplicable = selectApplicable(methods, classType, expressionArr, expressionArr.length, 0, -1);
        int i = (int) (jSelectApplicable >> 32);
        int i2 = (int) jSelectApplicable;
        int iMostSpecific = -1;
        if (methods != null) {
            if (i > 0) {
                iMostSpecific = MethodProc.mostSpecific(methods, i);
            } else if (i2 == 1) {
                iMostSpecific = 0;
            }
        }
        if (iMostSpecific >= 0) {
            primProcedure = methods[iMostSpecific];
        }
        return primProcedure;
    }
}
