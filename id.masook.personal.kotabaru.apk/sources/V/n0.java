package V;

import kotlin.jvm.internal.j;

public abstract class n0 {
    public static int a() {
        return 8;
    }

    public static int b(int i6) {
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 1;
        }
        if (i6 == 4) {
            return 2;
        }
        if (i6 == 8) {
            return 3;
        }
        if (i6 == 16) {
            return 4;
        }
        if (i6 == 32) {
            return 5;
        }
        if (i6 == 64) {
            return 6;
        }
        if (i6 == 128) {
            return 7;
        }
        if (i6 == 256) {
            return 8;
        }
        if (i6 == 512) {
            return 9;
        }
        throw new IllegalArgumentException(j.e(i6, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static int c() {
        return 32;
    }

    public static int d() {
        return 519;
    }
}
