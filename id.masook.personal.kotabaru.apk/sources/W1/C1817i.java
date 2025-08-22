package w1;

import p1.h;
import p1.u;
import r1.c;
import r1.o;
import r1.p;
import v1.C1782a;
import v1.C1783b;
import v1.C1785d;
import v1.e;
import x1.b;

/* renamed from: w1.i  reason: case insensitive filesystem */
public final class C1817i implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23847a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final String f23848b;

    /* renamed from: c  reason: collision with root package name */
    public final C1783b f23849c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f23850d;

    /* renamed from: e  reason: collision with root package name */
    public final e f23851e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f23852f;

    public C1817i(String str, C1783b bVar, C1783b bVar2, C1785d dVar, boolean z9) {
        this.f23848b = str;
        this.f23849c = bVar;
        this.f23851e = bVar2;
        this.f23852f = dVar;
        this.f23850d = z9;
    }

    public final c a(u uVar, h hVar, b bVar) {
        switch (this.f23847a) {
            case 0:
                return new o(uVar, bVar, this);
            default:
                return new p(uVar, bVar, this);
        }
    }

    public String toString() {
        switch (this.f23847a) {
            case 0:
                return "RectangleShape{position=" + this.f23851e + ", size=" + ((C1782a) this.f23852f) + '}';
            default:
                return super.toString();
        }
    }

    public C1817i(String str, e eVar, C1782a aVar, C1783b bVar, boolean z9) {
        this.f23848b = str;
        this.f23851e = eVar;
        this.f23852f = aVar;
        this.f23849c = bVar;
        this.f23850d = z9;
    }
}
