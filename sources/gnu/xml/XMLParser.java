package gnu.xml;

import gnu.lists.Consumer;
import gnu.text.LineBufferedReader;
import gnu.text.LineInputStreamReader;
import gnu.text.Path;
import gnu.text.SourceMessages;
import java.io.IOException;
import java.io.InputStream;
import org.xml.sax.SAXException;

/* loaded from: classes.dex */
public class XMLParser {
    private static final int ATTRIBUTE_SEEN_EQ_STATE = 11;
    private static final int ATTRIBUTE_SEEN_NAME_STATE = 8;
    static final String BAD_ENCODING_SYNTAX = "bad 'encoding' declaration";
    static final String BAD_STANDALONE_SYNTAX = "bad 'standalone' declaration";
    private static final int BEGIN_ELEMENT_STATE = 2;
    private static final int DOCTYPE_NAME_SEEN_STATE = 16;
    private static final int DOCTYPE_SEEN_STATE = 13;
    private static final int END_ELEMENT_STATE = 4;
    private static final int EXPECT_NAME_MODIFIER = 1;
    private static final int EXPECT_RIGHT_STATE = 27;
    private static final int INIT_LEFT_QUEST_STATE = 30;
    private static final int INIT_LEFT_STATE = 34;
    private static final int INIT_STATE = 0;
    private static final int INIT_TEXT_STATE = 31;
    private static final int INVALID_VERSION_DECL = 35;
    private static final int MAYBE_ATTRIBUTE_STATE = 10;
    private static final int PREV_WAS_CR_STATE = 28;
    private static final int SAW_AMP_SHARP_STATE = 26;
    private static final int SAW_AMP_STATE = 25;
    private static final int SAW_ENTITY_REF = 6;
    private static final int SAW_EOF_ERROR = 37;
    private static final int SAW_ERROR = 36;
    private static final int SAW_LEFT_EXCL_MINUS_STATE = 22;
    private static final int SAW_LEFT_EXCL_STATE = 20;
    private static final int SAW_LEFT_QUEST_STATE = 21;
    private static final int SAW_LEFT_SLASH_STATE = 19;
    private static final int SAW_LEFT_STATE = 14;
    private static final int SKIP_SPACES_MODIFIER = 2;
    private static final int TEXT_STATE = 1;

    public static void parse(Object obj, SourceMessages sourceMessages, Consumer consumer) throws SAXException, IOException {
        parse(Path.openInputStream(obj), obj, sourceMessages, consumer);
    }

