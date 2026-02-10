package gnu.text;

import gnu.lists.LList;
import gnu.mapping.ThreadLocation;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes.dex */
public class PrettyWriter extends Writer {
    private static final int BLOCK_PER_LINE_PREFIX_END = -3;
    private static final int BLOCK_PREFIX_LENGTH = -4;
    private static final int BLOCK_SECTION_COLUMN = -2;
    private static final int BLOCK_SECTION_START_LINE = -6;
    private static final int BLOCK_START_COLUMN = -1;
    private static final int BLOCK_SUFFIX_LENGTH = -5;
    private static final int LOGICAL_BLOCK_LENGTH = 6;
    public static final int NEWLINE_FILL = 70;
    public static final int NEWLINE_LINEAR = 78;
    public static final int NEWLINE_LITERAL = 76;
    public static final int NEWLINE_MANDATORY = 82;
    public static final int NEWLINE_MISER = 77;
    public static final int NEWLINE_SPACE = 83;
    static final int QITEM_BASE_SIZE = 2;
    static final int QITEM_BLOCK_END_SIZE = 2;
    static final int QITEM_BLOCK_END_TYPE = 5;
    static final int QITEM_BLOCK_START_BLOCK_END = 4;
    static final int QITEM_BLOCK_START_PREFIX = 5;
    static final int QITEM_BLOCK_START_SIZE = 7;
    static final int QITEM_BLOCK_START_SUFFIX = 6;
    static final int QITEM_BLOCK_START_TYPE = 4;
    static final int QITEM_INDENTATION_AMOUNT = 3;
    static final char QITEM_INDENTATION_BLOCK = 'B';
    static final char QITEM_INDENTATION_CURRENT = 'C';
    static final int QITEM_INDENTATION_KIND = 2;
    static final int QITEM_INDENTATION_SIZE = 4;
    static final int QITEM_INDENTATION_TYPE = 3;
    static final int QITEM_NEWLINE_KIND = 4;
    static final int QITEM_NEWLINE_SIZE = 5;
    static final int QITEM_NEWLINE_TYPE = 2;
    static final int QITEM_NOP_TYPE = 0;
    static final int QITEM_POSN = 1;
    static final int QITEM_SECTION_START_DEPTH = 2;
    static final int QITEM_SECTION_START_SECTION_END = 3;
    static final int QITEM_SECTION_START_SIZE = 4;
    static final int QITEM_TAB_COLINC = 4;
    static final int QITEM_TAB_COLNUM = 3;
    static final int QITEM_TAB_FLAGS = 2;
    static final int QITEM_TAB_IS_RELATIVE = 2;
    static final int QITEM_TAB_IS_SECTION = 1;
    static final int QITEM_TAB_SIZE = 5;
    static final int QITEM_TAB_TYPE = 6;
    static final int QITEM_TYPE_AND_SIZE = 0;
    static final int QUEUE_INIT_ALLOC_SIZE = 300;
    int blockDepth;
    int[] blocks;
    public char[] buffer;
    public int bufferFillPointer;
    int bufferOffset;
    int bufferStartColumn;
    int currentBlock;
    int lineLength;
    int lineNumber;
    int miserWidth;
    protected Writer out;
    public int pendingBlocksCount;
    char[] prefix;
    int prettyPrintingMode;
    int[] queueInts;
    int queueSize;
    String[] queueStrings;
    int queueTail;
    char[] suffix;
    boolean wordEndSeen;
    public static ThreadLocation lineLengthLoc = new ThreadLocation("line-length");
    public static ThreadLocation miserWidthLoc = new ThreadLocation("miser-width");
    public static ThreadLocation indentLoc = new ThreadLocation("indent");
    public static int initialBufferSize = 126;

    private static int enoughSpace(int i, int i2) {
        int i3 = i * 2;
        int i4 = i + ((i2 * 5) >> 2);
        return i3 > i4 ? i3 : i4;
    }

    int getMaxLines() {
        return -1;
    }

