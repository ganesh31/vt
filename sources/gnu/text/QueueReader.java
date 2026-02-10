package gnu.text;

import gnu.lists.CharSeq;
import java.io.Reader;

/* loaded from: classes.dex */
public class QueueReader extends Reader implements Appendable {
    boolean EOFseen;
    char[] buffer;
    int limit;
    int mark;
    int pos;
    int readAheadLimit;

    public void checkAvailable() {
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i) {
        this.readAheadLimit = i;
        this.mark = this.pos;
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        if (this.readAheadLimit > 0) {
            this.pos = this.mark;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void resize(int r6) {
        /*
            r5 = this;
            int r0 = r5.limit
            int r1 = r5.pos
            int r2 = r0 - r1
            int r3 = r5.readAheadLimit
            if (r3 <= 0) goto L12
            int r4 = r5.mark
            int r1 = r1 - r4
            if (r1 > r3) goto L12
            int r2 = r0 - r4
            goto L16
        L12:
            int r0 = r5.pos
            r5.mark = r0
        L16:
            char[] r0 = r5.buffer
            int r1 = r0.length
            int r3 = r2 + r6
            if (r1 >= r3) goto L22
            int r0 = r2 * 2
            int r0 = r0 + r6
            char[] r0 = new char[r0]
        L22:
            char[] r6 = r5.buffer
            int r1 = r5.mark
            r3 = 0
            java.lang.System.arraycopy(r6, r1, r0, r3, r2)
            r5.buffer = r0
            int r6 = r5.pos
            int r0 = r5.mark
            int r6 = r6 - r0
            r5.pos = r6
            r5.mark = r3
            r5.limit = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.text.QueueReader.resize(int):void");
    }

    @Override // java.lang.Appendable
    public QueueReader append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "null";
        }
        return append(charSequence, 0, charSequence.length());
    }

    @Override // java.lang.Appendable
    public synchronized QueueReader append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        int i3 = i2 - i;
        reserveSpace(i3);
        int i4 = this.limit;
        char[] cArr = this.buffer;
        if (charSequence instanceof String) {
            ((String) charSequence).getChars(i, i2, cArr, i4);
        } else if (charSequence instanceof CharSeq) {
            ((CharSeq) charSequence).getChars(i, i2, cArr, i4);
        } else {
            int i5 = i4;
            while (i < i2) {
                cArr[i5] = charSequence.charAt(i);
                i++;
                i5++;
            }
        }
        this.limit = i4 + i3;
        notifyAll();
        return this;
    }

    public void append(char[] cArr) {
        append(cArr, 0, cArr.length);
    }

    public synchronized void append(char[] cArr, int i, int i2) {
        reserveSpace(i2);
        System.arraycopy(cArr, i, this.buffer, this.limit, i2);
        this.limit += i2;
        notifyAll();
    }

    @Override // java.lang.Appendable
    public synchronized QueueReader append(char c) {
        reserveSpace(1);
        char[] cArr = this.buffer;
        int i = this.limit;
        this.limit = i + 1;
        cArr[i] = c;
        notifyAll();
        return this;
    }

    public synchronized void appendEOF() {
        this.EOFseen = true;
    }

    protected void reserveSpace(int i) {
        char[] cArr = this.buffer;
        if (cArr == null) {
            this.buffer = new char[i + 100];
        } else if (cArr.length < this.limit + i) {
            resize(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean ready() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.pos     // Catch: java.lang.Throwable -> L11
            int r1 = r2.limit     // Catch: java.lang.Throwable -> L11
            if (r0 < r1) goto Le
            boolean r0 = r2.EOFseen     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto Lc
            goto Le
        Lc:
            r0 = 0
            goto Lf
        Le:
            r0 = 1
        Lf:
            monitor-exit(r2)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.text.QueueReader.ready():boolean");
    }

    @Override // java.io.Reader
    public synchronized int read() {
        while (this.pos >= this.limit) {
            if (this.EOFseen) {
                return -1;
            }
            checkAvailable();
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
        char[] cArr = this.buffer;
        int i = this.pos;
        this.pos = i + 1;
        return cArr[i];
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        while (this.pos >= this.limit) {
            if (this.EOFseen) {
                return -1;
            }
            checkAvailable();
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
        int i3 = this.limit - this.pos;
        if (i2 > i3) {
            i2 = i3;
        }
        System.arraycopy(this.buffer, this.pos, cArr, i, i2);
        this.pos += i2;
        return i2;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.pos = 0;
        this.limit = 0;
        this.mark = 0;
        this.EOFseen = true;
        this.buffer = null;
    }
}
