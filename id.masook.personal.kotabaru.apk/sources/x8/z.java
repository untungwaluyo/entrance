package x8;

import I7.m;
import I8.A;
import I8.C;
import I8.C0109i;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import k8.u;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import r8.C1681c;

public final class z implements Closeable {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f24327f = Logger.getLogger(h.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final A f24328a;

    /* renamed from: b  reason: collision with root package name */
    public final C0109i f24329b;

    /* renamed from: c  reason: collision with root package name */
    public int f24330c = 16384;

    /* renamed from: d  reason: collision with root package name */
    public boolean f24331d;

    /* renamed from: e  reason: collision with root package name */
    public final f f24332e;

    /* JADX WARNING: type inference failed for: r2v1, types: [I8.i, java.lang.Object] */
    public z(A a3) {
        k.f(a3, "sink");
        this.f24328a = a3;
        ? obj = new Object();
        this.f24329b = obj;
        this.f24332e = new f(obj);
    }

    public final void a(C c9) {
        int i6;
        k.f(c9, "peerSettings");
        synchronized (this) {
            try {
                if (!this.f24331d) {
                    int i9 = this.f24330c;
                    int i10 = c9.f24200a;
                    if ((i10 & 32) != 0) {
                        i9 = c9.f24201b[5];
                    }
                    this.f24330c = i9;
                    int i11 = -1;
                    if ((i10 & 2) != 0) {
                        i6 = c9.f24201b[1];
                    } else {
                        i6 = -1;
                    }
                    if (i6 != -1) {
                        f fVar = this.f24332e;
                        if ((i10 & 2) != 0) {
                            i11 = c9.f24201b[1];
                        }
                        fVar.getClass();
                        int min = Math.min(i11, 16384);
                        int i12 = fVar.f24232d;
                        if (i12 != min) {
                            if (min < i12) {
                                fVar.f24230b = Math.min(fVar.f24230b, min);
                            }
                            fVar.f24231c = true;
                            fVar.f24232d = min;
                            int i13 = fVar.f24236h;
                            if (min < i13) {
                                if (min == 0) {
                                    C1848d[] dVarArr = fVar.f24233e;
                                    m.e0(dVarArr, (u) null, 0, dVarArr.length);
                                    fVar.f24234f = fVar.f24233e.length - 1;
                                    fVar.f24235g = 0;
                                    fVar.f24236h = 0;
                                } else {
                                    fVar.a(i13 - min);
                                }
                            }
                        }
                    }
                    c(0, 0, 4, 1);
                    this.f24328a.flush();
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z9, int i6, C0109i iVar, int i9) {
        synchronized (this) {
            if (!this.f24331d) {
                c(i6, i9, 0, z9 ? 1 : 0);
                if (i9 > 0) {
                    k.c(iVar);
                    this.f24328a.U(iVar, (long) i9);
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void c(int i6, int i9, int i10, int i11) {
        if (i10 != 8) {
            Level level = Level.FINE;
            Logger logger = f24327f;
            if (logger.isLoggable(level)) {
                logger.fine(h.b(i6, i9, i10, i11, false));
            }
        }
        if (i9 > this.f24330c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f24330c + ": " + i9).toString());
        } else if ((Integer.MIN_VALUE & i6) == 0) {
            byte[] bArr = C1681c.f22883a;
            A a3 = this.f24328a;
            k.f(a3, "<this>");
            a3.S((i9 >>> 16) & 255);
            a3.S((i9 >>> 8) & 255);
            a3.S(i9 & 255);
            a3.S(i10 & 255);
            a3.S(i11 & 255);
            a3.c(i6 & Integer.MAX_VALUE);
        } else {
            throw new IllegalArgumentException(j.e(i6, "reserved bit set: ").toString());
        }
    }

    public final void close() {
        synchronized (this) {
            this.f24331d = true;
            this.f24328a.close();
        }
    }

    public final void d(int i6, C1846b bVar, byte[] bArr) {
        synchronized (this) {
            if (this.f24331d) {
                throw new IOException("closed");
            } else if (bVar.f24211a != -1) {
                c(0, bArr.length + 8, 7, 0);
                this.f24328a.c(i6);
                this.f24328a.c(bVar.f24211a);
                if (bArr.length != 0) {
                    this.f24328a.W(bArr);
                }
                this.f24328a.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
        }
    }

    public final void e(boolean z9, int i6, ArrayList arrayList) {
        int i9;
        int i10;
        synchronized (this) {
            if (!this.f24331d) {
                this.f24332e.d(arrayList);
                long j = this.f24329b.f2893b;
                long min = Math.min((long) this.f24330c, j);
                int i11 = (j > min ? 1 : (j == min ? 0 : -1));
                if (i11 == 0) {
                    i9 = 4;
                } else {
                    i9 = 0;
                }
                if (z9) {
                    i9 |= 1;
                }
                c(i6, (int) min, 1, i9);
                this.f24328a.U(this.f24329b, min);
                if (i11 > 0) {
                    long j5 = j - min;
                    while (j5 > 0) {
                        long min2 = Math.min((long) this.f24330c, j5);
                        j5 -= min2;
                        int i12 = (int) min2;
                        if (j5 == 0) {
                            i10 = 4;
                        } else {
                            i10 = 0;
                        }
                        c(i6, i12, 9, i10);
                        this.f24328a.U(this.f24329b, min2);
                    }
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void flush() {
        synchronized (this) {
            if (!this.f24331d) {
                this.f24328a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void n(int i6, int i9, boolean z9) {
        synchronized (this) {
            if (!this.f24331d) {
                c(0, 8, 6, z9 ? 1 : 0);
                this.f24328a.c(i6);
                this.f24328a.c(i9);
                this.f24328a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void o(int i6, C1846b bVar) {
        synchronized (this) {
            if (this.f24331d) {
                throw new IOException("closed");
            } else if (bVar.f24211a != -1) {
                c(i6, 4, 3, 0);
                this.f24328a.c(bVar.f24211a);
                this.f24328a.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
    }

    public final void p(C c9) {
        k.f(c9, "settings");
        synchronized (this) {
            try {
                if (!this.f24331d) {
                    c(0, Integer.bitCount(c9.f24200a) * 6, 4, 0);
                    for (int i6 = 0; i6 < 10; i6++) {
                        boolean z9 = true;
                        if (((1 << i6) & c9.f24200a) == 0) {
                            z9 = false;
                        }
                        if (z9) {
                            A a3 = this.f24328a;
                            if (!a3.f2849c) {
                                C0109i iVar = a3.f2848b;
                                C E02 = iVar.E0(2);
                                int i9 = E02.f2855c;
                                byte[] bArr = E02.f2853a;
                                bArr[i9] = (byte) ((i6 >>> 8) & 255);
                                bArr[i9 + 1] = (byte) (i6 & 255);
                                E02.f2855c = i9 + 2;
                                iVar.f2893b += 2;
                                a3.b();
                                this.f24328a.c(c9.f24201b[i6]);
                            } else {
                                throw new IllegalStateException("closed");
                            }
                        }
                    }
                    this.f24328a.flush();
                } else {
                    throw new IOException("closed");
                }
            } finally {
            }
        }
    }

    public final void r(int i6, long j) {
        synchronized (this) {
            try {
                if (this.f24331d) {
                    throw new IOException("closed");
                } else if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                } else {
                    Logger logger = f24327f;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(h.c(false, i6, 4, j));
                    }
                    c(i6, 4, 8, 0);
                    this.f24328a.c((int) j);
                    this.f24328a.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
