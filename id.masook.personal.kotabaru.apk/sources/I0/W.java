package I0;

import A6.f;
import H7.j;
import I7.n;
import I7.w;
import S0.h;
import android.os.Build;
import c1.C0432a;
import c1.C0436e;
import c1.C0443l;
import c1.E;
import c1.I;
import c1.L;
import d8.l;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import l1.q;

public abstract class W {

    /* renamed from: a  reason: collision with root package name */
    public Object f2245a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2246b;

    /* renamed from: c  reason: collision with root package name */
    public final Serializable f2247c;

    public W(L l5) {
        k.f(l5, "database");
        this.f2245a = l5;
        this.f2246b = new AtomicBoolean(false);
        this.f2247c = new j(new f(this, 8));
    }

    public h a() {
        ((L) this.f2245a).a();
        if (((AtomicBoolean) this.f2246b).compareAndSet(false, true)) {
            return (h) ((j) this.f2247c).getValue();
        }
        return d();
    }

    public L b() {
        boolean z9;
        String str;
        L c9 = c();
        C0436e eVar = ((q) this.f2246b).j;
        int i6 = Build.VERSION.SDK_INT;
        if ((i6 < 24 || !eVar.a()) && !eVar.f9022e && !eVar.f9020c && (i6 < 23 || !eVar.f9021d)) {
            z9 = false;
        } else {
            z9 = true;
        }
        q qVar = (q) this.f2246b;
        if (qVar.f20399q) {
            if (z9) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            } else if (qVar.f20390g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        if (qVar.x == null) {
            List X2 = l.X(qVar.f20386c, new String[]{"."}, 6);
            if (X2.size() == 1) {
                str = (String) X2.get(0);
            } else {
                str = (String) n.c0(X2);
            }
            if (str.length() > 127) {
                str = l.d0(127, str);
            }
            qVar.x = str;
        }
        UUID randomUUID = UUID.randomUUID();
        k.e(randomUUID, "randomUUID()");
        this.f2245a = randomUUID;
        String uuid = randomUUID.toString();
        k.e(uuid, "id.toString()");
        q qVar2 = (q) this.f2246b;
        k.f(qVar2, "other");
        I i9 = qVar2.f20385b;
        C0443l lVar = r4;
        C0443l lVar2 = new C0443l(qVar2.f20388e);
        C0443l lVar3 = r4;
        C0443l lVar4 = new C0443l(qVar2.f20389f);
        long j = qVar2.f20391h;
        long j5 = qVar2.f20392i;
        C0436e eVar2 = r4;
        C0436e eVar3 = new C0436e(qVar2.j);
        L l5 = c9;
        this.f2246b = new q(uuid, i9, qVar2.f20386c, qVar2.f20387d, lVar, lVar3, qVar2.f20390g, j, j5, eVar2, qVar2.f20393k, qVar2.f20394l, qVar2.f20395m, qVar2.f20396n, qVar2.f20397o, qVar2.f20398p, qVar2.f20399q, qVar2.f20400r, qVar2.f20401s, qVar2.f20403u, qVar2.f20404v, qVar2.f20405w, qVar2.x, 524288);
        return l5;
    }

    public abstract L c();

    public h d() {
        String e9 = e();
        L l5 = (L) this.f2245a;
        l5.getClass();
        l5.a();
        l5.b();
        return l5.k().i0().N(e9);
    }

    public abstract String e();

    public void f(h hVar) {
        k.f(hVar, "statement");
        if (hVar == ((h) ((j) this.f2247c).getValue())) {
            ((AtomicBoolean) this.f2246b).set(false);
        }
    }

    public W(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        k.e(randomUUID, "randomUUID()");
        this.f2245a = randomUUID;
        String uuid = ((UUID) this.f2245a).toString();
        k.e(uuid, "id.toString()");
        this.f2246b = new q(uuid, (I) null, cls.getName(), (String) null, (C0443l) null, (C0443l) null, 0, 0, 0, (C0436e) null, 0, (C0432a) null, 0, 0, 0, 0, false, (E) null, 0, 0, 0, 0, (String) null, 16777210);
        LinkedHashSet linkedHashSet = new LinkedHashSet(w.H(1));
        linkedHashSet.add(new String[]{cls.getName()}[0]);
        this.f2247c = linkedHashSet;
    }
}
