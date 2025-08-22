package h1;

import B1.m;
import D8.a;
import I7.o;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.net.ConnectivityManager;
import android.os.Build;
import c1.G;
import f0.C0911s;
import i1.C1110d;
import i1.e;
import i1.f;
import i1.g;
import i8.C1124C;
import i8.C1136g;
import j1.C1275a;
import j1.C1280f;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import l1.q;
import r1.t;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f16896a;

    public n() {
        this.f16896a = new ArrayList();
    }

    public void a(Path path) {
        ArrayList arrayList = this.f16896a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t tVar = (t) arrayList.get(size);
            Matrix matrix = m.f388a;
            if (tVar != null && !tVar.f22789a) {
                m.a(path, tVar.f22792d.l() / 100.0f, tVar.f22793e.l() / 100.0f, tVar.f22794f.l() / 360.0f);
            }
        }
    }

    public boolean b(q qVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16896a.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((e) next).c(qVar)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            G b9 = G.b();
            int i6 = p.f16901a;
            I7.n.b0(arrayList, (String) null, (String) null, (String) null, C1036k.f16890h, 31);
            b9.getClass();
        }
        return arrayList.isEmpty();
    }

    public C1136g c(q qVar) {
        k.f(qVar, "spec");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16896a.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((e) next).b(qVar)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(o.L(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((e) it2.next()).a(qVar.j));
        }
        return C1124C.e(new C0911s((C1136g[]) I7.n.p0(arrayList2).toArray(new C1136g[0]), 1));
    }

    public n(a aVar) {
        C1032g gVar;
        k.f(aVar, "trackers");
        C1110d dVar = new C1110d((C1280f) aVar.f672d, 0);
        C1110d dVar2 = new C1110d((C1275a) aVar.f673e);
        C1110d dVar3 = new C1110d((C1280f) aVar.f670b, 4);
        C1280f fVar = (C1280f) aVar.f674f;
        C1110d dVar4 = new C1110d(fVar, 2);
        C1110d dVar5 = new C1110d(fVar, 3);
        g gVar2 = new g(fVar);
        f fVar2 = new f(fVar);
        if (Build.VERSION.SDK_INT >= 28) {
            int i6 = p.f16901a;
            Context context = (Context) aVar.f671c;
            k.f(context, "context");
            Object systemService = context.getSystemService("connectivity");
            k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            gVar = new C1032g((ConnectivityManager) systemService);
        } else {
            gVar = null;
        }
        this.f16896a = I7.m.g0(new e[]{dVar, dVar2, dVar3, dVar4, dVar5, gVar2, fVar2, gVar});
    }
}
