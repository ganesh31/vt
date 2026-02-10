package kawa.lib;

import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.PropertyTypeConstants;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.expr.Special;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.DivideOp;
import gnu.kawa.lispexpr.LangObjType;
import gnu.lists.Consumer;
import gnu.lists.FVector;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.Sequence;
import gnu.mapping.CallContext;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.standard.Scheme;
import kawa.standard.append;

/* compiled from: srfi95.scm */
/* loaded from: classes.dex */
public class srfi95 extends ModuleBody {
    public static final ModuleMethod $Pcsort$Mnlist;
    public static final ModuleMethod $Pcsort$Mnvector;
    public static final ModuleMethod $Pcvector$Mnsort$Ex;
    static final ModuleMethod identity;
    public static final ModuleMethod merge;
    public static final ModuleMethod merge$Ex;
    public static final ModuleMethod sort;
    public static final ModuleMethod sort$Ex;
    public static final ModuleMethod sorted$Qu;
    static final SimpleSymbol Lit12 = (SimpleSymbol) new SimpleSymbol("sort").readResolve();
    static final SimpleSymbol Lit11 = (SimpleSymbol) new SimpleSymbol("%sort-vector").readResolve();
    static final SimpleSymbol Lit10 = (SimpleSymbol) new SimpleSymbol("%vector-sort!").readResolve();
    static final SimpleSymbol Lit9 = (SimpleSymbol) new SimpleSymbol("sort!").readResolve();
    static final SimpleSymbol Lit8 = (SimpleSymbol) new SimpleSymbol("%sort-list").readResolve();
    static final SimpleSymbol Lit7 = (SimpleSymbol) new SimpleSymbol("merge!").readResolve();
    static final SimpleSymbol Lit6 = (SimpleSymbol) new SimpleSymbol("merge").readResolve();
    static final SimpleSymbol Lit5 = (SimpleSymbol) new SimpleSymbol("sorted?").readResolve();
    static final SimpleSymbol Lit4 = (SimpleSymbol) new SimpleSymbol("identity").readResolve();
    static final IntNum Lit3 = IntNum.make(0);
    static final IntNum Lit2 = IntNum.make(1);
    static final IntNum Lit1 = IntNum.make(2);
    static final IntNum Lit0 = IntNum.make(-1);
    public static final srfi95 $instance = new srfi95();

    public static void $PcSortVector(Sequence sequence, Object obj) throws Throwable {
        $PcSortVector(sequence, obj, Boolean.FALSE);
    }

