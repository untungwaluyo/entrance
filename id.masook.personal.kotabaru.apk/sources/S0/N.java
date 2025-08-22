package s0;

import java.io.Writer;

public final class N extends Writer {

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f22977a = new StringBuilder(128);

    public final void b() {
        StringBuilder sb = this.f22977a;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    public final void close() {
        b();
    }

    public final void flush() {
        b();
    }

    public final void write(char[] cArr, int i6, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            char c9 = cArr[i6 + i10];
            if (c9 == 10) {
                b();
            } else {
                this.f22977a.append(c9);
            }
        }
    }
}
