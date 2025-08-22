package w8;

import I8.C0109i;
import I8.G;
import I8.I;
import I8.r;
import java.io.IOException;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1651q;
import q8.C1654t;
import q8.C1656v;
import v8.e;

public abstract class a implements G {

    /* renamed from: a  reason: collision with root package name */
    public final C1656v f23931a;

    /* renamed from: b  reason: collision with root package name */
    public final r f23932b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23933c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ g f23934d;

    public a(g gVar, C1656v vVar) {
        k.f(vVar, "url");
        this.f23934d = gVar;
        this.f23931a = vVar;
        this.f23932b = new r(gVar.f23950c.f2850a.G());
    }

    public final I G() {
        return this.f23932b;
    }

    public final void a(C1654t tVar) {
        C1619C c9;
        C1651q qVar;
        k.f(tVar, "trailers");
        g gVar = this.f23934d;
        int i6 = gVar.f23952e;
        if (i6 != 6) {
            if (i6 == 5) {
                r rVar = this.f23932b;
                I i9 = rVar.f2907e;
                rVar.f2907e = I.f2865d;
                i9.a();
                i9.b();
                gVar.f23952e = 6;
                if (tVar.size() > 0 && (c9 = gVar.f23948a) != null && (qVar = c9.j) != null) {
                    e.b(qVar, this.f23931a, tVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("state: " + gVar.f23952e);
        }
    }

    public long h(C0109i iVar, long j) {
        g gVar = this.f23934d;
        k.f(iVar, "sink");
        try {
            return gVar.f23950c.h(iVar, j);
        } catch (IOException e9) {
            gVar.f23949b.g();
            a(g.f23947g);
            throw e9;
        }
    }
}
