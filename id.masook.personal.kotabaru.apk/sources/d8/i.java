package d8;

import A8.h;
import H7.r;
import V7.a;
import java.io.IOException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import t8.C1744b;
import x8.C;
import x8.C1846b;
import x8.p;
import x8.q;
import x8.y;

public final /* synthetic */ class i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15800b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f15801c;

    public /* synthetic */ i(Object obj, Object obj2, int i6) {
        this.f15799a = i6;
        this.f15800b = obj;
        this.f15801c = obj2;
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final Object invoke() {
        long a3;
        int i6;
        int i9;
        y[] yVarArr;
        switch (this.f15799a) {
            case 0:
                return ((k) this.f15800b).a((String) this.f15801c);
            case 1:
                q qVar = (q) this.f15800b;
                y yVar = (y) this.f15801c;
                try {
                    qVar.f24263a.c(yVar);
                } catch (IOException e9) {
                    h hVar = h.f160a;
                    h.f160a.j(4, "Http2Connection.Listener failure for " + qVar.f24265c, e9);
                    try {
                        yVar.c(C1846b.PROTOCOL_ERROR, e9);
                    } catch (IOException unused) {
                    }
                }
                return r.f2055a;
            case 2:
                C c9 = (C) this.f15801c;
                ? obj = new Object();
                q qVar2 = ((p) this.f15800b).f24261b;
                synchronized (qVar2.f24284w) {
                    synchronized (qVar2) {
                        try {
                            C c10 = qVar2.f24279r;
                            C c11 = new C();
                            c11.b(c10);
                            c11.b(c9);
                            obj.f20330a = c11;
                            a3 = ((long) c11.a()) - ((long) c10.a());
                            i9 = (a3 > 0 ? 1 : (a3 == 0 ? 0 : -1));
                            if (i9 != 0) {
                                if (!qVar2.f24264b.isEmpty()) {
                                    yVarArr = (y[]) qVar2.f24264b.values().toArray(new y[0]);
                                    C c12 = (C) obj.f20330a;
                                    k.f(c12, "<set-?>");
                                    qVar2.f24279r = c12;
                                    C1744b.c(qVar2.j, qVar2.f24265c + " onSettings", new i(qVar2, obj, 3));
                                }
                            }
                            yVarArr = null;
                            C c122 = (C) obj.f20330a;
                            k.f(c122, "<set-?>");
                            qVar2.f24279r = c122;
                            C1744b.c(qVar2.j, qVar2.f24265c + " onSettings", new i(qVar2, obj, 3));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        qVar2.f24284w.a((C) obj.f20330a);
                    } catch (IOException e10) {
                        C1846b bVar = C1846b.PROTOCOL_ERROR;
                        qVar2.a(bVar, bVar, e10);
                    }
                }
                if (yVarArr != null) {
                    for (y yVar2 : yVarArr) {
                        synchronized (yVar2) {
                            yVar2.f24319e += a3;
                            if (i9 > 0) {
                                yVar2.notifyAll();
                            }
                        }
                    }
                }
                return r.f2055a;
            default:
                q qVar3 = (q) this.f15800b;
                qVar3.f24263a.b(qVar3, (C) ((t) this.f15801c).f20330a);
                return r.f2055a;
        }
    }
}
