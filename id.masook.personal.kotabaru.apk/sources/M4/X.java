package M4;

import G7.a;
import P4.b;
import Q4.j;
import Q4.o;

public final class X implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4002a;

    /* renamed from: b  reason: collision with root package name */
    public final a f4003b;

    /* renamed from: c  reason: collision with root package name */
    public final a f4004c;

    public /* synthetic */ X(a aVar, a aVar2, int i6) {
        this.f4002a = i6;
        this.f4003b = aVar;
        this.f4004c = aVar2;
    }

    public final Object get() {
        switch (this.f4002a) {
            case 0:
                return new W((h0) this.f4003b.get(), (i0) this.f4004c.get());
            default:
                return new j((o) this.f4003b.get(), (o) this.f4004c.get());
        }
    }
}
