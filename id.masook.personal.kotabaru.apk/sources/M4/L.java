package M4;

import I0.C0060q;
import L7.d;
import L7.i;
import f0.C0901h;
import f8.C0965v;
import f8.C0966w;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;

public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final i f3957a;

    /* renamed from: b  reason: collision with root package name */
    public final C0901h f3958b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f3959c = new AtomicReference();

    /* renamed from: d  reason: collision with root package name */
    public final C0060q f3960d;

    public L(i iVar, C0901h hVar) {
        k.f(iVar, "backgroundDispatcher");
        k.f(hVar, "dataStore");
        this.f3957a = iVar;
        this.f3958b = hVar;
        this.f3960d = new C0060q(new C0060q(hVar.b(), new H(3, (d) null, 0), 3), this, 1);
        C0966w.q(C0966w.b(iVar), (i) null, (C0965v) null, new G(this, (d) null), 3);
    }
}
