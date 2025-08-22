package e4;

import C0.a;
import b4.n;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: e4.b  reason: case insensitive filesystem */
public final class C0870b {

    /* renamed from: c  reason: collision with root package name */
    public static final C0872d f15869c = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final n f15870a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f15871b = new AtomicReference((Object) null);

    public C0870b(n nVar) {
        this.f15870a = nVar;
        nVar.a(new a(this, 14));
    }

    public final C0872d a(String str) {
        C0870b bVar = (C0870b) this.f15871b.get();
        if (bVar == null) {
            return f15869c;
        }
        return bVar.a(str);
    }

    public final boolean b() {
        C0870b bVar = (C0870b) this.f15871b.get();
        if (bVar == null || !bVar.b()) {
            return false;
        }
        return true;
    }

    public final boolean c(String str) {
        C0870b bVar = (C0870b) this.f15871b.get();
        if (bVar == null || !bVar.c(str)) {
            return false;
        }
        return true;
    }
}
