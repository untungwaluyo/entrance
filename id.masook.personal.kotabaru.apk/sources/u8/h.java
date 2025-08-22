package u8;

import E1.c;
import I8.C0109i;
import I8.G;
import I8.q;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.k;
import v8.d;

public final class h extends q {

    /* renamed from: b  reason: collision with root package name */
    public final long f23533b;

    /* renamed from: c  reason: collision with root package name */
    public long f23534c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f23535d = true;

    /* renamed from: e  reason: collision with root package name */
    public boolean f23536e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f23537f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ c f23538g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(c cVar, G g5, long j) {
        super(g5);
        k.f(g5, "delegate");
        this.f23538g = cVar;
        this.f23533b = j;
        if (j == 0) {
            a((IOException) null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f23536e) {
            return iOException;
        }
        this.f23536e = true;
        c cVar = this.f23538g;
        if (iOException == null && this.f23535d) {
            this.f23535d = false;
            cVar.getClass();
            k.f((o) cVar.f908d, "call");
        }
        return c.d(cVar, iOException, 4);
    }

    public final void close() {
        if (!this.f23537f) {
            this.f23537f = true;
            try {
                super.close();
                Void voidR = (Void) a((IOException) null);
            } catch (IOException e9) {
                throw a(e9);
            }
        }
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        if (!this.f23537f) {
            try {
                long h5 = this.f2906a.h(iVar, j);
                boolean z9 = this.f23535d;
                c cVar = this.f23538g;
                if (z9) {
                    this.f23535d = false;
                    cVar.getClass();
                    k.f((o) cVar.f908d, "call");
                }
                if (h5 == -1) {
                    a((IOException) null);
                    return -1;
                }
                long j5 = this.f23534c + h5;
                long j9 = this.f23533b;
                if (j9 == -1 || j5 <= j9) {
                    this.f23534c = j5;
                    if (((d) cVar.f909e).b()) {
                        a((IOException) null);
                    }
                    return h5;
                }
                throw new ProtocolException("expected " + j9 + " bytes but received " + j5);
            } catch (IOException e9) {
                throw a(e9);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }
}
