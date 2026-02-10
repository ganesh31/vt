package gnu.expr;

import gnu.bytecode.ClassType;
import gnu.bytecode.CodeAttr;
import gnu.bytecode.Field;
import gnu.bytecode.Method;
import gnu.bytecode.Type;
import gnu.bytecode.Variable;
import gnu.kawa.functions.AddOp;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.EnvironmentKey;
import gnu.mapping.Location;
import gnu.mapping.OutPort;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.math.IntNum;

/* loaded from: classes.dex */
public class SetExp extends AccessExp {
    public static final int BAD_SHORT = 65536;
    public static final int DEFINING_FLAG = 2;
    public static final int GLOBAL_FLAG = 4;
    public static final int HAS_VALUE = 64;
    public static final int PREFER_BINDING2 = 8;
    public static final int PROCEDURE = 16;
    public static final int SET_IF_UNBOUND = 32;
    Expression new_value;

    @Override // gnu.expr.Expression
    protected boolean mustCompile() {
        return false;
    }

    public SetExp(Object obj, Expression expression) {
        this.symbol = obj;
        this.new_value = expression;
    }

    public SetExp(Declaration declaration, Expression expression) {
        this.binding = declaration;
        this.symbol = declaration.getSymbol();
        this.new_value = expression;
    }

    public static SetExp makeDefinition(Object obj, Expression expression) {
        SetExp setExp = new SetExp(obj, expression);
        setExp.setDefining(true);
        return setExp;
    }

    public static SetExp makeDefinition(Declaration declaration, Expression expression) {
        SetExp setExp = new SetExp(declaration, expression);
        setExp.setDefining(true);
        return setExp;
    }

    public final Expression getNewValue() {
        return this.new_value;
    }

    public final boolean isDefining() {
        return (this.flags & 2) != 0;
    }

    public final void setDefining(boolean z) {
        this.flags = z ? this.flags | 2 : this.flags & (-3);
    }

    public final boolean getHasValue() {
        return (this.flags & 64) != 0;
    }

    public final void setHasValue(boolean z) {
        this.flags = z ? this.flags | 64 : this.flags & (-65);
    }

    public final boolean isFuncDef() {
        return (this.flags & 16) != 0;
    }

    public final void setFuncDef(boolean z) {
        this.flags = z ? this.flags | 16 : this.flags & (-17);
    }

    public final boolean isSetIfUnbound() {
        return (this.flags & 32) != 0;
    }

    public final void setSetIfUnbound(boolean z) {
        this.flags = z ? this.flags | 32 : this.flags & (-33);
    }

