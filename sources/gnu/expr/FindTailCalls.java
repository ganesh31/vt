package gnu.expr;

import gnu.bytecode.Type;

/* loaded from: classes.dex */
public class FindTailCalls extends ExpExpVisitor<Expression> {
    public static void findTailCalls(Expression expression, Compilation compilation) {
        FindTailCalls findTailCalls = new FindTailCalls();
        findTailCalls.setContext(compilation);
        findTailCalls.visit(expression, expression);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitExpression(Expression expression, Expression expression2) {
        return (Expression) super.visitExpression(expression, expression);
    }

    public Expression[] visitExps(Expression[] expressionArr) {
        int length = expressionArr.length;
        for (int i = 0; i < length; i++) {
            Expression expression = expressionArr[i];
            expressionArr[i] = visit(expression, expression);
        }
        return expressionArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    @Override // gnu.expr.ExpVisitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression visitApplyExp(gnu.expr.ApplyExp r6, gnu.expr.Expression r7) {
        /*
            r5 = this;
            gnu.expr.LambdaExp r0 = r5.currentLambda
            gnu.expr.Expression r0 = r0.body
            r1 = 0
            r2 = 1
            if (r7 != r0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 == 0) goto L10
            r6.setTailCall(r2)
        L10:
            gnu.expr.LambdaExp r3 = r5.currentLambda
            r6.context = r3
            gnu.expr.Expression r3 = r6.func
            boolean r3 = r3 instanceof gnu.expr.ReferenceExp
            r4 = 0
            if (r3 == 0) goto L4e
            gnu.expr.Expression r1 = r6.func
            gnu.expr.ReferenceExp r1 = (gnu.expr.ReferenceExp) r1
            gnu.expr.Declaration r1 = r1.binding
            gnu.expr.Declaration r1 = gnu.expr.Declaration.followAliases(r1)
            if (r1 == 0) goto L83
            r2 = 2048(0x800, double:1.012E-320)
            boolean r2 = r1.getFlag(r2)
            if (r2 != 0) goto L35
            gnu.expr.ApplyExp r2 = r1.firstCall
            r6.nextCall = r2
            r1.firstCall = r6
        L35:
            gnu.expr.Compilation r2 = r5.getCompilation()
            r1.setCanCall()
            boolean r2 = r2.mustCompile
            if (r2 != 0) goto L43
            r1.setCanRead()
        L43:
            gnu.expr.Expression r1 = r1.getValue()
            boolean r2 = r1 instanceof gnu.expr.LambdaExp
            if (r2 == 0) goto L83
            gnu.expr.LambdaExp r1 = (gnu.expr.LambdaExp) r1
            goto L84
        L4e:
            gnu.expr.Expression r3 = r6.func
            boolean r3 = r3 instanceof gnu.expr.LambdaExp
            if (r3 == 0) goto L66
            gnu.expr.Expression r3 = r6.func
            boolean r3 = r3 instanceof gnu.expr.ClassExp
            if (r3 != 0) goto L66
            gnu.expr.Expression r3 = r6.func
            gnu.expr.LambdaExp r3 = (gnu.expr.LambdaExp) r3
            r5.visitLambdaExp(r3, r1)
            r3.setCanCall(r2)
            r1 = r3
            goto L84
        L66:
            gnu.expr.Expression r1 = r6.func
            boolean r1 = r1 instanceof gnu.expr.QuoteExp
            if (r1 == 0) goto L79
            gnu.expr.Expression r1 = r6.func
            gnu.expr.QuoteExp r1 = (gnu.expr.QuoteExp) r1
            java.lang.Object r1 = r1.getValue()
            gnu.kawa.functions.AppendValues r2 = gnu.kawa.functions.AppendValues.appendValues
            if (r1 != r2) goto L79
            goto L83
        L79:
            gnu.expr.Expression r1 = r6.func
            gnu.expr.Expression r2 = r6.func
            gnu.expr.Expression r1 = r5.visitExpression(r1, r2)
            r6.func = r1
        L83:
            r1 = r4
        L84:
            if (r1 == 0) goto Lb8
            gnu.expr.Expression r2 = r1.returnContinuation
            if (r2 != r7) goto L8b
            goto Lb8
        L8b:
            gnu.expr.LambdaExp r2 = r5.currentLambda
            if (r1 != r2) goto L92
            if (r0 == 0) goto L92
            goto Lb8
        L92:
            if (r0 == 0) goto La7
            java.util.Set<gnu.expr.LambdaExp> r7 = r1.tailCallers
            if (r7 != 0) goto L9f
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            r1.tailCallers = r7
        L9f:
            java.util.Set<gnu.expr.LambdaExp> r7 = r1.tailCallers
            gnu.expr.LambdaExp r0 = r5.currentLambda
            r7.add(r0)
            goto Lb8
        La7:
            gnu.expr.Expression r0 = r1.returnContinuation
            if (r0 != 0) goto Lb2
            r1.returnContinuation = r7
            gnu.expr.LambdaExp r7 = r5.currentLambda
            r1.inlineHome = r7
            goto Lb8
        Lb2:
            gnu.expr.ApplyExp r7 = gnu.expr.LambdaExp.unknownContinuation
            r1.returnContinuation = r7
            r1.inlineHome = r4
        Lb8:
            gnu.expr.Expression[] r7 = r6.args
            gnu.expr.Expression[] r7 = r5.visitExps(r7)
            r6.args = r7
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.expr.FindTailCalls.visitApplyExp(gnu.expr.ApplyExp, gnu.expr.Expression):gnu.expr.Expression");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitBlockExp(BlockExp blockExp, Expression expression) {
        blockExp.body = (Expression) blockExp.body.visit(this, expression);
        if (blockExp.exitBody != null) {
            blockExp.exitBody = (Expression) blockExp.exitBody.visit(this, blockExp.exitBody);
        }
        return blockExp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitBeginExp(BeginExp beginExp, Expression expression) {
        int i = beginExp.length - 1;
        int i2 = 0;
        while (i2 <= i) {
            beginExp.exps[i2] = (Expression) beginExp.exps[i2].visit(this, i2 == i ? expression : beginExp.exps[i2]);
            i2++;
        }
        return beginExp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitFluidLetExp(FluidLetExp fluidLetExp, Expression expression) {
        for (Declaration declarationFirstDecl = fluidLetExp.firstDecl(); declarationFirstDecl != null; declarationFirstDecl = declarationFirstDecl.nextDecl()) {
            declarationFirstDecl.setCanRead(true);
            if (declarationFirstDecl.base != null) {
                declarationFirstDecl.base.setCanRead(true);
            }
        }
        visitLetDecls(fluidLetExp);
        fluidLetExp.body = (Expression) fluidLetExp.body.visit(this, fluidLetExp.body);
        postVisitDecls(fluidLetExp);
        return fluidLetExp;
    }

    void visitLetDecls(LetExp letExp) {
        Declaration declarationFirstDecl = letExp.firstDecl();
        int length = letExp.inits.length;
        int i = 0;
        while (i < length) {
            Expression expressionVisitSetExp = visitSetExp(declarationFirstDecl, letExp.inits[i]);
            if (expressionVisitSetExp == QuoteExp.undefined_exp) {
                Expression value = declarationFirstDecl.getValue();
                if ((value instanceof LambdaExp) || (value != expressionVisitSetExp && (value instanceof QuoteExp))) {
                    expressionVisitSetExp = value;
                }
            }
            letExp.inits[i] = expressionVisitSetExp;
            i++;
            declarationFirstDecl = declarationFirstDecl.nextDecl();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitLetExp(LetExp letExp, Expression expression) {
        visitLetDecls(letExp);
        letExp.body = (Expression) letExp.body.visit(this, expression);
        postVisitDecls(letExp);
        return letExp;
    }

    public void postVisitDecls(ScopeExp scopeExp) {
        Declaration declarationContextDecl;
        for (Declaration declarationFirstDecl = scopeExp.firstDecl(); declarationFirstDecl != null; declarationFirstDecl = declarationFirstDecl.nextDecl()) {
            Expression value = declarationFirstDecl.getValue();
            if (value instanceof LambdaExp) {
                LambdaExp lambdaExp = (LambdaExp) value;
                if (declarationFirstDecl.getCanRead()) {
                    lambdaExp.setCanRead(true);
                }
                if (declarationFirstDecl.getCanCall()) {
                    lambdaExp.setCanCall(true);
                }
            }
            if (declarationFirstDecl.getFlag(1024L) && (value instanceof ReferenceExp) && (declarationContextDecl = ((ReferenceExp) value).contextDecl()) != null && declarationContextDecl.isPrivate()) {
                declarationContextDecl.setFlag(524288L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitIfExp(IfExp ifExp, Expression expression) {
        ifExp.test = (Expression) ifExp.test.visit(this, ifExp.test);
        ifExp.then_clause = (Expression) ifExp.then_clause.visit(this, expression);
        Expression expression2 = ifExp.else_clause;
        if (expression2 != null) {
            ifExp.else_clause = (Expression) expression2.visit(this, expression);
        }
        return ifExp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitLambdaExp(LambdaExp lambdaExp, Expression expression) {
        visitLambdaExp(lambdaExp, true);
        return lambdaExp;
    }

    final void visitLambdaExp(LambdaExp lambdaExp, boolean z) {
        LambdaExp lambdaExp2 = this.currentLambda;
        this.currentLambda = lambdaExp;
        if (z) {
            lambdaExp.setCanRead(true);
        }
        try {
            if (lambdaExp.defaultArgs != null) {
                lambdaExp.defaultArgs = visitExps(lambdaExp.defaultArgs);
            }
            if (this.exitValue == null && lambdaExp.body != null) {
                lambdaExp.body = (Expression) lambdaExp.body.visit(this, lambdaExp.getInlineOnly() ? lambdaExp : lambdaExp.body);
            }
            this.currentLambda = lambdaExp2;
            postVisitDecls(lambdaExp);
        } catch (Throwable th) {
            this.currentLambda = lambdaExp2;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitClassExp(ClassExp classExp, Expression expression) {
        LambdaExp lambdaExp = this.currentLambda;
        this.currentLambda = classExp;
        try {
            for (LambdaExp lambdaExp2 = classExp.firstChild; lambdaExp2 != null; lambdaExp2 = lambdaExp2.nextSibling) {
                if (this.exitValue != null) {
                    break;
                }
                visitLambdaExp(lambdaExp2, false);
            }
            return classExp;
        } finally {
            this.currentLambda = lambdaExp;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitReferenceExp(ReferenceExp referenceExp, Expression expression) {
        Declaration declarationFollowAliases = Declaration.followAliases(referenceExp.binding);
        if (declarationFollowAliases != null) {
            Type type = declarationFollowAliases.type;
            if (type != null && type.isVoid()) {
                return QuoteExp.voidExp;
            }
            declarationFollowAliases.setCanRead(true);
        }
        Declaration declarationContextDecl = referenceExp.contextDecl();
        if (declarationContextDecl != null) {
            declarationContextDecl.setCanRead(true);
        }
        return referenceExp;
    }

    final Expression visitSetExp(Declaration declaration, Expression expression) {
        if (declaration != null && declaration.getValue() == expression && (expression instanceof LambdaExp) && !(expression instanceof ClassExp) && !declaration.isPublic()) {
            LambdaExp lambdaExp = (LambdaExp) expression;
            visitLambdaExp(lambdaExp, false);
            return lambdaExp;
        }
        return (Expression) expression.visit(this, expression);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitSetExp(SetExp setExp, Expression expression) {
        Declaration declarationFollowAliases = setExp.binding;
        if (declarationFollowAliases != null && declarationFollowAliases.isAlias()) {
            if (setExp.isDefining()) {
                setExp.new_value = (Expression) setExp.new_value.visit(this, setExp.new_value);
                return setExp;
            }
            declarationFollowAliases = Declaration.followAliases(declarationFollowAliases);
        }
        Declaration declarationContextDecl = setExp.contextDecl();
        if (declarationContextDecl != null) {
            declarationContextDecl.setCanRead(true);
        }
        Expression expressionVisitSetExp = visitSetExp(declarationFollowAliases, setExp.new_value);
        if (declarationFollowAliases != null && (declarationFollowAliases.context instanceof LetExp) && expressionVisitSetExp == declarationFollowAliases.getValue() && ((expressionVisitSetExp instanceof LambdaExp) || (expressionVisitSetExp instanceof QuoteExp))) {
            return QuoteExp.voidExp;
        }
        setExp.new_value = expressionVisitSetExp;
        return setExp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitTryExp(TryExp tryExp, Expression expression) {
        tryExp.try_clause = (Expression) tryExp.try_clause.visit(this, tryExp.finally_clause == null ? expression : tryExp.try_clause);
        for (CatchClause next = tryExp.catch_clauses; this.exitValue == null && next != null; next = next.getNext()) {
            next.body = (Expression) next.body.visit(this, tryExp.finally_clause == null ? expression : next.body);
        }
        Expression expression2 = tryExp.finally_clause;
        if (expression2 != null) {
            tryExp.finally_clause = (Expression) expression2.visit(this, expression2);
        }
        return tryExp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gnu.expr.ExpVisitor
    public Expression visitSynchronizedExp(SynchronizedExp synchronizedExp, Expression expression) {
        synchronizedExp.object = (Expression) synchronizedExp.object.visit(this, synchronizedExp.object);
        synchronizedExp.body = (Expression) synchronizedExp.body.visit(this, synchronizedExp.body);
        return synchronizedExp;
    }
}
