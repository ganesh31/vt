package gnu.expr;

import gnu.bytecode.ArrayType;
import gnu.bytecode.ClassType;
import gnu.bytecode.CodeAttr;
import gnu.bytecode.Field;
import gnu.bytecode.Method;
import gnu.bytecode.ObjectType;
import gnu.bytecode.Type;
import gnu.lists.FString;
import gnu.mapping.Symbol;
import gnu.mapping.Table2D;
import gnu.mapping.Values;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectOutput;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.IdentityHashMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class LitTable implements ObjectOutput {
    static Table2D staticTable = new Table2D(100);
    Compilation comp;
    Literal literalsChain;
    int literalsCount;
    ClassType mainClass;
    int stackPointer;
    IdentityHashMap literalTable = new IdentityHashMap(100);
    Object[] valueStack = new Object[20];
    Type[] typeStack = new Type[20];

    @Override // java.io.ObjectOutput, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.ObjectOutput
    public void flush() {
    }

    public LitTable(Compilation compilation) {
        this.comp = compilation;
        this.mainClass = compilation.mainClass;
    }

    public void emit() throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        for (Literal literal = this.literalsChain; literal != null; literal = literal.next) {
            writeObject(literal.value);
        }
        for (Literal literal2 = this.literalsChain; literal2 != null; literal2 = literal2.next) {
            emit(literal2, true);
        }
        this.literalTable = null;
        this.literalsCount = 0;
    }

    void push(Object obj, Type type) {
        int i = this.stackPointer;
        Object[] objArr = this.valueStack;
        if (i >= objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            Type[] typeArr = new Type[this.typeStack.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.typeStack, 0, typeArr, 0, this.stackPointer);
            this.valueStack = objArr2;
            this.typeStack = typeArr;
        }
        Object[] objArr3 = this.valueStack;
        int i2 = this.stackPointer;
        objArr3[i2] = obj;
        this.typeStack[i2] = type;
        this.stackPointer = i2 + 1;
    }

    void error(String str) {
        throw new Error(str);
    }

    @Override // java.io.ObjectOutput, java.io.DataOutput
    public void write(int i) throws IOException {
        error("cannot handle call to write(int) when externalizing literal");
    }

    @Override // java.io.DataOutput
    public void writeBytes(String str) throws IOException {
        error("cannot handle call to writeBytes(String) when externalizing literal");
    }

    @Override // java.io.ObjectOutput, java.io.DataOutput
    public void write(byte[] bArr) throws IOException {
        error("cannot handle call to write(byte[]) when externalizing literal");
    }

    @Override // java.io.ObjectOutput, java.io.DataOutput
    public void write(byte[] bArr, int i, int i2) throws IOException {
        error("cannot handle call to write(byte[],int,int) when externalizing literal");
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z) {
        push(new Boolean(z), Type.booleanType);
    }

    @Override // java.io.DataOutput
    public void writeChar(int i) {
        push(new Character((char) i), Type.charType);
    }

    @Override // java.io.DataOutput
    public void writeByte(int i) {
        push(new Byte((byte) i), Type.byteType);
    }

    @Override // java.io.DataOutput
    public void writeShort(int i) {
        push(new Short((short) i), Type.shortType);
    }

    @Override // java.io.DataOutput
    public void writeInt(int i) {
        push(new Integer(i), Type.intType);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j) {
        push(new Long(j), Type.longType);
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f) {
        push(new Float(f), Type.floatType);
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d) {
        push(new Double(d), Type.doubleType);
    }

    @Override // java.io.DataOutput
    public void writeUTF(String str) {
        push(str, Type.string_type);
    }

    @Override // java.io.DataOutput
    public void writeChars(String str) {
        push(str, Type.string_type);
    }

    @Override // java.io.ObjectOutput
    public void writeObject(Object obj) throws IOException {
        Literal literalFindLiteral = findLiteral(obj);
        if ((literalFindLiteral.flags & 3) != 0) {
            if (literalFindLiteral.field == null && obj != null && !(obj instanceof String)) {
                literalFindLiteral.assign(this);
            }
            if ((literalFindLiteral.flags & 2) == 0) {
                literalFindLiteral.flags |= 4;
            }
        } else {
            literalFindLiteral.flags |= 1;
            int i = this.stackPointer;
            if ((obj instanceof FString) && ((FString) obj).size() < 65535) {
                push(obj.toString(), Type.string_type);
            } else if (obj instanceof Externalizable) {
                ((Externalizable) obj).writeExternal(this);
            } else if (obj instanceof Object[]) {
                for (Object obj2 : (Object[]) obj) {
                    writeObject(obj2);
                }
            } else if (obj != null && !(obj instanceof String) && !(literalFindLiteral.type instanceof ArrayType)) {
                if (obj instanceof BigInteger) {
                    writeChars(obj.toString());
                } else if (obj instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) obj;
                    writeObject(bigDecimal.unscaledValue());
                    writeInt(bigDecimal.scale());
                } else if (obj instanceof Integer) {
                    push(obj, Type.intType);
                } else if (obj instanceof Short) {
                    push(obj, Type.shortType);
                } else if (obj instanceof Byte) {
                    push(obj, Type.byteType);
                } else if (obj instanceof Long) {
                    push(obj, Type.longType);
                } else if (obj instanceof Double) {
                    push(obj, Type.doubleType);
                } else if (obj instanceof Float) {
                    push(obj, Type.floatType);
                } else if (obj instanceof Character) {
                    push(obj, Type.charType);
                } else if (obj instanceof Class) {
                    push(obj, Type.java_lang_Class_type);
                } else if (obj instanceof Pattern) {
                    Pattern pattern = (Pattern) obj;
                    push(pattern.pattern(), Type.string_type);
                    push(Integer.valueOf(pattern.flags()), Type.intType);
                } else {
                    error(obj.getClass().getName() + " does not implement Externalizable");
                }
            }
            int i2 = this.stackPointer - i;
            if (i2 == 0) {
                literalFindLiteral.argValues = Values.noArgs;
                literalFindLiteral.argTypes = Type.typeArray0;
            } else {
                literalFindLiteral.argValues = new Object[i2];
                literalFindLiteral.argTypes = new Type[i2];
                System.arraycopy(this.valueStack, i, literalFindLiteral.argValues, 0, i2);
                System.arraycopy(this.typeStack, i, literalFindLiteral.argTypes, 0, i2);
                this.stackPointer = i;
            }
            literalFindLiteral.flags |= 2;
        }
        push(literalFindLiteral, literalFindLiteral.type);
    }

    public Literal findLiteral(Object obj) {
        Literal literal;
        if (obj == null) {
            return Literal.nullLiteral;
        }
        Literal literal2 = (Literal) this.literalTable.get(obj);
        if (literal2 != null) {
            return literal2;
        }
        if (this.comp.immediate) {
            return new Literal(obj, this);
        }
        Class<?> superclass = obj.getClass();
        Type typeMake = Type.make(superclass);
        synchronized (staticTable) {
            literal = (Literal) staticTable.get(obj, null, null);
            if ((literal == null || literal.value != obj) && (typeMake instanceof ClassType)) {
                ClassType classType = (ClassType) typeMake;
                while (staticTable.get(superclass, Boolean.TRUE, null) == null) {
                    staticTable.put(superclass, Boolean.TRUE, superclass);
                    for (Field fields = classType.getFields(); fields != null; fields = fields.getNext()) {
                        if ((fields.getModifiers() & 25) == 25) {
                            try {
                                Object obj2 = fields.getReflectField().get(null);
                                if (obj2 != null && superclass.isInstance(obj2)) {
                                    Literal literal3 = new Literal(obj2, fields, this);
                                    staticTable.put(obj2, null, literal3);
                                    if (obj == obj2) {
                                        literal = literal3;
                                    }
                                }
                            } catch (Throwable th) {
                                error("caught " + th + " getting static field " + fields);
                            }
                        }
                    }
                    superclass = superclass.getSuperclass();
                    if (superclass == null) {
                        break;
                    }
                    classType = (ClassType) Type.make(superclass);
                }
            }
        }
        if (literal != null) {
            this.literalTable.put(obj, literal);
            return literal;
        }
        return new Literal(obj, typeMake, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c A[PHI: r6
      0x005c: PHI (r6v26 boolean) = (r6v24 boolean), (r6v27 boolean) binds: [B:27:0x0056, B:29:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    gnu.bytecode.Method getMethod(gnu.bytecode.ClassType r29, java.lang.String r30, gnu.expr.Literal r31, boolean r32) throws java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.expr.LitTable.getMethod(gnu.bytecode.ClassType, java.lang.String, gnu.expr.Literal, boolean):gnu.bytecode.Method");
    }

    void putArgs(Literal literal, CodeAttr codeAttr) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Type[] typeArr = literal.argTypes;
        int length = typeArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = literal.argValues[i];
            if (obj instanceof Literal) {
                emit((Literal) obj, false);
            } else {
                this.comp.compileConstant(obj, new StackTarget(typeArr[i]));
            }
        }
    }

    private void store(Literal literal, boolean z, CodeAttr codeAttr) {
        if (literal.field != null) {
            if (!z) {
                codeAttr.emitDup(literal.type);
            }
            codeAttr.emitPutStatic(literal.field);
        }
        literal.flags |= 8;
    }

    void emit(Literal literal, boolean z) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Method method;
        boolean z2;
        CodeAttr code = this.comp.getCode();
        if (literal.value == null) {
            if (z) {
                return;
            }
            code.emitPushNull();
            return;
        }
        if (literal.value instanceof String) {
            if (z) {
                return;
            }
            code.emitPushString(literal.value.toString());
            return;
        }
        if ((literal.flags & 8) != 0) {
            if (z) {
                return;
            }
            code.emitGetStatic(literal.field);
            return;
        }
        boolean z3 = false;
        if (literal.value instanceof Object[]) {
            int length = literal.argValues.length;
            Type componentType = ((ArrayType) literal.type).getComponentType();
            code.emitPushInt(length);
            code.emitNewArray(componentType);
            store(literal, z, code);
            for (int i = 0; i < length; i++) {
                Literal literal2 = (Literal) literal.argValues[i];
                if (literal2.value != null) {
                    code.emitDup(componentType);
                    code.emitPushInt(i);
                    emit(literal2, false);
                    code.emitArrayStore(componentType);
                }
            }
            return;
        }
        if (literal.type instanceof ArrayType) {
            code.emitPushPrimArray(literal.value, (ArrayType) literal.type);
            store(literal, z, code);
            return;
        }
        if (literal.value instanceof Class) {
            Class cls = (Class) literal.value;
            if (cls.isPrimitive()) {
                String name = cls.getName();
                if (name.equals("int")) {
                    name = "integer";
                }
                code.emitGetStatic(ClassType.make("java.lang." + Character.toUpperCase(name.charAt(0)) + name.substring(1)).getDeclaredField("TYPE"));
            } else {
                this.comp.loadClassRef((ObjectType) Type.make(cls));
            }
            store(literal, z, code);
            return;
        }
        if ((literal.value instanceof ClassType) && !((ClassType) literal.value).isExisting()) {
            this.comp.loadClassRef((ClassType) literal.value);
            Method declaredMethod = Compilation.typeType.getDeclaredMethod("valueOf", 1);
            if (declaredMethod == null) {
                declaredMethod = Compilation.typeType.getDeclaredMethod("make", 1);
            }
            code.emitInvokeStatic(declaredMethod);
            code.emitCheckcast(Compilation.typeClassType);
            store(literal, z, code);
            return;
        }
        ClassType classType = (ClassType) literal.type;
        boolean z4 = (literal.flags & 4) != 0;
        Method declaredMethod2 = null;
        if (z4) {
            method = null;
            z2 = false;
        } else {
            method = !(literal.value instanceof Symbol) ? getMethod(classType, "valueOf", literal, true) : null;
            if (method == null && !(literal.value instanceof Values)) {
                method = getMethod(classType, literal.value instanceof Pattern ? "compile" : "make", literal, true);
            }
            if (method != null) {
                z2 = true;
            } else {
                if (literal.argTypes.length > 0) {
                    method = getMethod(classType, "<init>", literal, false);
                }
                z2 = false;
            }
            if (method == null) {
                z4 = true;
            }
        }
        if (z4) {
            method = getMethod(classType, "set", literal, false);
        }
        if (method == null && literal.argTypes.length > 0) {
            error("no method to construct " + literal.type);
        }
        if (z2) {
            putArgs(literal, code);
            code.emitInvokeStatic(method);
        } else if (z4) {
            code.emitNew(classType);
            code.emitDup(classType);
            code.emitInvokeSpecial(classType.getDeclaredMethod("<init>", 0));
        } else {
            code.emitNew(classType);
            code.emitDup(classType);
            putArgs(literal, code);
            code.emitInvokeSpecial(method);
        }
        if (!z2 && !(literal.value instanceof Values)) {
            declaredMethod2 = classType.getDeclaredMethod("readResolve", 0);
        }
        if (declaredMethod2 != null) {
            code.emitInvokeVirtual(declaredMethod2);
            classType.emitCoerceFromObject(code);
        }
        if (z && (!z4 || method == null)) {
            z3 = true;
        }
        store(literal, z3, code);
        if (!z4 || method == null) {
            return;
        }
        if (!z) {
            code.emitDup(classType);
        }
        putArgs(literal, code);
        code.emitInvokeVirtual(method);
    }
}
