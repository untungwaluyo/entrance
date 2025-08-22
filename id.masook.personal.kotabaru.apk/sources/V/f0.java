package V;

import M.c;
import androidx.core.view.WindowInsetsCompat;

public abstract class f0 {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsCompat f5840a;

    /* renamed from: b  reason: collision with root package name */
    public c[] f5841b;

    public f0() {
        this(new WindowInsetsCompat((WindowInsetsCompat) null));
    }

    public final void a() {
        c[] cVarArr = this.f5841b;
        if (cVarArr != null) {
            c cVar = cVarArr[0];
            c cVar2 = cVarArr[1];
            WindowInsetsCompat windowInsetsCompat = this.f5840a;
            if (cVar2 == null) {
                cVar2 = windowInsetsCompat.e(2);
            }
            if (cVar == null) {
                cVar = windowInsetsCompat.e(1);
            }
            g(c.a(cVar, cVar2));
            c cVar3 = this.f5841b[n0.b(16)];
            if (cVar3 != null) {
                f(cVar3);
            }
            c cVar4 = this.f5841b[n0.b(32)];
            if (cVar4 != null) {
                d(cVar4);
            }
            c cVar5 = this.f5841b[n0.b(64)];
            if (cVar5 != null) {
                h(cVar5);
            }
        }
    }

    public abstract WindowInsetsCompat b();

    public void c(int i6, c cVar) {
        if (this.f5841b == null) {
            this.f5841b = new c[10];
        }
        for (int i9 = 1; i9 <= 512; i9 <<= 1) {
            if ((i6 & i9) != 0) {
                this.f5841b[n0.b(i9)] = cVar;
            }
        }
    }

    public abstract void e(c cVar);

    public abstract void g(c cVar);

    public f0(WindowInsetsCompat windowInsetsCompat) {
        this.f5840a = windowInsetsCompat;
    }

    public void d(c cVar) {
    }

    public void f(c cVar) {
    }

    public void h(c cVar) {
    }
}
