package s1;

import C1.a;
import java.util.List;

public final class d implements C1711b {

    /* renamed from: a  reason: collision with root package name */
    public final a f23137a;

    /* renamed from: b  reason: collision with root package name */
    public float f23138b = -1.0f;

    public d(List list) {
        this.f23137a = (a) list.get(0);
    }

    public final float b() {
        return this.f23137a.a();
    }

    public final boolean c(float f9) {
        if (this.f23138b == f9) {
            return true;
        }
        this.f23138b = f9;
        return false;
    }

    public final float d() {
        return this.f23137a.b();
    }

    public final a e() {
        return this.f23137a;
    }

    public final boolean g(float f9) {
        return !this.f23137a.c();
    }

    public final boolean isEmpty() {
        return false;
    }
}
