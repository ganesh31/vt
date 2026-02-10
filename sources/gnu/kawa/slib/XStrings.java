package gnu.kawa.slib;

import androidx.fragment.app.FragmentTransaction;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.lists.Consumer;
import gnu.mapping.CallContext;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Values;
import gnu.math.IntNum;

/* compiled from: XStrings.scm */
/* loaded from: classes.dex */
public class XStrings extends ModuleBody {
    public static final ModuleMethod string$Mnlength;
    public static final ModuleMethod substring;
    static final SimpleSymbol Lit2 = (SimpleSymbol) new SimpleSymbol("string-length").readResolve();
    static final SimpleSymbol Lit1 = (SimpleSymbol) new SimpleSymbol("substring").readResolve();
    static final IntNum Lit0 = IntNum.make(Integer.MAX_VALUE);
    public static final XStrings $instance = new XStrings();

    static {
        XStrings xStrings = $instance;
        substring = new ModuleMethod(xStrings, 1, Lit1, 12290);
        string$Mnlength = new ModuleMethod(xStrings, 3, Lit2, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        $instance.run();
    }

    public XStrings() {
        ModuleInfo.register(this);
    }

    public static Object substring(Object obj, Object obj2) {
        return substring(obj, obj2, Lit0);
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
        return moduleMethod.selector == 1 ? substring(obj, obj2) : super.apply2(moduleMethod, obj, obj2);
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
        return moduleMethod.selector == 1 ? substring(obj, obj2, obj3) : super.apply3(moduleMethod, obj, obj2, obj3);
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        if (moduleMethod.selector != 1) {
            return super.match2(moduleMethod, obj, obj2, callContext);
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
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

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return gnu.mapping.Values.empty;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object substring(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            gnu.mapping.Values r0 = gnu.mapping.Values.empty
            r1 = 0
            r2 = 1
            if (r4 != r0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto Le
            if (r0 == 0) goto L1f
            goto L1c
        Le:
            gnu.mapping.Values r0 = gnu.mapping.Values.empty
            if (r5 != r0) goto L13
            r1 = 1
        L13:
            if (r1 == 0) goto L18
            if (r1 == 0) goto L1f
            goto L1c
        L18:
            gnu.mapping.Values r0 = gnu.mapping.Values.empty
            if (r6 != r0) goto L1f
        L1c:
            gnu.mapping.Values r4 = gnu.mapping.Values.empty
            goto L3e
        L1f:
            r0 = -2
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.ClassCastException -> L52
            int r1 = r4.length()
            r3 = r5
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.ClassCastException -> L48
            int r5 = r3.intValue()     // Catch: java.lang.ClassCastException -> L48
            int r5 = r5 - r2
            r2 = r6
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.lang.ClassCastException -> L3f
            int r6 = r2.intValue()     // Catch: java.lang.ClassCastException -> L3f
            int r1 = r1 - r5
            if (r6 <= r1) goto L39
            r6 = r1
        L39:
            int r6 = r6 + r5
            java.lang.String r4 = r4.substring(r5, r6)
        L3e:
            return r4
        L3f:
            r4 = move-exception
            gnu.mapping.WrongType r5 = new gnu.mapping.WrongType
            java.lang.String r1 = "len"
            r5.<init>(r4, r1, r0, r6)
            throw r5
        L48:
            r4 = move-exception
            gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
            java.lang.String r1 = "sindex"
            r6.<init>(r4, r1, r0, r5)
            throw r6
        L52:
            r5 = move-exception
            gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
            java.lang.String r1 = "s"
            r6.<init>(r5, r1, r0, r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.XStrings.substring(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        return moduleMethod.selector == 3 ? stringLength(obj) : super.apply1(moduleMethod, obj);
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        if (moduleMethod.selector != 3) {
            return super.match1(moduleMethod, obj, callContext);
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    public static Object stringLength(Object obj) {
        return obj == Values.empty ? Values.empty : Integer.valueOf(((String) obj).length());
    }
}
