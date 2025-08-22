package c8;

import S6.e;
import V7.l;
import java.util.Iterator;

public final class d implements f {

    /* renamed from: a  reason: collision with root package name */
    public final f f9189a;

    /* renamed from: b  reason: collision with root package name */
    public final l f9190b;

    /* renamed from: c  reason: collision with root package name */
    public final e f9191c;

    public d(f fVar, l lVar, e eVar) {
        this.f9189a = fVar;
        this.f9190b = lVar;
        this.f9191c = eVar;
    }

    public final Iterator iterator() {
        return new c(this);
    }
}
