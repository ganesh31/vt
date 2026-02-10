package gnu.math;

/* loaded from: classes.dex */
public class BitOps {
    static final byte[] bit4_count = {0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4};

    public static int lowestBitSet(int i) {
        if (i == 0) {
            return -1;
        }
        int i2 = 0;
        while ((i & 255) == 0) {
            i >>>= 8;
            i2 += 8;
        }
        while ((i & 3) == 0) {
            i >>>= 2;
            i2 += 2;
        }
        return (i & 1) == 0 ? i2 + 1 : i2;
    }

    private BitOps() {
    }

    public static boolean bitValue(IntNum intNum, int i) {
        int i2 = intNum.ival;
        if (intNum.words == null) {
            if (i >= 32) {
                if (i2 >= 0) {
                    return false;
                }
            } else if (((i2 >> i) & 1) == 0) {
                return false;
            }
            return true;
        }
        int i3 = i >> 5;
        int[] iArr = intNum.words;
        if (i3 >= i2) {
            if (iArr[i2 - 1] >= 0) {
                return false;
            }
        } else if (((iArr[i3] >> i) & 1) == 0) {
            return false;
        }
        return true;
    }

    static int[] dataBufferFor(IntNum intNum, int i) {
        int i2 = intNum.ival;
        int i3 = (i + 1) >> 5;
        if (intNum.words == null) {
            if (i3 == 0) {
                i3 = 1;
            }
            int[] iArr = new int[i3];
            iArr[0] = i2;
            if (i2 >= 0) {
                return iArr;
            }
            for (int i4 = 1; i4 < i3; i4++) {
                iArr[i4] = -1;
            }
            return iArr;
        }
        int[] iArr2 = new int[i3 > i2 ? i3 : i2];
        int i5 = i2;
        while (true) {
            i5--;
            if (i5 < 0) {
                break;
            }
            iArr2[i5] = intNum.words[i5];
        }
        if (iArr2[i2 - 1] < 0) {
            while (i2 < i3) {
                iArr2[i2] = -1;
                i2++;
            }
        }
        return iArr2;
    }

    public static IntNum setBitValue(IntNum intNum, int i, int i2) {
        int i3;
        int i4 = i2 & 1;
        int i5 = intNum.ival;
        if (intNum.words == null) {
            if (((i5 >> (i < 31 ? i : 31)) & 1) == i4) {
                return intNum;
            }
            if (i < 63) {
                return IntNum.make((1 << i) ^ i5);
            }
        } else {
            int i6 = i >> 5;
            if (i6 >= i5) {
                i3 = intNum.words[i5 - 1] < 0 ? 1 : 0;
            } else {
                i3 = (intNum.words[i6] >> i) & 1;
            }
            if (i3 == i4) {
                return intNum;
            }
        }
        int[] iArrDataBufferFor = dataBufferFor(intNum, i);
        int i7 = i >> 5;
        iArrDataBufferFor[i7] = (1 << (i & 31)) ^ iArrDataBufferFor[i7];
        return IntNum.make(iArrDataBufferFor, iArrDataBufferFor.length);
    }

    public static boolean test(IntNum intNum, int i) {
        return intNum.words == null ? (intNum.ival & i) != 0 : i < 0 || (intNum.words[0] & i) != 0;
    }

    public static boolean test(IntNum intNum, IntNum intNum2) {
        if (intNum2.words == null) {
            return test(intNum, intNum2.ival);
        }
        if (intNum.words == null) {
            return test(intNum2, intNum.ival);
        }
        if (intNum.ival < intNum2.ival) {
            intNum2 = intNum;
            intNum = intNum2;
        }
        for (int i = 0; i < intNum2.ival; i++) {
            if ((intNum.words[i] & intNum2.words[i]) != 0) {
                return true;
            }
        }
        return intNum2.isNegative();
    }

    public static IntNum and(IntNum intNum, int i) {
        if (intNum.words == null) {
            return IntNum.make(intNum.ival & i);
        }
        if (i >= 0) {
            return IntNum.make(intNum.words[0] & i);
        }
        int i2 = intNum.ival;
        int[] iArr = new int[i2];
        iArr[0] = i & intNum.words[0];
        while (true) {
            i2--;
            if (i2 > 0) {
                iArr[i2] = intNum.words[i2];
            } else {
                return IntNum.make(iArr, intNum.ival);
            }
        }
    }

