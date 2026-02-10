package kawa.standard;

import gnu.bytecode.ClassType;
import gnu.expr.Compilation;
import gnu.expr.Declaration;
import gnu.expr.Expression;
import gnu.expr.ModuleExp;
import gnu.expr.QuoteExp;
import gnu.expr.ScopeExp;
import gnu.kawa.reflect.Invoke;
import gnu.lists.LList;
import gnu.lists.Pair;
import java.util.Vector;
import kawa.lang.Syntax;
import kawa.lang.Translator;

/* loaded from: classes.dex */
public class define_member_alias extends Syntax {
    public static final define_member_alias define_member_alias;

    static {
        define_member_alias define_member_aliasVar = new define_member_alias();
        define_member_alias = define_member_aliasVar;
        define_member_aliasVar.setName("define-member-alias");
    }

    @Override // kawa.lang.Syntax
    public boolean scanForDefinitions(Pair pair, Vector vector, ScopeExp scopeExp, Translator translator) {
        if ((pair.getCdr() instanceof Pair) && !(translator.currentScope() instanceof ModuleExp)) {
            Pair pair2 = (Pair) pair.getCdr();
            if (pair2.getCar() instanceof String) {
                Declaration declarationAddDeclaration = scopeExp.addDeclaration((String) pair2.getCar(), Compilation.typeSymbol);
                declarationAddDeclaration.setIndirectBinding(true);
                vector.addElement(Translator.makePair(pair, this, Translator.makePair(pair2, declarationAddDeclaration, pair2.getCdr())));
                return true;
            }
        }
        return super.scanForDefinitions(pair, vector, scopeExp, translator);
    }

    @Override // kawa.lang.Syntax
    public Expression rewriteForm(Pair pair, Translator translator) {
        String name;
        Object cdr = pair.getCdr();
        if (cdr instanceof Pair) {
            Pair pair2 = (Pair) cdr;
            if ((pair2.getCar() instanceof String) || (pair2.getCar() instanceof Declaration)) {
                if (pair2.getCdr() instanceof Pair) {
                    Object car = pair2.getCar();
                    if (car instanceof Declaration) {
                        name = ((Declaration) car).getName();
                    } else {
                        name = (String) car;
                    }
                    Pair pair3 = (Pair) pair2.getCdr();
                    Expression expressionRewrite = null;
                    Expression expressionRewrite2 = translator.rewrite(pair3.getCar());
                    Object cdr2 = pair3.getCdr();
                    if (cdr2 == LList.Empty) {
                        expressionRewrite = new QuoteExp(Compilation.mangleName(name));
                    } else if (cdr2 instanceof Pair) {
                        Pair pair4 = (Pair) cdr2;
                        if (pair4.getCdr() == LList.Empty) {
                            expressionRewrite = translator.rewrite(pair4.getCar());
                        }
                    }
                    if (expressionRewrite != null) {
                        return Invoke.makeInvokeStatic(ClassType.make("gnu.kawa.reflect.ClassMemberConstraint"), "define", new Expression[]{new QuoteExp(name), expressionRewrite2, expressionRewrite});
                    }
                }
                return translator.syntaxError("invalid syntax for " + getName());
            }
        }
        return translator.syntaxError("missing name in " + getName());
    }
}
