package x8;

import I8.B;
import I8.C0109i;
import I8.G;
import I8.I;
import I8.l;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import r8.C1681c;

public final class t implements G {

    /* renamed from: a  reason: collision with root package name */
    public final B f24294a;

    /* renamed from: b  reason: collision with root package name */
    public int f24295b;

    /* renamed from: c  reason: collision with root package name */
    public int f24296c;

    /* renamed from: d  reason: collision with root package name */
    public int f24297d;

    /* renamed from: e  reason: collision with root package name */
    public int f24298e;

    /* renamed from: f  reason: collision with root package name */
    public int f24299f;

    public t(B b9) {
        k.f(b9, "source");
        this.f24294a = b9;
    }

    public final I G() {
        return this.f24294a.f2850a.G();
    }

    public final long h(C0109i iVar, long j) {
        int i6;
        int p5;
        k.f(iVar, "sink");
        do {
            int i9 = this.f24298e;
            B b9 = this.f24294a;
            if (i9 == 0) {
                b9.p0((long) this.f24299f);
                this.f24299f = 0;
                if ((this.f24296c & 4) != 0) {
                    return -1;
                }
                i6 = this.f24297d;
                int n5 = C1681c.n(b9);
                this.f24298e = n5;
                this.f24295b = n5;
                byte e9 = b9.e() & 255;
                this.f24296c = b9.e() & 255;
                Logger logger = u.f24300d;
                if (logger.isLoggable(Level.FINE)) {
                    l lVar = h.f24239a;
                    logger.fine(h.b(this.f24297d, this.f24295b, e9, this.f24296c, true));
                }
                p5 = b9.p() & Integer.MAX_VALUE;
                this.f24297d = p5;
                if (e9 != 9) {
                    throw new IOException(e9 + " != TYPE_CONTINUATION");
                }
            } else {
                long h5 = b9.h(iVar, Math.min(j, (long) i9));
                if (h5 == -1) {
                    return -1;
                }
                this.f24298e -= (int) h5;
                return h5;
            }
        } while (p5 == i6);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    public final void close() {
    }
}