    public static LineInputStreamReader XMLStreamReader(InputStream inputStream) throws IOException {
        LineInputStreamReader lineInputStreamReader = new LineInputStreamReader(inputStream);
        int i = lineInputStreamReader.getByte();
        int i2 = i < 0 ? -1 : lineInputStreamReader.getByte();
        int i3 = i2 < 0 ? -1 : lineInputStreamReader.getByte();
        if (i == 239 && i2 == 187 && i3 == 191) {
            lineInputStreamReader.resetStart(3);
            lineInputStreamReader.setCharset("UTF-8");
        } else if (i == 255 && i2 == 254 && i3 != 0) {
            lineInputStreamReader.resetStart(2);
            lineInputStreamReader.setCharset("UTF-16LE");
        } else if (i == 254 && i2 == 255 && i3 != 0) {
            lineInputStreamReader.resetStart(2);
            lineInputStreamReader.setCharset("UTF-16BE");
        } else {
            int i4 = i3 >= 0 ? lineInputStreamReader.getByte() : -1;
            if (i == 76 && i2 == 111 && i3 == 167 && i4 == 148) {
                throw new RuntimeException("XMLParser: EBCDIC encodings not supported");
            }
            lineInputStreamReader.resetStart(0);
            if ((i == 60 && ((i2 == 63 && i3 == 120 && i4 == 109) || (i2 == 0 && i3 == 63 && i4 == 0))) || (i == 0 && i2 == 60 && i3 == 0 && i4 == 63)) {
                char[] cArr = lineInputStreamReader.buffer;
                if (cArr == null) {
                    cArr = new char[8192];
                    lineInputStreamReader.buffer = cArr;
                }
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    int i7 = lineInputStreamReader.getByte();
                    if (i7 != 0) {
                        if (i7 < 0) {
                            break;
                        }
                        int i8 = i5 + 1;
                        cArr[i5] = (char) (i7 & 255);
                        if (i6 == 0) {
                            if (i7 == 62) {
                                i5 = i8;
                                break;
                            }
                            if (i7 == 39 || i7 == 34) {
                                i6 = i7;
                            }
                        } else if (i7 == i6) {
                            i6 = 0;
                        }
                        i5 = i8;
                    }
                }
                lineInputStreamReader.pos = 0;
                lineInputStreamReader.limit = i5;
            } else {
                lineInputStreamReader.setCharset("UTF-8");
            }
        }
        lineInputStreamReader.setKeepFullLines(false);
        return lineInputStreamReader;
    }

    public static void parse(InputStream inputStream, Object obj, SourceMessages sourceMessages, Consumer consumer) throws SAXException, IOException {
        LineInputStreamReader lineInputStreamReaderXMLStreamReader = XMLStreamReader(inputStream);
        if (obj != null) {
            lineInputStreamReaderXMLStreamReader.setName(obj);
        }
        parse((LineBufferedReader) lineInputStreamReaderXMLStreamReader, sourceMessages, consumer);
        lineInputStreamReaderXMLStreamReader.close();
    }

    public static void parse(LineBufferedReader lineBufferedReader, SourceMessages sourceMessages, Consumer consumer) throws SAXException, IOException {
        XMLFilter xMLFilter = new XMLFilter(consumer);
        xMLFilter.setMessages(sourceMessages);
        xMLFilter.setSourceLocator(lineBufferedReader);
        xMLFilter.startDocument();
        Path path = lineBufferedReader.getPath();
        if (path != null) {
            xMLFilter.writeDocumentUri(path);
        }
        parse(lineBufferedReader, xMLFilter);
        xMLFilter.endDocument();
    }

    public static void parse(LineBufferedReader lineBufferedReader, SourceMessages sourceMessages, XMLFilter xMLFilter) throws SAXException, IOException {
        xMLFilter.setMessages(sourceMessages);
        xMLFilter.setSourceLocator(lineBufferedReader);
        xMLFilter.startDocument();
        Path path = lineBufferedReader.getPath();
        if (path != null) {
            xMLFilter.writeDocumentUri(path);
        }
        parse(lineBufferedReader, xMLFilter);
        xMLFilter.endDocument();
        lineBufferedReader.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:313:0x040c, code lost:
    
        r5 = r6;
        r3 = r9;
        r1 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0268 A[PHI: r1 r6
      0x0268: PHI (r1v64 char) = 
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v63 char)
      (r1v86 char)
      (r1v86 char)
     binds: [B:140:0x01bf, B:142:0x01c3, B:144:0x01c9, B:146:0x01d1, B:148:0x01d9, B:150:0x01e1, B:152:0x01e9, B:154:0x01ef, B:156:0x01f5, B:699:0x0268, B:700:0x0268] A[DONT_GENERATE, DONT_INLINE]
      0x0268: PHI (r6v45 int) = 
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v44 int)
      (r6v62 int)
      (r6v62 int)
     binds: [B:140:0x01bf, B:142:0x01c3, B:144:0x01c9, B:146:0x01d1, B:148:0x01d9, B:150:0x01e1, B:152:0x01e9, B:154:0x01ef, B:156:0x01f5, B:699:0x0268, B:700:0x0268] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x044f A[LOOP:16: B:280:0x038e->B:332:0x044f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:625:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:631:0x033f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:690:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0456 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void parse(gnu.text.LineBufferedReader r21, gnu.xml.XMLFilter r22) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instructions count: 2010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xml.XMLParser.parse(gnu.text.LineBufferedReader, gnu.xml.XMLFilter):void");
    }
}
