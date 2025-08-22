package I8;

import J8.e;
import com.bumptech.glide.c;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.k;

/* renamed from: I8.c  reason: case insensitive filesystem */
public final class C0103c implements F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2875a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2876b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2877c;

    public C0103c(OutputStream outputStream, I i6) {
        k.f(outputStream, "out");
        this.f2876b = outputStream;
        this.f2877c = i6;
    }

    public final I G() {
        switch (this.f2875a) {
            case 0:
                return (e) this.f2876b;
            default:
                return (I) this.f2877c;
        }
    }

    public final void U(C0109i iVar, long j) {
        switch (this.f2875a) {
            case 0:
                k.f(iVar, "source");
                c.d(iVar.f2893b, 0, j);
                while (true) {
                    long j5 = 0;
                    if (j > 0) {
                        C c9 = iVar.f2892a;
                        k.c(c9);
                        while (true) {
                            if (j5 < 65536) {
                                j5 += (long) (c9.f2855c - c9.f2854b);
                                if (j5 >= j) {
                                    j5 = j;
                                } else {
                                    c9 = c9.f2858f;
                                    k.c(c9);
                                }
                            }
                        }
                        C0103c cVar = (C0103c) this.f2877c;
                        e eVar = (e) this.f2876b;
                        eVar.h();
                        try {
                            cVar.U(iVar, j5);
                            if (!eVar.i()) {
                                j -= j5;
                            } else {
                                throw eVar.k((IOException) null);
                            }
                        } catch (IOException e9) {
                            e = e9;
                            if (eVar.i()) {
                                e = eVar.k(e);
                            }
                            throw e;
                        } finally {
                            eVar.i();
                        }
                    } else {
                        return;
                    }
                }
            default:
                k.f(iVar, "source");
                c.d(iVar.f2893b, 0, j);
                while (j > 0) {
                    ((I) this.f2877c).f();
                    C c10 = iVar.f2892a;
                    k.c(c10);
                    int min = (int) Math.min(j, (long) (c10.f2855c - c10.f2854b));
                    ((OutputStream) this.f2876b).write(c10.f2853a, c10.f2854b, min);
                    int i6 = c10.f2854b + min;
                    c10.f2854b = i6;
                    long j9 = (long) min;
                    j -= j9;
                    iVar.f2893b -= j9;
                    if (i6 == c10.f2855c) {
                        iVar.f2892a = c10.a();
                        D.a(c10);
                    }
                }
                return;
        }
    }

    public final void close() {
        switch (this.f2875a) {
            case 0:
                C0103c cVar = (C0103c) this.f2877c;
                e eVar = (e) this.f2876b;
                eVar.h();
                try {
                    cVar.close();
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
                ((OutputStream) this.f2876b).close();
                return;
        }
    }

    public final void flush() {
        switch (this.f2875a) {
            case 0:
                C0103c cVar = (C0103c) this.f2877c;
                e eVar = (e) this.f2876b;
                eVar.h();
                try {
                    cVar.flush();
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
                ((OutputStream) this.f2876b).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f2875a) {
            case 0:
                return "AsyncTimeout.sink(" + ((C0103c) this.f2877c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f2876b) + ')';
        }
    }

    public C0103c(e eVar, C0103c cVar) {
        this.f2876b = eVar;
        this.f2877c = cVar;
    }
}
