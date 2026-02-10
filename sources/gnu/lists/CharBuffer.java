package gnu.lists;

import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;

/* loaded from: classes.dex */
public class CharBuffer extends StableVector implements CharSeq, Serializable {
    private FString string;

    public CharBuffer(FString fString) {
        super(fString);
        this.string = fString;
    }

    public CharBuffer(int i) {
        this(new FString(i));
    }

    protected CharBuffer() {
    }

    @Override // gnu.lists.CharSeq, java.lang.CharSequence
    public int length() {
        return size();
    }

    @Override // gnu.lists.CharSeq, java.lang.CharSequence
    public char charAt(int i) {
        if (i >= this.gapStart) {
            i += this.gapEnd - this.gapStart;
        }
        return this.string.charAt(i);
    }

    public int indexOf(int i, int i2) {
        char c;
        char c2;
        if (i >= 65536) {
            c = (char) (((i - 65536) >> 10) + 55296);
            c2 = (char) ((i & 1023) + 56320);
        } else {
            c = (char) i;
            c2 = 0;
        }
        char[] array = getArray();
        int length = this.gapStart;
        if (i2 >= length) {
            i2 += this.gapEnd - this.gapStart;
            length = array.length;
        }
        while (true) {
            if (i2 == length) {
                length = array.length;
                if (i2 >= length) {
                    return -1;
                }
                i2 = this.gapEnd;
            }
            if (array[i2] == c) {
                if (c2 != 0) {
                    int i3 = i2 + 1;
                    if (i3 >= length) {
                        if (this.gapEnd < array.length && array[this.gapEnd] == c2) {
                            break;
                        }
                    } else if (array[i3] == c2) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i2++;
        }
        return i2 > this.gapStart ? i2 - (this.gapEnd - this.gapStart) : i2;
    }

    public int lastIndexOf(int i, int i2) {
        char c;
        int i3;
        if (i >= 65536) {
            c = (char) (((i - 65536) >> 10) + 55296);
            i = (i & 1023) + 56320;
        } else {
            c = 0;
        }
        char c2 = (char) i;
        while (true) {
            i3 = -1;
            i2--;
            if (i2 < 0) {
                break;
            }
            if (charAt(i2) == c2) {
                if (c == 0) {
                    return i2;
                }
                if (i2 > 0) {
                    i3 = i2 - 1;
                    if (charAt(i3) == c) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return i3;
    }

    @Override // gnu.lists.CharSeq
    public void getChars(int i, int i2, char[] cArr, int i3) {
        char[] cArr2 = this.string.data;
        if (i < this.gapStart) {
            int i4 = (i2 < this.gapStart ? i2 : this.gapStart) - i;
            if (i4 > 0) {
                System.arraycopy(cArr2, i, cArr, i3, i4);
                i += i4;
                i3 += i4;
            }
        }
        int i5 = this.gapEnd - this.gapStart;
        int i6 = i + i5;
        int i7 = (i2 + i5) - i6;
        if (i7 > 0) {
            System.arraycopy(cArr2, i6, cArr, i3, i7);
        }
    }

    @Override // gnu.lists.CharSeq
    public void setCharAt(int i, char c) {
        if (i >= this.gapStart) {
            i += this.gapEnd - this.gapStart;
        }
        this.string.setCharAt(i, c);
    }

    public String substring(int i, int i2) {
        int size = size();
        if (i < 0 || i2 < i || i2 > size) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        return new String(getArray(), getSegment(i, i3), i3);
    }

    @Override // gnu.lists.CharSeq, java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        int size = size();
        if (i < 0 || i2 < i || i2 > size) {
            throw new IndexOutOfBoundsException();
        }
        return new SubCharSeq(this, this.base.createPos(i, false), this.base.createPos(i2, true));
    }

    @Override // gnu.lists.CharSeq
    public void fill(int i, int i2, char c) {
        char[] cArr = this.string.data;
        int i3 = this.gapStart < i2 ? this.gapStart : i2;
        while (i < i3) {
            cArr[i] = c;
            i++;
        }
        int i4 = i3 + i2;
        for (int i5 = (this.gapEnd - this.gapStart) + i3; i5 < i4; i5++) {
            cArr[i5] = c;
        }
    }

    @Override // gnu.lists.CharSeq
    public final void fill(char c) {
        char[] cArr = this.string.data;
        int length = cArr.length;
        while (true) {
            length--;
            if (length < this.gapEnd) {
                break;
            } else {
                cArr[length] = c;
            }
        }
        int i = this.gapStart;
        while (true) {
            i--;
            if (i < 0) {
                return;
            } else {
                cArr[i] = c;
            }
        }
    }

    public char[] getArray() {
        return (char[]) this.base.getBuffer();
    }

    public void delete(int i, int i2) {
        int iCreatePos = createPos(i, false);
        removePos(iCreatePos, i2);
        releasePos(iCreatePos);
    }

    public void insert(int i, String str, boolean z) {
        int length = str.length();
        gapReserve(i, length);
        str.getChars(0, length, this.string.data, i);
        this.gapStart += length;
    }

    @Override // gnu.lists.CharSeq
    public void consume(int i, int i2, Consumer consumer) {
        char[] cArr = this.string.data;
        if (i < this.gapStart) {
            int i3 = this.gapStart - i;
            if (i3 > i2) {
                i3 = i2;
            }
            consumer.write(cArr, i, i3);
            i2 -= i3;
            i += i2;
        }
        if (i2 > 0) {
            consumer.write(cArr, i + (this.gapEnd - this.gapStart), i2);
        }
    }

    @Override // gnu.lists.AbstractSequence
    public String toString() {
        int size = size();
        return new String(getArray(), getSegment(0, size), size);
    }

    @Override // gnu.lists.CharSeq
    public void writeTo(int i, int i2, Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            writeTo(i, i2, (Writer) appendable);
        } else {
            appendable.append(this, i, i2 + i);
        }
    }

    @Override // gnu.lists.CharSeq
    public void writeTo(Appendable appendable) throws IOException {
        writeTo(0, size(), appendable);
    }

    public void writeTo(int i, int i2, Writer writer) throws IOException {
        char[] cArr = this.string.data;
        if (i < this.gapStart) {
            int i3 = this.gapStart - i;
            if (i3 > i2) {
                i3 = i2;
            }
            writer.write(cArr, i, i3);
            i2 -= i3;
            i += i2;
        }
        if (i2 > 0) {
            writer.write(cArr, i + (this.gapEnd - this.gapStart), i2);
        }
    }

    public void writeTo(Writer writer) throws IOException {
        char[] cArr = this.string.data;
        writer.write(cArr, 0, this.gapStart);
        writer.write(cArr, this.gapEnd, cArr.length - this.gapEnd);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.lists.CharBuffer.dump():void");
    }
}
