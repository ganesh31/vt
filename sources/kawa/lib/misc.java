package kawa.lib;

import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.messaging.Constants;
import gnu.expr.GenericProc;
import gnu.expr.Keyword;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.expr.Symbols;
import gnu.kawa.lispexpr.LangObjType;
import gnu.kawa.lispexpr.LispLanguage;
import gnu.kawa.xml.KNode;
import gnu.lists.Consumer;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Namespace;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import gnu.text.Path;
import kawa.Version;
import kawa.lang.Promise;
import kawa.standard.Scheme;
import kawa.standard.throw_name;

/* compiled from: misc.scm */
/* loaded from: classes.dex */
public class misc extends ModuleBody {
    public static final ModuleMethod add$Mnprocedure$Mnproperties;
    public static final ModuleMethod base$Mnuri;
    public static final ModuleMethod boolean$Qu;
    public static final ModuleMethod dynamic$Mnwind;
    public static final ModuleMethod environment$Mnbound$Qu;
    public static final ModuleMethod error;
    public static final ModuleMethod force;
    public static final ModuleMethod gentemp;
    public static final ModuleMethod interaction$Mnenvironment;
    static final ModuleMethod lambda$Fn1;
    static final ModuleMethod lambda$Fn2;
    public static final ModuleMethod namespace$Mnprefix;
    public static final ModuleMethod namespace$Mnuri;
    public static final ModuleMethod null$Mnenvironment;
    public static final GenericProc procedure$Mnproperty = null;
    static final ModuleMethod procedure$Mnproperty$Fn3;
    public static final ModuleMethod procedure$Qu;
    public static final ModuleMethod scheme$Mnimplementation$Mnversion;
    public static final ModuleMethod scheme$Mnreport$Mnenvironment;
    public static final ModuleMethod set$Mnprocedure$Mnproperty$Ex;
    public static final ModuleMethod string$Mn$Grsymbol;
    public static final GenericProc symbol$Eq$Qu = null;
    public static final ModuleMethod symbol$Mn$Grstring;
    public static final ModuleMethod symbol$Mnlocal$Mnname;
    public static final ModuleMethod symbol$Mnnamespace;
    public static final ModuleMethod symbol$Mnnamespace$Mnuri;
    public static final ModuleMethod symbol$Mnprefix;
    public static final ModuleMethod symbol$Qu;
    public static final ModuleMethod values;
    static final SimpleSymbol Lit28 = (SimpleSymbol) new SimpleSymbol("add-procedure-properties").readResolve();
    static final SimpleSymbol Lit27 = (SimpleSymbol) new SimpleSymbol("gentemp").readResolve();
    static final SimpleSymbol Lit26 = (SimpleSymbol) new SimpleSymbol("base-uri").readResolve();
    static final SimpleSymbol Lit25 = (SimpleSymbol) new SimpleSymbol(Constants.IPC_BUNDLE_KEY_SEND_ERROR).readResolve();
    static final SimpleSymbol Lit24 = (SimpleSymbol) new SimpleSymbol("force").readResolve();
    static final SimpleSymbol Lit23 = (SimpleSymbol) new SimpleSymbol("dynamic-wind").readResolve();
    static final SimpleSymbol Lit22 = (SimpleSymbol) new SimpleSymbol("procedure-property").readResolve();
    static final SimpleSymbol Lit21 = (SimpleSymbol) new SimpleSymbol("set-procedure-property!").readResolve();
    static final SimpleSymbol Lit20 = (SimpleSymbol) new SimpleSymbol("scheme-implementation-version").readResolve();
    static final SimpleSymbol Lit19 = (SimpleSymbol) new SimpleSymbol("interaction-environment").readResolve();
    static final SimpleSymbol Lit18 = (SimpleSymbol) new SimpleSymbol("scheme-report-environment").readResolve();
    static final SimpleSymbol Lit17 = (SimpleSymbol) new SimpleSymbol("null-environment").readResolve();
    static final SimpleSymbol Lit16 = (SimpleSymbol) new SimpleSymbol("environment-bound?").readResolve();
    static final SimpleSymbol Lit15 = (SimpleSymbol) new SimpleSymbol("values").readResolve();
    static final SimpleSymbol Lit14 = (SimpleSymbol) new SimpleSymbol("procedure?").readResolve();
    static final SimpleSymbol Lit13 = (SimpleSymbol) new SimpleSymbol("string->symbol").readResolve();
    static final SimpleSymbol Lit12 = (SimpleSymbol) new SimpleSymbol("namespace-prefix").readResolve();
    static final SimpleSymbol Lit11 = (SimpleSymbol) new SimpleSymbol("namespace-uri").readResolve();
    static final SimpleSymbol Lit10 = (SimpleSymbol) new SimpleSymbol("symbol-prefix").readResolve();
    static final SimpleSymbol Lit9 = (SimpleSymbol) new SimpleSymbol("symbol-namespace-uri").readResolve();
    static final SimpleSymbol Lit8 = (SimpleSymbol) new SimpleSymbol("symbol-namespace").readResolve();
    static final SimpleSymbol Lit7 = (SimpleSymbol) new SimpleSymbol("symbol-local-name").readResolve();
    static final SimpleSymbol Lit6 = (SimpleSymbol) new SimpleSymbol("symbol->string").readResolve();
    static final SimpleSymbol Lit5 = (SimpleSymbol) new SimpleSymbol("symbol?").readResolve();
    static final SimpleSymbol Lit4 = (SimpleSymbol) new SimpleSymbol("boolean?").readResolve();
    static final SimpleSymbol Lit3 = (SimpleSymbol) new SimpleSymbol("misc-error").readResolve();
    static final Keyword Lit2 = Keyword.make("setter");
    static final IntNum Lit1 = IntNum.make(5);
    static final IntNum Lit0 = IntNum.make(4);
    public static final misc $instance = new misc();

