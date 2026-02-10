package gnu.kawa.lispexpr;

import gnu.bytecode.Access;
import gnu.expr.Keyword;
import gnu.expr.QuoteExp;
import gnu.expr.Special;
import gnu.kawa.util.GeneralHashTable;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.Sequence;
import gnu.mapping.Environment;
import gnu.mapping.InPort;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.math.IntNum;
import gnu.text.Char;
import gnu.text.Lexer;
import gnu.text.LineBufferedReader;
import gnu.text.SourceMessages;
import gnu.text.SyntaxException;
import java.io.IOException;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes.dex */
public class LispReader extends Lexer {
    static final int SCM_COMPLEX = 1;
    public static final int SCM_NUMBERS = 1;
    public static final char TOKEN_ESCAPE_CHAR = 65535;
    protected boolean seenEscapes;
    GeneralHashTable<Integer, Object> sharedStructureTable;

    public LispReader(LineBufferedReader lineBufferedReader) {
        super(lineBufferedReader);
    }

    public LispReader(LineBufferedReader lineBufferedReader, SourceMessages sourceMessages) {
        super(lineBufferedReader, sourceMessages);
    }

    public final void readNestedComment(char c, char c2) throws SyntaxException, IOException {
        int lineNumber = this.port.getLineNumber();
        int columnNumber = this.port.getColumnNumber();
        int i = 1;
        do {
            int i2 = read();
            if (i2 == 124) {
                i2 = read();
                if (i2 == c) {
                    i--;
                }
            } else if (i2 == c && (i2 = read()) == c2) {
                i++;
            }
            if (i2 < 0) {
                eofError("unexpected end-of-file in " + c + c2 + " comment starting here", lineNumber + 1, columnNumber - 1);
                return;
            }
        } while (i > 0);
    }

    static char getReadCase() {
        try {
            char cCharAt = Environment.getCurrent().get("symbol-read-case", "P").toString().charAt(0);
            if (cCharAt != 'P') {
                if (cCharAt == 'u') {
                    return 'U';
                }
                if (cCharAt == 'd' || cCharAt == 'l' || cCharAt == 'L') {
                    return 'D';
                }
                if (cCharAt == 'i') {
                    return Access.INNERCLASS_CONTEXT;
                }
            }
            return cCharAt;
        } catch (Exception unused) {
            return 'P';
        }
    }

    public Object readValues(int i, ReadTable readTable) throws SyntaxException, IOException {
        return readValues(i, readTable.lookup(i), readTable);
    }

    public Object readValues(int i, ReadTableEntry readTableEntry, ReadTable readTable) throws SyntaxException, IOException {
        int i2 = this.tokenBufferLength;
        this.seenEscapes = false;
        int kind = readTableEntry.getKind();
        if (kind != 0) {
            if (kind == 1) {
                return Values.empty;
            }
            if (kind == 5 || kind == 6) {
                return readTableEntry.read(this, i, -1);
            }
            return readAndHandleToken(i, i2, readTable);
        }
        String str = "invalid character #\\" + ((char) i);
        if (this.interactive) {
            fatal(str);
        } else {
            error(str);
        }
        return Values.empty;
    }

