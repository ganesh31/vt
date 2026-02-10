package gnu.xml;

import com.onesignal.outcomes.OSOutcomeConstants;
import gnu.expr.Keyword;
import gnu.kawa.sax.ContentConsumer;
import gnu.lists.AbstractSequence;
import gnu.lists.CharSeq;
import gnu.lists.Consumer;
import gnu.lists.PositionConsumer;
import gnu.lists.SeqPosition;
import gnu.lists.TreeList;
import gnu.lists.UnescapedData;
import gnu.lists.XConsumer;
import gnu.mapping.Symbol;
import gnu.text.Char;
import gnu.text.LineBufferedReader;
import gnu.text.SourceLocator;
import gnu.text.SourceMessages;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import org.xml.sax.AttributeList;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DocumentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* loaded from: classes.dex */
public class XMLFilter implements DocumentHandler, ContentHandler, SourceLocator, XConsumer, PositionConsumer {
    public static final int COPY_NAMESPACES_INHERIT = 2;
    public static final int COPY_NAMESPACES_PRESERVE = 1;
    private static final int SAW_KEYWORD = 1;
    private static final int SAW_WORD = 2;
    String attrLocalName;
    String attrPrefix;
    Consumer base;
    String currentNamespacePrefix;
    protected int ignoringLevel;
    LineBufferedReader in;
    boolean inStartTag;
    SourceLocator locator;
    MappingInfo[] mappingTable;
    int mappingTableMask;
    private SourceMessages messages;
    boolean mismatchReported;
    NamespaceBinding namespaceBindings;
    protected int nesting;
    public Consumer out;
    protected int stringizingLevel;
    TreeList tlist;
    Object[] workStack;
    public transient int copyNamespacesMode = 1;
    int previous = 0;
    protected int stringizingElementNesting = -1;
    int[] startIndexes = null;
    int attrCount = -1;
    public boolean namespacePrefixes = false;

    public void emitDoctypeDecl(char[] cArr, int i, int i2, int i3, int i4) {
    }

    @Override // gnu.text.SourceLocator, org.xml.sax.Locator
    public String getPublicId() {
        return null;
    }

    @Override // gnu.text.SourceLocator
    public boolean isStableSourceLocation() {
        return false;
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String str) {
    }

    public void setSourceLocator(LineBufferedReader lineBufferedReader) {
        this.in = lineBufferedReader;
        this.locator = this;
    }

    public void setSourceLocator(SourceLocator sourceLocator) {
        this.locator = sourceLocator;
    }

    public void setMessages(SourceMessages sourceMessages) {
        this.messages = sourceMessages;
    }

    public NamespaceBinding findNamespaceBinding(String str, String str2, NamespaceBinding namespaceBinding) {
        NamespaceBinding namespaceBinding2;
        int iHashCode = str2 == null ? 0 : str2.hashCode();
        if (str != null) {
            iHashCode ^= str.hashCode();
        }
        int i = this.mappingTableMask & iHashCode;
        for (MappingInfo mappingInfo = this.mappingTable[i]; mappingInfo != null; mappingInfo = mappingInfo.nextInBucket) {
            if (mappingInfo.tagHash == iHashCode && mappingInfo.prefix == str && (namespaceBinding2 = mappingInfo.namespaces) != null && namespaceBinding2.getNext() == this.namespaceBindings && namespaceBinding2.getPrefix() == str && mappingInfo.uri == str2) {
                return mappingInfo.namespaces;
            }
        }
        MappingInfo mappingInfo2 = new MappingInfo();
        mappingInfo2.nextInBucket = this.mappingTable[i];
        this.mappingTable[i] = mappingInfo2;
        mappingInfo2.tagHash = iHashCode;
        mappingInfo2.prefix = str;
        mappingInfo2.local = str2;
        mappingInfo2.uri = str2;
        if (str2 == "") {
            str2 = null;
        }
        mappingInfo2.namespaces = new NamespaceBinding(str, str2, namespaceBinding);
        return mappingInfo2.namespaces;
    }

    public MappingInfo lookupNamespaceBinding(String str, char[] cArr, int i, int i2, int i3, NamespaceBinding namespaceBinding) {
        NamespaceBinding namespaceBinding2;
        if (str != null) {
            i3 ^= str.hashCode();
        }
        int i4 = this.mappingTableMask & i3;
        for (MappingInfo mappingInfo = this.mappingTable[i4]; mappingInfo != null; mappingInfo = mappingInfo.nextInBucket) {
            if (mappingInfo.tagHash == i3 && mappingInfo.prefix == str && (namespaceBinding2 = mappingInfo.namespaces) != null && namespaceBinding2.getNext() == this.namespaceBindings && namespaceBinding2.getPrefix() == str && MappingInfo.equals(mappingInfo.uri, cArr, i, i2)) {
                return mappingInfo;
            }
        }
        MappingInfo mappingInfo2 = new MappingInfo();
        mappingInfo2.nextInBucket = this.mappingTable[i4];
        this.mappingTable[i4] = mappingInfo2;
        String strIntern = new String(cArr, i, i2).intern();
        mappingInfo2.tagHash = i3;
        mappingInfo2.prefix = str;
        mappingInfo2.local = strIntern;
        mappingInfo2.uri = strIntern;
        if (strIntern == "") {
            strIntern = null;
        }
        mappingInfo2.namespaces = new NamespaceBinding(str, strIntern, namespaceBinding);
        return mappingInfo2;
    }

