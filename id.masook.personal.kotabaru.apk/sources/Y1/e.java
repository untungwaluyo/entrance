package Y1;

import I4.C0093g;
import V3.b;
import com.google.android.gms.internal.measurement.J1;
import d8.l;
import io.sentry.C1236p0;
import io.sentry.C1246q0;
import io.sentry.C1248r0;
import io.sentry.C1251s0;
import io.sentry.C1254t0;
import io.sentry.C1257u0;
import io.sentry.C1260v0;
import io.sentry.C1263w0;
import io.sentry.C1266x0;
import io.sentry.vendor.gson.stream.a;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import q8.C1654t;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6456a;

    public e(int i6) {
        switch (i6) {
            case 1:
                this.f6456a = new ArrayList();
                return;
            case 2:
                this.f6456a = new ArrayList(20);
                return;
            default:
                this.f6456a = new ArrayList();
                return;
        }
    }

    public void a(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "value");
        J1.j(str);
        J1.k(str2, str);
        J1.b(this, str, str2);
    }

    public void b(String str) {
        int K9 = l.K(str, ':', 1, 4);
        if (K9 != -1) {
            String substring = str.substring(0, K9);
            k.e(substring, "substring(...)");
            String substring2 = str.substring(K9 + 1);
            k.e(substring2, "substring(...)");
            c(substring, substring2);
        } else if (str.charAt(0) == ':') {
            String substring3 = str.substring(1);
            k.e(substring3, "substring(...)");
            c("", substring3);
        } else {
            c("", str);
        }
    }

    public void c(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "value");
        J1.b(this, str, str2);
    }

    public void d(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "value");
        J1.j(str);
        c(str, str2);
    }

    public C1654t e() {
        return new C1654t((String[]) this.f6456a.toArray(new String[0]));
    }

    public synchronized H1.k f(Class cls) {
        int size = this.f6456a.size();
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = (d) this.f6456a.get(i6);
            if (dVar.f6454a.isAssignableFrom(cls)) {
                return dVar.f6455b;
            }
        }
        return null;
    }

    public String g(String str) {
        k.f(str, "name");
        ArrayList arrayList = this.f6456a;
        int size = arrayList.size() - 2;
        int u9 = b.u(size, 0, -2);
        if (u9 <= size) {
            while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
                if (size != u9) {
                    size -= 2;
                }
            }
            return (String) arrayList.get(size + 1);
        }
        return null;
    }

    public C1251s0 h() {
        ArrayList arrayList = this.f6456a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (C1251s0) arrayList.get(arrayList.size() - 1);
    }

    public boolean i() {
        if (this.f6456a.size() == 1) {
            return true;
        }
        C1251s0 h5 = h();
        l();
        if (h() instanceof C1260v0) {
            C1260v0 v0Var = (C1260v0) h();
            l();
            C1257u0 u0Var = (C1257u0) h();
            if (v0Var == null || h5 == null || u0Var == null) {
                return false;
            }
            u0Var.f19458a.put(v0Var.f19475a, h5.getValue());
            return false;
        } else if (!(h() instanceof C1254t0)) {
            return false;
        } else {
            C1254t0 t0Var = (C1254t0) h();
            if (h5 == null || t0Var == null) {
                return false;
            }
            t0Var.f19395a.add(h5.getValue());
            return false;
        }
    }

    public boolean j(C1248r0 r0Var) {
        Object i6 = r0Var.i();
        if (h() == null && i6 != null) {
            this.f6456a.add(new C1263w0(i6));
            return true;
        } else if (h() instanceof C1260v0) {
            l();
            ((C1257u0) h()).f19458a.put(((C1260v0) h()).f19475a, i6);
            return false;
        } else if (!(h() instanceof C1254t0)) {
            return false;
        } else {
            ((C1254t0) h()).f19395a.add(i6);
            return false;
        }
    }

    public void k(C1266x0 x0Var) {
        boolean z9;
        int i6 = C1246q0.f19306a[((a) x0Var.f19534b).x0().ordinal()];
        ArrayList arrayList = this.f6456a;
        a aVar = (a) x0Var.f19534b;
        switch (i6) {
            case 1:
                aVar.b();
                arrayList.add(new C1254t0());
                break;
            case 2:
                aVar.r();
                z9 = i();
                break;
            case 3:
                x0Var.e();
                arrayList.add(new C1257u0());
                break;
            case 4:
                x0Var.n();
                z9 = i();
                break;
            case 5:
                arrayList.add(new C1260v0(aVar.r0()));
                break;
            case 6:
                z9 = j(new C1236p0(x0Var, 0));
                break;
            case 7:
                z9 = j(new C0093g((Object) this, (Object) x0Var, 7));
                break;
            case 8:
                z9 = j(new C1236p0(x0Var, 1));
                break;
            case 9:
                aVar.t0();
                z9 = j(new X0.l(9));
                break;
            case 10:
                z9 = true;
                break;
        }
        z9 = false;
        if (!z9) {
            k(x0Var);
        }
    }

    public void l() {
        ArrayList arrayList = this.f6456a;
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public void m(String str) {
        k.f(str, "name");
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f6456a;
            if (i6 < arrayList.size()) {
                if (str.equalsIgnoreCase((String) arrayList.get(i6))) {
                    arrayList.remove(i6);
                    arrayList.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            } else {
                return;
            }
        }
    }
}
