package gnu.xquery.lang;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.onesignal.OSInAppMessageContentKt;
import gnu.bytecode.ClassType;
import gnu.bytecode.Type;
import gnu.expr.ApplyExp;
import gnu.expr.BeginExp;
import gnu.expr.Compilation;
import gnu.expr.Declaration;
import gnu.expr.ErrorExp;
import gnu.expr.Expression;
import gnu.expr.IfExp;
import gnu.expr.LambdaExp;
import gnu.expr.LetExp;
import gnu.expr.PrimProcedure;
import gnu.expr.QuoteExp;
import gnu.expr.ReferenceExp;
import gnu.expr.ScopeExp;
import gnu.kawa.functions.Convert;
import gnu.kawa.lispexpr.LangPrimType;
import gnu.kawa.reflect.InstanceOf;
import gnu.kawa.reflect.SingletonType;
import gnu.kawa.xml.DescendantOrSelfAxis;
import gnu.kawa.xml.ElementType;
import gnu.kawa.xml.MakeAttribute;
import gnu.kawa.xml.MakeElement;
import gnu.kawa.xml.MakeWithBaseUri;
import gnu.kawa.xml.NodeType;
import gnu.kawa.xml.ParentAxis;
import gnu.kawa.xml.ProcessingInstructionType;
import gnu.kawa.xml.XDataType;
import gnu.mapping.InPort;
import gnu.mapping.Namespace;
import gnu.mapping.Symbol;
import gnu.mapping.WrappedException;
import gnu.math.IntNum;
import gnu.text.FilePath;
import gnu.text.Lexer;
import gnu.text.Path;
import gnu.text.SourceError;
import gnu.text.SourceMessages;
import gnu.text.SyntaxException;
import gnu.text.URIPath;
import gnu.xml.NamespaceBinding;
import gnu.xml.TextUtils;
import gnu.xml.XName;
import gnu.xquery.util.CastableAs;
import gnu.xquery.util.NamedCollator;
import gnu.xquery.util.QNameUtils;
import gnu.xquery.util.RelativeStep;
import gnu.xquery.util.ValuesFilter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Stack;
import java.util.Vector;
import kotlin.text.Typography;

/* loaded from: classes.dex */
public class XQParser extends Lexer {
    static final int ARROW_TOKEN = 82;
    static final int ATTRIBUTE_TOKEN = 252;
    static final int AXIS_ANCESTOR = 0;
    static final int AXIS_ANCESTOR_OR_SELF = 1;
    static final int AXIS_ATTRIBUTE = 2;
    static final int AXIS_CHILD = 3;
    static final int AXIS_DESCENDANT = 4;
    static final int AXIS_DESCENDANT_OR_SELF = 5;
    static final int AXIS_FOLLOWING = 6;
    static final int AXIS_FOLLOWING_SIBLING = 7;
    static final int AXIS_NAMESPACE = 8;
    static final int AXIS_PARENT = 9;
    static final int AXIS_PRECEDING = 10;
    static final int AXIS_PRECEDING_SIBLING = 11;
    static final int AXIS_SELF = 12;
    static final int CASE_DOLLAR_TOKEN = 247;
    static final int COLON_COLON_TOKEN = 88;
    static final int COLON_EQUAL_TOKEN = 76;
    static final int COMMENT_TOKEN = 254;
    static final int COUNT_OP_AXIS = 13;
    static final char DECIMAL_TOKEN = '1';
    static final int DECLARE_BASE_URI_TOKEN = 66;
    static final int DECLARE_BOUNDARY_SPACE_TOKEN = 83;
    static final int DECLARE_CONSTRUCTION_TOKEN = 75;
    static final int DECLARE_COPY_NAMESPACES_TOKEN = 76;
    static final int DECLARE_FUNCTION_TOKEN = 80;
    static final int DECLARE_NAMESPACE_TOKEN = 78;
    static final int DECLARE_OPTION_TOKEN = 111;
    static final int DECLARE_ORDERING_TOKEN = 85;
    static final int DECLARE_VARIABLE_TOKEN = 86;
    static final int DEFAULT_COLLATION_TOKEN = 71;
    static final int DEFAULT_ELEMENT_TOKEN = 69;
    static final int DEFAULT_FUNCTION_TOKEN = 79;
    static final int DEFAULT_ORDER_TOKEN = 72;
    static final int DEFINE_QNAME_TOKEN = 87;
    static final int DOCUMENT_TOKEN = 256;
    static final int DOTDOT_TOKEN = 51;
    static final char DOUBLE_TOKEN = '2';
    static final int ELEMENT_TOKEN = 251;
    static final int EOF_TOKEN = -1;
    static final int EOL_TOKEN = 10;
    static final int EVERY_DOLLAR_TOKEN = 246;
    static final int FNAME_TOKEN = 70;
    static final int FOR_DOLLAR_TOKEN = 243;
    static final int IF_LPAREN_TOKEN = 241;
    static final int IMPORT_MODULE_TOKEN = 73;
    static final int IMPORT_SCHEMA_TOKEN = 84;
    static final char INTEGER_TOKEN = '0';
    static final int LET_DOLLAR_TOKEN = 244;
    static final int MODULE_NAMESPACE_TOKEN = 77;
    static final int NCNAME_COLON_TOKEN = 67;
    static final int NCNAME_TOKEN = 65;
    static final int OP_ADD = 413;
    static final int OP_AND = 401;
    static final int OP_ATTRIBUTE = 236;
    static final int OP_AXIS_FIRST = 100;
    static final int OP_BASE = 400;
    static final int OP_CASTABLE_AS = 424;
    static final int OP_CAST_AS = 425;
    static final int OP_COMMENT = 232;
    static final int OP_DIV = 416;
    static final int OP_DOCUMENT = 234;
    static final int OP_ELEMENT = 235;
    static final int OP_EMPTY_SEQUENCE = 238;
    static final int OP_EQ = 426;
    static final int OP_EQU = 402;
    static final int OP_EXCEPT = 421;
    static final int OP_GE = 431;
    static final int OP_GEQ = 407;
    static final int OP_GRT = 405;
    static final int OP_GRTGRT = 410;
    static final int OP_GT = 430;
    static final int OP_IDIV = 417;
    static final int OP_INSTANCEOF = 422;
    static final int OP_INTERSECT = 420;
    static final int OP_IS = 408;
    static final int OP_ISNOT = 409;
    static final int OP_ITEM = 237;
    static final int OP_LE = 429;
    static final int OP_LEQ = 406;
    static final int OP_LSS = 404;
    static final int OP_LSSLSS = 411;
    static final int OP_LT = 428;
    static final int OP_MOD = 418;
    static final int OP_MUL = 415;
    static final int OP_NE = 427;
    static final int OP_NEQ = 403;
    static final int OP_NODE = 230;
    static final int OP_OR = 400;
    static final int OP_PI = 233;
    static final int OP_RANGE_TO = 412;
    static final int OP_SCHEMA_ATTRIBUTE = 239;
    static final int OP_SCHEMA_ELEMENT = 240;
    static final int OP_SUB = 414;
    static final int OP_TEXT = 231;
    static final int OP_TREAT_AS = 423;
    static final int OP_UNION = 419;
    static final int OP_WHERE = 196;
    static final int ORDERED_LBRACE_TOKEN = 249;
    static final int PI_TOKEN = 255;
    static final int PRAGMA_START_TOKEN = 197;
    static final int QNAME_TOKEN = 81;
    static final int SLASHSLASH_TOKEN = 68;
    static final int SOME_DOLLAR_TOKEN = 245;
    static final int STRING_TOKEN = 34;
    static final int TEXT_TOKEN = 253;
    static final int TYPESWITCH_LPAREN_TOKEN = 242;
    static final int UNORDERED_LBRACE_TOKEN = 250;
    static final int VALIDATE_LBRACE_TOKEN = 248;
    static final int XQUERY_VERSION_TOKEN = 89;
    public static boolean warnHidePreviousDeclaration = false;
    public static boolean warnOldVersion = true;
    Path baseURI;
    boolean baseURIDeclarationSeen;
    boolean boundarySpaceDeclarationSeen;
    boolean boundarySpacePreserve;
    int commentCount;
    Compilation comp;
    boolean constructionModeDeclarationSeen;
    boolean constructionModeStrip;
    NamespaceBinding constructorNamespaces;
    boolean copyNamespacesDeclarationSeen;
    int copyNamespacesMode;
    int curColumn;
    int curLine;
    int curToken;
    Object curValue;
    NamedCollator defaultCollator;
    String defaultElementNamespace;
    char defaultEmptyOrder;
    boolean emptyOrderDeclarationSeen;
    int enclosedExpressionsSeen;
    String errorIfComment;
    Declaration[] flworDecls;
    int flworDeclsCount;
    int flworDeclsFirst;
    public Namespace[] functionNamespacePath;
    XQuery interpreter;
    String libraryModuleNamespace;
    boolean orderingModeSeen;
    boolean orderingModeUnordered;
    int parseContext;
    int parseCount;
    NamespaceBinding prologNamespaces;
    private int saveToken;
    private Object saveValue;
    boolean seenDeclaration;
    int seenLast;
    int seenPosition;
    private boolean warnedOldStyleKindTest;
    static final Symbol DOT_VARNAME = Symbol.makeUninterned("$dot$");
    static final Symbol POSITION_VARNAME = Symbol.makeUninterned("$position$");
    static final Symbol LAST_VARNAME = Symbol.makeUninterned("$last$");
    public static final InstanceOf instanceOf = new InstanceOf(XQuery.getInstance(), "instance");
    public static final CastableAs castableAs = CastableAs.castableAs;
    public static final Convert treatAs = Convert.as;
    static PrimProcedure proc_OccurrenceType_getInstance = new PrimProcedure(ClassType.make("gnu.kawa.reflect.OccurrenceType").getDeclaredMethod("getInstance", 3));
    public static QuoteExp makeChildAxisStep = QuoteExp.getInstance(new PrimProcedure("gnu.kawa.xml.ChildAxis", "make", 1));
    public static QuoteExp makeDescendantAxisStep = QuoteExp.getInstance(new PrimProcedure("gnu.kawa.xml.DescendantAxis", "make", 1));
    public static Expression makeText = makeFunctionExp("gnu.kawa.xml.MakeText", "makeText");
    static final Expression makeCDATA = makeFunctionExp("gnu.kawa.xml.MakeCDATA", "makeCDATA");
    static NamespaceBinding builtinNamespaces = new NamespaceBinding(ImagesContract.LOCAL, XQuery.LOCAL_NAMESPACE, new NamespaceBinding("qexo", XQuery.QEXO_FUNCTION_NAMESPACE, new NamespaceBinding("kawa", XQuery.KAWA_FUNCTION_NAMESPACE, new NamespaceBinding(OSInAppMessageContentKt.HTML, "http://www.w3.org/1999/xhtml", new NamespaceBinding("fn", XQuery.XQUERY_FUNCTION_NAMESPACE, new NamespaceBinding("xsi", XQuery.SCHEMA_INSTANCE_NAMESPACE, new NamespaceBinding("xs", XQuery.SCHEMA_NAMESPACE, new NamespaceBinding("xml", NamespaceBinding.XML_NAMESPACE, NamespaceBinding.predefinedXML))))))));
    public static final QuoteExp getExternalFunction = QuoteExp.getInstance(new PrimProcedure("gnu.xquery.lang.XQuery", "getExternal", 2));
    public static final String[] axisNames = {"ancestor", "ancestor-or-self", "attribute", "child", "descendant", "descendant-or-self", "following", "following-sibling", "namespace", "parent", "preceding", "preceding-sibling", "self"};

    private static final int priority(int i) {
        switch (i) {
            case 400:
                return 1;
            case 401:
                return 2;
            case 402:
            case 403:
            case 404:
            case 405:
            case 406:
            case 407:
            case 408:
            case 409:
            case 410:
            case 411:
            case OP_EQ /* 426 */:
            case OP_NE /* 427 */:
            case OP_LT /* 428 */:
            case OP_LE /* 429 */:
            case OP_GT /* 430 */:
            case OP_GE /* 431 */:
                return 3;
            case 412:
                return 4;
            case 413:
            case 414:
                return 5;
            case 415:
            case 416:
            case 417:
            case 418:
                return 6;
            case 419:
                return 7;
            case 420:
            case 421:
                return 8;
            case 422:
                return 9;
            case 423:
                return 10;
            case 424:
                return 11;
            case 425:
                return 12;
            default:
                return 0;
        }
    }

