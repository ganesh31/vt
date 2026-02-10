package gnu.bytecode;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class VarEnumerator implements Enumeration {
    Scope currentScope;
    Variable next;
    Scope topScope;

    public VarEnumerator(Scope scope) {
        this.topScope = scope;
        reset();
    }

    public final void reset() {
        Scope scope = this.topScope;
        this.currentScope = scope;
        if (scope != null) {
            Variable variableFirstVar = scope.firstVar();
            this.next = variableFirstVar;
            if (variableFirstVar == null) {
                fixup();
            }
        }
    }

    private void fixup() {
        while (this.next == null) {
            if (this.currentScope.firstChild != null) {
                this.currentScope = this.currentScope.firstChild;
            } else {
                while (this.currentScope.nextSibling == null) {
                    Scope scope = this.currentScope;
                    if (scope == this.topScope) {
                        return;
                    } else {
                        this.currentScope = scope.parent;
                    }
                }
                this.currentScope = this.currentScope.nextSibling;
            }
            this.next = this.currentScope.firstVar();
        }
    }

    public final Variable nextVar() {
        Variable variable = this.next;
        if (variable != null) {
            Variable variableNextVar = variable.nextVar();
            this.next = variableNextVar;
            if (variableNextVar == null) {
                fixup();
            }
        }
        return variable;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.next != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Variable variableNextVar = nextVar();
        if (variableNextVar != null) {
            return variableNextVar;
        }
        throw new NoSuchElementException("VarEnumerator");
    }
}