    public void lineAbbreviationHappened() {
    }

    boolean printReadably() {
        return true;
    }

    public PrettyWriter(Writer writer) {
        this.lineLength = 80;
        this.miserWidth = 40;
        int i = initialBufferSize;
        this.buffer = new char[i];
        this.blocks = new int[60];
        this.blockDepth = 6;
        this.prefix = new char[i];
        this.suffix = new char[i];
        this.queueInts = new int[QUEUE_INIT_ALLOC_SIZE];
        this.queueStrings = new String[QUEUE_INIT_ALLOC_SIZE];
        this.currentBlock = -1;
        this.out = writer;
        this.prettyPrintingMode = 1;
    }

    public PrettyWriter(Writer writer, int i) {
        this.lineLength = 80;
        this.miserWidth = 40;
        int i2 = initialBufferSize;
        this.buffer = new char[i2];
        this.blocks = new int[60];
        this.blockDepth = 6;
        this.prefix = new char[i2];
        this.suffix = new char[i2];
        this.queueInts = new int[QUEUE_INIT_ALLOC_SIZE];
        this.queueStrings = new String[QUEUE_INIT_ALLOC_SIZE];
        this.currentBlock = -1;
        this.out = writer;
        this.lineLength = i;
        this.prettyPrintingMode = i <= 1 ? 0 : 1;
    }

    public PrettyWriter(Writer writer, boolean z) {
        this.lineLength = 80;
        this.miserWidth = 40;
        int i = initialBufferSize;
        this.buffer = new char[i];
        this.blocks = new int[60];
        this.blockDepth = 6;
        this.prefix = new char[i];
        this.suffix = new char[i];
        this.queueInts = new int[QUEUE_INIT_ALLOC_SIZE];
        this.queueStrings = new String[QUEUE_INIT_ALLOC_SIZE];
        this.currentBlock = -1;
        this.out = writer;
        this.prettyPrintingMode = z ? 1 : 0;
    }

    public void setPrettyPrintingMode(int i) {
        this.prettyPrintingMode = i;
    }

    public int getPrettyPrintingMode() {
        return this.prettyPrintingMode;
    }

    public boolean isPrettyPrinting() {
        return this.prettyPrintingMode > 0;
    }

    public void setPrettyPrinting(boolean z) {
        this.prettyPrintingMode = !z ? 1 : 0;
    }

    private int indexPosn(int i) {
        return i + this.bufferOffset;
    }

    private int posnIndex(int i) {
        return i - this.bufferOffset;
    }

    private int posnColumn(int i) {
        return indexColumn(posnIndex(i));
    }

    private int getQueueType(int i) {
        return this.queueInts[i] & 255;
    }

    private int getQueueSize(int i) {
        return this.queueInts[i] >> 16;
    }

    private int getSectionColumn() {
        return this.blocks[this.blockDepth - 2];
    }

    private int getStartColumn() {
        return this.blocks[this.blockDepth - 1];
    }

    private int getPerLinePrefixEnd() {
        return this.blocks[this.blockDepth - 3];
    }

    private int getPrefixLength() {
        return this.blocks[this.blockDepth - 4];
    }

    private int getSuffixLength() {
        return this.blocks[this.blockDepth - 5];
    }

    private int getSectionStartLine() {
        return this.blocks[this.blockDepth - 6];
    }

    public void writeWordEnd() {
        this.wordEndSeen = true;
    }

    public void writeWordStart() {
        if (this.wordEndSeen) {
            write(32);
        }
        this.wordEndSeen = false;
    }

    public void clearWordEnd() {
        this.wordEndSeen = false;
    }

    @Override // java.io.Writer
    public void write(int i) {
        this.wordEndSeen = false;
        if (i == 10 && this.prettyPrintingMode > 0) {
            enqueueNewline(76);
            return;
        }
        ensureSpaceInBuffer(1);
        int i2 = this.bufferFillPointer;
        this.buffer[i2] = (char) i;
        this.bufferFillPointer = i2 + 1;
        if (i != 32 || this.prettyPrintingMode <= 1 || this.currentBlock >= 0) {
            return;
        }
        enqueueNewline(83);
    }

