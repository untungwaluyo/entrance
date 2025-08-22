package r1;

import java.util.List;
import p1.u;
import s1.C1710a;
import s1.e;
import s1.i;
import w1.C1818j;
import w1.C1819k;
import x1.b;

public final class q implements C1710a, c {

    /* renamed from: a  reason: collision with root package name */
    public final u f22774a;

    /* renamed from: b  reason: collision with root package name */
    public final e f22775b;

    /* renamed from: c  reason: collision with root package name */
    public C1819k f22776c;

    public q(u uVar, b bVar, C1818j jVar) {
        this.f22774a = uVar;
        jVar.getClass();
        i n5 = jVar.f23853a.f();
        this.f22775b = n5;
        bVar.d(n5);
        n5.a(this);
    }

    public static int d(int i6, int i9) {
        int i10 = i6 / i9;
        if ((i6 ^ i9) < 0 && i10 * i9 != i6) {
            i10--;
        }
        return i6 - (i10 * i9);
    }

    public final void b() {
        this.f22774a.invalidateSelf();
    }

    public final void c(List list, List list2) {
    }
}
