package z8;

import I8.l;
import io.sentry.hints.i;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final l f24715a = i.u("xn--");

    static {
        l lVar = l.f2894d;
    }

    public static int a(int i6, int i9, boolean z9) {
        int i10;
        if (z9) {
            i10 = i6 / 700;
        } else {
            i10 = i6 / 2;
        }
        int i11 = (i10 / i9) + i10;
        int i12 = 0;
        while (i11 > 455) {
            i11 /= 35;
            i12 += 36;
        }
        return ((i11 * 36) / (i11 + 38)) + i12;
    }

    public static int b(int i6) {
        if (i6 < 26) {
            return i6 + 97;
        }
        if (i6 < 36) {
            return i6 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i6).toString());
    }
}
