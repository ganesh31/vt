package gnu.expr;

import gnu.bytecode.ClassType;
import gnu.bytecode.CodeAttr;
import gnu.bytecode.Method;
import gnu.bytecode.PrimType;
import gnu.bytecode.Scope;
import gnu.bytecode.Type;
import gnu.bytecode.Variable;
import gnu.kawa.reflect.OccurrenceType;

/* loaded from: classes.dex */
public class ConsumerTarget extends Target {
    Variable consumer;
    boolean isContextTarget;

    public ConsumerTarget(Variable variable) {
        this.consumer = variable;
    }

    public Variable getConsumerVariable() {
        return this.consumer;
    }

    public final boolean isContextTarget() {
        return this.isContextTarget;
    }

    public static Target makeContextTarget(Compilation compilation) {
        CodeAttr code = compilation.getCode();
        compilation.loadCallContext();
        code.emitGetField(Compilation.typeCallContext.getDeclaredField("consumer"));
        Variable variableAddVariable = code.getCurrentScope().addVariable(code, Compilation.typeConsumer, "$result");
        code.emitStore(variableAddVariable);
        ConsumerTarget consumerTarget = new ConsumerTarget(variableAddVariable);
        consumerTarget.isContextTarget = true;
        return consumerTarget;
    }

    public static void compileUsingConsumer(Expression expression, Compilation compilation, Target target) {
        if ((target instanceof ConsumerTarget) || (target instanceof IgnoreTarget)) {
            expression.compile(compilation, target);
        } else {
            ClassType classType = Compilation.typeValues;
            compileUsingConsumer(expression, compilation, target, classType.getDeclaredMethod("make", 0), classType.getDeclaredMethod("canonicalize", 0));
        }
    }

    public static void compileUsingConsumer(Expression expression, Compilation compilation, Target target, Method method, Method method2) {
        Type type;
        CodeAttr code = compilation.getCode();
        Scope scopePushScope = code.pushScope();
        if (method.getName() == "<init>") {
            ClassType declaringClass = method.getDeclaringClass();
            code.emitNew(declaringClass);
            code.emitDup(declaringClass);
            code.emitInvoke(method);
            type = declaringClass;
        } else {
            Type returnType = method.getReturnType();
            code.emitInvokeStatic(method);
            type = returnType;
        }
        Variable variableAddVariable = scopePushScope.addVariable(code, type, null);
        ConsumerTarget consumerTarget = new ConsumerTarget(variableAddVariable);
        code.emitStore(variableAddVariable);
        expression.compile(compilation, consumerTarget);
        code.emitLoad(variableAddVariable);
        if (method2 != null) {
            code.emitInvoke(method2);
        }
        code.popScope();
        Type returnType2 = type;
        if (method2 != null) {
            returnType2 = method2.getReturnType();
        }
        target.compileFromStack(compilation, returnType2);
    }

    @Override // gnu.expr.Target
    public void compileFromStack(Compilation compilation, Type type) {
        compileFromStack(compilation, type, -1);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x002f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void compileFromStack(gnu.expr.Compilation r8, gnu.bytecode.Type r9, int r10) {
        /*
            r7 = this;
            gnu.bytecode.CodeAttr r8 = r8.getCode()
            gnu.bytecode.Type r9 = r9.getImplementationType()
            boolean r0 = r9 instanceof gnu.bytecode.PrimType
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L5a
            java.lang.String r0 = r9.getSignature()
            char r0 = r0.charAt(r2)
            r4 = 70
            if (r0 == r4) goto L54
            r4 = 83
            if (r0 == r4) goto L4e
            r4 = 86
            if (r0 == r4) goto L4d
            r4 = 90
            if (r0 == r4) goto L47
            r4 = 73
            if (r0 == r4) goto L4e
            r4 = 74
            if (r0 == r4) goto L41
            switch(r0) {
                case 66: goto L4e;
                case 67: goto L3c;
                case 68: goto L35;
                default: goto L32;
            }
        L32:
            r4 = r1
            r5 = r4
            goto L81
        L35:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.doubleType
            java.lang.String r5 = "writeDouble"
        L3a:
            r6 = 1
            goto L82
        L3c:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.charType
            java.lang.String r5 = "append"
            goto L81
        L41:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.longType
            java.lang.String r5 = "writeLong"
            goto L3a
        L47:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.booleanType
            java.lang.String r5 = "writeBoolean"
            goto L81
        L4d:
            return
        L4e:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.intType
            java.lang.String r5 = "writeInt"
            goto L81
        L54:
            gnu.bytecode.PrimType r4 = gnu.bytecode.Type.floatType
            java.lang.String r5 = "writeFloat"
            goto L81
        L5a:
            if (r10 == r3) goto L7b
            boolean r0 = gnu.kawa.reflect.OccurrenceType.itemCountIsOne(r9)
            if (r0 == 0) goto L63
            goto L7b
        L63:
            gnu.bytecode.ClassType r9 = gnu.expr.Compilation.typeValues
            r0 = 2
            java.lang.String r1 = "writeValues"
            gnu.bytecode.Method r9 = r9.getDeclaredMethod(r1, r0)
            gnu.bytecode.Variable r0 = r7.consumer
            r8.emitLoad(r0)
            if (r10 != 0) goto L77
            r8.emitSwap()
        L77:
            r8.emitInvokeStatic(r9)
            return
        L7b:
            gnu.bytecode.ClassType r4 = gnu.bytecode.Type.pointer_type
            java.lang.String r5 = "writeObject"
            r0 = 0
        L81:
            r6 = 0
        L82:
            if (r10 < 0) goto L85
            goto La5
        L85:
            if (r6 == 0) goto L9d
            r8.pushScope()
            gnu.bytecode.Variable r9 = r8.addLocal(r9)
            r8.emitStore(r9)
            gnu.bytecode.Variable r10 = r7.consumer
            r8.emitLoad(r10)
            r8.emitLoad(r9)
            r8.popScope()
            goto La5
        L9d:
            gnu.bytecode.Variable r9 = r7.consumer
            r8.emitLoad(r9)
            r8.emitSwap()
        La5:
            if (r5 == 0) goto Lb1
            gnu.bytecode.Type[] r9 = new gnu.bytecode.Type[r3]
            r9[r2] = r4
            gnu.bytecode.ClassType r10 = gnu.expr.Compilation.typeConsumer
            gnu.bytecode.Method r1 = r10.getDeclaredMethod(r5, r9)
        Lb1:
            if (r1 == 0) goto Lb6
            r8.emitInvokeInterface(r1)
        Lb6:
            r9 = 67
            if (r0 != r9) goto Lbd
            r8.emitPop(r3)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.expr.ConsumerTarget.compileFromStack(gnu.expr.Compilation, gnu.bytecode.Type, int):void");
    }

    public boolean compileWrite(Expression expression, Compilation compilation) {
        Type implementationType = expression.getType().getImplementationType();
        if ((!(implementationType instanceof PrimType) || implementationType.isVoid()) && !OccurrenceType.itemCountIsOne(implementationType)) {
            return false;
        }
        compilation.getCode().emitLoad(this.consumer);
        expression.compile(compilation, StackTarget.getInstance(implementationType));
        compileFromStack(compilation, implementationType, 1);
        return true;
    }

    @Override // gnu.expr.Target
    public Type getType() {
        return Compilation.scmSequenceType;
    }
}
