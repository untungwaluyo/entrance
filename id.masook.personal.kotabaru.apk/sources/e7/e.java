package e7;

import B7.b;
import D7.c;
import F7.a;
import H7.j;
import V2.n;
import V7.l;
import b3.C0334A;
import b8.C0420h;
import dagger.android.support.DaggerAppCompatActivity;
import g6.V;
import h0.C1015a;
import i.C1096w;
import i7.C1121a;
import j7.C1300a;
import j7.C1302c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;
import o7.f;

public final class e {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ C0420h[] f15894f;

    /* renamed from: g  reason: collision with root package name */
    public static final n f15895g = new n(26);

    /* renamed from: a  reason: collision with root package name */
    public final b f15896a;

    /* renamed from: b  reason: collision with root package name */
    public final o7.e f15897b;

    /* renamed from: c  reason: collision with root package name */
    public final j f15898c;

    /* renamed from: d  reason: collision with root package name */
    public final n f15899d;

    /* renamed from: e  reason: collision with root package name */
    public final C0334A f15900e;

    static {
        o oVar = new o(u.a(e.class), "orientationSensor", "getOrientationSensor()Lio/fotoapparat/hardware/orientation/OrientationSensor;");
        u.f20331a.getClass();
        f15894f = new C0420h[]{oVar};
    }

    public e(DaggerAppCompatActivity daggerAppCompatActivity, a aVar, c cVar) {
        DaggerAppCompatActivity daggerAppCompatActivity2 = daggerAppCompatActivity;
        s7.j jVar = s7.j.f23252a;
        C1300a aVar2 = new C1300a((l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, (l) null, 1023);
        C0877a aVar3 = C0877a.f15888h;
        C0334A a3 = new C0334A(28);
        k.g(aVar, "view");
        n nVar = f15895g;
        k.g(nVar, "executor");
        this.f15899d = nVar;
        this.f15900e = a3;
        this.f15896a = new b(aVar3, 8);
        this.f15897b = new o7.e(a3, new C1096w(daggerAppCompatActivity2), jVar, aVar, nVar, aVar2, cVar);
        this.f15898c = new j(new B7.a(this, daggerAppCompatActivity2, 1));
        C0334A.h();
    }

    public final void a() {
        this.f15900e.getClass();
        C0334A.h();
        this.f15899d.g(new C1121a(new C0878b(this, 0)));
    }

    public final void b() {
        this.f15900e.getClass();
        C0334A.h();
        n nVar = this.f15899d;
        LinkedList linkedList = (LinkedList) nVar.f5930b;
        ArrayList arrayList = new ArrayList();
        for (Object next : linkedList) {
            Future future = (Future) next;
            if (!future.isCancelled() && !future.isDone()) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        linkedList.clear();
        nVar.g(new C1121a(new C0878b(this, 1)));
    }

    public final void c(c cVar, C1300a aVar) {
        this.f15900e.getClass();
        C0334A.h();
        this.f15899d.g(new C1121a(true, new c(this, cVar, aVar, 0)));
    }

    public final C1015a d() {
        C0334A a3 = this.f15900e;
        a3.getClass();
        C0334A.h();
        Future g5 = this.f15899d.g(new C1121a(true, new h(0, this.f15897b, (Class) null, (String) null, (String) null, 0)));
        ExecutorService executorService = f.f21358c;
        k.b(executorService, "pendingResultExecutor");
        return new C1015a((Object) new V(g5, a3, executorService));
    }

    public final void e(C1302c cVar) {
        this.f15899d.g(new C1121a(true, new B7.a(this, cVar, 2)));
    }
}