    static {
        misc miscVar = $instance;
        boolean$Qu = new ModuleMethod(miscVar, 3, Lit4, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Qu = new ModuleMethod(miscVar, 4, Lit5, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mn$Grstring = new ModuleMethod(miscVar, 5, Lit6, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        ModuleMethod moduleMethod = new ModuleMethod(miscVar, 6, null, 8194);
        moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/kawa/lib/misc.scm:25");
        lambda$Fn1 = moduleMethod;
        ModuleMethod moduleMethod2 = new ModuleMethod(miscVar, 7, null, -4094);
        moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/kawa/lib/misc.scm:27");
        lambda$Fn2 = moduleMethod2;
        symbol$Mnlocal$Mnname = new ModuleMethod(miscVar, 8, Lit7, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mnnamespace = new ModuleMethod(miscVar, 9, Lit8, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mnnamespace$Mnuri = new ModuleMethod(miscVar, 10, Lit9, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        symbol$Mnprefix = new ModuleMethod(miscVar, 11, Lit10, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        namespace$Mnuri = new ModuleMethod(miscVar, 12, Lit11, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        namespace$Mnprefix = new ModuleMethod(miscVar, 13, Lit12, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mn$Grsymbol = new ModuleMethod(miscVar, 14, Lit13, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        procedure$Qu = new ModuleMethod(miscVar, 15, Lit14, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        values = new ModuleMethod(miscVar, 16, Lit15, -4096);
        environment$Mnbound$Qu = new ModuleMethod(miscVar, 17, Lit16, 8194);
        null$Mnenvironment = new ModuleMethod(miscVar, 18, Lit17, 4096);
        scheme$Mnreport$Mnenvironment = new ModuleMethod(miscVar, 20, Lit18, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        interaction$Mnenvironment = new ModuleMethod(miscVar, 21, Lit19, 0);
        scheme$Mnimplementation$Mnversion = new ModuleMethod(miscVar, 22, Lit20, 0);
        set$Mnprocedure$Mnproperty$Ex = new ModuleMethod(miscVar, 23, Lit21, 12291);
        procedure$Mnproperty$Fn3 = new ModuleMethod(miscVar, 24, Lit22, 12290);
        dynamic$Mnwind = new ModuleMethod(miscVar, 26, Lit23, 12291);
        force = new ModuleMethod(miscVar, 27, Lit24, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        error = new ModuleMethod(miscVar, 28, Lit25, -4095);
        base$Mnuri = new ModuleMethod(miscVar, 29, Lit26, 4096);
        gentemp = new ModuleMethod(miscVar, 31, Lit27, 0);
        add$Mnprocedure$Mnproperties = new ModuleMethod(miscVar, 32, Lit28, -4095);
        $instance.run();
    }

    public misc() {
        ModuleInfo.register(this);
    }

    public static Object baseUri() {
        return baseUri(null);
    }

    public static Environment nullEnvironment() {
        return nullEnvironment(Boolean.FALSE);
    }

    public static Object procedureProperty(Procedure procedure, Object obj) {
        return procedureProperty(procedure, obj, Boolean.FALSE);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
        GenericProc genericProc = new GenericProc("symbol=?");
        symbol$Eq$Qu = genericProc;
        genericProc.setProperties(new Object[]{lambda$Fn1, lambda$Fn2});
        GenericProc genericProc2 = new GenericProc("procedure-property");
        procedure$Mnproperty = genericProc2;
        genericProc2.setProperties(new Object[]{Lit2, set$Mnprocedure$Mnproperty$Ex, procedure$Mnproperty$Fn3});
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 3) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 4) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 5) {
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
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
        if (i == 27) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i != 29) {
            switch (i) {
                case 8:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 9:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 10:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 11:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    if (!(obj instanceof Namespace)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    if (!(obj instanceof Namespace)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 14:
                    if (!(obj instanceof CharSequence)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 15:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    public static boolean isBoolean(Object obj) {
        boolean z = obj == Boolean.TRUE;
        return z ? z : obj == Boolean.FALSE;
    }

    public static boolean isSymbol(Object obj) {
        return obj instanceof Symbol;
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 6) {
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
            callContext.value1 = obj;
            if (!(obj2 instanceof Symbol)) {
                return -786430;
            }
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 17) {
            if (!(obj instanceof Environment)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i != 24) {
            return super.match2(moduleMethod, obj, obj2, callContext);
        }
        if (!(obj instanceof Procedure)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    static boolean lambda1(Symbol symbol, Symbol symbol2) {
        return Symbol.equals(symbol, symbol2);
    }

    static boolean lambda2$V(Symbol symbol, Symbol symbol2, Object[] objArr) {
        LList lListMakeList = LList.makeList(objArr, 0);
        boolean zEquals = Symbol.equals(symbol, symbol2);
        if (zEquals) {
            return Scheme.apply.apply3(symbol$Eq$Qu, symbol2, lListMakeList) != Boolean.FALSE;
        }
        return zEquals;
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 7) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 16) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 28) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i != 32) {
            return super.matchN(moduleMethod, objArr, callContext);
        }
        callContext.values = objArr;
        callContext.proc = moduleMethod;
        callContext.pc = 5;
        return 0;
    }

    public static String symbolLocalName(Symbol symbol) {
        return symbol.getLocalPart();
    }

    public static Namespace symbolNamespace(Symbol symbol) {
        return symbol.getNamespace();
    }

    public static String symbolNamespaceUri(Symbol symbol) {
        return symbol.getNamespaceURI();
    }

    public static String symbolPrefix(Symbol symbol) {
        return symbol.getPrefix();
    }

    public static CharSequence namespaceUri(Namespace namespace) {
        return namespace.getName();
    }

    public static CharSequence namespacePrefix(Namespace namespace) {
        return namespace.getPrefix();
    }

    public static SimpleSymbol string$To$Symbol(CharSequence charSequence) {
        return SimpleSymbol.valueOf(charSequence.toString());
    }

    public static boolean isProcedure(Object obj) {
        boolean z = obj instanceof Procedure;
        return z ? z : obj instanceof LangObjType;
    }

    public static Object values(Object... objArr) {
        return Values.make(objArr);
    }

    public static boolean isEnvironmentBound(Environment environment, Object obj) {
        return environment.isBound(LispLanguage.langSymbolToSymbol(obj));
    }

    @Override // gnu.expr.ModuleBody
    public int match0(ModuleMethod moduleMethod, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 18) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 29) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 31) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 21) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i != 22) {
            return super.match0(moduleMethod, callContext);
        }
        callContext.proc = moduleMethod;
        callContext.pc = 0;
        return 0;
    }

    public static Environment nullEnvironment(Object obj) {
        return Scheme.nullEnvironment;
    }

    public static Object schemeReportEnvironment(Object obj) {
        if (Scheme.isEqv.apply2(obj, Lit0) == Boolean.FALSE) {
            if (Scheme.isEqv.apply2(obj, Lit1) != Boolean.FALSE) {
                return Scheme.r5Environment;
            }
            return error$V("scheme-report-environment version must be 4 or 5", new Object[0]);
        }
        return Scheme.r4Environment;
    }

    public static Environment interactionEnvironment() {
        return Environment.user();
    }

    public static String schemeImplementationVersion() {
        return Version.getVersion();
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 23) {
            if (!(obj instanceof Procedure)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i != 24) {
            if (i != 26) {
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (!(obj instanceof Procedure)) {
            return -786431;
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.proc = moduleMethod;
        callContext.pc = 3;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
        int i = moduleMethod.selector;
        if (i == 6) {
            try {
                try {
                    return lambda1((Symbol) obj, (Symbol) obj2) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "lambda", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "lambda", 1, obj);
            }
        }
        if (i == 17) {
            try {
                return isEnvironmentBound((Environment) obj, obj2) ? Boolean.TRUE : Boolean.FALSE;
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "environment-bound?", 1, obj);
            }
        }
        if (i != 24) {
            return super.apply2(moduleMethod, obj, obj2);
        }
        try {
            return procedureProperty((Procedure) obj, obj2);
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "procedure-property", 1, obj);
        }
    }

    public static Object procedureProperty(Procedure procedure, Object obj, Object obj2) {
        return procedure.getProperty(obj, obj2);
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
        int i = moduleMethod.selector;
        if (i == 23) {
            try {
                ((Procedure) obj).setProperty(obj2, obj3);
                return Values.empty;
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-procedure-property!", 1, obj);
            }
        }
        if (i != 24) {
            return i != 26 ? super.apply3(moduleMethod, obj, obj2, obj3) : dynamicWind(obj, obj2, obj3);
        }
        try {
            return procedureProperty((Procedure) obj, obj2, obj3);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "procedure-property", 1, obj);
        }
    }

    public static Object dynamicWind(Object obj, Object obj2, Object obj3) throws Throwable {
        Scheme.applyToArgs.apply1(obj);
        try {
            return Scheme.applyToArgs.apply1(obj2);
        } finally {
            Scheme.applyToArgs.apply1(obj3);
        }
    }

    public static Object force(Object obj) {
        return Promise.force(obj);
    }

    /* compiled from: misc.scm */
    public class frame extends ModuleBody {
        final ModuleMethod lambda$Fn4;
        Object msg;

        public frame() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 2, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/kawa/lib/misc.scm:104");
            this.lambda$Fn4 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 2) {
                return super.apply1(moduleMethod, obj);
            }
            lambda3(obj);
            return Values.empty;
        }

        void lambda3(Object obj) {
            ports.display(this.msg, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 2) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
    }

    public static Object error$V(Object obj, Object[] objArr) {
        frame frameVar = new frame();
        frameVar.msg = obj;
        Object objMakeList = LList.makeList(objArr, 0);
        frameVar.msg = ports.callWithOutputString(frameVar.lambda$Fn4);
        Object objMake = LList.Empty;
        while (objMakeList != LList.Empty) {
            try {
                Pair pair = (Pair) objMakeList;
                Object cdr = pair.getCdr();
                Object car = pair.getCar();
                frame0 frame0Var = new frame0();
                frame0Var.arg = car;
                objMake = Pair.make(ports.callWithOutputString(frame0Var.lambda$Fn5), objMake);
                objMakeList = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objMakeList);
            }
        }
        return Scheme.apply.apply4(throw_name.throwName, Lit3, frameVar.msg, LList.reverseInPlace(objMake));
    }

    /* compiled from: misc.scm */
    public class frame0 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn5;

        public frame0() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 1, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/kawa/lib/misc.scm:107");
            this.lambda$Fn5 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 1) {
                return super.apply1(moduleMethod, obj);
            }
            lambda4(obj);
            return Values.empty;
        }

        void lambda4(Object obj) {
            ports.write(this.arg, obj);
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
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        int i = moduleMethod.selector;
        if (i == 3) {
            return isBoolean(obj) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (i == 4) {
            return isSymbol(obj) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (i == 5) {
            try {
                return ((Symbol) obj).toString();
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, obj);
            }
        }
        if (i == 18) {
            return nullEnvironment(obj);
        }
        if (i == 20) {
            return schemeReportEnvironment(obj);
        }
        if (i == 27) {
            return force(obj);
        }
        if (i != 29) {
            switch (i) {
                case 8:
                    try {
                        return symbolLocalName((Symbol) obj);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "symbol-local-name", 1, obj);
                    }
                case 9:
                    try {
                        return symbolNamespace((Symbol) obj);
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "symbol-namespace", 1, obj);
                    }
                case 10:
                    try {
                        return symbolNamespaceUri((Symbol) obj);
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "symbol-namespace-uri", 1, obj);
                    }
                case 11:
                    try {
                        return symbolPrefix((Symbol) obj);
                    } catch (ClassCastException e5) {
                        throw new WrongType(e5, "symbol-prefix", 1, obj);
                    }
                case 12:
                    try {
                        return namespaceUri((Namespace) obj);
                    } catch (ClassCastException e6) {
                        throw new WrongType(e6, "namespace-uri", 1, obj);
                    }
                case 13:
                    try {
                        return namespacePrefix((Namespace) obj);
                    } catch (ClassCastException e7) {
                        throw new WrongType(e7, "namespace-prefix", 1, obj);
                    }
                case 14:
                    try {
                        return string$To$Symbol((CharSequence) obj);
                    } catch (ClassCastException e8) {
                        throw new WrongType(e8, "string->symbol", 1, obj);
                    }
                case 15:
                    return isProcedure(obj) ? Boolean.TRUE : Boolean.FALSE;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }
        return baseUri(obj);
    }

    public static Object baseUri(Object obj) {
        Path pathBaseURI;
        if (obj == null) {
            pathBaseURI = Path.currentPath();
        } else {
            pathBaseURI = ((KNode) obj).baseURI();
        }
        return pathBaseURI == Values.empty ? Boolean.FALSE : pathBaseURI;
    }

    @Override // gnu.expr.ModuleBody
    public Object apply0(ModuleMethod moduleMethod) {
        int i = moduleMethod.selector;
        if (i == 18) {
            return nullEnvironment();
        }
        if (i == 29) {
            return baseUri();
        }
        if (i == 31) {
            return gentemp();
        }
        if (i == 21) {
            return interactionEnvironment();
        }
        if (i == 22) {
            return schemeImplementationVersion();
        }
        return super.apply0(moduleMethod);
    }

    public static Symbol gentemp() {
        return Symbols.gentemp();
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        int i = moduleMethod.selector;
        if (i == 7) {
            Object obj = objArr[0];
            try {
                Symbol symbol = (Symbol) obj;
                Object obj2 = objArr[1];
                try {
                    Symbol symbol2 = (Symbol) obj2;
                    int length = objArr.length - 2;
                    Object[] objArr2 = new Object[length];
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        }
                        objArr2[length] = objArr[length + 2];
                    }
                    return lambda2$V(symbol, symbol2, objArr2) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "lambda", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "lambda", 1, obj);
            }
        }
        if (i == 16) {
            return values(objArr);
        }
        if (i == 28) {
            Object obj3 = objArr[0];
            int length2 = objArr.length - 1;
            Object[] objArr3 = new Object[length2];
            while (true) {
                length2--;
                if (length2 < 0) {
                    return error$V(obj3, objArr3);
                }
                objArr3[length2] = objArr[length2 + 1];
            }
        } else {
            if (i != 32) {
                return super.applyN(moduleMethod, objArr);
            }
            Object obj4 = objArr[0];
            try {
                GenericProc genericProc = (GenericProc) obj4;
                int length3 = objArr.length - 1;
                Object[] objArr4 = new Object[length3];
                while (true) {
                    length3--;
                    if (length3 < 0) {
                        addProcedureProperties(genericProc, objArr4);
                        return Values.empty;
                    }
                    objArr4[length3] = objArr[length3 + 1];
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "add-procedure-properties", 1, obj4);
            }
        }
    }

    public static void addProcedureProperties(GenericProc genericProc, Object... objArr) {
        genericProc.setProperties(objArr);
    }
}
