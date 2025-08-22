package w8;

import A1.c;
import I8.C0109i;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1654t;
import q8.C1656v;
import r8.C1683e;

public final class d extends a {

    /* renamed from: e  reason: collision with root package name */
    public long f23941e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ g f23942f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(g gVar, C1656v vVar, long j) {
        super(gVar, vVar);
        k.f(vVar, "url");
        this.f23942f = gVar;
        this.f23941e = j;
        if (j == 0) {
            a(C1654t.f22613b);
        }
    }

    public final void close() {
        if (!this.f23933c) {
            if (this.f23941e != 0 && !C1683e.d(this, TimeUnit.MILLISECONDS)) {
                this.f23942f.f23949b.g();
                a(g.f23947g);
            }
            this.f23933c = true;
        }
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(c.h(j, "byteCount < 0: ").toString());
        } else if (!this.f23933c) {
            long j5 = this.f23941e;
            if (j5 == 0) {
                return -1;
            }
            long h5 = super.h(iVar, Math.min(j5, j));
            if (h5 != -1) {
                long j9 = this.f23941e - h5;
                this.f23941e = j9;
                if (j9 == 0) {
                    a(C1654t.f22613b);
                }
                return h5;
            }
            this.f23942f.f23949b.g();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(g.f23947g);
            throw protocolException;
        } else {
            throw new IllegalStateException("closed");
        }
    }
}