    static {
        srfi95 srfi95Var = $instance;
        identity = new ModuleMethod(srfi95Var, 1, Lit4, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sorted$Qu = new ModuleMethod(srfi95Var, 2, Lit5, 12290);
        merge = new ModuleMethod(srfi95Var, 4, Lit6, 16387);
        merge$Ex = new ModuleMethod(srfi95Var, 6, Lit7, 16387);
        $Pcsort$Mnlist = new ModuleMethod(srfi95Var, 8, Lit8, 12291);
        sort$Ex = new ModuleMethod(srfi95Var, 9, Lit9, 12290);
        $Pcvector$Mnsort$Ex = new ModuleMethod(srfi95Var, 11, Lit10, 12291);
        $Pcsort$Mnvector = new ModuleMethod(srfi95Var, 12, Lit11, 12290);
        sort = new ModuleMethod(srfi95Var, 14, Lit12, 12290);
        $instance.run();
    }

    public srfi95() {
        ModuleInfo.register(this);
    }

    static Object identity(Object obj) {
        return obj;
    }

    public static Object isSorted(Object obj, Object obj2) {
        return isSorted(obj, obj2, identity);
    }

    public static Object merge(Object obj, Object obj2, Object obj3) {
        return merge(obj, obj2, obj3, identity);
    }

    public static Object merge$Ex(Object obj, Object obj2, Object obj3) {
        return sort$ClMerge$Ex(obj, obj2, obj3, identity);
    }

    public static Object sort(Sequence sequence, Object obj) {
        return sort(sequence, obj, Boolean.FALSE);
    }

    public static Object sort$Ex(Sequence sequence, Object obj) {
        return sort$Ex(sequence, obj, Boolean.FALSE);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        return moduleMethod.selector == 1 ? identity(obj) : super.apply1(moduleMethod, obj);
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        if (moduleMethod.selector != 1) {
            return super.match1(moduleMethod, obj, callContext);
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 2) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 9) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 12) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i != 14) {
            return super.match2(moduleMethod, obj, obj2, callContext);
        }
        if (!(obj instanceof Sequence)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 2) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 4) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 6) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 14) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 8) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 9) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 11) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i != 12) {
            return super.match3(moduleMethod, obj, obj2, obj3, callContext);
        }
        if (!(obj instanceof Sequence)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.proc = moduleMethod;
        callContext.pc = 3;
        return 0;
    }

    public static Object isSorted(Object obj, Object obj2, Object obj3) throws Throwable {
        if (lists.isNull(obj)) {
            return Boolean.TRUE;
        }
        if (obj instanceof Sequence) {
            try {
                Sequence sequence = (Sequence) obj;
                int size = sequence.size() - 1;
                boolean z = size <= 1;
                if (z) {
                    return z ? Boolean.TRUE : Boolean.FALSE;
                }
                Object objValueOf = Integer.valueOf(size - 1);
                Object objApply2 = Scheme.applyToArgs.apply2(obj3, sequence.get(size));
                while (true) {
                    try {
                        boolean zIsNegative = numbers.isNegative(LangObjType.coerceRealNum(objValueOf));
                        if (zIsNegative) {
                            return zIsNegative ? Boolean.TRUE : Boolean.FALSE;
                        }
                        try {
                            Object objApply22 = Scheme.applyToArgs.apply2(obj3, sequence.get(((Number) objValueOf).intValue()));
                            Object objApply3 = Scheme.applyToArgs.apply3(obj2, objApply22, objApply2);
                            if (objApply3 == Boolean.FALSE) {
                                return objApply3;
                            }
                            objValueOf = AddOp.$Pl.apply2(Lit0, objValueOf);
                            objApply2 = objApply22;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "gnu.lists.Sequence.get(int)", 2, objValueOf);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "negative?", 1, objValueOf);
                    }
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "arr", -2, obj);
            }
        } else {
            if (lists.isNull(lists.cdr.apply1(obj))) {
                return Boolean.TRUE;
            }
            Object objApply23 = Scheme.applyToArgs.apply2(obj3, lists.car.apply1(obj));
            Object objApply1 = lists.cdr.apply1(obj);
            while (true) {
                boolean zIsNull = lists.isNull(objApply1);
                if (zIsNull) {
                    return zIsNull ? Boolean.TRUE : Boolean.FALSE;
                }
                Object objApply24 = Scheme.applyToArgs.apply2(obj3, lists.car.apply1(objApply1));
                Object objApply32 = Scheme.applyToArgs.apply3(obj2, objApply24, objApply23);
                try {
                    int i = ((objApply32 != Boolean.FALSE ? 1 : 0) + 1) & 1;
                    if (i == 0) {
                        return i != 0 ? Boolean.TRUE : Boolean.FALSE;
                    }
                    objApply1 = lists.cdr.apply1(objApply1);
                    objApply23 = objApply24;
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "x", -2, objApply32);
                }
            }
        }
    }

    public static Object merge(Object obj, Object obj2, Object obj3, Object obj4) {
        frame frameVar = new frame();
        frameVar.less$Qu = obj3;
        frameVar.key = obj4;
        return lists.isNull(obj) ? obj2 : lists.isNull(obj2) ? obj : frameVar.lambda1loop(lists.car.apply1(obj), Scheme.applyToArgs.apply2(frameVar.key, lists.car.apply1(obj)), lists.cdr.apply1(obj), lists.car.apply1(obj2), Scheme.applyToArgs.apply2(frameVar.key, lists.car.apply1(obj2)), lists.cdr.apply1(obj2));
    }

    @Override // gnu.expr.ModuleBody
    public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 4) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i != 6) {
            return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.value4 = obj4;
        callContext.proc = moduleMethod;
        callContext.pc = 4;
        return 0;
    }

    /* compiled from: srfi95.scm */
    public class frame extends ModuleBody {
        Object key;
        Object less$Qu;

        public Object lambda1loop(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            if (Scheme.applyToArgs.apply3(this.less$Qu, obj5, obj2) != Boolean.FALSE) {
                if (lists.isNull(obj6)) {
                    return lists.cons(obj4, lists.cons(obj, obj3));
                }
                return lists.cons(obj4, lambda1loop(obj, obj2, obj3, lists.car.apply1(obj6), Scheme.applyToArgs.apply2(this.key, lists.car.apply1(obj6)), lists.cdr.apply1(obj6)));
            }
            if (lists.isNull(obj3)) {
                return lists.cons(obj, lists.cons(obj4, obj6));
            }
            return lists.cons(obj, lambda1loop(lists.car.apply1(obj3), Scheme.applyToArgs.apply2(this.key, lists.car.apply1(obj3)), lists.cdr.apply1(obj3), obj4, obj5, obj6));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object sort$ClMerge$Ex(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        frame1 frame1Var = new frame1();
        frame1Var.less$Qu = obj3;
        frame1Var.key = obj4;
        if (!lists.isNull(obj)) {
            if (lists.isNull(obj2)) {
                return obj;
            }
            Object objApply2 = Scheme.applyToArgs.apply2(frame1Var.key, lists.car.apply1(obj));
            Object objApply22 = Scheme.applyToArgs.apply2(frame1Var.key, lists.car.apply1(obj2));
            if (Scheme.applyToArgs.apply3(frame1Var.less$Qu, objApply22, objApply2) != Boolean.FALSE) {
                if (lists.isNull(lists.cdr.apply1(obj2))) {
                    try {
                        ((Pair) obj2).setCdr(obj);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "set-cdr!", 1, obj2);
                    }
                } else {
                    frame1Var.lambda3loop(obj2, obj, objApply2, lists.cdr.apply1(obj2), Scheme.applyToArgs.apply2(frame1Var.key, lists.cadr.apply1(obj2)));
                }
            } else {
                if (lists.isNull(lists.cdr.apply1(obj))) {
                    try {
                        ((Pair) obj).setCdr(obj2);
                        return obj;
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "set-cdr!", 1, obj);
                    }
                }
                frame1Var.lambda3loop(obj, lists.cdr.apply1(obj), Scheme.applyToArgs.apply2(frame1Var.key, lists.cadr.apply1(obj)), obj2, objApply22);
                return obj;
            }
        }
        return obj2;
    }

    /* compiled from: srfi95.scm */
    public class frame1 extends ModuleBody {
        Object key;
        Object less$Qu;

        public Object lambda3loop(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            if (Scheme.applyToArgs.apply3(this.less$Qu, obj5, obj3) != Boolean.FALSE) {
                try {
                    ((Pair) obj).setCdr(obj4);
                    if (lists.isNull(lists.cdr.apply1(obj4))) {
                        try {
                            ((Pair) obj4).setCdr(obj2);
                            return Values.empty;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "set-cdr!", 1, obj4);
                        }
                    }
                    return lambda3loop(obj4, obj2, obj3, lists.cdr.apply1(obj4), Scheme.applyToArgs.apply2(this.key, lists.cadr.apply1(obj4)));
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "set-cdr!", 1, obj);
                }
            }
            try {
                ((Pair) obj).setCdr(obj2);
                if (lists.isNull(lists.cdr.apply1(obj2))) {
                    try {
                        ((Pair) obj2).setCdr(obj4);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "set-cdr!", 1, obj2);
                    }
                }
                return lambda3loop(obj2, lists.cdr.apply1(obj2), Scheme.applyToArgs.apply2(this.key, lists.cadr.apply1(obj2)), obj4, obj5);
            } catch (ClassCastException e4) {
                throw new WrongType(e4, "set-cdr!", 1, obj);
            }
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = moduleMethod.selector;
        if (i == 4) {
            return merge(obj, obj2, obj3, obj4);
        }
        if (i != 6) {
            return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
        }
        return sort$ClMerge$Ex(obj, obj2, obj3, obj4);
    }

    public static Object $PcSortList(Object obj, Object obj2, Object obj3) throws Throwable {
        frame0 frame0Var = new frame0();
        frame0Var.seq = obj;
        frame0Var.less$Qu = obj2;
        frame0Var.keyer = Special.undefined;
        frame0Var.keyer = obj3 != Boolean.FALSE ? lists.car : identity;
        if (obj3 != Boolean.FALSE) {
            for (Object objApply1 = frame0Var.seq; !lists.isNull(objApply1); objApply1 = lists.cdr.apply1(objApply1)) {
                try {
                    ((Pair) objApply1).setCar(lists.cons(Scheme.applyToArgs.apply2(obj3, lists.car.apply1(objApply1)), lists.car.apply1(objApply1)));
                } catch (ClassCastException e) {
                    throw new WrongType(e, "set-car!", 1, objApply1);
                }
            }
            Object obj4 = frame0Var.seq;
            try {
                frame0Var.seq = frame0Var.lambda2step(Integer.valueOf(lists.length((LList) obj4)));
                for (Object objApply12 = frame0Var.seq; !lists.isNull(objApply12); objApply12 = lists.cdr.apply1(objApply12)) {
                    try {
                        ((Pair) objApply12).setCar(lists.cdar.apply1(objApply12));
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "set-car!", 1, objApply12);
                    }
                }
                return frame0Var.seq;
            } catch (ClassCastException e3) {
                throw new WrongType(e3, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj4);
            }
        }
        Object obj5 = frame0Var.seq;
        try {
            return frame0Var.lambda2step(Integer.valueOf(lists.length((LList) obj5)));
        } catch (ClassCastException e4) {
            throw new WrongType(e4, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj5);
        }
    }

    /* compiled from: srfi95.scm */
    public class frame0 extends ModuleBody {
        Object keyer;
        Object less$Qu;
        Object seq;

        public Object lambda2step(Object obj) throws Throwable {
            if (Scheme.numGrt.apply2(obj, srfi95.Lit1) != Boolean.FALSE) {
                Object objApply2 = DivideOp.quotient.apply2(obj, srfi95.Lit1);
                return srfi95.sort$ClMerge$Ex(lambda2step(objApply2), lambda2step(AddOp.$Mn.apply2(obj, objApply2)), this.less$Qu, this.keyer);
            }
            if (Scheme.numEqu.apply2(obj, srfi95.Lit1) != Boolean.FALSE) {
                Object objApply1 = lists.car.apply1(this.seq);
                Object objApply12 = lists.cadr.apply1(this.seq);
                Object obj2 = this.seq;
                this.seq = lists.cddr.apply1(this.seq);
                if (Scheme.applyToArgs.apply3(this.less$Qu, Scheme.applyToArgs.apply2(this.keyer, objApply12), Scheme.applyToArgs.apply2(this.keyer, objApply1)) != Boolean.FALSE) {
                    try {
                        ((Pair) obj2).setCar(objApply12);
                        Object objApply13 = lists.cdr.apply1(obj2);
                        try {
                            ((Pair) objApply13).setCar(objApply1);
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "set-car!", 1, objApply13);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "set-car!", 1, obj2);
                    }
                }
                Object objApply14 = lists.cdr.apply1(obj2);
                try {
                    ((Pair) objApply14).setCdr(LList.Empty);
                    return obj2;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "set-cdr!", 1, objApply14);
                }
            }
            if (Scheme.numEqu.apply2(obj, srfi95.Lit2) != Boolean.FALSE) {
                Object obj3 = this.seq;
                this.seq = lists.cdr.apply1(this.seq);
                try {
                    ((Pair) obj3).setCdr(LList.Empty);
                    return obj3;
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "set-cdr!", 1, obj3);
                }
            }
            return LList.Empty;
        }
    }

    static Object rank$Mn1Array$To$List(Sequence sequence) {
        Object objCons = LList.Empty;
        for (int size = sequence.size() - 1; size >= 0; size--) {
            objCons = lists.cons(sequence.get(size), objCons);
        }
        return objCons;
    }

    public static Object sort$Ex(Sequence sequence, Object obj, Object obj2) throws Throwable {
        if (lists.isList(sequence)) {
            Object obj$PcSortList = $PcSortList(sequence, obj, obj2);
            if (obj$PcSortList == sequence) {
                return sequence;
            }
            Object objApply1 = obj$PcSortList;
            while (lists.cdr.apply1(objApply1) != sequence) {
                objApply1 = lists.cdr.apply1(objApply1);
            }
            try {
                ((Pair) objApply1).setCdr(obj$PcSortList);
                Object objApply12 = lists.car.apply1(sequence);
                Object objApply13 = lists.cdr.apply1(sequence);
                try {
                    ((Pair) sequence).setCar(lists.car.apply1(obj$PcSortList));
                    try {
                        ((Pair) sequence).setCdr(lists.cdr.apply1(obj$PcSortList));
                        try {
                            ((Pair) obj$PcSortList).setCar(objApply12);
                            try {
                                ((Pair) obj$PcSortList).setCdr(objApply13);
                                return sequence;
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "set-cdr!", 1, obj$PcSortList);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "set-car!", 1, obj$PcSortList);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "set-cdr!", 1, sequence);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "set-car!", 1, sequence);
                }
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "set-cdr!", 1, objApply1);
            }
        }
        return $PcVectorSort$Ex(sequence, obj, obj2);
    }

    public static Object $PcVectorSort$Ex(Sequence sequence, Object obj, Object obj2) throws Throwable {
        Object obj$PcSortList = $PcSortList(rank$Mn1Array$To$List(sequence), obj, obj2);
        Object objApply2 = Lit3;
        while (!lists.isNull(obj$PcSortList)) {
            sequence.set(((Number) objApply2).intValue(), lists.car.apply1(obj$PcSortList));
            obj$PcSortList = lists.cdr.apply1(obj$PcSortList);
            objApply2 = AddOp.$Pl.apply2(objApply2, Lit2);
        }
        return sequence;
    }

    public static void $PcSortVector(Sequence sequence, Object obj, Object obj2) throws Throwable {
        FVector fVectorMakeVector = vectors.makeVector(sequence.size());
        Object obj$PcSortList = $PcSortList(rank$Mn1Array$To$List(sequence), obj, obj2);
        Object objApply2 = Lit3;
        while (!lists.isNull(obj$PcSortList)) {
            try {
                fVectorMakeVector.set(((Number) objApply2).intValue(), lists.car.apply1(obj$PcSortList));
                obj$PcSortList = lists.cdr.apply1(obj$PcSortList);
                objApply2 = AddOp.$Pl.apply2(objApply2, Lit2);
            } catch (ClassCastException e) {
                throw new WrongType(e, "vector-set!", 1, objApply2);
            }
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) throws Throwable {
        int i = moduleMethod.selector;
        if (i == 2) {
            return isSorted(obj, obj2);
        }
        if (i == 9) {
            try {
                return sort$Ex((Sequence) obj, obj2);
            } catch (ClassCastException e) {
                throw new WrongType(e, "sort!", 1, obj);
            }
        }
        if (i == 12) {
            try {
                $PcSortVector((Sequence) obj, obj2);
                return Values.empty;
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "%sort-vector", 1, obj);
            }
        }
        if (i != 14) {
            return super.apply2(moduleMethod, obj, obj2);
        }
        try {
            return sort((Sequence) obj, obj2);
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "sort", 1, obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) throws Throwable {
        int i = moduleMethod.selector;
        if (i == 2) {
            return isSorted(obj, obj2, obj3);
        }
        if (i == 4) {
            return merge(obj, obj2, obj3);
        }
        if (i == 6) {
            return merge$Ex(obj, obj2, obj3);
        }
        if (i == 14) {
            try {
                return sort((Sequence) obj, obj2, obj3);
            } catch (ClassCastException e) {
                throw new WrongType(e, "sort", 1, obj);
            }
        }
        if (i == 8) {
            return $PcSortList(obj, obj2, obj3);
        }
        if (i == 9) {
            try {
                return sort$Ex((Sequence) obj, obj2, obj3);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "sort!", 1, obj);
            }
        }
        if (i == 11) {
            try {
                return $PcVectorSort$Ex((Sequence) obj, obj2, obj3);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "%vector-sort!", 1, obj);
            }
        }
        if (i == 12) {
            try {
                $PcSortVector((Sequence) obj, obj2, obj3);
                return Values.empty;
            } catch (ClassCastException e4) {
                throw new WrongType(e4, "%sort-vector", 1, obj);
            }
        }
        return super.apply3(moduleMethod, obj, obj2, obj3);
    }

    public static Object sort(Sequence sequence, Object obj, Object obj2) throws Throwable {
        if (lists.isList(sequence)) {
            return $PcSortList(append.append$V(new Object[]{sequence, LList.Empty}), obj, obj2);
        }
        $PcSortVector(sequence, obj, obj2);
        return Values.empty;
    }
}
