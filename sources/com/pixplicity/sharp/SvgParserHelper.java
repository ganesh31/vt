package com.pixplicity.sharp;

/* loaded from: classes2.dex */
public class SvgParserHelper {
    private static final double[] pow10 = new double[128];
    private char current;
    private int n;
    public int pos;
    private CharSequence s;

    public SvgParserHelper(CharSequence charSequence, int i) {
        this.s = charSequence;
        this.pos = i;
        this.n = charSequence.length();
        this.current = charSequence.charAt(i);
    }

    private char read() {
        int i = this.pos;
        if (i < this.n) {
            this.pos = i + 1;
        }
        int i2 = this.pos;
        if (i2 == this.n) {
            return (char) 0;
        }
        return this.s.charAt(i2);
    }

    public void skipWhitespace() {
        while (true) {
            int i = this.pos;
            if (i >= this.n || !Character.isWhitespace(this.s.charAt(i))) {
                return;
            } else {
                advance();
            }
        }
    }

    public void skipNumberSeparator() {
        while (true) {
            int i = this.pos;
            if (i >= this.n) {
                return;
            }
            char cCharAt = this.s.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != ' ' && cCharAt != ',') {
                return;
            } else {
                advance();
            }
        }
    }

    public void advance() {
        this.current = read();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[LOOP:0: B:13:0x0028->B:85:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae A[PHI: r3
      0x00ae: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:50:0x00a2, B:55:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb A[PHI: r3
      0x00bb: PHI (r3v2 boolean) = (r3v1 boolean), (r3v0 boolean) binds: [B:57:0x00b4, B:52:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float parseFloat() {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pixplicity.sharp.SvgParserHelper.parseFloat():float");
    }

    private void reportUnexpectedCharacterError(char c) {
        throw new RuntimeException("Unexpected char '" + c + "'.");
    }

    public static float buildFloat(int i, int i2) {
        double d;
        if (i2 < -125 || i == 0) {
            return 0.0f;
        }
        if (i2 >= 128) {
            return i > 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        if (i2 == 0) {
            return i;
        }
        if (i >= 67108864) {
            i++;
        }
        double d2 = i;
        double[] dArr = pow10;
        if (i2 > 0) {
            double d3 = dArr[i2];
            Double.isNaN(d2);
            d = d2 * d3;
        } else {
            double d4 = dArr[-i2];
            Double.isNaN(d2);
            d = d2 / d4;
        }
        return (float) d;
    }

    static {
        int i = 0;
        while (true) {
            double[] dArr = pow10;
            if (i >= dArr.length) {
                return;
            }
            dArr[i] = Math.pow(10.0d, i);
            i++;
        }
    }

    public float nextFloat() {
        skipWhitespace();
        float f = parseFloat();
        skipNumberSeparator();
        return f;
    }

    public int nextFlag() {
        skipWhitespace();
        int i = this.current - '0';
        this.current = read();
        skipNumberSeparator();
        return i;
    }
}
