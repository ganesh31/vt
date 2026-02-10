package gnu.commonlisp.lisp;

import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.PropertyTypeConstants;
import gnu.commonlisp.lang.CommonLisp;
import gnu.commonlisp.lang.Lisp2;
import gnu.commonlisp.lang.Symbols;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.Sequence;
import gnu.lists.SimpleVector;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Procedure;
import gnu.mapping.PropertyLocation;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;

/* compiled from: PrimOps.scm */
/* loaded from: classes.dex */
public class PrimOps extends ModuleBody {
    public static final ModuleMethod apply;
    public static final ModuleMethod aref;
    public static final ModuleMethod arrayp;
    public static final ModuleMethod aset;
    public static final ModuleMethod boundp;
    public static final ModuleMethod car;
    public static final ModuleMethod cdr;
    public static final ModuleMethod char$Mnto$Mnstring;
    public static final ModuleMethod fillarray;
    public static final ModuleMethod fset;
    public static final ModuleMethod functionp;
    public static final ModuleMethod get;
    public static final ModuleMethod length;
    public static final ModuleMethod make$Mnstring;
    public static final ModuleMethod plist$Mnget;
    public static final ModuleMethod plist$Mnmember;
    public static final ModuleMethod plist$Mnput;
    public static final ModuleMethod plist$Mnremprop;
    public static final ModuleMethod put;
    public static final ModuleMethod set;
    public static final ModuleMethod setcar;
    public static final ModuleMethod setcdr;
    public static final ModuleMethod setplist;
    public static final ModuleMethod stringp;
    public static final ModuleMethod substring;
    public static final ModuleMethod symbol$Mnfunction;
    public static final ModuleMethod symbol$Mnname;
    public static final ModuleMethod symbol$Mnplist;
    public static final ModuleMethod symbol$Mnvalue;
    public static final ModuleMethod symbolp;
    static final SimpleSymbol Lit31 = (SimpleSymbol) new SimpleSymbol("functionp").readResolve();
    static final SimpleSymbol Lit30 = (SimpleSymbol) new SimpleSymbol("char-to-string").readResolve();
    static final SimpleSymbol Lit29 = (SimpleSymbol) new SimpleSymbol("substring").readResolve();
    static final SimpleSymbol Lit28 = (SimpleSymbol) new SimpleSymbol("make-string").readResolve();
    static final SimpleSymbol Lit27 = (SimpleSymbol) new SimpleSymbol("stringp").readResolve();
    static final SimpleSymbol Lit26 = (SimpleSymbol) new SimpleSymbol("fillarray").readResolve();
    static final SimpleSymbol Lit25 = (SimpleSymbol) new SimpleSymbol("aset").readResolve();
    static final SimpleSymbol Lit24 = (SimpleSymbol) new SimpleSymbol("aref").readResolve();
    static final SimpleSymbol Lit23 = (SimpleSymbol) new SimpleSymbol("arrayp").readResolve();
    static final SimpleSymbol Lit22 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_LENGTH).readResolve();
    static final SimpleSymbol Lit21 = (SimpleSymbol) new SimpleSymbol("apply").readResolve();
    static final SimpleSymbol Lit20 = (SimpleSymbol) new SimpleSymbol("fset").readResolve();
    static final SimpleSymbol Lit19 = (SimpleSymbol) new SimpleSymbol("symbol-function").readResolve();
    static final SimpleSymbol Lit18 = (SimpleSymbol) new SimpleSymbol("set").readResolve();
    static final SimpleSymbol Lit17 = (SimpleSymbol) new SimpleSymbol("symbol-value").readResolve();
    static final SimpleSymbol Lit16 = (SimpleSymbol) new SimpleSymbol("put").readResolve();
    static final SimpleSymbol Lit15 = (SimpleSymbol) new SimpleSymbol("get").readResolve();
    static final SimpleSymbol Lit14 = (SimpleSymbol) new SimpleSymbol("plist-member").readResolve();
    static final SimpleSymbol Lit13 = (SimpleSymbol) new SimpleSymbol("plist-remprop").readResolve();
    static final SimpleSymbol Lit12 = (SimpleSymbol) new SimpleSymbol("plist-put").readResolve();
    static final SimpleSymbol Lit11 = (SimpleSymbol) new SimpleSymbol("plist-get").readResolve();
    static final SimpleSymbol Lit10 = (SimpleSymbol) new SimpleSymbol("setplist").readResolve();
    static final SimpleSymbol Lit9 = (SimpleSymbol) new SimpleSymbol("symbol-plist").readResolve();
    static final SimpleSymbol Lit8 = (SimpleSymbol) new SimpleSymbol("symbol-name").readResolve();
    static final SimpleSymbol Lit7 = (SimpleSymbol) new SimpleSymbol("symbolp").readResolve();
    static final SimpleSymbol Lit6 = (SimpleSymbol) new SimpleSymbol("boundp").readResolve();
    static final SimpleSymbol Lit5 = (SimpleSymbol) new SimpleSymbol("setcdr").readResolve();
    static final SimpleSymbol Lit4 = (SimpleSymbol) new SimpleSymbol("setcar").readResolve();
    static final SimpleSymbol Lit3 = (SimpleSymbol) new SimpleSymbol("cdr").readResolve();
    static final SimpleSymbol Lit2 = (SimpleSymbol) new SimpleSymbol("car").readResolve();
    static final IntNum Lit1 = IntNum.make(0);
    static final SimpleSymbol Lit0 = (SimpleSymbol) new SimpleSymbol("t").readResolve();
    public static final PrimOps $instance = new PrimOps();

    static {
        PrimOps primOps = $instance;
        car = new ModuleMethod(primOps, 1, Lit2, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        cdr = new ModuleMethod(primOps, 2, Lit3, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        setcar = new ModuleMethod(primOps, 3, Lit4, 8194);
        setcdr = new ModuleMethod(primOps, 4, Lit5, 8194);
        boundp = new ModuleMethod(primOps, 5, Lit6, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbolp = new ModuleMethod(primOps, 6, Lit7, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mnname = new ModuleMethod(primOps, 7, Lit8, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mnplist = new ModuleMethod(primOps, 8, Lit9, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        setplist = new ModuleMethod(primOps, 9, Lit10, 8194);
        plist$Mnget = new ModuleMethod(primOps, 10, Lit11, 12290);
        plist$Mnput = new ModuleMethod(primOps, 12, Lit12, 12291);
        plist$Mnremprop = new ModuleMethod(primOps, 13, Lit13, 8194);
        plist$Mnmember = new ModuleMethod(primOps, 14, Lit14, 8194);
        get = new ModuleMethod(primOps, 15, Lit15, 12290);
        put = new ModuleMethod(primOps, 17, Lit16, 12291);
        symbol$Mnvalue = new ModuleMethod(primOps, 18, Lit17, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        set = new ModuleMethod(primOps, 19, Lit18, 8194);
        symbol$Mnfunction = new ModuleMethod(primOps, 20, Lit19, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        fset = new ModuleMethod(primOps, 21, Lit20, 8194);
        apply = new ModuleMethod(primOps, 22, Lit21, -4095);
        length = new ModuleMethod(primOps, 23, Lit22, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        arrayp = new ModuleMethod(primOps, 24, Lit23, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        aref = new ModuleMethod(primOps, 25, Lit24, 8194);
        aset = new ModuleMethod(primOps, 26, Lit25, 12291);
        fillarray = new ModuleMethod(primOps, 27, Lit26, 8194);
        stringp = new ModuleMethod(primOps, 28, Lit27, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mnstring = new ModuleMethod(primOps, 29, Lit28, 8194);
        substring = new ModuleMethod(primOps, 30, Lit29, 12290);
        char$Mnto$Mnstring = new ModuleMethod(primOps, 32, Lit30, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        functionp = new ModuleMethod(primOps, 33, Lit31, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        $instance.run();
    }

    public PrimOps() {
        ModuleInfo.register(this);
    }

    public static Object get(Symbol symbol, Object obj) {
        return get(symbol, obj, LList.Empty);
    }

    public static Object plistGet(Object obj, Object obj2) {
        return plistGet(obj, obj2, Boolean.FALSE);
    }

    public static FString substring(CharSequence charSequence, Object obj) {
        return substring(charSequence, obj, LList.Empty);
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 1) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 2) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 5) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 6) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 7) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 8) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 18) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 20) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 28) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 23) {
            if (!(obj instanceof Sequence)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 24) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 32) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i != 33) {
            return super.match1(moduleMethod, obj, callContext);
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
    }

    public static Object car(Object obj) {
        return obj == LList.Empty ? obj : ((Pair) obj).getCar();
    }

    public static Object cdr(Object obj) {
        return obj == LList.Empty ? obj : ((Pair) obj).getCdr();
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 3) {
            if (!(obj instanceof Pair)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 4) {
            if (!(obj instanceof Pair)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 9) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 10) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 19) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 21) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 25) {
            if (!(obj instanceof SimpleVector)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 27) {
            if (!(obj instanceof SimpleVector)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 29) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i != 30) {
            switch (i) {
                case 13:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 14:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 15:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                default:
                    return super.match2(moduleMethod, obj, obj2, callContext);
            }
        }
        if (!(obj instanceof CharSequence)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    public static void setcar(Pair pair, Object obj) {
        pair.setCar(obj);
    }

    public static void setcdr(Pair pair, Object obj) {
        pair.setCdr(obj);
    }

    public static boolean boundp(Object obj) {
        return Symbols.isBound(obj);
    }

    public static boolean symbolp(Object obj) {
        return Symbols.isSymbol(obj);
    }

    public static Object symbolName(Object obj) {
        return Symbols.getPrintName(obj);
    }

    public static Object symbolPlist(Object obj) {
        return PropertyLocation.getPropertyList(obj);
    }

    public static Object setplist(Object obj, Object obj2) {
        PropertyLocation.setPropertyList(obj, obj2);
        return obj2;
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 10) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 12) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 15) {
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 17) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 26) {
            if (!(obj instanceof SimpleVector)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i != 30) {
            return super.match3(moduleMethod, obj, obj2, obj3, callContext);
        }
        if (!(obj instanceof CharSequence)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.proc = moduleMethod;
        callContext.pc = 3;
        return 0;
    }

    public static Object plistGet(Object obj, Object obj2, Object obj3) {
        return PropertyLocation.plistGet(obj, obj2, obj3);
    }

    public static Object plistPut(Object obj, Object obj2, Object obj3) {
        return PropertyLocation.plistPut(obj, obj2, obj3);
    }

    public static Object plistRemprop(Object obj, Object obj2) {
        return PropertyLocation.plistRemove(obj, obj2);
    }

    public static Object plistMember(Object obj, Object obj2) {
        return PropertyLocation.plistGet(obj, obj2, Values.empty) == Values.empty ? LList.Empty : Lit0;
    }

    public static Object get(Symbol symbol, Object obj, Object obj2) {
        return PropertyLocation.getProperty(symbol, obj, obj2);
    }

    public static void put(Object obj, Object obj2, Object obj3) {
        PropertyLocation.putProperty(obj, obj2, obj3);
    }

    public static Object symbolValue(Object obj) {
        return Environment.getCurrent().get(Symbols.getSymbol(obj));
    }

    public static void set(Object obj, Object obj2) {
        Environment.getCurrent().put(Symbols.getSymbol(obj), obj2);
    }

    public static Object symbolFunction(Object obj) {
        return Symbols.getFunctionBinding(obj);
    }

    public static void fset(Object obj, Object obj2) {
        Symbols.setFunctionBinding(Environment.getCurrent(), obj, obj2);
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        if (moduleMethod.selector != 22) {
            return super.applyN(moduleMethod, objArr);
        }
        Object obj = objArr[0];
        int length2 = objArr.length - 1;
        Object[] objArr2 = new Object[length2];
        while (true) {
            length2--;
            if (length2 < 0) {
                return apply(obj, objArr2);
            }
            objArr2[length2] = objArr[length2 + 1];
        }
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        if (moduleMethod.selector != 22) {
            return super.matchN(moduleMethod, objArr, callContext);
        }
        callContext.values = objArr;
        callContext.proc = moduleMethod;
        callContext.pc = 5;
        return 0;
    }

    public static Object apply(Object obj, Object... objArr) {
        if (misc.isSymbol(obj)) {
            obj = symbolFunction(obj);
        }
        return ((Procedure) obj).applyN(Apply.getArguments(objArr, 0, apply));
    }

    public static int length(Sequence sequence) {
        return sequence.size();
    }

    public static boolean arrayp(Object obj) {
        return obj instanceof SimpleVector;
    }

    public static Object aref(SimpleVector simpleVector, int i) {
        return simpleVector.get(i);
    }

    public static Object aset(SimpleVector simpleVector, int i, Object obj) {
        simpleVector.set(i, obj);
        return obj;
    }

    public static Object fillarray(SimpleVector simpleVector, Object obj) {
        simpleVector.fill(obj);
        return obj;
    }

    public static boolean stringp(Object obj) {
        return obj instanceof CharSequence;
    }

    public static FString makeString(int i, Object obj) {
        return new FString(i, CommonLisp.asChar(obj));
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
        int i = moduleMethod.selector;
        if (i == 3) {
            try {
                setcar((Pair) obj, obj2);
                return Values.empty;
            } catch (ClassCastException e) {
                throw new WrongType(e, "setcar", 1, obj);
            }
        }
        if (i == 4) {
            try {
                setcdr((Pair) obj, obj2);
                return Values.empty;
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "setcdr", 1, obj);
            }
        }
        if (i == 9) {
            return setplist(obj, obj2);
        }
        if (i == 10) {
            return plistGet(obj, obj2);
        }
        if (i == 19) {
            set(obj, obj2);
            return Values.empty;
        }
        if (i == 21) {
            fset(obj, obj2);
            return Values.empty;
        }
        if (i == 25) {
            try {
                try {
                    return aref((SimpleVector) obj, ((Number) obj2).intValue());
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "aref", 2, obj2);
                }
            } catch (ClassCastException e4) {
                throw new WrongType(e4, "aref", 1, obj);
            }
        }
        if (i == 27) {
            try {
                return fillarray((SimpleVector) obj, obj2);
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "fillarray", 1, obj);
            }
        }
        if (i == 29) {
            try {
                return makeString(((Number) obj).intValue(), obj2);
            } catch (ClassCastException e6) {
                throw new WrongType(e6, "make-string", 1, obj);
            }
        }
        if (i != 30) {
            switch (i) {
                case 13:
                    return plistRemprop(obj, obj2);
                case 14:
                    return plistMember(obj, obj2);
                case 15:
                    try {
                        return get((Symbol) obj, obj2);
                    } catch (ClassCastException e7) {
                        throw new WrongType(e7, "get", 1, obj);
                    }
                default:
                    return super.apply2(moduleMethod, obj, obj2);
            }
        }
        try {
            return substring((CharSequence) obj, obj2);
        } catch (ClassCastException e8) {
            throw new WrongType(e8, "substring", 1, obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
        int i = moduleMethod.selector;
        if (i == 10) {
            return plistGet(obj, obj2, obj3);
        }
        if (i == 12) {
            return plistPut(obj, obj2, obj3);
        }
        if (i == 15) {
            try {
                return get((Symbol) obj, obj2, obj3);
            } catch (ClassCastException e) {
                throw new WrongType(e, "get", 1, obj);
            }
        }
        if (i == 17) {
            put(obj, obj2, obj3);
            return Values.empty;
        }
        if (i != 26) {
            if (i != 30) {
                return super.apply3(moduleMethod, obj, obj2, obj3);
            }
            try {
                return substring((CharSequence) obj, obj2, obj3);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "substring", 1, obj);
            }
        }
        try {
            try {
                return aset((SimpleVector) obj, ((Number) obj2).intValue(), obj3);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "aset", 2, obj2);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "aset", 1, obj);
        }
    }

    public static FString substring(CharSequence charSequence, Object obj, Object obj2) throws Throwable {
        if (obj2 == LList.Empty) {
            obj2 = Integer.valueOf(strings.stringLength(charSequence));
        }
        if (Scheme.numLss.apply2(obj2, Lit1) != Boolean.FALSE) {
            obj2 = AddOp.$Mn.apply2(Integer.valueOf(strings.stringLength(charSequence)), obj2);
        }
        if (Scheme.numLss.apply2(obj, Lit1) != Boolean.FALSE) {
            obj = AddOp.$Mn.apply2(Integer.valueOf(strings.stringLength(charSequence)), obj);
        }
        return new FString(charSequence, ((Number) obj).intValue(), ((Number) AddOp.$Mn.apply2(obj2, obj)).intValue());
    }

    public static FString charToString(Object obj) {
        return new FString(1, CommonLisp.asChar(obj));
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        int i = moduleMethod.selector;
        if (i == 1) {
            return car(obj);
        }
        if (i == 2) {
            return cdr(obj);
        }
        if (i == 5) {
            return boundp(obj) ? Lisp2.TRUE : LList.Empty;
        }
        if (i == 6) {
            return symbolp(obj) ? Lisp2.TRUE : LList.Empty;
        }
        if (i == 7) {
            return symbolName(obj);
        }
        if (i == 8) {
            return symbolPlist(obj);
        }
        if (i == 18) {
            return symbolValue(obj);
        }
        if (i == 20) {
            return symbolFunction(obj);
        }
        if (i == 28) {
            return stringp(obj) ? Lisp2.TRUE : LList.Empty;
        }
        if (i == 23) {
            try {
                return Integer.valueOf(length((Sequence) obj));
            } catch (ClassCastException e) {
                throw new WrongType(e, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj);
            }
        }
        if (i == 24) {
            return arrayp(obj) ? Lisp2.TRUE : LList.Empty;
        }
        if (i == 32) {
            return charToString(obj);
        }
        if (i != 33) {
            return super.apply1(moduleMethod, obj);
        }
        return functionp(obj) ? Lisp2.TRUE : LList.Empty;
    }

    public static boolean functionp(Object obj) {
        return obj instanceof Procedure;
    }
}