    public static IntNum and(IntNum intNum, IntNum intNum2) {
        if (intNum2.words == null) {
            return and(intNum, intNum2.ival);
        }
        if (intNum.words == null) {
            return and(intNum2, intNum.ival);
        }
        if (intNum.ival >= intNum2.ival) {
            intNum2 = intNum;
            intNum = intNum2;
        }
        int i = intNum.isNegative() ? intNum2.ival : intNum.ival;
        int[] iArr = new int[i];
        int i2 = 0;
        while (i2 < intNum.ival) {
            iArr[i2] = intNum2.words[i2] & intNum.words[i2];
            i2++;
        }
        while (i2 < i) {
            iArr[i2] = intNum2.words[i2];
            i2++;
        }
        return IntNum.make(iArr, i);
    }

    public static IntNum ior(IntNum intNum, IntNum intNum2) {
        return bitOp(7, intNum, intNum2);
    }

    public static IntNum xor(IntNum intNum, IntNum intNum2) {
        return bitOp(6, intNum, intNum2);
    }

    public static IntNum not(IntNum intNum) {
        return bitOp(12, intNum, IntNum.zero());
    }

    public static int swappedOp(int i) {
        return "\u0000\u0001\u0004\u0005\u0002\u0003\u0006\u0007\b\t\f\r\n\u000b\u000e\u000f".charAt(i);
    }

