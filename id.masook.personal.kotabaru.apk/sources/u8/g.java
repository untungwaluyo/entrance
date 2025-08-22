package u8;

import E1.c;
import I8.C0109i;
import I8.F;
import I8.p;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.k;

public final class g extends p {

    /* renamed from: b  reason: collision with root package name */
    public final long f23528b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23529c;

    /* renamed from: d  reason: collision with root package name */
    public long f23530d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f23531e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f23532f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(c cVar, F f9, long j) {
        super(f9);
        k.f(f9, "delegate");
        this.f23532f = cVar;
        this.f23528b = j;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (!this.f23531e) {
            long j5 = this.f23528b;
            if (j5 == -1 || this.f23530d + j <= j5) {
                try {
                    super.U(iVar, j);
                    this.f23530d += j;
                } catch (IOException e9) {
                    throw a(e9);
                }
            } else {
                throw new ProtocolException("expected " + j5 + " bytes but received " + (this.f23530d + j));
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f23529c) {
            return iOException;
        }
        this.f23529c = true;
        return c.d(this.f23532f, iOException, 2);
    }

    public final void close() {
        if (!this.f23531e) {
            this.f23531e = true;
            long j = this.f23528b;
            if (j == -1 || this.f23530d == j) {
                try {
                    super.close();
                    Void voidR = (Void) a((IOException) null);
                } catch (IOException e9) {
                    throw a(e9);
                }
            } else {
                throw new ProtocolException("unexpected end of stream");
            }
        }
    }

    public final void flush() {
        try {
            super.flush();
        } catch (IOException e9) {
            throw a(e9);
        }
    }
}
