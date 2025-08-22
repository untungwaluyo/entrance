package Z1;

import H1.e;
import H1.h;
import H1.l;
import J1.m;
import Q1.C0153e;
import Q1.j;
import Q1.p;
import Q1.u;
import U1.d;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import c2.b;
import com.bumptech.glide.g;
import d2.c;
import d2.f;
import u.i;

public abstract class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public int f6579a;

    /* renamed from: b  reason: collision with root package name */
    public m f6580b = m.f3037d;

    /* renamed from: c  reason: collision with root package name */
    public g f6581c = g.f9245c;

    /* renamed from: d  reason: collision with root package name */
    public int f6582d;

    /* renamed from: e  reason: collision with root package name */
    public int f6583e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6584f = true;

    /* renamed from: g  reason: collision with root package name */
    public int f6585g = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f6586h = -1;

    /* renamed from: i  reason: collision with root package name */
    public e f6587i = c2.a.f9065b;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public h f6588k = new h();

    /* renamed from: l  reason: collision with root package name */
    public c f6589l = new i(0);

    /* renamed from: m  reason: collision with root package name */
    public Class f6590m = Object.class;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6591n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f6592o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6593p = true;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6594q;

    public static boolean i(int i6, int i9) {
        if ((i6 & i9) != 0) {
            return true;
        }
        return false;
    }

    public a a(a aVar) {
        if (this.f6592o) {
            return clone().a(aVar);
        }
        int i6 = aVar.f6579a;
        if (i(aVar.f6579a, 1048576)) {
            this.f6594q = aVar.f6594q;
        }
        if (i(aVar.f6579a, 4)) {
            this.f6580b = aVar.f6580b;
        }
        if (i(aVar.f6579a, 8)) {
            this.f6581c = aVar.f6581c;
        }
        if (i(aVar.f6579a, 16)) {
            this.f6582d = 0;
            this.f6579a &= -33;
        }
        if (i(aVar.f6579a, 32)) {
            this.f6582d = aVar.f6582d;
            this.f6579a &= -17;
        }
        if (i(aVar.f6579a, 64)) {
            this.f6583e = 0;
            this.f6579a &= -129;
        }
        if (i(aVar.f6579a, 128)) {
            this.f6583e = aVar.f6583e;
            this.f6579a &= -65;
        }
        if (i(aVar.f6579a, 256)) {
            this.f6584f = aVar.f6584f;
        }
        if (i(aVar.f6579a, 512)) {
            this.f6586h = aVar.f6586h;
            this.f6585g = aVar.f6585g;
        }
        if (i(aVar.f6579a, 1024)) {
            this.f6587i = aVar.f6587i;
        }
        if (i(aVar.f6579a, 4096)) {
            this.f6590m = aVar.f6590m;
        }
        if (i(aVar.f6579a, 8192)) {
            this.f6579a &= -16385;
        }
        if (i(aVar.f6579a, 16384)) {
            this.f6579a &= -8193;
        }
        if (i(aVar.f6579a, 131072)) {
            this.j = aVar.j;
        }
        if (i(aVar.f6579a, 2048)) {
            this.f6589l.putAll(aVar.f6589l);
            this.f6593p = aVar.f6593p;
        }
        this.f6579a |= aVar.f6579a;
        this.f6588k.f1880b.g(aVar.f6588k.f1880b);
        n();
        return this;
    }

    public final void b() {
        if (!this.f6591n || this.f6592o) {
            this.f6592o = true;
            this.f6591n = true;
            return;
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [u.i, d2.c, u.e] */
    /* renamed from: c */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            h hVar = new h();
            aVar.f6588k = hVar;
            hVar.f1880b.g(this.f6588k.f1880b);
            ? iVar = new i(0);
            aVar.f6589l = iVar;
            iVar.putAll(this.f6589l);
            aVar.f6591n = false;
            aVar.f6592o = false;
            return aVar;
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final a d(Class cls) {
        if (this.f6592o) {
            return clone().d(cls);
        }
        this.f6590m = cls;
        this.f6579a |= 4096;
        n();
        return this;
    }

    public final a e(m mVar) {
        if (this.f6592o) {
            return clone().e(mVar);
        }
        this.f6580b = mVar;
        this.f6579a |= 4;
        n();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return h((a) obj);
        }
        return false;
    }

    public final a f() {
        return o(U1.h.f5564b, Boolean.TRUE);
    }

    public final a g() {
        if (this.f6592o) {
            return clone().g();
        }
        this.f6582d = 17301624;
        this.f6579a = (this.f6579a | 32) & -17;
        n();
        return this;
    }

    public final boolean h(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) != 0 || this.f6582d != aVar.f6582d || !d2.m.b((Object) null, (Object) null) || this.f6583e != aVar.f6583e || !d2.m.b((Object) null, (Object) null) || !d2.m.b((Object) null, (Object) null) || this.f6584f != aVar.f6584f || this.f6585g != aVar.f6585g || this.f6586h != aVar.f6586h || this.j != aVar.j || !this.f6580b.equals(aVar.f6580b) || this.f6581c != aVar.f6581c || !this.f6588k.equals(aVar.f6588k) || !this.f6589l.equals(aVar.f6589l) || !this.f6590m.equals(aVar.f6590m) || !this.f6587i.equals(aVar.f6587i) || !d2.m.b((Object) null, (Object) null)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        char[] cArr = d2.m.f15672a;
        return d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.h(d2.m.g(0, d2.m.g(0, d2.m.g(1, d2.m.g(this.j ? 1 : 0, d2.m.g(this.f6586h, d2.m.g(this.f6585g, d2.m.g(this.f6584f ? 1 : 0, d2.m.h(d2.m.g(0, d2.m.h(d2.m.g(this.f6583e, d2.m.h(d2.m.g(this.f6582d, d2.m.g(Float.floatToIntBits(1.0f), 17)), (Object) null)), (Object) null)), (Object) null)))))))), this.f6580b), this.f6581c), this.f6588k), this.f6589l), this.f6590m), this.f6587i), (Object) null);
    }

    public final a j(p pVar, C0153e eVar) {
        if (this.f6592o) {
            return clone().j(pVar, eVar);
        }
        o(p.f4716g, pVar);
        return s(eVar, false);
    }

    public final a k(int i6, int i9) {
        if (this.f6592o) {
            return clone().k(i6, i9);
        }
        this.f6586h = i6;
        this.f6585g = i9;
        this.f6579a |= 512;
        n();
        return this;
    }

    public final a l(int i6) {
        if (this.f6592o) {
            return clone().l(i6);
        }
        this.f6583e = i6;
        this.f6579a = (this.f6579a | 128) & -65;
        n();
        return this;
    }

    public final a m() {
        g gVar = g.f9246d;
        if (this.f6592o) {
            return clone().m();
        }
        this.f6581c = gVar;
        this.f6579a |= 8;
        n();
        return this;
    }

    public final void n() {
        if (this.f6591n) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a o(H1.g gVar, Object obj) {
        if (this.f6592o) {
            return clone().o(gVar, obj);
        }
        f.b(gVar);
        this.f6588k.f1880b.put(gVar, obj);
        n();
        return this;
    }

    public final a p(b bVar) {
        if (this.f6592o) {
            return clone().p(bVar);
        }
        this.f6587i = bVar;
        this.f6579a |= 1024;
        n();
        return this;
    }

    public final a q(boolean z9) {
        if (this.f6592o) {
            return clone().q(true);
        }
        this.f6584f = !z9;
        this.f6579a |= 256;
        n();
        return this;
    }

    public final a s(l lVar, boolean z9) {
        if (this.f6592o) {
            return clone().s(lVar, z9);
        }
        u uVar = new u(lVar, z9);
        v(Bitmap.class, lVar, z9);
        v(Drawable.class, uVar, z9);
        v(BitmapDrawable.class, uVar, z9);
        v(U1.c.class, new d(lVar), z9);
        n();
        return this;
    }

    public final a t(j jVar) {
        p pVar = p.f4712c;
        if (this.f6592o) {
            return clone().t(jVar);
        }
        o(p.f4716g, pVar);
        return s(jVar, true);
    }

    public final a v(Class cls, l lVar, boolean z9) {
        if (this.f6592o) {
            return clone().v(cls, lVar, z9);
        }
        f.b(lVar);
        this.f6589l.put(cls, lVar);
        int i6 = this.f6579a;
        this.f6579a = 67584 | i6;
        this.f6593p = false;
        if (z9) {
            this.f6579a = i6 | 198656;
            this.j = true;
        }
        n();
        return this;
    }

    public final a w() {
        if (this.f6592o) {
            return clone().w();
        }
        this.f6594q = true;
        this.f6579a |= 1048576;
        n();
        return this;
    }
}
