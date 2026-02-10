package gnu.kawa.slib;

import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.runtime.Component;
import com.onesignal.NotificationBundleProcessor;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.expr.Special;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.ApplyToArgs;
import gnu.kawa.functions.IsEqv;
import gnu.kawa.functions.MultiplyOp;
import gnu.kawa.lispexpr.LangObjType;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.FVector;
import gnu.lists.LList;
import gnu.lists.PairWithPosition;
import gnu.mapping.CallContext;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.Complex;
import gnu.math.IntNum;
import gnu.text.Char;
import kawa.lib.characters;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.numbers;
import kawa.lib.ports;
import kawa.lib.rnrs.unicode;
import kawa.lib.strings;
import kawa.standard.Scheme;
import kawa.standard.append;

/* compiled from: printf.scm */
/* loaded from: classes.dex */
public class printf extends ModuleBody {
    public static final printf $instance;
    static final IntNum Lit0;
    static final IntNum Lit1;
    static final PairWithPosition Lit10;
    static final Char Lit11;
    static final Char Lit12;
    static final Char Lit13;
    static final IntNum Lit14;
    static final IntNum Lit15;
    static final IntNum Lit16;
    static final IntNum Lit17;
    static final Char Lit18;
    static final Char Lit19;
    static final PairWithPosition Lit2;
    static final Char Lit20;
    static final Char Lit21;
    static final Char Lit22;
    static final Char Lit23;
    static final Char Lit24;
    static final Char Lit25;
    static final Char Lit26;
    static final Char Lit27;
    static final Char Lit28;
    static final Char Lit29;
    static final Char Lit3;
    static final Char Lit30;
    static final Char Lit31;
    static final Char Lit32;
    static final PairWithPosition Lit33;
    static final Char Lit4;
    static final Char Lit5;
    static final Char Lit6;
    static final IntNum Lit7;
    static final Char Lit8;
    static final Char Lit9;
    public static final ModuleMethod fprintf;
    public static final ModuleMethod printf;
    public static final ModuleMethod sprintf;
    public static final boolean stdio$Clhex$Mnupper$Mncase$Qu = false;
    public static final ModuleMethod stdio$Cliprintf;
    public static final ModuleMethod stdio$Clparse$Mnfloat;
    public static final ModuleMethod stdio$Clround$Mnstring;
    static final SimpleSymbol Lit72 = (SimpleSymbol) new SimpleSymbol("fprintf").readResolve();
    static final SimpleSymbol Lit71 = (SimpleSymbol) new SimpleSymbol("stdio:iprintf").readResolve();
    static final SimpleSymbol Lit70 = (SimpleSymbol) new SimpleSymbol("stdio:round-string").readResolve();
    static final SimpleSymbol Lit69 = (SimpleSymbol) new SimpleSymbol("stdio:parse-float").readResolve();
    static final SimpleSymbol Lit68 = (SimpleSymbol) new SimpleSymbol("sprintf").readResolve();
    static final SimpleSymbol Lit67 = (SimpleSymbol) new SimpleSymbol("pad").readResolve();
    static final Char Lit66 = Char.make(42);
    static final Char Lit65 = Char.make(63);
    static final SimpleSymbol Lit64 = (SimpleSymbol) new SimpleSymbol("format-real").readResolve();
    static final PairWithPosition Lit63 = PairWithPosition.make("i", LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1634315);
    static final FVector Lit62 = FVector.make("y", "z", NotificationBundleProcessor.PUSH_ADDITIONAL_DATA_KEY, "f", NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_ICON, NotificationBundleProcessor.PUSH_MINIFIED_BUTTON_TEXT, "u", "m", "", "k", "M", "G", "T", "P", "E", "Z", "Y");
    static final IntNum Lit61 = IntNum.make(3);
    static final IntNum Lit60 = IntNum.make(-10);
    static final IntNum Lit59 = IntNum.make(6);
    static final Char Lit58 = Char.make(75);
    static final Char Lit57 = Char.make(107);
    static final Char Lit56 = Char.make(71);
    static final Char Lit55 = Char.make(103);
    static final Char Lit54 = Char.make(69);
    static final Char Lit53 = Char.make(66);
    static final Char Lit52 = Char.make(98);
    static final Char Lit51 = Char.make(88);
    static final IntNum Lit50 = IntNum.make(16);
    static final Char Lit49 = Char.make(120);
    static final IntNum Lit48 = IntNum.make(8);
    static final Char Lit47 = Char.make(79);
    static final Char Lit46 = Char.make(111);
    static final IntNum Lit45 = IntNum.make(10);
    static final Char Lit44 = Char.make(85);
    static final Char Lit43 = Char.make(117);
    static final Char Lit42 = Char.make(73);
    static final Char Lit41 = Char.make(68);
    static final Char Lit40 = Char.make(65);
    static final Char Lit39 = Char.make(97);
    static final Char Lit38 = Char.make(83);
    static final Char Lit37 = Char.make(115);
    static final Char Lit36 = Char.make(67);
    static final Char Lit35 = Char.make(99);
    static final SimpleSymbol Lit34 = (SimpleSymbol) new SimpleSymbol("printf").readResolve();