    @Override // gnu.lists.Consumer
    public void endAttribute() {
        int i;
        int length;
        char[] cArr;
        int i2;
        if (this.attrLocalName == null) {
            return;
        }
        if (this.previous == 1) {
            this.previous = 0;
            return;
        }
        if (this.stringizingElementNesting >= 0) {
            this.ignoringLevel--;
        }
        int i3 = this.stringizingLevel - 1;
        this.stringizingLevel = i3;
        if (i3 == 0) {
            if (this.attrLocalName == OSOutcomeConstants.OUTCOME_ID && this.attrPrefix == "xml") {
                int i4 = this.startIndexes[this.attrCount - 1] + 5;
                int i5 = this.tlist.gapStart;
                char[] cArr2 = this.tlist.data;
                int i6 = i4;
                while (i6 < i5) {
                    int i7 = i6 + 1;
                    char c = cArr2[i6];
                    if ((c & 65535) > 40959 || c == '\t' || c == '\r' || c == '\n' || (c == ' ' && (i7 == i5 || cArr2[i7] == ' '))) {
                        StringBuffer stringBuffer = new StringBuffer();
                        this.tlist.stringValue(i4, i5, stringBuffer);
                        this.tlist.gapStart = i4;
                        this.tlist.write(TextUtils.replaceWhitespace(stringBuffer.toString(), true));
                        break;
                    }
                    i6 = i7;
                }
            }
            this.attrLocalName = null;
            this.attrPrefix = null;
            if (this.currentNamespacePrefix == null || this.namespacePrefixes) {
                this.tlist.endAttribute();
            }
            if (this.currentNamespacePrefix != null) {
                int i8 = this.startIndexes[this.attrCount - 1];
                int i9 = this.tlist.gapStart;
                int i10 = i9 - i8;
                char[] cArr3 = this.tlist.data;
                int i11 = i8;
                int i12 = 0;
                while (true) {
                    if (i11 >= i9) {
                        i = i8;
                        length = i10;
                        cArr = cArr3;
                        i2 = i12;
                        break;
                    }
                    char c2 = cArr3[i11];
                    if ((c2 & 65535) > 40959) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        this.tlist.stringValue(i8, i9, stringBuffer2);
                        int iHashCode = stringBuffer2.hashCode();
                        length = stringBuffer2.length();
                        char[] cArr4 = new char[stringBuffer2.length()];
                        stringBuffer2.getChars(0, length, cArr4, 0);
                        i = 0;
                        i2 = iHashCode;
                        cArr = cArr4;
                        break;
                    }
                    i12 = (i12 * 31) + c2;
                    i11++;
                }
                this.tlist.gapStart = i8;
                String str = this.currentNamespacePrefix;
                this.namespaceBindings = lookupNamespaceBinding(str == "" ? null : str, cArr, i, length, i2, this.namespaceBindings).namespaces;
                this.currentNamespacePrefix = null;
            }
        }
    }

    private String resolve(String str, boolean z) {
        if (z && str == null) {
            return "";
        }
        String strResolve = this.namespaceBindings.resolve(str);
        if (strResolve != null) {
            return strResolve;
        }
        if (str != null) {
            error('e', "unknown namespace prefix '" + str + '\'');
        }
        return "";
    }

    void closeStartTag() throws SAXException {
        boolean z;
        String namespaceURI;
        MappingInfo mappingInfo;
        String str;
        String str2;
        MappingInfo mappingInfo2;
        String localName;
        String namespaceURI2;
        Symbol symbol;
        String strIntern;
        if (this.attrCount < 0 || this.stringizingLevel > 0) {
            return;
        }
        this.inStartTag = false;
        this.previous = 0;
        if (this.attrLocalName != null) {
            endAttribute();
        }
        int i = this.nesting;
        NamespaceBinding namespaceBinding = i == 0 ? NamespaceBinding.predefinedXML : (NamespaceBinding) this.workStack[i - 2];
        NamespaceBinding namespaceBindingFindNamespaceBinding = this.namespaceBindings;
        int i2 = 0;
        while (true) {
            if (i2 > this.attrCount) {
                break;
            }
            Object obj = this.workStack[(this.nesting + i2) - 1];
            if (obj instanceof Symbol) {
                Symbol symbol2 = (Symbol) obj;
                String prefix = symbol2.getPrefix();
                if (prefix == "") {
                    prefix = null;
                }
                String namespaceURI3 = symbol2.getNamespaceURI();
                String str3 = namespaceURI3 != "" ? namespaceURI3 : null;
                if (i2 <= 0 || prefix != null || str3 != null) {
                    NamespaceBinding namespaceBinding2 = namespaceBindingFindNamespaceBinding;
                    boolean z2 = false;
                    while (true) {
                        if (namespaceBinding2 == namespaceBinding) {
                            z2 = true;
                        }
                        if (namespaceBinding2 == null) {
                            if (prefix != null || str3 != null) {
                                namespaceBindingFindNamespaceBinding = findNamespaceBinding(prefix, str3, namespaceBindingFindNamespaceBinding);
                            }
                        } else if (namespaceBinding2.prefix != prefix) {
                            namespaceBinding2 = namespaceBinding2.next;
                        } else if (namespaceBinding2.uri != str3) {
                            if (z2) {
                                namespaceBindingFindNamespaceBinding = findNamespaceBinding(prefix, str3, namespaceBindingFindNamespaceBinding);
                            } else {
                                NamespaceBinding namespaceBinding3 = namespaceBindingFindNamespaceBinding;
                                while (true) {
                                    if (namespaceBinding3 == null) {
                                        int i3 = 1;
                                        while (true) {
                                            strIntern = ("_ns_" + i3).intern();
                                            if (namespaceBindingFindNamespaceBinding.resolve(strIntern) == null) {
                                                break;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    } else {
                                        if (namespaceBinding3.uri == str3) {
                                            strIntern = namespaceBinding3.prefix;
                                            if (namespaceBindingFindNamespaceBinding.resolve(strIntern) == str3) {
                                                break;
                                            }
                                        }
                                        namespaceBinding3 = namespaceBinding3.next;
                                    }
                                }
                                namespaceBindingFindNamespaceBinding = findNamespaceBinding(strIntern, str3, namespaceBindingFindNamespaceBinding);
                                this.workStack[(this.nesting + i2) - 1] = Symbol.make(str3 != null ? str3 : "", symbol2.getLocalName(), strIntern);
                            }
                        }
                    }
                }
            }
            i2++;
        }
        int i4 = 0;
        while (i4 <= this.attrCount) {
            Object obj2 = this.workStack[(this.nesting + i4) - 1];
            boolean z3 = obj2 instanceof MappingInfo;
            if (z3 || this.out == this.tlist) {
                if (z3) {
                    mappingInfo = (MappingInfo) obj2;
                    str = mappingInfo.prefix;
                    str2 = mappingInfo.local;
                    if (i4 <= 0 || !((str == null && str2 == "xmlns") || str == "xmlns")) {
                        namespaceURI = resolve(str, i4 > 0);
                        z = false;
                    } else {
                        namespaceURI = "(namespace-node)";
                        z = true;
                    }
                } else {
                    Symbol symbol3 = (Symbol) obj2;
                    MappingInfo mappingInfoLookupTag = lookupTag(symbol3);
                    String str4 = mappingInfoLookupTag.prefix;
                    String str5 = mappingInfoLookupTag.local;
                    z = false;
                    namespaceURI = symbol3.getNamespaceURI();
                    mappingInfo = mappingInfoLookupTag;
                    str = str4;
                    str2 = str5;
                }
                int i5 = mappingInfo.tagHash;
                int i6 = this.mappingTableMask & i5;
                mappingInfo2 = this.mappingTable[i6];
                while (true) {
                    if (mappingInfo2 == null) {
                        mappingInfo2 = new MappingInfo();
                        mappingInfo2.tagHash = i5;
                        mappingInfo2.prefix = str;
                        mappingInfo2.local = str2;
                        mappingInfo2.nextInBucket = this.mappingTable[i6];
                        this.mappingTable[i6] = mappingInfo2;
                        mappingInfo2.uri = namespaceURI;
                        mappingInfo2.qname = Symbol.make(namespaceURI, str2, str);
                        if (i4 == 0) {
                            mappingInfo2.type = new XName(mappingInfo2.qname, namespaceBindingFindNamespaceBinding);
                            mappingInfo2.namespaces = namespaceBindingFindNamespaceBinding;
                        }
                    } else {
                        if (mappingInfo2.tagHash == i5 && mappingInfo2.local == str2 && mappingInfo2.prefix == str) {
                            if (mappingInfo2.uri == null) {
                                mappingInfo2.uri = namespaceURI;
                                mappingInfo2.qname = Symbol.make(namespaceURI, str2, str);
                            } else if (mappingInfo2.uri != namespaceURI) {
                                continue;
                            } else if (mappingInfo2.qname == null) {
                                mappingInfo2.qname = Symbol.make(namespaceURI, str2, str);
                            }
                            if (i4 == 0) {
                                if (mappingInfo2.namespaces == namespaceBindingFindNamespaceBinding || mappingInfo2.namespaces == null) {
                                    break;
                                }
                            } else {
                                Symbol symbol4 = mappingInfo2.qname;
                                break;
                            }
                        }
                        mappingInfo2 = mappingInfo2.nextInBucket;
                    }
                }
                XName xName = mappingInfo2.type;
                mappingInfo2.namespaces = namespaceBindingFindNamespaceBinding;
                if (xName == null) {
                    mappingInfo2.type = new XName(mappingInfo2.qname, namespaceBindingFindNamespaceBinding);
                }
                this.workStack[(this.nesting + i4) - 1] = mappingInfo2;
                localName = str2;
                namespaceURI2 = namespaceURI;
            } else {
                Symbol symbol5 = (Symbol) obj2;
                namespaceURI2 = symbol5.getNamespaceURI();
                localName = symbol5.getLocalName();
                mappingInfo2 = null;
                z = false;
            }
            for (int i7 = 1; i7 < i4; i7++) {
                Object obj3 = this.workStack[(this.nesting + i7) - 1];
                if (obj3 instanceof Symbol) {
                    symbol = (Symbol) obj3;
                } else if (obj3 instanceof MappingInfo) {
                    symbol = ((MappingInfo) obj3).qname;
                }
                if (localName == symbol.getLocalPart() && namespaceURI2 == symbol.getNamespaceURI()) {
                    Object obj4 = this.workStack[this.nesting - 1];
                    if (obj4 instanceof MappingInfo) {
                        obj4 = ((MappingInfo) obj4).qname;
                    }
                    error('e', duplicateAttributeMessage(symbol, obj4));
                }
            }
            if (this.out == this.tlist) {
                Object obj5 = i4 == 0 ? mappingInfo2.type : mappingInfo2.qname;
                int iFind = mappingInfo2.index;
                if (iFind <= 0 || this.tlist.objects[iFind] != obj5) {
                    iFind = this.tlist.find(obj5);
                    mappingInfo2.index = iFind;
                }
                if (i4 == 0) {
                    TreeList treeList = this.tlist;
                    treeList.setElementName(treeList.gapEnd, iFind);
                } else if (!z || this.namespacePrefixes) {
                    this.tlist.setAttributeName(this.startIndexes[i4 - 1], iFind);
                }
            } else {
                if (mappingInfo2 != null) {
                    obj2 = i4 == 0 ? mappingInfo2.type : mappingInfo2.qname;
                }
                if (i4 == 0) {
                    this.out.startElement(obj2);
                } else if (!z || this.namespacePrefixes) {
                    this.out.startAttribute(obj2);
                    int[] iArr = this.startIndexes;
                    this.tlist.consumeIRange(iArr[i4 - 1] + 5, (i4 < this.attrCount ? iArr[i4] : this.tlist.gapStart) - 1, this.out);
                    this.out.endAttribute();
                }
            }
            i4++;
        }
        Consumer consumer = this.out;
        if (consumer instanceof ContentConsumer) {
            ((ContentConsumer) consumer).endStartTag();
        }
        for (int i8 = 1; i8 <= this.attrCount; i8++) {
            this.workStack[(this.nesting + i8) - 1] = null;
        }
        Consumer consumer2 = this.out;
        TreeList treeList2 = this.tlist;
        if (consumer2 != treeList2) {
            this.base = consumer2;
            treeList2.clear();
        }
        this.attrCount = -1;
    }

    protected boolean checkWriteAtomic() throws SAXException {
        this.previous = 0;
        if (this.ignoringLevel > 0) {
            return false;
        }
        closeStartTag();
        return true;
    }

    @Override // gnu.lists.Consumer
    public void write(int i) {
        if (checkWriteAtomic()) {
            this.base.write(i);
        }
    }

    @Override // gnu.lists.Consumer
    public void writeBoolean(boolean z) {
        if (checkWriteAtomic()) {
            this.base.writeBoolean(z);
        }
    }

    @Override // gnu.lists.Consumer
    public void writeFloat(float f) {
        if (checkWriteAtomic()) {
            this.base.writeFloat(f);
        }
    }

    @Override // gnu.lists.Consumer
    public void writeDouble(double d) {
        if (checkWriteAtomic()) {
            this.base.writeDouble(d);
        }
    }

    @Override // gnu.lists.Consumer
    public void writeInt(int i) {
        if (checkWriteAtomic()) {
            this.base.writeInt(i);
        }
    }

    @Override // gnu.lists.Consumer
    public void writeLong(long j) {
        if (checkWriteAtomic()) {
            this.base.writeLong(j);
        }
    }

    public void writeDocumentUri(Object obj) {
        if (this.nesting == 2) {
            Consumer consumer = this.base;
            if (consumer instanceof TreeList) {
                ((TreeList) consumer).writeDocumentUri(obj);
            }
        }
    }

    @Override // gnu.lists.PositionConsumer
    public void consume(SeqPosition seqPosition) {
        writePosition(seqPosition.sequence, seqPosition.ipos);
    }

    @Override // gnu.lists.PositionConsumer
    public void writePosition(AbstractSequence abstractSequence, int i) {
        if (this.ignoringLevel > 0) {
            return;
        }
        if (this.stringizingLevel > 0 && this.previous == 2) {
            if (this.stringizingElementNesting < 0) {
                write(32);
            }
            this.previous = 0;
        }
        abstractSequence.consumeNext(i, this);
        if (this.stringizingLevel <= 0 || this.stringizingElementNesting >= 0) {
            return;
        }
        this.previous = 2;
    }

    @Override // gnu.lists.Consumer
    public void writeObject(Object obj) {
        if (this.ignoringLevel > 0) {
            return;
        }
        if (obj instanceof SeqPosition) {
            SeqPosition seqPosition = (SeqPosition) obj;
            writePosition(seqPosition.sequence, seqPosition.getPos());
            return;
        }
        if (obj instanceof TreeList) {
            ((TreeList) obj).consume(this);
            return;
        }
        if ((obj instanceof List) && !(obj instanceof CharSeq)) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                writeObject(it.next());
            }
        } else {
            if (obj instanceof Keyword) {
                startAttribute(((Keyword) obj).asSymbol());
                this.previous = 1;
                return;
            }
            closeStartTag();
            if (obj instanceof UnescapedData) {
                this.base.writeObject(obj);
                this.previous = 0;
            } else {
                if (this.previous == 2) {
                    write(32);
                }
                TextUtils.textValue(obj, this);
                this.previous = 2;
            }
        }
    }

    public XMLFilter(Consumer consumer) {
        MappingInfo[] mappingInfoArr = new MappingInfo[128];
        this.mappingTable = mappingInfoArr;
        this.mappingTableMask = mappingInfoArr.length - 1;
        this.base = consumer;
        this.out = consumer;
        if (consumer instanceof NodeTree) {
            this.tlist = (NodeTree) consumer;
        } else {
            this.tlist = new TreeList();
        }
        this.namespaceBindings = NamespaceBinding.predefinedXML;
    }

    @Override // gnu.lists.Consumer
    public void write(char[] cArr, int i, int i2) {
        if (i2 == 0) {
            writeJoiner();
        } else if (checkWriteAtomic()) {
            this.base.write(cArr, i, i2);
        }
    }

    @Override // gnu.lists.Consumer
    public void write(String str) {
        write(str, 0, str.length());
    }

    @Override // gnu.lists.Consumer
    public void write(CharSequence charSequence, int i, int i2) {
        if (i2 == 0) {
            writeJoiner();
        } else if (checkWriteAtomic()) {
            this.base.write(charSequence, i, i2);
        }
    }

    final boolean inElement() {
        int i = this.nesting;
        while (i > 0 && this.workStack[i - 1] == null) {
            i -= 2;
        }
        return i != 0;
    }

    public void linefeedFromParser() {
        if (inElement() && checkWriteAtomic()) {
            this.base.write(10);
        }
    }

    public void textFromParser(char[] cArr, int i, int i2) {
        if (inElement()) {
            if (i2 <= 0 || !checkWriteAtomic()) {
                return;
            }
            this.base.write(cArr, i, i2);
            return;
        }
        for (int i3 = 0; i3 != i2; i3++) {
            if (!Character.isWhitespace(cArr[i + i3])) {
                error('e', "text at document level");
                return;
            }
        }
    }

    protected void writeJoiner() {
        this.previous = 0;
        if (this.ignoringLevel == 0) {
            ((TreeList) this.base).writeJoiner();
        }
    }

    @Override // gnu.lists.XConsumer
    public void writeCDATA(char[] cArr, int i, int i2) {
        if (checkWriteAtomic()) {
            Consumer consumer = this.base;
            if (consumer instanceof XConsumer) {
                ((XConsumer) consumer).writeCDATA(cArr, i, i2);
            } else {
                write(cArr, i, i2);
            }
        }
    }

    protected void startElementCommon() throws SAXException {
        closeStartTag();
        if (this.stringizingLevel == 0) {
            ensureSpaceInWorkStack(this.nesting);
            this.workStack[this.nesting] = this.namespaceBindings;
            this.tlist.startElement(0);
            this.base = this.tlist;
            this.attrCount = 0;
        } else {
            if (this.previous == 2 && this.stringizingElementNesting < 0) {
                write(32);
            }
            this.previous = 0;
            if (this.stringizingElementNesting < 0) {
                this.stringizingElementNesting = this.nesting;
            }
        }
        this.nesting += 2;
    }

    public void emitStartElement(char[] cArr, int i, int i2) throws SAXException {
        closeStartTag();
        MappingInfo mappingInfoLookupTag = lookupTag(cArr, i, i2);
        startElementCommon();
        ensureSpaceInWorkStack(this.nesting - 1);
        this.workStack[this.nesting - 1] = mappingInfoLookupTag;
    }

    @Override // gnu.lists.Consumer
    public void startElement(Object obj) {
        NamespaceBinding namespaceBinding;
        startElementCommon();
        if (this.stringizingLevel == 0) {
            ensureSpaceInWorkStack(this.nesting - 1);
            Object[] objArr = this.workStack;
            int i = this.nesting;
            objArr[i - 1] = obj;
            int i2 = this.copyNamespacesMode;
            if (i2 == 0) {
                this.namespaceBindings = NamespaceBinding.predefinedXML;
                return;
            }
            if (i2 == 1 || i == 2) {
                this.namespaceBindings = obj instanceof XName ? ((XName) obj).getNamespaceNodes() : NamespaceBinding.predefinedXML;
                return;
            }
            int i3 = 2;
            while (true) {
                if (i3 == this.nesting) {
                    namespaceBinding = null;
                    break;
                }
                Object[] objArr2 = this.workStack;
                if (objArr2[i3 + 1] != null) {
                    namespaceBinding = (NamespaceBinding) objArr2[i3];
                    break;
                }
                i3 += 2;
            }
            if (namespaceBinding == null) {
                this.namespaceBindings = obj instanceof XName ? ((XName) obj).getNamespaceNodes() : NamespaceBinding.predefinedXML;
                return;
            }
            if (this.copyNamespacesMode == 2) {
                this.namespaceBindings = namespaceBinding;
                return;
            }
            if (obj instanceof XName) {
                NamespaceBinding namespaceNodes = ((XName) obj).getNamespaceNodes();
                if (NamespaceBinding.commonAncestor(namespaceBinding, namespaceNodes) == namespaceBinding) {
                    this.namespaceBindings = namespaceNodes;
                    return;
                } else {
                    this.namespaceBindings = mergeHelper(namespaceBinding, namespaceNodes);
                    return;
                }
            }
            this.namespaceBindings = namespaceBinding;
        }
    }

    private NamespaceBinding mergeHelper(NamespaceBinding namespaceBinding, NamespaceBinding namespaceBinding2) {
        if (namespaceBinding2 == NamespaceBinding.predefinedXML) {
            return namespaceBinding;
        }
        NamespaceBinding namespaceBindingMergeHelper = mergeHelper(namespaceBinding, namespaceBinding2.next);
        String str = namespaceBinding2.uri;
        if (namespaceBindingMergeHelper == null) {
            if (str == null) {
                return namespaceBindingMergeHelper;
            }
            namespaceBindingMergeHelper = NamespaceBinding.predefinedXML;
        }
        String str2 = namespaceBinding2.prefix;
        String strResolve = namespaceBindingMergeHelper.resolve(str2);
        return (strResolve != null ? !strResolve.equals(str) : str != null) ? findNamespaceBinding(str2, str, namespaceBindingMergeHelper) : namespaceBindingMergeHelper;
    }

    private boolean startAttributeCommon() {
        if (this.stringizingElementNesting >= 0) {
            this.ignoringLevel++;
        }
        int i = this.stringizingLevel;
        this.stringizingLevel = i + 1;
        if (i > 0) {
            return false;
        }
        if (this.attrCount < 0) {
            this.attrCount = 0;
        }
        ensureSpaceInWorkStack(this.nesting + this.attrCount);
        ensureSpaceInStartIndexes(this.attrCount);
        this.startIndexes[this.attrCount] = this.tlist.gapStart;
        this.attrCount++;
        return true;
    }

    @Override // gnu.lists.Consumer
    public void startAttribute(Object obj) {
        this.previous = 0;
        if (obj instanceof Symbol) {
            Symbol symbol = (Symbol) obj;
            String localPart = symbol.getLocalPart();
            this.attrLocalName = localPart;
            this.attrPrefix = symbol.getPrefix();
            String namespaceURI = symbol.getNamespaceURI();
            if (namespaceURI == "http://www.w3.org/2000/xmlns/" || (namespaceURI == "" && localPart == "xmlns")) {
                error('e', "arttribute name cannot be 'xmlns' or in xmlns namespace");
            }
        }
        if (this.nesting == 2 && this.workStack[1] == null) {
            error('e', "attribute not allowed at document level");
        }
        if (this.attrCount < 0 && this.nesting > 0) {
            error('e', "attribute '" + obj + "' follows non-attribute content");
        }
        if (startAttributeCommon()) {
            Object[] objArr = this.workStack;
            int i = this.nesting;
            objArr[(this.attrCount + i) - 1] = obj;
            if (i == 0) {
                this.base.startAttribute(obj);
            } else {
                this.tlist.startAttribute(0);
            }
        }
    }

    public void emitStartAttribute(char[] cArr, int i, int i2) {
        if (this.attrLocalName != null) {
            endAttribute();
        }
        if (startAttributeCommon()) {
            MappingInfo mappingInfoLookupTag = lookupTag(cArr, i, i2);
            this.workStack[(this.nesting + this.attrCount) - 1] = mappingInfoLookupTag;
            String str = mappingInfoLookupTag.prefix;
            String str2 = mappingInfoLookupTag.local;
            this.attrLocalName = str2;
            this.attrPrefix = str;
            if (str != null) {
                if (str == "xmlns") {
                    this.currentNamespacePrefix = str2;
                }
            } else if (str2 == "xmlns" && str == null) {
                this.currentNamespacePrefix = "";
            }
            if (this.currentNamespacePrefix == null || this.namespacePrefixes) {
                this.tlist.startAttribute(0);
            }
        }
    }

    public void emitEndAttributes() throws SAXException {
        if (this.attrLocalName != null) {
            endAttribute();
        }
        closeStartTag();
    }

    public void emitEndElement(char[] cArr, int i, int i2) throws SAXException {
        if (this.attrLocalName != null) {
            error('e', "unclosed attribute");
            endAttribute();
        }
        if (!inElement()) {
            error('e', "unmatched end element");
            return;
        }
        if (cArr != null) {
            MappingInfo mappingInfoLookupTag = lookupTag(cArr, i, i2);
            Object obj = this.workStack[this.nesting - 1];
            if ((obj instanceof MappingInfo) && !this.mismatchReported) {
                MappingInfo mappingInfo = (MappingInfo) obj;
                if (mappingInfoLookupTag.local != mappingInfo.local || mappingInfoLookupTag.prefix != mappingInfo.prefix) {
                    StringBuffer stringBuffer = new StringBuffer("</");
                    stringBuffer.append(cArr, i, i2);
                    stringBuffer.append("> matching <");
                    String str = mappingInfo.prefix;
                    if (str != null) {
                        stringBuffer.append(str);
                        stringBuffer.append(':');
                    }
                    stringBuffer.append(mappingInfo.local);
                    stringBuffer.append(Typography.greater);
                    error('e', stringBuffer.toString());
                    this.mismatchReported = true;
                }
            }
        }
        closeStartTag();
        if (this.nesting <= 0) {
            return;
        }
        endElement();
    }

    @Override // gnu.lists.Consumer
    public void endElement() {
        closeStartTag();
        int i = this.nesting - 2;
        this.nesting = i;
        this.previous = 0;
        if (this.stringizingLevel == 0) {
            Object[] objArr = this.workStack;
            this.namespaceBindings = (NamespaceBinding) objArr[i];
            objArr[i] = null;
            objArr[i + 1] = null;
            this.base.endElement();
            return;
        }
        if (this.stringizingElementNesting == i) {
            this.stringizingElementNesting = -1;
            this.previous = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void emitEntityReference(char[] r7, int r8, int r9) {
        /*
            r6 = this;
            char r0 = r7[r8]
            r1 = 116(0x74, float:1.63E-43)
            r2 = 2
            if (r9 != r2) goto L1b
            int r3 = r8 + 1
            char r3 = r7[r3]
            if (r3 != r1) goto L1b
            r7 = 108(0x6c, float:1.51E-43)
            if (r0 != r7) goto L14
            r7 = 60
            goto L62
        L14:
            r7 = 103(0x67, float:1.44E-43)
            if (r0 != r7) goto L60
            r7 = 62
            goto L62
        L1b:
            r3 = 112(0x70, float:1.57E-43)
            r4 = 97
            r5 = 3
            if (r9 != r5) goto L34
            if (r0 != r4) goto L60
            int r9 = r8 + 1
            char r9 = r7[r9]
            r0 = 109(0x6d, float:1.53E-43)
            if (r9 != r0) goto L60
            int r8 = r8 + r2
            char r7 = r7[r8]
            if (r7 != r3) goto L60
            r7 = 38
            goto L62
        L34:
            r2 = 4
            if (r9 != r2) goto L60
            int r9 = r8 + 1
            char r9 = r7[r9]
            int r2 = r8 + 2
            char r2 = r7[r2]
            int r8 = r8 + r5
            char r7 = r7[r8]
            r8 = 113(0x71, float:1.58E-43)
            r5 = 111(0x6f, float:1.56E-43)
            if (r0 != r8) goto L53
            r8 = 117(0x75, float:1.64E-43)
            if (r9 != r8) goto L53
            if (r2 != r5) goto L53
            if (r7 != r1) goto L53
            r7 = 34
            goto L62
        L53:
            if (r0 != r4) goto L60
            if (r9 != r3) goto L60
            if (r2 != r5) goto L60
            r8 = 115(0x73, float:1.61E-43)
            if (r7 != r8) goto L60
            r7 = 39
            goto L62
        L60:
            r7 = 63
        L62:
            r6.write(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xml.XMLFilter.emitEntityReference(char[], int, int):void");
    }

    public void emitCharacterReference(int i, char[] cArr, int i2, int i3) {
        if (i >= 65536) {
            Char.print(i, this);
        } else {
            write(i);
        }
    }

    protected void checkValidComment(char[] cArr, int i, int i2) {
        boolean z = true;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            }
            boolean z2 = cArr[i + i2] == '-';
            if (z && z2) {
                error('e', "consecutive or final hyphen in XML comment");
                return;
            }
            z = z2;
        }
    }

    @Override // gnu.lists.XConsumer
    public void writeComment(char[] cArr, int i, int i2) {
        checkValidComment(cArr, i, i2);
        commentFromParser(cArr, i, i2);
    }

    public void commentFromParser(char[] cArr, int i, int i2) throws SAXException {
        if (this.stringizingLevel == 0) {
            closeStartTag();
            Consumer consumer = this.base;
            if (consumer instanceof XConsumer) {
                ((XConsumer) consumer).writeComment(cArr, i, i2);
                return;
            }
            return;
        }
        if (this.stringizingElementNesting < 0) {
            this.base.write(cArr, i, i2);
        }
    }

    @Override // gnu.lists.XConsumer
    public void writeProcessingInstruction(String str, char[] cArr, int i, int i2) {
        String strReplaceWhitespace = TextUtils.replaceWhitespace(str, true);
        int i3 = i + i2;
        while (true) {
            i3--;
            if (i3 < i) {
                break;
            }
            char c = cArr[i3];
            while (true) {
                if (c != '>' || i3 - 1 < i) {
                    break;
                }
                c = cArr[i3];
                if (c == '?') {
                    error('e', "'?>' is not allowed in a processing-instruction");
                    break;
                }
            }
        }
        if ("xml".equalsIgnoreCase(strReplaceWhitespace)) {
            error('e', "processing-instruction target may not be 'xml' (ignoring case)");
        }
        if (!XName.isNCName(strReplaceWhitespace)) {
            error('e', "processing-instruction target '" + strReplaceWhitespace + "' is not a valid Name");
        }
        processingInstructionCommon(strReplaceWhitespace, cArr, i, i2);
    }

    void processingInstructionCommon(String str, char[] cArr, int i, int i2) throws SAXException {
        if (this.stringizingLevel == 0) {
            closeStartTag();
            Consumer consumer = this.base;
            if (consumer instanceof XConsumer) {
                ((XConsumer) consumer).writeProcessingInstruction(str, cArr, i, i2);
                return;
            }
            return;
        }
        if (this.stringizingElementNesting < 0) {
            this.base.write(cArr, i, i2);
        }
    }

    public void processingInstructionFromParser(char[] cArr, int i, int i2, int i3, int i4) throws SAXException {
        if (i2 == 3 && !inElement() && cArr[i] == 'x' && cArr[i + 1] == 'm' && cArr[i + 2] == 'l') {
            return;
        }
        processingInstructionCommon(new String(cArr, i, i2), cArr, i3, i4);
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler, gnu.lists.Consumer
    public void startDocument() {
        closeStartTag();
        if (this.stringizingLevel > 0) {
            writeJoiner();
            return;
        }
        if (this.nesting == 0) {
            this.base.startDocument();
        } else {
            writeJoiner();
        }
        ensureSpaceInWorkStack(this.nesting);
        Object[] objArr = this.workStack;
        int i = this.nesting;
        objArr[i] = this.namespaceBindings;
        objArr[i + 1] = null;
        this.nesting = i + 2;
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler, gnu.lists.Consumer
    public void endDocument() {
        if (this.stringizingLevel > 0) {
            writeJoiner();
            return;
        }
        int i = this.nesting - 2;
        this.nesting = i;
        Object[] objArr = this.workStack;
        this.namespaceBindings = (NamespaceBinding) objArr[i];
        objArr[i] = null;
        objArr[i + 1] = null;
        if (i == 0) {
            this.base.endDocument();
        } else {
            writeJoiner();
        }
    }

    @Override // gnu.lists.XConsumer
    public void beginEntity(Object obj) {
        Consumer consumer = this.base;
        if (consumer instanceof XConsumer) {
            ((XConsumer) consumer).beginEntity(obj);
        }
    }

    @Override // gnu.lists.XConsumer
    public void endEntity() {
        Consumer consumer = this.base;
        if (consumer instanceof XConsumer) {
            ((XConsumer) consumer).endEntity();
        }
    }

    @Override // java.lang.Appendable
    public XMLFilter append(char c) {
        write(c);
        return this;
    }

    @Override // java.lang.Appendable
    public XMLFilter append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public XMLFilter append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        write(charSequence, i, i2 - i);
        return this;
    }

    MappingInfo lookupTag(Symbol symbol) {
        String localPart = symbol.getLocalPart();
        String prefix = symbol.getPrefix();
        if (prefix == "") {
            prefix = null;
        }
        String namespaceURI = symbol.getNamespaceURI();
        int iHash = MappingInfo.hash(prefix, localPart);
        int i = this.mappingTableMask & iHash;
        MappingInfo mappingInfo = this.mappingTable[i];
        for (MappingInfo mappingInfo2 = mappingInfo; mappingInfo2 != null; mappingInfo2 = mappingInfo2.nextInBucket) {
            if (symbol == mappingInfo2.qname) {
                return mappingInfo2;
            }
            if (localPart == mappingInfo2.local && mappingInfo2.qname == null && ((namespaceURI == mappingInfo2.uri || mappingInfo2.uri == null) && prefix == mappingInfo2.prefix)) {
                mappingInfo2.uri = namespaceURI;
                mappingInfo2.qname = symbol;
                return mappingInfo2;
            }
        }
        MappingInfo mappingInfo3 = new MappingInfo();
        mappingInfo3.qname = symbol;
        mappingInfo3.prefix = prefix;
        mappingInfo3.uri = namespaceURI;
        mappingInfo3.local = localPart;
        mappingInfo3.tagHash = iHash;
        mappingInfo3.nextInBucket = mappingInfo;
        this.mappingTable[i] = mappingInfo;
        return mappingInfo3;
    }

    MappingInfo lookupTag(char[] cArr, int i, int i2) {
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            char c = cArr[i + i6];
            if (c != ':' || i3 >= 0) {
                i5 = (i5 * 31) + c;
            } else {
                i3 = i6;
                i4 = i5;
                i5 = 0;
            }
        }
        int i7 = i4 ^ i5;
        int i8 = this.mappingTableMask & i7;
        MappingInfo mappingInfo = this.mappingTable[i8];
        for (MappingInfo mappingInfo2 = mappingInfo; mappingInfo2 != null; mappingInfo2 = mappingInfo2.nextInBucket) {
            if (i7 == mappingInfo2.tagHash && mappingInfo2.match(cArr, i, i2)) {
                return mappingInfo2;
            }
        }
        MappingInfo mappingInfo3 = new MappingInfo();
        mappingInfo3.tagHash = i7;
        if (i3 >= 0) {
            mappingInfo3.prefix = new String(cArr, i, i3).intern();
            int i9 = i3 + 1;
            mappingInfo3.local = new String(cArr, i + i9, i2 - i9).intern();
        } else {
            mappingInfo3.prefix = null;
            mappingInfo3.local = new String(cArr, i, i2).intern();
        }
        mappingInfo3.nextInBucket = mappingInfo;
        this.mappingTable[i8] = mappingInfo;
        return mappingInfo3;
    }

    private void ensureSpaceInWorkStack(int i) {
        Object[] objArr = this.workStack;
        if (objArr == null) {
            this.workStack = new Object[20];
        } else if (i >= objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            this.workStack = objArr2;
        }
    }

    private void ensureSpaceInStartIndexes(int i) {
        int[] iArr = this.startIndexes;
        if (iArr == null) {
            this.startIndexes = new int[20];
        } else if (i >= iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.startIndexes = iArr2;
        }
    }

    public static String duplicateAttributeMessage(Symbol symbol, Object obj) {
        StringBuffer stringBuffer = new StringBuffer("duplicate attribute: ");
        String namespaceURI = symbol.getNamespaceURI();
        if (namespaceURI != null && namespaceURI.length() > 0) {
            stringBuffer.append('{');
            stringBuffer.append('}');
            stringBuffer.append(namespaceURI);
        }
        stringBuffer.append(symbol.getLocalPart());
        if (obj != null) {
            stringBuffer.append(" in <");
            stringBuffer.append(obj);
            stringBuffer.append(Typography.greater);
        }
        return stringBuffer.toString();
    }

    public void error(char c, String str) {
        SourceMessages sourceMessages = this.messages;
        if (sourceMessages == null) {
            throw new RuntimeException(str);
        }
        SourceLocator sourceLocator = this.locator;
        if (sourceLocator != null) {
            sourceMessages.error(c, sourceLocator, str);
        } else {
            sourceMessages.error(c, str);
        }
    }

    @Override // gnu.lists.Consumer
    public boolean ignoring() {
        return this.ignoringLevel > 0;
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        if (locator instanceof SourceLocator) {
            this.locator = (SourceLocator) locator;
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        startElement(Symbol.make(str, str2));
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            startAttribute(Symbol.make(attributes.getURI(i), attributes.getLocalName(i)));
            write(attributes.getValue(i));
            endAttribute();
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        endElement();
    }

    @Override // org.xml.sax.DocumentHandler
    public void startElement(String str, AttributeList attributeList) {
        startElement(str.intern());
        int length = attributeList.getLength();
        for (int i = 0; i < length; i++) {
            String strIntern = attributeList.getName(i).intern();
            attributeList.getType(i);
            String value = attributeList.getValue(i);
            startAttribute(strIntern);
            write(value);
            endAttribute();
        }
    }

    @Override // org.xml.sax.DocumentHandler
    public void endElement(String str) throws SAXException {
        endElement();
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) throws SAXException {
        write(cArr, i, i2);
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i, int i2) throws SAXException {
        write(cArr, i, i2);
    }

    @Override // org.xml.sax.DocumentHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        char[] charArray = str2.toCharArray();
        processingInstructionCommon(str, charArray, 0, charArray.length);
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) {
        this.namespaceBindings = findNamespaceBinding(str.intern(), str2.intern(), this.namespaceBindings);
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) {
        this.namespaceBindings = this.namespaceBindings.getNext();
    }

    @Override // gnu.text.SourceLocator, org.xml.sax.Locator
    public String getSystemId() {
        LineBufferedReader lineBufferedReader = this.in;
        if (lineBufferedReader == null) {
            return null;
        }
        return lineBufferedReader.getName();
    }

    @Override // gnu.text.SourceLocator
    public String getFileName() {
        LineBufferedReader lineBufferedReader = this.in;
        if (lineBufferedReader == null) {
            return null;
        }
        return lineBufferedReader.getName();
    }

    @Override // gnu.text.SourceLocator, org.xml.sax.Locator
    public int getLineNumber() {
        int lineNumber;
        LineBufferedReader lineBufferedReader = this.in;
        if (lineBufferedReader != null && (lineNumber = lineBufferedReader.getLineNumber()) >= 0) {
            return lineNumber + 1;
        }
        return -1;
    }

    @Override // gnu.text.SourceLocator, org.xml.sax.Locator
    public int getColumnNumber() {
        int columnNumber;
        LineBufferedReader lineBufferedReader = this.in;
        if (lineBufferedReader == null || (columnNumber = lineBufferedReader.getColumnNumber()) <= 0) {
            return -1;
        }
        return columnNumber;
    }
}
