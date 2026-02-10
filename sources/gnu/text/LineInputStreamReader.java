package gnu.text;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* loaded from: classes.dex */
public class LineInputStreamReader extends LineBufferedReader {
    byte[] barr;
    ByteBuffer bbuf;
    char[] carr;
    CharBuffer cbuf;
    Charset cset;
    CharsetDecoder decoder;
    InputStream istrm;

    public void markStart() throws IOException {
    }

    public void setCharset(Charset charset) {
        this.cset = charset;
        this.decoder = charset.newDecoder();
    }

    public void setCharset(String str) {
        Charset charsetForName = Charset.forName(str);
        Charset charset = this.cset;
        if (charset == null) {
            setCharset(charsetForName);
            return;
        }
        if (charsetForName.equals(charset)) {
            return;
        }
        throw new RuntimeException("encoding " + str + " does not match previous " + this.cset);
    }

    public LineInputStreamReader(InputStream inputStream) {
        super((Reader) null);
        byte[] bArr = new byte[8192];
        this.barr = bArr;
        this.cbuf = null;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.bbuf = byteBufferWrap;
        byteBufferWrap.position(this.barr.length);
        this.istrm = inputStream;
    }

    @Override // gnu.text.LineBufferedReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.in != null) {
            this.in.close();
        }
        this.istrm.close();
    }

    private int fillBytes(int i) throws IOException {
        InputStream inputStream = this.istrm;
        byte[] bArr = this.barr;
        int i2 = inputStream.read(bArr, i, bArr.length - i);
        this.bbuf.position(0);
        this.bbuf.limit(i + (i2 >= 0 ? i2 : 0));
        return i2;
    }

    public void resetStart(int i) throws IOException {
        this.bbuf.position(i);
    }

    public int getByte() throws IOException {
        if (this.bbuf.hasRemaining() || fillBytes(0) > 0) {
            return this.bbuf.get() & 255;
        }
        return -1;
    }

    @Override // gnu.text.LineBufferedReader
    public int fill(int i) throws IOException {
        int iPosition;
        if (this.cset == null) {
            setCharset("UTF-8");
        }
        if (this.buffer != this.carr) {
            this.cbuf = CharBuffer.wrap(this.buffer);
            this.carr = this.buffer;
        }
        this.cbuf.limit(this.pos + i);
        this.cbuf.position(this.pos);
        boolean z = false;
        while (true) {
            CoderResult coderResultDecode = this.decoder.decode(this.bbuf, this.cbuf, false);
            iPosition = this.cbuf.position() - this.pos;
            if (iPosition > 0 || !coderResultDecode.isUnderflow()) {
                break;
            }
            int iRemaining = this.bbuf.remaining();
            if (iRemaining > 0) {
                this.bbuf.compact();
            }
            if (fillBytes(iRemaining) < 0) {
                z = true;
                break;
            }
        }
        if (iPosition == 0 && z) {
            return -1;
        }
        return iPosition;
    }

    @Override // gnu.text.LineBufferedReader, java.io.Reader
    public boolean ready() throws IOException {
        return this.pos < this.limit || this.bbuf.hasRemaining() || this.istrm.available() > 0;
    }
}
