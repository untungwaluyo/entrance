package I;

import I2.D;
import I4.w;
import K1.h;
import M2.a;
import android.content.Context;
import b3.A0;
import b3.C0381p0;
import b3.C0389s0;
import b3.Y;
import d2.m;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import v1.e;

public abstract class y implements A0, e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2147a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2148b;

    public y(C0389s0 s0Var) {
        this.f2147a = 2;
        D.g(s0Var);
        this.f2148b = s0Var;
    }

    public Y a() {
        throw null;
    }

    public C0381p0 c() {
        throw null;
    }

    public Context d() {
        throw null;
    }

    public a e() {
        throw null;
    }

    public F3.e g() {
        throw null;
    }

    public List h() {
        return (List) this.f2148b;
    }

    public boolean i() {
        List list = (List) this.f2148b;
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() != 1 || !((C1.a) list.get(0)).c()) {
            return false;
        }
        return true;
    }

    public abstract void j(w wVar);

    public abstract String k();

    public void l(h hVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f2148b;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(hVar);
        }
    }

    public void m() {
        C0381p0 p0Var = ((C0389s0) this.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
    }

    public String toString() {
        switch (this.f2147a) {
            case 3:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.f2148b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public y(int i6) {
        this.f2147a = i6;
        switch (i6) {
            case 1:
                char[] cArr = m.f15672a;
                this.f2148b = new ArrayDeque(20);
                return;
            default:
                return;
        }
    }

    public y(List list) {
        this.f2147a = 3;
        this.f2148b = list;
    }
}
