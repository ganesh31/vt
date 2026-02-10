package gnu.expr;

/* loaded from: classes.dex */
public abstract class ExpExpVisitor<D> extends ExpVisitor<Expression, D> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // gnu.expr.ExpVisitor
    protected Expression defaultValue(Expression expression, D d) {
        return expression;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression update(Expression expression, Expression expression2) {
        return expression2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gnu.expr.ExpVisitor
    protected /* bridge */ /* synthetic */ Expression defaultValue(Expression expression, Object obj) {
        return defaultValue(expression, (Expression) obj);
    }
}