    public static IntNum bitOp(int i, IntNum intNum, IntNum intNum2) {
        if (i == 0) {
            return IntNum.zero();
        }
        if (i == 1) {
            return and(intNum, intNum2);
        }
        if (i == 3) {
            return intNum;
        }
        if (i == 5) {
            return intNum2;
        }
        if (i == 15) {
            return IntNum.minusOne();
        }
        IntNum intNum3 = new IntNum();
        setBitOp(intNum3, i, intNum, intNum2);
        return intNum3.canonicalize();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078 A[PHI: r4 r12
      0x0078: PHI (r4v41 int) = (r4v13 int), (r4v18 int), (r4v25 int), (r4v29 int), (r4v36 int), (r4v39 int), (r4v45 int) binds: [B:83:0x011d, B:71:0x00f3, B:59:0x00c8, B:53:0x00b1, B:37:0x0075, B:34:0x0065, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r12v64 int) = (r12v15 int), (r12v26 int), (r12v36 int), (r12v41 int), (r12v58 int), (r12v60 int), (r12v67 int) binds: [B:83:0x011d, B:71:0x00f3, B:59:0x00c8, B:53:0x00b1, B:37:0x0075, B:34:0x0065, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108 A[PHI: r4 r12
      0x0108: PHI (r4v42 int) = 
      (r4v6 int)
      (r4v9 int)
      (r4v13 int)
      (r4v16 int)
      (r4v21 int)
      (r4v25 int)
      (r4v31 int)
      (r4v34 int)
      (r4v39 int)
      (r4v45 int)
     binds: [B:97:0x014d, B:91:0x0138, B:83:0x011d, B:77:0x0107, B:65:0x00dd, B:59:0x00c8, B:129:0x0108, B:42:0x0083, B:34:0x0065, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r12v65 int) = 
      (r12v4 int)
      (r12v9 int)
      (r12v15 int)
      (r12v20 int)
      (r12v31 int)
      (r12v36 int)
      (r12v46 int)
      (r12v54 int)
      (r12v60 int)
      (r12v67 int)
     binds: [B:97:0x014d, B:91:0x0138, B:83:0x011d, B:77:0x0107, B:65:0x00dd, B:59:0x00c8, B:129:0x0108, B:42:0x0083, B:34:0x0065, B:28:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012e A[PHI: r4 r12
      0x012e: PHI (r4v32 int) = (r4v6 int), (r4v9 int), (r4v3 int), (r4v18 int), (r4v21 int), (r4v29 int), (r4v34 int) binds: [B:97:0x014d, B:91:0x0138, B:86:0x012d, B:71:0x00f3, B:65:0x00dd, B:53:0x00b1, B:42:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r12v52 int) = (r12v4 int), (r12v9 int), (r12v13 int), (r12v26 int), (r12v31 int), (r12v41 int), (r12v54 int) binds: [B:97:0x014d, B:91:0x0138, B:86:0x012d, B:71:0x00f3, B:65:0x00dd, B:53:0x00b1, B:42:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setBitOp(gnu.math.IntNum r11, int r12, gnu.math.IntNum r13, gnu.math.IntNum r14) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.math.BitOps.setBitOp(gnu.math.IntNum, int, gnu.math.IntNum, gnu.math.IntNum):void");
    }

    public static IntNum extract(IntNum intNum, int i, int i2) {
        int i3;
        long jRshift_long;
        if (i2 < 32) {
            return IntNum.make(((intNum.words == null ? intNum.ival : intNum.words[0]) & (((-1) << i2) ^ (-1))) >> i);
        }
        if (intNum.words == null) {
            if (intNum.ival >= 0) {
                return IntNum.make(i < 31 ? intNum.ival >> i : 0);
            }
            i3 = 1;
        } else {
            i3 = intNum.ival;
        }
        boolean zIsNegative = intNum.isNegative();
        int i4 = i3 * 32;
        if (i2 <= i4) {
            i3 = (i2 + 31) >> 5;
        } else {
            if (!zIsNegative && i == 0) {
                return intNum;
            }
            i2 = i4;
        }
        int i5 = i2 - i;
        if (i5 < 64) {
            if (intNum.words == null) {
                int i6 = intNum.ival;
                if (i >= 32) {
                    i = 31;
                }
                jRshift_long = i6 >> i;
            } else {
                jRshift_long = MPN.rshift_long(intNum.words, i3, i);
            }
            return IntNum.make(jRshift_long & ((-1) ^ ((-1) << i5)));
        }
        int i7 = i >> 5;
        int[] iArr = new int[((i2 >> 5) + 1) - i7];
        if (intNum.words == null) {
            iArr[0] = i >= 32 ? -1 : intNum.ival >> i;
        } else {
            MPN.rshift0(iArr, intNum.words, i7, i3 - i7, i & 31);
        }
        int i8 = i5 >> 5;
        iArr[i8] = iArr[i8] & (((-1) << i5) ^ (-1));
        return IntNum.make(iArr, i8 + 1);
    }

    public static int lowestBitSet(IntNum intNum) {
        int[] iArr = intNum.words;
        if (iArr == null) {
            return lowestBitSet(intNum.ival);
        }
        int i = intNum.ival;
        while (i > 0) {
            int iLowestBitSet = lowestBitSet(iArr[0]);
            if (iLowestBitSet >= 0) {
                return 0 + iLowestBitSet;
            }
        }
        return -1;
    }

    public static int bitCount(int i) {
        int i2 = 0;
        while (i != 0) {
            i2 += bit4_count[i & 15];
            i >>>= 4;
        }
        return i2;
    }

    public static int bitCount(int[] iArr, int i) {
        int iBitCount = 0;
        while (true) {
            i--;
            if (i < 0) {
                return iBitCount;
            }
            iBitCount += bitCount(iArr[i]);
        }
    }

    public static int bitCount(IntNum intNum) {
        int iBitCount;
        int i;
        int[] iArr = intNum.words;
        if (iArr == null) {
            i = 1;
            iBitCount = bitCount(intNum.ival);
        } else {
            int i2 = intNum.ival;
            iBitCount = bitCount(iArr, i2);
            i = i2;
        }
        return intNum.isNegative() ? (i * 32) - iBitCount : iBitCount;
    }

    public static IntNum reverseBits(IntNum intNum, int i, int i2) {
        int i3;
        int i4 = intNum.ival;
        if (intNum.words == null && i2 < 63) {
            long j = i4;
            int i5 = i;
            for (int i6 = i2 - 1; i5 < i6; i6--) {
                j = (j & (((1 << i5) | (1 << i6)) ^ (-1))) | (((j >> i5) & 1) << i6) | (((j >> i6) & 1) << i5);
                i5++;
            }
            return IntNum.make(j);
        }
        int i7 = i2 - 1;
        int[] iArrDataBufferFor = dataBufferFor(intNum, i7);
        int i8 = i;
        for (int i9 = i7; i8 < i9; i9--) {
            int i10 = i8 >> 5;
            int i11 = i9 >> 5;
            int i12 = iArrDataBufferFor[i10];
            int i13 = (i12 >> i8) & 1;
            if (i10 == i11) {
                i3 = (((i12 >> i9) & 1) << i8) | ((int) (i12 & (((1 << i8) | (1 << i9)) ^ (-1)))) | (i13 << i9);
            } else {
                int i14 = iArrDataBufferFor[i11];
                int i15 = i9 & 31;
                int i16 = i8 & 31;
                iArrDataBufferFor[i11] = (i13 << i15) | (i14 & ((1 << i15) ^ (-1)));
                i3 = (i12 & ((1 << i16) ^ (-1))) | (((i14 >> i15) & 1) << i16);
            }
            iArrDataBufferFor[i10] = i3;
            i8++;
        }
        return IntNum.make(iArrDataBufferFor, iArrDataBufferFor.length);
    }
}