    @Override // java.io.Writer
    public void write(String str) {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        this.wordEndSeen = false;
        while (i2 > 0) {
            int iEnsureSpaceInBuffer = ensureSpaceInBuffer(i2);
            if (i2 <= iEnsureSpaceInBuffer) {
                iEnsureSpaceInBuffer = i2;
            }
            int i4 = this.bufferFillPointer;
            i2 -= iEnsureSpaceInBuffer;
            while (true) {
                iEnsureSpaceInBuffer--;
                if (iEnsureSpaceInBuffer >= 0) {
                    int i5 = i + 1;
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\n' && this.prettyPrintingMode > 0) {
                        this.bufferFillPointer = i4;
                        enqueueNewline(76);
                        i3 = this.bufferFillPointer;
                    } else {
                        int i6 = i4 + 1;
                        this.buffer[i4] = cCharAt;
                        if (cCharAt != ' ' || this.prettyPrintingMode <= 1 || this.currentBlock >= 0) {
                            i4 = i6;
                            i = i5;
                        } else {
                            this.bufferFillPointer = i6;
                            enqueueNewline(83);
                            i3 = this.bufferFillPointer;
                        }
                    }
                    i4 = i3;
                    i = i5;
                }
            }
            this.bufferFillPointer = i4;
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        char c;
        this.wordEndSeen = false;
        int i3 = i + i2;
        while (i2 > 0) {
            for (int i4 = i; i4 < i3; i4++) {
                if (this.prettyPrintingMode > 0 && ((c = cArr[i4]) == '\n' || (c == ' ' && this.currentBlock < 0))) {
                    write(cArr, i, i4 - i);
                    write(c);
                    i = i4 + 1;
                    i2 = i3 - i;
                    break;
                }
            }
            do {
                int iEnsureSpaceInBuffer = ensureSpaceInBuffer(i2);
                if (iEnsureSpaceInBuffer >= i2) {
                    iEnsureSpaceInBuffer = i2;
                }
                int i5 = this.bufferFillPointer;
                int i6 = i5 + iEnsureSpaceInBuffer;
                while (i5 < i6) {
                    this.buffer[i5] = cArr[i];
                    i5++;
                    i++;
                }
                this.bufferFillPointer = i6;
                i2 -= iEnsureSpaceInBuffer;
            } while (i2 != 0);
        }
    }

    private void pushLogicalBlock(int i, int i2, int i3, int i4, int i5) {
        int i6 = this.blockDepth;
        int i7 = i6 + 6;
        int[] iArr = this.blocks;
        if (i7 >= iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.blocks = iArr2;
        }
        this.blockDepth = i7;
        int[] iArr3 = this.blocks;
        iArr3[i7 - 1] = i;
        iArr3[i7 - 2] = i;
        iArr3[i7 - 3] = i2;
        iArr3[i7 - 4] = i3;
        iArr3[i7 - 5] = i4;
        iArr3[i7 - 6] = i5;
    }

    void reallyStartLogicalBlock(int i, String str, String str2) {
        int perLinePrefixEnd = getPerLinePrefixEnd();
        int prefixLength = getPrefixLength();
        int suffixLength = getSuffixLength();
        pushLogicalBlock(i, perLinePrefixEnd, prefixLength, suffixLength, this.lineNumber);
        setIndentation(i);
        if (str != null) {
            this.blocks[this.blockDepth - 3] = i;
            int length = str.length();
            str.getChars(0, length, this.suffix, i - length);
        }
        if (str2 != null) {
            char[] cArr = this.suffix;
            int length2 = cArr.length;
            int length3 = str2.length();
            int i2 = suffixLength + length3;
            if (i2 > length2) {
                int iEnoughSpace = enoughSpace(length2, length3);
                char[] cArr2 = new char[iEnoughSpace];
                this.suffix = cArr2;
                System.arraycopy(cArr, length2 - suffixLength, cArr2, iEnoughSpace - suffixLength, suffixLength);
                length2 = iEnoughSpace;
            }
            str2.getChars(0, length3, cArr, length2 - i2);
            this.blocks[this.blockDepth - 5] = i2;
        }
    }

