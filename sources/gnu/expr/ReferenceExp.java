package gnu.expr;

import gnu.bytecode.Type;
import gnu.kawa.util.IdentityHashTable;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.EnvironmentKey;
import gnu.mapping.Location;
import gnu.mapping.OutPort;
import gnu.mapping.Procedure;
import gnu.mapping.Symbol;
import gnu.mapping.UnboundLocationException;

/* loaded from: classes.dex */
public class ReferenceExp extends AccessExp {
    public static final int DONT_DEREFERENCE = 2;
    public static final int PREFER_BINDING2 = 8;
    public static final int PROCEDURE_NAME = 4;
    public static final int TYPE_NAME = 16;
    static int counter;
    int id;

    @Override // gnu.expr.Expression
    protected boolean mustCompile() {
        return false;
    }

    public final boolean getDontDereference() {
        return (this.flags & 2) != 0;
    }

    public final void setDontDereference(boolean z) {
        setFlag(z, 2);
    }

    public final boolean isUnknown() {
        return Declaration.isUnknown(this.binding);
    }

    public final boolean isProcedureName() {
        return (this.flags & 4) != 0;
    }

    public final void setProcedureName(boolean z) {
        setFlag(z, 4);
    }

    public ReferenceExp(Object obj) {
        int i = counter + 1;
        counter = i;
        this.id = i;
        this.symbol = obj;
    }

    public ReferenceExp(Object obj, Declaration declaration) {
        int i = counter + 1;
        counter = i;
        this.id = i;
        this.symbol = obj;
        this.binding = declaration;
    }

    public ReferenceExp(Declaration declaration) {
        this(declaration.getSymbol(), declaration);
    }

    @Override // gnu.expr.Expression
    public final Object valueIfConstant() {
        Expression value;
        if (this.binding == null || (value = this.binding.getValue()) == null) {
            return null;
        }
        return value.valueIfConstant();
    }

    @Override // gnu.expr.Expression, gnu.mapping.Procedure
    public void apply(CallContext callContext) throws Throwable {
        Object location;
        Object objEval;
        if (this.binding != null && this.binding.isAlias() && !getDontDereference() && (this.binding.value instanceof ReferenceExp)) {
            ReferenceExp referenceExp = (ReferenceExp) this.binding.value;
            if (referenceExp.getDontDereference() && referenceExp.binding != null) {
                Expression value = referenceExp.binding.getValue();
                if ((value instanceof QuoteExp) || (value instanceof ReferenceExp) || (value instanceof LambdaExp)) {
                    value.apply(callContext);
                    return;
                }
            }
            objEval = this.binding.value.eval(callContext);
        } else {
            Object objEval2 = null;
            if (this.binding != null && this.binding.field != null && this.binding.field.getDeclaringClass().isExisting() && (!getDontDereference() || this.binding.isIndirectBinding())) {
                try {
                    if (!this.binding.field.getStaticFlag()) {
                        objEval2 = contextDecl().getValue().eval(callContext);
                    }
                    objEval = this.binding.field.getReflectField().get(objEval2);
                } catch (Exception e) {
                    throw new UnboundLocationException("exception evaluating " + this.symbol + " from " + this.binding.field + " - " + e, this);
                }
            } else if (this.binding != null && (((this.binding.value instanceof QuoteExp) || (this.binding.value instanceof LambdaExp)) && this.binding.value != QuoteExp.undefined_exp && (!getDontDereference() || this.binding.isIndirectBinding()))) {
                objEval = this.binding.value.eval(callContext);
            } else {
                if (this.binding == null || ((this.binding.context instanceof ModuleExp) && !this.binding.isPrivate())) {
                    Environment current = Environment.getCurrent();
                    Symbol symbol = this.symbol instanceof Symbol ? (Symbol) this.symbol : current.getSymbol(this.symbol.toString());
                    if (getFlag(8) && isProcedureName()) {
                        objEval2 = EnvironmentKey.FUNCTION;
                    }
                    if (getDontDereference()) {
                        location = current.getLocation(symbol, objEval2);
                    } else {
                        String str = Location.UNBOUND;
                        location = current.get(symbol, objEval2, str);
                        if (location == str) {
                            throw new UnboundLocationException(symbol, this);
                        }
                    }
                    callContext.writeValue(location);
                    return;
                }
                objEval = callContext.evalFrames[ScopeExp.nesting(this.binding.context)][this.binding.evalIndex];
            }
        }
        if (!getDontDereference() && this.binding.isIndirectBinding()) {
            objEval = ((Location) objEval).get();
        }
        callContext.writeValue(objEval);
    }

