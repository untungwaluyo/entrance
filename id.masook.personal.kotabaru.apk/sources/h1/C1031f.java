package h1;

import C0.b;
import H7.r;
import L7.d;
import L7.i;
import M7.a;
import N7.j;
import V7.p;
import W1.q;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import c1.C0436e;
import c1.G;
import d8.s;
import e7.c;
import f8.C0965v;
import f8.C0966w;
import h8.v;
import h8.w;
import java.util.LinkedHashMap;

/* renamed from: h1.f  reason: case insensitive filesystem */
public final class C1031f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f16878e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f16879f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0436e f16880g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1032g f16881h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1031f(C0436e eVar, C1032g gVar, d dVar) {
        super(2, dVar);
        this.f16880g = eVar;
        this.f16881h = gVar;
    }

    public final d d(d dVar, Object obj) {
        C1031f fVar = new C1031f(this.f16880g, this.f16881h, dVar);
        fVar.f16879f = obj;
        return fVar;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.internal.q, java.lang.Object] */
    public final Object g(Object obj) {
        c cVar;
        Object obj2 = a.f4149a;
        int i6 = this.f16878e;
        if (i6 == 0) {
            com.bumptech.glide.c.p(obj);
            w wVar = (w) this.f16879f;
            NetworkRequest networkRequest = this.f16880g.f9019b.f20521a;
            if (networkRequest == null) {
                v vVar = (v) wVar;
                vVar.getClass();
                vVar.f((Throwable) null);
                return r.f2055a;
            }
            b bVar = new b((Object) C0966w.q(wVar, (i) null, (C0965v) null, new C1030e(this.f16881h, wVar, (d) null), 3), (Object) wVar, 4);
            if (Build.VERSION.SDK_INT >= 30) {
                C1035j jVar = C1035j.f16887a;
                ConnectivityManager connectivityManager = this.f16881h.f16882a;
                jVar.getClass();
                synchronized (C1035j.f16888b) {
                    LinkedHashMap linkedHashMap = C1035j.f16889c;
                    boolean isEmpty = linkedHashMap.isEmpty();
                    linkedHashMap.put(bVar, networkRequest);
                    if (isEmpty) {
                        G b9 = G.b();
                        int i9 = p.f16901a;
                        b9.getClass();
                        connectivityManager.registerDefaultNetworkCallback(jVar);
                    }
                }
                cVar = new c(bVar, connectivityManager, jVar, 2);
            } else {
                int i10 = q.f6175c;
                ConnectivityManager connectivityManager2 = this.f16881h.f16882a;
                q qVar = new q(bVar);
                ? obj3 = new Object();
                try {
                    G b10 = G.b();
                    int i11 = p.f16901a;
                    b10.getClass();
                    connectivityManager2.registerNetworkCallback(networkRequest, qVar);
                    obj3.f20327a = true;
                } catch (RuntimeException e9) {
                    if (s.v(e9.getClass().getName(), "TooManyRequestsException", false)) {
                        G b11 = G.b();
                        int i12 = p.f16901a;
                        b11.getClass();
                        bVar.invoke(new C1027b(7));
                    } else {
                        throw e9;
                    }
                }
                cVar = new c(obj3, connectivityManager2, qVar, 1);
            }
            C1029d dVar = new C1029d(0, cVar);
            this.f16878e = 1;
            if (h8.c.b(wVar, dVar, this) == obj2) {
                return obj2;
            }
        } else if (i6 == 1) {
            com.bumptech.glide.c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1031f) d((d) obj2, (w) obj)).g(r.f2055a);
    }
}