    int enqueueTab(int i, int i2, int i3) {
        int iEnqueue = enqueue(6, 5);
        int[] iArr = this.queueInts;
        iArr[iEnqueue + 2] = i;
        iArr[iEnqueue + 3] = i2;
        iArr[iEnqueue + 4] = i3;
        return iEnqueue;
    }

    public void setIndentation(int i) {
        char[] cArr = this.prefix;
        int length = cArr.length;
        int prefixLength = getPrefixLength();
        int perLinePrefixEnd = getPerLinePrefixEnd();
        if (perLinePrefixEnd > i) {
            i = perLinePrefixEnd;
        }
        if (i > length) {
            cArr = new char[enoughSpace(length, i - length)];
            System.arraycopy(this.prefix, 0, cArr, 0, prefixLength);
            this.prefix = cArr;
        }
        if (i > prefixLength) {
            while (prefixLength < i) {
                cArr[prefixLength] = ' ';
                prefixLength++;
            }
        }
        this.blocks[this.blockDepth - 4] = i;
    }

    void reallyEndLogicalBlock() {
        int prefixLength = getPrefixLength();
        this.blockDepth -= 6;
        int prefixLength2 = getPrefixLength();
        if (prefixLength2 > prefixLength) {
            while (prefixLength < prefixLength2) {
                this.prefix[prefixLength] = ' ';
                prefixLength++;
            }
        }
    }

    public int enqueue(int i, int i2) {
        int length = this.queueInts.length;
        int i3 = (length - this.queueTail) - this.queueSize;
        if (i3 > 0 && i2 > i3) {
            enqueue(0, i3);
        }
        if (this.queueSize + i2 > length) {
            int iEnoughSpace = enoughSpace(length, i2);
            int[] iArr = new int[iEnoughSpace];
            String[] strArr = new String[iEnoughSpace];
            int i4 = (this.queueTail + this.queueSize) - length;
            if (i4 > 0) {
                System.arraycopy(this.queueInts, 0, iArr, 0, i4);
                System.arraycopy(this.queueStrings, 0, strArr, 0, i4);
            }
            int i5 = this.queueTail;
            int i6 = length - i5;
            int i7 = iEnoughSpace - length;
            System.arraycopy(this.queueInts, i5, iArr, i5 + i7, i6);
            String[] strArr2 = this.queueStrings;
            int i8 = this.queueTail;
            System.arraycopy(strArr2, i8, strArr, i8 + i7, i6);
            this.queueInts = iArr;
            this.queueStrings = strArr;
            int i9 = this.currentBlock;
            if (i9 >= this.queueTail) {
                this.currentBlock = i9 + i7;
            }
            this.queueTail += i7;
        }
        int length2 = this.queueTail + this.queueSize;
        int[] iArr2 = this.queueInts;
        if (length2 >= iArr2.length) {
            length2 -= iArr2.length;
        }
        int[] iArr3 = this.queueInts;
        iArr3[length2 + 0] = i | (i2 << 16);
        if (i2 > 1) {
            iArr3[length2 + 1] = indexPosn(this.bufferFillPointer);
        }
        this.queueSize += i2;
        return length2;
    }