    protected Object readAndHandleToken(int i, int i2, ReadTable readTable) throws SyntaxException, IOException {
        int i3;
        Object number;
        readToken(i, getReadCase(), readTable);
        int i4 = this.tokenBufferLength;
        if (!this.seenEscapes && (number = parseNumber(this.tokenBuffer, i2, i4 - i2, (char) 0, 0, 1)) != null && !(number instanceof String)) {
            return number;
        }
        char readCase = getReadCase();
        char c = 65535;
        int i5 = 0;
        if (readCase == 'I') {
            int i6 = i2;
            int i7 = 0;
            int i8 = 0;
            while (i6 < i4) {
                char c2 = this.tokenBuffer[i6];
                if (c2 == 65535) {
                    i6++;
                } else if (Character.isLowerCase(c2)) {
                    i7++;
                } else if (Character.isUpperCase(c2)) {
                    i8++;
                }
                i6++;
            }
            readCase = i7 == 0 ? 'D' : i8 == 0 ? 'U' : 'P';
        }
        boolean z = i4 >= i2 + 2 && this.tokenBuffer[i4 + (-1)] == '}' && this.tokenBuffer[i4 + (-2)] != 65535 && peek() == 58;
        int i9 = i2;
        int i10 = i9;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        while (i9 < i4) {
            char lowerCase = this.tokenBuffer[i9];
            if (lowerCase == c) {
                i9++;
                if (i9 < i4) {
                    i3 = i10 + 1;
                    this.tokenBuffer[i10] = this.tokenBuffer[i9];
                }
                i9++;
                c = 65535;
            } else {
                if (z) {
                    if (lowerCase == '{') {
                        if (i13 < 0) {
                            i13 = i10;
                        }
                        i5++;
                    } else if (lowerCase == '}' && i5 - 1 >= 0 && i5 == 0 && i12 < 0) {
                        i12 = i10;
                    }
                }
                if (i5 <= 0) {
                    if (lowerCase == ':') {
                        i11 = i11 >= 0 ? -1 : i10;
                    } else if (readCase == 'U') {
                        lowerCase = Character.toUpperCase(lowerCase);
                    } else if (readCase == 'D') {
                        lowerCase = Character.toLowerCase(lowerCase);
                    }
                }
                i3 = i10 + 1;
                this.tokenBuffer[i10] = lowerCase;
            }
            i10 = i3;
            i9++;
            c = 65535;
        }
        int i14 = i10 - i2;
        if (i13 >= 0 && i12 > i13) {
            String str = i13 > 0 ? new String(this.tokenBuffer, i2, i13 - i2) : null;
            int i15 = i13 + 1;
            String str2 = new String(this.tokenBuffer, i15, i12 - i15);
            read();
            int i16 = read();
            Object values = readValues(i16, readTable.lookup(i16), readTable);
            if (!(values instanceof SimpleSymbol)) {
                error("expected identifier in symbol after '{URI}:'");
            }
            return Symbol.valueOf(values.toString(), str2, str);
        }
        if (readTable.initialColonIsKeyword && i11 == i2 && i14 > 1) {
            int i17 = i2 + 1;
            return Keyword.make(new String(this.tokenBuffer, i17, i10 - i17).intern());
        }
        if (readTable.finalColonIsKeyword && i11 == i10 - 1 && (i14 > 1 || this.seenEscapes)) {
            return Keyword.make(new String(this.tokenBuffer, i2, i14 - 1).intern());
        }
        return readTable.makeSymbol(new String(this.tokenBuffer, i2, i14));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        unread(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void readToken(int r9, char r10, gnu.kawa.lispexpr.ReadTable r11) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            r8 = this;
            r10 = 0
            r0 = 0
        L2:
            if (r9 >= 0) goto Lc
            if (r10 == 0) goto L49
            java.lang.String r1 = "unexpected EOF between escapes"
            r8.eofError(r1)
        Lc:
            gnu.kawa.lispexpr.ReadTableEntry r1 = r11.lookup(r9)
            int r2 = r1.getKind()
            r3 = 65535(0xffff, float:9.1834E-41)
            r4 = 1
            if (r2 != 0) goto L35
            if (r10 == 0) goto L24
            r8.tokenBufferAppend(r3)
            r8.tokenBufferAppend(r9)
            goto Lad
        L24:
            r1 = 125(0x7d, float:1.75E-43)
            if (r9 != r1) goto L31
            int r0 = r0 + (-1)
            if (r0 < 0) goto L31
            r8.tokenBufferAppend(r9)
            goto Lad
        L31:
            r8.unread(r9)
            goto L49
        L35:
            char r5 = r11.postfixLookupOperator
            r6 = 5
            if (r9 != r5) goto L51
            if (r10 != 0) goto L51
            gnu.text.LineBufferedReader r5 = r8.port
            int r5 = r5.peek()
            char r7 = r11.postfixLookupOperator
            if (r5 != r7) goto L4a
            r8.unread(r9)
        L49:
            return
        L4a:
            boolean r5 = r8.validPostfixLookupStart(r5, r11)
            if (r5 == 0) goto L51
            r2 = 5
        L51:
            r5 = 3
            if (r2 != r5) goto L79
            int r9 = r8.read()
            if (r9 >= 0) goto L60
            java.lang.String r1 = "unexpected EOF after single escape"
            r8.eofError(r1)
        L60:
            boolean r1 = r11.hexEscapeAfterBackslash
            if (r1 == 0) goto L70
            r1 = 120(0x78, float:1.68E-43)
            if (r9 == r1) goto L6c
            r1 = 88
            if (r9 != r1) goto L70
        L6c:
            int r9 = r8.readHexEscape()
        L70:
            r8.tokenBufferAppend(r3)
            r8.tokenBufferAppend(r9)
            r8.seenEscapes = r4
            goto Lad
        L79:
            r5 = 4
            if (r2 != r5) goto L82
            r9 = r10 ^ 1
            r8.seenEscapes = r4
            r10 = r9
            goto Lad
        L82:
            if (r10 == 0) goto L8b
            r8.tokenBufferAppend(r3)
            r8.tokenBufferAppend(r9)
            goto Lad
        L8b:
            if (r2 == r4) goto Lb3
            r3 = 2
            if (r2 == r3) goto La0
            if (r2 == r5) goto L9c
            if (r2 == r6) goto L98
            r1 = 6
            if (r2 == r1) goto Laa
            goto Lad
        L98:
            r8.unread(r9)
            return
        L9c:
            r8.seenEscapes = r4
            r10 = 1
            goto Lad
        La0:
            r2 = 123(0x7b, float:1.72E-43)
            if (r9 != r2) goto Laa
            gnu.kawa.lispexpr.ReadTableEntry r2 = gnu.kawa.lispexpr.ReadTableEntry.brace
            if (r1 != r2) goto Laa
            int r0 = r0 + 1
        Laa:
            r8.tokenBufferAppend(r9)
        Lad:
            int r9 = r8.read()
            goto L2
        Lb3:
            r8.unread(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.readToken(int, char, gnu.kawa.lispexpr.ReadTable):void");
    }

    public Object readObject() throws SyntaxException, IOException {
        Object objHandlePostfix;
        char c = ((InPort) this.port).readState;
        int i = this.tokenBufferLength;
        ((InPort) this.port).readState = ' ';
        try {
            ReadTable current = ReadTable.getCurrent();
            while (true) {
                int lineNumber = this.port.getLineNumber();
                int columnNumber = this.port.getColumnNumber();
                int i2 = this.port.read();
                if (i2 < 0) {
                    objHandlePostfix = Sequence.eofValue;
                    break;
                }
                Object values = readValues(i2, current);
                if (values != Values.empty) {
                    objHandlePostfix = handlePostfix(values, current, lineNumber, columnNumber);
                    break;
                }
            }
            return objHandlePostfix;
        } finally {
            this.tokenBufferLength = i;
            ((InPort) this.port).readState = c;
        }
    }

    protected boolean validPostfixLookupStart(int i, ReadTable readTable) throws IOException {
        int kind;
        if (i < 0 || i == 58 || i == readTable.postfixLookupOperator) {
            return false;
        }
        return i == 44 || (kind = readTable.lookup(i).getKind()) == 2 || kind == 6 || kind == 4 || kind == 3;
    }

    Object handlePostfix(Object obj, ReadTable readTable, int i, int i2) throws SyntaxException, IOException {
        if (obj == QuoteExp.voidExp) {
            obj = Values.empty;
        }
        while (true) {
            int iPeek = this.port.peek();
            if (iPeek < 0 || iPeek != readTable.postfixLookupOperator) {
                break;
            }
            this.port.read();
            if (!validPostfixLookupStart(this.port.peek(), readTable)) {
                unread();
                break;
            }
            int i3 = this.port.read();
            obj = PairWithPosition.make(LispLanguage.lookup_sym, LList.list2(obj, LList.list2(readTable.makeSymbol(LispLanguage.quasiquote_sym), readValues(i3, readTable.lookup(i3), readTable))), this.port.getName(), i + 1, i2 + 1);
        }
        return obj;
    }

    private boolean isPotentialNumber(char[] cArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char c = cArr[i4];
            if (Character.isDigit(c)) {
                i3++;
            } else if (c == '-' || c == '+') {
                if (i4 + 1 == i2) {
                    return false;
                }
            } else {
                if (c == '#') {
                    return true;
                }
                if (Character.isLetter(c) || c == '/' || c == '_' || c == '^') {
                    if (i4 == i) {
                        return false;
                    }
                } else if (c != '.') {
                    return false;
                }
            }
        }
        return i3 > 0;
    }

    public static Object parseNumber(CharSequence charSequence, int i) {
        char[] charArray;
        if (charSequence instanceof FString) {
            charArray = ((FString) charSequence).data;
        } else {
            charArray = charSequence.toString().toCharArray();
        }
        return parseNumber(charArray, 0, charSequence.length(), (char) 0, i, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0192, code lost:
    
        r32 = r10;
        r10 = r0;
        r0 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01af, code lost:
    
        if (java.lang.Character.digit(r11, 10) < 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x023e, code lost:
    
        if (r1 >= 0) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0240, code lost:
    
        if (r20 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0242, code lost:
    
        r13 = r0 + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0244, code lost:
    
        if (r13 >= r8) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x024a, code lost:
    
        if (r34[r0 + 3] != r11) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0250, code lost:
    
        if (r34[r13] != '0') goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0256, code lost:
    
        if (r34[r0] != 'i') goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0258, code lost:
    
        r13 = 'n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x025e, code lost:
    
        if (r34[r0 + 1] != 'n') goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0266, code lost:
    
        if (r34[r0 + 2] != 'f') goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0268, code lost:
    
        r13 = 'i';
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x026b, code lost:
    
        r13 = 'n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x026f, code lost:
    
        if (r34[r0] != r13) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0277, code lost:
    
        if (r34[r0 + 1] != 'a') goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x027d, code lost:
    
        if (r34[r0 + 2] != r13) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0280, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0281, code lost:
    
        if (r13 != 0) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0283, code lost:
    
        return "no digits";
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0284, code lost:
    
        r9 = r0 + 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0288, code lost:
    
        r9 = r0;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x028c, code lost:
    
        if (r14 == 'i') goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0290, code lost:
    
        if (r14 == 'I') goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0292, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0296, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0297, code lost:
    
        if (r13 == 0) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0299, code lost:
    
        if (r13 != 'i') goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x029b, code lost:
    
        r0 = Double.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x029e, code lost:
    
        r0 = Double.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x02a2, code lost:
    
        if (r4 == false) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x02a4, code lost:
    
        r0 = -r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x02a5, code lost:
    
        r2 = new gnu.math.DFloNum(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x02aa, code lost:
    
        if (r2 >= 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x02ac, code lost:
    
        if (r3 < 0) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x02b0, code lost:
    
        r0 = valueOf(r34, r1, r9 - r1, r12, r4, r5);
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x02b9, code lost:
    
        if (r10 != null) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x02bb, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x02c1, code lost:
    
        if (r0.isZero() == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x02c3, code lost:
    
        r1 = r10.isZero();
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x02c7, code lost:
    
        if (r11 == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x02cb, code lost:
    
        if (r1 == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x02cd, code lost:
    
        r1 = Double.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x02d0, code lost:
    
        if (r18 == false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x02d2, code lost:
    
        r1 = Double.NEGATIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x02d5, code lost:
    
        r1 = Double.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x02d7, code lost:
    
        r0 = new gnu.math.DFloNum(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x02db, code lost:
    
        if (r1 == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x02dd, code lost:
    
        return "0/0 is undefined";
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x02e0, code lost:
    
        r0 = gnu.math.RatNum.make(r10, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x02e5, code lost:
    
        r0 = gnu.math.RatNum.make(r10, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x02ea, code lost:
    
        if (r11 == false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x02f0, code lost:
    
        if (r2.isExact() == false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x02f4, code lost:
    
        if (r18 == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x02fa, code lost:
    
        if (r2.isZero() == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02fc, code lost:
    
        r1 = -0.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x02ff, code lost:
    
        r1 = r2.doubleValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0303, code lost:
    
        r2 = new gnu.math.DFloNum(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0307, code lost:
    
        r0 = 'e';
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x030c, code lost:
    
        if (r1 <= r3) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x030e, code lost:
    
        if (r3 < 0) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0310, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0311, code lost:
    
        if (r10 == null) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0313, code lost:
    
        return "floating-point number after fraction symbol '/'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0316, code lost:
    
        r0 = new java.lang.String(r34, r1, r9 - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x031d, code lost:
    
        if (r2 < 0) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x031f, code lost:
    
        r6 = java.lang.Character.toLowerCase(r34[r2]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0327, code lost:
    
        if (r6 == 'e') goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0329, code lost:
    
        r2 = r2 - r1;
        r0 = r0.substring(0, r2) + 'e' + r0.substring(r2 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x034a, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x034c, code lost:
    
        r0 = gnu.lists.Convert.parseDouble(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0352, code lost:
    
        if (r4 == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0354, code lost:
    
        r0 = -r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0355, code lost:
    
        r2 = new gnu.math.DFloNum(r0);
        r0 = 'e';
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x035a, code lost:
    
        if (r14 == r0) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x035e, code lost:
    
        if (r14 != 'E') goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0360, code lost:
    
        r2 = r2.toExact();
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0364, code lost:
    
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0365, code lost:
    
        if (r9 >= r8) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0367, code lost:
    
        r1 = r9 + 1;
        r0 = r34[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x036d, code lost:
    
        if (r0 != '@') goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x036f, code lost:
    
        r0 = parseNumber(r34, r1, r8 - r1, r14, 10, r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x037e, code lost:
    
        if ((r0 instanceof java.lang.String) == false) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0380, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0383, code lost:
    
        if ((r0 instanceof gnu.math.RealNum) != false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0385, code lost:
    
        return "invalid complex polar constant";
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0388, code lost:
    
        r0 = (gnu.math.RealNum) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x038e, code lost:
    
        if (r10.isZero() == false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0394, code lost:
    
        if (r0.isExact() != false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x039d, code lost:
    
        return new gnu.math.DFloNum(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x03a2, code lost:
    
        return gnu.math.Complex.polar(r10, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x03a5, code lost:
    
        if (r0 == '-') goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x03a9, code lost:
    
        if (r0 != '+') goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x03ac, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x03b1, code lost:
    
        if (java.lang.Character.isLetter(r0) != false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x03b3, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x03b7, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x03b9, code lost:
    
        if (r1 != r8) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x03bc, code lost:
    
        if (r6 != 1) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x03be, code lost:
    
        r0 = r34[r1 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x03c4, code lost:
    
        if (r0 == 'i') goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x03c8, code lost:
    
        if (r0 != 'I') goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x03ca, code lost:
    
        if (r1 >= r8) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x03cc, code lost:
    
        return "junk after imaginary suffix 'i'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03d7, code lost:
    
        return gnu.math.Complex.make(gnu.math.IntNum.zero(), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03d8, code lost:
    
        return "excess junk after number";
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03db, code lost:
    
        r0 = r1 + 1;
        r1 = r34[r1];
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03ea, code lost:
    
        r1 = r1 - 1;
        r0 = parseNumber(r34, r1, r8 - r1, r14, 10, r39);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x03fb, code lost:
    
        if ((r0 instanceof java.lang.String) == false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x03fd, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0400, code lost:
    
        if ((r0 instanceof gnu.math.Complex) != false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0418, code lost:
    
        return "invalid numeric constant (" + r0 + ")";
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0419, code lost:
    
        r0 = (gnu.math.Complex) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0423, code lost:
    
        if (r0.re().isZero() != false) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0425, code lost:
    
        return "invalid numeric constant";
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0430, code lost:
    
        return gnu.math.Complex.make(r10, r0.im());
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0433, code lost:
    
        if ((r10 instanceof gnu.math.DFloNum) == false) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0435, code lost:
    
        if (r6 <= 0) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0439, code lost:
    
        if (r6 == 'e') goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x043b, code lost:
    
        r0 = r10.doubleValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0441, code lost:
    
        if (r6 == 'd') goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0445, code lost:
    
        if (r6 == 'f') goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0449, code lost:
    
        if (r6 == 'l') goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x044d, code lost:
    
        if (r6 == 's') goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0454, code lost:
    
        return java.math.BigDecimal.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x045a, code lost:
    
        return java.lang.Float.valueOf((float) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x045f, code lost:
    
        return java.lang.Double.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0460, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:?, code lost:
    
        return "excess junk after number";
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0199 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object parseNumber(char[] r34, int r35, int r36, char r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.parseNumber(char[], int, int, char, int, int):java.lang.Object");
    }

    private static IntNum valueOf(char[] cArr, int i, int i2, int i3, boolean z, long j) {
        if (i2 + i3 <= 28) {
            if (z) {
                j = -j;
            }
            return IntNum.make(j);
        }
        return IntNum.valueOf(cArr, i, i2, i3, z);
    }

    public int readEscape() throws SyntaxException, IOException {
        int i = read();
        if (i < 0) {
            eofError("unexpected EOF in character literal");
            return -1;
        }
        return readEscape(i);
    }

    public final int readEscape(int i) throws SyntaxException, IOException {
        char c = (char) i;
        if (c != '\t' && c != '\n') {
            if (c == 'a') {
                return 7;
            }
            if (c == 'b') {
                return 8;
            }
            if (c == 'e') {
                return 27;
            }
            if (c == 'f') {
                return 12;
            }
            switch (c) {
                case '\r':
                case ' ':
                    break;
                case '\"':
                    return 34;
                case 'C':
                    if (read() != 45) {
                        error("Invalid escape character syntax");
                        return 63;
                    }
                    break;
                case 'M':
                    if (read() != 45) {
                        error("Invalid escape character syntax");
                        return 63;
                    }
                    int escape = read();
                    if (escape == 92) {
                        escape = readEscape();
                    }
                    return escape | 128;
                case 'X':
                case 'x':
                    return readHexEscape();
                case '\\':
                    return 92;
                case '^':
                    break;
                case 'n':
                    return 10;
                case 'r':
                    return 13;
                default:
                    int i2 = 0;
                    switch (c) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                            int i3 = i - 48;
                            while (true) {
                                i2++;
                                if (i2 >= 3) {
                                    return i3;
                                }
                                int i4 = read();
                                int iDigit = Character.digit((char) i4, 8);
                                if (iDigit < 0) {
                                    if (i4 < 0) {
                                        return i3;
                                    }
                                    unread(i4);
                                    return i3;
                                }
                                i3 = (i3 << 3) + iDigit;
                            }
                        default:
                            switch (c) {
                                case 't':
                                    return 9;
                                case 'u':
                                    int i5 = 4;
                                    while (true) {
                                        i5--;
                                        if (i5 < 0) {
                                            return i2;
                                        }
                                        int i6 = read();
                                        if (i6 < 0) {
                                            eofError("premature EOF in \\u escape");
                                        }
                                        int iDigit2 = Character.digit((char) i6, 16);
                                        if (iDigit2 < 0) {
                                            error("non-hex character following \\u");
                                        }
                                        i2 = (i2 * 16) + iDigit2;
                                    }
                                case 'v':
                                    return 11;
                                default:
                                    return i;
                            }
                    }
            }
            int escape2 = read();
            if (escape2 == 92) {
                escape2 = readEscape();
            }
            return escape2 == 63 ? WorkQueueKt.MASK : escape2 & 159;
        }
        while (i >= 0) {
            if (i != 10) {
                if (i == 13) {
                    if (peek() == 10) {
                        skip();
                    }
                    i = 10;
                } else if (i != 32 && i != 9) {
                    unread(i);
                } else {
                    i = read();
                }
            }
            if (i != 10) {
                return i;
            }
            while (true) {
                int i7 = read();
                if (i7 < 0) {
                    eofError("unexpected EOF in literal");
                    return -1;
                }
                if (i7 != 32 && i7 != 9) {
                    unread(i7);
                    return -2;
                }
            }
        }
        eofError("unexpected EOF in literal");
        return -1;
    }

    public int readHexEscape() throws SyntaxException, IOException {
        int i;
        int i2 = 0;
        while (true) {
            i = read();
            int iDigit = Character.digit((char) i, 16);
            if (iDigit < 0) {
                break;
            }
            i2 = (i2 << 4) + iDigit;
        }
        if (i != 59 && i >= 0) {
            unread(i);
        }
        return i2;
    }

    public final Object readObject(int i) throws SyntaxException, IOException {
        unread(i);
        return readObject();
    }

    public Object readCommand() throws SyntaxException, IOException {
        return readObject();
    }

    protected Object makeNil() {
        return LList.Empty;
    }

    protected Pair makePair(Object obj, int i, int i2) {
        return makePair(obj, LList.Empty, i, i2);
    }

    protected Pair makePair(Object obj, Object obj2, int i, int i2) {
        String name = this.port.getName();
        if (name != null && i >= 0) {
            return PairWithPosition.make(obj, obj2, name, i + 1, i2 + 1);
        }
        return Pair.make(obj, obj2);
    }

    protected void setCdr(Object obj, Object obj2) {
        ((Pair) obj).setCdrBackdoor(obj2);
    }

    public static Object readNumberWithRadix(int i, LispReader lispReader, int i2) throws SyntaxException, IOException {
        int i3 = lispReader.tokenBufferLength - i;
        lispReader.readToken(lispReader.read(), 'P', ReadTable.getCurrent());
        int i4 = lispReader.tokenBufferLength;
        if (i3 == i4) {
            lispReader.error("missing numeric token");
            return IntNum.zero();
        }
        Object number = parseNumber(lispReader.tokenBuffer, i3, i4 - i3, (char) 0, i2, 0);
        if (number instanceof String) {
            lispReader.error((String) number);
            return IntNum.zero();
        }
        if (number != null) {
            return number;
        }
        lispReader.error("invalid numeric constant");
        return IntNum.zero();
    }

    public static Object readCharacter(LispReader lispReader) throws SyntaxException, IOException {
        int i = lispReader.read();
        if (i < 0) {
            lispReader.eofError("unexpected EOF in character literal");
        }
        int i2 = lispReader.tokenBufferLength;
        lispReader.tokenBufferAppend(i);
        lispReader.readToken(lispReader.read(), 'D', ReadTable.getCurrent());
        char[] cArr = lispReader.tokenBuffer;
        int i3 = lispReader.tokenBufferLength - i2;
        if (i3 == 1) {
            return Char.make(cArr[i2]);
        }
        String str = new String(cArr, i2, i3);
        int iNameToChar = Char.nameToChar(str);
        if (iNameToChar >= 0) {
            return Char.make(iNameToChar);
        }
        char c = cArr[i2];
        if (c == 'x' || c == 'X') {
            int i4 = 0;
            for (int i5 = 1; i5 != i3; i5++) {
                int iDigit = Character.digit(cArr[i2 + i5], 16);
                if (iDigit >= 0 && (i4 = (i4 * 16) + iDigit) <= 1114111) {
                }
            }
            return Char.make(i4);
        }
        int iDigit2 = Character.digit((int) c, 8);
        if (iDigit2 >= 0) {
            for (int i6 = 1; i6 != i3; i6++) {
                int iDigit3 = Character.digit(cArr[i2 + i6], 8);
                if (iDigit3 >= 0) {
                    iDigit2 = (iDigit2 * 8) + iDigit3;
                }
            }
            return Char.make(iDigit2);
        }
        lispReader.error("unknown character name: " + str);
        return Char.make(63);
    }

    public static Object readSpecial(LispReader lispReader) throws SyntaxException, IOException {
        int i = lispReader.read();
        if (i < 0) {
            lispReader.eofError("unexpected EOF in #! special form");
        }
        if (i == 47 && lispReader.getLineNumber() == 0 && lispReader.getColumnNumber() == 3) {
            ReaderIgnoreRestOfLine.getInstance().read(lispReader, 35, 1);
            return Values.empty;
        }
        int i2 = lispReader.tokenBufferLength;
        lispReader.tokenBufferAppend(i);
        lispReader.readToken(lispReader.read(), 'D', ReadTable.getCurrent());
        String str = new String(lispReader.tokenBuffer, i2, lispReader.tokenBufferLength - i2);
        if (str.equals("optional")) {
            return Special.optional;
        }
        if (str.equals("rest")) {
            return Special.rest;
        }
        if (str.equals("key")) {
            return Special.key;
        }
        if (str.equals("eof")) {
            return Special.eof;
        }
        if (str.equals("void")) {
            return QuoteExp.voidExp;
        }
        if (str.equals("default")) {
            return Special.dfault;
        }
        if (str.equals("undefined")) {
            return Special.undefined;
        }
        if (str.equals("abstract")) {
            return Special.abstractSpecial;
        }
        if (str.equals("null")) {
            return null;
        }
        lispReader.error("unknown named constant #!" + str);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.lists.SimpleVector readSimpleVector(gnu.kawa.lispexpr.LispReader r11, char r12) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = r11.read()
            if (r2 >= 0) goto Le
            java.lang.String r3 = "unexpected EOF reading uniform vector"
            r11.eofError(r3)
        Le:
            char r3 = (char) r2
            r4 = 10
            int r3 = java.lang.Character.digit(r3, r4)
            if (r3 >= 0) goto La9
            r3 = 0
            r4 = 16
            r5 = 8
            r6 = 64
            r7 = 32
            if (r1 == r5) goto L28
            if (r1 == r4) goto L28
            if (r1 == r7) goto L28
            if (r1 != r6) goto L32
        L28:
            r8 = 70
            if (r12 != r8) goto L2e
            if (r1 < r7) goto L32
        L2e:
            r9 = 40
            if (r2 == r9) goto L38
        L32:
            java.lang.String r12 = "invalid uniform vector syntax"
            r11.error(r12)
            return r3
        L38:
            r2 = -1
            r10 = 41
            java.lang.Object r2 = gnu.kawa.lispexpr.ReaderParens.readList(r11, r9, r2, r10)
            int r0 = gnu.lists.LList.listLength(r2, r0)
            if (r0 >= 0) goto L4b
            java.lang.String r12 = "invalid elements in uniform vector syntax"
            r11.error(r12)
            return r3
        L4b:
            gnu.lists.Sequence r2 = (gnu.lists.Sequence) r2
            if (r12 == r8) goto L58
            r11 = 83
            if (r12 == r11) goto L5c
            r11 = 85
            if (r12 == r11) goto L64
            goto L6c
        L58:
            if (r1 == r7) goto La3
            if (r1 == r6) goto L9d
        L5c:
            if (r1 == r5) goto L97
            if (r1 == r4) goto L91
            if (r1 == r7) goto L8b
            if (r1 == r6) goto L85
        L64:
            if (r1 == r5) goto L7f
            if (r1 == r4) goto L79
            if (r1 == r7) goto L73
            if (r1 == r6) goto L6d
        L6c:
            return r3
        L6d:
            gnu.lists.U64Vector r11 = new gnu.lists.U64Vector
            r11.<init>(r2)
            return r11
        L73:
            gnu.lists.U32Vector r11 = new gnu.lists.U32Vector
            r11.<init>(r2)
            return r11
        L79:
            gnu.lists.U16Vector r11 = new gnu.lists.U16Vector
            r11.<init>(r2)
            return r11
        L7f:
            gnu.lists.U8Vector r11 = new gnu.lists.U8Vector
            r11.<init>(r2)
            return r11
        L85:
            gnu.lists.S64Vector r11 = new gnu.lists.S64Vector
            r11.<init>(r2)
            return r11
        L8b:
            gnu.lists.S32Vector r11 = new gnu.lists.S32Vector
            r11.<init>(r2)
            return r11
        L91:
            gnu.lists.S16Vector r11 = new gnu.lists.S16Vector
            r11.<init>(r2)
            return r11
        L97:
            gnu.lists.S8Vector r11 = new gnu.lists.S8Vector
            r11.<init>(r2)
            return r11
        L9d:
            gnu.lists.F64Vector r11 = new gnu.lists.F64Vector
            r11.<init>(r2)
            return r11
        La3:
            gnu.lists.F32Vector r11 = new gnu.lists.F32Vector
            r11.<init>(r2)
            return r11
        La9:
            int r1 = r1 * 10
            int r1 = r1 + r3
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.lispexpr.LispReader.readSimpleVector(gnu.kawa.lispexpr.LispReader, char):gnu.lists.SimpleVector");
    }
}
