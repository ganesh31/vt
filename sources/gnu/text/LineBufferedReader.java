package gnu.text;

import gnu.bytecode.Access;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes.dex */
public class LineBufferedReader extends Reader {
    public static final int BUFFER_SIZE = 8192;
    private static final int CONVERT_CR = 1;
    private static final int DONT_KEEP_FULL_LINES = 8;
    private static final int PREV_WAS_CR = 4;
    private static final int USER_BUFFER = 2;
    public char[] buffer;
    private int flags;
    int highestPos;
    protected Reader in;
    public int limit;
    protected int lineNumber;
    private int lineStartPos;
    protected int markPos;
    Path path;
    public int pos;
    public char readState = '\n';
    protected int readAheadLimit = 0;

    public void lineStart(boolean z) throws IOException {
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    public char getReadState() {
        return this.readState;
    }

    public void setKeepFullLines(boolean z) {
        if (z) {
            this.flags &= -9;
        } else {
            this.flags |= 8;
        }
    }

    public final boolean getConvertCR() {
        return (this.flags & 1) != 0;
    }

    public final void setConvertCR(boolean z) {
        if (z) {
            this.flags |= 1;
        } else {
            this.flags &= -2;
        }
    }

    public LineBufferedReader(InputStream inputStream) {
        this.in = new InputStreamReader(inputStream);
    }

    public LineBufferedReader(Reader reader) {
        this.in = reader;
    }

    public int fill(int i) throws IOException {
        return this.in.read(this.buffer, this.pos, i);
    }

    private void clearMark() {
        this.readAheadLimit = 0;
        int i = this.lineStartPos;
        int i2 = i >= 0 ? i : 0;
        while (true) {
            i2++;
            if (i2 >= this.pos) {
                return;
            }
            char c = this.buffer[i2 - 1];
            if (c == '\n' || (c == '\r' && (!getConvertCR() || this.buffer[i2] != '\n'))) {
                this.lineNumber++;
                this.lineStartPos = i2;
            }
        }
    }

    public void setBuffer(char[] cArr) throws IOException {
        if (cArr == null) {
            char[] cArr2 = this.buffer;
            if (cArr2 != null) {
                char[] cArr3 = new char[cArr2.length];
                System.arraycopy(cArr2, 0, cArr3, 0, cArr2.length);
                this.buffer = cArr3;
            }
            this.flags &= -3;
            return;
        }
        if (this.limit - this.pos > cArr.length) {
            throw new IOException("setBuffer - too short");
        }
        this.flags |= 2;
        reserve(cArr, 0);
    }

    private void reserve(char[] cArr, int i) throws IOException {
        int i2;
        int i3;
        int i4 = i + this.limit;
        if (i4 <= cArr.length) {
            i2 = 0;
        } else {
            i2 = this.pos;
            int i5 = this.readAheadLimit;
            if (i5 > 0 && (i3 = this.markPos) < i2) {
                if (i2 - i3 > i5 || ((this.flags & 2) != 0 && i4 - i3 > cArr.length)) {
                    clearMark();
                } else {
                    i2 = this.markPos;
                }
            }
            int length = i4 - cArr.length;
            if (length > i2 || (i2 > this.lineStartPos && (this.flags & 8) == 0)) {
                int i6 = this.lineStartPos;
                if (length <= i6 && i2 > i6) {
                    i2 = i6;
                } else if ((this.flags & 2) != 0) {
                    i2 -= (i2 - length) >> 2;
                } else {
                    int i7 = this.lineStartPos;
                    if (i7 >= 0) {
                        i2 = i7;
                    }
                    cArr = new char[cArr.length * 2];
                }
            }
            this.lineStartPos -= i2;
            this.limit -= i2;
            this.markPos -= i2;
            this.pos -= i2;
            this.highestPos -= i2;
        }
        int i8 = this.limit;
        if (i8 > 0) {
            System.arraycopy(this.buffer, i2, cArr, 0, i8);
        }
        this.buffer = cArr;
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        char c;
        int i;
        int i2 = this.pos;
        if (i2 > 0) {
            c = this.buffer[i2 - 1];
        } else if ((this.flags & 4) != 0) {
            c = '\r';
        } else {
            c = this.lineStartPos >= 0 ? '\n' : (char) 0;
        }
        if (c == '\r' || c == '\n') {
            int i3 = this.lineStartPos;
            int i4 = this.pos;
            if (i3 < i4 && (this.readAheadLimit == 0 || i4 <= this.markPos)) {
                this.lineStartPos = this.pos;
                this.lineNumber++;
            }
            boolean z = this.pos < this.highestPos;
            if (c != '\n' || ((i = this.pos) > 1 ? this.buffer[i - 2] != '\r' : (this.flags & 4) == 0)) {
                lineStart(z);
            }
            if (!z) {
                this.highestPos = this.pos + 1;
            }
        }
        int i5 = this.pos;
        int i6 = this.limit;
        if (i5 >= i6) {
            char[] cArr = this.buffer;
            if (cArr == null) {
                this.buffer = new char[8192];
            } else if (i6 == cArr.length) {
                reserve(cArr, 1);
            }
            if (this.pos == 0) {
                if (c == '\r') {
                    this.flags |= 4;
                } else {
                    this.flags &= -5;
                }
            }
            int iFill = fill(this.buffer.length - this.pos);
            if (iFill <= 0) {
                return -1;
            }
            this.limit += iFill;
        }
        char[] cArr2 = this.buffer;
        int i7 = this.pos;
        int i8 = i7 + 1;
        this.pos = i8;
        char c2 = cArr2[i7];
        if (c2 == '\n') {
            if (c == '\r') {
                int i9 = this.lineStartPos;
                if (i9 == i8 - 1) {
                    this.lineNumber--;
                    this.lineStartPos = i9 - 1;
                }
                if (getConvertCR()) {
                    return read();
                }
            }
        } else if (c2 == '\r' && getConvertCR()) {
            return 10;
        }
        return c2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [char, int] */
    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        int i3 = this.pos;
        char c = 0;
        c = 0;
        if (i3 < this.limit) {
            if (i3 > 0) {
                c = this.buffer[i3 - 1];
            } else if ((this.flags & 4) != 0 || this.lineStartPos >= 0) {
                c = 10;
            }
        }
        int i4 = i2;
        while (i4 > 0) {
            int i5 = this.pos;
            int i6 = this.limit;
            if (i5 >= i6 || c == 10 || c == 13) {
                if (this.pos >= this.limit && i4 < i2) {
                    return i2 - i4;
                }
                c = read();
                if (c < 0) {
                    int i7 = i2 - i4;
                    if (i7 <= 0) {
                        return -1;
                    }
                    return i7;
                }
                cArr[i] = (char) c;
                i4--;
                i++;
            } else {
                if (i4 < i6 - i5) {
                    i6 = i5 + i4;
                }
                while (i5 < i6) {
                    c = this.buffer[i5];
                    if (c == 10 || c == 13) {
                        break;
                    }
                    cArr[i] = (char) c;
                    i5++;
                    i++;
                }
                i4 -= i5 - this.pos;
                this.pos = i5;
            }
        }
        return i2;
    }

    public Path getPath() {
        return this.path;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    public String getName() {
        Path path = this.path;
        if (path == null) {
            return null;
        }
        return path.toString();
    }

    public void setName(Object obj) {
        setPath(Path.valueOf(obj));
    }

    public int getLineNumber() {
        int i = this.lineNumber;
        if (this.readAheadLimit == 0) {
            int i2 = this.pos;
            if (i2 <= 0 || i2 <= this.lineStartPos) {
                return i;
            }
            char c = this.buffer[i2 - 1];
            return (c == '\n' || c == '\r') ? i + 1 : i;
        }
        char[] cArr = this.buffer;
        int i3 = this.lineStartPos;
        if (i3 < 0) {
            i3 = 0;
        }
        return i + countLines(cArr, i3, this.pos);
    }

    public void setLineNumber(int i) {
        this.lineNumber += i - getLineNumber();
    }

    public void incrLineNumber(int i, int i2) {
        this.lineNumber += i;
        this.lineStartPos = i2;
    }

    public int getColumnNumber() {
        int i;
        char c;
        int i2 = this.pos;
        if (i2 > 0 && ((c = this.buffer[i2 - 1]) == '\n' || c == '\r')) {
            return 0;
        }
        if (this.readAheadLimit <= 0) {
            return this.pos - this.lineStartPos;
        }
        int i3 = this.lineStartPos;
        int i4 = i3 >= 0 ? i3 : 0;
        int i5 = i4;
        while (true) {
            i = this.pos;
            if (i4 >= i) {
                break;
            }
            int i6 = i4 + 1;
            char c2 = this.buffer[i4];
            if (c2 == '\n' || c2 == '\r') {
                i5 = i6;
            }
            i4 = i6;
        }
        int i7 = i - i5;
        int i8 = this.lineStartPos;
        return i8 < 0 ? i7 - i8 : i7;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i) {
        if (this.readAheadLimit > 0) {
            clearMark();
        }
        this.readAheadLimit = i;
        this.markPos = this.pos;
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        if (this.readAheadLimit <= 0) {
            throw new IOException("mark invalid");
        }
        int i = this.pos;
        if (i > this.highestPos) {
            this.highestPos = i;
        }
        this.pos = this.markPos;
        this.readAheadLimit = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        r7.append(r6.buffer, r0, r1 - r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void readLine(java.lang.StringBuffer r7, char r8) throws java.io.IOException {
        /*
            r6 = this;
        L0:
            int r0 = r6.read()
            if (r0 >= 0) goto L7
            return
        L7:
            int r0 = r6.pos
            int r0 = r0 + (-1)
            r6.pos = r0
        Ld:
            int r1 = r6.pos
            int r2 = r6.limit
            if (r1 >= r2) goto L60
            char[] r2 = r6.buffer
            int r3 = r1 + 1
            r6.pos = r3
            char r1 = r2[r1]
            r2 = 13
            r3 = 10
            if (r1 == r2) goto L23
            if (r1 != r3) goto Ld
        L23:
            char[] r4 = r6.buffer
            int r5 = r6.pos
            int r5 = r5 + (-1)
            int r5 = r5 - r0
            r7.append(r4, r0, r5)
            r0 = 80
            if (r8 != r0) goto L38
            int r7 = r6.pos
            int r7 = r7 + (-1)
            r6.pos = r7
            return
        L38:
            boolean r0 = r6.getConvertCR()
            r4 = 73
            if (r0 != 0) goto L5a
            if (r1 != r3) goto L43
            goto L5a
        L43:
            if (r8 == r4) goto L48
            r7.append(r2)
        L48:
            int r0 = r6.read()
            if (r0 != r3) goto L54
            if (r8 == r4) goto L5f
            r7.append(r3)
            goto L5f
        L54:
            if (r0 < 0) goto L5f
            r6.unread_quick()
            goto L5f
        L5a:
            if (r8 == r4) goto L5f
            r7.append(r3)
        L5f:
            return
        L60:
            char[] r2 = r6.buffer
            int r1 = r1 - r0
            r7.append(r2, r0, r1)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.text.LineBufferedReader.readLine(java.lang.StringBuffer, char):void");
    }

    public String readLine() throws IOException {
        char c;
        int i = read();
        if (i < 0) {
            return null;
        }
        if (i == 13 || i == 10) {
            return "";
        }
        int i2 = this.pos - 1;
        do {
            int i3 = this.pos;
            if (i3 >= this.limit) {
                break;
            }
            char[] cArr = this.buffer;
            this.pos = i3 + 1;
            c = cArr[i3];
            if (c == '\r') {
                break;
            }
        } while (c != '\n');
        int i4 = this.pos - 1;
        if (c != '\n' && !getConvertCR()) {
            int i5 = this.pos;
            if (i5 >= this.limit) {
                this.pos = i5 - 1;
                StringBuffer stringBuffer = new StringBuffer(100);
                stringBuffer.append(this.buffer, i2, this.pos - i2);
                readLine(stringBuffer, Access.INNERCLASS_CONTEXT);
                return stringBuffer.toString();
            }
            if (this.buffer[i5] == '\n') {
                this.pos = i5 + 1;
            }
        }
        return new String(this.buffer, i2, i4 - i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [char] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int skip(int i) throws IOException {
        int i2;
        char c;
        int i3;
        int i4;
        if (i < 0) {
            int i5 = -i;
            while (i5 > 0 && this.pos > 0) {
                unread();
                i5--;
            }
            return i + i5;
        }
        int i6 = this.pos;
        char c2 = 0;
        c2 = 0;
        if (i6 < this.limit) {
            if (i6 > 0) {
                c2 = this.buffer[i6 - 1];
            } else if ((this.flags & 4) != 0 || this.lineStartPos >= 0) {
                i2 = i;
                c = 10;
            }
            i2 = i;
            c = c2;
        } else {
            i2 = i;
            c = c2;
        }
        while (i2 > 0) {
            if (c == 10 || c == 13 || (i3 = this.pos) >= (i4 = this.limit)) {
                c = read();
                if (c < 0) {
                    return i - i2;
                }
                i2--;
            } else {
                if (i2 < i4 - i3) {
                    i4 = i3 + i2;
                }
                while (i3 < i4) {
                    c = this.buffer[i3];
                    if (c == 10 || c == 13) {
                        break;
                    }
                    i3++;
                }
                i2 -= i3 - this.pos;
                this.pos = i3;
            }
        }
        return i;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        return this.pos < this.limit || this.in.ready();
    }

    public final void skip_quick() throws IOException {
        this.pos++;
    }

    public void skip() throws IOException {
        read();
    }

    static int countLines(char[] cArr, int i, int i2) {
        int i3 = 0;
        char c = 0;
        while (i < i2) {
            char c2 = cArr[i];
            if ((c2 == '\n' && c != '\r') || c2 == '\r') {
                i3++;
            }
            i++;
            c = c2;
        }
        return i3;
    }

    public void skipRestOfLine() throws IOException {
        int i;
        do {
            i = read();
            if (i < 0) {
                return;
            }
            if (i == 13) {
                int i2 = read();
                if (i2 < 0 || i2 == 10) {
                    return;
                }
                unread();
                return;
            }
        } while (i != 10);
    }

    public void unread() throws IOException {
        int i = this.pos;
        if (i == 0) {
            throw new IOException("unread too much");
        }
        int i2 = i - 1;
        this.pos = i2;
        char c = this.buffer[i2];
        if (c == '\n' || c == '\r') {
            if (this.pos > 0 && c == '\n' && getConvertCR()) {
                char[] cArr = this.buffer;
                int i3 = this.pos;
                if (cArr[i3 - 1] == '\r') {
                    this.pos = i3 - 1;
                }
            }
            int i4 = this.pos;
            if (i4 < this.lineStartPos) {
                this.lineNumber--;
                while (i4 > 0) {
                    i4--;
                    char c2 = this.buffer[i4];
                    if (c2 == '\r' || c2 == '\n') {
                        i4++;
                        break;
                    }
                }
                this.lineStartPos = i4;
            }
        }
    }

    public void unread_quick() {
        this.pos--;
    }

    public int peek() throws IOException {
        char[] cArr;
        char c;
        int i = this.pos;
        if (i < this.limit && i > 0 && (c = (cArr = this.buffer)[i - 1]) != '\n' && c != '\r') {
            char c2 = cArr[i];
            if (c2 == '\r' && getConvertCR()) {
                return 10;
            }
            return c2;
        }
        int i2 = read();
        if (i2 >= 0) {
            unread_quick();
        }
        return i2;
    }
}