    public void enqueueNewline(int i) {
        this.wordEndSeen = false;
        int i2 = this.pendingBlocksCount;
        int iEnqueue = enqueue(2, 5);
        int[] iArr = this.queueInts;
        iArr[iEnqueue + 4] = i;
        iArr[iEnqueue + 2] = this.pendingBlocksCount;
        iArr[iEnqueue + 3] = 0;
        int i3 = this.queueTail;
        int i4 = this.queueSize;
        while (i4 > 0) {
            if (i3 == this.queueInts.length) {
                i3 = 0;
            }
            if (i3 == iEnqueue) {
                break;
            }
            int queueType = getQueueType(i3);
            if (queueType == 2 || queueType == 4) {
                int[] iArr2 = this.queueInts;
                int i5 = i3 + 3;
                if (iArr2[i5] == 0 && i2 <= iArr2[i3 + 2]) {
                    int length = iEnqueue - i3;
                    if (length < 0) {
                        length += iArr2.length;
                    }
                    this.queueInts[i5] = length;
                }
            }
            int queueSize = getQueueSize(i3);
            i4 -= queueSize;
            i3 += queueSize;
        }
        maybeOutput(i == 76 || i == 82, false);
    }

    public final void writeBreak(int i) {
        if (this.prettyPrintingMode > 0) {
            enqueueNewline(i);
        }
    }

    public int enqueueIndent(char c, int i) {
        int iEnqueue = enqueue(3, 4);
        int[] iArr = this.queueInts;
        iArr[iEnqueue + 2] = c;
        iArr[iEnqueue + 3] = i;
        return iEnqueue;
    }

    public void addIndentation(int i, boolean z) {
        if (this.prettyPrintingMode > 0) {
            enqueueIndent(z ? 'C' : QITEM_INDENTATION_BLOCK, i);
        }
    }

    public void startLogicalBlock(String str, boolean z, String str2) {
        int length;
        if (this.queueSize == 0 && this.bufferFillPointer == 0) {
            Object obj = lineLengthLoc.get(null);
            if (obj == null) {
                this.lineLength = 80;
            } else {
                this.lineLength = Integer.parseInt(obj.toString());
            }
            Object obj2 = miserWidthLoc.get(null);
            if (obj2 == null || obj2 == Boolean.FALSE || obj2 == LList.Empty) {
                this.miserWidth = -1;
            } else {
                this.miserWidth = Integer.parseInt(obj2.toString());
            }
            indentLoc.get(null);
        }
        if (str != null) {
            write(str);
        }
        if (this.prettyPrintingMode == 0) {
            return;
        }
        int iEnqueue = enqueue(4, 7);
        this.queueInts[iEnqueue + 2] = this.pendingBlocksCount;
        String[] strArr = this.queueStrings;
        int i = iEnqueue + 5;
        if (!z) {
            str = null;
        }
        strArr[i] = str;
        this.queueStrings[iEnqueue + 6] = str2;
        this.pendingBlocksCount++;
        int i2 = this.currentBlock;
        if (i2 < 0) {
            length = 0;
        } else {
            length = i2 - iEnqueue;
            if (length > 0) {
                length -= this.queueInts.length;
            }
        }
        int[] iArr = this.queueInts;
        iArr[iEnqueue + 4] = length;
        iArr[iEnqueue + 3] = 0;
        this.currentBlock = iEnqueue;
    }

    public void endLogicalBlock() {
        int iEnqueue = enqueue(5, 2);
        this.pendingBlocksCount--;
        int i = this.currentBlock;
        if (i < 0) {
            int[] iArr = this.blocks;
            int i2 = iArr[this.blockDepth - 5];
            int i3 = iArr[(r1 - 6) - 5];
            if (i2 > i3) {
                char[] cArr = this.suffix;
                write(cArr, cArr.length - i2, i2 - i3);
            }
            this.currentBlock = -1;
            return;
        }
        int[] iArr2 = this.queueInts;
        int i4 = i + 4;
        int i5 = iArr2[i4];
        if (i5 == 0) {
            this.currentBlock = -1;
        } else {
            int length = this.queueTail - i;
            if (length > 0) {
                length -= iArr2.length;
            }
            if (i5 < length) {
                this.currentBlock = -1;
            } else {
                int length2 = i5 + i;
                if (length2 < 0) {
                    length2 += this.queueInts.length;
                }
                this.currentBlock = length2;
            }
        }
        String str = this.queueStrings[i + 6];
        if (str != null) {
            write(str);
        }
        int length3 = iEnqueue - i;
        if (length3 < 0) {
            length3 += this.queueInts.length;
        }
        this.queueInts[i4] = length3;
    }

