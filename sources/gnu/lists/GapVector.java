package gnu.lists;

/* loaded from: classes.dex */
public class GapVector extends AbstractSequence implements Sequence {
    public SimpleVector base;
    public int gapEnd;
    public int gapStart;

    @Override // gnu.lists.AbstractSequence
    protected boolean isAfterPos(int i) {
        return (i & 1) != 0;
    }

    public GapVector(SimpleVector simpleVector) {
        this.base = simpleVector;
        this.gapStart = 0;
        this.gapEnd = simpleVector.size;
    }

    protected GapVector() {
    }

    @Override // gnu.lists.AbstractSequence, gnu.lists.Sequence, java.util.List, java.util.Collection, com.google.appinventor.components.runtime.util.YailObject
    public int size() {
        return this.base.size - (this.gapEnd - this.gapStart);
    }

    @Override // gnu.lists.AbstractSequence
    public boolean hasNext(int i) {
        int i2 = i >>> 1;
        int i3 = this.gapStart;
        if (i2 >= i3) {
            i2 += this.gapEnd - i3;
        }
        return i2 < this.base.size;
    }

    @Override // gnu.lists.AbstractSequence
    public int getNextKind(int i) {
        if (hasNext(i)) {
            return this.base.getElementKind();
        }
        return 0;
    }

    @Override // gnu.lists.AbstractSequence
    public Object get(int i) {
        int i2 = this.gapStart;
        if (i >= i2) {
            i += this.gapEnd - i2;
        }
        return this.base.get(i);
    }

    @Override // gnu.lists.AbstractSequence, gnu.lists.Sequence, java.util.List
    public Object set(int i, Object obj) {
        int i2 = this.gapStart;
        if (i >= i2) {
            i += this.gapEnd - i2;
        }
        return this.base.set(i, obj);
    }

    @Override // gnu.lists.AbstractSequence, gnu.lists.Sequence
    public void fill(Object obj) {
        SimpleVector simpleVector = this.base;
        simpleVector.fill(this.gapEnd, simpleVector.size, obj);
        this.base.fill(0, this.gapStart, obj);
    }

    @Override // gnu.lists.AbstractSequence
    public void fillPosRange(int i, int i2, Object obj) {
        int i3 = i2 == -1 ? this.base.size : i2 >>> 1;
        int i4 = this.gapStart;
        if (i4 >= i3) {
            i4 = i3;
        }
        for (int i5 = i == -1 ? this.base.size : i >>> 1; i5 < i4; i5++) {
            this.base.setBuffer(i5, obj);
        }
        for (int i6 = this.gapEnd; i6 < i3; i6++) {
            this.base.setBuffer(i6, obj);
        }
    }

    protected void shiftGap(int i) {
        int i2 = this.gapStart;
        int i3 = i - i2;
        if (i3 > 0) {
            this.base.shift(this.gapEnd, i2, i3);
        } else if (i3 < 0) {
            this.base.shift(i, this.gapEnd + i3, -i3);
        }
        this.gapEnd += i3;
        this.gapStart = i;
    }

    protected final void gapReserve(int i) {
        gapReserve(this.gapStart, i);
    }

    protected void gapReserve(int i, int i2) {
        int i3 = this.gapEnd;
        int i4 = this.gapStart;
        if (i2 <= i3 - i4) {
            if (i != i4) {
                shiftGap(i);
                return;
            }
            return;
        }
        int i5 = this.base.size;
        int i6 = i5 >= 16 ? i5 * 2 : 16;
        int i7 = i5 - (this.gapEnd - this.gapStart);
        int i8 = i2 + i7;
        if (i6 < i8) {
            i6 = i8;
        }
        int i9 = (i6 - i7) + i;
        this.base.resizeShift(this.gapStart, this.gapEnd, i, i9);
        this.gapStart = i;
        this.gapEnd = i9;
    }

    public int getSegment(int i, int i2) {
        int i3;
        int size = size();
        if (i < 0 || i > size) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        } else if (i + i2 > size) {
            i2 = size - i;
        }
        int i4 = i + i2;
        int i5 = this.gapStart;
        if (i4 <= i5) {
            return i;
        }
        if (i >= i5) {
            i3 = this.gapEnd - i5;
        } else {
            if (i5 - i > (i2 >> 1)) {
                shiftGap(i4);
                return i;
            }
            shiftGap(i);
            i3 = this.gapEnd - this.gapStart;
        }
        return i + i3;
    }

    @Override // gnu.lists.AbstractSequence
    protected int addPos(int i, Object obj) {
        int i2 = i >>> 1;
        int i3 = this.gapStart;
        if (i2 >= i3) {
            i2 += this.gapEnd - i3;
        }
        add(i2, obj);
        return ((i2 + 1) << 1) | 1;
    }

    @Override // gnu.lists.AbstractSequence, java.util.List
    public void add(int i, Object obj) {
        gapReserve(i, 1);
        this.base.set(i, obj);
        this.gapStart++;
    }

    @Override // gnu.lists.AbstractSequence
    protected void removePosRange(int i, int i2) {
        int i3 = i >>> 1;
        int i4 = i2 >>> 1;
        int i5 = this.gapEnd;
        if (i3 > i5) {
            shiftGap((i3 - i5) + this.gapStart);
        } else if (i4 < this.gapStart) {
            shiftGap(i4);
        }
        int i6 = this.gapStart;
        if (i3 < i6) {
            this.base.clearBuffer(i3, i6 - i3);
            this.gapStart = i3;
        }
        int i7 = this.gapEnd;
        if (i4 > i7) {
            this.base.clearBuffer(i7, i4 - i7);
            this.gapEnd = i4;
        }
    }

    @Override // gnu.lists.AbstractSequence
    public int createPos(int i, boolean z) {
        int i2 = this.gapStart;
        if (i > i2) {
            i += this.gapEnd - i2;
        }
        return (i << 1) | (z ? 1 : 0);
    }

    @Override // gnu.lists.AbstractSequence
    protected int nextIndex(int i) {
        int i2 = i == -1 ? this.base.size : i >>> 1;
        int i3 = this.gapStart;
        return i2 > i3 ? i2 - (this.gapEnd - i3) : i2;
    }

    @Override // gnu.lists.AbstractSequence
    public void consumePosRange(int i, int i2, Consumer consumer) {
        if (consumer.ignoring()) {
            return;
        }
        int i3 = i >>> 1;
        int i4 = i2 >>> 1;
        int i5 = this.gapStart;
        if (i3 < i5) {
            if (i4 > i5) {
                i5 = i4;
            }
            consumePosRange(i, i5 << 1, consumer);
        }
        int i6 = this.gapEnd;
        if (i4 > i6) {
            if (i3 < i6) {
                i3 = i6;
            }
            consumePosRange(i3 << 1, i2, consumer);
        }
    }
}