    @Override // gnu.expr.Expression
    public void compile(Compilation compilation, Target target) {
        if ((target instanceof ConsumerTarget) && ((ConsumerTarget) target).compileWrite(this, compilation)) {
            return;
        }
        this.binding.load(this, this.flags, compilation, target);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gnu.expr.Expression
    protected Expression deepCopy(IdentityHashTable identityHashTable) {
        ReferenceExp referenceExp = new ReferenceExp(identityHashTable.get(this.symbol, this.symbol), (Declaration) identityHashTable.get(this.binding, this.binding));
        referenceExp.flags = getFlags();
        return referenceExp;
    }

    @Override // gnu.expr.Expression
    protected <R, D> R visit(ExpVisitor<R, D> expVisitor, D d) {
        return expVisitor.visitReferenceExp(this, d);
    }

    @Override // gnu.expr.Expression
    public Expression validateApply(ApplyExp applyExp, InlineCalls inlineCalls, Type type, Declaration declaration) {
        Expression value;
        Declaration declaration2 = this.binding;
        if (declaration2 != null && !declaration2.getFlag(65536L)) {
            Declaration declarationFollowAliases = Declaration.followAliases(declaration2);
            if (!declarationFollowAliases.isIndirectBinding() && (value = declarationFollowAliases.getValue()) != null) {
                return value.validateApply(applyExp, inlineCalls, type, declarationFollowAliases);
            }
        } else if (getSymbol() instanceof Symbol) {
            Object function = Environment.getCurrent().getFunction((Symbol) getSymbol(), null);
            if (function instanceof Procedure) {
                return new QuoteExp(function).validateApply(applyExp, inlineCalls, type, null);
            }
        }
        applyExp.visitArgs(inlineCalls);
        return applyExp;
    }

    @Override // gnu.expr.Expression
    public void print(OutPort outPort) {
        outPort.print("(Ref/");
        outPort.print(this.id);
        if (this.symbol != null && (this.binding == null || this.symbol.toString() != this.binding.getName())) {
            outPort.print('/');
            outPort.print(this.symbol);
        }
        if (this.binding != null) {
            outPort.print('/');
            outPort.print(this.binding);
        }
        outPort.print(")");
    }

    @Override // gnu.expr.Expression
    public Type getType() {
        Expression value;
        Declaration declaration = this.binding;
        if (declaration == null || declaration.isFluid()) {
            return Type.pointer_type;
        }
        if (getDontDereference()) {
            return Compilation.typeLocation;
        }
        Declaration declarationFollowAliases = Declaration.followAliases(declaration);
        Type type = declarationFollowAliases.getType();
        if ((type == null || type == Type.pointer_type) && (value = declarationFollowAliases.getValue()) != null && value != QuoteExp.undefined_exp) {
            Expression expression = declarationFollowAliases.value;
            declarationFollowAliases.value = null;
            Type type2 = value.getType();
            declarationFollowAliases.value = expression;
            type = type2;
        }
        return type == Type.toStringType ? Type.javalangStringType : type;
    }

    @Override // gnu.expr.Expression
    public boolean isSingleValue() {
        if (this.binding == null || !this.binding.getFlag(262144L)) {
            return super.isSingleValue();
        }
        return true;
    }

    @Override // gnu.expr.Expression
    public boolean side_effects() {
        return this.binding == null || !this.binding.isLexical();
    }

    @Override // gnu.expr.Expression, gnu.mapping.Procedure
    public String toString() {
        return "RefExp/" + this.symbol + '/' + this.id + '/';
    }
}
