package w8;

import A1.c;
import I8.C0109i;
import kotlin.jvm.internal.k;
import q8.C1654t;

public final class f extends a {

    /* renamed from: e  reason: collision with root package name */
    public boolean f23946e;

    public final void close() {
        if (!this.f23933c) {
            if (!this.f23946e) {
                a(g.f23947g);
            }
            this.f23933c = true;
        }
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(c.h(j, "byteCount < 0: ").toString());
        } else if (this.f23933c) {
            throw new IllegalStateException("closed");
        } else if (this.f23946e) {
            return -1;
        } else {
            long h5 = super.h(iVar, j);
            if (h5 != -1) {
                return h5;
            }
            this.f23946e = true;
            a(C1654t.f22613b);
            return -1;
        }
    }
}