    public void endLogicalBlock(String str) {
        if (this.prettyPrintingMode > 0) {
            endLogicalBlock();
        } else if (str != null) {
            write(str);
        }
    }

    int computeTabSize(int i, int i2, int i3) {
        int i4;
        int i5 = this.queueInts[i + 2];
        boolean z = (i5 & 1) != 0;
        boolean z2 = (i5 & 2) != 0;
        if (!z) {
            i2 = 0;
        }
        int[] iArr = this.queueInts;
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        return z2 ? (i7 <= 1 || (i4 = (i3 + i6) % i7) == 0) ? i6 : i6 + i4 : i3 <= i6 + i2 ? (i2 + i3) - i3 : i7 - ((i3 - i2) % i7);
    }

    int indexColumn(int i) {
        int iComputeTabSize = this.bufferStartColumn;
        int sectionColumn = getSectionColumn();
        int iIndexPosn = indexPosn(i);
        int i2 = this.queueTail;
        int i3 = this.queueSize;
        while (i3 > 0) {
            if (i2 >= this.queueInts.length) {
                i2 = 0;
            }
            int queueType = getQueueType(i2);
            if (queueType != 0) {
                int i4 = i2 + 1;
                int i5 = this.queueInts[i4];
                if (i5 >= iIndexPosn) {
                    break;
                }
                if (queueType == 6) {
                    iComputeTabSize += computeTabSize(i2, sectionColumn, posnIndex(i5) + iComputeTabSize);
                } else if (queueType == 2 || queueType == 4) {
                    sectionColumn = posnIndex(this.queueInts[i4]) + iComputeTabSize;
                }
            }
            int queueSize = getQueueSize(i2);
            i3 -= queueSize;
            i2 += queueSize;
        }
        return iComputeTabSize + i;
    }

    void expandTabs(int i) {
        char[] cArr;
        int i2;
        int i3;
        int i4 = this.bufferStartColumn;
        int sectionColumn = getSectionColumn();
        int i5 = this.queueTail;
        int i6 = this.queueSize;
        int i7 = 6;
        int i8 = this.pendingBlocksCount * 6;
        int i9 = 0;
        int i10 = 0;
        while (i6 > 0) {
            if (i5 == this.queueInts.length) {
                i2 = i;
                i5 = 0;
            } else {
                i2 = i;
            }
            if (i5 == i2) {
                break;
            }
            if (getQueueType(i5) == i7) {
                int iPosnIndex = posnIndex(this.queueInts[i5 + 1]);
                int iComputeTabSize = computeTabSize(i5, sectionColumn, i4 + iPosnIndex);
                if (iComputeTabSize != 0) {
                    int i11 = (i9 * 2) + i8;
                    int i12 = i11 + 1;
                    int[] iArr = this.blocks;
                    if (i12 >= iArr.length) {
                        int[] iArr2 = new int[iArr.length * 2];
                        i3 = sectionColumn;
                        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                        this.blocks = iArr2;
                    } else {
                        i3 = sectionColumn;
                    }
                    int[] iArr3 = this.blocks;
                    iArr3[i11] = iPosnIndex;
                    iArr3[i12] = iComputeTabSize;
                    i9++;
                    i10 += iComputeTabSize;
                    i4 += iComputeTabSize;
                } else {
                    i3 = sectionColumn;
                }
            } else {
                i3 = sectionColumn;
                if (i5 == 2 || i5 == 4) {
                    sectionColumn = posnIndex(this.queueInts[i5 + 1]) + i4;
                }
                int queueSize = getQueueSize(i5);
                i6 -= queueSize;
                i5 += queueSize;
                i7 = 6;
            }
            sectionColumn = i3;
            int queueSize2 = getQueueSize(i5);
            i6 -= queueSize2;
            i5 += queueSize2;
            i7 = 6;
        }
        if (i9 > 0) {
            int i13 = this.bufferFillPointer;
            int i14 = i13 + i10;
            char[] cArr2 = this.buffer;
            if (i14 > cArr2.length) {
                cArr = new char[enoughSpace(i13, i10)];
                this.buffer = cArr;
            } else {
                cArr = cArr2;
            }
            this.bufferFillPointer = i14;
            this.bufferOffset -= i10;
            while (true) {
                i9--;
                if (i9 < 0) {
                    break;
                }
                int[] iArr4 = this.blocks;
                int i15 = (i9 * 2) + i8;
                int i16 = iArr4[i15];
                int i17 = iArr4[i15 + 1];
                int i18 = i16 + i10;
                System.arraycopy(cArr2, i16, cArr, i18, i13 - i16);
                for (int i19 = i18 - i17; i19 < i18; i19++) {
                    cArr[i19] = ' ';
                }
                i10 -= i17;
                i13 = i16;
            }
            if (cArr != cArr2) {
                System.arraycopy(cArr2, 0, cArr, 0, i13);
            }
        }
    }

