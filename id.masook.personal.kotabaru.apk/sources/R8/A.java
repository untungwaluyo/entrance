package R8;

import java.util.Objects;

public final class A extends X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5089d;

    /* renamed from: e  reason: collision with root package name */
    public final String f5090e;

    /* renamed from: f  reason: collision with root package name */
    public final C0165a f5091f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f5092g;

    public A(String str, boolean z9, int i6) {
        this.f5089d = i6;
        switch (i6) {
            case 1:
                C0165a aVar = C0165a.f5179b;
                Objects.requireNonNull(str, "name == null");
                this.f5090e = str;
                this.f5091f = aVar;
                this.f5092g = z9;
                return;
            case 2:
                C0165a aVar2 = C0165a.f5179b;
                Objects.requireNonNull(str, "name == null");
                this.f5090e = str;
                this.f5091f = aVar2;
                this.f5092g = z9;
                return;
            default:
                C0165a aVar3 = C0165a.f5179b;
                Objects.requireNonNull(str, "name == null");
                this.f5090e = str;
                this.f5091f = aVar3;
                this.f5092g = z9;
                return;
        }
    }

    public final void a(M m4, Object obj) {
        switch (this.f5089d) {
            case 0:
                if (obj != null) {
                    this.f5091f.getClass();
                    String obj2 = obj.toString();
                    if (obj2 != null) {
                        m4.a(this.f5090e, obj2, this.f5092g);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (obj != null) {
                    this.f5091f.getClass();
                    String obj3 = obj.toString();
                    if (obj3 != null) {
                        m4.b(this.f5090e, obj3, this.f5092g);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (obj != null) {
                    this.f5091f.getClass();
                    String obj4 = obj.toString();
                    if (obj4 != null) {
                        m4.d(this.f5090e, obj4, this.f5092g);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
