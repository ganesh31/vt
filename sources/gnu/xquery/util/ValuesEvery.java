package gnu.xquery.util;

import gnu.mapping.CallContext;
import gnu.mapping.MethodProc;
import gnu.mapping.Procedure;
import gnu.mapping.Values;

/* loaded from: classes.dex */
public class ValuesEvery extends MethodProc {
    public static final ValuesEvery every = new ValuesEvery(true);
    public static final ValuesEvery some = new ValuesEvery(false);
    boolean matchAll;

    @Override // gnu.mapping.Procedure
    public int numArgs() {
        return 8194;
    }

    public ValuesEvery(boolean z) {
        this.matchAll = z;
    }

    @Override // gnu.mapping.Procedure
    public void apply(CallContext callContext) throws Throwable {
        Procedure procedure = (Procedure) callContext.getNextArg();
        Object nextArg = callContext.getNextArg();
        boolean zBooleanValue = this.matchAll;
        Procedure.checkArgCount(procedure, 1);
        if (nextArg instanceof Values) {
            int iNextPos = 0;
            Values values = (Values) nextArg;
            do {
                iNextPos = values.nextPos(iNextPos);
                if (iNextPos == 0) {
                    break;
                }
                procedure.check1(values.getPosPrevious(iNextPos), callContext);
                zBooleanValue = BooleanValue.booleanValue(callContext.runUntilValue());
            } while (zBooleanValue == this.matchAll);
        } else {
            procedure.check1(nextArg, callContext);
            zBooleanValue = BooleanValue.booleanValue(callContext.runUntilValue());
        }
        callContext.consumer.writeBoolean(zBooleanValue);
    }
}
