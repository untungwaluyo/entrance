package H4;

import a4.C0262a;
import a4.b;
import a4.c;
import b4.d;
import b4.p;
import f8.C0966w;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

public final class a implements d {

    /* renamed from: b  reason: collision with root package name */
    public static final a f1992b = new a(0);

    /* renamed from: c  reason: collision with root package name */
    public static final a f1993c = new a(1);

    /* renamed from: d  reason: collision with root package name */
    public static final a f1994d = new a(2);

    /* renamed from: e  reason: collision with root package name */
    public static final a f1995e = new a(3);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1996a;

    public /* synthetic */ a(int i6) {
        this.f1996a = i6;
    }

    public final Object h(D8.a aVar) {
        switch (this.f1996a) {
            case 0:
                Object e9 = aVar.e(new p(C0262a.class, Executor.class));
                k.e(e9, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return C0966w.j((Executor) e9);
            case 1:
                Object e10 = aVar.e(new p(c.class, Executor.class));
                k.e(e10, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return C0966w.j((Executor) e10);
            case 2:
                Object e11 = aVar.e(new p(b.class, Executor.class));
                k.e(e11, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return C0966w.j((Executor) e11);
            default:
                Object e12 = aVar.e(new p(a4.d.class, Executor.class));
                k.e(e12, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return C0966w.j((Executor) e12);
        }
    }
}
