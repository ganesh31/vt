package gnu.expr;

import gnu.bytecode.ArrayType;
import gnu.bytecode.Type;
import gnu.lists.LList;
import gnu.mapping.CallContext;
import gnu.mapping.Location;
import gnu.mapping.MethodProc;
import java.lang.reflect.Array;

/* compiled from: LambdaExp.java */
/* loaded from: classes.dex */
class Closure extends MethodProc {
    Object[][] evalFrames;
    LambdaExp lambda;

    @Override // gnu.mapping.Procedure
    public int numArgs() {
        return this.lambda.min_args | (this.lambda.max_args << 12);
    }

    public Closure(LambdaExp lambdaExp, CallContext callContext) {
        this.lambda = lambdaExp;
        Object[][] objArr = callContext.evalFrames;
        if (objArr != null) {
            int length = objArr.length;
            while (length > 0 && objArr[length - 1] == null) {
                length--;
            }
            Object[][] objArr2 = new Object[length][];
            this.evalFrames = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        setSymbol(this.lambda.getSymbol());
    }

    @Override // gnu.mapping.Procedure
    public int match0(CallContext callContext) {
        return matchN(new Object[0], callContext);
    }

    @Override // gnu.mapping.Procedure
    public int match1(Object obj, CallContext callContext) {
        return matchN(new Object[]{obj}, callContext);
    }

    @Override // gnu.mapping.Procedure
    public int match2(Object obj, Object obj2, CallContext callContext) {
        return matchN(new Object[]{obj, obj2}, callContext);
    }

    @Override // gnu.mapping.Procedure
    public int match3(Object obj, Object obj2, Object obj3, CallContext callContext) {
        return matchN(new Object[]{obj, obj2, obj3}, callContext);
    }

    @Override // gnu.mapping.Procedure
    public int match4(Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        return matchN(new Object[]{obj, obj2, obj3, obj4}, callContext);
    }

    @Override // gnu.mapping.Procedure
    public int matchN(Object[] objArr, CallContext callContext) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objSearchForKeyword;
        int i;
        Object objCoerceFromObject;
        Object obj;
        Object objEvalDefaultArg;
        int iNumArgs = numArgs();
        int length = objArr.length;
        int i2 = iNumArgs & 4095;
        if (length < i2) {
            return (-983040) | i2;
        }
        int i3 = iNumArgs >> 12;
        if (length > i3 && i3 >= 0) {
            return (-917504) | i3;
        }
        Object[] objArr2 = new Object[this.lambda.frameSize];
        int i4 = 0;
        int length2 = this.lambda.defaultArgs == null ? 0 : this.lambda.defaultArgs.length - (this.lambda.keywords == null ? 0 : this.lambda.keywords.length);
        int i5 = this.lambda.min_args;
        Declaration declarationFirstDecl = this.lambda.firstDecl();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (declarationFirstDecl != null) {
            if (i6 < i5) {
                i = i6 + 1;
                objCoerceFromObject = objArr[i6];
            } else {
                int i9 = i5 + length2;
                if (i6 < i9) {
                    if (i6 < length) {
                        objEvalDefaultArg = objArr[i6];
                        i6++;
                    } else {
                        objEvalDefaultArg = this.lambda.evalDefaultArg(i7, callContext);
                    }
                    i7++;
                    Object obj2 = objEvalDefaultArg;
                    i = i6;
                    objCoerceFromObject = obj2;
                } else {
                    if (this.lambda.max_args < 0 && i6 == i9) {
                        if (declarationFirstDecl.type instanceof ArrayType) {
                            int i10 = length - i6;
                            Type componentType = ((ArrayType) declarationFirstDecl.type).getComponentType();
                            if (componentType == Type.objectType) {
                                obj = new Object[i10];
                                System.arraycopy(objArr, i6, obj, i4, i10);
                            } else {
                                Object objNewInstance = Array.newInstance((Class<?>) componentType.getReflectClass(), i10);
                                while (i4 < i10) {
                                    int i11 = i6 + i4;
                                    try {
                                        Array.set(objNewInstance, i4, componentType.coerceFromObject(objArr[i11]));
                                        i4++;
                                    } catch (ClassCastException unused) {
                                        return i11 | MethodProc.NO_MATCH_BAD_TYPE;
                                    }
                                }
                                obj = objNewInstance;
                            }
                            i = i6;
                            objCoerceFromObject = obj;
                        } else {
                            objSearchForKeyword = LList.makeList(objArr, i6);
                            i = i6;
                        }
                    } else {
                        int i12 = i8 + 1;
                        objSearchForKeyword = Keyword.searchForKeyword(objArr, i9, this.lambda.keywords[i8]);
                        if (objSearchForKeyword == Special.dfault) {
                            objSearchForKeyword = this.lambda.evalDefaultArg(i7, callContext);
                        }
                        i7++;
                        i = i6;
                        i8 = i12;
                    }
                    objCoerceFromObject = objSearchForKeyword;
                }
            }
            if (declarationFirstDecl.type != null) {
                try {
                    objCoerceFromObject = declarationFirstDecl.type.coerceFromObject(objCoerceFromObject);
                } catch (ClassCastException unused2) {
                    return (-786432) | i;
                }
            }
            if (declarationFirstDecl.isIndirectBinding()) {
                Location locationMakeIndirectLocationFor = declarationFirstDecl.makeIndirectLocationFor();
                locationMakeIndirectLocationFor.set(objCoerceFromObject);
                objCoerceFromObject = locationMakeIndirectLocationFor;
            }
            objArr2[declarationFirstDecl.evalIndex] = objCoerceFromObject;
            declarationFirstDecl = declarationFirstDecl.nextDecl();
            i6 = i;
            i4 = 0;
        }
        callContext.values = objArr2;
        callContext.where = 0;
        callContext.next = 0;
        callContext.proc = this;
        return 0;
    }

    @Override // gnu.mapping.Procedure
    public void apply(CallContext callContext) throws Throwable {
        int iNesting = ScopeExp.nesting(this.lambda);
        Object[] objArr = callContext.values;
        Object[][] objArr2 = callContext.evalFrames;
        Object[][] objArr3 = this.evalFrames;
        int length = objArr3 == null ? 0 : objArr3.length;
        if (iNesting >= length) {
            length = iNesting;
        }
        Object[][] objArr4 = new Object[length + 10][];
        Object[][] objArr5 = this.evalFrames;
        if (objArr5 != null) {
            System.arraycopy(objArr5, 0, objArr4, 0, objArr5.length);
        }
        objArr4[iNesting] = objArr;
        callContext.evalFrames = objArr4;
        try {
            if (this.lambda.body == null) {
                StringBuffer stringBuffer = new StringBuffer("procedure ");
                String name = this.lambda.getName();
                if (name == null) {
                    name = "<anonymous>";
                }
                stringBuffer.append(name);
                int lineNumber = this.lambda.getLineNumber();
                if (lineNumber > 0) {
                    stringBuffer.append(" at line ");
                    stringBuffer.append(lineNumber);
                }
                stringBuffer.append(" was called before it was expanded");
                throw new RuntimeException(stringBuffer.toString());
            }
            this.lambda.body.apply(callContext);
        } finally {
            callContext.evalFrames = objArr2;
        }
    }

    @Override // gnu.mapping.PropertySet
    public Object getProperty(Object obj, Object obj2) {
        Object property = super.getProperty(obj, obj2);
        return property == null ? this.lambda.getProperty(obj, obj2) : property;
    }
}
