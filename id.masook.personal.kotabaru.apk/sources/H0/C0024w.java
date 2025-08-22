package H0;

import I7.m;
import K0.i;
import androidx.datastore.preferences.protobuf.C0283g;
import androidx.datastore.preferences.protobuf.C0286j;
import androidx.datastore.preferences.protobuf.C0289m;
import androidx.datastore.preferences.protobuf.C0296u;
import androidx.datastore.preferences.protobuf.C0297v;
import androidx.datastore.preferences.protobuf.C0298w;
import androidx.datastore.preferences.protobuf.C0300y;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.p0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.protobuf.C0665e0;
import com.google.protobuf.C0682k;
import com.google.protobuf.C0690n0;
import com.google.protobuf.C0691o;
import com.google.protobuf.C0694p0;
import com.google.protobuf.C0699s0;
import com.google.protobuf.C0700t;
import com.google.protobuf.C0708x;
import com.google.protobuf.C0709x0;
import com.google.protobuf.H;
import com.google.protobuf.J1;
import com.google.protobuf.W0;
import com.google.protobuf.Z0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* renamed from: H0.w  reason: case insensitive filesystem */
public final class C0024w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1835a;

    /* renamed from: b  reason: collision with root package name */
    public int f1836b;

    /* renamed from: c  reason: collision with root package name */
    public int f1837c;

    /* renamed from: d  reason: collision with root package name */
    public int f1838d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1839e;

    public /* synthetic */ C0024w(int i6) {
        this.f1835a = i6;
    }

    public static void W(int i6) {
        if ((i6 & 3) != 0) {
            throw C0694p0.f();
        }
    }

    public static void X(int i6) {
        if ((i6 & 7) != 0) {
            throw C0694p0.f();
        }
    }

    public void A(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.m()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Integer.valueOf(jVar.m()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void B(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    e0Var.c(tVar.t());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    e0Var.c(tVar.t());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(tVar.t()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Integer.valueOf(tVar.t()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void C(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Long.valueOf(jVar.n()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Long.valueOf(jVar.n()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void D(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0709x0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0709x0 x0Var = (C0709x0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    x0Var.c(tVar.u());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    x0Var.c(tVar.u());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(tVar.u()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Long.valueOf(tVar.u()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public Object E(Class cls, H h5) {
        U(2);
        Z0 a3 = W0.f14450c.a(cls);
        Object newInstance = a3.newInstance();
        h(newInstance, a3, h5);
        a3.b(newInstance);
        return newInstance;
    }

    public void F(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 3) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Integer.valueOf(jVar.o()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.o()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else {
            throw C0300y.b();
        }
    }

    public void G(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 2) {
                int F4 = tVar.F();
                W(F4);
                int f9 = tVar.f() + F4;
                do {
                    e0Var.c(tVar.y());
                } while (tVar.f() < f9);
            } else if (i6 == 5) {
                do {
                    e0Var.c(tVar.y());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 2) {
                int F9 = tVar.F();
                W(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Integer.valueOf(tVar.y()));
                } while (tVar.f() < f10);
            } else if (i9 == 5) {
                do {
                    list.add(Integer.valueOf(tVar.y()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void H(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 1) {
            do {
                ((S) vVar).add(Long.valueOf(jVar.p()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 7) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Long.valueOf(jVar.p()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw C0300y.b();
        }
    }

    public void I(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0709x0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0709x0 x0Var = (C0709x0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 1) {
                do {
                    x0Var.c(tVar.z());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int F4 = tVar.F();
                X(F4);
                int f9 = tVar.f() + F4;
                do {
                    x0Var.c(tVar.z());
                } while (tVar.f() < f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(tVar.z()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int F9 = tVar.F();
                X(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Long.valueOf(tVar.z()));
                } while (tVar.f() < f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void J(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.q()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Integer.valueOf(jVar.q()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void K(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    e0Var.c(tVar.A());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    e0Var.c(tVar.A());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(tVar.A()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Integer.valueOf(tVar.A()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void L(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Long.valueOf(jVar.r()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Long.valueOf(jVar.r()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void M(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0709x0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0709x0 x0Var = (C0709x0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    x0Var.c(tVar.B());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    x0Var.c(tVar.B());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(tVar.B()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Long.valueOf(tVar.B()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void N(C0297v vVar, boolean z9) {
        String str;
        int u9;
        if ((this.f1836b & 7) == 2) {
            do {
                C0286j jVar = (C0286j) this.f1839e;
                if (z9) {
                    U(2);
                    str = jVar.t();
                } else {
                    U(2);
                    str = jVar.s();
                }
                ((S) vVar).add(str);
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
            return;
        }
        throw C0300y.b();
    }

    public void O(List list, boolean z9) {
        String str;
        int E9;
        int E10;
        if ((this.f1836b & 7) == 2) {
            boolean z10 = list instanceof C0699s0;
            C0700t tVar = (C0700t) this.f1839e;
            if (!z10 || z9) {
                do {
                    if (z9) {
                        U(2);
                        str = tVar.D();
                    } else {
                        U(2);
                        str = tVar.C();
                    }
                    list.add(str);
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
                return;
            }
            C0699s0 s0Var = (C0699s0) list;
            do {
                s0Var.o(l());
                if (!tVar.g()) {
                    E10 = tVar.E();
                } else {
                    return;
                }
            } while (E10 == this.f1836b);
            this.f1838d = E10;
            return;
        }
        throw C0694p0.c();
    }

    public void P(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.v()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Integer.valueOf(jVar.v()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void Q(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    e0Var.c(tVar.F());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    e0Var.c(tVar.F());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(tVar.F()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Integer.valueOf(tVar.F()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void R(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Long.valueOf(jVar.w()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Long.valueOf(jVar.w()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void S(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0709x0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0709x0 x0Var = (C0709x0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    x0Var.c(tVar.G());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    x0Var.c(tVar.G());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(tVar.G()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Long.valueOf(tVar.G()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void T(int i6) {
        switch (this.f1835a) {
            case 1:
                if (((C0286j) this.f1839e).b() != i6) {
                    throw C0300y.e();
                }
                return;
            default:
                if (((C0700t) this.f1839e).f() != i6) {
                    throw C0694p0.g();
                }
                return;
        }
    }

    public void U(int i6) {
        switch (this.f1835a) {
            case 1:
                if ((this.f1836b & 7) != i6) {
                    throw C0300y.b();
                }
                return;
            default:
                if ((this.f1836b & 7) != i6) {
                    throw C0694p0.c();
                }
                return;
        }
    }

    public boolean V() {
        int i6;
        int i9;
        switch (this.f1835a) {
            case 1:
                C0286j jVar = (C0286j) this.f1839e;
                if (jVar.c() || (i6 = this.f1836b) == this.f1837c) {
                    return false;
                }
                return jVar.x(i6);
            default:
                C0700t tVar = (C0700t) this.f1839e;
                if (tVar.g() || (i9 = this.f1836b) == this.f1837c) {
                    return false;
                }
                return tVar.H(i9);
        }
    }

    public void a(i iVar) {
        Object[] objArr = (Object[]) this.f1839e;
        int i6 = this.f1837c;
        objArr[i6] = iVar;
        int i9 = this.f1838d & (i6 + 1);
        this.f1837c = i9;
        int i10 = this.f1836b;
        if (i9 == i10) {
            int length = objArr.length;
            int i11 = length - i10;
            int i12 = length << 1;
            if (i12 >= 0) {
                Object[] objArr2 = new Object[i12];
                m.Z(0, i10, length, objArr, objArr2);
                m.Z(i11, 0, this.f1836b, (Object[]) this.f1839e, objArr2);
                this.f1839e = objArr2;
                this.f1836b = 0;
                this.f1837c = length;
                this.f1838d = i12 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public void b(int i6, int i9) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        } else if (i9 >= 0) {
            int i10 = this.f1838d;
            int i11 = i10 * 2;
            int[] iArr = (int[]) this.f1839e;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f1839e = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i11 >= iArr.length) {
                int[] iArr3 = new int[(i10 * 4)];
                this.f1839e = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = (int[]) this.f1839e;
            iArr4[i11] = i6;
            iArr4[i11 + 1] = i9;
            this.f1838d++;
        } else {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
    }

    public void c(RecyclerView recyclerView, boolean z9) {
        this.f1838d = 0;
        int[] iArr = (int[]) this.f1839e;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        Y y8 = recyclerView.f7768n;
        if (recyclerView.f7767m != null && y8 != null && y8.f1605i) {
            if (z9) {
                if (!recyclerView.f7760e.h()) {
                    y8.i(recyclerView.f7767m.a(), this);
                }
            } else if (!recyclerView.N()) {
                y8.h(this.f1836b, this.f1837c, recyclerView.v0, this);
            }
            int i6 = this.f1838d;
            if (i6 > y8.j) {
                y8.j = i6;
                y8.f1606k = z9;
                recyclerView.f7758c.m();
            }
        }
    }

    public int d() {
        switch (this.f1835a) {
            case 1:
                int i6 = this.f1838d;
                if (i6 != 0) {
                    this.f1836b = i6;
                    this.f1838d = 0;
                } else {
                    this.f1836b = ((C0286j) this.f1839e).u();
                }
                int i9 = this.f1836b;
                if (i9 == 0 || i9 == this.f1837c) {
                    return Integer.MAX_VALUE;
                }
                return i9 >>> 3;
            default:
                int i10 = this.f1838d;
                if (i10 != 0) {
                    this.f1836b = i10;
                    this.f1838d = 0;
                } else {
                    this.f1836b = ((C0700t) this.f1839e).E();
                }
                int i11 = this.f1836b;
                if (i11 == 0 || i11 == this.f1837c) {
                    return Integer.MAX_VALUE;
                }
                return i11 >>> 3;
        }
    }

    public void e(Object obj, U u9, C0289m mVar) {
        int i6 = this.f1837c;
        this.f1837c = ((this.f1836b >>> 3) << 3) | 4;
        try {
            u9.f(obj, this, mVar);
            if (this.f1836b != this.f1837c) {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.f1837c = i6;
        }
    }

    public void f(Object obj, Z0 z0, H h5) {
        int i6 = this.f1837c;
        this.f1837c = ((this.f1836b >>> 3) << 3) | 4;
        try {
            z0.i(obj, this, h5);
            if (this.f1836b != this.f1837c) {
                throw C0694p0.f();
            }
        } finally {
            this.f1837c = i6;
        }
    }

    public void g(Object obj, U u9, C0289m mVar) {
        C0286j jVar = (C0286j) this.f1839e;
        int v9 = jVar.v();
        if (jVar.f7453a < 100) {
            int e9 = jVar.e(v9);
            jVar.f7453a++;
            u9.f(obj, this, mVar);
            jVar.a(0);
            jVar.f7453a--;
            jVar.d(e9);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void h(Object obj, Z0 z0, H h5) {
        C0700t tVar = (C0700t) this.f1839e;
        int F4 = tVar.F();
        if (tVar.f14563a < 100) {
            int k2 = tVar.k(F4);
            tVar.f14563a++;
            z0.i(obj, this, h5);
            tVar.a(0);
            tVar.f14563a--;
            tVar.j(k2);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public void i(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Boolean.valueOf(jVar.f()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Boolean.valueOf(jVar.f()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void j(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0682k;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0682k kVar = (C0682k) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    kVar.c(tVar.l());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    kVar.c(tVar.l());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Boolean.valueOf(tVar.l()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Boolean.valueOf(tVar.l()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public C0283g k() {
        U(2);
        return ((C0286j) this.f1839e).g();
    }

    public C0691o l() {
        U(2);
        return ((C0700t) this.f1839e).m();
    }

    public void m(C0297v vVar) {
        int u9;
        if ((this.f1836b & 7) == 2) {
            do {
                ((S) vVar).add(k());
                C0286j jVar = (C0286j) this.f1839e;
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
            return;
        }
        throw C0300y.b();
    }

    public void n(List list) {
        int E9;
        if ((this.f1836b & 7) == 2) {
            do {
                list.add(l());
                C0700t tVar = (C0700t) this.f1839e;
                if (!tVar.g()) {
                    E9 = tVar.E();
                } else {
                    return;
                }
            } while (E9 == this.f1836b);
            this.f1838d = E9;
            return;
        }
        throw C0694p0.c();
    }

    public void o(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 1) {
            do {
                ((S) vVar).add(Double.valueOf(jVar.h()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 7) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Double.valueOf(jVar.h()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw C0300y.b();
        }
    }

    public void p(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0708x;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0708x xVar = (C0708x) list;
            int i6 = this.f1836b & 7;
            if (i6 == 1) {
                do {
                    xVar.c(tVar.n());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int F4 = tVar.F();
                X(F4);
                int f9 = tVar.f() + F4;
                do {
                    xVar.c(tVar.n());
                } while (tVar.f() < f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 1) {
                do {
                    list.add(Double.valueOf(tVar.n()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int F9 = tVar.F();
                X(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Double.valueOf(tVar.n()));
                } while (tVar.f() < f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void q(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 0) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.i()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int b9 = jVar.b() + jVar.v();
            do {
                ((S) vVar).add(Integer.valueOf(jVar.i()));
            } while (jVar.b() < b9);
            T(b9);
        } else {
            throw C0300y.b();
        }
    }

    public void r(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 0) {
                do {
                    e0Var.c(tVar.o());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int f9 = tVar.f() + tVar.F();
                do {
                    e0Var.c(tVar.o());
                } while (tVar.f() < f9);
                T(f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(tVar.o()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int f10 = tVar.f() + tVar.F();
                do {
                    list.add(Integer.valueOf(tVar.o()));
                } while (tVar.f() < f10);
                T(f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public Object s(p0 p0Var, Class cls, C0289m mVar) {
        int ordinal = p0Var.ordinal();
        C0286j jVar = (C0286j) this.f1839e;
        switch (ordinal) {
            case 0:
                U(1);
                return Double.valueOf(jVar.h());
            case 1:
                U(5);
                return Float.valueOf(jVar.l());
            case 2:
                U(0);
                return Long.valueOf(jVar.n());
            case 3:
                U(0);
                return Long.valueOf(jVar.w());
            case 4:
                U(0);
                return Integer.valueOf(jVar.m());
            case 5:
                U(1);
                return Long.valueOf(jVar.k());
            case 6:
                U(5);
                return Integer.valueOf(jVar.j());
            case 7:
                U(0);
                return Boolean.valueOf(jVar.f());
            case 8:
                U(2);
                return jVar.t();
            case 10:
                U(2);
                U a3 = Q.f7380c.a(cls);
                C0296u newInstance = a3.newInstance();
                g(newInstance, a3, mVar);
                a3.b(newInstance);
                return newInstance;
            case 11:
                return k();
            case 12:
                U(0);
                return Integer.valueOf(jVar.v());
            case 13:
                U(0);
                return Integer.valueOf(jVar.i());
            case 14:
                U(5);
                return Integer.valueOf(jVar.o());
            case 15:
                U(1);
                return Long.valueOf(jVar.p());
            case 16:
                U(0);
                return Integer.valueOf(jVar.q());
            case 17:
                U(0);
                return Long.valueOf(jVar.r());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public Object t(J1 j12, Class cls, H h5) {
        int ordinal = j12.ordinal();
        C0700t tVar = (C0700t) this.f1839e;
        switch (ordinal) {
            case 0:
                U(1);
                return Double.valueOf(tVar.n());
            case 1:
                U(5);
                return Float.valueOf(tVar.r());
            case 2:
                U(0);
                return Long.valueOf(tVar.u());
            case 3:
                U(0);
                return Long.valueOf(tVar.G());
            case 4:
                U(0);
                return Integer.valueOf(tVar.t());
            case 5:
                U(1);
                return Long.valueOf(tVar.q());
            case 6:
                U(5);
                return Integer.valueOf(tVar.p());
            case 7:
                U(0);
                return Boolean.valueOf(tVar.l());
            case 8:
                U(2);
                return tVar.D();
            case 10:
                return E(cls, h5);
            case 11:
                return l();
            case 12:
                U(0);
                return Integer.valueOf(tVar.F());
            case 13:
                U(0);
                return Integer.valueOf(tVar.o());
            case 14:
                U(5);
                return Integer.valueOf(tVar.y());
            case 15:
                U(1);
                return Long.valueOf(tVar.z());
            case 16:
                U(0);
                return Integer.valueOf(tVar.A());
            case 17:
                U(0);
                return Long.valueOf(tVar.B());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public void u(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 3) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Integer.valueOf(jVar.j()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((S) vVar).add(Integer.valueOf(jVar.j()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else {
            throw C0300y.b();
        }
    }

    public void v(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0665e0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0665e0 e0Var = (C0665e0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 2) {
                int F4 = tVar.F();
                W(F4);
                int f9 = tVar.f() + F4;
                do {
                    e0Var.c(tVar.p());
                } while (tVar.f() < f9);
            } else if (i6 == 5) {
                do {
                    e0Var.c(tVar.p());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 2) {
                int F9 = tVar.F();
                W(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Integer.valueOf(tVar.p()));
                } while (tVar.f() < f10);
            } else if (i9 == 5) {
                do {
                    list.add(Integer.valueOf(tVar.p()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void w(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 1) {
            do {
                ((S) vVar).add(Long.valueOf(jVar.k()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 7) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Long.valueOf(jVar.k()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else {
            throw C0300y.b();
        }
    }

    public void x(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof C0709x0;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            C0709x0 x0Var = (C0709x0) list;
            int i6 = this.f1836b & 7;
            if (i6 == 1) {
                do {
                    x0Var.c(tVar.q());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else if (i6 == 2) {
                int F4 = tVar.F();
                X(F4);
                int f9 = tVar.f() + F4;
                do {
                    x0Var.c(tVar.q());
                } while (tVar.f() < f9);
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(tVar.q()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else if (i9 == 2) {
                int F9 = tVar.F();
                X(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Long.valueOf(tVar.q()));
                } while (tVar.f() < f10);
            } else {
                throw C0694p0.c();
            }
        }
    }

    public void y(C0297v vVar) {
        int u9;
        int i6 = this.f1836b & 7;
        C0286j jVar = (C0286j) this.f1839e;
        if (i6 == 2) {
            int v9 = jVar.v();
            if ((v9 & 3) == 0) {
                int b9 = jVar.b() + v9;
                do {
                    ((S) vVar).add(Float.valueOf(jVar.l()));
                } while (jVar.b() < b9);
                return;
            }
            throw new IOException("Failed to parse the message.");
        } else if (i6 == 5) {
            do {
                ((S) vVar).add(Float.valueOf(jVar.l()));
                if (!jVar.c()) {
                    u9 = jVar.u();
                } else {
                    return;
                }
            } while (u9 == this.f1836b);
            this.f1838d = u9;
        } else {
            throw C0300y.b();
        }
    }

    public void z(List list) {
        int E9;
        int E10;
        boolean z9 = list instanceof com.google.protobuf.S;
        C0700t tVar = (C0700t) this.f1839e;
        if (z9) {
            com.google.protobuf.S s3 = (com.google.protobuf.S) list;
            int i6 = this.f1836b & 7;
            if (i6 == 2) {
                int F4 = tVar.F();
                W(F4);
                int f9 = tVar.f() + F4;
                do {
                    s3.c(tVar.r());
                } while (tVar.f() < f9);
            } else if (i6 == 5) {
                do {
                    s3.c(tVar.r());
                    if (!tVar.g()) {
                        E10 = tVar.E();
                    } else {
                        return;
                    }
                } while (E10 == this.f1836b);
                this.f1838d = E10;
            } else {
                throw C0694p0.c();
            }
        } else {
            int i9 = this.f1836b & 7;
            if (i9 == 2) {
                int F9 = tVar.F();
                W(F9);
                int f10 = tVar.f() + F9;
                do {
                    list.add(Float.valueOf(tVar.r()));
                } while (tVar.f() < f10);
            } else if (i9 == 5) {
                do {
                    list.add(Float.valueOf(tVar.r()));
                    if (!tVar.g()) {
                        E9 = tVar.E();
                    } else {
                        return;
                    }
                } while (E9 == this.f1836b);
                this.f1838d = E9;
            } else {
                throw C0694p0.c();
            }
        }
    }

    public C0024w(C0286j jVar) {
        this.f1835a = 1;
        this.f1838d = 0;
        Charset charset = C0298w.f7495a;
        this.f1839e = jVar;
        jVar.f7454b = this;
    }

    public C0024w(C0700t tVar) {
        this.f1835a = 2;
        this.f1838d = 0;
        C0690n0.a(tVar, "input");
        this.f1839e = tVar;
        tVar.f14564b = this;
    }
}
