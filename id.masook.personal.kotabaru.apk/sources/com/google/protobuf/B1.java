package com.google.protobuf;

public abstract class B1 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0676i f14347a;

    static {
        z1 z1Var;
        if (!y1.f14592e || !y1.f14591d || C0664e.a()) {
            z1Var = new z1(0);
        } else {
            z1Var = new z1(1);
        }
        f14347a = z1Var;
    }

    public static int a(byte[] bArr, int i6, int i9) {
        byte b9 = bArr[i6 - 1];
        int i10 = i9 - i6;
        if (i10 == 0) {
            if (b9 > -12) {
                b9 = -1;
            }
            return b9;
        } else if (i10 == 1) {
            return c(b9, bArr[i6]);
        } else {
            if (i10 == 2) {
                return d(b9, bArr[i6], bArr[i6 + 1]);
            }
            throw new AssertionError();
        }
    }

    public static int b(String str) {
        int length = str.length();
        int i6 = 0;
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char charAt = str.charAt(i9);
            if (charAt < 2048) {
                i10 += (127 - charAt) >>> 31;
                i9++;
            } else {
                int length2 = str.length();
                while (i9 < length2) {
                    char charAt2 = str.charAt(i9);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) >= 65536) {
                                i9++;
                            } else {
                                throw new A1(i9, length2);
                            }
                        }
                    }
                    i9++;
                }
                i10 += i6;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i10) + 4294967296L));
    }

    public static int c(int i6, int i9) {
        if (i6 > -12 || i9 > -65) {
            return -1;
        }
        return i6 ^ (i9 << 8);
    }

    public static int d(int i6, int i9, int i10) {
        if (i6 > -12 || i9 > -65 || i10 > -65) {
            return -1;
        }
        return (i6 ^ (i9 << 8)) ^ (i10 << 16);
    }

    public static boolean e(byte[] bArr, int i6, int i9) {
        if (f14347a.X(bArr, i6, i9) == 0) {
            return true;
        }
        return false;
    }
}
