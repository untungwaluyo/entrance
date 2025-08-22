package b3;

import java.util.Objects;

public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final int f8399a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8400b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f8401c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Y f8402d;

    public W(Y y8, int i6, boolean z9, boolean z10) {
        Objects.requireNonNull(y8);
        this.f8402d = y8;
        this.f8399a = i6;
        this.f8400b = z9;
        this.f8401c = z10;
    }

    public final void a(String str) {
        this.f8402d.v(this.f8399a, this.f8400b, this.f8401c, str, (Object) null, (Object) null, (Object) null);
    }

    public final void b(Object obj, String str) {
        this.f8402d.v(this.f8399a, this.f8400b, this.f8401c, str, obj, (Object) null, (Object) null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.f8402d.v(this.f8399a, this.f8400b, this.f8401c, str, obj, obj2, (Object) null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f8402d.v(this.f8399a, this.f8400b, this.f8401c, str, obj, obj2, obj3);
    }
}
