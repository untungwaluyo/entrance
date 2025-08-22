package h8;

import A1.c;
import H7.r;
import L7.d;
import f8.s0;
import kotlin.jvm.internal.u;

public final class s extends i {

    /* renamed from: k  reason: collision with root package name */
    public final d f17209k;

    public s(int i6, d dVar) {
        super(i6);
        this.f17209k = dVar;
        if (dVar == d.f17158a) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + u.a(i.class).d() + " instead").toString());
        } else if (i6 < 1) {
            throw new IllegalArgumentException(c.g(i6, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
        }
    }

    public final boolean A() {
        if (this.f17209k == d.f17159b) {
            return true;
        }
        return false;
    }

    public final Object H(Object obj, C1063a aVar) {
        Object O9 = O(obj, true);
        if (O9 instanceof o) {
            return Boolean.FALSE;
        }
        r rVar = (r) O9;
        return Boolean.TRUE;
    }

    public final boolean I() {
        return false;
    }

    public final Object O(Object obj, boolean z9) {
        q qVar;
        r rVar;
        s0 s0Var;
        d dVar = d.f17160c;
        r rVar2 = r.f2055a;
        if (this.f17209k == dVar) {
            Object k2 = super.k(obj);
            if (!(k2 instanceof o) || (k2 instanceof n)) {
                return k2;
            }
            return rVar2;
        }
        k8.u uVar = k.f17186d;
        q qVar2 = (q) i.f17177f.get(this);
        while (true) {
            long andIncrement = i.f17173b.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean y8 = y(false, andIncrement);
            long j5 = (long) k.f17184b;
            long j9 = j / j5;
            int i6 = (int) (j % j5);
            if (qVar2.f20306c != j9) {
                q b9 = i.b(this, j9, qVar2);
                if (b9 != null) {
                    qVar = b9;
                } else if (y8) {
                    return new n(u());
                }
            } else {
                qVar = qVar2;
            }
            q qVar3 = qVar;
            rVar = rVar2;
            int i9 = i6;
            int e9 = i.e(this, qVar, i6, obj, j, uVar, y8);
            if (e9 == 0) {
                qVar3.a();
                break;
            } else if (e9 == 1) {
                break;
            } else if (e9 != 2) {
                if (e9 == 3) {
                    throw new IllegalStateException("unexpected");
                } else if (e9 != 4) {
                    if (e9 == 5) {
                        qVar3.a();
                    }
                    qVar2 = qVar3;
                    rVar2 = rVar;
                } else {
                    if (j < i.f17174c.get(this)) {
                        qVar3.a();
                    }
                    return new n(u());
                }
            } else if (y8) {
                qVar3.h();
                return new n(u());
            } else {
                if (uVar instanceof s0) {
                    s0Var = (s0) uVar;
                } else {
                    s0Var = null;
                }
                q qVar4 = qVar3;
                if (s0Var != null) {
                    i.d(this, s0Var, qVar4, i9);
                }
                p((qVar4.f20306c * j5) + ((long) i9));
            }
        }
        return rVar;
    }

    public final Object j(d dVar, Object obj) {
        if (!(O(obj, true) instanceof n)) {
            return r.f2055a;
        }
        throw u();
    }

    public final Object k(Object obj) {
        return O(obj, false);
    }
}
