package com.facetec.sdk;

import android.os.SystemClock;
import java.nio.ByteBuffer;

public final class rk implements ra {

    /* renamed from: c  reason: collision with root package name */
    public static int f13025c;

    /* renamed from: d  reason: collision with root package name */
    public static int f13026d;

    /* renamed from: a  reason: collision with root package name */
    private ro f13027a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13028b;

    /* renamed from: e  reason: collision with root package name */
    private qx f13029e = new qx();

    public rk(ro roVar) {
        if (roVar != null) {
            this.f13027a = roVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    public final ra a(byte[] bArr, int i6, int i9) {
        if (!this.f13028b) {
            this.f13029e.a(bArr, i6, i9);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final qx c() {
        return this.f13029e;
    }

    public final void close() {
        if (!this.f13028b) {
            try {
                qx qxVar = this.f13029e;
                long j = qxVar.f12938b;
                if (j > 0) {
                    this.f13027a.d(qxVar, j);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f13027a.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f13028b = true;
            if (th != null) {
                rp.d(th);
            }
        }
    }

    public final void d(qx qxVar, long j) {
        if (!this.f13028b) {
            this.f13029e.d(qxVar, j);
            q();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void flush() {
        if (!this.f13028b) {
            qx qxVar = this.f13029e;
            long j = qxVar.f12938b;
            if (j > 0) {
                this.f13027a.d(qxVar, j);
            }
            this.f13027a.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final ra g(int i6) {
        if (!this.f13028b) {
            this.f13029e.g(i6);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final ra h(int i6) {
        if (!this.f13028b) {
            this.f13029e.h(i6);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final boolean isOpen() {
        if (!this.f13028b) {
            return true;
        }
        return false;
    }

    public final ra j(int i6) {
        if (!this.f13028b) {
            this.f13029e.j(i6);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final ra m(long j) {
        if (!this.f13028b) {
            this.f13029e.m(j);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final ra q() {
        if (!this.f13028b) {
            long b9 = this.f13029e.b();
            if (b9 > 0) {
                this.f13027a.d(this.f13029e, b9);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.f13027a);
        sb.append(")");
        return sb.toString();
    }

    public final int write(ByteBuffer byteBuffer) {
        if (!this.f13028b) {
            int write = this.f13029e.write(byteBuffer);
            q();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    public final ra c(String str) {
        if (!this.f13028b) {
            this.f13029e.c(str);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public static int a() {
        int i6 = f13026d;
        int i9 = i6 % 9241203;
        f13026d = i6 + 1;
        if (i9 != 0) {
            return f13025c;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f13025c = elapsedRealtime;
        return elapsedRealtime;
    }

    public final ra d(qz qzVar) {
        if (!this.f13028b) {
            this.f13029e.d(qzVar);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final ra h(long j) {
        if (!this.f13028b) {
            this.f13029e.h(j);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final ra d(byte[] bArr) {
        if (!this.f13028b) {
            this.f13029e.d(bArr);
            return q();
        }
        throw new IllegalStateException("closed");
    }

    public final rn d() {
        return this.f13027a.d();
    }
}
