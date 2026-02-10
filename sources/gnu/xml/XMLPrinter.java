package gnu.xml;

import com.onesignal.OSInAppMessageContentKt;
import gnu.expr.Keyword;
import gnu.kawa.xml.XmlNamespace;
import gnu.lists.AbstractSequence;
import gnu.lists.Consumable;
import gnu.lists.PositionConsumer;
import gnu.lists.SeqPosition;
import gnu.lists.UnescapedData;
import gnu.lists.XConsumer;
import gnu.mapping.OutPort;
import gnu.mapping.Symbol;
import gnu.mapping.ThreadLocation;
import gnu.math.DFloNum;
import gnu.math.RealNum;
import gnu.text.Char;
import gnu.text.Path;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public class XMLPrinter extends OutPort implements PositionConsumer, XConsumer {
    private static final int COMMENT = -5;
    private static final int ELEMENT_END = -4;
    private static final int ELEMENT_START = -3;
    static final String HtmlEmptyTags = "/area/base/basefont/br/col/frame/hr/img/input/isindex/link/meta/para/";
    private static final int KEYWORD = -6;
    private static final int PROC_INST = -7;
    private static final int WORD = -2;
    boolean canonicalize;
    public boolean canonicalizeCDATA;
    Object[] elementNameStack;
    int elementNesting;
    public boolean escapeNonAscii;
    public boolean escapeText;
    boolean inAttribute;
    int inComment;
    boolean inDocument;
    boolean inStartTag;
    public boolean indentAttributes;
    boolean isHtml;
    boolean isHtmlOrXhtml;
    NamespaceBinding namespaceBindings;
    NamespaceBinding[] namespaceSaveStack;
    boolean needXMLdecl;
    int prev;
    public int printIndent;
    boolean printXMLdecl;
    char savedHighSurrogate;
    public boolean strict;
    Object style;
    boolean undeclareNamespaces;
    public int useEmptyElementTag;
    public static final ThreadLocation doctypeSystem = new ThreadLocation("doctype-system");
    public static final ThreadLocation doctypePublic = new ThreadLocation("doctype-public");
    public static final ThreadLocation indentLoc = new ThreadLocation("xml-indent");

    @Override // gnu.lists.XConsumer
    public void beginEntity(Object obj) {
    }

    @Override // gnu.lists.XConsumer
    public void endEntity() {
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public boolean ignoring() {
        return false;
    }

    public void writeBaseUri(Object obj) {
    }

    public void setPrintXMLdecl(boolean z) {
        this.printXMLdecl = z;
    }

    public XMLPrinter(OutPort outPort, boolean z) {
        super(outPort, z);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public XMLPrinter(Writer writer, boolean z) {
        super(writer, z);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public XMLPrinter(OutputStream outputStream, boolean z) {
        super((Writer) new OutputStreamWriter(outputStream), true, z);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public XMLPrinter(Writer writer) {
        super(writer);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public XMLPrinter(OutputStream outputStream) {
        super((Writer) new OutputStreamWriter(outputStream), false, false);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public XMLPrinter(OutputStream outputStream, Path path) {
        super(new OutputStreamWriter(outputStream), true, false, path);
        this.printIndent = -1;
        this.printXMLdecl = false;
        this.inAttribute = false;
        this.inStartTag = false;
        this.needXMLdecl = false;
        this.canonicalize = true;
        this.useEmptyElementTag = 2;
        this.escapeText = true;
        this.escapeNonAscii = true;
        this.isHtml = false;
        this.isHtmlOrXhtml = false;
        this.undeclareNamespaces = false;
        this.namespaceBindings = NamespaceBinding.predefinedXML;
        this.namespaceSaveStack = new NamespaceBinding[20];
        this.elementNameStack = new Object[20];
        this.prev = 32;
    }

    public static XMLPrinter make(OutPort outPort, Object obj) {
        XMLPrinter xMLPrinter = new XMLPrinter(outPort, true);
        xMLPrinter.setStyle(obj);
        return xMLPrinter;
    }

    public static String toString(Object obj) {
        StringWriter stringWriter = new StringWriter();
        new XMLPrinter(stringWriter).writeObject(obj);
        return stringWriter.toString();
    }

    public void setStyle(Object obj) {
        this.style = obj;
        this.useEmptyElementTag = !this.canonicalize ? 1 : 0;
        if (OSInAppMessageContentKt.HTML.equals(obj)) {
            this.isHtml = true;
            this.isHtmlOrXhtml = true;
            this.useEmptyElementTag = 2;
            if (this.namespaceBindings == NamespaceBinding.predefinedXML) {
                this.namespaceBindings = XmlNamespace.HTML_BINDINGS;
            }
        } else if (this.namespaceBindings == XmlNamespace.HTML_BINDINGS) {
            this.namespaceBindings = NamespaceBinding.predefinedXML;
        }
        if ("xhtml".equals(obj)) {
            this.isHtmlOrXhtml = true;
            this.useEmptyElementTag = 2;
        }
        if ("plain".equals(obj)) {
            this.escapeText = false;
        }
    }

    boolean mustHexEscape(int i) {
        return (i >= 127 && (i <= 159 || this.escapeNonAscii)) || i == 8232 || (i < 32 && (this.inAttribute || !(i == 9 || i == 10)));
    }

    @Override // java.io.PrintWriter, java.io.Writer, gnu.lists.Consumer
    public void write(int i) {
        closeTag();
        if (this.printIndent >= 0 && (i == 13 || i == 10)) {
            if (i != 10 || this.prev != 13) {
                writeBreak(82);
            }
            if (this.inComment > 0) {
                this.inComment = 1;
                return;
            }
            return;
        }
        if (!this.escapeText) {
            this.bout.write(i);
            this.prev = i;
            return;
        }
        int i2 = this.inComment;
        if (i2 > 0) {
            if (i != 45) {
                this.inComment = 1;
            } else if (i2 == 1) {
                this.inComment = 2;
            } else {
                this.bout.write(32);
            }
            super.write(i);
            return;
        }
        this.prev = 59;
        if (i == 60 && (!this.isHtml || !this.inAttribute)) {
            this.bout.write("&lt;");
            return;
        }
        if (i == 62) {
            this.bout.write("&gt;");
            return;
        }
        if (i == 38) {
            this.bout.write("&amp;");
            return;
        }
        if (i == 34 && this.inAttribute) {
            this.bout.write("&quot;");
            return;
        }
        if (mustHexEscape(i)) {
            if (i >= 55296) {
                if (i < 56320) {
                    this.savedHighSurrogate = (char) i;
                    return;
                } else if (i < 57344) {
                    i = 65536 + ((this.savedHighSurrogate - 55296) * 1024) + (i - 56320);
                    this.savedHighSurrogate = (char) 0;
                }
            }
            this.bout.write("&#x" + Integer.toHexString(i).toUpperCase() + ";");
            return;
        }
        this.bout.write(i);
        this.prev = i;
    }

    private void startWord() {
        closeTag();
        writeWordStart();
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void writeBoolean(boolean z) {
        startWord();
        super.print(z);
        writeWordEnd();
    }

    @Override // gnu.lists.PrintConsumer
    protected void startNumber() {
        startWord();
    }

    @Override // gnu.lists.PrintConsumer
    protected void endNumber() {
        writeWordEnd();
    }

    public void closeTag() {
        if (this.inStartTag && !this.inAttribute) {
            if (this.printIndent >= 0 && this.indentAttributes) {
                endLogicalBlock("");
            }
            this.bout.write(62);
            this.inStartTag = false;
            this.prev = -3;
            return;
        }
        if (this.needXMLdecl) {
            this.bout.write("<?xml version=\"1.0\"?>\n");
            if (this.printIndent >= 0) {
                startLogicalBlock("", "", 2);
            }
            this.needXMLdecl = false;
            this.prev = 62;
        }
    }

    void setIndentMode() {
        Object obj = indentLoc.get(null);
        String string = obj != null ? obj.toString() : null;
        if (string == null) {
            this.printIndent = -1;
            return;
        }
        if (string.equals("pretty")) {
            this.printIndent = 0;
        } else if (string.equals("always") || string.equals("yes")) {
            this.printIndent = 1;
        } else {
            this.printIndent = -1;
        }
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void startDocument() {
        if (this.printXMLdecl) {
            this.needXMLdecl = true;
        }
        setIndentMode();
        this.inDocument = true;
        if (this.printIndent < 0 || this.needXMLdecl) {
            return;
        }
        startLogicalBlock("", "", 2);
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void endDocument() {
        this.inDocument = false;
        if (this.printIndent >= 0) {
            endLogicalBlock("");
        }
        freshLine();
    }

    protected void writeQName(Object obj) {
        if (obj instanceof Symbol) {
            Symbol symbol = (Symbol) obj;
            String prefix = symbol.getPrefix();
            if (prefix != null && prefix.length() > 0) {
                this.bout.write(prefix);
                this.bout.write(58);
            }
            this.bout.write(symbol.getLocalPart());
            return;
        }
        this.bout.write(obj == null ? "{null name}" : (String) obj);
    }

    @Override // gnu.mapping.OutPort, gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void startElement(Object obj) {
        closeTag();
        if (this.elementNesting == 0) {
            if (!this.inDocument) {
                setIndentMode();
            }
            if (this.prev == -7) {
                write(10);
            }
            Object obj2 = doctypeSystem.get(null);
            if (obj2 != null) {
                String string = obj2.toString();
                if (string.length() > 0) {
                    Object obj3 = doctypePublic.get(null);
                    this.bout.write("<!DOCTYPE ");
                    this.bout.write(obj.toString());
                    String string2 = obj3 != null ? obj3.toString() : null;
                    if (string2 != null && string2.length() > 0) {
                        this.bout.write(" PUBLIC \"");
                        this.bout.write(string2);
                        this.bout.write("\" \"");
                    } else {
                        this.bout.write(" SYSTEM \"");
                    }
                    this.bout.write(string);
                    this.bout.write("\">");
                    println();
                }
            }
        }
        if (this.printIndent >= 0) {
            int i = this.prev;
            if (i == -3 || i == -4 || i == -5) {
                writeBreak(this.printIndent > 0 ? 82 : 78);
            }
            startLogicalBlock("", "", 2);
        }
        this.bout.write(60);
        writeQName(obj);
        if (this.printIndent >= 0 && this.indentAttributes) {
            startLogicalBlock("", "", 2);
        }
        Object[] objArr = this.elementNameStack;
        int i2 = this.elementNesting;
        objArr[i2] = obj;
        NamespaceBinding[] namespaceBindingArr = this.namespaceSaveStack;
        this.elementNesting = i2 + 1;
        namespaceBindingArr[i2] = this.namespaceBindings;
        if (obj instanceof XName) {
            NamespaceBinding namespaceBinding = ((XName) obj).namespaceNodes;
            NamespaceBinding namespaceBindingCommonAncestor = NamespaceBinding.commonAncestor(namespaceBinding, this.namespaceBindings);
            NamespaceBinding[] namespaceBindingArr2 = new NamespaceBinding[namespaceBinding == null ? 0 : namespaceBinding.count(namespaceBindingCommonAncestor)];
            boolean z = this.canonicalize;
            int i3 = 0;
            for (NamespaceBinding namespaceBinding2 = namespaceBinding; namespaceBinding2 != namespaceBindingCommonAncestor; namespaceBinding2 = namespaceBinding2.next) {
                namespaceBinding2.getUri();
                String prefix = namespaceBinding2.getPrefix();
                int i4 = i3;
                while (true) {
                    i4--;
                    if (i4 < 0) {
                        break;
                    }
                    NamespaceBinding namespaceBinding3 = namespaceBindingArr2[i4];
                    String prefix2 = namespaceBinding3.getPrefix();
                    if (prefix != prefix2) {
                        if (z) {
                            if (prefix == null || (prefix2 != null && prefix.compareTo(prefix2) <= 0)) {
                                break;
                            } else {
                                namespaceBindingArr2[i4 + 1] = namespaceBinding3;
                            }
                        }
                    }
                }
                namespaceBindingArr2[z ? i4 + 1 : i3] = namespaceBinding2;
                i3++;
            }
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                NamespaceBinding namespaceBinding4 = namespaceBindingArr2[i3];
                String str = namespaceBinding4.prefix;
                String str2 = namespaceBinding4.uri;
                if (str2 != this.namespaceBindings.resolve(str) && (str2 != null || str == null || this.undeclareNamespaces)) {
                    this.bout.write(32);
                    if (str == null) {
                        this.bout.write("xmlns");
                    } else {
                        this.bout.write("xmlns:");
                        this.bout.write(str);
                    }
                    this.bout.write("=\"");
                    this.inAttribute = true;
                    if (str2 != null) {
                        write(str2);
                    }
                    this.inAttribute = false;
                    this.bout.write(34);
                }
            }
            if (this.undeclareNamespaces) {
                for (NamespaceBinding namespaceBinding5 = this.namespaceBindings; namespaceBinding5 != namespaceBindingCommonAncestor; namespaceBinding5 = namespaceBinding5.next) {
                    String str3 = namespaceBinding5.prefix;
                    if (namespaceBinding5.uri != null && namespaceBinding.resolve(str3) == null) {
                        this.bout.write(32);
                        if (str3 == null) {
                            this.bout.write("xmlns");
                        } else {
                            this.bout.write("xmlns:");
                            this.bout.write(str3);
                        }
                        this.bout.write("=\"\"");
                    }
                }
            }
            this.namespaceBindings = namespaceBinding;
        }
        int i5 = this.elementNesting;
        NamespaceBinding[] namespaceBindingArr3 = this.namespaceSaveStack;
        if (i5 >= namespaceBindingArr3.length) {
            NamespaceBinding[] namespaceBindingArr4 = new NamespaceBinding[i5 * 2];
            System.arraycopy(namespaceBindingArr3, 0, namespaceBindingArr4, 0, i5);
            this.namespaceSaveStack = namespaceBindingArr4;
            int i6 = this.elementNesting;
            Object[] objArr2 = new Object[i6 * 2];
            System.arraycopy(this.elementNameStack, 0, objArr2, 0, i6);
            this.elementNameStack = objArr2;
        }
        this.inStartTag = true;
        String htmlTag = getHtmlTag(obj);
        if ("script".equals(htmlTag) || "style".equals(htmlTag)) {
            this.escapeText = false;
        }
    }

    public static boolean isHtmlEmptyElementTag(String str) {
        int iIndexOf = HtmlEmptyTags.indexOf(str);
        return iIndexOf > 0 && HtmlEmptyTags.charAt(iIndexOf + (-1)) == '/' && HtmlEmptyTags.charAt(iIndexOf + str.length()) == '/';
    }

    protected String getHtmlTag(Object obj) {
        if (obj instanceof Symbol) {
            Symbol symbol = (Symbol) obj;
            String namespaceURI = symbol.getNamespaceURI();
            if (namespaceURI == "http://www.w3.org/1999/xhtml" || (this.isHtmlOrXhtml && namespaceURI == "")) {
                return symbol.getLocalPart();
            }
            return null;
        }
        if (this.isHtmlOrXhtml) {
            return obj.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    @Override // gnu.mapping.OutPort, gnu.lists.PrintConsumer, gnu.lists.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void endElement() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xml.XMLPrinter.endElement():void");
    }

    @Override // gnu.mapping.OutPort, gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void startAttribute(Object obj) {
        if (!this.inStartTag && this.strict) {
            error("attribute not in element", "SENR0001");
        }
        if (this.inAttribute) {
            this.bout.write(34);
        }
        this.inAttribute = true;
        this.bout.write(32);
        if (this.printIndent >= 0) {
            writeBreakFill();
        }
        this.bout.write(obj.toString());
        this.bout.write("=\"");
        this.prev = 32;
    }

    @Override // gnu.mapping.OutPort, gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void endAttribute() {
        if (this.inAttribute) {
            if (this.prev != -6) {
                this.bout.write(34);
                this.inAttribute = false;
            }
            this.prev = 32;
        }
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void writeDouble(double d) {
        startWord();
        this.bout.write(formatDouble(d));
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void writeFloat(float f) {
        startWord();
        this.bout.write(formatFloat(f));
    }

    public static String formatDouble(double d) {
        if (Double.isNaN(d)) {
            return "NaN";
        }
        boolean z = d < 0.0d;
        if (Double.isInfinite(d)) {
            return z ? "-INF" : "INF";
        }
        double d2 = z ? -d : d;
        String string = Double.toString(d);
        if ((d2 >= 1000000.0d || d2 < 1.0E-6d) && d2 != 0.0d) {
            return RealNum.toStringScientific(string);
        }
        return formatDecimal(RealNum.toStringDecimal(string));
    }

    public static String formatFloat(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        boolean z = f < 0.0f;
        if (Float.isInfinite(f)) {
            return z ? "-INF" : "INF";
        }
        float f2 = z ? -f : f;
        String string = Float.toString(f);
        if ((f2 >= 1000000.0f || f2 < 1.0E-6d) && f2 != 0.0d) {
            return RealNum.toStringScientific(string);
        }
        return formatDecimal(RealNum.toStringDecimal(string));
    }

    public static String formatDecimal(BigDecimal bigDecimal) {
        return formatDecimal(bigDecimal.toPlainString());
    }

    static String formatDecimal(String str) {
        char cCharAt;
        if (str.indexOf(46) < 0) {
            return str;
        }
        int length = str.length();
        int i = length;
        do {
            i--;
            cCharAt = str.charAt(i);
        } while (cCharAt == '0');
        if (cCharAt != '.') {
            i++;
        }
        return i == length ? str : str.substring(0, i);
    }

    @Override // gnu.mapping.OutPort, java.io.PrintWriter
    public void print(Object obj) {
        if (obj instanceof BigDecimal) {
            obj = formatDecimal((BigDecimal) obj);
        } else if ((obj instanceof Double) || (obj instanceof DFloNum)) {
            obj = formatDouble(((Number) obj).doubleValue());
        } else if (obj instanceof Float) {
            obj = formatFloat(((Float) obj).floatValue());
        }
        write(obj == null ? "(null)" : obj.toString());
    }

    @Override // gnu.lists.PrintConsumer, gnu.lists.Consumer
    public void writeObject(Object obj) {
        if (obj instanceof SeqPosition) {
            this.bout.clearWordEnd();
            SeqPosition seqPosition = (SeqPosition) obj;
            seqPosition.sequence.consumeNext(seqPosition.ipos, this);
            if (seqPosition.sequence instanceof NodeTree) {
                this.prev = 45;
                return;
            }
            return;
        }
        if ((obj instanceof Consumable) && !(obj instanceof UnescapedData)) {
            ((Consumable) obj).consume(this);
            return;
        }
        if (obj instanceof Keyword) {
            startAttribute(((Keyword) obj).getName());
            this.prev = -6;
            return;
        }
        closeTag();
        if (obj instanceof UnescapedData) {
            this.bout.clearWordEnd();
            this.bout.write(((UnescapedData) obj).getData());
            this.prev = 45;
        } else {
            if (obj instanceof Char) {
                Char.print(((Char) obj).intValue(), this);
                return;
            }
            startWord();
            this.prev = 32;
            print(obj);
            writeWordEnd();
            this.prev = -2;
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        if (i2 > 0) {
            closeTag();
            int i4 = i2 + i;
            int i5 = 0;
            while (i < i4) {
                int i6 = i + 1;
                char cCharAt = str.charAt(i);
                if (mustHexEscape(cCharAt) || ((i3 = this.inComment) <= 0 ? cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || (this.inAttribute && (cCharAt == '\"' || cCharAt < ' ')) : cCharAt == '-' || i3 == 2)) {
                    if (i5 > 0) {
                        this.bout.write(str, (i6 - 1) - i5, i5);
                    }
                    write(cCharAt);
                    i5 = 0;
                } else {
                    i5++;
                }
                i = i6;
            }
            if (i5 > 0) {
                this.bout.write(str, i4 - i5, i5);
            }
        }
        this.prev = 45;
    }

    @Override // java.io.PrintWriter, java.io.Writer, gnu.lists.Consumer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i2 > 0) {
            closeTag();
            int i4 = i2 + i;
            int i5 = 0;
            while (i < i4) {
                int i6 = i + 1;
                char c = cArr[i];
                if (mustHexEscape(c) || ((i3 = this.inComment) <= 0 ? c == '<' || c == '>' || c == '&' || (this.inAttribute && (c == '\"' || c < ' ')) : c == '-' || i3 == 2)) {
                    if (i5 > 0) {
                        this.bout.write(cArr, (i6 - 1) - i5, i5);
                    }
                    write(c);
                    i5 = 0;
                } else {
                    i5++;
                }
                i = i6;
            }
            if (i5 > 0) {
                this.bout.write(cArr, i4 - i5, i5);
            }
        }
        this.prev = 45;
    }

    @Override // gnu.lists.PositionConsumer
    public void writePosition(AbstractSequence abstractSequence, int i) {
        abstractSequence.consumeNext(i, this);
    }

    public void beginComment() {
        int i;
        closeTag();
        if (this.printIndent >= 0 && ((i = this.prev) == -3 || i == -4 || i == -5)) {
            writeBreak(this.printIndent > 0 ? 82 : 78);
        }
        this.bout.write("<!--");
        this.inComment = 1;
    }

    public void endComment() {
        this.bout.write("-->");
        this.prev = -5;
        this.inComment = 0;
    }

    public void writeComment(String str) {
        beginComment();
        write(str);
        endComment();
    }

    @Override // gnu.lists.XConsumer
    public void writeComment(char[] cArr, int i, int i2) {
        beginComment();
        write(cArr, i, i2);
        endComment();
    }

    @Override // gnu.lists.XConsumer
    public void writeCDATA(char[] cArr, int i, int i2) {
        if (this.canonicalizeCDATA) {
            write(cArr, i, i2);
            return;
        }
        closeTag();
        this.bout.write("<![CDATA[");
        int i3 = i + i2;
        int i4 = i2;
        int i5 = i;
        while (i < i3 - 2) {
            if (cArr[i] == ']' && cArr[i + 1] == ']') {
                int i6 = i + 2;
                if (cArr[i6] == '>') {
                    if (i > i5) {
                        this.bout.write(cArr, i5, i - i5);
                    }
                    print("]]]><![CDATA[]>");
                    int i7 = i + 3;
                    i4 = i3 - i7;
                    i5 = i7;
                    i = i6;
                }
            }
            i++;
        }
        this.bout.write(cArr, i5, i4);
        this.bout.write("]]>");
        this.prev = 62;
    }

    @Override // gnu.lists.XConsumer
    public void writeProcessingInstruction(String str, char[] cArr, int i, int i2) {
        if ("xml".equals(str)) {
            this.needXMLdecl = false;
        }
        closeTag();
        this.bout.write("<?");
        print(str);
        print(' ');
        this.bout.write(cArr, i, i2);
        this.bout.write("?>");
        this.prev = -7;
    }

    @Override // gnu.lists.PositionConsumer
    public void consume(SeqPosition seqPosition) {
        seqPosition.sequence.consumeNext(seqPosition.ipos, this);
    }

    public void error(String str, String str2) {
        throw new RuntimeException("serialization error: " + str + " [" + str2 + ']');
    }
}
