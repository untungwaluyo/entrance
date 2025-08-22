package f8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.u;
import k8.y;

public abstract class L implements Runnable, Comparable, H {
    private volatile Object _heap;

    /* renamed from: a  reason: collision with root package name */
    public long f16205a;

    /* renamed from: b  reason: collision with root package name */
    public int f16206b = -1;

    public L(long j) {
        this.f16205a = j;
    }

    public final y b() {
        Object obj = this._heap;
        if (obj instanceof y) {
            return (y) obj;
        }
        return null;
    }

    public final int c(long j, M m4, N n5) {
        L l5;
        boolean z9;
        synchronized (this) {
            if (this._heap == C0966w.f16282b) {
                return 2;
            }
            synchronized (m4) {
                try {
                    L[] lArr = m4.f20316a;
                    if (lArr != null) {
                        l5 = lArr[0];
                    } else {
                        l5 = null;
                    }
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N.f16208g;
                    n5.getClass();
                    if (N.f16210i.get(n5) == 1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        return 1;
                    }
                    if (l5 == null) {
                        m4.f16207c = j;
                    } else {
                        long j5 = l5.f16205a;
                        if (j5 - j < 0) {
                            j = j5;
                        }
                        if (j - m4.f16207c > 0) {
                            m4.f16207c = j;
                        }
                    }
                    long j9 = this.f16205a;
                    long j10 = m4.f16207c;
                    if (j9 - j10 < 0) {
                        this.f16205a = j10;
                    }
                    m4.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final int compareTo(Object obj) {
        int i6 = ((this.f16205a - ((L) obj).f16205a) > 0 ? 1 : ((this.f16205a - ((L) obj).f16205a) == 0 ? 0 : -1));
        if (i6 > 0) {
            return 1;
        }
        if (i6 < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(M m4) {
        if (this._heap != C0966w.f16282b) {
            this._heap = m4;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final void dispose() {
        M m4;
        synchronized (this) {
            try {
                Object obj = this._heap;
                u uVar = C0966w.f16282b;
                if (obj != uVar) {
                    if (obj instanceof M) {
                        m4 = (M) obj;
                    } else {
                        m4 = null;
                    }
                    if (m4 != null) {
                        m4.b(this);
                    }
                    this._heap = uVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f16205a + ']';
    }
}
