package I8;

import A1.c;
import J8.e;
import J8.i;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.k;

/* renamed from: I8.d  reason: case insensitive filesystem */
public final class C0104d implements G {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2878a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2879b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2880c;

    public C0104d(InputStream inputStream, I i6) {
        k.f(inputStream, "input");
        this.f2879b = inputStream;
        this.f2880c = i6;
    }

    public final I G() {
        switch (this.f2878a) {
            case 0:
                return (e) this.f2879b;
            default:
                return (I) this.f2880c;
        }
    }

    public final void close() {
        switch (this.f2878a) {
            case 0:
                C0104d dVar = (C0104d) this.f2880c;
                e eVar = (e) this.f2879b;
                eVar.h();
                try {
                    dVar.close();
                    if (eVar.i()) {
                        throw eVar.k((IOException) null);
                    }
                    return;
                } catch (IOException e9) {
                    e = e9;
                    if (eVar.i()) {
                        e = eVar.k(e);
                    }
                    throw e;
                } finally {
                    eVar.i();
                }
            default:
                ((InputStream) this.f2879b).close();
                return;
        }
    }

    public final long h(C0109i iVar, long j) {
        switch (this.f2878a) {
            case 0:
                k.f(iVar, "sink");
                C0104d dVar = (C0104d) this.f2880c;
                e eVar = (e) this.f2879b;
                eVar.h();
                try {
                    long h5 = dVar.h(iVar, j);
                    if (!eVar.i()) {
                        return h5;
                    }
                    throw eVar.k((IOException) null);
                } catch (IOException e9) {
                    e = e9;
                    if (eVar.i()) {
                        e = eVar.k(e);
                    }
                    throw e;
                } finally {
                    eVar.i();
                }
            default:
                k.f(iVar, "sink");
                int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                if (i6 == 0) {
                    return 0;
                }
                if (i6 >= 0) {
                    try {
                        ((I) this.f2880c).f();
                        C E02 = iVar.E0(1);
                        int read = ((InputStream) this.f2879b).read(E02.f2853a, E02.f2855c, (int) Math.min(j, (long) (8192 - E02.f2855c)));
                        if (read == -1) {
                            if (E02.f2854b == E02.f2855c) {
                                iVar.f2892a = E02.a();
                                D.a(E02);
                            }
                            return -1;
                        }
                        E02.f2855c += read;
                        long j5 = (long) read;
                        iVar.f2893b += j5;
                        return j5;
                    } catch (AssertionError e10) {
                        if (i.a(e10)) {
                            throw new IOException(e10);
                        }
                        throw e10;
                    }
                } else {
                    throw new IllegalArgumentException(c.h(j, "byteCount < 0: ").toString());
                }
        }
    }

    public final String toString() {
        switch (this.f2878a) {
            case 0:
                return "AsyncTimeout.source(" + ((C0104d) this.f2880c) + ')';
            default:
                return "source(" + ((InputStream) this.f2879b) + ')';
        }
    }

    public C0104d(e eVar, C0104d dVar) {
        this.f2879b = eVar;
        this.f2880c = dVar;
    }
}