    public void handleOption(Symbol symbol, String str) {
    }

    public void setStaticBaseUri(String str) {
        try {
            this.baseURI = fixupStaticBaseUri(URIPath.valueOf(str));
        } catch (Throwable th) {
            th = th;
            if (th instanceof WrappedException) {
                th = ((WrappedException) th).getCause();
            }
            error('e', "invalid URI: " + th.getMessage());
        }
    }

    static Path fixupStaticBaseUri(Path path) {
        Path absolute = path.getAbsolute();
        return absolute instanceof FilePath ? URIPath.valueOf(absolute.toURI()) : absolute;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[PHI: r0
      0x0043: PHI (r0v4 gnu.text.Path) = (r0v3 gnu.text.Path), (r0v3 gnu.text.Path), (r0v6 gnu.text.Path), (r0v6 gnu.text.Path) binds: [B:10:0x0024, B:12:0x002a, B:14:0x0032, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getStaticBaseUri() {
        /*
            r4 = this;
            gnu.text.Path r0 = r4.baseURI
            if (r0 != 0) goto L50
            gnu.mapping.Environment r1 = gnu.mapping.Environment.getCurrent()
            java.lang.String r2 = ""
            java.lang.String r3 = "base-uri"
            gnu.mapping.Symbol r2 = gnu.mapping.Symbol.make(r2, r3)
            r3 = 0
            java.lang.Object r1 = r1.get(r2, r3, r3)
            if (r1 == 0) goto L24
            boolean r2 = r1 instanceof gnu.text.Path
            if (r2 == 0) goto L1c
            goto L24
        L1c:
            java.lang.String r0 = r1.toString()
            gnu.text.URIPath r0 = gnu.text.URIPath.valueOf(r0)
        L24:
            if (r0 != 0) goto L43
            gnu.text.LineBufferedReader r1 = r4.getPort()
            if (r1 == 0) goto L43
            gnu.text.Path r0 = r1.getPath()
            boolean r2 = r0 instanceof gnu.text.FilePath
            if (r2 == 0) goto L43
            boolean r2 = r0.exists()
            if (r2 == 0) goto L44
            boolean r2 = r1 instanceof gnu.mapping.TtyInPort
            if (r2 != 0) goto L44
            boolean r1 = r1 instanceof gnu.mapping.CharArrayInPort
            if (r1 == 0) goto L43
            goto L44
        L43:
            r3 = r0
        L44:
            if (r3 != 0) goto L4a
            gnu.text.Path r3 = gnu.text.Path.currentPath()
        L4a:
            gnu.text.Path r0 = fixupStaticBaseUri(r3)
            r4.baseURI = r0
        L50:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.getStaticBaseUri():java.lang.String");
    }

    public String resolveAgainstBaseUri(String str) {
        return Path.uriSchemeSpecified(str) ? str : Path.valueOf(getStaticBaseUri()).resolve(str).toString();
    }

    final int skipSpace() throws SyntaxException, IOException {
        return skipSpace(true);
    }

    final int skipSpace(boolean z) throws SyntaxException, IOException {
        int i;
        while (true) {
            i = read();
            if (i != 40) {
                if (i != 123) {
                    if (!z) {
                        if (i != 32 && i != 9) {
                            break;
                        }
                    } else if (i < 0 || !Character.isWhitespace((char) i)) {
                        break;
                    }
                } else {
                    int i2 = read();
                    if (i2 != 45) {
                        unread(i2);
                        return 123;
                    }
                    int i3 = read();
                    if (i3 != 45) {
                        unread(i3);
                        unread(45);
                        return 123;
                    }
                    skipOldComment();
                }
            } else {
                if (!checkNext(':')) {
                    return 40;
                }
                skipComment();
            }
        }
        return i;
    }

    final void skipToSemicolon() throws IOException {
        int i;
        do {
            i = read();
            if (i < 0) {
                return;
            }
        } while (i != 59);
    }

    final void skipOldComment() throws SyntaxException, IOException {
        int lineNumber = getLineNumber() + 1;
        int columnNumber = getColumnNumber() - 2;
        warnOldVersion("use (: :) instead of old-style comment {-- --}");
        while (true) {
            int i = 0;
            while (true) {
                int i2 = read();
                if (i2 == 45) {
                    i++;
                } else {
                    if (i2 == 125 && i >= 2) {
                        return;
                    }
                    if (i2 < 0) {
                        this.curLine = lineNumber;
                        this.curColumn = columnNumber;
                        eofError("non-terminated comment starting here");
                    }
                }
            }
        }
    }

    final void skipComment() throws SyntaxException, IOException {
        this.commentCount++;
        int lineNumber = getLineNumber() + 1;
        int columnNumber = getColumnNumber() - 1;
        String str = this.errorIfComment;
        if (str != null) {
            this.curLine = lineNumber;
            this.curColumn = columnNumber;
            error('e', str);
        }
        char cPushNesting = pushNesting(':');
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = read();
            if (i3 == 58) {
                if (i == 40) {
                    i2++;
                    i = 0;
                }
            } else if (i3 == 41 && i == 58) {
                if (i2 == 0) {
                    popNesting(cPushNesting);
                    return;
                }
                i2--;
            } else if (i3 < 0) {
                this.curLine = lineNumber;
                this.curColumn = columnNumber;
                eofError("non-terminated comment starting here");
            }
            i = i3;
        }
    }

    final int peekNonSpace(String str) throws SyntaxException, IOException {
        int iSkipSpace = skipSpace();
        if (iSkipSpace < 0) {
            eofError(str);
        }
        unread(iSkipSpace);
        return iSkipSpace;
    }

    @Override // gnu.text.Lexer
    public void mark() throws IOException {
        super.mark();
        this.saveToken = this.curToken;
        this.saveValue = this.curValue;
    }

    @Override // gnu.text.Lexer, java.io.Reader
    public void reset() throws IOException {
        this.curToken = this.saveToken;
        this.curValue = this.saveValue;
        super.reset();
    }

    private int setToken(int i, int i2) {
        this.curToken = i;
        this.curLine = this.port.getLineNumber() + 1;
        this.curColumn = (this.port.getColumnNumber() + 1) - i2;
        return i;
    }

    void checkSeparator(char c) {
        if (XName.isNameStart(c)) {
            error('e', "missing separator", "XPST0003");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0168, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int getRawToken() throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.getRawToken():int");
    }

    public void getDelimited(String str) throws SyntaxException, IOException {
        if (readDelimited(str)) {
            return;
        }
        eofError("unexpected end-of-file looking for '" + str + '\'');
    }

    public void appendNamedEntity(String str) {
        int i;
        String strIntern = str.intern();
        if (strIntern == "lt") {
            i = 60;
        } else if (strIntern == "gt") {
            i = 62;
        } else if (strIntern == "amp") {
            i = 38;
        } else if (strIntern == "quot") {
            i = 34;
        } else if (strIntern == "apos") {
            i = 39;
        } else {
            error("unknown enity reference: '" + strIntern + "'");
            i = 63;
        }
        tokenBufferAppend(i);
    }

    boolean match(String str, String str2, boolean z) throws SyntaxException, IOException {
        if (!match(str)) {
            return false;
        }
        mark();
        getRawToken();
        if (match(str2)) {
            reset();
            getRawToken();
            return true;
        }
        reset();
        if (!z) {
            return false;
        }
        error('e', "'" + str + "' must be followed by '" + str2 + "'", "XPST0003");
        return true;
    }

    int peekOperator() throws SyntaxException, IOException {
        while (true) {
            int i = this.curToken;
            if (i == 10) {
                if (this.nesting == 0) {
                    return 10;
                }
                getRawToken();
            } else {
                if (i == 65) {
                    switch (this.tokenBufferLength) {
                        case 2:
                            char c = this.tokenBuffer[0];
                            char c2 = this.tokenBuffer[1];
                            if (c != 'o' || c2 != 'r') {
                                if (c != 't' || c2 != 'o') {
                                    if (c != 'i' || c2 != 's') {
                                        if (c != 'e' || c2 != 'q') {
                                            if (c != 'n' || c2 != 'e') {
                                                if (c != 'g') {
                                                    if (c == 'l') {
                                                        if (c2 != 'e') {
                                                            if (c2 == 't') {
                                                                this.curToken = OP_LT;
                                                                break;
                                                            }
                                                        } else {
                                                            this.curToken = OP_LE;
                                                            break;
                                                        }
                                                    }
                                                } else if (c2 != 'e') {
                                                    if (c2 == 't') {
                                                        this.curToken = OP_GT;
                                                        break;
                                                    }
                                                } else {
                                                    this.curToken = OP_GE;
                                                    break;
                                                }
                                            } else {
                                                this.curToken = OP_NE;
                                                break;
                                            }
                                        } else {
                                            this.curToken = OP_EQ;
                                            break;
                                        }
                                    } else {
                                        this.curToken = 408;
                                        break;
                                    }
                                } else {
                                    this.curToken = 412;
                                    break;
                                }
                            } else {
                                this.curToken = 400;
                                break;
                            }
                            break;
                        case 3:
                            char c3 = this.tokenBuffer[0];
                            char c4 = this.tokenBuffer[1];
                            char c5 = this.tokenBuffer[2];
                            if (c3 != 'a') {
                                if (c3 != 'm') {
                                    if (c3 == 'd' && c4 == 'i' && c5 == 'v') {
                                        this.curToken = 416;
                                        break;
                                    }
                                } else {
                                    if (c4 == 'u' && c5 == 'l') {
                                        this.curToken = 415;
                                    }
                                    if (c4 == 'o' && c5 == 'd') {
                                        this.curToken = 418;
                                        break;
                                    }
                                }
                            } else if (c4 == 'n' && c5 == 'd') {
                                this.curToken = 401;
                                break;
                            }
                            break;
                        case 4:
                            if (match("idiv")) {
                                this.curToken = 417;
                                break;
                            } else if (match("cast", "as", true)) {
                                this.curToken = 425;
                                break;
                            }
                            break;
                        case 5:
                            if (match("where")) {
                                this.curToken = 196;
                                break;
                            } else if (match("isnot")) {
                                this.curToken = 409;
                                break;
                            } else if (match("union")) {
                                this.curToken = 419;
                                break;
                            } else if (match("treat", "as", true)) {
                                this.curToken = 423;
                                break;
                            }
                            break;
                        case 6:
                            if (match("except")) {
                                this.curToken = 421;
                                break;
                            }
                            break;
                        case 8:
                            if (match("instance", "of", true)) {
                                this.curToken = 422;
                                break;
                            } else if (match("castable", "as", true)) {
                                this.curToken = 424;
                                break;
                            }
                            break;
                        case 9:
                            if (match("intersect")) {
                                this.curToken = 420;
                                break;
                            }
                            break;
                        case 10:
                            if (match("instanceof")) {
                                warnOldVersion("use 'instanceof of' (two words) instead of 'instanceof'");
                                this.curToken = 422;
                                break;
                            }
                            break;
                    }
                }
                return this.curToken;
            }
        }
    }

    private boolean lookingAt(String str, String str2) throws SyntaxException, IOException {
        if (!str.equals(this.curValue)) {
            return false;
        }
        int length = str2.length();
        int i = 0;
        while (true) {
            int i2 = read();
            if (i != length) {
                if (i2 < 0) {
                    break;
                }
                int i3 = i + 1;
                if (i2 != str2.charAt(i)) {
                    i = i3;
                    break;
                }
                i = i3;
            } else {
                if (i2 < 0) {
                    return true;
                }
                if (!XName.isNamePart((char) i2)) {
                    unread();
                    return true;
                }
                i++;
            }
        }
        this.port.skip(-i);
        return false;
    }

    int getAxis() {
        String strIntern = new String(this.tokenBuffer, 0, this.tokenBufferLength).intern();
        int i = 13;
        do {
            i--;
            if (i < 0) {
                break;
            }
        } while (axisNames[i] != strIntern);
        if (i < 0 || i == 8) {
            error('e', "unknown axis name '" + strIntern + '\'', "XPST0003");
            i = 3;
        }
        return (char) (i + 100);
    }

    int peekOperand() throws SyntaxException, IOException {
        int i;
        while (true) {
            i = this.curToken;
            if (i != 10) {
                break;
            }
            getRawToken();
        }
        if (i == 65 || i == 81) {
            int iSkipSpace = skipSpace(this.nesting != 0);
            switch (this.tokenBuffer[0]) {
                case 'a':
                    if (match("attribute")) {
                        if (iSkipSpace == 40) {
                            this.curToken = OP_ATTRIBUTE;
                            return OP_ATTRIBUTE;
                        }
                        if (iSkipSpace == 123 || XName.isNameStart((char) iSkipSpace)) {
                            unread();
                            this.curToken = 252;
                            return 252;
                        }
                    }
                    break;
                case 'c':
                    if (match("comment")) {
                        if (iSkipSpace == 40) {
                            this.curToken = OP_COMMENT;
                            return OP_COMMENT;
                        }
                        if (iSkipSpace == 123) {
                            unread();
                            this.curToken = 254;
                            return 254;
                        }
                    }
                    break;
                case 'd':
                    if (iSkipSpace == 123 && match("document")) {
                        unread();
                        this.curToken = 256;
                        return 256;
                    }
                    if (iSkipSpace == 40 && match("document-node")) {
                        this.curToken = OP_DOCUMENT;
                        return OP_DOCUMENT;
                    }
                    break;
                case 'e':
                    if (match("element")) {
                        if (iSkipSpace == 40) {
                            this.curToken = OP_ELEMENT;
                            return OP_ELEMENT;
                        }
                        if (iSkipSpace == 123 || XName.isNameStart((char) iSkipSpace)) {
                            unread();
                            this.curToken = 251;
                            return 251;
                        }
                    } else {
                        if (iSkipSpace == 40 && match("empty-sequence")) {
                            this.curToken = OP_EMPTY_SEQUENCE;
                            return OP_EMPTY_SEQUENCE;
                        }
                        if (iSkipSpace == 36 && match("every")) {
                            this.curToken = EVERY_DOLLAR_TOKEN;
                            return EVERY_DOLLAR_TOKEN;
                        }
                    }
                    break;
                case 'f':
                    if (iSkipSpace == 36 && match("for")) {
                        this.curToken = FOR_DOLLAR_TOKEN;
                        return FOR_DOLLAR_TOKEN;
                    }
                    break;
                case 'i':
                    if (iSkipSpace == 40 && match("if")) {
                        this.curToken = 241;
                        return 241;
                    }
                    if (iSkipSpace == 40 && match("item")) {
                        this.curToken = OP_ITEM;
                        return OP_ITEM;
                    }
                    break;
                case 'l':
                    if (iSkipSpace == 36 && match("let")) {
                        this.curToken = LET_DOLLAR_TOKEN;
                        return LET_DOLLAR_TOKEN;
                    }
                    break;
                case 'n':
                    if (iSkipSpace == 40 && match("node")) {
                        this.curToken = OP_NODE;
                        return OP_NODE;
                    }
                    break;
                case 'o':
                    if (iSkipSpace == 123 && match("ordered")) {
                        this.curToken = ORDERED_LBRACE_TOKEN;
                        return ORDERED_LBRACE_TOKEN;
                    }
                    break;
                case 'p':
                    if (match("processing-instruction")) {
                        if (iSkipSpace == 40) {
                            this.curToken = OP_PI;
                            return OP_PI;
                        }
                        if (iSkipSpace == 123 || XName.isNameStart((char) iSkipSpace)) {
                            unread();
                            this.curToken = 255;
                            return 255;
                        }
                    }
                    break;
                case 's':
                    if (iSkipSpace == 36 && match("some")) {
                        this.curToken = SOME_DOLLAR_TOKEN;
                        return SOME_DOLLAR_TOKEN;
                    }
                    if (iSkipSpace == 40 && match("schema-attribute")) {
                        this.curToken = OP_SCHEMA_ATTRIBUTE;
                        return OP_SCHEMA_ATTRIBUTE;
                    }
                    if (iSkipSpace == 40 && match("schema-element")) {
                        this.curToken = OP_SCHEMA_ELEMENT;
                        return OP_SCHEMA_ELEMENT;
                    }
                    break;
                case 't':
                    if (match(PropertyTypeConstants.PROPERTY_TYPE_TEXT)) {
                        if (iSkipSpace == 40) {
                            this.curToken = OP_TEXT;
                            return OP_TEXT;
                        }
                        if (iSkipSpace == 123) {
                            unread();
                            this.curToken = 253;
                            return 253;
                        }
                    }
                    if (iSkipSpace == 40 && match("typeswitch")) {
                        this.curToken = 242;
                        return 242;
                    }
                    break;
                case 'u':
                    if (iSkipSpace == 123 && match("unordered")) {
                        this.curToken = 250;
                        return 250;
                    }
                    break;
                case 'v':
                    if (iSkipSpace == 123 && match("validate")) {
                        this.curToken = VALIDATE_LBRACE_TOKEN;
                        return VALIDATE_LBRACE_TOKEN;
                    }
                    break;
            }
            if (iSkipSpace == 40 && peek() != 58) {
                this.curToken = 70;
                return 70;
            }
            if (iSkipSpace == 58 && peek() == 58) {
                int axis = getAxis();
                this.curToken = axis;
                return axis;
            }
            this.curValue = new String(this.tokenBuffer, 0, this.tokenBufferLength);
            if (iSkipSpace != 115) {
                if (iSkipSpace != 118) {
                    if (iSkipSpace != 120) {
                        switch (iSkipSpace) {
                            case 98:
                                if (lookingAt("declare", "ase-uri")) {
                                    this.curToken = 66;
                                    return 66;
                                }
                                if (lookingAt("declare", "oundary-space")) {
                                    this.curToken = 83;
                                    return 83;
                                }
                                break;
                            case 99:
                                if (lookingAt("declare", "onstruction")) {
                                    this.curToken = 75;
                                    return 75;
                                }
                                if (lookingAt("declare", "opy-namespaces")) {
                                    this.curToken = 76;
                                    return 76;
                                }
                                break;
                            case 100:
                                if (lookingAt("declare", "efault")) {
                                    getRawToken();
                                    if (match("function")) {
                                        this.curToken = 79;
                                        return 79;
                                    }
                                    if (match("element")) {
                                        this.curToken = 69;
                                        return 69;
                                    }
                                    if (match("collation")) {
                                        this.curToken = 71;
                                        return 71;
                                    }
                                    if (match("order")) {
                                        this.curToken = 72;
                                        return 72;
                                    }
                                    error("unrecognized/unimplemented 'declare default'");
                                    skipToSemicolon();
                                    return peekOperand();
                                }
                            case 101:
                                if (lookingAt("default", "lement")) {
                                    warnOldVersion("replace 'default element' by 'declare default element namespace'");
                                    this.curToken = 69;
                                    return 69;
                                }
                                break;
                            case 102:
                                if (lookingAt("declare", "unction")) {
                                    this.curToken = 80;
                                    return 80;
                                }
                                if (lookingAt("define", "unction")) {
                                    warnOldVersion("replace 'define function' by 'declare function'");
                                    this.curToken = 80;
                                    return 80;
                                }
                                if (lookingAt("default", "unction")) {
                                    warnOldVersion("replace 'default function' by 'declare default function namespace'");
                                    this.curToken = 79;
                                    return 79;
                                }
                                break;
                            default:
                                switch (iSkipSpace) {
                                    case 109:
                                        if (lookingAt("import", "odule")) {
                                            this.curToken = 73;
                                            return 73;
                                        }
                                        break;
                                    case 110:
                                        if (lookingAt("declare", "amespace")) {
                                            this.curToken = 78;
                                            return 78;
                                        }
                                        if (lookingAt("default", "amespace")) {
                                            warnOldVersion("replace 'default namespace' by 'declare default element namespace'");
                                            this.curToken = 69;
                                            return 69;
                                        }
                                        if (lookingAt("module", "amespace")) {
                                            this.curToken = 77;
                                            return 77;
                                        }
                                        break;
                                    case 111:
                                        if (lookingAt("declare", "rdering")) {
                                            this.curToken = 85;
                                            return 85;
                                        }
                                        if (lookingAt("declare", "ption")) {
                                            this.curToken = 111;
                                            return 111;
                                        }
                                        break;
                                }
                        }
                    } else if (lookingAt("declare", "mlspace")) {
                        warnOldVersion("replace 'define xmlspace' by 'declare boundary-space'");
                        this.curToken = 83;
                        return 83;
                    }
                } else {
                    if (lookingAt("declare", "ariable")) {
                        this.curToken = 86;
                        return 86;
                    }
                    if (lookingAt("define", "ariable")) {
                        warnOldVersion("replace 'define variable' by 'declare variable'");
                        this.curToken = 86;
                        return 86;
                    }
                    if (lookingAt("xquery", "ersion")) {
                        this.curToken = 89;
                        return 89;
                    }
                }
            } else if (lookingAt("import", "chema")) {
                this.curToken = 84;
                return 84;
            }
            if (iSkipSpace >= 0) {
                unread();
                if (XName.isNameStart((char) iSkipSpace) && this.curValue.equals("define")) {
                    getRawToken();
                    this.curToken = 87;
                }
            }
            return this.curToken;
        }
        if (i == 67) {
            int i2 = read();
            if (i2 == 58) {
                this.curToken = getAxis();
            } else {
                unread(i2);
            }
        }
        return this.curToken;
    }

    void checkAllowedNamespaceDeclaration(String str, String str2, boolean z) {
        boolean zEquals = "xml".equals(str);
        if (NamespaceBinding.XML_NAMESPACE.equals(str2)) {
            if (zEquals && z) {
                return;
            }
            error('e', "namespace uri cannot be the same as the prefined xml namespace", "XQST0070");
            return;
        }
        if (zEquals || "xmlns".equals(str)) {
            error('e', "namespace prefix cannot be 'xml' or 'xmlns'", "XQST0070");
        }
    }

    void pushNamespace(String str, String str2) {
        if (str2.length() == 0) {
            str2 = null;
        }
        this.prologNamespaces = new NamespaceBinding(str, str2, this.prologNamespaces);
    }

    public XQParser(InPort inPort, SourceMessages sourceMessages, XQuery xQuery) {
        super(inPort, sourceMessages);
        this.defaultCollator = null;
        this.defaultEmptyOrder = 'L';
        this.baseURI = null;
        this.copyNamespacesMode = 3;
        this.functionNamespacePath = XQuery.defaultFunctionNamespacePath;
        this.defaultElementNamespace = "";
        this.constructorNamespaces = NamespaceBinding.predefinedXML;
        this.interpreter = xQuery;
        this.nesting = 1;
        this.prologNamespaces = builtinNamespaces;
    }

    @Override // gnu.text.Lexer
    public void setInteractive(boolean z) {
        if (this.interactive != z) {
            int i = this.nesting;
            this.nesting = z ? i - 1 : i + 1;
        }
        this.interactive = z;
    }

    static Expression makeBinary(Expression expression, Expression expression2, Expression expression3) {
        return new ApplyExp(expression, expression2, expression3);
    }

    static Expression makeExprSequence(Expression expression, Expression expression2) {
        return makeBinary(makeFunctionExp("gnu.kawa.functions.AppendValues", "appendValues"), expression, expression2);
    }

    Expression makeBinary(int i, Expression expression, Expression expression2) throws SyntaxException, IOException {
        Expression expressionMakeFunctionExp;
        switch (i) {
            case 402:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "=");
                break;
            case 403:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "!=");
                break;
            case 404:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "<");
                break;
            case 405:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", ">");
                break;
            case 406:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "<=");
                break;
            case 407:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", ">=");
                break;
            case 408:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.NodeCompare", "$Eq", "is");
                break;
            case 409:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.NodeCompare", "$Ne", "isnot");
                break;
            case 410:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.NodeCompare", "$Gr", ">>");
                break;
            case 411:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.NodeCompare", "$Ls", "<<");
                break;
            case 412:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.IntegerRange", "integerRange");
                break;
            case 413:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "add", "+");
                break;
            case 414:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "sub", "-");
                break;
            case 415:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "mul", "*");
                break;
            case 416:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "div", "div");
                break;
            case 417:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "idiv", "idiv");
                break;
            case 418:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.ArithOp", "mod", "mod");
                break;
            case 419:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.UnionNodes", "unionNodes");
                break;
            case 420:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.IntersectNodes", "intersectNodes");
                break;
            case 421:
                expressionMakeFunctionExp = makeFunctionExp("gnu.kawa.xml.IntersectNodes", "exceptNodes");
                break;
            case 422:
            case 423:
            case 424:
            case 425:
            default:
                return syntaxError("unimplemented binary op: " + i);
            case OP_EQ /* 426 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valEq", "eq");
                break;
            case OP_NE /* 427 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valNe", "ne");
                break;
            case OP_LT /* 428 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valLt", "lt");
                break;
            case OP_LE /* 429 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valLe", "le");
                break;
            case OP_GT /* 430 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valGt", "gt");
                break;
            case OP_GE /* 431 */:
                expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.util.Compare", "valGe", "ge");
                break;
        }
        return makeBinary(expressionMakeFunctionExp, expression, expression2);
    }

    private void parseSimpleKindType() throws SyntaxException, IOException {
        getRawToken();
        if (this.curToken == 41) {
            getRawToken();
        } else {
            error("expected ')'");
        }
    }

    public Expression parseNamedNodeType(boolean z) throws SyntaxException, IOException {
        Expression nameTest;
        getRawToken();
        int i = this.curToken;
        Expression dataType = null;
        if (i == 41) {
            nameTest = QuoteExp.getInstance(ElementType.MATCH_ANY_QNAME);
            getRawToken();
        } else {
            if (i == 81 || i == 65) {
                nameTest = parseNameTest(z);
            } else {
                if (i != 415) {
                    syntaxError("expected QName or *");
                }
                nameTest = QuoteExp.getInstance(ElementType.MATCH_ANY_QNAME);
            }
            getRawToken();
            if (this.curToken == 44) {
                getRawToken();
                int i2 = this.curToken;
                if (i2 == 81 || i2 == 65) {
                    dataType = parseDataType();
                } else {
                    syntaxError("expected QName");
                }
            }
            if (this.curToken == 41) {
                getRawToken();
            } else {
                error("expected ')' after element");
            }
        }
        return makeNamedNodeType(z, nameTest, dataType);
    }

    static Expression makeNamedNodeType(boolean z, Expression expression, Expression expression2) {
        ApplyExp applyExp = new ApplyExp(ClassType.make(z ? "gnu.kawa.xml.AttributeType" : "gnu.kawa.xml.ElementType").getDeclaredMethod("make", 1), expression);
        applyExp.setFlag(4);
        return expression2 == null ? applyExp : new BeginExp(expression2, applyExp);
    }

    private void warnOldStyleKindTest() {
        if (this.warnedOldStyleKindTest) {
            return;
        }
        error('w', "old-style KindTest - first one here");
        this.warnedOldStyleKindTest = true;
    }

    public Expression parseOptionalTypeDeclaration() throws SyntaxException, IOException {
        if (!match("as")) {
            return null;
        }
        getRawToken();
        return parseDataType();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression parseDataType() throws gnu.text.SyntaxException, java.io.IOException {
        /*
            r8 = this;
            gnu.expr.Expression r0 = r8.parseItemType()
            r1 = -1
            r2 = 415(0x19f, float:5.82E-43)
            r3 = 413(0x19d, float:5.79E-43)
            r4 = 63
            r5 = 0
            r6 = 1
            if (r0 != 0) goto L3a
            int r0 = r8.curToken
            r1 = 238(0xee, float:3.34E-43)
            if (r0 == r1) goto L1c
            java.lang.String r0 = "bad syntax - expected DataType"
            gnu.expr.Expression r0 = r8.syntaxError(r0)
            return r0
        L1c:
            r8.parseSimpleKindType()
            int r0 = r8.curToken
            if (r0 == r4) goto L30
            if (r0 == r3) goto L30
            if (r0 != r2) goto L28
            goto L30
        L28:
            gnu.bytecode.Type r0 = gnu.kawa.reflect.OccurrenceType.emptySequenceType
            gnu.expr.QuoteExp r0 = gnu.expr.QuoteExp.getInstance(r0)
            r1 = 0
            goto L3f
        L30:
            r8.getRawToken()
            java.lang.String r0 = "occurrence-indicator meaningless after empty-sequence()"
            gnu.expr.Expression r0 = r8.syntaxError(r0)
            return r0
        L3a:
            int r7 = r8.curToken
            if (r7 != r4) goto L41
            r1 = 1
        L3f:
            r2 = 0
            goto L4a
        L41:
            if (r7 != r3) goto L45
        L43:
            r2 = 1
            goto L4a
        L45:
            if (r7 != r2) goto L48
            goto L3f
        L48:
            r1 = 1
            goto L43
        L4a:
            int r3 = r8.parseContext
            r4 = 67
            if (r3 != r4) goto L5a
            if (r1 == r6) goto L5a
            java.lang.String r0 = "type to 'cast as' or 'castable as' must be a 'SingleType'"
            gnu.expr.Expression r0 = r8.syntaxError(r0)
            return r0
        L5a:
            if (r2 == r1) goto L84
            r8.getRawToken()
            r3 = 3
            gnu.expr.Expression[] r3 = new gnu.expr.Expression[r3]
            r3[r5] = r0
            gnu.math.IntNum r0 = gnu.math.IntNum.make(r2)
            gnu.expr.QuoteExp r0 = gnu.expr.QuoteExp.getInstance(r0)
            r3[r6] = r0
            r0 = 2
            gnu.math.IntNum r1 = gnu.math.IntNum.make(r1)
            gnu.expr.QuoteExp r1 = gnu.expr.QuoteExp.getInstance(r1)
            r3[r0] = r1
            gnu.expr.ApplyExp r0 = new gnu.expr.ApplyExp
            gnu.expr.PrimProcedure r1 = gnu.xquery.lang.XQParser.proc_OccurrenceType_getInstance
            r0.<init>(r1, r3)
            r1 = 4
            r0.setFlag(r1)
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseDataType():gnu.expr.Expression");
    }

    public Expression parseMaybeKindTest() throws SyntaxException, IOException {
        Object processingInstructionType;
        int i = this.curToken;
        String str = null;
        switch (i) {
            case OP_NODE /* 230 */:
                parseSimpleKindType();
                processingInstructionType = NodeType.anyNodeTest;
                break;
            case OP_TEXT /* 231 */:
                parseSimpleKindType();
                processingInstructionType = NodeType.textNodeTest;
                break;
            case OP_COMMENT /* 232 */:
                parseSimpleKindType();
                processingInstructionType = NodeType.commentNodeTest;
                break;
            case OP_PI /* 233 */:
                getRawToken();
                int i2 = this.curToken;
                if (i2 == 65 || i2 == 34) {
                    str = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                    getRawToken();
                }
                if (this.curToken == 41) {
                    getRawToken();
                } else {
                    error("expected ')'");
                }
                processingInstructionType = ProcessingInstructionType.getInstance(str);
                break;
            case OP_DOCUMENT /* 234 */:
                parseSimpleKindType();
                processingInstructionType = NodeType.documentNodeTest;
                break;
            case OP_ELEMENT /* 235 */:
            case OP_ATTRIBUTE /* 236 */:
                return parseNamedNodeType(i == OP_ATTRIBUTE);
            default:
                return null;
        }
        return QuoteExp.getInstance(processingInstructionType);
    }

    public Expression parseItemType() throws SyntaxException, IOException {
        Object singletonType;
        peekOperand();
        Expression maybeKindTest = parseMaybeKindTest();
        if (maybeKindTest != null) {
            if (this.parseContext != 67) {
                return maybeKindTest;
            }
            singletonType = XDataType.anyAtomicType;
        } else {
            int i = this.curToken;
            if (i != OP_ITEM) {
                if (i != 65 && i != 81) {
                    return null;
                }
                ReferenceExp referenceExp = new ReferenceExp(new String(this.tokenBuffer, 0, this.tokenBufferLength));
                referenceExp.setFlag(16);
                maybeSetLine(referenceExp, this.curLine, this.curColumn);
                getRawToken();
                return referenceExp;
            }
            parseSimpleKindType();
            singletonType = SingletonType.getInstance();
        }
        return QuoteExp.getInstance(singletonType);
    }

    Object parseURILiteral() throws SyntaxException, IOException {
        getRawToken();
        if (this.curToken != 34) {
            return declError("expected a URILiteral");
        }
        return TextUtils.replaceWhitespace(new String(this.tokenBuffer, 0, this.tokenBufferLength), true);
    }

    Expression parseExpr() throws SyntaxException, IOException {
        return parseExprSingle();
    }

    final Expression parseExprSingle() throws SyntaxException, IOException {
        peekOperand();
        switch (this.curToken) {
            case 241:
                return parseIfExpr();
            case 242:
                return parseTypeSwitch();
            case FOR_DOLLAR_TOKEN /* 243 */:
                return parseFLWRExpression(true);
            case LET_DOLLAR_TOKEN /* 244 */:
                return parseFLWRExpression(false);
            case SOME_DOLLAR_TOKEN /* 245 */:
                return parseQuantifiedExpr(false);
            case EVERY_DOLLAR_TOKEN /* 246 */:
                return parseQuantifiedExpr(true);
            default:
                return parseBinaryExpr(priority(400));
        }
    }

    Expression parseBinaryExpr(int i) throws SyntaxException, IOException {
        int iPriority;
        Expression ifExp;
        Expression expressionMakeFunctionExp;
        Expression unaryExpr = parseUnaryExpr();
        while (true) {
            int iPeekOperator = peekOperator();
            if (iPeekOperator == 10 || ((iPeekOperator == 404 && peek() == 47) || (iPriority = priority(iPeekOperator)) < i)) {
                return unaryExpr;
            }
            char cPushNesting = pushNesting('%');
            getRawToken();
            popNesting(cPushNesting);
            if (iPeekOperator >= 422 && iPeekOperator <= 425) {
                if (iPeekOperator == 425 || iPeekOperator == 424) {
                    this.parseContext = 67;
                }
                Expression dataType = parseDataType();
                this.parseContext = 0;
                Expression[] expressionArr = new Expression[2];
                switch (iPeekOperator) {
                    case 422:
                        expressionArr[0] = unaryExpr;
                        expressionArr[1] = dataType;
                        expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.lang.XQParser", "instanceOf");
                        break;
                    case 423:
                        expressionArr[0] = dataType;
                        expressionArr[1] = unaryExpr;
                        expressionMakeFunctionExp = makeFunctionExp("gnu.xquery.lang.XQParser", "treatAs");
                        break;
                    case 424:
                        expressionArr[0] = unaryExpr;
                        expressionArr[1] = dataType;
                        expressionMakeFunctionExp = new ReferenceExp(XQResolveNames.castableAsDecl);
                        break;
                    default:
                        expressionArr[0] = dataType;
                        expressionArr[1] = unaryExpr;
                        expressionMakeFunctionExp = new ReferenceExp(XQResolveNames.castAsDecl);
                        break;
                }
                ifExp = new ApplyExp(expressionMakeFunctionExp, expressionArr);
            } else if (iPeekOperator == 422) {
                unaryExpr = new ApplyExp(makeFunctionExp("gnu.xquery.lang.XQParser", "instanceOf"), unaryExpr, parseDataType());
            } else {
                Expression binaryExpr = parseBinaryExpr(iPriority + 1);
                if (iPeekOperator == 401) {
                    ifExp = new IfExp(booleanValue(unaryExpr), booleanValue(binaryExpr), XQuery.falseExp);
                } else if (iPeekOperator == 400) {
                    ifExp = new IfExp(booleanValue(unaryExpr), XQuery.trueExp, booleanValue(binaryExpr));
                } else {
                    unaryExpr = makeBinary(iPeekOperator, unaryExpr, binaryExpr);
                }
            }
            unaryExpr = ifExp;
        }
    }

    Expression parseUnaryExpr() throws SyntaxException, IOException {
        int i = this.curToken;
        if (i == 414 || i == 413) {
            int i2 = this.curToken;
            getRawToken();
            return new ApplyExp(makeFunctionExp("gnu.xquery.util.ArithOp", i2 == 413 ? "plus" : "minus", i2 == 413 ? "+" : "-"), parseUnaryExpr());
        }
        return parseUnionExpr();
    }

    Expression parseUnionExpr() throws SyntaxException, IOException {
        Expression intersectExceptExpr = parseIntersectExceptExpr();
        while (true) {
            int iPeekOperator = peekOperator();
            if (iPeekOperator != 419) {
                return intersectExceptExpr;
            }
            getRawToken();
            intersectExceptExpr = makeBinary(iPeekOperator, intersectExceptExpr, parseIntersectExceptExpr());
        }
    }

    Expression parseIntersectExceptExpr() throws SyntaxException, IOException {
        Expression pathExpr = parsePathExpr();
        while (true) {
            int iPeekOperator = peekOperator();
            if (iPeekOperator != 420 && iPeekOperator != 421) {
                return pathExpr;
            }
            getRawToken();
            pathExpr = makeBinary(iPeekOperator, pathExpr, parsePathExpr());
        }
    }

    Expression parsePathExpr() throws SyntaxException, IOException {
        Expression referenceExp;
        Expression stepExpr;
        int i = this.curToken;
        if (i == 47 || i == 68) {
            Declaration declarationLookup = this.comp.lexical.lookup((Object) DOT_VARNAME, false);
            if (declarationLookup == null) {
                referenceExp = syntaxError("context item is undefined", "XPDY0002");
            } else {
                referenceExp = new ReferenceExp(DOT_VARNAME, declarationLookup);
            }
            ApplyExp applyExp = new ApplyExp(ClassType.make("gnu.xquery.util.NodeUtils").getDeclaredMethod("rootDocument", 1), referenceExp);
            int iSkipSpace = skipSpace(this.nesting != 0);
            unread(iSkipSpace);
            if (iSkipSpace < 0 || iSkipSpace == 41 || iSkipSpace == 125) {
                getRawToken();
                return applyExp;
            }
            stepExpr = applyExp;
        } else {
            stepExpr = parseStepExpr();
        }
        return parseRelativePathExpr(stepExpr);
    }

    Expression parseNameTest(boolean z) throws SyntaxException, IOException {
        String strIntern;
        String str;
        int i = this.curToken;
        strIntern = "";
        String str2 = null;
        if (i == 81) {
            int i2 = this.tokenBufferLength;
            do {
                i2--;
            } while (this.tokenBuffer[i2] != ':');
            str2 = new String(this.tokenBuffer, 0, i2);
            int i3 = i2 + 1;
            str = new String(this.tokenBuffer, i3, this.tokenBufferLength - i3);
        } else {
            if (i == 415) {
                int i4 = read();
                if (i4 != 58) {
                    unread(i4);
                } else {
                    int i5 = read();
                    if (i5 < 0) {
                        eofError("unexpected end-of-file after '*:'");
                    }
                    if (XName.isNameStart((char) i5)) {
                        unread();
                        getRawToken();
                        if (this.curToken != 65) {
                            syntaxError("invalid name test");
                        } else {
                            strIntern = new String(this.tokenBuffer, 0, this.tokenBufferLength).intern();
                        }
                    } else if (i5 != 42) {
                        syntaxError("missing local-name after '*:'");
                    }
                }
                return QuoteExp.getInstance(new Symbol(null, strIntern));
            }
            if (i == 65) {
                str = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                if (z) {
                    return new QuoteExp(Namespace.EmptyNamespace.getSymbol(str.intern()));
                }
            } else if (i == 67) {
                str2 = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                if (read() != 42) {
                    syntaxError("invalid characters after 'NCName:'");
                }
                str = "";
            } else {
                str = null;
            }
        }
        if (str2 != null) {
            str2 = str2.intern();
        }
        Expression[] expressionArr = new Expression[3];
        expressionArr[0] = new ApplyExp((Expression) new ReferenceExp(XQResolveNames.resolvePrefixDecl), QuoteExp.getInstance(str2));
        expressionArr[1] = new QuoteExp(str != null ? str : "");
        expressionArr[2] = new QuoteExp(str2);
        ApplyExp applyExp = new ApplyExp(Compilation.typeSymbol.getDeclaredMethod("make", 3), expressionArr);
        applyExp.setFlag(4);
        return applyExp;
    }

    Expression parseNodeTest(int i) throws SyntaxException, IOException {
        Expression referenceExp;
        QuoteExp quoteExp;
        String str;
        peekOperand();
        Expression[] expressionArr = new Expression[1];
        Expression maybeKindTest = parseMaybeKindTest();
        if (maybeKindTest != null) {
            expressionArr[0] = maybeKindTest;
        } else {
            int i2 = this.curToken;
            if (i2 != 65 && i2 != 81 && i2 != 67 && i2 != 415) {
                if (i < 0) {
                    return null;
                }
                return syntaxError("unsupported axis '" + axisNames[i] + "::'");
            }
            expressionArr[0] = makeNamedNodeType(i == 2, parseNameTest(i == 2), null);
        }
        Declaration declarationLookup = this.comp.lexical.lookup((Object) DOT_VARNAME, false);
        if (declarationLookup == null) {
            referenceExp = syntaxError("node test when context item is undefined", "XPDY0002");
        } else {
            referenceExp = new ReferenceExp(DOT_VARNAME, declarationLookup);
        }
        if (maybeKindTest == null) {
            getRawToken();
        }
        if (i == 3 || i == -1) {
            quoteExp = makeChildAxisStep;
        } else if (i == 4) {
            quoteExp = makeDescendantAxisStep;
        } else {
            switch (i) {
                case 0:
                    str = "Ancestor";
                    break;
                case 1:
                    str = "AncestorOrSelf";
                    break;
                case 2:
                    str = "Attribute";
                    break;
                case 3:
                case 4:
                case 8:
                default:
                    throw new Error();
                case 5:
                    str = "DescendantOrSelf";
                    break;
                case 6:
                    str = "Following";
                    break;
                case 7:
                    str = "FollowingSibling";
                    break;
                case 9:
                    str = "Parent";
                    break;
                case 10:
                    str = "Preceding";
                    break;
                case 11:
                    str = "PrecedingSibling";
                    break;
                case 12:
                    str = "Self";
                    break;
            }
            quoteExp = QuoteExp.getInstance(new PrimProcedure("gnu.kawa.xml." + str + "Axis", "make", 1));
        }
        ApplyExp applyExp = new ApplyExp((Expression) quoteExp, expressionArr);
        applyExp.setFlag(4);
        return new ApplyExp((Expression) applyExp, referenceExp);
    }

    Expression parseRelativePathExpr(Expression expression) throws SyntaxException, IOException {
        Expression expression2 = null;
        while (true) {
            int i = this.curToken;
            if (i != 47 && i != 68) {
                return expression;
            }
            boolean z = this.curToken == 68;
            LambdaExp lambdaExp = new LambdaExp(3);
            Declaration declarationAddDeclaration = lambdaExp.addDeclaration(DOT_VARNAME);
            declarationAddDeclaration.setFlag(262144L);
            declarationAddDeclaration.setType(NodeType.anyNodeTest);
            declarationAddDeclaration.noteValue(null);
            lambdaExp.addDeclaration(POSITION_VARNAME, LangPrimType.intType);
            lambdaExp.addDeclaration(LAST_VARNAME, LangPrimType.intType);
            this.comp.push(lambdaExp);
            if (z) {
                this.curToken = 47;
                lambdaExp.body = new ApplyExp(DescendantOrSelfAxis.anyNode, new ReferenceExp(DOT_VARNAME, declarationAddDeclaration));
                expression2 = expression;
            } else {
                getRawToken();
                Expression stepExpr = parseStepExpr();
                if (expression2 != null && (stepExpr instanceof ApplyExp)) {
                    Expression function = ((ApplyExp) stepExpr).getFunction();
                    if (function instanceof ApplyExp) {
                        ApplyExp applyExp = (ApplyExp) function;
                        if (applyExp.getFunction() == makeChildAxisStep) {
                            applyExp.setFunction(makeDescendantAxisStep);
                            expression = expression2;
                        }
                    }
                }
                lambdaExp.body = stepExpr;
                expression2 = null;
            }
            this.comp.pop(lambdaExp);
            expression = new ApplyExp(RelativeStep.relativeStep, expression, lambdaExp);
        }
    }

    Expression parseStepExpr() throws SyntaxException, IOException {
        Expression referenceExp;
        Expression nodeTest;
        Expression nodeTest2;
        int i = this.curToken;
        if (i == 46 || i == 51) {
            int i2 = this.curToken == 46 ? 12 : 9;
            getRawToken();
            Declaration declarationLookup = this.comp.lexical.lookup((Object) DOT_VARNAME, false);
            if (declarationLookup == null) {
                referenceExp = syntaxError("context item is undefined", "XPDY0002");
            } else {
                referenceExp = new ReferenceExp(DOT_VARNAME, declarationLookup);
            }
            if (i2 == 9) {
                referenceExp = new ApplyExp(ParentAxis.make(NodeType.anyNodeTest), referenceExp);
            }
            return parseStepQualifiers(referenceExp, i2 != 12 ? i2 : -1);
        }
        int iPeekOperand = peekOperand() - 100;
        if (iPeekOperand >= 0 && iPeekOperand < 13) {
            getRawToken();
            nodeTest = parseNodeTest(iPeekOperand);
            i = iPeekOperand;
        } else {
            int i3 = this.curToken;
            if (i3 == 64) {
                getRawToken();
                nodeTest2 = parseNodeTest(2);
            } else if (i3 == OP_ATTRIBUTE) {
                nodeTest2 = parseNodeTest(2);
            } else {
                nodeTest = parseNodeTest(-1);
                if (nodeTest != null) {
                    i = 3;
                } else {
                    nodeTest = parsePrimaryExpr();
                }
            }
            nodeTest = nodeTest2;
            i = 2;
        }
        return parseStepQualifiers(nodeTest, i);
    }

    Expression parseStepQualifiers(Expression expression, int i) throws SyntaxException, IOException {
        ValuesFilter valuesFilter;
        while (this.curToken == 91) {
            int lineNumber = getLineNumber() + 1;
            int columnNumber = getColumnNumber() + 1;
            getRawToken();
            LambdaExp lambdaExp = new LambdaExp(3);
            maybeSetLine(lambdaExp, lineNumber, columnNumber);
            Declaration declarationAddDeclaration = lambdaExp.addDeclaration(DOT_VARNAME);
            if (i >= 0) {
                declarationAddDeclaration.setType(NodeType.anyNodeTest);
            } else {
                declarationAddDeclaration.setType(SingletonType.getInstance());
            }
            lambdaExp.addDeclaration(POSITION_VARNAME, Type.intType);
            lambdaExp.addDeclaration(LAST_VARNAME, Type.intType);
            this.comp.push(lambdaExp);
            declarationAddDeclaration.noteValue(null);
            Expression exprSequence = parseExprSequence(93, false);
            if (this.curToken == -1) {
                eofError("missing ']' - unexpected end-of-file");
            }
            if (i < 0) {
                valuesFilter = ValuesFilter.exprFilter;
            } else if (i == 0 || i == 1 || i == 9 || i == 10 || i == 11) {
                valuesFilter = ValuesFilter.reverseFilter;
            } else {
                valuesFilter = ValuesFilter.forwardFilter;
            }
            maybeSetLine(exprSequence, lineNumber, columnNumber);
            this.comp.pop(lambdaExp);
            lambdaExp.body = exprSequence;
            getRawToken();
            expression = new ApplyExp(valuesFilter, expression, lambdaExp);
        }
        return expression;
    }

    Expression parsePrimaryExpr() throws SyntaxException, IOException {
        Expression maybePrimaryExpr = parseMaybePrimaryExpr();
        if (maybePrimaryExpr == null) {
            maybePrimaryExpr = syntaxError("missing expression");
            if (this.curToken != -1) {
                getRawToken();
            }
        }
        return maybePrimaryExpr;
    }

    void parseEntityOrCharRef() throws SyntaxException, IOException {
        int i;
        int i2 = read();
        if (i2 == 35) {
            int i3 = read();
            if (i3 == 120) {
                i3 = read();
                i = 16;
            } else {
                i = 10;
            }
            int i4 = 0;
            while (i3 >= 0) {
                int iDigit = Character.digit((char) i3, i);
                if (iDigit < 0 || i4 >= 134217728) {
                    break;
                }
                i4 = (i4 * i) + iDigit;
                i3 = read();
            }
            if (i3 != 59) {
                unread();
                error("invalid character reference");
                return;
            }
            if ((i4 > 0 && i4 <= 55295) || ((i4 >= 57344 && i4 <= 65533) || (i4 >= 65536 && i4 <= 1114111))) {
                tokenBufferAppend(i4);
                return;
            }
            error('e', "invalid character value " + i4, "XQST0090");
            return;
        }
        int i5 = this.tokenBufferLength;
        while (i2 >= 0) {
            char c = (char) i2;
            if (!XName.isNamePart(c)) {
                break;
            }
            tokenBufferAppend(c);
            i2 = read();
        }
        if (i2 != 59) {
            unread();
            error("invalid entity reference");
        } else {
            String str = new String(this.tokenBuffer, i5, this.tokenBufferLength - i5);
            this.tokenBufferLength = i5;
            appendNamedEntity(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012d A[EDGE_INSN: B:89:0x012d->B:111:0x0137 BREAK  A[LOOP:1: B:8:0x0015->B:113:0x0015]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void parseContent(char r12, java.util.Vector r13) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseContent(char, java.util.Vector):void");
    }

    Expression parseEnclosedExpr() throws SyntaxException, IOException {
        String str = this.errorIfComment;
        this.errorIfComment = null;
        char cPushNesting = pushNesting('{');
        peekNonSpace("unexpected end-of-file after '{'");
        int lineNumber = getLineNumber() + 1;
        int columnNumber = getColumnNumber() + 1;
        getRawToken();
        Expression expr = parseExpr();
        while (true) {
            int i = this.curToken;
            if (i == 125) {
                break;
            }
            if (i == -1 || i == 41 || i == 93) {
                break;
            }
            if (i != 44) {
                expr = syntaxError("missing '}' or ','");
            } else {
                getRawToken();
            }
            expr = makeExprSequence(expr, parseExpr());
        }
        expr = syntaxError("missing '}'");
        maybeSetLine(expr, lineNumber, columnNumber);
        popNesting(cPushNesting);
        this.errorIfComment = str;
        return expr;
    }

    public static Expression booleanValue(Expression expression) {
        return new ApplyExp(makeFunctionExp("gnu.xquery.util.BooleanValue", "booleanValue"), expression);
    }

    Expression parseXMLConstructor(int i, boolean z) throws SyntaxException, IOException {
        Expression expressionWrapWithBaseUri;
        boolean z2;
        if (i == 33) {
            int i2 = read();
            if (i2 == 45 && peek() == 45) {
                skip();
                getDelimited("-->");
                int i3 = this.tokenBufferLength;
                boolean z3 = true;
                while (true) {
                    i3--;
                    if (i3 < 0) {
                        z2 = false;
                        break;
                    }
                    boolean z4 = this.tokenBuffer[i3] == '-';
                    if (z3 && z4) {
                        z2 = true;
                        break;
                    }
                    z3 = z4;
                }
                if (z2) {
                    return syntaxError("consecutive or final hyphen in XML comment");
                }
                expressionWrapWithBaseUri = new ApplyExp(makeFunctionExp("gnu.kawa.xml.CommentConstructor", "commentConstructor"), new QuoteExp(new String(this.tokenBuffer, 0, this.tokenBufferLength)));
            } else if (i2 == 91 && read() == 67 && read() == 68 && read() == 65 && read() == 84 && read() == 65 && read() == 91) {
                if (!z) {
                    error('e', "CDATA section must be in element content");
                }
                getDelimited("]]>");
                expressionWrapWithBaseUri = new ApplyExp(makeCDATA, new QuoteExp(new String(this.tokenBuffer, 0, this.tokenBufferLength)));
            } else {
                return syntaxError("'<!' must be followed by '--' or '[CDATA['");
            }
        } else {
            if (i == 63) {
                int iPeek = peek();
                if (iPeek < 0 || !XName.isNameStart((char) iPeek) || getRawToken() != 65) {
                    syntaxError("missing target after '<?'");
                }
                String str = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                int i4 = 0;
                while (true) {
                    int i5 = read();
                    if (i5 < 0) {
                        break;
                    }
                    if (!Character.isWhitespace((char) i5)) {
                        unread();
                        break;
                    }
                    i4++;
                }
                getDelimited("?>");
                if (i4 == 0 && this.tokenBufferLength > 0) {
                    syntaxError("target must be followed by space or '?>'");
                }
                return new ApplyExp(makeFunctionExp("gnu.kawa.xml.MakeProcInst", "makeProcInst"), new QuoteExp(str), new QuoteExp(new String(this.tokenBuffer, 0, this.tokenBufferLength)));
            }
            if (i < 0 || !XName.isNameStart((char) i)) {
                return syntaxError("expected QName after '<'");
            }
            unread(i);
            getRawToken();
            char cPushNesting = pushNesting(Typography.less);
            Expression elementConstructor = parseElementConstructor();
            expressionWrapWithBaseUri = !z ? wrapWithBaseUri(elementConstructor) : elementConstructor;
            popNesting(cPushNesting);
        }
        return expressionWrapWithBaseUri;
    }

    static ApplyExp castQName(Expression expression, boolean z) {
        return new ApplyExp((Expression) new ReferenceExp(z ? XQResolveNames.xsQNameDecl : XQResolveNames.xsQNameIgnoreDefaultDecl), expression);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f5, code lost:
    
        r0 = new gnu.expr.Expression[r1.size()];
        r1.copyInto(r0);
        r1 = new gnu.kawa.xml.MakeElement();
        r1.copyNamespacesMode = r15.copyNamespacesMode;
        r1.setNamespaceNodes(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0214, code lost:
    
        return new gnu.expr.ApplyExp((gnu.expr.Expression) new gnu.expr.QuoteExp(r1), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017a, code lost:
    
        r15.errorIfComment = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017c, code lost:
    
        if (r6 != 47) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017e, code lost:
    
        r6 = read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0182, code lost:
    
        if (r6 != 62) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0185, code lost:
    
        unread(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0188, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0189, code lost:
    
        if (r4 != false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018b, code lost:
    
        if (r6 == 62) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0193, code lost:
    
        return syntaxError("missing '>' after start element");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0194, code lost:
    
        parseContent(kotlin.text.Typography.less, r1);
        r4 = peek();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019d, code lost:
    
        if (r4 < 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a4, code lost:
    
        if (gnu.xml.XName.isNameStart((char) r4) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ac, code lost:
    
        return syntaxError("invalid tag syntax after '</'");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ad, code lost:
    
        getRawToken();
        r4 = new java.lang.String(r15.tokenBuffer, 0, r15.tokenBufferLength);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bd, code lost:
    
        if (r4.equals(r0) != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e1, code lost:
    
        return syntaxError("'<" + r0 + ">' closed by '</" + r4 + ">'");
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e2, code lost:
    
        r15.errorIfComment = "comment not allowed in element end tag";
        r4 = skipSpace();
        r15.errorIfComment = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ec, code lost:
    
        if (r4 == 62) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f4, code lost:
    
        return syntaxError("missing '>' after end element");
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e A[EDGE_INSN: B:115:0x014e->B:66:0x014e BREAK  A[LOOP:3: B:57:0x011e->B:65:0x0149], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    gnu.expr.Expression parseElementConstructor() throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseElementConstructor():gnu.expr.Expression");
    }

    Expression wrapWithBaseUri(Expression expression) {
        return getStaticBaseUri() == null ? expression : new ApplyExp(MakeWithBaseUri.makeWithBaseUri, new ApplyExp((Expression) new ReferenceExp(XQResolveNames.staticBaseUriDecl), Expression.noExpressions), expression).setLine(expression);
    }

    Expression parseParenExpr() throws SyntaxException, IOException {
        getRawToken();
        char cPushNesting = pushNesting('(');
        Expression exprSequence = parseExprSequence(41, true);
        popNesting(cPushNesting);
        if (this.curToken == -1) {
            eofError("missing ')' - unexpected end-of-file");
        }
        return exprSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    gnu.expr.Expression parseExprSequence(int r4, boolean r5) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            r3 = this;
            int r0 = r3.curToken
            if (r0 == r4) goto L40
            r1 = -1
            if (r0 != r1) goto L8
            goto L40
        L8:
            r5 = 0
        L9:
            gnu.expr.Expression r0 = r3.parseExprSingle()
            if (r5 != 0) goto L11
            r5 = r0
            goto L15
        L11:
            gnu.expr.Expression r5 = makeExprSequence(r5, r0)
        L15:
            int r0 = r3.curToken
            if (r0 == r4) goto L3f
            if (r0 != r1) goto L1c
            goto L3f
        L1c:
            int r0 = r3.nesting
            if (r0 != 0) goto L27
            int r0 = r3.curToken
            r2 = 10
            if (r0 != r2) goto L27
            return r5
        L27:
            int r0 = r3.curToken
            r2 = 44
            if (r0 == r2) goto L3b
            r5 = 41
            if (r4 != r5) goto L34
            java.lang.String r4 = "expected ')'"
            goto L36
        L34:
            java.lang.String r4 = "confused by syntax error"
        L36:
            gnu.expr.Expression r4 = r3.syntaxError(r4)
            return r4
        L3b:
            r3.getRawToken()
            goto L9
        L3f:
            return r5
        L40:
            if (r5 != 0) goto L47
            java.lang.String r4 = "missing expression"
            r3.syntaxError(r4)
        L47:
            gnu.expr.QuoteExp r4 = gnu.expr.QuoteExp.voidExp
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseExprSequence(int, boolean):gnu.expr.Expression");
    }

    Expression parseTypeSwitch() throws SyntaxException, IOException {
        Declaration declaration;
        Declaration declaration2;
        char cPushNesting = pushNesting('t');
        Expression parenExpr = parseParenExpr();
        getRawToken();
        Vector vector = new Vector();
        vector.addElement(parenExpr);
        while (true) {
            if (match("case")) {
                pushNesting('c');
                getRawToken();
                if (this.curToken == 36) {
                    declaration2 = parseVariableDeclaration();
                    if (declaration2 == null) {
                        return syntaxError("missing Variable after '$'");
                    }
                    getRawToken();
                    if (match("as")) {
                        getRawToken();
                    } else {
                        error('e', "missing 'as'");
                    }
                } else {
                    declaration2 = new Declaration("(arg)");
                }
                declaration2.setTypeExp(parseDataType());
                popNesting('t');
                LambdaExp lambdaExp = new LambdaExp(1);
                lambdaExp.addDeclaration(declaration2);
                if (match("return")) {
                    getRawToken();
                } else {
                    error("missing 'return' after 'case'");
                }
                this.comp.push(lambdaExp);
                pushNesting('r');
                lambdaExp.body = parseExpr();
                popNesting('t');
                this.comp.pop(lambdaExp);
                vector.addElement(lambdaExp);
            } else {
                if (match("default")) {
                    LambdaExp lambdaExp2 = new LambdaExp(1);
                    getRawToken();
                    if (this.curToken == 36) {
                        declaration = parseVariableDeclaration();
                        if (declaration == null) {
                            return syntaxError("missing Variable after '$'");
                        }
                        getRawToken();
                    } else {
                        declaration = new Declaration("(arg)");
                    }
                    lambdaExp2.addDeclaration(declaration);
                    if (match("return")) {
                        getRawToken();
                    } else {
                        error("missing 'return' after 'default'");
                    }
                    this.comp.push(lambdaExp2);
                    lambdaExp2.body = parseExpr();
                    this.comp.pop(lambdaExp2);
                    vector.addElement(lambdaExp2);
                } else {
                    error(this.comp.isPedantic() ? 'e' : 'w', "no 'default' clause in 'typeswitch'", "XPST0003");
                }
                popNesting(cPushNesting);
                Expression[] expressionArr = new Expression[vector.size()];
                vector.copyInto(expressionArr);
                return new ApplyExp(makeFunctionExp("gnu.kawa.reflect.TypeSwitch", "typeSwitch"), expressionArr);
            }
        }
    }

    Expression parseMaybePrimaryExpr() throws SyntaxException, IOException {
        QuoteExp quoteExp;
        Expression referenceExp;
        Expression quoteExp2;
        int i;
        int i2;
        String str;
        Object d;
        Expression nameTest;
        Expression quoteExp3;
        Expression expressionSyntaxError;
        int i3 = this.curLine;
        int i4 = this.curColumn;
        int iPeekOperand = peekOperand();
        if (iPeekOperand == 34) {
            quoteExp = new QuoteExp(new String(this.tokenBuffer, 0, this.tokenBufferLength).intern());
        } else {
            if (iPeekOperand == 36) {
                Object variable = parseVariable();
                if (variable == null) {
                    return syntaxError("missing Variable");
                }
                referenceExp = new ReferenceExp(variable);
                maybeSetLine(referenceExp, this.curLine, this.curColumn);
            } else if (iPeekOperand == 40) {
                referenceExp = parseParenExpr();
            } else if (iPeekOperand == 70) {
                String str2 = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                char cPushNesting = pushNesting('(');
                getRawToken();
                Vector vector = new Vector(10);
                if (this.curToken != 41) {
                    while (true) {
                        vector.addElement(parseExpr());
                        int i5 = this.curToken;
                        if (i5 == 41) {
                            break;
                        }
                        if (i5 != 44) {
                            return syntaxError("missing ')' after function call");
                        }
                        getRawToken();
                    }
                }
                Expression[] expressionArr = new Expression[vector.size()];
                vector.copyInto(expressionArr);
                ReferenceExp referenceExp2 = new ReferenceExp(str2, null);
                referenceExp2.setProcedureName(true);
                ApplyExp applyExp = new ApplyExp((Expression) referenceExp2, expressionArr);
                maybeSetLine(applyExp, i3, i4);
                popNesting(cPushNesting);
                referenceExp = applyExp;
            } else if (iPeekOperand == 123) {
                referenceExp = syntaxError("saw unexpected '{' - assume you meant '('");
                parseEnclosedExpr();
            } else if (iPeekOperand == PRAGMA_START_TOKEN) {
                Stack stack = new Stack();
                do {
                    getRawToken();
                    int i6 = this.curToken;
                    if (i6 != 81 && i6 != 65) {
                        quoteExp2 = syntaxError("missing pragma name");
                    } else {
                        quoteExp2 = QuoteExp.getInstance(new String(this.tokenBuffer, 0, this.tokenBufferLength));
                    }
                    stack.push(quoteExp2);
                    StringBuffer stringBuffer = new StringBuffer();
                    int i7 = -1;
                    do {
                        i = read();
                        i7++;
                        if (i < 0) {
                            break;
                        }
                    } while (Character.isWhitespace((char) i));
                    int i8 = i7;
                    while (true) {
                        if (i == 35 && peek() == 41) {
                            break;
                        }
                        if (i < 0) {
                            eofError("pragma ended by end-of-file");
                        }
                        if (i8 == 0) {
                            error("missing space between pragma and extension content");
                        }
                        stringBuffer.append((char) i);
                        i = read();
                        i8 = 1;
                    }
                    read();
                    stack.push(QuoteExp.getInstance(stringBuffer.toString()));
                    getRawToken();
                    i2 = this.curToken;
                } while (i2 == PRAGMA_START_TOKEN);
                if (i2 == 123) {
                    getRawToken();
                    if (this.curToken != 125) {
                        char cPushNesting2 = pushNesting('{');
                        stack.push(parseExprSequence(125, false));
                        popNesting(cPushNesting2);
                        if (this.curToken == -1) {
                            eofError("missing '}' - unexpected end-of-file");
                        }
                    }
                    Expression[] expressionArr2 = new Expression[stack.size()];
                    stack.copyInto(expressionArr2);
                    referenceExp = new ApplyExp((Expression) new ReferenceExp(XQResolveNames.handleExtensionDecl), expressionArr2);
                } else {
                    referenceExp = syntaxError("missing '{' after pragma");
                }
            } else if (iPeekOperand == 404) {
                int i9 = read();
                if (i9 == 47) {
                    getRawToken();
                    int i10 = this.curToken;
                    if (i10 == 65 || i10 == 81 || i10 == 67) {
                        str = "saw end tag '</" + new String(this.tokenBuffer, 0, this.tokenBufferLength) + ">' not in an element constructor";
                    } else {
                        str = "saw end tag '</' not in an element constructor";
                    }
                    this.curLine = i3;
                    this.curColumn = i4;
                    Expression expressionSyntaxError2 = syntaxError(str);
                    while (true) {
                        int i11 = this.curToken;
                        if (i11 == 405 || i11 == -1 || i11 == 10) {
                            break;
                        }
                        getRawToken();
                    }
                    return expressionSyntaxError2;
                }
                referenceExp = parseXMLConstructor(i9, false);
                maybeSetLine(referenceExp, i3, i4);
            } else {
                switch (iPeekOperand) {
                    case 48:
                        quoteExp = new QuoteExp(IntNum.valueOf(this.tokenBuffer, 0, this.tokenBufferLength, 10, false));
                        break;
                    case 49:
                    case 50:
                        String str3 = new String(this.tokenBuffer, 0, this.tokenBufferLength);
                        try {
                            if (iPeekOperand == 49) {
                                d = new BigDecimal(str3);
                            } else {
                                d = new Double(str3);
                            }
                            referenceExp = new QuoteExp(d);
                            break;
                        } catch (Throwable unused) {
                            referenceExp = syntaxError("invalid decimal literal: '" + str3 + "'");
                            break;
                        }
                    default:
                        switch (iPeekOperand) {
                            case ORDERED_LBRACE_TOKEN /* 249 */:
                            case 250:
                                getRawToken();
                                referenceExp = parseExprSequence(125, false);
                                break;
                            case 251:
                            case 252:
                            case 253:
                            case 254:
                            case 255:
                            case 256:
                                getRawToken();
                                Vector vector2 = new Vector();
                                if (iPeekOperand == 251 || iPeekOperand == 252) {
                                    int i12 = this.curToken;
                                    if (i12 == 65 || i12 == 81) {
                                        nameTest = parseNameTest(iPeekOperand != 251);
                                    } else if (i12 == 123) {
                                        nameTest = parseEnclosedExpr();
                                    } else {
                                        return syntaxError("missing element/attribute name");
                                    }
                                    vector2.addElement(castQName(nameTest, iPeekOperand == 251));
                                    if (iPeekOperand == 251) {
                                        MakeElement makeElement = new MakeElement();
                                        makeElement.copyNamespacesMode = this.copyNamespacesMode;
                                        quoteExp3 = new QuoteExp(makeElement);
                                    } else {
                                        quoteExp3 = MakeAttribute.makeAttributeExp;
                                    }
                                    getRawToken();
                                } else if (iPeekOperand == 256) {
                                    quoteExp3 = makeFunctionExp("gnu.kawa.xml.DocumentConstructor", "documentConstructor");
                                } else if (iPeekOperand == 254) {
                                    quoteExp3 = makeFunctionExp("gnu.kawa.xml.CommentConstructor", "commentConstructor");
                                } else if (iPeekOperand == 255) {
                                    int i13 = this.curToken;
                                    if (i13 == 65) {
                                        expressionSyntaxError = new QuoteExp(new String(this.tokenBuffer, 0, this.tokenBufferLength).intern());
                                    } else if (i13 == 123) {
                                        expressionSyntaxError = parseEnclosedExpr();
                                    } else {
                                        expressionSyntaxError = syntaxError("expected NCName or '{' after 'processing-instruction'");
                                        if (this.curToken != 81) {
                                            return expressionSyntaxError;
                                        }
                                    }
                                    vector2.addElement(expressionSyntaxError);
                                    quoteExp3 = makeFunctionExp("gnu.kawa.xml.MakeProcInst", "makeProcInst");
                                    getRawToken();
                                } else {
                                    quoteExp3 = makeFunctionExp("gnu.kawa.xml.MakeText", "makeText");
                                }
                                char cPushNesting3 = pushNesting('{');
                                peekNonSpace("unexpected end-of-file after '{'");
                                if (this.curToken != 123) {
                                    return syntaxError("missing '{'");
                                }
                                getRawToken();
                                if (iPeekOperand == 253 || iPeekOperand == 254 || iPeekOperand == 255) {
                                    vector2.addElement(parseExprSequence(125, iPeekOperand == 255));
                                } else if (this.curToken != 125) {
                                    vector2.addElement(parseExpr());
                                    while (this.curToken == 44) {
                                        getRawToken();
                                        vector2.addElement(parseExpr());
                                    }
                                }
                                popNesting(cPushNesting3);
                                if (this.curToken != 125) {
                                    return syntaxError("missing '}'");
                                }
                                Expression[] expressionArr3 = new Expression[vector2.size()];
                                vector2.copyInto(expressionArr3);
                                referenceExp = new ApplyExp(quoteExp3, expressionArr3);
                                maybeSetLine(referenceExp, i3, i4);
                                if (iPeekOperand == 256 || iPeekOperand == 251) {
                                    referenceExp = wrapWithBaseUri(referenceExp);
                                    break;
                                }
                                break;
                            default:
                                return null;
                        }
                }
            }
            getRawToken();
            return referenceExp;
        }
        referenceExp = quoteExp;
        getRawToken();
        return referenceExp;
    }

    public Expression parseIfExpr() throws SyntaxException, IOException {
        char cPushNesting = pushNesting('i');
        getRawToken();
        char cPushNesting2 = pushNesting('(');
        Expression exprSequence = parseExprSequence(41, false);
        popNesting(cPushNesting2);
        if (this.curToken == -1) {
            eofError("missing ')' - unexpected end-of-file");
        }
        getRawToken();
        if (!match("then")) {
            syntaxError("missing 'then'");
        } else {
            getRawToken();
        }
        Expression expr = parseExpr();
        if (!match("else")) {
            syntaxError("missing 'else'");
        } else {
            getRawToken();
        }
        popNesting(cPushNesting);
        return new IfExp(booleanValue(exprSequence), expr, parseExpr());
    }

    public boolean match(String str) {
        int length;
        if (this.curToken != 65 || this.tokenBufferLength != (length = str.length())) {
            return false;
        }
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (str.charAt(length) == this.tokenBuffer[length]);
        return false;
    }

    public Object parseVariable() throws SyntaxException, IOException {
        if (this.curToken == 36) {
            getRawToken();
        } else {
            syntaxError("missing '$' before variable name");
        }
        String str = new String(this.tokenBuffer, 0, this.tokenBufferLength);
        int i = this.curToken;
        if (i == 81) {
            return str;
        }
        if (i == 65) {
            return Namespace.EmptyNamespace.getSymbol(str.intern());
        }
        return null;
    }

    public Declaration parseVariableDeclaration() throws SyntaxException, IOException {
        Object variable = parseVariable();
        if (variable == null) {
            return null;
        }
        Declaration declaration = new Declaration(variable);
        maybeSetLine(declaration, getLineNumber() + 1, (getColumnNumber() + 1) - this.tokenBufferLength);
        return declaration;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0188 A[LOOP:0: B:12:0x0036->B:59:0x0188, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[EDGE_INSN: B:64:0x011c->B:46:0x011c BREAK  A[LOOP:0: B:12:0x0036->B:59:0x0188], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression parseFLWRExpression(boolean r10) throws gnu.text.SyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseFLWRExpression(boolean):gnu.expr.Expression");
    }

    public Expression parseFLWRInner(boolean z) throws SyntaxException, IOException {
        ScopeExp letExp;
        Declaration variableDeclaration;
        Expression exprSingle;
        Expression fLWRInner;
        char cPushNesting = pushNesting(z ? 'f' : 'l');
        this.curToken = 36;
        Declaration variableDeclaration2 = parseVariableDeclaration();
        if (variableDeclaration2 == null) {
            return syntaxError("missing Variable - saw " + tokenString());
        }
        Declaration[] declarationArr = this.flworDecls;
        if (declarationArr == null) {
            this.flworDecls = new Declaration[8];
        } else {
            int i = this.flworDeclsCount;
            if (i >= declarationArr.length) {
                Declaration[] declarationArr2 = new Declaration[i * 2];
                System.arraycopy(declarationArr, 0, declarationArr2, 0, i);
                this.flworDecls = declarationArr2;
            }
        }
        Declaration[] declarationArr3 = this.flworDecls;
        int i2 = this.flworDeclsCount;
        this.flworDeclsCount = i2 + 1;
        declarationArr3[i2] = variableDeclaration2;
        getRawToken();
        Expression optionalTypeDeclaration = parseOptionalTypeDeclaration();
        Expression[] expressionArr = new Expression[1];
        Expression exprSingle2 = null;
        if (z) {
            boolean zMatch = match("at");
            letExp = new LambdaExp(zMatch ? 2 : 1);
            if (zMatch) {
                getRawToken();
                if (this.curToken == 36) {
                    variableDeclaration = parseVariableDeclaration();
                    getRawToken();
                } else {
                    variableDeclaration = null;
                }
                if (variableDeclaration == null) {
                    syntaxError("missing Variable after 'at'");
                }
            } else {
                variableDeclaration = null;
            }
            if (match("in")) {
                getRawToken();
            } else {
                if (this.curToken == 76) {
                    getRawToken();
                }
                syntaxError("missing 'in' in 'for' clause");
            }
        } else {
            if (this.curToken == 76) {
                getRawToken();
            } else {
                if (match("in")) {
                    getRawToken();
                }
                syntaxError("missing ':=' in 'let' clause");
            }
            letExp = new LetExp(expressionArr);
            variableDeclaration = null;
        }
        expressionArr[0] = parseExprSingle();
        if (optionalTypeDeclaration != null && !z) {
            expressionArr[0] = Compilation.makeCoercion(expressionArr[0], optionalTypeDeclaration);
        }
        popNesting(cPushNesting);
        this.comp.push(letExp);
        letExp.addDeclaration(variableDeclaration2);
        if (optionalTypeDeclaration != null) {
            variableDeclaration2.setTypeExp(optionalTypeDeclaration);
        }
        if (z) {
            variableDeclaration2.noteValue(null);
            variableDeclaration2.setFlag(262144L);
        }
        if (variableDeclaration != null) {
            letExp.addDeclaration(variableDeclaration);
            variableDeclaration.setType(LangPrimType.intType);
            variableDeclaration.noteValue(null);
            variableDeclaration.setFlag(262144L);
        }
        if (this.curToken == 44) {
            getRawToken();
            if (this.curToken != 36) {
                return syntaxError("missing $NAME after ','");
            }
            fLWRInner = parseFLWRInner(z);
        } else if (match("for")) {
            getRawToken();
            if (this.curToken != 36) {
                return syntaxError("missing $NAME after 'for'");
            }
            fLWRInner = parseFLWRInner(true);
        } else if (match("let")) {
            getRawToken();
            if (this.curToken != 36) {
                return syntaxError("missing $NAME after 'let'");
            }
            fLWRInner = parseFLWRInner(false);
        } else {
            char cPushNesting2 = pushNesting('w');
            if (this.curToken == 196) {
                getRawToken();
                exprSingle2 = parseExprSingle();
            } else if (match("where")) {
                exprSingle2 = parseExprSingle();
            }
            popNesting(cPushNesting2);
            if (match("stable")) {
                getRawToken();
            }
            boolean zMatch2 = match("return");
            boolean zMatch3 = match("order");
            if (!zMatch2 && !zMatch3 && !match("let") && !match("for")) {
                return syntaxError("missing 'return' clause");
            }
            if (!zMatch3) {
                peekNonSpace("unexpected eof-of-file after 'return'");
            }
            int lineNumber = getLineNumber() + 1;
            int columnNumber = getColumnNumber() + 1;
            if (zMatch2) {
                getRawToken();
            }
            if (zMatch3) {
                int i3 = this.flworDeclsCount - this.flworDeclsFirst;
                Expression[] expressionArr2 = new Expression[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    expressionArr2[i4] = new ReferenceExp(this.flworDecls[this.flworDeclsFirst + i4]);
                }
                exprSingle = new ApplyExp(new PrimProcedure("gnu.xquery.util.OrderedMap", "makeTuple$V", 1), expressionArr2);
            } else {
                exprSingle = parseExprSingle();
            }
            if (exprSingle2 != null) {
                exprSingle = new IfExp(booleanValue(exprSingle2), exprSingle, QuoteExp.voidExp);
            }
            maybeSetLine(exprSingle, lineNumber, columnNumber);
            fLWRInner = exprSingle;
        }
        this.comp.pop(letExp);
        if (z) {
            LambdaExp lambdaExp = (LambdaExp) letExp;
            lambdaExp.body = fLWRInner;
            return new ApplyExp(makeFunctionExp("gnu.kawa.functions.ValuesMap", lambdaExp.min_args == 1 ? "valuesMap" : "valuesMapWithPos"), letExp, expressionArr[0]);
        }
        ((LetExp) letExp).setBody(fLWRInner);
        return letExp;
    }

    public Expression parseQuantifiedExpr(boolean z) throws SyntaxException, IOException {
        Expression exprSingle;
        char cPushNesting = pushNesting(z ? 'e' : 's');
        this.curToken = 36;
        Declaration variableDeclaration = parseVariableDeclaration();
        if (variableDeclaration == null) {
            return syntaxError("missing Variable token:" + this.curToken);
        }
        getRawToken();
        LambdaExp lambdaExp = new LambdaExp(1);
        lambdaExp.addDeclaration(variableDeclaration);
        variableDeclaration.noteValue(null);
        variableDeclaration.setFlag(262144L);
        variableDeclaration.setTypeExp(parseOptionalTypeDeclaration());
        if (match("in")) {
            getRawToken();
        } else {
            if (this.curToken == 76) {
                getRawToken();
            }
            syntaxError("missing 'in' in QuantifiedExpr");
        }
        Expression[] expressionArr = {parseExprSingle()};
        popNesting(cPushNesting);
        this.comp.push(lambdaExp);
        if (this.curToken == 44) {
            getRawToken();
            if (this.curToken != 36) {
                return syntaxError("missing $NAME after ','");
            }
            exprSingle = parseQuantifiedExpr(z);
        } else {
            boolean zMatch = match("satisfies");
            if (!zMatch && !match("every") && !match("some")) {
                return syntaxError("missing 'satisfies' clause");
            }
            peekNonSpace("unexpected eof-of-file after 'satisfies'");
            int lineNumber = getLineNumber() + 1;
            int columnNumber = getColumnNumber() + 1;
            if (zMatch) {
                getRawToken();
            }
            exprSingle = parseExprSingle();
            maybeSetLine(exprSingle, lineNumber, columnNumber);
        }
        this.comp.pop(lambdaExp);
        lambdaExp.body = exprSingle;
        return new ApplyExp(makeFunctionExp("gnu.xquery.util.ValuesEvery", z ? "every" : "some"), lambdaExp, expressionArr[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression parseFunctionDefinition(int r8, int r9) throws gnu.text.SyntaxException, java.lang.ClassNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parseFunctionDefinition(int, int):gnu.expr.Expression");
    }

    public Object readObject() throws SyntaxException, IOException {
        return parse(null);
    }

    protected Symbol namespaceResolve(String str, boolean z) throws ClassNotFoundException {
        String strIntern;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            strIntern = str.substring(0, iIndexOf).intern();
        } else {
            strIntern = z ? XQuery.DEFAULT_FUNCTION_PREFIX : XQuery.DEFAULT_ELEMENT_PREFIX;
        }
        String strLookupPrefix = QNameUtils.lookupPrefix(strIntern, this.constructorNamespaces, this.prologNamespaces);
        if (strLookupPrefix == null) {
            if (iIndexOf < 0) {
                strLookupPrefix = "";
            } else if (!this.comp.isPedantic()) {
                try {
                    Class.forName(strIntern);
                    strLookupPrefix = "class:" + strIntern;
                } catch (Exception unused) {
                    strLookupPrefix = null;
                }
            }
            if (strLookupPrefix == null) {
                getMessages().error('e', "unknown namespace prefix '" + strIntern + "'", "XPST0081");
                strLookupPrefix = "(unknown namespace)";
            }
        }
        if (iIndexOf >= 0) {
            str = str.substring(iIndexOf + 1);
        }
        return Symbol.make(strLookupPrefix, str, strIntern);
    }

    void parseSeparator() throws SyntaxException, IOException {
        int lineNumber = this.port.getLineNumber() + 1;
        int columnNumber = this.port.getColumnNumber() + 1;
        int iSkipSpace = skipSpace(this.nesting != 0);
        if (iSkipSpace == 59) {
            return;
        }
        if (warnOldVersion && iSkipSpace != 10) {
            this.curLine = lineNumber;
            this.curColumn = columnNumber;
            error('w', "missing ';' after declaration");
        }
        if (iSkipSpace >= 0) {
            unread(iSkipSpace);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0748 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x077e A[ADDED_TO_REGION, EDGE_INSN: B:467:0x077e->B:388:0x077e BREAK  A[LOOP:4: B:360:0x0745->B:478:0x0745], REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:387:0x077c -> B:360:0x0745). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.expr.Expression parse(gnu.expr.Compilation r19) throws gnu.text.SyntaxException, java.io.IOException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.lang.XQParser.parse(gnu.expr.Compilation):gnu.expr.Expression");
    }

    public static Expression makeFunctionExp(String str, String str2) {
        return makeFunctionExp(str, Compilation.mangleNameIfNeeded(str2), str2);
    }

    public static Expression makeFunctionExp(String str, String str2, String str3) {
        return new ReferenceExp(str3, Declaration.getDeclarationValueFromStatic(str, str2, str3));
    }

    String tokenString() {
        int i = this.curToken;
        if (i == -1) {
            return "<EOF>";
        }
        if (i == 34) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(Typography.quote);
            for (int i2 = 0; i2 < this.tokenBufferLength; i2++) {
                char c = this.tokenBuffer[i2];
                if (c == '\"') {
                    stringBuffer.append(Typography.quote);
                }
                stringBuffer.append(c);
            }
            stringBuffer.append(Typography.quote);
            return stringBuffer.toString();
        }
        if (i != 65) {
            if (i == 70) {
                return new String(this.tokenBuffer, 0, this.tokenBufferLength) + " + '('";
            }
            if (i != 81) {
                if (i >= 100 && i - 100 < 13) {
                    return axisNames[this.curToken - 100] + "::-axis(" + this.curToken + ")";
                }
                int i3 = this.curToken;
                if (i3 >= 32 && i3 < 127) {
                    return Integer.toString(this.curToken) + "='" + ((char) this.curToken) + "'";
                }
                return Integer.toString(this.curToken);
            }
        }
        return new String(this.tokenBuffer, 0, this.tokenBufferLength);
    }

    public void error(char c, String str, String str2) {
        SourceMessages messages = getMessages();
        SourceError sourceError = new SourceError(c, this.port.getName(), this.curLine, this.curColumn, str);
        sourceError.code = str2;
        messages.error(sourceError);
    }

    @Override // gnu.text.Lexer
    public void error(char c, String str) {
        error(c, str, null);
    }

    public Expression declError(String str) throws SyntaxException, IOException {
        if (this.interactive) {
            return syntaxError(str);
        }
        error(str);
        while (true) {
            int i = this.curToken;
            if (i == 59 || i == -1) {
                break;
            }
            getRawToken();
        }
        return new ErrorExp(str);
    }

    public Expression syntaxError(String str, String str2) throws SyntaxException, IOException {
        int i;
        error('e', str, str2);
        if (this.interactive) {
            this.curToken = 0;
            this.curValue = null;
            this.nesting = 0;
            ((InPort) getPort()).readState = '\n';
            do {
                i = read();
                if (i >= 0) {
                    if (i == 13) {
                        break;
                    }
                } else {
                    break;
                }
            } while (i != 10);
            unread(i);
            throw new SyntaxException(getMessages());
        }
        return new ErrorExp(str);
    }

    public Expression syntaxError(String str) throws SyntaxException, IOException {
        return syntaxError(str, "XPST0003");
    }

    @Override // gnu.text.Lexer
    public void eofError(String str) throws SyntaxException {
        fatal(str, "XPST0003");
    }

    public void fatal(String str, String str2) throws SyntaxException {
        SourceMessages messages = getMessages();
        SourceError sourceError = new SourceError('f', this.port.getName(), this.curLine, this.curColumn, str);
        sourceError.code = str2;
        messages.error(sourceError);
        throw new SyntaxException(messages);
    }

    void warnOldVersion(String str) {
        if (warnOldVersion || this.comp.isPedantic()) {
            error(this.comp.isPedantic() ? 'e' : 'w', str);
        }
    }

    public void maybeSetLine(Expression expression, int i, int i2) {
        String name = getName();
        if (name == null || expression.getFileName() != null || (expression instanceof QuoteExp)) {
            return;
        }
        expression.setFile(name);
        expression.setLine(i, i2);
    }

    public void maybeSetLine(Declaration declaration, int i, int i2) {
        String name = getName();
        if (name != null) {
            declaration.setFile(name);
            declaration.setLine(i, i2);
        }
    }
}