    @Override // gnu.expr.Expression, gnu.mapping.Procedure
    public void apply(CallContext callContext) throws Throwable {
        Environment current = Environment.getCurrent();
        Symbol symbol = this.symbol instanceof Symbol ? (Symbol) this.symbol : current.getSymbol(this.symbol.toString());
        Object obj = null;
        Language defaultLanguage = Language.getDefaultLanguage();
        if (isFuncDef() && defaultLanguage.hasSeparateFunctionNamespace()) {
            obj = EnvironmentKey.FUNCTION;
        }
        if (isSetIfUnbound()) {
            Location location = current.getLocation(symbol, obj);
            if (!location.isBound()) {
                location.set(this.new_value.eval(current));
            }
            if (getHasValue()) {
                callContext.writeValue(location);
                return;
            }
            return;
        }
        Object objEval = this.new_value.eval(current);
        if (this.binding != null && !(this.binding.context instanceof ModuleExp)) {
            Object[] objArr = callContext.evalFrames[ScopeExp.nesting(this.binding.context)];
            if (this.binding.isIndirectBinding()) {
                if (isDefining()) {
                    objArr[this.binding.evalIndex] = Location.make(symbol);
                }
                ((Location) objArr[this.binding.evalIndex]).set(this.new_value);
            } else {
                objArr[this.binding.evalIndex] = objEval;
            }
        } else if (isDefining()) {
            current.define(symbol, obj, objEval);
        } else {
            current.put(symbol, obj, objEval);
        }
        if (getHasValue()) {
            callContext.writeValue(objEval);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gnu.expr.Expression
    public void compile(Compilation compilation, Target target) {
        SetExp setExp;
        boolean z;
        ReferenceExp referenceExp;
        Declaration declaration;
        Expression expression;
        Expression expression2 = this.new_value;
        if ((expression2 instanceof LambdaExp) && (target instanceof IgnoreTarget) && ((LambdaExp) expression2).getInlineOnly()) {
            return;
        }
        CodeAttr code = compilation.getCode();
        boolean z2 = false;
        boolean z3 = getHasValue() && !(target instanceof IgnoreTarget);
        Declaration declaration2 = this.binding;
        Expression value = declaration2.getValue();
        if ((value instanceof LambdaExp) && (declaration2.context instanceof ModuleExp) && !declaration2.ignorable() && ((LambdaExp) value).getName() != null && value == (expression = this.new_value)) {
            ((LambdaExp) expression).compileSetField(compilation);
        } else if ((declaration2.shouldEarlyInit() || declaration2.isAlias()) && (declaration2.context instanceof ModuleExp) && isDefining() && !declaration2.ignorable()) {
            if (declaration2.shouldEarlyInit()) {
                BindingInitializer.create(declaration2, this.new_value, compilation);
            }
            if (z3) {
                declaration2.load(this, 0, compilation, Target.pushObject);
                z2 = true;
            }
        } else {
            Declaration declarationContextDecl = contextDecl();
            if (!isDefining()) {
                setExp = this;
                while (declaration2 != null && declaration2.isAlias()) {
                    Expression value2 = declaration2.getValue();
                    if (!(value2 instanceof ReferenceExp) || (declaration = (referenceExp = (ReferenceExp) value2).binding) == null || (declarationContextDecl != null && declaration.needsContext())) {
                        break;
                    }
                    declarationContextDecl = referenceExp.contextDecl();
                    setExp = referenceExp;
                    declaration2 = declaration;
                }
            } else {
                setExp = this;
            }
            if (declaration2.ignorable()) {
                this.new_value.compile(compilation, Target.Ignore);
            } else if (declaration2.isAlias() && isDefining()) {
                declaration2.load(this, 2, compilation, Target.pushObject);
                ClassType classTypeMake = ClassType.make("gnu.mapping.IndirectableLocation");
                code.emitCheckcast(classTypeMake);
                this.new_value.compile(compilation, Target.pushObject);
                code.emitInvokeVirtual(classTypeMake.getDeclaredMethod("setAlias", 1));
            } else if (declaration2.isIndirectBinding()) {
                declaration2.load(setExp, 2, compilation, Target.pushObject);
                if (isSetIfUnbound()) {
                    if (z3) {
                        code.emitDup();
                        z = true;
                    } else {
                        z = false;
                    }
                    code.pushScope();
                    code.emitDup();
                    Variable variableAddLocal = code.addLocal(Compilation.typeLocation);
                    code.emitStore(variableAddLocal);
                    code.emitInvokeVirtual(Compilation.typeLocation.getDeclaredMethod("isBound", 0));
                    code.emitIfIntEqZero();
                    code.emitLoad(variableAddLocal);
                    z2 = z;
                }
                this.new_value.compile(compilation, Target.pushObject);
                if (z3 && !isSetIfUnbound()) {
                    code.emitDupX();
                    z2 = true;
                }
                code.emitInvokeVirtual(Compilation.typeLocation.getDeclaredMethod("set", 1));
                if (isSetIfUnbound()) {
                    code.emitFi();
                    code.popScope();
                }
            } else if (declaration2.isSimple()) {
                Type type = declaration2.getType();
                Variable variable = declaration2.getVariable();
                if (variable == null) {
                    variable = declaration2.allocateVariable(code);
                }
                int iCanUseInc = canUseInc(this.new_value, declaration2);
                if (iCanUseInc != 65536) {
                    compilation.getCode().emitInc(variable, (short) iCanUseInc);
                    if (z3) {
                        code.emitLoad(variable);
                        z2 = true;
                    }
                } else {
                    this.new_value.compile(compilation, declaration2);
                    if (z3) {
                        code.emitDup(type);
                        z2 = true;
                    }
                    code.emitStore(variable);
                }
            } else if ((declaration2.context instanceof ClassExp) && declaration2.field == null && !getFlag(16) && ((ClassExp) declaration2.context).isMakingClassPair()) {
                String strSlotToMethodName = ClassExp.slotToMethodName("set", declaration2.getName());
                ClassExp classExp = (ClassExp) declaration2.context;
                Method declaredMethod = classExp.type.getDeclaredMethod(strSlotToMethodName, 1);
                classExp.loadHeapFrame(compilation);
                this.new_value.compile(compilation, declaration2);
                if (z3) {
                    code.emitDupX();
                    z2 = true;
                }
                code.emitInvoke(declaredMethod);
            } else {
                Field field = declaration2.field;
                if (!field.getStaticFlag()) {
                    declaration2.loadOwningObject(declarationContextDecl, compilation);
                }
                Type type2 = field.getType();
                this.new_value.compile(compilation, declaration2);
                compilation.usedClass(field.getDeclaringClass());
                if (field.getStaticFlag()) {
                    if (z3) {
                        code.emitDup(type2);
                        z2 = true;
                    }
                    code.emitPutStatic(field);
                } else {
                    if (z3) {
                        code.emitDupX();
                        z2 = true;
                    }
                    code.emitPutField(field);
                }
            }
        }
        if (z3 && !z2) {
            throw new Error("SetExp.compile: not implemented - return value");
        }
        if (z3) {
            target.compileFromStack(compilation, getType());
        } else {
            compilation.compileConstant(Values.empty, target);
        }
    }

    public static int canUseInc(Expression expression, Declaration declaration) {
        int i;
        Variable variable = declaration.getVariable();
        if (!declaration.isSimple() || variable.getType().getImplementationType().promote() != Type.intType || !(expression instanceof ApplyExp)) {
            return 65536;
        }
        ApplyExp applyExp = (ApplyExp) expression;
        if (applyExp.getArgCount() != 2) {
            return 65536;
        }
        Object objValueIfConstant = applyExp.getFunction().valueIfConstant();
        if (objValueIfConstant == AddOp.$Pl) {
            i = 1;
        } else {
            if (objValueIfConstant != AddOp.$Mn) {
                return 65536;
            }
            i = -1;
        }
        Expression arg = applyExp.getArg(0);
        Expression arg2 = applyExp.getArg(1);
        if ((arg instanceof QuoteExp) && i > 0) {
            arg = arg2;
            arg2 = arg;
        }
        if (!(arg instanceof ReferenceExp)) {
            return 65536;
        }
        ReferenceExp referenceExp = (ReferenceExp) arg;
        if (referenceExp.getBinding() != declaration || referenceExp.getDontDereference()) {
            return 65536;
        }
        Object objValueIfConstant2 = arg2.valueIfConstant();
        if (objValueIfConstant2 instanceof Integer) {
            int iIntValue = ((Integer) objValueIfConstant2).intValue();
            if (i < 0) {
                iIntValue = -iIntValue;
            }
            if (((short) iIntValue) == iIntValue) {
                return iIntValue;
            }
            return 65536;
        }
        if (!(objValueIfConstant2 instanceof IntNum)) {
            return 65536;
        }
        IntNum intNum = (IntNum) objValueIfConstant2;
        int i2 = 32767;
        int i3 = -32767;
        if (i > 0) {
            i3 = -32768;
        } else {
            i2 = 32768;
        }
        if (IntNum.compare(intNum, i3) < 0 || IntNum.compare(intNum, i2) > 0) {
            return 65536;
        }
        return i * intNum.intValue();
    }

    @Override // gnu.expr.Expression
    public final Type getType() {
        return !getHasValue() ? Type.voidType : this.binding == null ? Type.pointer_type : this.binding.getType();
    }

    @Override // gnu.expr.Expression
    protected <R, D> R visit(ExpVisitor<R, D> expVisitor, D d) {
        return expVisitor.visitSetExp(this, d);
    }

    @Override // gnu.expr.Expression
    protected <R, D> void visitChildren(ExpVisitor<R, D> expVisitor, D d) {
        this.new_value = expVisitor.visitAndUpdate(this.new_value, d);
    }

    @Override // gnu.expr.Expression
    public void print(OutPort outPort) {
        outPort.startLogicalBlock(isDefining() ? "(Define" : "(Set", ")", 2);
        outPort.writeSpaceFill();
        printLineColumn(outPort);
        if (this.binding == null || this.symbol.toString() != this.binding.getName()) {
            outPort.print('/');
            outPort.print(this.symbol);
        }
        if (this.binding != null) {
            outPort.print('/');
            outPort.print(this.binding);
        }
        outPort.writeSpaceLinear();
        this.new_value.print(outPort);
        outPort.endLogicalBlock(")");
    }

    @Override // gnu.expr.Expression, gnu.mapping.Procedure
    public String toString() {
        return "SetExp[" + this.symbol + ":=" + this.new_value + ']';
    }
}