    int ensureSpaceInBuffer(int i) throws IOException {
        char[] cArr = this.buffer;
        int length = cArr.length;
        int i2 = this.bufferFillPointer;
        int i3 = length - i2;
        if (i3 > 0) {
            return i3;
        }
        if (this.prettyPrintingMode > 0 && i2 > this.lineLength) {
            if (!maybeOutput(false, false)) {
                outputPartialLine();
            }
            return ensureSpaceInBuffer(i);
        }
        int iEnoughSpace = enoughSpace(length, i);
        char[] cArr2 = new char[iEnoughSpace];
        this.buffer = cArr2;
        int i4 = i2;
        while (true) {
            i4--;
            if (i4 < 0) {
                return iEnoughSpace - i2;
            }
            cArr2[i4] = cArr[i4];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7 A[PHI: r5
      0x00b7: PHI (r5v6 int) = (r5v0 int), (r5v0 int), (r5v2 int), (r5v2 int), (r5v0 int) binds: [B:51:0x00c2, B:53:0x00ca, B:64:0x00e5, B:65:0x00e7, B:47:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean maybeOutput(boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.text.PrettyWriter.maybeOutput(boolean, boolean):boolean");
    }

    protected int getMiserWidth() {
        return this.miserWidth;
    }

    boolean isMisering() {
        int miserWidth = getMiserWidth();
        return miserWidth > 0 && this.lineLength - getStartColumn() <= miserWidth;
    }

    int fitsOnLine(int i, boolean z) {
        int suffixLength = this.lineLength;
        if (!printReadably() && getMaxLines() == this.lineNumber) {
            suffixLength = (suffixLength - 3) - getSuffixLength();
        }
        return i >= 0 ? posnColumn(this.queueInts[i + 1]) <= suffixLength ? 1 : -1 : (!z && indexColumn(this.bufferFillPointer) <= suffixLength) ? 0 : -1;
    }

    void outputLine(int i) throws IOException {
        int i2;
        char[] cArr;
        int maxLines;
        char[] cArr2 = this.buffer;
        boolean z = this.queueInts[i + 4] == 76;
        int iPosnIndex = posnIndex(this.queueInts[i + 1]);
        if (z) {
            i2 = iPosnIndex;
        } else {
            int i3 = iPosnIndex;
            while (true) {
                i3--;
                if (i3 < 0) {
                    i2 = 0;
                    break;
                } else if (cArr2[i3] != ' ') {
                    i2 = i3 + 1;
                    break;
                }
            }
        }
        this.out.write(cArr2, 0, i2);
        int i4 = this.lineNumber + 1;
        if (!printReadably() && (maxLines = getMaxLines()) > 0 && i4 >= maxLines) {
            this.out.write(" ..");
            int suffixLength = getSuffixLength();
            if (suffixLength != 0) {
                char[] cArr3 = this.suffix;
                this.out.write(cArr3, cArr3.length - suffixLength, suffixLength);
            }
            lineAbbreviationHappened();
        }
        this.lineNumber = i4;
        this.out.write(10);
        this.bufferStartColumn = 0;
        int i5 = this.bufferFillPointer;
        int perLinePrefixEnd = z ? getPerLinePrefixEnd() : getPrefixLength();
        int i6 = iPosnIndex - perLinePrefixEnd;
        int i7 = i5 - i6;
        int length = cArr2.length;
        if (i7 > length) {
            cArr = new char[enoughSpace(length, i7 - length)];
            this.buffer = cArr;
        } else {
            cArr = cArr2;
        }
        System.arraycopy(cArr2, iPosnIndex, cArr, perLinePrefixEnd, i5 - iPosnIndex);
        System.arraycopy(this.prefix, 0, cArr, 0, perLinePrefixEnd);
        this.bufferFillPointer = i7;
        this.bufferOffset += i6;
        if (z) {
            return;
        }
        int[] iArr = this.blocks;
        int i8 = this.blockDepth;
        iArr[i8 - 2] = perLinePrefixEnd;
        iArr[i8 - 6] = i4;
    }

    void outputPartialLine() throws IOException {
        int i = this.queueTail;
        while (this.queueSize > 0 && getQueueType(i) == 0) {
            int queueSize = getQueueSize(i);
            this.queueSize -= queueSize;
            i += queueSize;
            if (i == this.queueInts.length) {
                i = 0;
            }
            this.queueTail = i;
        }
        int i2 = this.bufferFillPointer;
        int iPosnIndex = this.queueSize > 0 ? posnIndex(this.queueInts[i + 1]) : i2;
        int i3 = i2 - iPosnIndex;
        if (iPosnIndex <= 0) {
            throw new Error("outputPartialLine called when nothing can be output.");
        }
        try {
            this.out.write(this.buffer, 0, iPosnIndex);
            this.bufferFillPointer = iPosnIndex;
            this.bufferStartColumn = getColumnNumber();
            char[] cArr = this.buffer;
            System.arraycopy(cArr, iPosnIndex, cArr, 0, i3);
            this.bufferFillPointer = i3;
            this.bufferOffset += iPosnIndex;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void forcePrettyOutput() throws IOException {
        maybeOutput(false, true);
        if (this.bufferFillPointer > 0) {
            outputPartialLine();
        }
        expandTabs(-1);
        this.bufferStartColumn = getColumnNumber();
        this.out.write(this.buffer, 0, this.bufferFillPointer);
        this.bufferFillPointer = 0;
        this.queueSize = 0;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        if (this.out == null) {
            return;
        }
        try {
            forcePrettyOutput();
            this.out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e.toString());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.out != null) {
            forcePrettyOutput();
            this.out.close();
            this.out = null;
        }
        this.buffer = null;
    }

    public void closeThis() throws IOException {
        if (this.out != null) {
            forcePrettyOutput();
            this.out = null;
        }
        this.buffer = null;
    }

    public int getColumnNumber() {
        char c;
        int i = this.bufferFillPointer;
        do {
            i--;
            if (i < 0) {
                return this.bufferStartColumn + this.bufferFillPointer;
            }
            c = this.buffer[i];
            if (c == '\n') {
                break;
            }
        } while (c != '\r');
        return this.bufferFillPointer - (i + 1);
    }

    public void setColumnNumber(int i) {
        this.bufferStartColumn += i - getColumnNumber();
    }

    public void clearBuffer() {
        this.bufferStartColumn = 0;
        this.bufferFillPointer = 0;
        this.lineNumber = 0;
        this.bufferOffset = 0;
        this.blockDepth = 6;
        this.queueTail = 0;
        this.queueSize = 0;
        this.pendingBlocksCount = 0;
    }
}