    static {
        Char r0 = Lit35;
        Char r1 = Lit37;
        Char r6 = Lit39;
        Char charMake = Char.make(100);
        Lit12 = charMake;
        Char charMake2 = Char.make(105);
        Lit3 = charMake2;
        Char r13 = Lit43;
        Char r14 = Lit46;
        Char r15 = Lit49;
        Char r3 = Lit52;
        Char charMake3 = Char.make(102);
        Lit25 = charMake3;
        Char charMake4 = Char.make(101);
        Lit13 = charMake4;
        Lit33 = PairWithPosition.make(r0, PairWithPosition.make(r1, PairWithPosition.make(r6, PairWithPosition.make(charMake, PairWithPosition.make(charMake2, PairWithPosition.make(r13, PairWithPosition.make(r14, PairWithPosition.make(r15, PairWithPosition.make(r3, PairWithPosition.make(charMake3, PairWithPosition.make(charMake4, PairWithPosition.make(Lit55, PairWithPosition.make(Lit57, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1781780), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1781776), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1781772), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1781768), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777704), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777700), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777696), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777692), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777688), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777684), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777680), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777676), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 1777671);
        Lit32 = Char.make(104);
        Lit31 = Char.make(76);
        Lit30 = Char.make(108);
        Lit29 = Char.make(32);
        Lit28 = Char.make(37);
        Lit27 = Char.make(12);
        Lit26 = Char.make(70);
        Lit24 = Char.make(9);
        Lit23 = Char.make(84);
        Lit22 = Char.make(116);
        Lit21 = Char.make(10);
        Lit20 = Char.make(78);
        Lit19 = Char.make(110);
        Lit18 = Char.make(92);
        Lit17 = IntNum.make(-1);
        Lit16 = IntNum.make(9);
        Lit15 = IntNum.make(5);
        Lit14 = IntNum.make(2);
        Lit11 = Char.make(46);
        Lit10 = PairWithPosition.make(Lit13, PairWithPosition.make(Lit37, PairWithPosition.make(Lit25, PairWithPosition.make(Lit12, PairWithPosition.make(Lit30, PairWithPosition.make(Lit54, PairWithPosition.make(Lit38, PairWithPosition.make(Lit26, PairWithPosition.make(Lit41, PairWithPosition.make(Lit31, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266284), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266280), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266276), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266272), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266268), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266264), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266260), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266256), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266252), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 266247);
        Lit9 = Char.make(48);
        Lit8 = Char.make(35);
        Lit7 = IntNum.make(1);
        Lit6 = Char.make(43);
        Lit5 = Char.make(45);
        Lit4 = Char.make(64);
        Lit2 = PairWithPosition.make(Lit6, PairWithPosition.make(Lit5, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 446503), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm", 446498);
        Lit1 = IntNum.make(0);
        Lit0 = IntNum.make(-15);
        $instance = new printf();
        printf printfVar = $instance;
        stdio$Clparse$Mnfloat = new ModuleMethod(printfVar, 22, Lit69, 8194);
        stdio$Clround$Mnstring = new ModuleMethod(printfVar, 23, Lit70, 12291);
        stdio$Cliprintf = new ModuleMethod(printfVar, 24, Lit71, -4094);
        fprintf = new ModuleMethod(printfVar, 25, Lit72, -4094);
        printf = new ModuleMethod(printfVar, 26, Lit34, -4095);
        sprintf = new ModuleMethod(printfVar, 27, Lit68, -4094);
        $instance.run();
    }

    public printf() {
        ModuleInfo.register(this);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
        stdio$Clhex$Mnupper$Mncase$Qu = strings.isString$Eq("-F", numbers.number$To$String(Lit0, 16));
    }

    public static Object stdio$ClParseFloat(Object obj, Object obj2) {
        frame frameVar = new frame();
        frameVar.str = obj;
        frameVar.proc = obj2;
        Object obj3 = frameVar.str;
        try {
            frameVar.n = strings.stringLength((CharSequence) obj3);
            return frameVar.lambda4real(Lit1, frameVar.lambda$Fn1);
        } catch (ClassCastException e) {
            throw new WrongType(e, "string-length", 1, obj3);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
        return moduleMethod.selector == 22 ? stdio$ClParseFloat(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        if (moduleMethod.selector != 22) {
            return super.match2(moduleMethod, obj, obj2, callContext);
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    /* compiled from: printf.scm */
    public class frame extends ModuleBody {
        final ModuleMethod lambda$Fn1;
        int n;
        Object proc;
        Object str;

        public frame() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 12, null, 16388);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:106");
            this.lambda$Fn1 = moduleMethod;
        }

        public static Boolean lambda1parseError() {
            return Boolean.FALSE;
        }

        public Object lambda2sign(Object obj, Object obj2) throws Throwable {
            if (Scheme.numLss.apply2(obj, Integer.valueOf(this.n)) != Boolean.FALSE) {
                Object obj3 = this.str;
                try {
                    try {
                        char cStringRef = strings.stringRef((CharSequence) obj3, ((Number) obj).intValue());
                        Object objApply2 = Scheme.isEqv.apply2(Char.make(cStringRef), printf.Lit5);
                        if (objApply2 == Boolean.FALSE ? Scheme.isEqv.apply2(Char.make(cStringRef), printf.Lit6) != Boolean.FALSE : objApply2 != Boolean.FALSE) {
                            return Scheme.applyToArgs.apply3(obj2, AddOp.$Pl.apply2(obj, printf.Lit7), Char.make(cStringRef));
                        }
                        return Scheme.applyToArgs.apply3(obj2, obj, printf.Lit6);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "string-ref", 2, obj);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "string-ref", 1, obj3);
                }
            }
            return Values.empty;
        }

        public Object lambda3digits(Object obj, Object obj2) throws Throwable {
            Object objSubstring;
            Object objApply2 = obj;
            while (true) {
                Object objApply22 = Scheme.numGEq.apply2(objApply2, Integer.valueOf(this.n));
                try {
                    boolean zBooleanValue = ((Boolean) objApply22).booleanValue();
                    if (!zBooleanValue) {
                        Object obj3 = this.str;
                        try {
                            try {
                                boolean zIsCharNumeric = unicode.isCharNumeric(Char.make(strings.stringRef((CharSequence) obj3, ((Number) objApply2).intValue())));
                                if (!zIsCharNumeric) {
                                    Char r3 = printf.Lit8;
                                    Object obj4 = this.str;
                                    try {
                                        try {
                                            if (!characters.isChar$Eq(r3, Char.make(strings.stringRef((CharSequence) obj4, ((Number) objApply2).intValue())))) {
                                                break;
                                            }
                                            objApply2 = AddOp.$Pl.apply2(objApply2, printf.Lit7);
                                        } catch (ClassCastException e) {
                                            throw new WrongType(e, "string-ref", 2, objApply2);
                                        }
                                    } catch (ClassCastException e2) {
                                        throw new WrongType(e2, "string-ref", 1, obj4);
                                    }
                                } else {
                                    if (!zIsCharNumeric) {
                                        break;
                                    }
                                    objApply2 = AddOp.$Pl.apply2(objApply2, printf.Lit7);
                                }
                            } catch (ClassCastException e3) {
                                throw new WrongType(e3, "string-ref", 2, objApply2);
                            }
                        } catch (ClassCastException e4) {
                            throw new WrongType(e4, "string-ref", 1, obj3);
                        }
                    } else {
                        if (zBooleanValue) {
                            break;
                        }
                        objApply2 = AddOp.$Pl.apply2(objApply2, printf.Lit7);
                    }
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "x", -2, objApply22);
                }
            }
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            if (Scheme.numEqu.apply2(obj, objApply2) != Boolean.FALSE) {
                objSubstring = Component.CHIP_TYPE_CHOICE;
            } else {
                Object obj5 = this.str;
                try {
                    try {
                        try {
                            objSubstring = strings.substring((CharSequence) obj5, ((Number) obj).intValue(), ((Number) objApply2).intValue());
                        } catch (ClassCastException e6) {
                            throw new WrongType(e6, "substring", 3, objApply2);
                        }
                    } catch (ClassCastException e7) {
                        throw new WrongType(e7, "substring", 2, obj);
                    }
                } catch (ClassCastException e8) {
                    throw new WrongType(e8, "substring", 1, obj5);
                }
            }
            return applyToArgs.apply3(obj2, objApply2, objSubstring);
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00dd, code lost:
        
            return kawa.standard.Scheme.applyToArgs.apply2(r8, r7);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object lambda4real(java.lang.Object r7, java.lang.Object r8) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame.lambda4real(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            return moduleMethod.selector == 12 ? lambda5(obj, obj2, obj3, obj4) : super.apply4(moduleMethod, obj, obj2, obj3, obj4);
        }

        Object lambda5(Object obj, Object obj2, Object obj3, Object obj4) {
            frame0 frame0Var = new frame0();
            frame0Var.staticLink = this;
            frame0Var.sgn = obj2;
            frame0Var.digs = obj3;
            frame0Var.ex = obj4;
            if (Scheme.numEqu.apply2(obj, Integer.valueOf(this.n)) != Boolean.FALSE) {
                return Scheme.applyToArgs.apply4(this.proc, frame0Var.sgn, frame0Var.digs, frame0Var.ex);
            }
            Object obj5 = this.str;
            try {
                try {
                    if (lists.memv(Char.make(strings.stringRef((CharSequence) obj5, ((Number) obj).intValue())), printf.Lit2) != Boolean.FALSE) {
                        return lambda4real(obj, frame0Var.lambda$Fn2);
                    }
                    IsEqv isEqv = Scheme.isEqv;
                    Object obj6 = this.str;
                    try {
                        try {
                            if (isEqv.apply2(Char.make(strings.stringRef((CharSequence) obj6, ((Number) obj).intValue())), printf.Lit4) != Boolean.FALSE) {
                                Object obj7 = this.str;
                                try {
                                    frame0Var.num = numbers.string$To$Number((CharSequence) obj7);
                                    if (frame0Var.num != Boolean.FALSE) {
                                        Object obj8 = frame0Var.num;
                                        try {
                                            return printf.stdio$ClParseFloat(numbers.number$To$String(numbers.realPart((Complex) obj8)), frame0Var.lambda$Fn3);
                                        } catch (ClassCastException e) {
                                            throw new WrongType(e, "real-part", 1, obj8);
                                        }
                                    }
                                    return lambda1parseError();
                                } catch (ClassCastException e2) {
                                    throw new WrongType(e2, "string->number", 1, obj7);
                                }
                            }
                            return Boolean.FALSE;
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "string-ref", 2, obj);
                        }
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "string-ref", 1, obj6);
                    }
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "string-ref", 2, obj);
                }
            } catch (ClassCastException e6) {
                throw new WrongType(e6, "string-ref", 1, obj5);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            if (moduleMethod.selector != 12) {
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
    }

    /* compiled from: printf.scm */
    public class frame6 extends ModuleBody {
        Object cont;
        final ModuleMethod lambda$Fn11;
        frame staticLink;

        public frame6() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 5, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:67");
            this.lambda$Fn11 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 5 ? lambda15(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        Object lambda15(Object obj, Object obj2) {
            frame7 frame7Var = new frame7();
            frame7Var.staticLink = this;
            frame7Var.sgn = obj2;
            return this.staticLink.lambda3digits(obj, frame7Var.lambda$Fn12);
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 5) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
    }

    /* compiled from: printf.scm */
    public class frame7 extends ModuleBody {
        final ModuleMethod lambda$Fn12;
        Object sgn;
        frame6 staticLink;

        public frame7() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 4, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:69");
            this.lambda$Fn12 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 4 ? lambda16(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 4) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }

        Object lambda16(Object obj, Object obj2) throws Throwable {
            Object objString$To$Number;
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object obj3 = this.staticLink.cont;
            Char r2 = printf.Lit5;
            Object obj4 = this.sgn;
            try {
                if (characters.isChar$Eq(r2, (Char) obj4)) {
                    try {
                        objString$To$Number = AddOp.$Mn.apply1(numbers.string$To$Number((CharSequence) obj2));
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "string->number", 1, obj2);
                    }
                } else {
                    try {
                        objString$To$Number = numbers.string$To$Number((CharSequence) obj2);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "string->number", 1, obj2);
                    }
                }
                return applyToArgs.apply3(obj3, obj, objString$To$Number);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "char=?", 2, obj4);
            }
        }
    }

    /* compiled from: printf.scm */
    public class frame2 extends ModuleBody {
        Object cont;
        final ModuleMethod lambda$Fn5;
        final ModuleMethod lambda$Fn6;
        frame staticLink;

        public frame2() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 10, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:81");
            this.lambda$Fn6 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 11, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:78");
            this.lambda$Fn5 = moduleMethod2;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 11 ? lambda9(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 11) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda9(Object obj) {
            return this.staticLink.lambda2sign(obj, this.lambda$Fn6);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 10 ? lambda10(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        Object lambda10(Object obj, Object obj2) {
            frame3 frame3Var = new frame3();
            frame3Var.staticLink = this;
            frame3Var.sgn = obj2;
            return this.staticLink.lambda3digits(obj, frame3Var.lambda$Fn7);
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 10) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
    }

    /* compiled from: printf.scm */
    public class frame3 extends ModuleBody {
        final ModuleMethod lambda$Fn7;
        Object sgn;
        frame2 staticLink;

        public frame3() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 9, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:84");
            this.lambda$Fn7 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 9 ? lambda11(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            if (r1 != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
        
            return kawa.standard.Scheme.applyToArgs.apply2(r6, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return kawa.standard.Scheme.applyToArgs.apply2(r6, gnu.kawa.functions.AddOp.$Pl.apply2(r5, gnu.kawa.slib.printf.Lit7));
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0044, code lost:
        
            if (kawa.lib.characters.isChar$Eq(r1, gnu.text.Char.make(kawa.lib.strings.stringRef((java.lang.CharSequence) r2, ((java.lang.Number) r5).intValue()))) != false) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object lambda11(java.lang.Object r5, java.lang.Object r6) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.String r0 = "string-ref"
                gnu.kawa.slib.printf$frame4 r1 = new gnu.kawa.slib.printf$frame4
                r1.<init>()
                r1.staticLink = r4
                r1.idigs = r6
                gnu.expr.ModuleMethod r6 = r1.lambda$Fn8
                gnu.kawa.functions.NumberCompare r1 = kawa.standard.Scheme.numLss
                gnu.kawa.slib.printf$frame2 r2 = r4.staticLink
                gnu.kawa.slib.printf$frame r2 = r2.staticLink
                int r2 = r2.n
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object r1 = r1.apply2(r5, r2)
                r2 = r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.ClassCastException -> L6f
                boolean r1 = r2.booleanValue()     // Catch: java.lang.ClassCastException -> L6f
                if (r1 == 0) goto L57
                gnu.text.Char r1 = gnu.kawa.slib.printf.Lit11
                gnu.kawa.slib.printf$frame2 r2 = r4.staticLink
                gnu.kawa.slib.printf$frame r2 = r2.staticLink
                java.lang.Object r2 = r2.str
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.ClassCastException -> L4f
                r3 = r5
                java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.ClassCastException -> L47
                int r0 = r3.intValue()     // Catch: java.lang.ClassCastException -> L47
                char r0 = kawa.lib.strings.stringRef(r2, r0)
                gnu.text.Char r0 = gnu.text.Char.make(r0)
                boolean r0 = kawa.lib.characters.isChar$Eq(r1, r0)
                if (r0 == 0) goto L68
                goto L59
            L47:
                r6 = move-exception
                gnu.mapping.WrongType r1 = new gnu.mapping.WrongType
                r2 = 2
                r1.<init>(r6, r0, r2, r5)
                throw r1
            L4f:
                r5 = move-exception
                gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
                r1 = 1
                r6.<init>(r5, r0, r1, r2)
                throw r6
            L57:
                if (r1 == 0) goto L68
            L59:
                gnu.kawa.functions.ApplyToArgs r0 = kawa.standard.Scheme.applyToArgs
                gnu.kawa.functions.AddOp r1 = gnu.kawa.functions.AddOp.$Pl
                gnu.math.IntNum r2 = gnu.kawa.slib.printf.Lit7
                java.lang.Object r5 = r1.apply2(r5, r2)
                java.lang.Object r5 = r0.apply2(r6, r5)
                goto L6e
            L68:
                gnu.kawa.functions.ApplyToArgs r0 = kawa.standard.Scheme.applyToArgs
                java.lang.Object r5 = r0.apply2(r6, r5)
            L6e:
                return r5
            L6f:
                r5 = move-exception
                gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
                r0 = -2
                java.lang.String r2 = "x"
                r6.<init>(r5, r2, r0, r1)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame3.lambda11(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 9) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
    }

    /* compiled from: printf.scm */
    public class frame4 extends ModuleBody {
        Object idigs;
        final ModuleMethod lambda$Fn8;
        final ModuleMethod lambda$Fn9;
        frame3 staticLink;

        public frame4() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 7, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:90");
            this.lambda$Fn9 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 8, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:87");
            this.lambda$Fn8 = moduleMethod2;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 8 ? lambda12(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 8) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda12(Object obj) {
            return this.staticLink.staticLink.staticLink.lambda3digits(obj, this.lambda$Fn9);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 7 ? lambda13(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        Object lambda13(Object obj, Object obj2) {
            frame5 frame5Var = new frame5();
            frame5Var.staticLink = this;
            frame5Var.fdigs = obj2;
            ModuleMethod moduleMethod = frame5Var.lambda$Fn10;
            frame frameVar = this.staticLink.staticLink.staticLink;
            frame6 frame6Var = new frame6();
            frame6Var.staticLink = frameVar;
            frame6Var.cont = moduleMethod;
            if (Scheme.numGEq.apply2(obj, Integer.valueOf(this.staticLink.staticLink.staticLink.n)) != Boolean.FALSE) {
                return Scheme.applyToArgs.apply3(frame6Var.cont, obj, printf.Lit1);
            }
            Object obj3 = this.staticLink.staticLink.staticLink.str;
            try {
                try {
                    if (lists.memv(Char.make(strings.stringRef((CharSequence) obj3, ((Number) obj).intValue())), printf.Lit10) != Boolean.FALSE) {
                        return this.staticLink.staticLink.staticLink.lambda2sign(AddOp.$Pl.apply2(obj, printf.Lit7), frame6Var.lambda$Fn11);
                    }
                    return Scheme.applyToArgs.apply3(frame6Var.cont, obj, printf.Lit1);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-ref", 2, obj);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-ref", 1, obj3);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 7) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
    }

    /* compiled from: printf.scm */
    public class frame5 extends ModuleBody {
        Object fdigs;
        final ModuleMethod lambda$Fn10;
        frame4 staticLink;

        public frame5() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 6, null, 8194);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:92");
            this.lambda$Fn10 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            return moduleMethod.selector == 6 ? lambda14(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            if (moduleMethod.selector != 6) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }

        Object lambda14(Object obj, Object obj2) throws Throwable {
            FString fStringStringAppend = strings.stringAppend(Component.CHIP_TYPE_CHOICE, this.staticLink.idigs, this.fdigs);
            int iStringLength = strings.stringLength(fStringStringAppend);
            Object objApply2 = printf.Lit7;
            AddOp addOp = AddOp.$Pl;
            Object obj3 = this.staticLink.idigs;
            try {
                Object objApply22 = addOp.apply2(obj2, Integer.valueOf(strings.stringLength((CharSequence) obj3)));
                while (Scheme.numGEq.apply2(objApply2, Integer.valueOf(iStringLength)) == Boolean.FALSE) {
                    try {
                        if (characters.isChar$Eq(printf.Lit9, Char.make(strings.stringRef(fStringStringAppend, ((Number) objApply2).intValue())))) {
                            objApply2 = AddOp.$Pl.apply2(objApply2, printf.Lit7);
                            objApply22 = AddOp.$Mn.apply2(objApply22, printf.Lit7);
                        } else {
                            ApplyToArgs applyToArgs = Scheme.applyToArgs;
                            Object[] objArr = new Object[5];
                            objArr[0] = this.staticLink.staticLink.staticLink.cont;
                            objArr[1] = obj;
                            objArr[2] = this.staticLink.staticLink.sgn;
                            Object objApply23 = AddOp.$Mn.apply2(objApply2, printf.Lit7);
                            try {
                                objArr[3] = strings.substring(fStringStringAppend, ((Number) objApply23).intValue(), iStringLength);
                                objArr[4] = objApply22;
                                return applyToArgs.applyN(objArr);
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "substring", 2, objApply23);
                            }
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "string-ref", 2, objApply2);
                    }
                }
                return Scheme.applyToArgs.applyN(new Object[]{this.staticLink.staticLink.staticLink.cont, obj, this.staticLink.staticLink.sgn, Component.CHIP_TYPE_CHOICE, printf.Lit7});
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "string-length", 1, obj3);
            }
        }
    }

    /* compiled from: printf.scm */
    public class frame0 extends ModuleBody {
        Object digs;
        Object ex;
        final ModuleMethod lambda$Fn2;
        final ModuleMethod lambda$Fn3;
        Object num;
        Object sgn;
        frame staticLink;

        public frame0() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 2, null, 16388);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:111");
            this.lambda$Fn2 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 3, null, 12291);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:123");
            this.lambda$Fn3 = moduleMethod2;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            return moduleMethod.selector == 2 ? lambda6(obj, obj2, obj3, obj4) : super.apply4(moduleMethod, obj, obj2, obj3, obj4);
        }

        @Override // gnu.expr.ModuleBody
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            if (moduleMethod.selector != 2) {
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

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
        
            if (kawa.lib.rnrs.unicode.isCharCi$Eq(r1, gnu.text.Char.make(kawa.lib.strings.stringRef((java.lang.CharSequence) r4, ((java.lang.Number) r7).intValue()))) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        
            if (r1 != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
        
            return gnu.kawa.slib.printf.frame.lambda1parseError();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
        
            return kawa.standard.Scheme.applyToArgs.applyN(new java.lang.Object[]{r6.staticLink.proc, r6.sgn, r6.digs, r6.ex, r8, r9, r10});
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object lambda6(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.String r0 = "string-ref"
                gnu.kawa.functions.NumberCompare r1 = kawa.standard.Scheme.numEqu
                gnu.kawa.slib.printf$frame r2 = r6.staticLink
                int r2 = r2.n
                r3 = 1
                int r2 = r2 - r3
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object r1 = r1.apply2(r7, r2)
                r2 = r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.ClassCastException -> L77
                boolean r1 = r2.booleanValue()     // Catch: java.lang.ClassCastException -> L77
                r2 = 2
                if (r1 == 0) goto L49
                gnu.text.Char r1 = gnu.kawa.slib.printf.Lit3
                gnu.kawa.slib.printf$frame r4 = r6.staticLink
                java.lang.Object r4 = r4.str
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.ClassCastException -> L42
                r5 = r7
                java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.ClassCastException -> L3b
                int r7 = r5.intValue()     // Catch: java.lang.ClassCastException -> L3b
                char r7 = kawa.lib.strings.stringRef(r4, r7)
                gnu.text.Char r7 = gnu.text.Char.make(r7)
                boolean r7 = kawa.lib.rnrs.unicode.isCharCi$Eq(r1, r7)
                if (r7 == 0) goto L72
                goto L4b
            L3b:
                r8 = move-exception
                gnu.mapping.WrongType r9 = new gnu.mapping.WrongType
                r9.<init>(r8, r0, r2, r7)
                throw r9
            L42:
                r7 = move-exception
                gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
                r8.<init>(r7, r0, r3, r4)
                throw r8
            L49:
                if (r1 == 0) goto L72
            L4b:
                gnu.kawa.functions.ApplyToArgs r7 = kawa.standard.Scheme.applyToArgs
                r0 = 7
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                gnu.kawa.slib.printf$frame r4 = r6.staticLink
                java.lang.Object r4 = r4.proc
                r0[r1] = r4
                java.lang.Object r1 = r6.sgn
                r0[r3] = r1
                java.lang.Object r1 = r6.digs
                r0[r2] = r1
                r1 = 3
                java.lang.Object r2 = r6.ex
                r0[r1] = r2
                r1 = 4
                r0[r1] = r8
                r8 = 5
                r0[r8] = r9
                r8 = 6
                r0[r8] = r10
                java.lang.Object r7 = r7.applyN(r0)
                goto L76
            L72:
                java.lang.Boolean r7 = gnu.kawa.slib.printf.frame.lambda1parseError()
            L76:
                return r7
            L77:
                r7 = move-exception
                gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
                r9 = -2
                java.lang.String r10 = "x"
                r8.<init>(r7, r10, r9, r1)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame0.lambda6(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        @Override // gnu.expr.ModuleBody
        public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
            return moduleMethod.selector == 3 ? lambda7(obj, obj2, obj3) : super.apply3(moduleMethod, obj, obj2, obj3);
        }

        Object lambda7(Object obj, Object obj2, Object obj3) {
            frame1 frame1Var = new frame1();
            frame1Var.staticLink = this;
            frame1Var.sgn = obj;
            frame1Var.digs = obj2;
            frame1Var.ex = obj3;
            Object obj4 = this.num;
            try {
                return printf.stdio$ClParseFloat(numbers.number$To$String(numbers.imagPart((Complex) obj4)), frame1Var.lambda$Fn4);
            } catch (ClassCastException e) {
                throw new WrongType(e, "imag-part", 1, obj4);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
            if (moduleMethod.selector != 3) {
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
    }

    /* compiled from: printf.scm */
    public class frame1 extends ModuleBody {
        Object digs;
        Object ex;
        final ModuleMethod lambda$Fn4;
        Object sgn;
        frame0 staticLink;

        public frame1() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 1, null, 12291);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:126");
            this.lambda$Fn4 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
            return moduleMethod.selector == 1 ? lambda8(obj, obj2, obj3) : super.apply3(moduleMethod, obj, obj2, obj3);
        }

        @Override // gnu.expr.ModuleBody
        public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
            if (moduleMethod.selector != 1) {
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }

        Object lambda8(Object obj, Object obj2, Object obj3) {
            return Scheme.applyToArgs.applyN(new Object[]{this.staticLink.staticLink.proc, this.sgn, this.digs, this.ex, obj, obj2, obj3});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0243 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0156 A[EDGE_INSN: B:153:0x0156->B:60:0x0156 BREAK  A[LOOP:1: B:58:0x0143->B:76:0x0199], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142 A[EDGE_INSN: B:167:0x0142->B:57:0x0142 BREAK  A[LOOP:2: B:43:0x0107->B:52:0x012f]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object stdio$ClRoundString(java.lang.CharSequence r16, java.lang.Object r17, java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.stdio$ClRoundString(java.lang.CharSequence, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
        if (moduleMethod.selector != 23) {
            return super.apply3(moduleMethod, obj, obj2, obj3);
        }
        try {
            return stdio$ClRoundString((CharSequence) obj, obj2, obj3);
        } catch (ClassCastException e) {
            throw new WrongType(e, "stdio:round-string", 1, obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        if (moduleMethod.selector != 23) {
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

    /* compiled from: printf.scm */
    public class frame8 extends ModuleBody {
        CharSequence str;

        public Object lambda17dig(Object obj) {
            try {
                char cStringRef = strings.stringRef(this.str, ((Number) obj).intValue());
                return unicode.isCharNumeric(Char.make(cStringRef)) ? numbers.string$To$Number(strings.$make$string$(Char.make(cStringRef))) : printf.Lit1;
            } catch (ClassCastException e) {
                throw new WrongType(e, "string-ref", 2, obj);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:639:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0369 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x085d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x067c A[EDGE_INSN: B:571:0x067c->B:340:0x067c BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:572:0x067c A[EDGE_INSN: B:572:0x067c->B:340:0x067c BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x067c A[EDGE_INSN: B:575:0x067c->B:340:0x067c BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0783 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x06c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0771 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x08d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x02e2 A[EDGE_INSN: B:613:0x02e2->B:125:0x02e2 BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x02e2 A[EDGE_INSN: B:616:0x02e2->B:125:0x02e2 BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:619:0x02e2 A[EDGE_INSN: B:619:0x02e2->B:125:0x02e2 BREAK  A[LOOP:0: B:9:0x004a->B:622:0x004a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object stdio$ClIprintf$V(java.lang.Object r16, java.lang.Object r17, java.lang.Object[] r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.stdio$ClIprintf$V(java.lang.Object, java.lang.Object, java.lang.Object[]):java.lang.Object");
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 24:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 25:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 26:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            case 27:
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            default:
                return super.matchN(moduleMethod, objArr, callContext);
        }
    }

    /* compiled from: printf.scm */
    public class frame9 extends ModuleBody {
        LList args;
        Object fc;
        int fl;
        Object format$Mnstring;
        Object out;
        Object pos;

        public Object lambda18mustAdvance() {
            this.pos = AddOp.$Pl.apply2(printf.Lit7, this.pos);
            if (Scheme.numGEq.apply2(this.pos, Integer.valueOf(this.fl)) != Boolean.FALSE) {
                return lambda20incomplete();
            }
            Object obj = this.format$Mnstring;
            try {
                CharSequence charSequence = (CharSequence) obj;
                Object obj2 = this.pos;
                try {
                    this.fc = Char.make(strings.stringRef(charSequence, ((Number) obj2).intValue()));
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-ref", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-ref", 1, obj);
            }
        }

        public boolean lambda19isEndOfFormat() {
            return ((Boolean) Scheme.numGEq.apply2(this.pos, Integer.valueOf(this.fl))).booleanValue();
        }

        public Object lambda20incomplete() {
            return misc.error$V(printf.Lit34, new Object[]{"conversion specification incomplete", this.format$Mnstring});
        }

        public Object lambda21out$St(Object obj) throws Throwable {
            if (strings.isString(obj)) {
                return Scheme.applyToArgs.apply2(this.out, obj);
            }
            while (true) {
                boolean zIsNull = lists.isNull(obj);
                if (zIsNull) {
                    return zIsNull ? Boolean.TRUE : Boolean.FALSE;
                }
                Object objApply2 = Scheme.applyToArgs.apply2(this.out, lists.car.apply1(obj));
                if (objApply2 == Boolean.FALSE) {
                    return objApply2;
                }
                obj = lists.cdr.apply1(obj);
            }
        }
    }

    /* compiled from: printf.scm */
    public class frame10 extends ModuleBody {
        Object alternate$Mnform;
        Object args;
        Object blank;
        final ModuleMethod lambda$Fn13;
        final ModuleMethod lambda$Fn14;
        final ModuleMethod lambda$Fn15;
        final ModuleMethod lambda$Fn16;
        Object leading$Mn0s;
        Object left$Mnadjust;
        Object os;
        Procedure pad = new ModuleMethod(this, 15, printf.Lit67, -4095);
        Object pr;
        Object precision;
        Object signed;
        frame9 staticLink;
        Object width;

        public frame10() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 16, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:472");
            this.lambda$Fn13 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 17, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:476");
            this.lambda$Fn14 = moduleMethod2;
            ModuleMethod moduleMethod3 = new ModuleMethod(this, 18, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod3.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:484");
            this.lambda$Fn15 = moduleMethod3;
            ModuleMethod moduleMethod4 = new ModuleMethod(this, 19, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod4.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:494");
            this.lambda$Fn16 = moduleMethod4;
        }

        public Object lambda22readFormatNumber() throws Throwable {
            if (Scheme.isEqv.apply2(printf.Lit66, this.staticLink.fc) != Boolean.FALSE) {
                this.staticLink.lambda18mustAdvance();
                Object objApply1 = lists.car.apply1(this.args);
                this.args = lists.cdr.apply1(this.args);
                return objApply1;
            }
            Object obj = this.staticLink.fc;
            Object objApply2 = printf.Lit1;
            while (true) {
                Object obj2 = this.staticLink.fc;
                try {
                    if (!unicode.isCharNumeric((Char) obj2)) {
                        return objApply2;
                    }
                    this.staticLink.lambda18mustAdvance();
                    Object obj3 = this.staticLink.fc;
                    objApply2 = AddOp.$Pl.apply2(MultiplyOp.$St.apply2(objApply2, printf.Lit45), numbers.string$To$Number(strings.$make$string$(obj instanceof Object[] ? (Object[]) obj : new Object[]{obj})));
                    obj = obj3;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "char-numeric?", 1, obj2);
                }
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
            if (moduleMethod.selector != 15) {
                return super.applyN(moduleMethod, objArr);
            }
            Object obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            while (true) {
                length--;
                if (length < 0) {
                    return lambda23pad$V(obj, objArr2);
                }
                objArr2[length] = objArr[length + 1];
            }
        }

        public Object lambda23pad$V(Object obj, Object[] objArr) throws Throwable {
            LList lListMakeList = LList.makeList(objArr, 0);
            try {
                Object objValueOf = Integer.valueOf(strings.stringLength((CharSequence) obj));
                Object objApply1 = lListMakeList;
                while (Scheme.numGEq.apply2(objValueOf, this.width) == Boolean.FALSE) {
                    if (lists.isNull(objApply1)) {
                        if (this.left$Mnadjust != Boolean.FALSE) {
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = lListMakeList;
                            Object objApply2 = AddOp.$Mn.apply2(this.width, objValueOf);
                            try {
                                objArr2[1] = LList.list1(strings.makeString(((Number) objApply2).intValue(), printf.Lit29));
                                return lists.cons(obj, append.append$V(objArr2));
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "make-string", 1, objApply2);
                            }
                        }
                        if (this.leading$Mn0s != Boolean.FALSE) {
                            Object objApply22 = AddOp.$Mn.apply2(this.width, objValueOf);
                            try {
                                return lists.cons(obj, lists.cons(strings.makeString(((Number) objApply22).intValue(), printf.Lit9), lListMakeList));
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "make-string", 1, objApply22);
                            }
                        }
                        Object objApply23 = AddOp.$Mn.apply2(this.width, objValueOf);
                        try {
                            return lists.cons(strings.makeString(((Number) objApply23).intValue(), printf.Lit29), lists.cons(obj, lListMakeList));
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "make-string", 1, objApply23);
                        }
                    }
                    AddOp addOp = AddOp.$Pl;
                    Object objApply12 = lists.car.apply1(objApply1);
                    try {
                        objValueOf = addOp.apply2(objValueOf, Integer.valueOf(strings.stringLength((CharSequence) objApply12)));
                        objApply1 = lists.cdr.apply1(objApply1);
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "string-length", 1, objApply12);
                    }
                }
                return lists.cons(obj, lListMakeList);
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "string-length", 1, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
            if (moduleMethod.selector != 15) {
                return super.matchN(moduleMethod, objArr, callContext);
            }
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object lambda24integerConvert(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame10.lambda24integerConvert(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 16:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 17:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 18:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 19:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        Object lambda25(Object obj) {
            try {
                this.pr = AddOp.$Pl.apply2(this.pr, Integer.valueOf(strings.stringLength((CharSequence) obj)));
                return Scheme.applyToArgs.apply2(this.staticLink.out, obj);
            } catch (ClassCastException e) {
                throw new WrongType(e, "string-length", 1, obj);
            }
        }

        boolean lambda26(Object obj) throws Throwable {
            Object obj2;
            Special special = Special.undefined;
            try {
                Object objApply2 = AddOp.$Mn.apply2(this.pr, Integer.valueOf(strings.stringLength((CharSequence) obj)));
                try {
                    if (numbers.isNegative(LangObjType.coerceRealNum(objApply2))) {
                        ApplyToArgs applyToArgs = Scheme.applyToArgs;
                        Object obj3 = this.staticLink.out;
                        try {
                            CharSequence charSequence = (CharSequence) obj;
                            Object obj4 = this.pr;
                            try {
                                applyToArgs.apply2(obj3, strings.substring(charSequence, 0, ((Number) obj4).intValue()));
                                obj2 = printf.Lit1;
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "substring", 3, obj4);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "substring", 1, obj);
                        }
                    } else {
                        Scheme.applyToArgs.apply2(this.staticLink.out, obj);
                        obj2 = objApply2;
                    }
                    this.pr = obj2;
                    try {
                        return numbers.isPositive(LangObjType.coerceRealNum(objApply2));
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "positive?", 1, objApply2);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "negative?", 1, objApply2);
                }
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "string-length", 1, obj);
            }
        }

        Boolean lambda27(Object obj) throws Throwable {
            try {
                this.pr = AddOp.$Mn.apply2(this.pr, Integer.valueOf(strings.stringLength((CharSequence) obj)));
                if (this.os == Boolean.FALSE) {
                    Scheme.applyToArgs.apply2(this.staticLink.out, obj);
                } else {
                    Object obj2 = this.pr;
                    try {
                        if (numbers.isNegative(LangObjType.coerceRealNum(obj2))) {
                            Scheme.applyToArgs.apply2(this.staticLink.out, this.os);
                            this.os = Boolean.FALSE;
                            Scheme.applyToArgs.apply2(this.staticLink.out, obj);
                        } else {
                            this.os = strings.stringAppend(this.os, obj);
                        }
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "negative?", 1, obj2);
                    }
                }
                return Boolean.TRUE;
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-length", 1, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 16:
                    return lambda25(obj);
                case 17:
                    return lambda26(obj) ? Boolean.TRUE : Boolean.FALSE;
                case 18:
                    return lambda27(obj);
                case 19:
                    return lambda28(obj) ? Boolean.TRUE : Boolean.FALSE;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        boolean lambda28(Object obj) throws Throwable {
            Special special = Special.undefined;
            try {
                Object objApply2 = AddOp.$Mn.apply2(this.pr, Integer.valueOf(strings.stringLength((CharSequence) obj)));
                try {
                    if (numbers.isNegative(LangObjType.coerceRealNum(objApply2))) {
                        Object[] objArr = new Object[2];
                        objArr[0] = this.os;
                        try {
                            CharSequence charSequence = (CharSequence) obj;
                            Object obj2 = this.pr;
                            try {
                                objArr[1] = strings.substring(charSequence, 0, ((Number) obj2).intValue());
                                this.os = strings.stringAppend(objArr);
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "substring", 3, obj2);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "substring", 1, obj);
                        }
                    } else {
                        this.os = strings.stringAppend(this.os, obj);
                    }
                    this.pr = objApply2;
                    try {
                        return numbers.isPositive(LangObjType.coerceRealNum(objApply2));
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "positive?", 1, objApply2);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "negative?", 1, objApply2);
                }
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "string-length", 1, obj);
            }
        }
    }

    /* compiled from: printf.scm */
    public class frame11 extends ModuleBody {
        Object fc;
        Procedure format$Mnreal = new ModuleMethod(this, 13, printf.Lit64, -4092);
        final ModuleMethod lambda$Fn17;
        frame10 staticLink;

        public frame11() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 14, null, -4093);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:401");
            this.lambda$Fn17 = moduleMethod;
        }

        public Object lambda29f(Object obj, Object obj2, Object obj3) throws Throwable {
            IntNum intNum;
            try {
                Object objStdio$ClRoundString = printf.stdio$ClRoundString((CharSequence) obj, AddOp.$Pl.apply2(obj2, this.staticLink.precision), obj3 != Boolean.FALSE ? obj2 : obj3);
                if (Scheme.numGEq.apply2(obj2, printf.Lit1) != Boolean.FALSE) {
                    try {
                        if (numbers.isZero((Number) obj2)) {
                            intNum = printf.Lit1;
                        } else {
                            try {
                                if (characters.isChar$Eq(printf.Lit9, Char.make(strings.stringRef((CharSequence) objStdio$ClRoundString, 0)))) {
                                    intNum = printf.Lit7;
                                } else {
                                    intNum = printf.Lit1;
                                }
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "string-ref", 1, objStdio$ClRoundString);
                            }
                        }
                        Object objMax = numbers.max(printf.Lit7, AddOp.$Pl.apply2(printf.Lit7, obj2));
                        try {
                            try {
                                try {
                                    CharSequence charSequenceSubstring = strings.substring((CharSequence) objStdio$ClRoundString, intNum.intValue(), ((Number) objMax).intValue());
                                    try {
                                        try {
                                            try {
                                                CharSequence charSequenceSubstring2 = strings.substring((CharSequence) objStdio$ClRoundString, ((Number) objMax).intValue(), strings.stringLength((CharSequence) objStdio$ClRoundString));
                                                boolean zIsString$Eq = strings.isString$Eq(charSequenceSubstring2, "");
                                                return lists.cons(charSequenceSubstring, (!zIsString$Eq ? zIsString$Eq : this.staticLink.alternate$Mnform == Boolean.FALSE) ? LList.list2(".", charSequenceSubstring2) : LList.Empty);
                                            } catch (ClassCastException e2) {
                                                throw new WrongType(e2, "string-length", 1, objStdio$ClRoundString);
                                            }
                                        } catch (ClassCastException e3) {
                                            throw new WrongType(e3, "substring", 2, objMax);
                                        }
                                    } catch (ClassCastException e4) {
                                        throw new WrongType(e4, "substring", 1, objStdio$ClRoundString);
                                    }
                                } catch (ClassCastException e5) {
                                    throw new WrongType(e5, "substring", 3, objMax);
                                }
                            } catch (ClassCastException e6) {
                                throw new WrongType(e6, "substring", 2, intNum);
                            }
                        } catch (ClassCastException e7) {
                            throw new WrongType(e7, "substring", 1, objStdio$ClRoundString);
                        }
                    } catch (ClassCastException e8) {
                        throw new WrongType(e8, "zero?", 1, obj2);
                    }
                }
                Object obj4 = this.staticLink.precision;
                try {
                    if (numbers.isZero((Number) obj4)) {
                        return LList.list1(this.staticLink.alternate$Mnform == Boolean.FALSE ? Component.CHIP_TYPE_CHOICE : "0.");
                    }
                    if (obj3 != Boolean.FALSE) {
                        boolean zIsString$Eq2 = strings.isString$Eq(objStdio$ClRoundString, "");
                        obj3 = zIsString$Eq2 ? LList.list1(Component.CHIP_TYPE_CHOICE) : zIsString$Eq2 ? Boolean.TRUE : Boolean.FALSE;
                    }
                    if (obj3 != Boolean.FALSE) {
                        return obj3;
                    }
                    Object objMin = numbers.min(this.staticLink.precision, AddOp.$Mn.apply2(printf.Lit17, obj2));
                    try {
                        return LList.list3("0.", strings.makeString(((Number) objMin).intValue(), printf.Lit9), objStdio$ClRoundString);
                    } catch (ClassCastException e9) {
                        throw new WrongType(e9, "make-string", 1, objMin);
                    }
                } catch (ClassCastException e10) {
                    throw new WrongType(e10, "zero?", 1, obj4);
                }
            } catch (ClassCastException e11) {
                throw new WrongType(e11, "stdio:round-string", 0, obj);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x018d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object lambda30formatReal$V(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19, java.lang.Object r20, java.lang.Object[] r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 871
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame11.lambda30formatReal$V(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object[]):java.lang.Object");
        }

        @Override // gnu.expr.ModuleBody
        public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 13) {
                callContext.values = objArr;
                callContext.proc = moduleMethod;
                callContext.pc = 5;
                return 0;
            }
            if (i != 14) {
                return super.matchN(moduleMethod, objArr, callContext);
            }
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
            int i = moduleMethod.selector;
            if (i == 13) {
                Object obj = objArr[0];
                Object obj2 = objArr[1];
                Object obj3 = objArr[2];
                Object obj4 = objArr[3];
                int length = objArr.length - 4;
                Object[] objArr2 = new Object[length];
                while (true) {
                    length--;
                    if (length < 0) {
                        return lambda30formatReal$V(obj, obj2, obj3, obj4, objArr2);
                    }
                    objArr2[length] = objArr[length + 4];
                }
            } else {
                if (i != 14) {
                    return super.applyN(moduleMethod, objArr);
                }
                Object obj5 = objArr[0];
                Object obj6 = objArr[1];
                Object obj7 = objArr[2];
                int length2 = objArr.length - 3;
                Object[] objArr3 = new Object[length2];
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        return lambda31$V(obj5, obj6, obj7, objArr3);
                    }
                    objArr3[length2] = objArr[length2 + 3];
                }
            }
        }

        Object lambda31$V(Object obj, Object obj2, Object obj3, Object[] objArr) {
            return Scheme.apply.apply2(this.staticLink.pad, Scheme.apply.applyN(new Object[]{this.format$Mnreal, this.staticLink.signed, obj, obj2, obj3, LList.makeList(objArr, 0)}));
        }
    }

    public static Object fprintf$V(Object obj, Object obj2, Object[] objArr) throws Throwable {
        frame12 frame12Var = new frame12();
        frame12Var.port = obj;
        LList lListMakeList = LList.makeList(objArr, 0);
        frame12Var.cnt = Lit1;
        Scheme.apply.apply4(stdio$Cliprintf, frame12Var.lambda$Fn18, obj2, lListMakeList);
        return frame12Var.cnt;
    }

    /* compiled from: printf.scm */
    public class frame12 extends ModuleBody {
        Object cnt;
        final ModuleMethod lambda$Fn18;
        Object port;

        public frame12() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 20, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:546");
            this.lambda$Fn18 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 20 ? lambda32(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 20) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Boolean lambda32(Object obj) {
            if (strings.isString(obj)) {
                try {
                    this.cnt = AddOp.$Pl.apply2(Integer.valueOf(strings.stringLength((CharSequence) obj)), this.cnt);
                    ports.display(obj, this.port);
                    return Boolean.TRUE;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-length", 1, obj);
                }
            }
            this.cnt = AddOp.$Pl.apply2(printf.Lit7, this.cnt);
            ports.display(obj, this.port);
            return Boolean.TRUE;
        }
    }

    public static Object printf$V(Object obj, Object[] objArr) {
        return Scheme.apply.apply4(fprintf, ports.current$Mnoutput$Mnport.apply0(), obj, LList.makeList(objArr, 0));
    }

    public static Object sprintf$V(Object obj, Object obj2, Object[] objArr) throws Throwable {
        Object objError$V;
        frame13 frame13Var = new frame13();
        frame13Var.str = obj;
        LList lListMakeList = LList.makeList(objArr, 0);
        frame13Var.cnt = Lit1;
        if (strings.isString(frame13Var.str)) {
            objError$V = frame13Var.str;
        } else if (numbers.isNumber(frame13Var.str)) {
            Object obj3 = frame13Var.str;
            try {
                objError$V = strings.makeString(((Number) obj3).intValue());
            } catch (ClassCastException e) {
                throw new WrongType(e, "make-string", 1, obj3);
            }
        } else if (frame13Var.str == Boolean.FALSE) {
            objError$V = strings.makeString(100);
        } else {
            objError$V = misc.error$V(Lit68, new Object[]{"first argument not understood", frame13Var.str});
        }
        frame13Var.s = objError$V;
        Object obj4 = frame13Var.s;
        try {
            frame13Var.end = Integer.valueOf(strings.stringLength((CharSequence) obj4));
            Scheme.apply.apply4(stdio$Cliprintf, frame13Var.lambda$Fn19, obj2, lListMakeList);
            if (strings.isString(frame13Var.str)) {
                return frame13Var.cnt;
            }
            if (Scheme.isEqv.apply2(frame13Var.end, frame13Var.cnt) != Boolean.FALSE) {
                return frame13Var.s;
            }
            Object obj5 = frame13Var.s;
            try {
                CharSequence charSequence = (CharSequence) obj5;
                Object obj6 = frame13Var.cnt;
                try {
                    return strings.substring(charSequence, 0, ((Number) obj6).intValue());
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "substring", 3, obj6);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "substring", 1, obj5);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "string-length", 1, obj4);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        switch (moduleMethod.selector) {
            case 24:
                Object obj = objArr[0];
                Object obj2 = objArr[1];
                int length = objArr.length - 2;
                Object[] objArr2 = new Object[length];
                while (true) {
                    length--;
                    if (length < 0) {
                        return stdio$ClIprintf$V(obj, obj2, objArr2);
                    }
                    objArr2[length] = objArr[length + 2];
                }
            case 25:
                Object obj3 = objArr[0];
                Object obj4 = objArr[1];
                int length2 = objArr.length - 2;
                Object[] objArr3 = new Object[length2];
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        return fprintf$V(obj3, obj4, objArr3);
                    }
                    objArr3[length2] = objArr[length2 + 2];
                }
            case 26:
                Object obj5 = objArr[0];
                int length3 = objArr.length - 1;
                Object[] objArr4 = new Object[length3];
                while (true) {
                    length3--;
                    if (length3 < 0) {
                        return printf$V(obj5, objArr4);
                    }
                    objArr4[length3] = objArr[length3 + 1];
                }
            case 27:
                Object obj6 = objArr[0];
                Object obj7 = objArr[1];
                int length4 = objArr.length - 2;
                Object[] objArr5 = new Object[length4];
                while (true) {
                    length4--;
                    if (length4 < 0) {
                        return sprintf$V(obj6, obj7, objArr5);
                    }
                    objArr5[length4] = objArr[length4 + 2];
                }
            default:
                return super.applyN(moduleMethod, objArr);
        }
    }

    /* compiled from: printf.scm */
    public class frame13 extends ModuleBody {
        Object cnt;
        Object end;
        final ModuleMethod lambda$Fn19;
        Object s;
        Object str;

        public frame13() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 21, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/printf.scm:564");
            this.lambda$Fn19 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 21 ? lambda33(obj) ? Boolean.TRUE : Boolean.FALSE : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 21) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean lambda33(java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 467
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.printf.frame13.lambda33(java.lang.Object):boolean");
        }
    }
}
