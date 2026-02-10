package gnu.kawa.functions;

import gnu.expr.Declaration;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.mapping.Procedure;
import gnu.mapping.ProcedureN;
import gnu.mapping.Values;

/* loaded from: classes.dex */
public class Map extends ProcedureN {
    final Declaration applyFieldDecl;
    final ApplyToArgs applyToArgs;
    boolean collect;
    final IsEq isEq;

    public Map(boolean z, ApplyToArgs applyToArgs, Declaration declaration, IsEq isEq) {
        super(z ? "map" : "for-each");
        this.collect = z;
        this.applyToArgs = applyToArgs;
        this.applyFieldDecl = declaration;
        this.isEq = isEq;
        setProperty(Procedure.validateApplyKey, "gnu.kawa.functions.CompileMisc:validateApplyMap");
    }

    public static Object map1(Procedure procedure, Object obj) throws Throwable {
        LList lList = LList.Empty;
        Pair pair = null;
        while (obj != LList.Empty) {
            Pair pair2 = (Pair) obj;
            Pair pair3 = new Pair(procedure.apply1(pair2.getCar()), LList.Empty);
            if (pair == null) {
                lList = pair3;
            } else {
                pair.setCdr(pair3);
            }
            obj = pair2.getCdr();
            pair = pair3;
        }
        return lList;
    }

    public static void forEach1(Procedure procedure, Object obj) throws Throwable {
        while (obj != LList.Empty) {
            Pair pair = (Pair) obj;
            procedure.apply1(pair.getCar());
            obj = pair.getCdr();
        }
    }

    @Override // gnu.mapping.ProcedureN, gnu.mapping.Procedure
    public Object apply2(Object obj, Object obj2) throws Throwable {
        if (obj instanceof Procedure) {
            Procedure procedure = (Procedure) obj;
            if (this.collect) {
                return map1(procedure, obj2);
            }
            forEach1(procedure, obj2);
            return Values.empty;
        }
        return applyN(new Object[]{obj, obj2});
    }

    @Override // gnu.mapping.ProcedureN, gnu.mapping.Procedure
    public Object applyN(Object[] objArr) throws Throwable {
        Object obj;
        Object[] objArr2;
        Procedure procedure;
        int i = 1;
        int length = objArr.length - 1;
        if (length == 1 && (objArr[0] instanceof Procedure)) {
            Procedure procedure2 = (Procedure) objArr[0];
            if (this.collect) {
                return map1(procedure2, objArr[1]);
            }
            forEach1(procedure2, objArr[1]);
            return Values.empty;
        }
        Pair pair = null;
        if (this.collect) {
            obj = LList.Empty;
        } else {
            obj = Values.empty;
        }
        Object[] objArr3 = new Object[length];
        System.arraycopy(objArr, 1, objArr3, 0, length);
        if (objArr[0] instanceof Procedure) {
            procedure = (Procedure) objArr[0];
            objArr2 = new Object[length];
            i = 0;
        } else {
            objArr2 = new Object[length + 1];
            objArr2[0] = objArr[0];
            procedure = this.applyToArgs;
        }
        while (true) {
            for (int i2 = 0; i2 < length; i2++) {
                Object obj2 = objArr3[i2];
                if (obj2 == LList.Empty) {
                    return obj;
                }
                Pair pair2 = (Pair) obj2;
                objArr2[i + i2] = pair2.getCar();
                objArr3[i2] = pair2.getCdr();
            }
            Object objApplyN = procedure.applyN(objArr2);
            if (this.collect) {
                Pair pair3 = new Pair(objApplyN, LList.Empty);
                if (pair == null) {
                    obj = pair3;
                } else {
                    pair.setCdr(pair3);
                }
                pair = pair3;
            }
        }
    }
}
