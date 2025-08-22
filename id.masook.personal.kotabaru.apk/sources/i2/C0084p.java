package I2;

import F2.b;
import G2.g;
import G2.h;

/* renamed from: I2.p  reason: case insensitive filesystem */
public final class C0084p implements C0072d, C0070b, C0071c {

    /* renamed from: b  reason: collision with root package name */
    public static C0084p f2540b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0085q f2541c = new C0085q(0, false, false, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public Object f2542a;

    public /* synthetic */ C0084p(Object obj) {
        this.f2542a = obj;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, I2.p] */
    public static synchronized C0084p b() {
        C0084p pVar;
        synchronized (C0084p.class) {
            try {
                if (f2540b == null) {
                    f2540b = new Object();
                }
                pVar = f2540b;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return pVar;
    }

    public void a(b bVar) {
        boolean z9;
        if (bVar.f1132b == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        C0073e eVar = (C0073e) this.f2542a;
        if (z9) {
            eVar.e((C0079k) null, eVar.s());
            return;
        }
        C0071c cVar = eVar.f2489p;
        if (cVar != null) {
            cVar.g(bVar);
        }
    }

    public void d(int i6) {
        ((g) this.f2542a).d(i6);
    }

    public void e() {
        ((g) this.f2542a).e();
    }

    public void g(b bVar) {
        ((h) this.f2542a).g(bVar);
    }
}
